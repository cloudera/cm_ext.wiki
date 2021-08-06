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
import com.cloudera.csd.descriptors.parameters.ExternalAccountListParameter;
import com.cloudera.csd.validation.references.annotations.ReferenceType;
import com.cloudera.csd.validation.references.annotations.Referenced;

/**
 * Dependency extension to be used to import multiple Kafka External Accounts.
 * Using this dependency will add a string list type config on the service level with the {@link KafkaExternalAccountsExtension#CLUSTER_SELECTOR} name,
 * where included kafka account names can be listed.
 * The properties of the included accounts will be available as a '|' separated list under the specified substitutions.
 * Each variable contains an ordered list of values, and the values related to the same particular Kafka deployment will appear
 * in the same position across all the variables.
 * I.e. values at index N in kafka_ext.cluster_selector, kafka_ext.cluster_names, kafka_ext.bootstrap_servers, etc
 * describe properties of one specific kafka deployment.
 */
@Referenced(type = ReferenceType.PARAMETER, as = {
    KafkaExternalAccountsExtension.CLUSTER_SELECTOR,
    KafkaExternalAccountsExtension.CLUSTER_NAMES,
    KafkaExternalAccountsExtension.BOOTSTRAP_SERVERS,
    KafkaExternalAccountsExtension.SASL_MECHANISMS,
    KafkaExternalAccountsExtension.SECURITY_PROTOCOLS,
    KafkaExternalAccountsExtension.KERBEROS_SERVICE_NAMES,
    KafkaExternalAccountsExtension.JAAS_TEMPLATES,
    KafkaExternalAccountsExtension.JAAS_SECRETS_1,
    KafkaExternalAccountsExtension.JAAS_SECRETS_2,
    KafkaExternalAccountsExtension.JAAS_SECRETS_3,
    KafkaExternalAccountsExtension.TRUSTSTORE_TYPES,
    KafkaExternalAccountsExtension.TRUSTSTORE_PATHS,
    KafkaExternalAccountsExtension.TRUSTSTORE_PASSWORDS,
    KafkaExternalAccountsExtension.KEYSTORE_TYPES,
    KafkaExternalAccountsExtension.KEYSTORE_PATHS,
    KafkaExternalAccountsExtension.KEYSTORE_PASSWORDS,
    KafkaExternalAccountsExtension.KEYSTORE_KEYPASSWORDS
})
@InterfaceStability.Unstable
public interface KafkaExternalAccountsExtension extends DependencyExtension {
  String KAFKA_EXT_ACCOUNT_PREFIX = "kafka_ext.";
  String CLUSTER_SELECTOR = KAFKA_EXT_ACCOUNT_PREFIX + "cluster_selector";
  String CLUSTER_NAMES = KAFKA_EXT_ACCOUNT_PREFIX + "clusters";
  String BOOTSTRAP_SERVERS = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_bootstrap_servers";
  String SASL_MECHANISMS = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_sasl_mechanism";
  String SECURITY_PROTOCOLS = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_security_protocol";
  String KERBEROS_SERVICE_NAMES = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_kerberos_servicename";
  String JAAS_TEMPLATES = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_jaas_template";
  String JAAS_SECRETS_1 = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_jaas_secret1";
  String JAAS_SECRETS_2 = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_jaas_secret2";
  String JAAS_SECRETS_3 = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_jaas_secret3";
  String TRUSTSTORE_TYPES = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_truststore_type";
  String TRUSTSTORE_PATHS = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_truststore_path";
  String TRUSTSTORE_PASSWORDS = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_truststore_password";
  String KEYSTORE_TYPES = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_keystore_type";
  String KEYSTORE_PATHS = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_keystore_path";
  String KEYSTORE_PASSWORDS = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_keystore_password";
  String KEYSTORE_KEYPASSWORDS = KAFKA_EXT_ACCOUNT_PREFIX + "kafka_keystore_keypassword";

  /**
   * The parameter which is used to select the Kafka external accounts.
   * The account type will be forced to KAFKA_GENERIC.
   */
  ExternalAccountListParameter getSelector();
}
