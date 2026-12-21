package com.example.data

enum class TestimonialCategory(val label: String) {
    ALL("All Endorsements (8)"),
    ENGINEERING("Engineering & Delivery"),
    PRODUCT("Product & Strategy"),
    LEADERSHIP("Leadership & Academic")
}

data class Testimonial(
    val id: String,
    val author: String,
    val role: String,
    val organizationTag: String,
    val quote: String,
    val category: TestimonialCategory,
    val initials: String
)

data class ImpactMetric(
    val value: String,
    val label: String,
    val detail: String
)

data class CareerPhase(
    val period: String,
    val title: String,
    val organization: String,
    val region: String,
    val summary: String,
    val highlights: List<String>
)

data class CredentialBadge(
    val code: String,
    val fullName: String,
    val issuer: String
)

object ExecutiveData {
    // Hotlinked award photo from /design/05___Executive_Testimonials.html
    const val AWARD_PHOTO_URL =
        "https://lh3.googleusercontent.com/aida/ALJJyrDyus1TosgLVgjdSjIBZ20Dw-7KydaueUcQb2_EVorqc-7j0uG6Cb20jsWlhPqM1PS2UbC1g4MePz4SmZyNgd0KJC7OLrSzPiYkp7M27ATVAL0HgPs7if3SNMPlKsBhlLE8AotBF6nkSXPkOOPZOLrg4odg03Qg2Zz0Pd0-Baa5Nu0qY6CIq0smk_c1lWc9nkeQOQEerKEv25t0SWAvqFELezXRR7J5jq_jQlne9xXZw4L3u3g4SP8iMCBM"

    const val WEBSITE_URL = "https://jigneshbhatt.in/"
    const val LINKEDIN_URL = "https://www.linkedin.com/in/bhattjignesh/"
    const val CONTACT_EMAIL = "jigneshbhatt2015@gmail.com"
    const val CONTACT_PHONE = "+91 9987548641"
    const val CONTACT_LOCATION = "Mumbai, India"

    val targetRoles = listOf(
        "Program Director",
        "Senior Director",
        "Head of Delivery",
        "Transformation Director",
        "PMO Leader"
    )

    val coreHighlights = listOf(
        "15+ years leading \$100M+ enterprise programs and \$50M+ SaaS portfolios (\$6M+ revenue targets).",
        "APAC, ANZ, Middle East & USCAN delivery leadership (~10% USCAN market share growth contribution).",
        "Credentials: PgMP, PMP, PMI-ACP, CSM, PMI GenAI, Salesforce Agentblazer Champion 2026.",
        "Education: MBA (Operations), K.J. Somaiya · B.E. (Electrical & Electronics), University of Mumbai."
    )

    val testimonials: List<Testimonial> = listOf(
        Testimonial(
            id = "rajeev_ranjan",
            author = "Rajeev Ranjan",
            role = "Director of Engineering, GE HealthCare",
            organizationTag = "GE HealthCare",
            quote = "I had the pleasure of working with Jignesh Bhatt, an outstanding Staff Technical Project Manager. Our collaboration on various projects at GEHC demonstrated Jignesh's exceptional leadership, strategic thinking, and delivery expertise. Jignesh excels in project planning, execution, and delivery; stakeholder management and communication; and inspiring team leadership and collaboration. A valuable asset to any team.",
            category = TestimonialCategory.ENGINEERING,
            initials = "RR"
        ),
        Testimonial(
            id = "sarfaraz_girkar",
            author = "Sarfaraz Girkar",
            role = "Assistant Vice President, JP Morgan Chase",
            organizationTag = "Infibeam Avenues",
            quote = "Jignesh was a very effective project manager at Infibeam. When he came on board he really jumped in and got up to speed on a complex project quite quickly. He brought an experienced PM perspective to the team that was very beneficial. In his role as Project Manager, I found Jignesh to be an effective project manager I've worked with. His attention to detail makes him a rare and valuable asset.",
            category = TestimonialCategory.ENGINEERING,
            initials = "SG"
        ),
        Testimonial(
            id = "aditya_krishnan",
            author = "Aditya Krishnan",
            role = "Sr Digital Strategist, Martech, Analytics & Communications Leadership",
            organizationTag = "Strategy & Operations",
            quote = "Jignesh is very talented and is meticulous in his approach along with his sharp operations acumen. He is very committed to the tasks and is extremely hardworking. He also believes in sharing knowledge across all the teams and is very helpful. His analytical and logical ability is extremely strong, problem solving being his forte. We used to have productive discussions on various topics ranging from technology to business.",
            category = TestimonialCategory.PRODUCT,
            initials = "AK"
        ),
        Testimonial(
            id = "jesu_pillai",
            author = "Jesu Pillai",
            role = "Sr. Product Manager, Infibeam Avenues",
            organizationTag = "Infibeam Avenues",
            quote = "Jignesh is not only a Project Manager but also 'A Profound Thinker'! Works with great mannerism. Genuine asset for any organization. Peers would definitely admire having him around. A very humble and a simple guy, yet marks his own territory.",
            category = TestimonialCategory.PRODUCT,
            initials = "JP"
        ),
        Testimonial(
            id = "tara_redkar",
            author = "Tara Redkar",
            role = "Process Manager, University of California",
            organizationTag = "Management Studies",
            quote = "Jignesh is one of the few individuals that I loved working with during the two years of our Masters course in Management Studies. He can not only take control and lead every kind of situation that might arise but would never shy away when it was required to work under someone else's guidance. He has the ability to command a room and get people on board with ideas, and meet even the stringent deadlines effortlessly.",
            category = TestimonialCategory.LEADERSHIP,
            initials = "TR"
        ),
        Testimonial(
            id = "geeta_jaisingh",
            author = "Geeta Jaisingh",
            role = "Human Capital Manager, Deloitte Consulting",
            organizationTag = "Advisory & Delivery",
            quote = "Jignesh has an analytical orientation and can resolve issues efficiently. We have worked on projects together and Jignesh is awesome to work with. He is a hard worker with keen interests in transforming theories and ideas into action and deliverables.",
            category = TestimonialCategory.PRODUCT,
            initials = "GJ"
        ),
        Testimonial(
            id = "tasneem_dhoondia",
            author = "Tasneem Dhoondia",
            role = "Proprietor, Tasmur Hydraulic Equipment",
            organizationTag = "PMP Leadership",
            quote = "Jignesh is a highly motivated individual. It was great having him as a participant in one of the PMP preparation workshops. He brought his rich experience to our high intensity sessions on project management and added tremendous value. He used to ask very apt questions and that helped me in steering the session in the right direction.",
            category = TestimonialCategory.LEADERSHIP,
            initials = "TD"
        ),
        Testimonial(
            id = "nathanael_jacob",
            author = "Nathanael Jacob",
            role = "Automotive Embedded Engineer, Magna Steyr",
            organizationTag = "Engineering Peers",
            quote = "Jignesh is a very hardworking and sincere person. Even if he does not understand a topic he puts efforts to gain a better understanding of the topic. He is strong in analytical problem solving and mathematics.",
            category = TestimonialCategory.ENGINEERING,
            initials = "NJ"
        )
    )

