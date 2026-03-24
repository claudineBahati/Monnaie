package com.example.monnaie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.monnaie.ui.theme.MonnaieTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        ConversionScreen()
                    }
                }
            }
        }
    }
}


@Composable
fun ConversionScreen() {

    var montantSaisi by remember { mutableStateOf("") }
    var tauxChange by remember { mutableStateOf("2250") } // Valeur par défaut
    var resultat by remember { mutableStateOf("0.00") }
    var deviseResultat by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Convertisseur RDC",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )


        ChampSaisie(
            valeur = montantSaisi,
            label = "Montant à convertir",
            onChangement = { montantSaisi = it } // Utilisation du 'it'
        )

        ChampSaisie(
            valeur = tauxChange,
            label = "Taux actuel (1 USD = ? CDF)",
            onChangement = { tauxChange = it }
        )

        Spacer(modifier = Modifier.height(8.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BoutonAction(
                texte = "CDF → USD",
                modifier = Modifier.weight(1f),
                onClick = {
                    resultat = calculerConversion(montantSaisi, tauxChange, versDollar = true)
                    deviseResultat = "$"
                }
            )
            BoutonAction(
                texte = "USD → CDF",
                modifier = Modifier.weight(1f),
                onClick = {
                    resultat = calculerConversion(montantSaisi, tauxChange, versDollar = false)
                    deviseResultat = "FC"
                }
            )
        }

        Spacer(modifier = Modifier.weight(1f))


        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF1B5E20)), // Vert foncé
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Résultat Final", color = Color.White.copy(alpha = 0.7f))
                Text(
                    text = "$resultat $deviseResultat",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}



@Composable
fun ChampSaisie(valeur: String, label: String, onChangement: (String) -> Unit) {
    OutlinedTextField(
        value = valeur,
        onValueChange = onChangement,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        singleLine = true,
        shape = RoundedCornerShape(12.dp)
    )
}

@Composable
fun BoutonAction(texte: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(texte, fontWeight = FontWeight.Bold)
    }
}



fun calculerConversion(montantStr: String, tauxStr: String, versDollar: Boolean): String {
    val montant = montantStr.toDoubleOrNull() ?: 0.0
    val taux = tauxStr.toDoubleOrNull() ?: 1.0 // Évite division par zéro

    val resultat = if (versDollar) {
        montant / taux
    } else {
        montant * taux
    }


    return "%.2f".format(resultat)
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ConverterPreview() {
    MaterialTheme {
        ConversionScreen()
    }
}