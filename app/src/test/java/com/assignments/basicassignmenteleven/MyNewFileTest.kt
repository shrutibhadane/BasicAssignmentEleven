package com.assignments.basicassignmenteleven

import main
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.robolectric.shadows.ShadowLog
import org.robolectric.annotation.Config
import org.robolectric.RobolectricTestRunner
import org.junit.runner.RunWith

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33]) // Choose an SDK you want to simulate
class MainTest {

    @Before
    fun setup() {
        ShadowLog.setupLogging() // Enable capturing logs
    }

    @Test
    fun testMain_logsHelloWorld() {
        // Call the main() function
        main()

        // Capture logs
        val logs = ShadowLog.getLogs()

        // Check if "Hello World" is logged with tag "MyNewFile"
        val found = logs.any { it.tag == "MyNewFile" && it.msg == "Hello World" }
        assertTrue("Log should contain 'Hello World' with tag 'MyNewFile'", found)

        // Check if "Today I am learning android" is logged with tag "MyNewFile"
        val learningMessageFound = logs.any { it.tag == "MyNewFile" && it.msg == "Today I am learning android" }
        assertTrue("Log should contain 'Today I am learning android' with tag 'MyNewFile'", learningMessageFound)

    }
}
