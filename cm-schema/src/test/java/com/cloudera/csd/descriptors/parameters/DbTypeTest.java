package com.cloudera.csd.descriptors.parameters;

import static org.junit.Assert.*;

import org.junit.Test;

public class DbTypeTest {

  @Test
  public void testParseFromJson() {
    assertEquals(DbType.MYSQL, DbType.fromJson("mysql"));
    assertEquals(DbType.MYSQL, DbType.fromJson("MYSQL"));

    assertEquals(DbType.ORACLE, DbType.fromJson("oracle"));
    assertEquals(DbType.ORACLE, DbType.fromJson("ORACLE"));

    assertEquals(DbType.POSTGRESQL, DbType.fromJson("postgresql"));
    assertEquals(DbType.POSTGRESQL, DbType.fromJson("POSTGRESQL"));
    assertEquals(DbType.POSTGRESQL, DbType.fromJson("PostgreSQL"));
  }

  @Test
  public void testToJson() {
    assertEquals("mysql", DbType.MYSQL.toJson());
    assertEquals("oracle", DbType.ORACLE.toJson());
    assertEquals("postgresql", DbType.POSTGRESQL.toJson());
  }
}