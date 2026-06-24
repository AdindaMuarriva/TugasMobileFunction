package com.example.sehatyuk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SehatYukApp()
        }
    }
}

@Composable
fun SehatYukApp() {

    var nama by remember { mutableStateOf("") }
    var berat by remember { mutableStateOf("") }
    var tinggi by remember { mutableStateOf("") }
    var umur by remember { mutableStateOf("") }

    var hasil by remember {
        mutableStateOf("Silakan masukkan data terlebih dahulu")
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            Text(
                text = "🩺 SehatYuk",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Aplikasi Pemantauan Kesehatan Dasar",
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    OutlinedTextField(
                        value = nama,
                        onValueChange = { nama = it },
                        label = { Text("Nama") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = berat,
                        onValueChange = { berat = it },
                        label = { Text("Berat Badan (kg)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = tinggi,
                        onValueChange = { tinggi = it },
                        label = { Text("Tinggi Badan (cm)") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = umur,
                        onValueChange = { umur = it },
                        label = { Text("Umur (tahun)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {

                        if (validateInput(
                                nama,
                                berat,
                                tinggi,
                                umur
                            )
                        ) {

                            hasil =
                                "Halo $nama\n\n" +
                                        calculateBMI(
                                            berat.toDouble(),
                                            tinggi.toDouble()
                                        )

                        } else {

                            hasil =
                                "Mohon lengkapi seluruh data terlebih dahulu."
                        }
                    }
                ) {
                    Text("Hitung BMI")
                }

                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {

                        if (validateInput(
                                nama,
                                berat,
                                tinggi,
                                umur
                            )
                        ) {

                            val bmr = calculateBMR(
                                berat.toDouble(),
                                tinggi.toDouble(),
                                umur.toInt()
                            )

                            hasil =
                                "Halo $nama\n\n" +
                                        "BMR Anda : %.2f Kalori/Hari"
                                            .format(bmr)

                        } else {

                            hasil =
                                "Mohon lengkapi seluruh data terlebih dahulu."
                        }
                    }
                ) {
                    Text("Hitung BMR")
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "HASIL PERHITUNGAN",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = hasil,
                        fontSize = 17.sp
                    )
                }
            }
        }
    }
}

fun validateInput(
    nama: String,
    berat: String,
    tinggi: String,
    umur: String
): Boolean {

    return nama.isNotBlank() &&
            berat.isNotBlank() &&
            tinggi.isNotBlank() &&
            umur.isNotBlank()
}

fun calculateBMI(
    weight: Double,
    height: Double
): String {

    val tinggiMeter = height / 100

    val bmi =
        weight / (tinggiMeter * tinggiMeter)

    val kategori = when {
        bmi < 18.5 -> "Kurus"
        bmi < 25 -> "Normal"
        else -> "Kelebihan Berat Badan"
    }

    return "BMI Anda : %.2f\nKategori : %s"
        .format(bmi, kategori)
}

fun calculateBMR(
    weight: Double,
    height: Double,
    age: Int
): Double {

    return (10 * weight) +
            (6.25 * height) -
            (5 * age) + 5
}