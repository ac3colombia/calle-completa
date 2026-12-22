package co.org.ac3.callecompleta

import kotlin.test.Test
import kotlin.test.assertEquals

class VersionPropiaTest {
    @Test fun `changelog title of an own version`() {
        assertEquals("v65.1-cc2612g", changelogTitleOfVersion("65.1-cc2612g"))
    }

    @Test fun `changelog title leaves out the git revision of debug builds`() {
        assertEquals("v65.1-cc2612g", changelogTitleOfVersion("65.1-cc2612g (git 1a2b3c4)"))
    }

    @Test fun `changelog title of a version of the original app`() {
        assertEquals("v65.0", changelogTitleOfVersion("65.0"))
    }
}
