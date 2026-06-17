package com.example.employeeapp.domain

import com.example.employeeapp.presentation.utils.Utils
import org.junit.After
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class UtilsTest {
    private lateinit var sut: Utils

    @Before
    fun setUp() {
        sut = Utils()
    }

    @After
    fun tearDown() {
    }

    @Test
    fun validateEmptyPassword() {
        //Arrange
        val input = ""
        //Act
        val result = sut.validatePassword(input)
        //Assert
        Assert.assertEquals("Password is required here", result)
    }

    @Test
    fun validateLess6Password() {
        //Arrange
        val input = "Pass1"
        //Act
        val result = sut.validatePassword(input)
        //Assert
        Assert.assertEquals("Length of password should be greater than 6", result)
    }

    @Test
    fun validateMore15Password() {
        //Arrange
        val input = "Pass1234567891011"
        //Act
        val result = sut.validatePassword(input)
        //Assert
        Assert.assertEquals("Length of password should be less than 15", result)
    }

    @Test
    fun validateValidPassword() {
        //Arrange
        val input = "ManojB@22"
        //Act
        val result = sut.validatePassword(input)
        //Assert
        Assert.assertEquals("Valid", result)
    }

    @Test(expected = IllegalArgumentException::class)
    fun validateNullPassword() {
        //Arrange
        val input: String? = null
        //Act
        val result = sut.validatePassword(input)
        //Assert
        Assert.assertEquals("Valid", result)    }

    @Test
    fun reverseString() {
    }

}