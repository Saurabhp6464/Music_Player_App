
package com.saurabhpatel.musicplayer

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem

class MainActivity : AppCompatActivity() {
  private var player: ExoPlayer? = null
  private var picked: Uri? = null
  private lateinit var title: TextView
  private val picker = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
    if (uri != null) {
      contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
      picked = uri
      title.text = uri.lastPathSegment
    }
  }
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_main)
    title = findViewById(R.id.txtTitle)
    findViewById<Button>(R.id.btnPick).setOnClickListener { picker.launch(arrayOf("audio/*")) }
    findViewById<Button>(R.id.btnPlay).setOnClickListener { play() }
    findViewById<Button>(R.id.btnPause).setOnClickListener { player?.pause() }
  }
  private fun play() {
    val uri = picked ?: return
    if (player == null) player = ExoPlayer.Builder(this).build()
    player?.apply {
      setMediaItem(MediaItem.fromUri(uri)); prepare(); play()
    }
  }
  override fun onStop() { super.onStop(); player?.release(); player = null }
}
