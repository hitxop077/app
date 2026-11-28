package org.bouncycastle.jce.provider;

import Hs.GU39Hcg;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import easypay.manager.Constants;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivateKey;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.bouncycastle.crypto.Bv3FS;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.SFMiYa;
import org.bouncycastle.crypto.VVpVRy;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jcajce.provider.symmetric.util.ClassUtil;
import org.bouncycastle.jcajce.provider.util.AlgorithmProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import p211gr.JmXmcSi;
import p272ir.MY3jR;
import p398mt.RFQ3AA8;
import p486pr.VI3TfJlk;
import p518qt.W7Cnq5;
import p518qt.XbU7b;
import p696wr.O0DWnU;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public final class BouncyCastleProvider extends Provider implements ConfigurableProvider {
    private static final String ASYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.asymmetric.";
    private static final String DIGEST_PACKAGE = "org.bouncycastle.jcajce.provider.digest.";
    private static final String KEYSTORE_PACKAGE = "org.bouncycastle.jcajce.provider.keystore.";
    private static final String SECURE_RANDOM_PACKAGE = "org.bouncycastle.jcajce.provider.drbg.";
    private static final String SYMMETRIC_PACKAGE = "org.bouncycastle.jcajce.provider.symmetric.";
    private Map<String, Provider.Service> serviceMap;
    private static final Logger LOG = Logger.getLogger(BouncyCastleProvider.class.getName());
    private static String info = "BouncyCastle Security Provider v1.78.1";
    public static final ProviderConfiguration CONFIGURATION = new BouncyCastleProviderConfiguration();
    private static final Map keyInfoConverters = new HashMap();
    private static final Class revChkClass = ClassUtil.loadClass(BouncyCastleProvider.class, "java.security.cert.PKIXRevocationChecker");
    private static final String[] SYMMETRIC_GENERIC = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};
    private static final String[] SYMMETRIC_MACS = {"SipHash", "SipHash128", "Poly1305"};
    private static final VVpVRy[] SYMMETRIC_CIPHERS = {service(Constants.ALGTHM_TYPE_AES, 256), service("ARC4", 20), service("ARIA", 256), service("Blowfish", 128), service("Camellia", 256), service("CAST5", 128), service("CAST6", 256), service("ChaCha", 128), service("DES", 56), service("DESede", 112), service("GOST28147", 128), service("Grainv1", 128), service("Grain128", 128), service("HC128", 128), service("HC256", 256), service("IDEA", 128), service("Noekeon", 128), service("RC2", 128), service("RC5", 128), service("RC6", 256), service("Rijndael", 256), service("Salsa20", 128), service("SEED", 128), service("Serpent", 256), service("Shacal2", 128), service("Skipjack", 80), service("SM4", 128), service("TEA", 128), service("Twofish", 256), service("Threefish", 128), service("VMPC", 128), service("VMPCKSA3", 128), service("XTEA", 128), service("XSalsa20", 128), service("OpenSSLPBKDF", 128), service("DSTU7624", 256), service("GOST3412_2015", 256), service("Zuc", 128)};
    private static final String[] ASYMMETRIC_GENERIC = {"X509", "IES", "COMPOSITE", "EXTERNAL", "CompositeSignatures"};
    private static final String[] ASYMMETRIC_CIPHERS = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC", "LMS", "SPHINCSPlus", "Dilithium", "Falcon", "NTRU"};
    private static final String[] DIGESTS = {"GOST3411", "Keccak", "MD2", "MD4", "MD5", "SHA1", "RIPEMD128", lLImZ.PHhHnwtB, "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka", "Blake3"};
    public static final String PROVIDER_NAME = "BC";
    private static final String[] KEYSTORES = {PROVIDER_NAME, "BCFKS", "PKCS12"};
    private static final String[] SECURE_RANDOMS = {"DRBG"};

    public static class JcaCryptoService implements VVpVRy {
        private final int bitsOfSecurity;
        private final String name;

        public JcaCryptoService(String str, int i10) {
            this.name = str;
            this.bitsOfSecurity = i10;
        }

        public int bitsOfSecurity() {
            return this.bitsOfSecurity;
        }

        public Object getParams() {
            return null;
        }

        public SFMiYa getPurpose() {
            return SFMiYa.ANY;
        }

        @Override // org.bouncycastle.crypto.VVpVRy
        public String getServiceName() {
            return this.name;
        }
    }

    public BouncyCastleProvider() {
        super(PROVIDER_NAME, 1.7801d, info);
        this.serviceMap = new ConcurrentHashMap();
        AccessController.doPrivileged(new PrivilegedAction() { // from class: org.bouncycastle.jce.provider.BouncyCastleProvider.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                BouncyCastleProvider.this.setup();
                return null;
            }
        });
    }

    private static AsymmetricKeyInfoConverter getAsymmetricKeyInfoConverter(JmXmcSi jmXmcSi) {
        AsymmetricKeyInfoConverter asymmetricKeyInfoConverter;
        Map map = keyInfoConverters;
        synchronized (map) {
            asymmetricKeyInfoConverter = (AsymmetricKeyInfoConverter) map.get(jmXmcSi);
        }
        return asymmetricKeyInfoConverter;
    }

    public static PrivateKey getPrivateKey(VI3TfJlk vI3TfJlk) throws IOException {
        AsymmetricKeyInfoConverter asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(vI3TfJlk.qLLw0g().zDWsfFRp());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.generatePrivate(vI3TfJlk);
    }

    public static PublicKey getPublicKey(O0DWnU o0DWnU) throws IOException {
        if (o0DWnU.zDWsfFRp().zDWsfFRp().fIz14cTt(MY3jR.ixFdeR)) {
            return new RFQ3AA8().generatePublic(o0DWnU);
        }
        AsymmetricKeyInfoConverter asymmetricKeyInfoConverter = getAsymmetricKeyInfoConverter(o0DWnU.zDWsfFRp().zDWsfFRp());
        if (asymmetricKeyInfoConverter == null) {
            return null;
        }
        return asymmetricKeyInfoConverter.generatePublic(o0DWnU);
    }

    private void loadAlgorithms(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            loadServiceClass(str, strArr[i10]);
        }
    }

    private void loadPQCKeys() {
        addKeyInfoConverter(MY3jR.akPTh9t, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.oqgjooY, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.htsFy, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.dhljW, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.pXVfQS, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.baBvqf, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.zlPyDfl, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.oFBLnx7, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.gbFHS2, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.supclA, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.cn2fu, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.qCP0O, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.e13FQ6, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.ajI4U, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.yRhi0ouT, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.iQPti, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.rCZ0V, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.pGHyP, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.zgyCN88q, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.ax4dV, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.asrpyB, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.k1RnCK1W, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.pIeOLUO0, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.cNOKsX, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.u4hrVG5i, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.aB0u11, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.sgCXktTD, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.pv6OM, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.nZaGFW, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.rE2D9ww, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.oG3PNj, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.gGesuy64, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.jwHWK, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.r5PETn, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.pfHToxF, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.o2Yc6s8, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.cSo0B, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.rD35B, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.h50zL1N, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.tV9jQB5, new p458ot.RFQ3AA8());
        addKeyInfoConverter(new JmXmcSi("1.3.9999.6.4.10"), new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.sxIF4R1, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.elpzZmY, new p458ot.RFQ3AA8());
        addKeyInfoConverter(MY3jR.jQ1un5PA, new p458ot.RFQ3AA8());
        addKeyInfoConverter(GU39Hcg.jAM6dcNA, new p429nt.RFQ3AA8());
        addKeyInfoConverter(GU39Hcg.bsO5Vo, new p336kt.RFQ3AA8());
        addKeyInfoConverter(GU39Hcg.sMxPLer, new XbU7b());
        addKeyInfoConverter(p061bs.MY3jR.eszJ2B0a, new XbU7b());
        addKeyInfoConverter(GU39Hcg.fk0tr, new W7Cnq5());
        addKeyInfoConverter(p061bs.MY3jR.aXYSYCVY, new W7Cnq5());
        addKeyInfoConverter(p486pr.SFMiYa.leZeY, new p305jt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.ixFdeR, new RFQ3AA8());
        addKeyInfoConverter(MY3jR.leZeY, new p182ft.RFQ3AA8());
        addKeyInfoConverter(MY3jR.qTUhfZ, new p182ft.RFQ3AA8());
        addKeyInfoConverter(MY3jR.pCNha, new p152et.RFQ3AA8());
        addKeyInfoConverter(MY3jR.tLvuDX9, new p152et.RFQ3AA8());
        addKeyInfoConverter(MY3jR.dSqtT, new p152et.RFQ3AA8());
        addKeyInfoConverter(MY3jR.owktvLvb, new p152et.RFQ3AA8());
        addKeyInfoConverter(MY3jR.jAMNa31d, new p152et.RFQ3AA8());
        addKeyInfoConverter(MY3jR.iH2Sq1o7, new p152et.RFQ3AA8());
        addKeyInfoConverter(MY3jR.nMgzJAb, new p244ht.RFQ3AA8());
        addKeyInfoConverter(MY3jR.wbdsoq, new p244ht.RFQ3AA8());
        JmXmcSi jmXmcSi = MY3jR.rjEcYLh;
        addKeyInfoConverter(jmXmcSi, new p244ht.RFQ3AA8());
        addKeyInfoConverter(MY3jR.p5ixf7A, new p121dt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.t6NhO2, new p121dt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.znIff, new p121dt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.kHUok5hr, new p121dt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.fxjjp3L, new p121dt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.bxY7oY, new p092ct.RFQ3AA8());
        addKeyInfoConverter(MY3jR.vvJ24K, new p092ct.RFQ3AA8());
        addKeyInfoConverter(MY3jR.eeLOeo0r, new p092ct.RFQ3AA8());
        addKeyInfoConverter(MY3jR.ahGz5t, new p213gt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.sisiEl, new p213gt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.ziEMq, new p213gt.RFQ3AA8());
        addKeyInfoConverter(jmXmcSi, new p244ht.RFQ3AA8());
        addKeyInfoConverter(MY3jR.pOWyalWZ, new p244ht.RFQ3AA8());
        addKeyInfoConverter(MY3jR.cSLNcU, new p244ht.RFQ3AA8());
        addKeyInfoConverter(MY3jR.hLnhOuCL, new p244ht.RFQ3AA8());
        addKeyInfoConverter(MY3jR.lfkSI, new p367lt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.nuVNgEgU, new p367lt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.xh7Miikf, new p367lt.RFQ3AA8());
        addKeyInfoConverter(MY3jR.jG8vLKI, new p367lt.RFQ3AA8());
    }

    private void loadServiceClass(String str, String str2) {
        Class clsLoadClass = ClassUtil.loadClass(BouncyCastleProvider.class, str + str2 + "$Mappings");
        if (clsLoadClass != null) {
            try {
                ((AlgorithmProvider) clsLoadClass.newInstance()).configure(this);
            } catch (Exception e10) {
                throw new InternalError("cannot create instance of " + str + str2 + "$Mappings : " + e10);
            }
        }
    }

    private static VVpVRy service(String str, int i10) {
        return new JcaCryptoService(str, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setup() {
        String str;
        String str2;
        loadAlgorithms(DIGEST_PACKAGE, DIGESTS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_GENERIC);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_MACS);
        loadAlgorithms(SYMMETRIC_PACKAGE, SYMMETRIC_CIPHERS);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_GENERIC);
        loadAlgorithms(ASYMMETRIC_PACKAGE, ASYMMETRIC_CIPHERS);
        loadAlgorithms(KEYSTORE_PACKAGE, KEYSTORES);
        loadAlgorithms(SECURE_RANDOM_PACKAGE, SECURE_RANDOMS);
        loadPQCKeys();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        Class cls = revChkClass;
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        if (cls != null) {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi_8");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi_8";
        } else {
            str = "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi";
            put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
            str2 = "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi";
        }
        put("CertPathBuilder.RFC3280", str2);
        put("CertPathValidator.PKIX", str);
        put("CertPathBuilder.PKIX", str2);
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String str, JmXmcSi jmXmcSi, String str2) {
        addAlgorithm(str + "." + jmXmcSi, str2);
        addAlgorithm(str + ".OID." + jmXmcSi, str2);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAttributes(String str, Map<String, String> map) {
        put(str + " ImplementedIn", "Software");
        for (String str2 : map.keySet()) {
            String str3 = str + " " + str2;
            if (containsKey(str3)) {
                throw new IllegalStateException("duplicate provider attribute key (" + str3 + ") found");
            }
            put(str3, map.get(str2));
        }
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addKeyInfoConverter(JmXmcSi jmXmcSi, AsymmetricKeyInfoConverter asymmetricKeyInfoConverter) {
        Map map = keyInfoConverters;
        synchronized (map) {
            map.put(jmXmcSi, asymmetricKeyInfoConverter);
        }
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public AsymmetricKeyInfoConverter getKeyInfoConverter(JmXmcSi jmXmcSi) {
        return (AsymmetricKeyInfoConverter) keyInfoConverters.get(jmXmcSi);
    }

    @Override // java.security.Provider
    public final Provider.Service getService(final String str, final String str2) {
        Provider.Service service;
        final String str3 = str + "." + AXWzg4r.q1ORKN(str2);
        Provider.Service service2 = this.serviceMap.get(str3);
        if (service2 != null) {
            return service2;
        }
        synchronized (this) {
            try {
                service = (Provider.Service) (!this.serviceMap.containsKey(str3) ? AccessController.doPrivileged(new PrivilegedAction<Provider.Service>() { // from class: org.bouncycastle.jce.provider.BouncyCastleProvider.2
                    @Override // java.security.PrivilegedAction
                    public Provider.Service run() {
                        Provider.Service service3 = BouncyCastleProvider.super.getService(str, str2);
                        if (service3 == null) {
                            return null;
                        }
                        BouncyCastleProvider.this.serviceMap.put(str3, service3);
                        BouncyCastleProvider.super.remove(service3.getType() + "." + service3.getAlgorithm());
                        BouncyCastleProvider.super.putService(service3);
                        return service3;
                    }
                }) : this.serviceMap.get(str3));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return service;
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public boolean hasAlgorithm(String str, String str2) {
        if (containsKey(str + "." + str2)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Alg.Alias.");
        sb2.append(str);
        sb2.append(".");
        sb2.append(str2);
        return containsKey(sb2.toString());
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void setParameter(String str, Object obj) {
        ProviderConfiguration providerConfiguration = CONFIGURATION;
        synchronized (providerConfiguration) {
            ((BouncyCastleProviderConfiguration) providerConfiguration).setParameter(str, obj);
        }
    }

    private void loadAlgorithms(String str, VVpVRy[] vVpVRyArr) {
        for (int i10 = 0; i10 != vVpVRyArr.length; i10++) {
            VVpVRy vVpVRy = vVpVRyArr[i10];
            try {
                Gyx10a.eszJ2B0a(vVpVRy);
                loadServiceClass(str, vVpVRy.getServiceName());
            } catch (Bv3FS unused) {
                Logger logger = LOG;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine("service for " + vVpVRy.getServiceName() + " ignored due to constraints");
                }
            }
        }
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String str, JmXmcSi jmXmcSi, String str2, Map<String, String> map) {
        addAlgorithm(str, jmXmcSi, str2);
        addAttributes(str + "." + jmXmcSi, map);
        addAttributes(str + ".OID." + jmXmcSi, map);
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String str, String str2) {
        if (!containsKey(str)) {
            put(str, str2);
            return;
        }
        throw new IllegalStateException("duplicate provider key (" + str + ") found");
    }

    @Override // org.bouncycastle.jcajce.provider.config.ConfigurableProvider
    public void addAlgorithm(String str, String str2, Map<String, String> map) {
        addAlgorithm(str, str2);
        addAttributes(str, map);
    }
}
