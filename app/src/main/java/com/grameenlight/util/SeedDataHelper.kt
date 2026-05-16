package com.grameenlight.util

import com.google.firebase.firestore.FirebaseFirestore
import com.grameenlight.domain.model.Pole
import java.util.UUID

object SeedDataHelper {

    private val samplePoles = listOf(
        Pole("POLE-001", 20.5937, 78.9629, "Working", System.currentTimeMillis(), "Rampur"),
        Pole("POLE-002", 20.5940, 78.9635, "Broken", System.currentTimeMillis(), "Rampur"),
        Pole("POLE-003", 20.5945, 78.9620, "Flickering", System.currentTimeMillis(), "Rampur"),
        Pole("POLE-004", 20.5950, 78.9640, "Working", System.currentTimeMillis(), "Rampur"),
        Pole("POLE-005", 20.5955, 78.9625, "Broken", System.currentTimeMillis(), "Rampur"),
        Pole("POLE-006", 20.5935, 78.9650, "Working", System.currentTimeMillis(), "Sundarpur"),
        Pole("POLE-007", 20.5960, 78.9660, "Broken", System.currentTimeMillis(), "Sundarpur"),
        Pole("POLE-008", 20.5930, 78.9670, "Flickering", System.currentTimeMillis(), "Sundarpur"),
        Pole("POLE-009", 20.5925, 78.9645, "Working", System.currentTimeMillis(), "Sundarpur"),
        Pole("POLE-010", 20.5965, 78.9615, "Broken", System.currentTimeMillis(), "Sundarpur")
    )

    fun seedPoles(firestore: FirebaseFirestore) {
        val collection = firestore.collection("poles")
        samplePoles.forEach { pole ->
            val data = hashMapOf(
                "poleId" to pole.poleId,
                "latitude" to pole.latitude,
                "longitude" to pole.longitude,
                "currentStatus" to pole.currentStatus,
                "lastUpdated" to pole.lastUpdated,
                "villageName" to pole.villageName
            )
            collection.document(pole.poleId).set(data)
        }
    }
}
