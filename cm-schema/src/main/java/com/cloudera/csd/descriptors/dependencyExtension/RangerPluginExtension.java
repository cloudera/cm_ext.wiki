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
package com.cloudera.csd.descriptors.dependencyExtension;

import com.cloudera.csd.descriptors.InterfaceStability;
import com.cloudera.csd.validation.references.annotations.ActivatesExtensions;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referenced;
import com.cloudera.csd.validation.references.annotations.Referencing;
import com.fasterxml.jackson.annotation.JsonValue;
import com.google.common.base.CaseFormat;

import org.hibernate.validator.constraints.NotBlank;

/**
 * This extension enables configuring a Ranger Plugin on this service.
 * Producing all the ranger plugin config files is responsibility of the CSD, and
 * can be done via the usual ConfigWriter definitions.
 * CM will additionally provide values for variables that can be used in
 * substitutions as necessary to produce ranger configs.
 * Provided variables: ${ranger_rest_url}, ${solr_audit_collection},
 * ${ranger_base_audit_url} and ${ranger_repo_name}
 */
@Referenced(type = ReferenceType.PARAMETER, as = {
    RangerPluginExtension.RANGER_REST_URL_VAR,
    RangerPluginExtension.SOLR_AUDIT_COLL_VAR,
    RangerPluginExtension.RANGER_BASE_AUDIT_URL_VAR,
    RangerPluginExtension.RANGER_REPO_NAME_VAR,
    RangerPluginExtension.RANGER_HDFS_AUDIT_ENABLE_VAR
})
@InterfaceStability.Unstable
@ActivatesExtensions(ClusterInfoExtension.class)
public interface RangerPluginExtension extends DependencyExtension {

  String RANGER_REST_URL_VAR = "ranger_rest_url";
  String SOLR_AUDIT_COLL_VAR = "solr_audit_collection";
  String RANGER_BASE_AUDIT_URL_VAR = "ranger_base_audit_url";
  String RANGER_HDFS_AUDIT_ENABLE_VAR = "ranger_hdfs_audit_enable";

  /**
   * Name of the variable that will receive the name of the policy repository
   * in Ranger that this service will use. (a.k.a. "service name" in Ranger)
   */
  String RANGER_REPO_NAME_VAR = "ranger_repo_name";

  /**
   * This should match one of the known plugin types.
   * Check Ranger documentation for more information.
   */
  @NotBlank
  String getPluginType();

  /**
   * Optional name of a parameter that acts as a switch to enable/disable
   * secure ZooKeeper connections: the parameter must be service-level.
   * If not specified, only non-TLS connections will be used.
   */
  @Referencing(type = ReferenceType.PARAMETER)
  String getSecureZkParameter();

  /**
   * Enables special lookup behavior that allows searching for a
   * non-dependency Ranger service in the cluster
   * Optional. Defaults to {@link LookupStrategy#DEPENDENCY_CHAIN}
   */
  LookupStrategy getLookupStrategy();

  /**
   * Define the strategy for repository usage.
   * If unspecified, SHARED is the default.
   * Cloudera Manager generates the repository name: the name will be provided in a
   * CSD variable (see {@link #RANGER_REPO_NAME_VAR})
   */
  RepositoryStrategy getRepositoryStrategy();

  enum RepositoryStrategy {
    /**
     * All instances of this service will share one single repository in Ranger.
     * Additionally if Ranger is on a base cluster, all compute clusters using
     * the base Ranger will share the same repository.
     */
    SHARED,

    /**
     * Within a cluster, one repository per Ranger plugin type will be used.
     * The repository name is derived from cluster name and plugin type.
     * This allows a consistent naming that can be easily reproduced, useful in
     * compute scenarios where a repository lifetime survives the compute cluster.
     */
    UNIQUE_PER_TYPE,

    /**
     * Each instance of this service will have a dedicated repository in Ranger.
     * The repository name is derived from cluster name and service name.
     */
    UNIQUE_PER_SERVICE;

    @JsonValue
    public String toJson() {
      return CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name());
    }
  }
}
