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

import com.cloudera.csd.descriptors.generators.ConfigEntry;
import com.cloudera.csd.validation.references.annotations.AvailableSubstitutions;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referenced;

import java.util.List;

import javax.validation.Valid;

import org.hibernate.validator.constraints.NotBlank;

/**
 * Describes the logging setup for a role type.
 *
 * When this descriptor is present: a role log is setup, standard logging parameters
 * are added automatically, and associated substitutions vars are available in the SDL.
 *
 * When this descriptor is absent, no parameters are automatically added, and no logging
 * is setup for the role type.
 */
@Referenced(
    type = ReferenceType.PARAMETER,
    as = {
        "log_dir",
        // these are only avail when loggingType is LOG4J or LOGBACK
        "log_threshold", "max_log_size", "max_log_backup_index",
        // these are only avail when loggingType is GLOG
        "glog_logbuflevel", "glog_maxlogsize", "glog_minloglevel", "glog_verbose"
    })
public interface LoggingDescriptor {

  /**
   * The directory should have mode of 0755.
   *
   * @return the directory path containing all relevant log files
   */
  @NotBlank
  String getDir();

  /**
   * Filename of the log file.
   *
   * @return the filename
   */
  @NotBlank
  @AvailableSubstitutions(type={PARAMETERS, HOST, GROUP, USER})
  String getFilename();

  /**
   * Optional. Filename of the logging configuration file. If not specified,
   * uses a default file name as specified in {@link CsdLoggingType}.
   *
   * @return the filename
   */
  String getConfigFilename();

  /**
   * Whether the directory should be exposed in CM UI for modification.
   *
   * @return true to be modifiable. Defaults to false.
   */
  boolean isModifiable();

  /**
   * Logging type used by the entity using this descriptor.
   */
  CsdLoggingType getLoggingType();

  /**
   * Used as the property name of the log directory parameter while emitting
   * it in config files. If not specified, then "log_dir" is used.
   */
  String getConfigName();

  /**
   * Emitted after parameter configs, before safety valves.
   */
  @Valid
  List<ConfigEntry> getAdditionalConfigs();
}
