/*
 * Copyright 1999-2019 Alibaba Group Holding Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alibaba.csp.sentinel.eagleeye;

import java.util.TimeZone;

import org.junit.jupiter.api.Assertions;
import org.junit.Rule;
import org.junit.jupiter.api.Test;
import org.junit.rules.ExpectedException;

public class EagleEyeCoreUtilsTest {

    @Rule
    public final ExpectedException thrown = ExpectedException.none();

    @Test
    public void testIsBlank() {
        Assertions.assertTrue(EagleEyeCoreUtils.isBlank(""));
        Assertions.assertTrue(EagleEyeCoreUtils.isBlank(" "));
        Assertions.assertTrue(EagleEyeCoreUtils.isBlank(null));

        Assertions.assertFalse(EagleEyeCoreUtils.isBlank("foo"));
    }

    @Test
    public void testCheckNotNullEmpty() {
        Assertions.assertEquals("foo",
                EagleEyeCoreUtils.checkNotNullEmpty("foo", "bar"));
    }

    @Test
    public void testCheckNotNullEmptyInputEmptyStringThrowsException() {
        thrown.expect(IllegalArgumentException.class);
        EagleEyeCoreUtils.checkNotNullEmpty("", "bar");
        // Method is not expected to return due to exception thrown
    }

    @Test
    public void testCheckNotNullEmptyInputSpaceThrowsException() {
        thrown.expect(IllegalArgumentException.class);
        EagleEyeCoreUtils.checkNotNullEmpty(" ", "bar");
        // Method is not expected to return due to exception thrown
    }

    @Test
    public void testCheckNotNullEmptyInputNullThrowsException() {
        thrown.expect(IllegalArgumentException.class);
        EagleEyeCoreUtils.checkNotNullEmpty(null, "bar");
        // Method is not expected to return due to exception thrown
    }

    @Test
    public void testCheckNotNull() {
        Assertions.assertEquals("", EagleEyeCoreUtils.checkNotNull("", "bar"));
        Assertions.assertEquals(" ", EagleEyeCoreUtils.checkNotNull(" ", "bar"));
        Assertions.assertEquals("foo",
                EagleEyeCoreUtils.checkNotNull("foo", "bar"));
    }

    @Test
    public void testCheckNotNullThrowsException() {
        thrown.expect(IllegalArgumentException.class);
        EagleEyeCoreUtils.checkNotNull(null, "bar");
        // Method is not expected to return due to exception thrown
    }

    @Test
    public void testDefaultIfNull() {
        Assertions.assertEquals("", EagleEyeCoreUtils.defaultIfNull("", "bar"));
        Assertions.assertEquals(" ", EagleEyeCoreUtils.defaultIfNull(" ", "bar"));
        Assertions.assertEquals("bar",
                EagleEyeCoreUtils.defaultIfNull(null, "bar"));
        Assertions.assertEquals("foo",
                EagleEyeCoreUtils.defaultIfNull("foo", "bar"));
    }

    @Test
    public void testIsNotBlank() {
        Assertions.assertFalse(EagleEyeCoreUtils.isNotBlank(""));
        Assertions.assertFalse(EagleEyeCoreUtils.isNotBlank(" "));
        Assertions.assertFalse(EagleEyeCoreUtils.isNotBlank(null));

        Assertions.assertTrue(EagleEyeCoreUtils.isNotBlank("foo"));
    }

    @Test
    public void testIsNotEmpty() {
        Assertions.assertFalse(EagleEyeCoreUtils.isNotEmpty(""));
        Assertions.assertFalse(EagleEyeCoreUtils.isNotEmpty(null));

        Assertions.assertTrue(EagleEyeCoreUtils.isNotEmpty(" "));
        Assertions.assertTrue(EagleEyeCoreUtils.isNotEmpty("foo"));
    }

    @Test
    public void testTrim() {
        Assertions.assertNull(EagleEyeCoreUtils.trim(null));

        Assertions.assertEquals("", EagleEyeCoreUtils.trim(""));
        Assertions.assertEquals("", EagleEyeCoreUtils.trim(" "));
        Assertions.assertEquals("foo", EagleEyeCoreUtils.trim("foo"));
        Assertions.assertEquals("foo", EagleEyeCoreUtils.trim("foo "));
        Assertions.assertEquals("foo", EagleEyeCoreUtils.trim(" foo"));
        Assertions.assertEquals("foo", EagleEyeCoreUtils.trim(" foo "));
        Assertions.assertEquals("f o o", EagleEyeCoreUtils.trim(" f o o "));
    }

    @Test
    public void testSplit() {
        Assertions.assertNull(EagleEyeCoreUtils.split(null, 'a'));

        Assertions.assertArrayEquals(new String[0],
                EagleEyeCoreUtils.split("", ','));
        Assertions.assertArrayEquals(new String[]{"foo", "bar", "baz"},
                EagleEyeCoreUtils.split("foo,bar,baz", ','));
    }

    @Test
    public void testAppendWithBlankCheck() {
        Assertions.assertEquals("bar", EagleEyeCoreUtils.appendWithBlankCheck(
                null, "bar", new StringBuilder()).toString());
        Assertions.assertEquals("foo", EagleEyeCoreUtils.appendWithBlankCheck(
                "foo", "bar", new StringBuilder()).toString());
    }

    @Test
    public void testAppendWithNullCheck() {
        Assertions.assertEquals("bar", EagleEyeCoreUtils.appendWithNullCheck(
                null, "bar", new StringBuilder()).toString());
        Assertions.assertEquals("foo", EagleEyeCoreUtils.appendWithNullCheck(
                "foo", "bar", new StringBuilder()).toString());
    }

    @Test
    public void testAppendLog() {
        Assertions.assertEquals("foo bar baz foo", EagleEyeCoreUtils.appendLog(
                "foo\nbar\rbaz,foo", new StringBuilder(), ',').toString());
        Assertions.assertEquals("", EagleEyeCoreUtils.appendLog(
                null, new StringBuilder(), ',').toString());
    }

    @Test
    public void testFormatTime() {
        Assertions.assertEquals("2019-06-15 12:13:14.000",
                EagleEyeCoreUtils.formatTime(1560600794000L - TimeZone.getDefault().getRawOffset()));
    }

    @Test
    public void testGetSystemProperty() {
        Assertions.assertNull(EagleEyeCoreUtils.getSystemProperty(null));
        Assertions.assertNull(EagleEyeCoreUtils.getSystemProperty("foo"));
    }

    @Test
    public void testGetSystemPropertyForLong() {
        Assertions.assertEquals(2L,
                EagleEyeCoreUtils.getSystemPropertyForLong(null, 2L));
    }

    @Test
    public void testIsHexNumeric() {
        Assertions.assertTrue(EagleEyeCoreUtils.isHexNumeric('2'));
        Assertions.assertTrue(EagleEyeCoreUtils.isHexNumeric('b'));

        Assertions.assertFalse(EagleEyeCoreUtils.isHexNumeric('z'));
        Assertions.assertFalse(EagleEyeCoreUtils.isHexNumeric('%'));
    }

    @Test
    public void testIsNumeric() {
        Assertions.assertTrue(EagleEyeCoreUtils.isNumeric('2'));

        Assertions.assertFalse(EagleEyeCoreUtils.isNumeric('b'));
        Assertions.assertFalse(EagleEyeCoreUtils.isNumeric('%'));
    }
}
