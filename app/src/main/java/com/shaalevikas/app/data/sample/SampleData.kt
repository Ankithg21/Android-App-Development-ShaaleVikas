package com.shaalevikas.app.data.sample

import com.shaalevikas.app.domain.model.Pledge
import com.shaalevikas.app.domain.model.PledgeWithUser
import com.shaalevikas.app.domain.model.SchoolNeed
import com.shaalevikas.app.utils.AppConstants

object SampleData {
    val needs = listOf(
        SchoolNeed(
            id = "demo-library",
            title = "Rebuild the village library corner",
            description = "Our upper-primary students share one cupboard of worn books. The school needs durable shelves, Kannada and English storybooks, reading mats, and a weekly reading log kit so children can build fluency in a calm, welcoming space.",
            category = "Library",
            costEstimate = 85000.0,
            amountCollected = 52000.0,
            progressPercentage = 61.0,
            status = AppConstants.STATUS_IN_PROGRESS,
            imageUrl = "https://images.unsplash.com/photo-1503676260728-1c00da094a0b?auto=format&fit=crop&w=1200&q=80",
            beforeImageUrl = "https://images.unsplash.com/photo-1481627834876-b7833e8f5570?auto=format&fit=crop&w=1200&q=80",
            afterImageUrl = null,
            createdAt = "2026-04-28T09:30:00Z"
        ),
        SchoolNeed(
            id = "demo-smart-class",
            title = "Smart classroom for science lessons",
            description = "A projector, speaker, UPS, and teacher tablet will help the high-school science teacher show experiments, diagrams, and recorded lessons when lab materials are limited.",
            category = "Digital Learning",
            costEstimate = 145000.0,
            amountCollected = 145000.0,
            progressPercentage = 100.0,
            status = AppConstants.STATUS_COMPLETED,
            imageUrl = "https://images.unsplash.com/photo-1588075592446-265fd1e6e76f?auto=format&fit=crop&w=1200&q=80",
            beforeImageUrl = "https://images.unsplash.com/photo-1580582932707-520aed937b7b?auto=format&fit=crop&w=1200&q=80",
            afterImageUrl = "https://images.unsplash.com/photo-1509062522246-3755977927d7?auto=format&fit=crop&w=1200&q=80",
            createdAt = "2026-03-12T11:15:00Z"
        ),
        SchoolNeed(
            id = "demo-water",
            title = "Safe drinking water station",
            description = "The existing tap is far from classrooms and the storage tank needs filtration. A stainless water station with filter service will reduce missed classes during summer months.",
            category = "Drinking Water",
            costEstimate = 62000.0,
            amountCollected = 15500.0,
            progressPercentage = 25.0,
            status = AppConstants.STATUS_OPEN,
            imageUrl = "https://images.unsplash.com/photo-1548839140-29a749e1cf4d?auto=format&fit=crop&w=1200&q=80",
            beforeImageUrl = "https://images.unsplash.com/photo-1564419320461-6870880221ad?auto=format&fit=crop&w=1200&q=80",
            afterImageUrl = null,
            createdAt = "2026-05-02T14:00:00Z"
        ),
        SchoolNeed(
            id = "demo-sports",
            title = "Girls' kabaddi and athletics kit",
            description = "Students practice on the ground daily but lack mats, cones, first-aid supplies, shoes, and team jerseys. A shared sports kit will support inter-school participation.",
            category = "Sports",
            costEstimate = 48000.0,
            amountCollected = 9000.0,
            progressPercentage = 19.0,
            status = AppConstants.STATUS_OPEN,
            imageUrl = "https://images.unsplash.com/photo-1526676037777-05a232554f77?auto=format&fit=crop&w=1200&q=80",
            beforeImageUrl = "https://images.unsplash.com/photo-1546519638-68e109498ffc?auto=format&fit=crop&w=1200&q=80",
            afterImageUrl = null,
            createdAt = "2026-04-18T08:00:00Z"
        )
    )

    val pledges = listOf(
        PledgeWithUser(
            pledge = Pledge("pledge-1", "demo-library", "user-1", 25000.0, "For the children who sit under the neem tree and read after lunch.", "2026-05-04T10:15:00Z"),
            supporterName = "Anitha R",
            supporterRole = AppConstants.ROLE_ALUMNI
        ),
        PledgeWithUser(
            pledge = Pledge("pledge-2", "demo-library", "user-2", 15000.0, "Happy to support books in Kannada and English.", "2026-05-05T12:20:00Z"),
            supporterName = "Prakash Gowda",
            supporterRole = AppConstants.ROLE_ALUMNI
        ),
        PledgeWithUser(
            pledge = Pledge("pledge-3", "demo-smart-class", "user-3", 55000.0, "This school made me love science. Please use it for experiments.", "2026-03-20T09:20:00Z"),
            supporterName = "Dr. Meera N",
            supporterRole = AppConstants.ROLE_ALUMNI
        ),
        PledgeWithUser(
            pledge = Pledge("pledge-4", "demo-water", "user-4", 10000.0, "Small start toward clean water for every classroom.", "2026-05-07T16:45:00Z"),
            supporterName = "Village Education Trust",
            supporterRole = "donor"
        )
    )
}
