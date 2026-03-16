package io.fotoapparat.log

import org.junit.After
import org.junit.Before
import org.junit.Test
import java.io.File
import kotlin.test.assertEquals

internal class FileLoggerTest {

    internal val file = File.createTempFile("test_logger_", ".tmp")
    lateinit var testee: FileLogger

    @Before
    fun setUp() {
        if (file.exists()) {
            file.delete()
        }

        testee = FileLogger(file)
    }

    @Test
    fun `Write message`() {
        // When
        testee.log("message")
        testee.log("message")

        // Then
        assertEquals(
                "message\nmessage\n",
                file.readText()
        )
    }

    @Test
    fun `Ignore exceptions`() {
        // Given
        val logger = FileLogger(File("/"))

        // When
        logger.log("message")

        // Then
        // No exception is thrown
    }

    @After
    fun tearDown() {
        if (file.exists()) {
            file.delete()
        }
    }

}
