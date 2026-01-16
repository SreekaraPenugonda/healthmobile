package com.example.idp.healthinfo.data

object DoctorData {

    val categories = listOf(
        DoctorCategory("Bone Related"),
        DoctorCategory("Muscle Related"),
        DoctorCategory("Organs"),
        DoctorCategory("Liver"),
        DoctorCategory("Nervous System"),
        DoctorCategory("Heart"),
        DoctorCategory("Eyes"),
        DoctorCategory("Skin"),
        DoctorCategory("Lungs"),
        DoctorCategory("Kidneys")
    )

    val doctors = listOf(
        Doctor(
            name = "Cardiologist",
            description = "A cardiologist is a doctor who specializes in treating diseases of the cardiovascular system — the heart and blood vessels.",
            categories = listOf(categories[5])
        ),
        Doctor(
            name = "Ophthalmologist",
            description = "An ophthalmologist is a medical or osteopathic doctor who specializes in eye and vision care.",
            categories = listOf(categories[6])
        ),
        Doctor(
            name = "Orthopedic Surgeon",
            description = "An orthopedic surgeon is a doctor who specializes in the surgical treatment of bone, joint, and muscle problems.",
            categories = listOf(categories[0], categories[1])
        ),
        Doctor(
            name = "Neurologist",
            description = "A neurologist is a medical doctor with specialized training in diagnosing, treating, and managing disorders of the brain and nervous system.",
            categories = listOf(categories[4])
        ),
        Doctor(
            name = "Hepatologist",
            description = "A hepatologist is a specialized doctor who diagnoses and treats liver, gallbladder, biliary tree, and pancreas conditions.",
            categories = listOf(categories[3])
        )
    )
}
