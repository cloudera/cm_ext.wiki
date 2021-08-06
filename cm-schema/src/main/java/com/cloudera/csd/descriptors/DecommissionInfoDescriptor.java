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

import com.cloudera.csd.validation.references.annotations.IncludeAdditionalReferences;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referencing;

import org.hibernate.validator.constraints.NotBlank;

/**
 * Descriptor that optionally defines the de- or recommission behaviour for a service.
 * The general process is looking like this:
 * - the minimum requirement is a service having one or more management role and any number of
 *   worker roles
 * - the management role is keeping track of the workers' state
 * - a worker can be decommissioned from service via the management role
 * - a worker can be put to maintenance mode via the management role
 * - maintenance mode is a state where the role is stopped, but expected to get back into service
 *   either after a defined period of time or via recommissioning it. The time period can be
 *   infinite.
 * - recommission will put the worker role back to service via the management role
 * - both of the decommission and setting maintenance mode steps can be monitored in some way
 *   optionally, in this case the status change is done when the monitor returns with success,
 *   until that the role is in busy state
 * - if no monitoring defined, then successful return of the state changing command means that the
 *   worker is in the new state
 * - if either the command or the monitor fails, the state change is not fulfilled, and the role
 *   gets back to the previous state where it was. State is maintained in Cloudera Manager, and
 *   should be maintained by the management role as well.
 */
@IncludeAdditionalReferences("managementRoleType")
public interface DecommissionInfoDescriptor {

  /**
   * The primary role type of the service that handles decommission and against which the commands
   * will run.
   * @return the type of the primary decommission handler role
   */
  @NotBlank
  @Referencing(type = ReferenceType.ROLE)
  String getManagementRoleType();

  /**
   * The role type of the service workers that can be decommissioned.
   * @return the worker role type of the service
   */
  @NotBlank
  @Referencing(type = ReferenceType.ROLE)
  String getWorkerRoleType();

  /**
   * The command that can be called on the master to decommission a worker role.
   * @return the command name
   */
  @NotBlank
  @Referencing(type = ReferenceType.ROLE_COMMAND)
  String getDecommissionCommandName();

  /**
   * The command for monitoring the decommission progress.
   * Optional: if not specified, it is assumed that the role is decommissioned when the
   *           decommission command returned.
   * @return the command name
   */
  @Referencing(type = ReferenceType.ROLE_COMMAND)
  String getMonitorDecommissionCommandName();

  /**
   * The command that can be called on the master to recommission a worker role.
   * @return the command name
   */
  @NotBlank
  @Referencing(type = ReferenceType.ROLE_COMMAND)
  String getRecommissionCommandName();

  /**
   * By default recommission first starts the worker role, then calls the recommission command on
   * the management role, if this property is set to true, then the worker is started after the
   * recommission command was called.
   * This property does not have any effect if startWorkerDuringRecommission property is not set
   * to true, as in this case recommission does not start the recommissioned role.
   * @return the boolean property startWorkerAfterRecommissionCommandCalled
   */
  boolean isStartWorkerAfterRecommissionCommandCalled();

  /**
   * Recommission by default does not start the decommissioned roles.
   * In order to start the role during recommission this property has to be set to true.
   * Start can happen before or after the recommission command is running, this part of the
   * behaviour is defined by the startWorkerAfterRecommissionCommandCalled property.
   * @return whether to start the recommissioning roles, or just recommission them.
   * @see #isStartWorkerAfterRecommissionCommandCalled()
   */
  boolean isStartWorkerDuringRecommission();

  /**
   * The command that can be called on the master to put a worker role into maintenance mode.
   * Optional: if not specified, set maintenance mode command is omitted for the service.
   * @return the command name
   */
  @Referencing(type = ReferenceType.ROLE_COMMAND)
  String getMaintenanceCommandName();

  /**
   * The command for monitoring the progress of putting the worker into maintenance mode.
   * Optional: if not specified, it is assumed that the role is in maintenance mode when the
   * maintenance command returned. In case Maintenance command is not defined this property does
   * not have any effect.
   * @return the command name
   */
  @Referencing(type = ReferenceType.ROLE_COMMAND)
  String getMonitorMaintenanceCommandName();

  /**
   * Boolean to decide whether the commission commands should run as a non-exclusive command, that
   * allows other commands to run at the same time on the management role while decommission
   * is running.
   * The default is to run commands exclusively on the management role.
   * @return true if the command should run non-exclusively.
   */
  boolean isNonExclusiveExecutionAllowed();
}
