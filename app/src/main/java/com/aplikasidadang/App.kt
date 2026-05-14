package com.aplikasidadang

import android.app.Application
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.Logger
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {}