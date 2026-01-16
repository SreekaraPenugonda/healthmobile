package com.example.idp.healthinfo.data

object MedicinalData {

    val genres = listOf(
        MedicinalGenre(
            name = "Fever",
            medicines = listOf(
                Medicine(
                    name = "Paracetamol",
                    description = "Paracetamol is a common pain reliever and fever reducer.",
                    uses = "Used to treat many conditions such as headache, muscle aches, arthritis, backache, toothaches, colds, and fevers.",
                    howToUse = "Take with a full glass of water. It can be taken with or without food.",
                    whenToUse = "Use as needed, but do not exceed the recommended dosage."
                ),
                Medicine(
                    name = "Ibuprofen",
                    description = "Ibuprofen is a nonsteroidal anti-inflammatory drug (NSAID).",
                    uses = "Used to reduce fever and treat pain or inflammation caused by many conditions such as headache, toothache, back pain, arthritis, menstrual cramps, or minor injury.",
                    howToUse = "Take with a full glass of water. It is best to take it with food or milk to prevent stomach upset.",
                    whenToUse = "Use as needed for pain or fever."
                )
            )
        ),
        MedicinalGenre(
            name = "Cough",
            medicines = listOf(
                Medicine(
                    name = "Dextromethorphan",
                    description = "A cough suppressant that affects the signals in the brain that trigger cough reflex.",
                    uses = "Used to treat a cough.",
                    howToUse = "Available in various forms such as syrups, capsules, or lozenges.",
                    whenToUse = "Use as directed for a dry, non-productive cough."
                )
            )
        ),
        // Add 8+ more genres
        MedicinalGenre(
            name = "Headache",
            medicines = listOf(
                Medicine(
                    name = "Aspirin",
                    description = "Aspirin is a salicylate (sa-LIS-il-ate).",
                    uses = "Used to treat pain, and reduce fever or inflammation.",
                    howToUse = "Take with a full glass of water. Do not take on an empty stomach.",
                    whenToUse = "Used for mild to moderate pain, such as headaches."
                )
            )
        ),
        MedicinalGenre(
            name = "Fatigue",
            medicines = emptyList()
        ),
        MedicinalGenre(
            name = "Allergies",
            medicines = emptyList()
        ),
        MedicinalGenre(
            name = "Digestive Issues",
            medicines = emptyList()
        ),
        MedicinalGenre(
            name = "Skin Conditions",
            medicines = emptyList()
        ),
        MedicinalGenre(
            name = "Pain Relief",
            medicines = emptyList()
        ),
        MedicinalGenre(
            name = "Cold and Flu",
            medicines = emptyList()
        ),
        MedicinalGenre(
            name = "Sleep Aids",
            medicines = emptyList()
        )
    )
}
