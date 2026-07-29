package com.tonnom.citoyenconnect.ui.citoyen

import android.content.Context
import androidx.core.content.FileProvider
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun createImageFileUri(context: Context): Pair<File, android.net.Uri> {
    val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.FRANCE).format(Date())
    val storageDir = context.getExternalFilesDir("Pictures")
    val file = File.createTempFile("INCIDENT_${timeStamp}_", ".jpg", storageDir)
    val uri = FileProvider.getUriForFile(
        context,
        "com.tonnom.citoyenconnect.fileprovider",
        file
    )
    return file to uri
}