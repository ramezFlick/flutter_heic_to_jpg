package seo.dongu.heic_to_jpg

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.os.Build
import java.io.File
import java.io.FileOutputStream

fun convertHeicToJpeg(heic: String, outputFile: String): String? {
    return try {
        val bitmap = decodeHeic(heic) ?: return null
        val file = File(outputFile)
        file.parentFile?.let { parent ->
            if (!parent.exists()) {
                parent.mkdirs()
            }
        }
        file.createNewFile()
        FileOutputStream(file).use { stream ->
            if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream)) {
                return null
            }
        }
        file.path
    } catch (e: Exception) {
        null
    }
}

private fun decodeHeic(heic: String): Bitmap? {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        val source = ImageDecoder.createSource(File(heic))
        ImageDecoder.decodeBitmap(source)
    } else {
        BitmapFactory.decodeFile(heic)
    }
}
