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

/**
 * Describes an internal CM user created for a CSD role.
 * The control script for the role will receive 2 env vars
 * containing the credentials: these are currently available
 * <b>only on role start</b>.
 */
public interface InternalCmUserDescriptor {

  /** Name of env var receiving the 'username' */
  String CM_USERNAME = "CM_USER";
  /** Name of env var receiving the 'password' */
  String CM_PASSWORD = "CM_PASSWORD";

  /** User role type, indicating the privileges the internal user has. */
  InternalCmUserRole getUserRole();
}
