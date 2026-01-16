package com.example.idp.logic

import com.example.idp.model.SafetyTier
import javax.inject.Inject

class ClarificationEngine @Inject constructor() {

    data class EngineResult(
        val safetyTier: SafetyTier,
        val followupQuestion: String?,
        val explanation: String? = null,
        val temporarySolution: String? = null
    )

    fun getClarification(symptom: String, severity: String, ageGroup: String, duration: String, preExistingConditions: String): EngineResult {
        val lowercasedSymptom = symptom.lowercase()

        if (isCritical(lowercasedSymptom, severity)) {
            return handleCriticalSymptom(lowercasedSymptom, ageGroup)
        }

        return when (lowercasedSymptom) {
            // Respiratory
            "cough" -> handleCough(duration)
            "shortness of breath" -> handleShortnessOfBreath(severity)
            "congestion", "runny nose" -> handleCongestion(duration)
            "sore throat", "strep throat" -> handleSoreThroat(severity, duration)
            "wheezing" -> handleWheezing()
            "pleurisy" -> EngineResult(SafetyTier.WARNING, null, "Pleurisy is an inflammation of the lining around the lungs, causing sharp chest pain with breathing. It requires a doctor's evaluation.", "Rest and avoid strenuous activity. Over-the-counter anti-inflammatory drugs can help manage pain.")
            "bronchitis", "pneumonia", "flu", "common cold" -> handleRespiratoryInfection(lowercasedSymptom)

            // Cardiovascular
            "dizziness" -> handleDizziness(severity)
            "fainting" -> EngineResult(SafetyTier.WARNING, "Fainting can be a sign of a serious heart or neurological condition. It is important to see a doctor.", "If you feel faint, lie down or sit with your head between your knees. Avoid driving.")
            "palpitations", "fluttering in chest" -> handlePalpitations()
            "swollen legs" -> handleSwollenLegs()
            "high blood pressure", "low blood pressure" -> EngineResult(SafetyTier.WARNING, null, "Blood pressure that is consistently too high or too low needs to be managed by a doctor.", "Follow your doctor's advice regarding medication, diet, and exercise. Monitor your blood pressure at home if advised.")

            // Neurological
            "headache", "severe headache", "dull, aching head pain" -> handleHeadache(severity, preExistingConditions, ageGroup)
            "migraine" -> handleHeadache(severity, "migraine", ageGroup)
            "spinning sensation", "vertigo" -> handleVertigo()
            "numbness", "tingling" -> EngineResult(SafetyTier.WARNING, "Numbness or tingling, especially if one-sided or sudden, requires medical evaluation to rule out nerve issues or stroke.", "Note the location and intensity of the sensation. Avoid activities where numbness could lead to injury.")
            "confusion" -> EngineResult(SafetyTier.WARNING, "Sudden confusion can be a sign of a serious medical issue, like an infection, stroke, or medication side effect, especially in older adults.", "Ensure the person is in a safe environment. Seek medical advice promptly.")
            "sensitivity to light" -> EngineResult(SafetyTier.MILD, "Is this accompanied by a headache?", "Sensitivity to light is a common symptom of migraines and other headache disorders.", "Resting in a dark room can provide significant comfort.")

            // Digestive
            "nausea", "vomiting" -> handleNauseaVomiting(severity, duration)
            "diarrhea" -> handleDiarrhea(duration, ageGroup)
            "stomach ache", "stomach cramps" -> handleStomachAche(severity, duration)
            "heartburn", "acid reflux", "gastritis" -> handleHeartburn()
            "bloating" -> handleBloating()
            "constipation", "difficulty passing stool" -> handleConstipation()
            "food poisoning" -> EngineResult(SafetyTier.WARNING, "Did the symptoms start after eating a specific meal?", "Food poisoning is an illness caused by eating contaminated food.", "The most important thing is to stay hydrated. Drink plenty of water and electrolyte solutions. Rest your stomach for a few hours before reintroducing bland foods.")

            // Infectious
            "fever", "viral fever" -> handleFever(ageGroup, duration)
            "chills" -> EngineResult(SafetyTier.MILD, "Are the chills accompanied by a fever?", "Chills are often the body's way of raising its temperature. Bundle up in warm clothes and drink warm fluids.")
            "body aches" -> EngineResult(SafetyTier.MILD, "Are the aches all over or in a specific area?", "Body aches are a common symptom of viral illnesses like the flu. Rest and over-the-counter pain relievers can help.", "Rest and drink plenty of fluids. A warm bath can soothe sore muscles.")
            "sweats" -> EngineResult(SafetyTier.MILD, "Are you experiencing sweats during the day or at night?", "Sweating is a natural body process, but excessive or unexplained sweating can sometimes indicate an underlying issue.", "Wear breathable clothing. Ensure you are drinking enough fluids to compensate for water loss.")
            "loss of taste or smell" -> EngineResult(SafetyTier.WARNING, null, "While often associated with viral illnesses like COVID-19, a sudden loss of taste or smell should be discussed with a doctor.", "There is no specific home treatment, but the senses often return on their own over time.")
            "covid-19", "dengue fever", "malaria", "tuberculosis" -> EngineResult(SafetyTier.WARNING, null, "These are serious infectious diseases that require a doctor's diagnosis and treatment plan.", "Isolate yourself to prevent spread, rest, and hydrate. Follow public health guidelines and seek medical testing and advice immediately.")

            // Musculoskeletal
            "back pain" -> handleBackPain(severity, duration)
            "joint pain" -> handleJointPain(severity, duration)
            "muscle pain", "muscle strain" -> handleMusclePain(severity, duration)
            "stiffness" -> EngineResult(SafetyTier.MILD, "Is the stiffness worse in the morning? Does it improve with activity?", "Gentle stretching and movement can help. A warm shower or heating pad can also provide relief.")
            "arthritis", "gout" -> EngineResult(SafetyTier.WARNING, null, "These are forms of inflammatory joint disease that require a doctor's diagnosis and management plan.", "Follow your doctor's advice. Over-the-counter anti-inflammatory medication can help manage flare-ups.")

            // Metabolic & Hormonal
            "fatigue", "general weakness", "chronic fatigue syndrome" -> handleFatigue(severity, duration)
            "frequent urination", "increased thirst", "diabetes mellitus" -> handleUrinationThirst(lowercasedSymptom)
            "unexplained weight loss", "unexplained weight gain" -> EngineResult(SafetyTier.WARNING, "Unexplained changes in weight can be a sign of an underlying metabolic or hormonal issue and should be discussed with a doctor.", "Keep a log of your diet and activity levels to share with your doctor.")
            "cold intolerance", "hypothyroidism", "hyperthyroidism" -> EngineResult(SafetyTier.WARNING, null, "Intolerance to cold or heat can be a sign of a thyroid problem. These conditions require a doctor's diagnosis and treatment.", "Your doctor can perform a simple blood test to check your thyroid function.")

            // Skin
            "rash" -> handleRash(severity)
            "hives", "allergic rash" -> handleHives()
            "acne" -> EngineResult(SafetyTier.MILD, null, "Acne is a common skin condition caused by clogged hair follicles.", "Keep your skin clean. Over-the-counter treatments can be effective.")
            "eczema" -> EngineResult(SafetyTier.WARNING, null, "Eczema is a chronic condition causing dry, itchy skin. A doctor can help create a management plan.", "Moisturize frequently. Avoid known triggers.")
            "psoriasis", "rosacea" -> EngineResult(SafetyTier.WARNING, null, "These are chronic skin conditions that require a doctor's diagnosis and management plan.", "Follow your doctor's treatment plan, which may include medicated creams or other therapies.")
            "fungal skin infection", "shingles" -> EngineResult(SafetyTier.WARNING, null, "These skin infections require a medical diagnosis and specific treatment (antifungal or antiviral medication).", "Keep the area clean and dry. See a doctor for the correct prescription.")

            // ENT
            "sinusitis" -> EngineResult(SafetyTier.WARNING, null, "Sinusitis is an inflammation of the sinuses that can cause facial pain and pressure. If persistent, it may require antibiotics.", "A saline nasal spray and steam inhalation can help clear congestion.")
            "tonsillitis", "laryngitis" -> EngineResult(SafetyTier.WARNING, null, "Inflammation of the tonsils or larynx (voice box) can be caused by viruses or bacteria. Persistent cases require a doctor's visit.", "Rest your voice, drink warm fluids, and gargle with salt water.")
            "ear infection" -> EngineResult(SafetyTier.WARNING, null, "Ear infections can be very painful and may require antibiotics, especially in children.", "A warm compress held against the ear can help with pain. See a doctor for evaluation.")
            "conjunctivitis" -> EngineResult(SafetyTier.WARNING, null, "Conjunctivitis (pink eye) is highly contagious and may require antibiotic eye drops if it is bacterial.", "Avoid touching your eyes. Use a clean, warm compress to gently clean any discharge.")

            // Mental & Cognitive (Awareness Only)
            "stress", "anxiety", "depression", "insomnia", "burnout", "panic attacks" -> EngineResult(SafetyTier.MILD, null, "Mental and cognitive health are as important as physical health. These symptoms can be debilitating and often benefit from professional support.", "Consider mindfulness exercises, establishing a regular sleep routine, and talking to someone you trust. Professional counselors and therapists are available to help you develop coping strategies.")

            // Child-Specific
            "childhood fever" -> handleFever("Child", duration)
            "childhood asthma" -> handleWheezing()
            "colic" -> EngineResult(SafetyTier.MILD, null, "Colic is a term for frequent, prolonged, and intense crying in a healthy infant. The cause is often unknown.", "Try swaddling, gentle rocking, or offering a pacifier. Ensure the baby is not hungry or needs a diaper change. If you are feeling overwhelmed, it is okay to place the baby safely in their crib and take a short break.")
            "teething pain" -> EngineResult(SafetyTier.MILD, null, "Teething is a normal process for infants. It can cause fussiness, drooling, and a desire to chew on things.", "A chilled (not frozen) teething ring or gently rubbing your clean finger over their gums can provide relief.")

            else -> EngineResult(SafetyTier.MILD, null)
        }
    }

