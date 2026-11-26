package com.kids.kidap

import android.content.Context
import android.media.MediaPlayer
import android.speech.tts.TextToSpeech
import android.util.Log
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import kotlin.coroutines.resume

object SoundUtils {
    private const val TAG = "SoundUtils"
    private var tts: TextToSpeech? = null
    private var isTtsInitialized = false

    fun init(context: Context) {
        if (tts == null) {
            try {
                val appContext = context.applicationContext
                tts = TextToSpeech(appContext) { status ->
                    if (status == TextToSpeech.SUCCESS) {
                        tts?.language = Locale.US
                        isTtsInitialized = true
                    } else {
                        Log.w(TAG, "TTS initialization failed with status: $status")
                        isTtsInitialized = false
                    }
                }
            } catch (e: Exception) {
                Log.e(TAG, "Exception initializing TextToSpeech: ${e.message}", e)
                tts = null
                isTtsInitialized = false
            }
        }
    }

    fun shutdown() {
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (e: Exception) {
            Log.e(TAG, "Exception shutting down TextToSpeech: ${e.message}", e)
        } finally {
            tts = null
            isTtsInitialized = false
        }
    }

    fun playSound(context: Context, path: String, textFallback: String? = null) {
        try {
            val resolvedPath = resolveAssetPath(context, path)
            if (resolvedPath != null) {
                val afd = context.assets.openFd(resolvedPath)
                val mediaPlayer = MediaPlayer()
                mediaPlayer.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
                mediaPlayer.prepare()
                mediaPlayer.start()
                mediaPlayer.setOnCompletionListener {
                    it.release()
                }
            } else if (textFallback != null && isTtsInitialized) {
                tts?.speak(textFallback, TextToSpeech.QUEUE_FLUSH, null, null)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error playing sound: $path, fallback: $textFallback", e)
            if (textFallback != null && isTtsInitialized) {
                try {
                    tts?.speak(textFallback, TextToSpeech.QUEUE_FLUSH, null, null)
                } catch (ex: Exception) {
                    Log.e(TAG, "TTS fallback error: ${ex.message}", ex)
                }
            }
        }
    }

    suspend fun playSpelling(context: Context, item: GameItem, onLetterPlayed: (Int) -> Unit = {}) {
        try {
            val word = item.word.replace(" ", "")
            val letters = word.toCharArray()
            
            for (i in letters.indices) {
                val char = letters[i]
                onLetterPlayed(i)
                if (char.isLetter()) {
                    val charStr = char.toString()
                    val lowerPath = "sounds/letter sound/${char.lowercase()}.mp3"
                    val upperPath = "sounds/letter sound/${char.uppercase()}.mp3"
                    
                    val letterPath = resolveAssetPath(context, lowerPath) ?: resolveAssetPath(context, upperPath)
                    
                    if (letterPath != null) {
                        playSoundSync(context, letterPath)
                    } else if (isTtsInitialized) {
                        speakSync(charStr)
                    }
                    delay(150) // Small gap between letters for clarity
                }
            }
            
            delay(400) // Gap before full word pronunciation
            onLetterPlayed(-1) // Signal end of spelling highlight
            
            val wordSoundPath = getWordSoundPath(item)
            val resolvedWordPath = resolveAssetPath(context, wordSoundPath)

            if (resolvedWordPath != null) {
                playSoundSync(context, resolvedWordPath)
            } else if (isTtsInitialized) {
                speakSync(item.word)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error in playSpelling for item ${item.name}: ${e.message}", e)
            onLetterPlayed(-1)
        }
    }

    fun playLetter(context: Context, char: Char) {
        try {
            val lowerPath = "sounds/letter sound/${char.lowercase()}.mp3"
            val upperPath = "sounds/letter sound/${char.uppercase()}.mp3"
            val letterPath = resolveAssetPath(context, lowerPath) ?: resolveAssetPath(context, upperPath)
            
            if (letterPath != null) {
                playSound(context, letterPath)
            } else if (isTtsInitialized) {
                tts?.speak(char.toString(), TextToSpeech.QUEUE_FLUSH, null, null)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error playing letter sound for char: $char", e)
        }
    }

    private fun getWordSoundPath(item: GameItem): String {
        return when {
            item.soundPath.contains("animals sound") -> {
                if (item.soundPath.endsWith("1.mp3")) item.soundPath else item.soundPath.replace(".mp3", "1.mp3")
            }
            item.soundPath.contains("birds sound") -> {
                item.soundPath.replace("1.mp3", ".mp3")
            }
            else -> item.soundPath
        }
    }

    private fun resolveAssetPath(context: Context, path: String): String? {
        if (assetExists(context, path)) return path
        // Check uppercase variant if lowercase, or lowercase if uppercase
        val altPath = if (path.lowercase() != path) path.lowercase() else path.uppercase()
        if (assetExists(context, altPath)) return altPath
        return null
    }

    private fun assetExists(context: Context, path: String): Boolean {
        return try {
            val afd = context.assets.openFd(path)
            afd.close()
            true
        } catch (e: Exception) {
            false
        }
    }

    private suspend fun speakSync(text: String) {
        if (!isTtsInitialized || tts == null) return
        suspendCancellableCoroutine { continuation ->
            val listener = object : android.speech.tts.UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {}
                override fun onDone(utteranceId: String?) {
                    if (continuation.isActive) continuation.resume(Unit)
                }
                override fun onError(utteranceId: String?) {
                    if (continuation.isActive) continuation.resume(Unit)
                }
            }
            try {
                tts?.setOnUtteranceProgressListener(listener)
                val params = android.os.Bundle()
                params.putString(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "sync_speak")
                tts?.speak(text, TextToSpeech.QUEUE_FLUSH, params, "sync_speak")
            } catch (e: Exception) {
                if (continuation.isActive) continuation.resume(Unit)
            }
        }
    }

    private suspend fun playSoundSync(context: Context, path: String) {
        suspendCancellableCoroutine { continuation ->
            var mediaPlayer: MediaPlayer? = null
            try {
                val afd = context.assets.openFd(path)
                mediaPlayer = MediaPlayer()
                mediaPlayer.setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                afd.close()
                
                mediaPlayer.setOnCompletionListener { 
                    it.release()
                    if (continuation.isActive) continuation.resume(Unit)
                }
                
                mediaPlayer.setOnErrorListener { mp, what, extra ->
                    mp.release()
                    if (continuation.isActive) continuation.resume(Unit)
                    true
                }

                mediaPlayer.prepare()
                mediaPlayer.start()
            } catch (e: Exception) {
                Log.e(TAG, "Error in playSoundSync: ${e.message}", e)
                mediaPlayer?.release()
                if (continuation.isActive) continuation.resume(Unit)
            }
            
            continuation.invokeOnCancellation {
                try {
                    mediaPlayer?.stop()
                    mediaPlayer?.release()
                } catch (e: Exception) {
                    // Ignore release errors
                }
            }
        }
    }
}
