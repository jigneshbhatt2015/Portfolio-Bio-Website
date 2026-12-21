package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.ExecutiveData
import com.example.data.ExecutivePreferencesRepository
import com.example.data.Testimonial
import com.example.data.TestimonialCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ExecutiveUiState(
    val isDarkTheme: Boolean = false,
    val selectedCategory: TestimonialCategory = TestimonialCategory.ALL,
    val allTestimonials: List<Testimonial> = ExecutiveData.testimonials,
    val filteredTestimonials: List<Testimonial> = ExecutiveData.testimonials,
    val savedIds: Set<String> = emptySet(),
    val showProfileModal: Boolean = false,
    val selectedTestimonialForDetail: Testimonial? = null,
    val searchQuery: String = "",
    val showSavedOnly: Boolean = false
)

class ExecutiveViewModel(
    private val preferencesRepository: ExecutivePreferencesRepository
) : ViewModel() {

    private val _selectedCategory = MutableStateFlow(TestimonialCategory.ALL)
    private val _showProfileModal = MutableStateFlow(false)
    private val _selectedTestimonial = MutableStateFlow<Testimonial?>(null)
    private val _searchQuery = MutableStateFlow("")
    private val _showSavedOnly = MutableStateFlow(false)

    val uiState: StateFlow<ExecutiveUiState> = combine(
        preferencesRepository.isDarkTheme,
        preferencesRepository.savedTestimonialIds,
        _selectedCategory,
        _showProfileModal,
        _selectedTestimonial
    ) { isDark, savedIds, category, showModal, selectedDetail ->
        ExecutiveUiState(
            isDarkTheme = isDark,
            selectedCategory = category,
            allTestimonials = ExecutiveData.testimonials,
            savedIds = savedIds,
            showProfileModal = showModal,
            selectedTestimonialForDetail = selectedDetail
        )
    }.combine(_searchQuery) { state, query ->
        state.copy(searchQuery = query)
    }.combine(_showSavedOnly) { state, savedOnly ->
        val filtered = state.allTestimonials.filter { item ->
            val matchesCategory = state.selectedCategory == TestimonialCategory.ALL ||
                item.category == state.selectedCategory
            val matchesSaved = !savedOnly || item.id in state.savedIds
            val q = state.searchQuery.trim().lowercase()
            val matchesQuery = q.isEmpty() ||
                item.author.lowercase().contains(q) ||
                item.role.lowercase().contains(q) ||
                item.organizationTag.lowercase().contains(q) ||
                item.quote.lowercase().contains(q)
            matchesCategory && matchesSaved && matchesQuery
        }
        state.copy(showSavedOnly = savedOnly, filteredTestimonials = filtered)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ExecutiveUiState()
    )

    fun toggleTheme() {
        val next = !uiState.value.isDarkTheme
        viewModelScope.launch {
            preferencesRepository.setDarkTheme(next)
        }
    }

    fun selectCategory(category: TestimonialCategory) {
        _selectedCategory.value = category
    }

    fun toggleSaved(id: String) {
        viewModelScope.launch {
            preferencesRepository.toggleSavedTestimonial(id)
        }
    }

    fun setShowSavedOnly(savedOnly: Boolean) {
        _showSavedOnly.value = savedOnly
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun resetFilters() {
        _selectedCategory.value = TestimonialCategory.ALL
        _searchQuery.value = ""
        _showSavedOnly.value = false
    }

    fun openProfileModal() {
        _showProfileModal.value = true
    }

    fun closeProfileModal() {
        _showProfileModal.value = false
    }

    fun openTestimonialDetail(testimonial: Testimonial) {
        _selectedTestimonial.value = testimonial
    }

    fun closeTestimonialDetail() {
        _selectedTestimonial.value = null
    }

    class Factory(
        private val preferencesRepository: ExecutivePreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ExecutiveViewModel::class.java)) {
                return ExecutiveViewModel(preferencesRepository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
