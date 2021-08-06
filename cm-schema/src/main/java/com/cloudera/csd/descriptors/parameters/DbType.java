package com.cloudera.csd.descriptors.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import com.google.common.base.CaseFormat;

/**
 * Types of database configurable in Cloudera Manager.
 */
public enum DbType {
  MYSQL, POSTGRESQL, ORACLE;

  @JsonValue
  public String toJson() {
    return name().toLowerCase();
  }

  public static DbType fromJson(String json) {
    return valueOf(json.toUpperCase());
  }
}
