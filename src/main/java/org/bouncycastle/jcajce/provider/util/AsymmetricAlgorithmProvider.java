package org.bouncycastle.jcajce.provider.util;

import java.util.Map;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import p211gr.JmXmcSi;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AsymmetricAlgorithmProvider extends AlgorithmProvider {
    public void addCipherAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, JmXmcSi jmXmcSi) {
        configurableProvider.addAlgorithm("Cipher." + str, str2);
        if (jmXmcSi != null) {
            configurableProvider.addAlgorithm("Alg.Alias.Cipher." + jmXmcSi, str);
            configurableProvider.addAlgorithm("Alg.Alias.Cipher.OID." + jmXmcSi, str);
        }
    }

    public void addKeyFactoryAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, JmXmcSi jmXmcSi, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        configurableProvider.addAlgorithm("KeyFactory." + str, str2);
        if (jmXmcSi != null) {
            configurableProvider.addAlgorithm("Alg.Alias.KeyFactory." + jmXmcSi, str);
            configurableProvider.addAlgorithm("Alg.Alias.KeyFactory.OID." + jmXmcSi, str);
            configurableProvider.addKeyInfoConverter(jmXmcSi, asymmetricKeyInfoConverter);
        }
    }

    public void addKeyGeneratorAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, JmXmcSi jmXmcSi) {
        configurableProvider.addAlgorithm("KeyGenerator." + str, str2);
        if (jmXmcSi != null) {
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator." + jmXmcSi, str);
            configurableProvider.addAlgorithm("Alg.Alias.KeyGenerator.OID." + jmXmcSi, str);
        }
    }

    public void addKeyPairGeneratorAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, JmXmcSi jmXmcSi) {
        configurableProvider.addAlgorithm("KeyPairGenerator." + str, str2);
        if (jmXmcSi != null) {
            configurableProvider.addAlgorithm("Alg.Alias.KeyPairGenerator." + jmXmcSi, str);
            configurableProvider.addAlgorithm("Alg.Alias.KeyPairGenerator.OID." + jmXmcSi, str);
        }
    }

    public void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, JmXmcSi jmXmcSi) {
        configurableProvider.addAlgorithm("Signature." + str, str2);
        configurableProvider.addAlgorithm(HKdYpEQOaC.aplfDswAXhap + jmXmcSi, str);
        configurableProvider.addAlgorithm("Alg.Alias.Signature.OID." + jmXmcSi, str);
    }

    public void addSignatureAlias(ConfigurableProvider configurableProvider, String str, JmXmcSi jmXmcSi) {
        configurableProvider.addAlgorithm("Alg.Alias.Signature." + jmXmcSi, str);
        configurableProvider.addAlgorithm("Alg.Alias.Signature.OID." + jmXmcSi, str);
    }

    public void registerKeyFactoryOid(ConfigurableProvider configurableProvider, JmXmcSi jmXmcSi, String str, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        configurableProvider.addAlgorithm("Alg.Alias.KeyFactory." + jmXmcSi, str);
        configurableProvider.addAlgorithm("Alg.Alias.KeyFactory.OID." + jmXmcSi, str);
        configurableProvider.addKeyInfoConverter(jmXmcSi, asymmetricKeyInfoConverter);
    }

    public void registerOid(ConfigurableProvider configurableProvider, JmXmcSi jmXmcSi, String str, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        configurableProvider.addAlgorithm("Alg.Alias.KeyFactory." + jmXmcSi, str);
        configurableProvider.addAlgorithm("Alg.Alias.KeyPairGenerator." + jmXmcSi, str);
        configurableProvider.addKeyInfoConverter(jmXmcSi, asymmetricKeyInfoConverter);
    }

    public void registerOidAlgorithmParameterGenerator(ConfigurableProvider configurableProvider, JmXmcSi jmXmcSi, String str) {
        configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameterGenerator." + jmXmcSi, str);
        configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi, str);
    }

    public void registerOidAlgorithmParameters(ConfigurableProvider configurableProvider, JmXmcSi jmXmcSi, String str) {
        configurableProvider.addAlgorithm("Alg.Alias.AlgorithmParameters." + jmXmcSi, str);
    }

    public void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3) {
        addSignatureAlgorithm(configurableProvider, str, str2, str3, null);
    }

    public void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3, JmXmcSi jmXmcSi) {
        String str4 = str + "WITH" + str2;
        String str5 = str + "with" + str2;
        String str6 = str + "With" + str2;
        configurableProvider.addAlgorithm("Signature." + str4, str3);
        configurableProvider.addAlgorithm("Alg.Alias.Signature." + str5, str4);
        configurableProvider.addAlgorithm("Alg.Alias.Signature." + str6, str4);
        configurableProvider.addAlgorithm("Alg.Alias.Signature." + (str + "/" + str2), str4);
        if (jmXmcSi != null) {
            configurableProvider.addAlgorithm("Alg.Alias.Signature." + jmXmcSi, str4);
            configurableProvider.addAlgorithm("Alg.Alias.Signature.OID." + jmXmcSi, str4);
        }
    }

    public void addSignatureAlgorithm(ConfigurableProvider configurableProvider, String str, String str2, String str3, JmXmcSi jmXmcSi, Map<String, String> map) {
        String str4 = str + "WITH" + str2;
        String str5 = str + "with" + str2;
        String str6 = str + "With" + str2;
        configurableProvider.addAlgorithm("Signature." + str4, str3);
        configurableProvider.addAlgorithm("Alg.Alias.Signature." + str5, str4);
        configurableProvider.addAlgorithm("Alg.Alias.Signature." + str6, str4);
        configurableProvider.addAlgorithm("Alg.Alias.Signature." + (str + "/" + str2), str4);
        if (jmXmcSi != null) {
            configurableProvider.addAlgorithm("Alg.Alias.Signature." + jmXmcSi, str4);
            configurableProvider.addAlgorithm("Alg.Alias.Signature.OID." + jmXmcSi, str4);
        }
        configurableProvider.addAttributes("Signature." + str4, map);
    }
}
