package com.example.droidchat.ui.fake.util

import android.net.Uri
import com.example.droidchat.util.image.ImageCompressor
import java.io.File

class FakeImageCompressor : ImageCompressor {
    override suspend fun compressAndResizeImage(
        imagePath: String,
        quality: Int,
        maxWidth: Int,
        maxHeight: Int
    ): File {
        return File("","file.jpg")
    }
}