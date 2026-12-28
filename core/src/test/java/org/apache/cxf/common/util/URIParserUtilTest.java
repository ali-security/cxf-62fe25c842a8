/**
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements. See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership. The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied. See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package org.apache.cxf.common.util;


import org.junit.Assert;
import org.junit.Test;

public class URIParserUtilTest extends Assert {
    @Test
    public void testGetPackageName() throws Exception {
        assertEquals("com.iona.cxf", URIParserUtil.getPackageName("http://www.cxf.iona.com"));
        assertEquals("com.iona._class", URIParserUtil.getPackageName("urn://www.class.iona.com"));
        // a leading character that is not valid anywhere in an identifier must not survive
        assertEquals("org.apache.cxf.__a.__b.__",
                URIParserUtil.getPackageName("http://cxf.apache.org/\"a/;b/{"));
        assertEquals("org.apache.cxf.__a.__b.__",
                URIParserUtil.parsePackageName("http://cxf.apache.org/\"a/;b/{", null));
    }
}
