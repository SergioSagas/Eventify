package com.moviles.eventify.model

import java.io.Serializable
import java.util.Date

class Conference: Serializable{
    lateinit var title: String
    lateinit var description: String
    lateinit var tag: String
    lateinit var datetime: Date
    lateinit var speaker: String
}
