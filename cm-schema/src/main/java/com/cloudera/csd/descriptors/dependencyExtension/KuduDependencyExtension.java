// Copyright (c) 2021 Cloudera, Inc. All rights reserved.
package com.cloudera.csd.descriptors.dependencyExtension;

import com.cloudera.csd.descriptors.InterfaceStability;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referenced;

@Referenced(type = ReferenceType.PARAMETER, as = {
    KuduDependencyExtension.KUDU_MASTER_ADDRESSES
})
@InterfaceStability.Unstable
public interface KuduDependencyExtension extends DependencyExtension {
  String KUDU_MASTER_ADDRESSES = "kudu_master_addresses";

  /**
   * Enables special lookup behavior that allows searching for a
   * non-dependency Kudu service in the cluster
   * Optional. Defaults to {@link LookupStrategy#DEPENDENCY_CHAIN}
   */
  LookupStrategy getLookupStrategy();
}
