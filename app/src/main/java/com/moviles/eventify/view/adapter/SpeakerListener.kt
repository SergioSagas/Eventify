package com.moviles.eventify.view.adapter

import com.moviles.eventify.model.Speaker

interface SpeakerListener {
    fun onSpeakerClicked(speaker: Speaker, position: Int)
}
