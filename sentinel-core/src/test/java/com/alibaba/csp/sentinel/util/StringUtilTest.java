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
package com.alibaba.csp.sentinel.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StringUtilTest {

  @Test
  public void testCapitalize() {
    Assertions.assertNull(StringUtil.capitalize(null));
    Assertions.assertEquals("Foo", StringUtil.capitalize("foo"));
  }

  @Test
  public void testEqualsIgnoreCase() {
    Assertions.assertFalse(StringUtil.equalsIgnoreCase("", "BCCC"));
    Assertions.assertFalse(StringUtil.equalsIgnoreCase(null, ""));
    Assertions.assertTrue(StringUtil.equalsIgnoreCase("", ""));
    Assertions.assertTrue(StringUtil.equalsIgnoreCase("BcCc", "BCCC"));
    Assertions.assertTrue(StringUtil.equalsIgnoreCase(null, null));
  }

  @Test
  public void testEquals() {
    Assertions.assertFalse(StringUtil.equals(null, ""));
    Assertions.assertFalse(StringUtil.equals("\"", "\"#\"\"\"\"\"\""));
    Assertions.assertTrue(StringUtil.equals(null, null));
  }

  @Test
  public void testIsBlank() {
    Assertions.assertFalse(StringUtil.isBlank("!!!!"));
    Assertions.assertTrue(StringUtil.isBlank(null));
    Assertions.assertTrue(StringUtil.isBlank("\n\n"));
    Assertions.assertTrue(StringUtil.isBlank(""));
  }

  @Test
  public void testIsEmpty() {
    Assertions.assertFalse(StringUtil.isEmpty("bar"));
    Assertions.assertTrue(StringUtil.isEmpty(""));
  }

  @Test
  public void testIsNotBlank() {
    Assertions.assertFalse(StringUtil.isNotBlank(""));
    Assertions.assertTrue(StringUtil.isNotBlank("\"###"));
  }

  @Test
  public void testIsNotEmpty() {
    Assertions.assertFalse(StringUtil.isNotEmpty(""));
    Assertions.assertTrue(StringUtil.isNotEmpty("foo"));
  }

  @Test
  public void testTrim() {
    Assertions.assertNull(StringUtil.trim(null));
    Assertions.assertEquals("", StringUtil.trim(""));
    Assertions.assertEquals("foo", StringUtil.trim("foo  "));
  }

  @Test
  public void testTrimToEmpty() {
    Assertions.assertEquals("", StringUtil.trimToEmpty(""));
    Assertions.assertEquals("", StringUtil.trimToEmpty(null));
  }

}