    val impactMetrics = listOf(
        ImpactMetric(
            value = "15+",
            label = "Years Leadership",
            detail = "Enterprise technology & transformation delivery"
        ),
        ImpactMetric(
            value = "\$100M+",
            label = "Enterprise Programs",
            detail = "Complex multi-region execution & governance"
        ),
        ImpactMetric(
            value = "\$50M+",
            label = "SaaS Portfolios",
            detail = "Supporting \$6M+ revenue targets"
        ),
        ImpactMetric(
            value = "~10%",
            label = "USCAN Growth",
            detail = "Market share growth contribution"
        )
    )

    val careerPhases = listOf(
        CareerPhase(
            period = "Global Enterprise",
            title = "Staff Technical Project Manager",
            organization = "GE HealthCare",
            region = "USCAN & Global",
            summary = "Recognized with the Inspire 2024 Award of Excellence for leadership, strategic thinking, and predictable multi-team delivery.",
            highlights = listOf(
                "Cross-functional program planning, execution, and governance across engineering directors and stakeholders.",
                "Contributed to ~10% USCAN market share growth through disciplined execution.",
                "Inspire 2024 Award of Excellence recipient."
            )
        ),
        CareerPhase(
            period = "Enterprise Platforms",
            title = "Project Manager",
            organization = "Infibeam Avenues",
            region = "APAC & Middle East",
            summary = "Accelerated complex SaaS and fintech delivery while elevating engineering collaboration and operational rigor.",
            highlights = listOf(
                "Rapidly onboarded onto complex enterprise programs with high attention to detail.",
                "Partnered closely with product strategy, operations, and engineering teams.",
                "Championed structured knowledge sharing across cross-functional squads."
            )
        ),
        CareerPhase(
            period = "Global Regions",
            title = "Transformation & PMO Leadership",
            organization = "Global Engagements",
            region = "APAC · ANZ · Middle East · USCAN",
            summary = "End-to-end stewardship of \$100M+ enterprise programs and \$50M+ SaaS portfolios with measurable business outcomes.",
            highlights = listOf(
                "Aligned \$6M+ revenue target initiatives with executive governance.",
                "Established high-intensity delivery frameworks bridging technology and business."
            )
        ),
        CareerPhase(
            period = "Academic Foundation",
            title = "MBA (Operations) & B.E. (Electrical & Electronics)",
            organization = "K.J. Somaiya · University of Mumbai",
            region = "Mumbai, India",
            summary = "Grounded in analytical problem-solving, systems engineering, and operations strategy.",
            highlights = listOf(
                "Master of Business Administration (Operations), K.J. Somaiya.",
                "Bachelor of Engineering (Electrical & Electronics), University of Mumbai."
            )
        )
    )

    val credentials = listOf(
        CredentialBadge("PgMP", "Program Management Professional", "PMI"),
        CredentialBadge("PMP", "Project Management Professional", "PMI"),
        CredentialBadge("PMI-ACP", "Agile Certified Practitioner", "PMI"),
        CredentialBadge("CSM", "Certified ScrumMaster", "Scrum Alliance"),
        CredentialBadge("PMI GenAI", "Generative AI Overview & Readiness", "PMI"),
        CredentialBadge("Agentblazer", "Salesforce Agentblazer Champion 2026", "Salesforce")
    )

    val inquiryTopics = listOf(
        "Executive Leadership Role",
        "Advisory & Governance",
        "Speaking Engagement",
        "Program Transformation"
    )
}