    private fun isCritical(symptom: String, severity: String): Boolean {
        val criticalSymptoms = setOf("chest pain", "difficulty breathing", "severe headache", "seizures", "trouble speaking")
        return criticalSymptoms.contains(symptom) || severity.equals("Severe", ignoreCase = true)
    }

    private fun handleCriticalSymptom(symptom: String, ageGroup: String): EngineResult {
        if (symptom == "chest pain" && ageGroup == "Adult") {
            return EngineResult(
                safetyTier = SafetyTier.CRITICAL,
                followupQuestion = null,
                explanation = "Chest pain in adults can be a sign of a heart attack or other serious medical emergency.",
                temporarySolution = "While waiting for emergency services, chew and swallow an aspirin if not allergic. Stay calm and rest in a comfortable position."
            )
        }
        return EngineResult(SafetyTier.CRITICAL, "This symptom is considered critical. Please seek immediate medical attention.")
    }

    private fun handleFever(ageGroup: String, duration: String): EngineResult {
        val isLongDuration = duration.contains("> 3 Days")
        when (ageGroup) {
            "Child" -> {
                return EngineResult(
                    safetyTier = SafetyTier.WARNING,
                    followupQuestion = null,
                    explanation = "What it is: A fever is a temporary increase in body temperature, often due to an illness. In children, it\'s a common sign of infection.\nWhy it happens: The body raises its temperature to help fight off germs.\nWhen to be concerned: While common, a high or persistent fever in a child can be serious.",
                    temporarySolution = "Until you see a pediatrician, ensure the child drinks plenty of fluids (water, broth), gets adequate rest, and is dressed in light clothing. A lukewarm (not cold) compress can also provide comfort."
                )
            }
            "Senior" -> {
                return EngineResult(
                    safetyTier = SafetyTier.WARNING,
                    followupQuestion = null,
                    explanation = "Why it matters: In older adults, a fever can indicate a more serious underlying infection, and their immune response might be weaker.\nWhat to look for: Be aware of other symptoms like confusion, which can be a sign of a more severe illness in seniors.",
                    temporarySolution = "Stay hydrated by drinking water or clear broths. Get plenty of rest. Over-the-counter fever reducers can be used, but check the packaging for age-appropriate dosage and consult a pharmacist if you have other health conditions."
                )
            }
            else -> { // Adult
                if (isLongDuration) {
                    return EngineResult(
                        safetyTier = SafetyTier.WARNING,
                        followupQuestion = null,
                        explanation = "Why it matters: A fever lasting more than 3 days is a sign that your body is fighting an infection that may require medical treatment.",
                        temporarySolution = "Rest, stay hydrated, and consider over-the-counter fever reducers. If the fever is very high or accompanied by other severe symptoms, consider seeking medical advice sooner."
                    )
                }
                return EngineResult(
                    safetyTier = SafetyTier.MILD,
                    followupQuestion = "Are you experiencing other symptoms like a cough, sore throat, or body aches?"
                )
            }
        }
    }

