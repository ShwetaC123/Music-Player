package com.example.myapplication2music

import android.media.MediaPlayer
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private var mediaPlayer: MediaPlayer? = null
    private val songs = listOf(
        R.raw.a_thousand_years_song,
        R.raw.aankhon_se_batana_song,
        R.raw.akshath_nadaaniyan_song,
        R.raw.atak_gaya_song,
        R.raw.blue_song,
        R.raw.dil_tu_song,
        R.raw.jhoom_song,
        R.raw.tum_mere_song
    )
    private val covers = listOf(
        R.drawable.a_thousand_years_song,
        R.drawable.aankhon_se_batana_song,
        R.drawable.akshath_nadaaniyan_song,
        R.drawable.atak_gaya_song,
        R.drawable.blue_song,
        R.drawable.dil_tu_song,
        R.drawable.jhoom_song,
        R.drawable.tum_mere
    )
    private var currentSongIndex = 0
        override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnPlay = findViewById<ImageButton>(R.id.btnPlay)
        val btnPause = findViewById<ImageButton>(R.id.btnPause)
//        val btnStop = findViewById<ImageButton>(R.id.btnStop)
        val btnNext = findViewById<ImageButton>(R.id.btnNext)
        val btnPrevious = findViewById<ImageButton>(R.id.btnPrevious)
        val songTitle = findViewById<TextView>(R.id.songTitle)
        val songCover = findViewById<ImageView>(R.id.songCover)

        btnPlay.setOnClickListener {
            if (mediaPlayer == null) {
                mediaPlayer = MediaPlayer.create(this, songs[currentSongIndex])
                songTitle.text = "Playing : " + resources.getResourceEntryName(songs[currentSongIndex])
                songCover.setImageResource(covers[currentSongIndex])
            }
            mediaPlayer?.start()
        }

        btnPrevious.setOnClickListener{
            if (currentSongIndex>0){
                currentSongIndex--
            } else{
                currentSongIndex = songs.size -1
            }
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer.create(this, songs[currentSongIndex])
            mediaPlayer?.start()
            songTitle.text = "Playing : " + resources.getResourceEntryName(songs[currentSongIndex])
            songCover.setImageResource(covers[currentSongIndex])
        }
        btnPause.setOnClickListener {
           mediaPlayer?.pause()
        }

//        btnStop.setOnClickListener {
//            mediaPlayer?.stop()
//            mediaPlayer?.release()
//            mediaPlayer = null
//            songTitle.text = "No Songs Playing"
//            songCover.setImageResource(R.drawable.default_cover)
//        }
        btnNext.setOnClickListener{
            mediaPlayer?.stop()
            mediaPlayer?.release()
            mediaPlayer = null
            currentSongIndex = (currentSongIndex + 1) % songs.size
            mediaPlayer = MediaPlayer.create(this, songs[currentSongIndex])
            mediaPlayer?.start()
            songTitle.text = "Playing : " + resources.getResourceEntryName(songs[currentSongIndex])
            songCover.setImageResource(covers[currentSongIndex])
        }
        }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release() // Release media player resources
    }
}
