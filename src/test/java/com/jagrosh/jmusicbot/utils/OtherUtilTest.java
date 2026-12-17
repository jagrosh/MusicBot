package com.jagrosh.jmusicbot.utils;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class OtherUtilTest
{
    @Test
    public void newerNumericReleaseIsAnUpdate()
    {
        assertTrue(OtherUtil.isNewer("0.4.4", "0.4.3"));
        assertTrue(OtherUtil.isNewer("0.5.0", "0.4.9"));
        assertTrue(OtherUtil.isNewer("1.0", "0.99.99"));
        assertTrue(OtherUtil.isNewer("v0.4.4", "0.4.3"));
    }

    @Test
    public void sameOrOlderReleaseIsNotAnUpdate()
    {
        assertFalse(OtherUtil.isNewer("0.4.3", "0.4.3"));
        assertFalse(OtherUtil.isNewer("0.4.2", "0.4.3"));
        assertFalse(OtherUtil.isNewer("0.4.3", "0.4.3.0"));
    }

    @Test
    public void unparseableLabelsNeverNag()
    {
        // A patched build carries "Snapshot" or "UNKNOWN"; a fork must not be
        // told to upgrade to the release it already supersedes.
        assertFalse(OtherUtil.isNewer("0.4.3", "Snapshot"));
        assertFalse(OtherUtil.isNewer("0.4.3", "UNKNOWN"));
        assertFalse(OtherUtil.isNewer("0.4.3", null));
        assertFalse(OtherUtil.isNewer(null, "0.4.3"));
    }
}
