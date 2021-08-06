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

import com.cloudera.csd.validation.references.annotations.Named;
import com.cloudera.csd.validation.references.annotations.Referenced;
import com.cloudera.csd.validation.references.naming.NameMapping;
import com.google.common.collect.Lists;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

import javax.annotation.Nullable;

import org.apache.commons.beanutils.PropertyUtils;
import org.springframework.util.ReflectionUtils;

public final class ReferencesHelper {

  private ReferencesHelper() {}

  static String extractEffectiveName(Object obj, Named named) {
    String effectiveName = ReflectionHelper.propertyValueByName(obj, named.value(), String.class);
    Class<? extends NameMapping> mappingClass = named.namedBy();
    try {
      Constructor<? extends NameMapping> ctor = mappingClass.getConstructor();
      ReflectionUtils.makeAccessible(ctor);
      NameMapping mapping = ctor.newInstance();
      effectiveName = mapping.apply(effectiveName);
    } catch (NoSuchMethodException | IllegalAccessException | InstantiationException | InvocationTargetException e) {
      throw new RuntimeException(e);
    }
    return effectiveName;
  }

  static String[] extractReferencedAsNames(Object obj, Referenced referenced) {
    if (referenced.asNamingMode() == Referenced.ReferenceNamingMode.HARDCODED_NAMES) {
      return referenced.as();
    }
    if (referenced.asNamingMode() == Referenced.ReferenceNamingMode.PROPERTY_NAMES) {
      List<String> effectiveNames = Lists.newArrayList();
      for (String propName : referenced.as()) {
        Object propValue = propertyValueByName(obj, propName, String.class);
        if (propValue == null) {
          // "as" references a missing property, probably optional
          continue;
        }
        Named named = ReflectionHelper.findAnnotation(propValue.getClass(), Named.class);
        if (named != null) {
          effectiveNames.add(extractEffectiveName(propValue, named));
        } else {
          effectiveNames.add(propValue.toString());
        }
      }
      return effectiveNames.toArray(new String[0]);
    }
    throw new IllegalStateException("Unknown ReferenceNamingMode: " + referenced.asNamingMode());
  }

  /**
   * This is a close copy of {@link ReflectionHelper#propertyValueByName(Object, String, Class)}
   * The critical difference is allowing for the property to not exist.
   */
  @Nullable
  private static <T> T propertyValueByName(Object targetObject, String propertyName, Class<T> clazz) {
    try {
      PropertyDescriptor desc = PropertyUtils.getPropertyDescriptor(targetObject, propertyName);
      if (desc == null) {
        return null;
      }
      Object result = ReflectionHelper.invokeMethod(desc.getReadMethod(), targetObject);
      return (T)result;
    } catch (IllegalAccessException e) {
      throw new IllegalStateException("Could not invoke " + propertyName, e);
    } catch (InvocationTargetException e) {
      throw new IllegalStateException("Could not invoke " + propertyName, e);
    } catch (NoSuchMethodException e) {
      throw new IllegalStateException("Could not invoke " + propertyName, e);
    }
  }
}
