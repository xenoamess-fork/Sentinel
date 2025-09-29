/*
 * Copyright 1999-2019 Alibaba Group Holding Ltd.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.alibaba.csp.sentinel.trust.auth.condition.matcher;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * @author lwj
 * @since 2.0.0
 */
public class StringMatcherTest {

    @Test
    public void testExactMatch() {
        StringMatcher stringMatcher = new StringMatcher("Abc", StringMatcher.MatcherType.EXACT, true);
        Assertions.assertTrue(stringMatcher.match("abc"));
        Assertions.assertFalse(stringMatcher.match("abcd"));

        stringMatcher = new StringMatcher("Abc", StringMatcher.MatcherType.EXACT, false);
        Assertions.assertTrue(stringMatcher.match("Abc"));
        Assertions.assertFalse(stringMatcher.match("abc"));
        Assertions.assertFalse(stringMatcher.match("abcd"));
    }

    @Test
    public void testPrefixMatch() {
        StringMatcher stringMatcher = new StringMatcher("Abc", StringMatcher.MatcherType.PREFIX, true);
        Assertions.assertTrue(stringMatcher.match("abc"));
        Assertions.assertTrue(stringMatcher.match("abcd"));
        Assertions.assertFalse(stringMatcher.match("acdd"));

        stringMatcher = new StringMatcher("Abc", StringMatcher.MatcherType.PREFIX, false);
        Assertions.assertTrue(stringMatcher.match("Abc"));
        Assertions.assertTrue(stringMatcher.match("Abcd"));
        Assertions.assertFalse(stringMatcher.match("abc"));
        Assertions.assertFalse(stringMatcher.match("abcd"));
    }

    @Test
    public void testSuffixMatch() {
        StringMatcher stringMatcher = new StringMatcher("Abc", StringMatcher.MatcherType.SUFFIX, true);
        Assertions.assertTrue(stringMatcher.match("abc"));
        Assertions.assertTrue(stringMatcher.match("1abc"));
        Assertions.assertFalse(stringMatcher.match("1acd"));

        stringMatcher = new StringMatcher("Abc", StringMatcher.MatcherType.SUFFIX, false);
        Assertions.assertTrue(stringMatcher.match("Abc"));
        Assertions.assertTrue(stringMatcher.match("1Abc"));
        Assertions.assertFalse(stringMatcher.match("1abc"));
        Assertions.assertFalse(stringMatcher.match("1abcd"));
    }

    @Test
    public void testContainMatch() {
        StringMatcher stringMatcher = new StringMatcher("Abc", StringMatcher.MatcherType.CONTAIN, true);
        Assertions.assertTrue(stringMatcher.match("1abc1"));
        Assertions.assertTrue(stringMatcher.match("abc"));
        Assertions.assertFalse(stringMatcher.match("1acd1"));

        stringMatcher = new StringMatcher("Abc", StringMatcher.MatcherType.CONTAIN, false);
        Assertions.assertTrue(stringMatcher.match("Abc"));
        Assertions.assertTrue(stringMatcher.match("1Abc1"));
        Assertions.assertFalse(stringMatcher.match("1abc1"));
        Assertions.assertFalse(stringMatcher.match("1abcd1"));
    }

    @Test
    public void testRegexMatch() {
        StringMatcher stringMatcher = new StringMatcher("A.c", StringMatcher.MatcherType.REGEX, true);
        Assertions.assertTrue(stringMatcher.match("amc"));
        Assertions.assertTrue(stringMatcher.match("abc"));
        Assertions.assertFalse(stringMatcher.match("acd"));

        stringMatcher = new StringMatcher("A.c", StringMatcher.MatcherType.REGEX, false);
        Assertions.assertTrue(stringMatcher.match("Abc"));
        Assertions.assertTrue(stringMatcher.match("A*c"));
        Assertions.assertFalse(stringMatcher.match("abc"));
        Assertions.assertFalse(stringMatcher.match("1abcd1"));
    }
}