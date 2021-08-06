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

import com.fasterxml.jackson.annotation.JsonValue;
import com.google.common.base.CaseFormat;

import javax.validation.constraints.Min;

/**
 * Describes the CDH compatibility requirements.
 */
public interface CompatibilityDescriptor {

  /**
   * A range of versions for the dependent software.
   * Both the min and max are optional.
   */
  public interface VersionRange {

    /**
     * The full version string in the format of major.minor.micro. For compatibility,
     * specifying just the major version e.g. "4" is interpreted as "4.0.0".
     * <p>
     * The minimum version itself is included in the range
     *
     * @return the minimum version of the range
     */
    String getMin();

    /**
     * The full version string in the format of major.minor.micro. For compatibility,
     * specifying just the major version e.g. "4" is interpreted as the next major
     * version, i.e. "5.0.0".
     * <p>
     * The maximum version itself is excluded from the range
     *
     * @return the maximum version of the range
     */
    String getMax();
  }

  /**
   * Describes compatibility with other revisions of this CSD.
   * When authoring a new revision, advertise a higher generation
   * if the new revision introduces changes that are
   * incompatible with older revisions. If a generation
   * is not specified, it defaults to 1.
   */
  @Min(1)
  Long getGeneration();

  /**
   * Describes the compatible versions of the CDH cluster.
   * This is optional and if not specified, the CSD will
   * be available for all versions of CDH.
   */
  VersionRange getCdhVersion();

  enum PlatformType {
    /**
     * Identifies the public cloud platform.
     */
    PUBLIC_CLOUD,
    /**
     * Identifies a on-premises data center platform, which might include
     * private cloud for recent releases.
     */
    DATA_CENTER;

    @JsonValue
    public String toJson() {
      return CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name());
    }
  }

  /**
   * The entire CSD can be specific for a particular platform.
   * When this is specified, Cloudera Manager will only load the CSD in context
   * of the correct environment matching the indicated platform.
   * In other words, to make some parameters or configs conditional based on the
   * platform, different CSDs are needed.
   * @since 7.1.5
   */
  PlatformType getPlatform();
}
