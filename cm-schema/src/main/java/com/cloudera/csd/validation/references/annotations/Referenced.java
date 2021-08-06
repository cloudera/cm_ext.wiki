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
package com.cloudera.csd.validation.references.annotations;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.*;

import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * Indicates the descriptor can be referenced
 * in another property. Unless otherwise specified,
 * the name of the reference is provided by the
 * {@link com.cloudera.csd.validation.references.annotations.Named}
 * annotation.
 */
@Inherited
@Target({ TYPE })
@Retention(RUNTIME)
public @interface Referenced {

  /**
   * The reference type.
   */
  ReferenceType type();

  /**
   * If the bean is not Named, this specifies
   * a hardcoded name or list of names.
   */
  String[] as() default {};

  /**
   * Only valid when using {@link #as()}: this allows choosing the method used
   * to produce the actual names of the generated references.
   * Default is HARDCODED_NAMES: each String is the literal name of a reference.
   * If using PROPERTY_NAMES, then the String value in {@link #as()} is used as
   * a property name, and the property value is used as the name: if the property
   * is a bean then @Named is also honored.
   */
  ReferenceNamingMode asNamingMode() default ReferenceNamingMode.HARDCODED_NAMES;

  enum ReferenceNamingMode {
    HARDCODED_NAMES,
    PROPERTY_NAMES
  }
}
