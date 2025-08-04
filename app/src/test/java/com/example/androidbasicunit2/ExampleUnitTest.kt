package com.example.androidbasicunit2

import org.junit.Test

import org.junit.Assert.*

import java.text.NumberFormat
import java.util.Locale


/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
//    @Test
//    fun addition_isCorrect() {
//        assertEquals(4, 2 + 2)
//    }
@Test
fun calculateTip_20PercentNoRoundup() {
    val amount = 10.00
    val tipPercent = 20.00
    val expectedTip = NumberFormat.getCurrencyInstance(Locale.US).format(2)
    val actualTip = calculateTip(amount = amount, tipPercent = tipPercent, false)
    assertEquals(expectedTip, actualTip)
}
}