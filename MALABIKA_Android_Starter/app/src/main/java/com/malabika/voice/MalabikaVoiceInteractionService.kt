package com.malabika.voice

import android.service.voice.VoiceInteractionService

class MalabikaVoiceInteractionService : VoiceInteractionService() {
    override fun onReady() {
        super.onReady()
        // Keep this service lightweight. The system manages its lifecycle
        // while MALABIKA is selected as the active digital assistant.
    }
}
