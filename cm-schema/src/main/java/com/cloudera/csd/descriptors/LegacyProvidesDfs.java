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
package com.cloudera.csd.descriptors;

import static com.cloudera.csd.validation.references.annotations.SubstitutionType.*;
import static com.cloudera.csd.validation.references.annotations.SubstitutionType.CM_INTERNAL_URL;

import com.cloudera.csd.validation.references.annotations.AvailableSubstitutions;

import java.util.Map;

import org.hibernate.validator.constraints.NotBlank;

/**
 * Indicates that the service can provide distributed file system capabilities,
 * and can act as replacements of HDFS.
 */
@Deprecated
public interface LegacyProvidesDfs {

  /**
   * The complete file system URI including the scheme and authority.
   *
   * @return the URI
   */
  @NotBlank
  @AvailableSubstitutions(type={PARAMETERS})
  public String getFileSystemUri();

  /**
   * The URL for the WebHDFS interface to the file system.
   *
   * @return the URL
   */
  @AvailableSubstitutions(type={PARAMETERS})
  public String getWebInterface();

  /**
   * The role name which has the privilege to perform storage operations.
   *
   * @return the roleName
   */
  public String getRoleName();

  public interface StorageOperationsInvocationDescriptor {
    /**
     * Define environment variables. Using references in values is allowed: the
     * substitutions are sourced from the context of the role indicated by {@link #getRoleName()}.
     * @return
     */
    @AvailableSubstitutions(type={PARAMETERS, HOST, GROUP, USER, CM_URL, CM_INTERNAL_URL})
    Map<String, String> getEnvironmentVariables();
  }

  /**
   * Optional. Allows to control implementation aspects of how the hdfs.sh script is invoked.
   * Notably, the hdfs.sh script is invoked for 'mkdir' operations.
   * @return
   */
  StorageOperationsInvocationDescriptor getStorageOperationsInvocation();
}
