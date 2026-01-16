package com.example.idp.logic.nlp

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import javax.inject.Inject

class SymptomNLP @Inject constructor(@ApplicationContext private val context: Context) {

    private var interpreter: Interpreter? = null

    fun loadModel() {
        interpreter = Interpreter(loadModelFile())
    }

    private fun loadModelFile(): MappedByteBuffer {
        val fileDescriptor = context.assets.openFd("symptom_model.tflite")
        val fileInputStream = FileInputStream(fileDescriptor.fileDescriptor)
        val fileChannel = fileInputStream.channel
        val startOffset = fileDescriptor.startOffset
        val declaredLength = fileDescriptor.declaredLength
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength)
    }

    fun normalizeSymptom(symptom: String): String {
        // TODO: Implement normalization logic
        return symptom
    }

    fun close() {
        interpreter?.close()
    }
}
