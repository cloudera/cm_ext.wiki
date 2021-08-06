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

import com.cloudera.csd.descriptors.parameters.DbTypeParameter;
import com.cloudera.csd.descriptors.parameters.PasswordParameter;
import com.cloudera.csd.descriptors.parameters.PortNumberParameter;
import com.cloudera.csd.descriptors.parameters.StringParameter;
import com.cloudera.csd.validation.references.annotations.IncludeAdditionalReferences;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referenced;
import com.cloudera.csd.validation.references.annotations.Referenced.ReferenceNamingMode;
import com.cloudera.csd.validation.references.annotations.Referencing;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

/**
 * Allows configuration of a database to be used by this service.
 * Using this descriptor will allow automatic integration with the
 * CM database specific UI in the 'Add service' wizard.
 *
 * Parameters for the DB will be automatically created and matching variables
 * will be made available. Also, all parameters will implicitly have
 * 'configurableInWizard' set to true.
 */
@Referenced(
    type = ReferenceType.PARAMETER,
    asNamingMode = ReferenceNamingMode.PROPERTY_NAMES,
    as = {
        "dbTypeParameter",
        "dbNameParameter",
        "dbHostParameter",
        "dbPortParameter",
        "dbUserParameter",
        "dbPasswordParameter",
        "jdbcUrlOverrideParameter"
    })
@IncludeAdditionalReferences("preferredColocationWithRole")
public interface DatabaseDescriptor {

  @NotNull
  @Valid
  DbTypeParameter getDbTypeParameter();

  @NotNull
  @Valid
  StringParameter getDbNameParameter();

  @NotNull
  @Valid
  StringParameter getDbHostParameter();

  /**
   * Optional port parameter. When omitted, it is assumed
   * that the dbHostParameter can be used to specify "host:port"
   */
  @Valid
  PortNumberParameter getDbPortParameter();

  @NotNull
  @Valid
  StringParameter getDbUserParameter();

  @NotNull
  @Valid
  PasswordParameter getDbPasswordParameter();

  /**
   * Optional parameter. The Jdbc Url override acts like a "safety valve"
   * allowing end users to override the CM-generated URL, in case they need
   * to inject special configs as part of the URL.
   * It is recommended to label the parameter with this format:
   * "Xxxx Database JDBC URL Override"
   */
  @Valid
  StringParameter getJdbcUrlOverrideParameter();

  /**
   * If specified, the preferred database host will be preset with the hostname
   * corresponding with an instance of this role (type).
   *
   * @return role name
   */
  @Referencing(type = ReferenceType.ROLE)
  String getPreferredColocationWithRole();
}
