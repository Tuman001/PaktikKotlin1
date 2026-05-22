package com.example.kotlin11

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlin11.ui.theme.Kotlin11Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kotlin11Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFF5F7FA) // Светло-серый фон для всего экрана
                ) {
                    ColoredHomeworkScreen()
                }
            }
        }
    }
}

@Composable
fun ColoredHomeworkScreen() {
    var amountInput by remember { mutableStateOf("") }
    var likesInput by remember { mutableStateOf("") }
    var purchaseInput by remember { mutableStateOf("") }
    var isConstantCustomer by remember { mutableStateOf(false) }

    // Основные цвета темы
    val primaryBlue = Color(0xFF1A237E)
    val accentBlue = Color(0xFF3F51B5)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Панель управления",
            fontSize = 26.sp,
            fontWeight = FontWeight.Black,
            color = primaryBlue,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        // Задача 1
        SimpleTaskCard(title = "КОМИССИЯ", titleColor = accentBlue) {
            CustomInput(value = amountInput, onValueChange = { amountInput = it }, label = "Сумма перевода")
            val amount = amountInput.toDoubleOrNull() ?: 0.0
            val commission = if (amount * 0.0075 < 35 && amount > 0) 35.0 else amount * 0.0075
            ResultLabel("К оплате комиссии: ${String.format("%.2f", commission)} ₽", color = primaryBlue)
        }

        // Задача 2
        SimpleTaskCard(title = "СОЦИАЛЬНЫЕ СЕТИ", titleColor = accentBlue) {
            CustomInput(value = likesInput, onValueChange = { likesInput = it }, label = "Число лайков")
            val likes = likesInput.toIntOrNull() ?: 0
            val suffix = if (likes % 10 == 1 && likes % 100 != 11) "человеку" else "людям"
            ResultLabel("Понравилось $likes $suffix", color = primaryBlue)
        }

        // Задача 3
        SimpleTaskCard(title = "МАГАЗИН МУЗЫКИ", titleColor = accentBlue) {
            CustomInput(value = purchaseInput, onValueChange = { purchaseInput = it }, label = "Стоимость товаров")

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Checkbox(
                    checked = isConstantCustomer,
                    onCheckedChange = { isConstantCustomer = it },
                    colors = CheckboxDefaults.colors(checkedColor = accentBlue)
                )
                Text("Постоянный покупатель", fontWeight = FontWeight.Medium)
            }

            val purchase = purchaseInput.toDoubleOrNull() ?: 0.0
            val basePrice = when {
                purchase <= 1000 -> purchase
                purchase <= 10000 -> purchase - 100
                else -> purchase * 0.95
            }
            val finalPrice = if (isConstantCustomer) basePrice * 0.99 else basePrice
            ResultLabel("Итоговая цена: ${String.format("%.2f", finalPrice)} ₽", color = Color(0xFF2E7D32)) // Зеленый для итога
        }
    }
}

@Composable
fun SimpleTaskCard(title: String, titleColor: Color, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White), // Белые карточки на сером фоне
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(title, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = titleColor)
            Spacer(Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
fun CustomInput(value: String, onValueChange: (String) -> Unit, label: String) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
    )
}

@Composable
fun ResultLabel(text: String, color: Color) {
    Text(
        text = text,
        modifier = Modifier.padding(top = 12.dp),
        fontSize = 19.sp,
        fontWeight = FontWeight.Bold,
        color = color
    )
}
