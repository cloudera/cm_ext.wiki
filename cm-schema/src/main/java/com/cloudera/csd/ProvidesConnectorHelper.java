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
package com.cloudera.csd;

import com.cloudera.csd.descriptors.ConnectorProviderDescriptor;
import com.cloudera.csd.descriptors.LegacyProvidesDfs;
import com.cloudera.csd.descriptors.LegacyProvidesKms;
import com.cloudera.csd.descriptors.ProvidesDfs;
import com.cloudera.csd.descriptors.ProvidesKms;
import com.cloudera.csd.descriptors.ServiceDescriptor;

public class ProvidesConnectorHelper {

  /**
   * Get ProvidesDfs in a backward compatible way
   * @return LegacyProvidesDfs is returned until we remove that
   */
  public static LegacyProvidesDfs getProvidesDfs(ServiceDescriptor descriptor) {
    ProvidesDfs providesDfs = getProvidesConnector(descriptor, ProvidesDfs.class);
    return providesDfs == null ? descriptor.getProvidesDfs() : providesDfs;
  }

  /**
   * Get ProvidesKms in a backward compatible way
   * @return LegacyProvidesKms is returned until we remove that
   */
  public static LegacyProvidesKms getProvidesKms(ServiceDescriptor descriptor) {
    ProvidesKms providesKms = getProvidesConnector(descriptor, ProvidesKms.class);
    return providesKms == null ? descriptor.getProvidesKms() : providesKms;
  }

  /**
   * Helper to extract the ProvidesXxx interfaces in a backward compatible way.
   * Looks for the new 'providesConnectors' descriptor first, if that is not declared
   * then looks up the legacy interfaces.
   */
  @SuppressWarnings("unchecked")
  public static <T extends ConnectorProviderDescriptor> T getProvidesConnector(
      ServiceDescriptor descriptor, Class<T> clazz) {
    if (descriptor.getProvidesConnectors() == null) {
      return null;
    }
    return (T) descriptor.getProvidesConnectors().stream()
        .filter(c -> clazz.isAssignableFrom(c.getClass()))
        .findFirst()
        .orElse(null);
  }
}
