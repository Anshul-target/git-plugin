package hudson.plugins.git.extensions.impl;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertThrows;

import hudson.plugins.git.ChangelogToBranchOptions;
import org.junit.jupiter.api.Test;

class ChangelogToBranchTest {

    @Test
    void checkConstructorIllegalArgument() {
        ChangelogToBranchOptions nullOptions = null;
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new ChangelogToBranch(nullOptions));
        assertThat(e.getMessage(), containsString("options may not be null"));
    }
}