    private fun handleHeadache(severity: String, preExistingConditions: String, ageGroup: String): EngineResult {
        if (preExistingConditions.contains("migraine")) {
            return EngineResult(
                safetyTier = SafetyTier.MILD,
                followupQuestion = "Does this feel like one of your typical migraines?",
                explanation = "For individuals with a history of migraines, a new headache might be another migraine episode.",
                temporarySolution = "Rest in a quiet, dark room. A cold pack on your forehead and your usual migraine medication (if applicable) may help."
            )
        }
        if (severity.equals("Severe", ignoreCase = true)) {
            return EngineResult(
                safetyTier = SafetyTier.CRITICAL,
                followupQuestion = null,
                explanation = "A sudden, severe headache that is different from any you\'ve had before is a medical emergency.",
                temporarySolution = "Please seek immediate medical help. Do not drive yourself."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Is the pain sharp, dull, or throbbing? Is it on one side of your head or all over?"
        )
    }

    private fun handleCough(duration: String): EngineResult {
        if (duration.contains("> 3 Days")) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "A cough that persists for a long time can be a sign of an underlying issue, such as bronchitis or another respiratory infection that needs treatment.",
                temporarySolution = "Stay hydrated with warm fluids like tea with honey. Using a humidifier can help soothe your throat. Avoid irritants like smoke."
            )
        }
        return EngineResult(SafetyTier.MILD, "Is the cough producing any mucus? Is it worse at night?")
    }

    private fun handleShortnessOfBreath(severity: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true) || severity.equals("Moderate", ignoreCase = true)) {
             return EngineResult(
                safetyTier = SafetyTier.CRITICAL,
                followupQuestion = null,
                explanation = "Shortness of breath, especially when it comes on suddenly or is severe, can be a sign of a serious heart or lung problem.",
                temporarySolution = "Sit upright and try to remain calm. Focus on your breathing. Do not ignore this symptom. Seek immediate medical help."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Does it happen when you are active or also when you are resting?"
        )
    }

    private fun handleStomachAche(severity: String, duration: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true)) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Severe abdominal pain can be a sign of serious conditions like appendicitis, gallstones, or pancreatitis. It should not be ignored.",
                temporarySolution = "While seeking medical advice, do not eat or drink anything. A heating pad may provide some comfort, but avoid taking pain medication until you have been assessed by a doctor, as it can mask important symptoms."
            )
        }
        if (duration.contains("> 3 Days")) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Stomach pain that lasts for several days could indicate a persistent issue like gastritis or an ulcer that requires a proper diagnosis.",
                temporarySolution = "Try a bland diet (rice, bananas, toast). Avoid spicy, fatty, or acidic foods. Over-the-counter antacids may provide temporary relief."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Is the pain crampy, sharp, or dull? Is it associated with eating?"
        )
    }

    private fun handleDizziness(severity: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true)) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Severe or sudden dizziness, especially if accompanied by other symptoms like headache, blurred vision, or numbness, can be a sign of a neurological or cardiovascular event.",
                temporarySolution = "Sit or lie down immediately to prevent a fall. Avoid sudden movements. Do not try to drive or operate heavy machinery."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Does it feel like the room is spinning (vertigo), or more like lightheadedness?",
            explanation = "Dizziness can be caused by many things, from dehydration and low blood sugar to inner ear problems.",
            temporarySolution = "Sit down and rest for a moment. Drink a glass of water. If you feel lightheaded, try eating a small snack."
        )
    }

    private fun handleRash(severity: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true) || severity.equals("Moderate", ignoreCase = true)) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "A rash that spreads rapidly, is painful, or is accompanied by fever or difficulty breathing is a medical concern and could be a sign of a serious allergic reaction or infection.",
                temporarySolution = "Do not scratch the rash. A cool compress can help soothe irritation. Over-the-counter antihistamines may help if it is an allergic rash, but a proper diagnosis is important."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Is the rash itchy, painful, or flat? Did it appear after contact with something new (e.g., soap, plant)?",
            explanation = "Rashes are often caused by contact with an irritant, an allergic reaction, or a mild viral illness.",
            temporarySolution = "Keep the area clean and dry. Avoid any new products that may have caused it. A simple moisturizing cream can help with dryness and itching."
        )
    }
    
    private fun handleSoreThroat(severity: String, duration: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true) || duration.contains("> 3 Days")) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "A severe sore throat or one that lasts for several days could be a sign of a bacterial infection like strep throat, which requires antibiotics.",
                temporarySolution = "Gargle with warm salt water. Drink warm fluids like tea with honey. Over-the-counter throat lozenges and pain relievers can provide temporary relief."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Do you also have a fever or swollen glands in your neck?",
            explanation = "Most sore throats are caused by common viruses and resolve on their own.",
            temporarySolution = "Gargle with warm salt water, drink plenty of fluids, and rest your voice."
        )
    }

    private fun handleNauseaVomiting(severity: String, duration: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true) || duration.contains("> 1 Day")) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Persistent vomiting can lead to dehydration and may be a sign of a more serious issue like food poisoning, a stomach virus, or a blockage.",
                temporarySolution = "Focus on rehydration. Take small, frequent sips of clear liquids (water, electrolyte drinks). Avoid solid food until vomiting has stopped for several hours. When you do eat, start with bland foods like toast or crackers."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Have you eaten anything unusual recently?",
            explanation = "Nausea and vomiting are often the body\'s way of getting rid of something that doesn\'t agree with it.",
            temporarySolution = "Rest your stomach. Avoid strong smells and rich or greasy foods. Ginger tea or ginger ale can help calm nausea."
        )
    }

    private fun handleBackPain(severity: String, duration: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true)) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Severe back pain, especially if it is sudden or accompanied by numbness, weakness, or problems with your bowel or bladder, can be a sign of a serious nerve or spine issue.",
                temporarySolution = "Lie down in a comfortable position. Avoid heavy lifting or strenuous activity. Do not delay in seeking medical evaluation."
            )
        }
         if (duration.contains("> 3 Days")) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Back pain that doesn\'t improve with rest may require a diagnosis to rule out underlying issues.",
                temporarySolution = "Gentle stretching can help. Over-the-counter pain relievers and alternating between ice packs and heating pads can also provide relief."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Is the pain in your upper or lower back? Is it sharp or a dull ache?",
            explanation = "Most back pain is caused by muscle strain and improves with rest and gentle activity.",
            temporarySolution = "Avoid activities that strain your back. Over-the-counter pain relievers can help. A heating pad may also provide some comfort."
        )
    }

    private fun handleFatigue(severity: String, duration: String): EngineResult {
        if (duration.contains("> 1 week")) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Fatigue that is severe or lasts for more than a week can be a sign of an underlying health issue, such as anemia, a thyroid problem, or chronic fatigue syndrome.",
                temporarySolution = "Prioritize sleep, aiming for 7-9 hours per night. Ensure you are eating a balanced diet and staying hydrated. Reduce stress through activities like meditation or gentle walks."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Have you had any recent changes in your sleep, diet, or stress levels?",
            explanation = "Fatigue is a very common symptom and can be caused by lifestyle factors like lack of sleep, poor nutrition, or stress.",
            temporarySolution = "Ensure you are getting enough sleep. A balanced diet and regular, gentle exercise can also boost energy levels."
        )
    }

    private fun handleDiarrhea(duration: String, ageGroup: String): EngineResult {
        val isLongDuration = duration.contains("> 2 Days")
        if (isLongDuration || ageGroup == "Child" || ageGroup == "Senior") {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Diarrhea that is persistent, or occurs in children or seniors, can quickly lead to dehydration, which can be serious.",
                temporarySolution = "The most important step is to stay hydrated. Drink plenty of clear fluids like water, broth, or an oral rehydration solution. Avoid dairy, caffeine, and greasy foods until it resolves."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Is there any blood in the stool?",
            explanation = "Diarrhea is often caused by a mild stomach bug or food that disagrees with you and usually resolves within a day or two.",
            temporarySolution = "Stick to a bland diet (bananas, rice, applesauce, toast - the BRAT diet) and drink plenty of water."
        )
    }

    private fun handleJointPain(severity: String, duration: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true) || duration.contains("> 1 week")) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Severe joint pain or pain that doesn\'t improve could be a sign of inflammatory arthritis or an injury that requires medical attention.",
                temporarySolution = "Rest the affected joint. Applying ice can help reduce inflammation, while a heating pad can soothe muscle stiffness. Over-the-counter anti-inflammatory medication (like ibuprofen) can also help, but follow package directions."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Is the pain in one joint or multiple? Is there any swelling or redness?",
            explanation = "Minor joint pain is often caused by overuse or a minor strain.",
            temporarySolution = "Rest the joint and avoid activities that make the pain worse. A cold pack can help with immediate pain."
        )
    }

    private fun handleCongestion(duration: String): EngineResult {
        if (duration.contains("> 1 week")) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Congestion lasting more than a week, especially if accompanied by facial pain or fever, could be a sinus infection (sinusitis) that may require treatment.",
                temporarySolution = "Use a saline nasal spray to help clear mucus. A humidifier or steam from a hot shower can also help. Over-the-counter decongestants can provide short-term relief."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Is the mucus clear, yellow, or green?",
            explanation = "Congestion is typically caused by a common cold or allergies.",
            temporarySolution = "Drink plenty of fluids to thin the mucus. A warm compress over your nose and forehead can be soothing."
        )
    }

    private fun handleMusclePain(severity: String, duration: String): EngineResult {
        if (severity.equals("Severe", ignoreCase = true)) {
            return EngineResult(
                safetyTier = SafetyTier.WARNING,
                followupQuestion = null,
                explanation = "Severe muscle pain, especially if it comes on suddenly and is not related to exercise, should be evaluated by a doctor.",
                temporarySolution = "Rest the affected muscle. Applying ice for the first 24-48 hours can help reduce inflammation. After that, a heating pad can help with stiffness."
            )
        }
        return EngineResult(
            safetyTier = SafetyTier.MILD,
            followupQuestion = "Did the pain start after a new physical activity or injury?",
            explanation = "Muscle pain is commonly caused by overuse, a minor injury, or stress.",
            temporarySolution = "Gentle stretching, rest, and over-the-counter pain relievers can help. A warm bath can also be very soothing for sore muscles."
        )
    }

    private fun handleUrinationThirst(symptom: String): EngineResult {
        return EngineResult(
            safetyTier = SafetyTier.WARNING,
            followupQuestion = null,
            explanation = "What it could be: Frequent urination and increased thirst are classic symptoms of high blood sugar and can be signs of diabetes.\nWhy it happens: When there is excess sugar in your blood, your kidneys work overtime to filter it out, which leads to more frequent urination. This, in turn, causes dehydration and makes you feel thirsty.",
            temporarySolution = "While you should see a doctor for a proper diagnosis, it is important to keep drinking water to stay hydrated. Avoid sugary drinks like juice or soda, as this can make the problem worse."
        )
    }

    private fun handleWheezing(): EngineResult {
        return EngineResult(
            SafetyTier.WARNING,
            null,
            "Wheezing is a high-pitched whistling sound made while you breathe. It\'s often a sign that something is narrowing your airways and can be related to asthma or a respiratory infection.",
            "Sit in a comfortable position and try to take slow, steady breaths. Using a humidifier or sitting in a steamy bathroom can help. If you have an inhaler for a known condition like asthma, use it as directed."
        )
    }

    private fun handlePalpitations(): EngineResult {
        return EngineResult(
            SafetyTier.WARNING,
            "Are the palpitations accompanied by dizziness, chest pain, or shortness of breath?",
            "Palpitations can feel like a fluttering, racing, or pounding heart. While often harmless and caused by stress or caffeine, they can sometimes indicate a heart condition.",
            "Sit down and try to relax. Take slow, deep breaths. Avoid stimulants like caffeine and nicotine. Keep a log of when they happen to discuss with a doctor."
        )
    }

    private fun handleSwollenLegs(): EngineResult {
        return EngineResult(
            SafetyTier.WARNING,
            "Is the swelling in one leg or both? Is it painful?",
            "Swelling in the legs (edema) happens when excess fluid is trapped in your body\'s tissues. It can be caused by sitting for too long, but can also be a sign of more serious issues like heart failure, kidney disease, or a blood clot.",
            "Elevate your legs above your heart level when sitting. Reduce your salt intake. Avoid wearing tight clothing around your legs. If swelling is in one leg only and is painful, seek medical advice promptly."
        )
    }

    private fun handleVertigo(): EngineResult {
        return EngineResult(
            SafetyTier.WARNING,
            "Is this the first time you are experiencing this?",
            "Vertigo is a sensation that you, or the environment around you, is moving or spinning. It is often caused by an inner ear problem.",
            "Sit or lie down in a dark, quiet room until the sensation passes. Move your head slowly and carefully. Avoid sudden changes in position."
        )
    }

    private fun handleHeartburn(): EngineResult {
        return EngineResult(
            SafetyTier.MILD,
            "Does it get worse after eating or when lying down?",
            "Heartburn is a burning pain in your chest, just behind your breastbone. It\'s caused by stomach acid backing up into your esophagus.",
            "Over-the-counter antacids can provide quick relief. Avoid foods that trigger your heartburn, such as spicy or fatty foods. Try not to lie down for at least 2-3 hours after eating."
        )
    }

    private fun handleBloating(): EngineResult {
        return EngineResult(
            SafetyTier.MILD,
            "Is the bloating accompanied by pain or changes in your bowel habits?",
            "Bloating is usually caused by gas in the abdomen and can make you feel overly full or swollen. It\'s often related to what and how you eat.",
            "Try to eat and drink more slowly to avoid swallowing air. Avoid carbonated drinks and gas-producing foods like beans and lentils. A gentle walk can help move gas through your system."
        )
    }

    private fun handleConstipation(): EngineResult {
        return EngineResult(
            SafetyTier.MILD,
            null,
            "Constipation refers to infrequent bowel movements or difficulty passing stools. It is a very common digestive complaint.",
            "Increase your fiber intake by eating more fruits, vegetables, and whole grains. Drink plenty of water. Regular physical activity can also help stimulate bowel function."
        )
    }

    private fun handleHives(): EngineResult {
        return EngineResult(
            SafetyTier.WARNING,
            "Are you also experiencing any swelling of the lips or tongue, or difficulty breathing?",
            "Hives are red, itchy welts that result from a skin reaction. The reaction can be to an allergen, but the cause is often unknown.",
            "A cool compress can help soothe the skin. Over-the-counter antihistamines are the primary treatment. If you experience any swelling of the face or difficulty breathing, it is a medical emergency (anaphylaxis)."
        )
    }

    private fun handleRespiratoryInfection(infectionType: String): EngineResult {
        return EngineResult(
            SafetyTier.WARNING,
            null,
            "Symptoms like cough, fever, and congestion are hallmarks of respiratory infections like the $infectionType. While many are viral and resolve on their own, some, like pneumonia, require medical treatment.",
            "Rest and hydration are key. Over-the-counter medications can manage symptoms. If you experience severe shortness of breath, high fever, or your symptoms do not improve, see a doctor."
        )
    }
}