package com.malabika.voice

import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.service.voice.VoiceInteractionSession
import android.widget.Toast
import java.util.Locale

class MalabikaSession(context: android.content.Context) : VoiceInteractionSession(context) {
    override fun onShow(args: Bundle?, showFlags: Int) {
        super.onShow(args, showFlags)
        if (!SpeechRecognizer.isRecognitionAvailable(context)) {
            Toast.makeText(context, "Speech recognition is unavailable", Toast.LENGTH_LONG).show()
            hide()
            return
        }

        val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault().toLanguageTag())
            putExtra(RecognizerIntent.EXTRA_PROMPT, "বলুন, কাকে কল করবেন?")
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
        }

        recognizer.setRecognitionListener(object : android.speech.RecognitionListener {
            override fun onResults(results: Bundle?) {
                val words = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull().orEmpty()
                handleCommand(words)
                recognizer.destroy()
                hide()
            }
            override fun onError(error: Int) {
                recognizer.destroy()
                hide()
            }
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onPartialResults(partialResults: Bundle?) {}
            override fun onEvent(eventType: Int, params: Bundle?) {}
        })
        recognizer.startListening(intent)
    }

    private fun handleCommand(command: String) {
        // Safe first milestone: recognize the command and open the dialer.
        // Contact lookup + explicit confirmation + call control are next milestones.
        val normalized = command.lowercase(Locale.ROOT)
        if (normalized.contains("কল") || normalized.contains("call")) {
            Toast.makeText(context, "MALABIKA শুনেছে: $command", Toast.LENGTH_LONG).show()
            val dial = Intent(Intent.ACTION_DIAL).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            try { context.startActivity(dial) } catch (_: Exception) {}
        } else {
            Toast.makeText(context, "MALABIKA শুনেছে: $command", Toast.LENGTH_LONG).show()
        }
    }
}
