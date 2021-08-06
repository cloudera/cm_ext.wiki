// Licensed to Cloudera, Inc. under one
// or more contributor license agreements.  See the NOTICE file
// distributed with this work for additional information
// regarding copyright ownership.  Cloudera, Inc. licenses this file
// to you under the Apache License, Version 2.0 (the
// "License"); you may not use this file except in compliance
// with the License.  You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.
package com.cloudera.csd.validation.references.components;

import static org.junit.Assert.*;

import com.cloudera.csd.validation.references.annotations.Named;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referenced;
import com.cloudera.csd.validation.references.naming.NameMapping;

import org.junit.Test;

public class ReferencesHelperTest {

  @Named
  @Referenced(
      type = ReferenceType.PARAMETER,
      asNamingMode = Referenced.ReferenceNamingMode.HARDCODED_NAMES,
      as = {"v1", "v2"})
  public class N1 {
    public String getName() {
      return "n1";
    }
  }

  public static class TestNameMapping implements NameMapping {
    @Override
    public String apply(String s) {
      return "test:" + s;
    }
  }

  @Named(namedBy = TestNameMapping.class)
  @Referenced(
      type = ReferenceType.PARAMETER,
      asNamingMode = Referenced.ReferenceNamingMode.PROPERTY_NAMES,
      as = {"refName", "refBean"})
  public class N2 {
    public String getName() {
      return "n2";
    }

    public String getRefName() {
      return "ref1";
    }

    public N1 getRefBean() {
      return new N1();
    }
  }

  @Test
  public void testEffectiveName() {
    assertEquals("n1",
        ReferencesHelper.extractEffectiveName(new N1(), N1.class.getAnnotation(Named.class)));
    assertEquals("test:n2",
        ReferencesHelper.extractEffectiveName(new N2(), N2.class.getAnnotation(Named.class)));
  }

  @Test
  public void testReferencedNames() {
    assertArrayEquals(new String[] {"v1", "v2"},
        ReferencesHelper.extractReferencedAsNames(new N1(), N1.class.getAnnotation(Referenced.class)));
    assertArrayEquals(new String[] {"ref1", "n1"},
        ReferencesHelper.extractReferencedAsNames(new N2(), N2.class.getAnnotation(Referenced.class)));
  }
}