package com.michael.monassistant

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
                    setContentView(R.layout.activity_main)

                            findViewById<Button>(R.id.btnFinances).setOnClickListener {
                                        startActivity(Intent(this, FinancesActivity::class.java))
                                                }
                                                        findViewById<Button>(R.id.btnScientifique).setOnClickListener {
                                                                    startActivity(Intent(this, ScientifiqueActivity::class.java))
                                                                            }
                                                                                    findViewById<Button>(R.id.btnSpiritualite).setOnClickListener {
                                                                                                startActivity(Intent(this, SpiritualiteActivity::class.java))
                                                                                                        }
                                                                                                                findViewById<Button>(R.id.btnActivites).setOnClickListener {
                                                                                                                            startActivity(Intent(this, ActivitesActivity::class.java))
                                                                                                                                    }
                                                                                                                                        }
                                                                                                                                        }