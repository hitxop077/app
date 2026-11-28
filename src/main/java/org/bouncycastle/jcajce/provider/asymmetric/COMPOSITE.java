package org.bouncycastle.jcajce.provider.asymmetric;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p211gr.AliKj1I;
import p211gr.JmXmcSi;
import p335ks.LNd998w;
import p335ks.RFQ3AA8;
import p486pr.VI3TfJlk;
import p696wr.O0DWnU;

/* JADX INFO: loaded from: classes5.dex */
public class COMPOSITE {
    private static final String PREFIX = "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE";
    private static AsymmetricKeyInfoConverter baseConverter;
    private static final Map<String, String> compositeAttributes;

    public static class CompositeKeyInfoConverter implements AsymmetricKeyInfoConverter {
        private final ConfigurableProvider provider;

        public CompositeKeyInfoConverter(ConfigurableProvider configurableProvider) {
            this.provider = configurableProvider;
        }

        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) throws IOException {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(vI3TfJlk.c1pvtY());
            PrivateKey[] privateKeyArr = new PrivateKey[aliKj1IEgsKh.size()];
            for (int i10 = 0; i10 != aliKj1IEgsKh.size(); i10++) {
                VI3TfJlk vI3TfJlkIvfTYNl = VI3TfJlk.ivfTYNl(aliKj1IEgsKh.ceTXybVl(i10));
                privateKeyArr[i10] = this.provider.getKeyInfoConverter(vI3TfJlkIvfTYNl.qLLw0g().zDWsfFRp()).generatePrivate(vI3TfJlkIvfTYNl);
            }
            return new RFQ3AA8(privateKeyArr);
        }

        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        public PublicKey generatePublic(O0DWnU o0DWnU) throws IOException {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(o0DWnU.dUI84().wtGiK9b());
            PublicKey[] publicKeyArr = new PublicKey[aliKj1IEgsKh.size()];
            for (int i10 = 0; i10 != aliKj1IEgsKh.size(); i10++) {
                O0DWnU o0DWnUIvfTYNl = O0DWnU.ivfTYNl(aliKj1IEgsKh.ceTXybVl(i10));
                publicKeyArr[i10] = this.provider.getKeyInfoConverter(o0DWnUIvfTYNl.zDWsfFRp().zDWsfFRp()).generatePublic(o0DWnUIvfTYNl);
            }
            return new LNd998w(publicKeyArr);
        }
    }

    public static class KeyFactory extends BaseKeyFactorySpi {
        @Override // java.security.KeyFactorySpi
        public Key engineTranslateKey(Key key) throws InvalidKeyException {
            try {
                if (key instanceof PrivateKey) {
                    return generatePrivate(VI3TfJlk.ivfTYNl(key.getEncoded()));
                }
                if (key instanceof PublicKey) {
                    return generatePublic(O0DWnU.ivfTYNl(key.getEncoded()));
                }
                throw new InvalidKeyException("key not recognized");
            } catch (IOException e10) {
                throw new InvalidKeyException("key could not be parsed: " + e10.getMessage());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        public PrivateKey generatePrivate(VI3TfJlk vI3TfJlk) throws IOException {
            return COMPOSITE.baseConverter.generatePrivate(vI3TfJlk);
        }

        @Override // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
        public PublicKey generatePublic(O0DWnU o0DWnU) throws IOException {
            return COMPOSITE.baseConverter.generatePublic(o0DWnU);
        }
    }

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider) {
            configurableProvider.addAlgorithm("KeyFactory.COMPOSITE", "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("KeyFactory.");
            JmXmcSi jmXmcSi = p181fs.RFQ3AA8.fIz14cTt;
            sb2.append(jmXmcSi);
            configurableProvider.addAlgorithm(sb2.toString(), "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            configurableProvider.addAlgorithm("KeyFactory.OID." + jmXmcSi, "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("KeyFactory.");
            JmXmcSi jmXmcSi2 = p181fs.RFQ3AA8.sVizei;
            sb3.append(jmXmcSi2);
            configurableProvider.addAlgorithm(sb3.toString(), "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            configurableProvider.addAlgorithm("KeyFactory.OID." + jmXmcSi2, "org.bouncycastle.jcajce.provider.asymmetric.COMPOSITE$KeyFactory");
            AsymmetricKeyInfoConverter unused = COMPOSITE.baseConverter = new CompositeKeyInfoConverter(configurableProvider);
            configurableProvider.addKeyInfoConverter(jmXmcSi, COMPOSITE.baseConverter);
            configurableProvider.addKeyInfoConverter(jmXmcSi2, COMPOSITE.baseConverter);
        }
    }

    static {
        HashMap map = new HashMap();
        compositeAttributes = map;
        map.put("SupportedKeyClasses", "org.bouncycastle.jcajce.CompositePublicKey|org.bouncycastle.jcajce.CompositePrivateKey");
        map.put("SupportedKeyFormats", "PKCS#8|X.509");
    }
}
