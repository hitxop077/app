package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Vector;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.jcajce.provider.keystore.util.AdaptingKeyStoreSpi;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.provider.JDKPKCS12StoreParameter;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.Ctz0A;
import p211gr.ECK8f;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.Q5YIo;
import p211gr.ROakya;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;
import p211gr.ZQB7k;
import p428ns.LNd998w;
import p457os.MY3jR;
import p457os.RFQ3AA8;
import p486pr.Bv3FS;
import p486pr.GU39Hcg;
import p486pr.Lx1jI;
import p486pr.N1vNRFSd;
import p486pr.SFMiYa;
import p486pr.U080F;
import p486pr.VI3TfJlk;
import p486pr.VVpVRy;
import p696wr.AAnYcst;
import p696wr.AL02fFI;
import p696wr.ItX6BnZf;
import p696wr.NUIvmoc;
import p696wr.O0DWnU;
import p696wr.UvR31Td;
import p696wr.XR9Xco;
import p696wr.YcaGN;
import wt.AXWzg4r;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class PKCS12KeyStoreSpi extends KeyStoreSpi implements SFMiYa, AL02fFI {
    static final int CERTIFICATE = 1;
    static final int KEY = 2;
    static final int KEY_PRIVATE = 0;
    static final int KEY_PUBLIC = 1;
    static final int KEY_SECRET = 2;
    private static final int MIN_ITERATIONS = 51200;
    static final int NULL = 0;
    static final String PKCS12_MAX_IT_COUNT_PROPERTY = "org.bouncycastle.pkcs12.max_it_count";
    private static final int SALT_SIZE = 20;
    static final int SEALED = 4;
    static final int SECRET = 3;
    private static final DefaultSecretKeyProvider keySizeProvider = new DefaultSecretKeyProvider();
    private JmXmcSi certAlgorithm;
    private CertificateFactory certFact;
    private IgnoresCaseHashtable certs;
    private JmXmcSi keyAlgorithm;
    private IgnoresCaseHashtable keys;
    private IgnoresCaseHashtable localIds;
    private final RFQ3AA8 helper = new MY3jR();
    private Hashtable chainCerts = new Hashtable();
    private Hashtable keyCerts = new Hashtable();
    protected SecureRandom random = Gyx10a.zDWsfFRp();
    private AAnYcst macAlgorithm = new AAnYcst(p273is.AAnYcst.rjljd6i, ROakya.vo5p9AUA);
    private int itCount = 102400;
    private int saltLength = 20;

    public static class BCPKCS12KeyStore extends AdaptingKeyStoreSpi {
        public BCPKCS12KeyStore() {
            super(new MY3jR(), new PKCS12KeyStoreSpi(new MY3jR(), SFMiYa.ahxwvx7, SFMiYa.aJzbOa5L));
        }
    }

    public static class BCPKCS12KeyStore3DES extends AdaptingKeyStoreSpi {
        public BCPKCS12KeyStore3DES() {
            MY3jR mY3jR = new MY3jR();
            MY3jR mY3jR2 = new MY3jR();
            JmXmcSi jmXmcSi = SFMiYa.ahxwvx7;
            super(mY3jR, new PKCS12KeyStoreSpi(mY3jR2, jmXmcSi, jmXmcSi));
        }
    }

    public static class BCPKCS12KeyStoreAES256 extends AdaptingKeyStoreSpi {
        public BCPKCS12KeyStoreAES256() {
            super(new MY3jR(), new PKCS12KeyStoreSpi(new MY3jR(), p427nr.AAnYcst.sVizei, p427nr.AAnYcst.eImdmIyv));
        }
    }

    public static class BCPKCS12KeyStoreAES256GCM extends AdaptingKeyStoreSpi {
        public BCPKCS12KeyStoreAES256GCM() {
            super(new MY3jR(), new PKCS12KeyStoreSpi(new MY3jR(), p427nr.AAnYcst.yiLiUsMh, p427nr.AAnYcst.wtGiK9b));
        }
    }

    public class CertId {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        byte[] f4129id;

        public CertId(PublicKey publicKey) {
            this.f4129id = PKCS12KeyStoreSpi.this.createSubjectKeyId(publicKey).zDWsfFRp();
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof CertId) {
                return wt.MY3jR.eLbhX59K(this.f4129id, ((CertId) obj).f4129id);
            }
            return false;
        }

        public int hashCode() {
            return wt.MY3jR.z3luKc(this.f4129id);
        }

        public CertId(byte[] bArr) {
            this.f4129id = bArr;
        }
    }

    public static class DefPKCS12KeyStore extends AdaptingKeyStoreSpi {
        public DefPKCS12KeyStore() {
            super(new p457os.AAnYcst(), new PKCS12KeyStoreSpi(new p457os.AAnYcst(), SFMiYa.ahxwvx7, SFMiYa.aJzbOa5L));
        }
    }

    public static class DefPKCS12KeyStore3DES extends AdaptingKeyStoreSpi {
        public DefPKCS12KeyStore3DES() {
            p457os.AAnYcst aAnYcst = new p457os.AAnYcst();
            p457os.AAnYcst aAnYcst2 = new p457os.AAnYcst();
            JmXmcSi jmXmcSi = SFMiYa.ahxwvx7;
            super(aAnYcst, new PKCS12KeyStoreSpi(aAnYcst2, jmXmcSi, jmXmcSi));
        }
    }

    public static class DefPKCS12KeyStoreAES256 extends AdaptingKeyStoreSpi {
        public DefPKCS12KeyStoreAES256() {
            super(new MY3jR(), new PKCS12KeyStoreSpi(new MY3jR(), p427nr.AAnYcst.sVizei, p427nr.AAnYcst.eImdmIyv));
        }
    }

    public static class DefPKCS12KeyStoreAES256GCM extends AdaptingKeyStoreSpi {
        public DefPKCS12KeyStoreAES256GCM() {
            super(new MY3jR(), new PKCS12KeyStoreSpi(new MY3jR(), p427nr.AAnYcst.yiLiUsMh, p427nr.AAnYcst.wtGiK9b));
        }
    }

    public static class DefaultSecretKeyProvider {
        private final Map KEY_SIZES;

        public DefaultSecretKeyProvider() {
            HashMap map = new HashMap();
            map.put(new JmXmcSi("1.2.840.113533.7.66.10"), HicDZW.ivfTYNl(128));
            map.put(SFMiYa.oFBLnx7, HicDZW.ivfTYNl(192));
            map.put(p427nr.AAnYcst.eImdmIyv, HicDZW.ivfTYNl(128));
            map.put(p427nr.AAnYcst.egsKh, HicDZW.ivfTYNl(192));
            map.put(p427nr.AAnYcst.sVizei, HicDZW.ivfTYNl(256));
            map.put(p427nr.AAnYcst.wtGiK9b, HicDZW.ivfTYNl(128));
            map.put(p427nr.AAnYcst.yiLiUsMh, HicDZW.ivfTYNl(256));
            map.put(p243hs.MY3jR.eszJ2B0a, HicDZW.ivfTYNl(128));
            map.put(p243hs.MY3jR.aXYSYCVY, HicDZW.ivfTYNl(192));
            map.put(p243hs.MY3jR.eLbhX59K, HicDZW.ivfTYNl(256));
            map.put(p334kr.MY3jR.osx7Pl0E, HicDZW.ivfTYNl(256));
            this.KEY_SIZES = Collections.unmodifiableMap(map);
        }

        public int getKeySize(AAnYcst aAnYcst) {
            Integer num = (Integer) this.KEY_SIZES.get(aAnYcst.zDWsfFRp());
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
    }

    public static class IgnoresCaseHashtable {
        private Hashtable keys;
        private Hashtable orig;

        private IgnoresCaseHashtable() {
            this.orig = new Hashtable();
            this.keys = new Hashtable();
        }

        public Enumeration elements() {
            return this.orig.elements();
        }

        public Object get(String str) {
            String str2 = (String) this.keys.get(str == null ? null : AXWzg4r.oZ7qYn(str));
            if (str2 == null) {
                return null;
            }
            return this.orig.get(str2);
        }

        public Enumeration keys() {
            return this.orig.keys();
        }

        public void put(String str, Object obj) {
            String strOZ7qYn = str == null ? null : AXWzg4r.oZ7qYn(str);
            String str2 = (String) this.keys.get(strOZ7qYn);
            if (str2 != null) {
                this.orig.remove(str2);
            }
            this.keys.put(strOZ7qYn, str);
            this.orig.put(str, obj);
        }

        public Object remove(String str) {
            String str2 = (String) this.keys.remove(str == null ? null : AXWzg4r.oZ7qYn(str));
            if (str2 == null) {
                return null;
            }
            return this.orig.remove(str2);
        }

        public int size() {
            return this.orig.size();
        }
    }

    public PKCS12KeyStoreSpi(RFQ3AA8 rfq3aa8, JmXmcSi jmXmcSi, JmXmcSi jmXmcSi2) {
        this.keys = new IgnoresCaseHashtable();
        this.localIds = new IgnoresCaseHashtable();
        this.certs = new IgnoresCaseHashtable();
        this.keyAlgorithm = jmXmcSi;
        this.certAlgorithm = jmXmcSi2;
        try {
            this.certFact = rfq3aa8.zDWsfFRp("X.509");
        } catch (Exception e10) {
            throw new IllegalArgumentException("can't create cert factory - " + e10.toString());
        }
    }

    private byte[] calculatePbeMac(JmXmcSi jmXmcSi, byte[] bArr, int i10, char[] cArr, boolean z10, byte[] bArr2) throws Exception {
        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, i10);
        Mac macOZ7qYn = this.helper.oZ7qYn(jmXmcSi.d3penA());
        macOZ7qYn.init(new p335ks.HicDZW(cArr, z10), pBEParameterSpec);
        macOZ7qYn.update(bArr2);
        return macOZ7qYn.doFinal();
    }

    private Cipher createCipher(int i10, char[] cArr, AAnYcst aAnYcst) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        AlgorithmParameterSpec lNd998w;
        Lx1jI lx1jIIvfTYNl = Lx1jI.ivfTYNl(aAnYcst.qLLw0g());
        Bv3FS bv3FSZDWsfFRp = Bv3FS.zDWsfFRp(lx1jIIvfTYNl.dUI84().dUI84());
        AAnYcst aAnYcstDUI84 = AAnYcst.dUI84(lx1jIIvfTYNl.zDWsfFRp());
        SecretKey secretKeyGenerateSecret = this.helper.ivfTYNl(lx1jIIvfTYNl.dUI84().zDWsfFRp().d3penA()).generateSecret(bv3FSZDWsfFRp.yxejkub() ? new PBEKeySpec(cArr, bv3FSZDWsfFRp.q1ORKN(), validateIterationCount(bv3FSZDWsfFRp.ivfTYNl()), keySizeProvider.getKeySize(aAnYcstDUI84)) : new p428ns.Bv3FS(cArr, bv3FSZDWsfFRp.q1ORKN(), validateIterationCount(bv3FSZDWsfFRp.ivfTYNl()), keySizeProvider.getKeySize(aAnYcstDUI84), bv3FSZDWsfFRp.qLLw0g()));
        Cipher cipherEszJ2B0a = this.helper.eszJ2B0a(lx1jIIvfTYNl.zDWsfFRp().zDWsfFRp().d3penA());
        XbU7b xbU7bDUI84 = lx1jIIvfTYNl.zDWsfFRp().dUI84();
        if (xbU7bDUI84 instanceof Jg4Z0Io9) {
            lNd998w = new IvParameterSpec(Jg4Z0Io9.fk0tr(xbU7bDUI84).egsKh());
        } else {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(xbU7bDUI84);
            if (!(aliKj1IEgsKh.ceTXybVl(1) instanceof JmXmcSi)) {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(aAnYcstDUI84.zDWsfFRp().d3penA(), BouncyCastleProvider.PROVIDER_NAME);
                try {
                    algorithmParameters.init(aliKj1IEgsKh.getEncoded());
                    cipherEszJ2B0a.init(i10, secretKeyGenerateSecret, algorithmParameters);
                    return cipherEszJ2B0a;
                } catch (IOException e10) {
                    throw new InvalidKeySpecException(e10.getMessage());
                }
            }
            p334kr.RFQ3AA8 rfq3aa8DUI84 = p334kr.RFQ3AA8.dUI84(xbU7bDUI84);
            lNd998w = new LNd998w(rfq3aa8DUI84.zDWsfFRp(), rfq3aa8DUI84.ivfTYNl());
        }
        cipherEszJ2B0a.init(i10, secretKeyGenerateSecret, lNd998w);
        return cipherEszJ2B0a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private p486pr.Jg4Z0Io9 createSafeBag(String str, Certificate certificate) throws CertificateEncodingException {
        FjjWA4N fjjWA4N;
        p486pr.AAnYcst aAnYcst = new p486pr.AAnYcst(SFMiYa.rxiMtKDl, new BcXKTU(certificate.getEncoded()));
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        boolean z10 = false;
        if (certificate instanceof p547rs.Lx1jI) {
            p547rs.Lx1jI lx1jI = (p547rs.Lx1jI) certificate;
            JmXmcSi jmXmcSi = SFMiYa.tV9jQB5;
            p211gr.MY3jR mY3jR = (p211gr.MY3jR) lx1jI.getBagAttribute(jmXmcSi);
            if ((mY3jR == null || !mY3jR.getString().equals(str)) && str != null) {
                lx1jI.setBagAttribute(jmXmcSi, new Q5YIo(str));
            }
            Enumeration bagAttributeKeys = lx1jI.getBagAttributeKeys();
            while (bagAttributeKeys.hasMoreElements()) {
                JmXmcSi jmXmcSi2 = (JmXmcSi) bagAttributeKeys.nextElement();
                if (!jmXmcSi2.mTWLV(SFMiYa.sxIF4R1)) {
                    W7Cnq5 w7Cnq6 = new W7Cnq5();
                    w7Cnq6.eszJ2B0a(jmXmcSi2);
                    w7Cnq6.eszJ2B0a(new Ctz0A(lx1jI.getBagAttribute(jmXmcSi2)));
                    w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
                    z10 = true;
                }
            }
        }
        if (!z10) {
            W7Cnq5 w7Cnq7 = new W7Cnq5();
            w7Cnq7.eszJ2B0a(SFMiYa.tV9jQB5);
            w7Cnq7.eszJ2B0a(new Ctz0A(new Q5YIo(str)));
            w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq7));
        }
        if (certificate instanceof X509Certificate) {
            XR9Xco xR9XcoIvfTYNl = YcaGN.dUI84(((X509Certificate) certificate).getTBSCertificate()).ivfTYNl();
            if (xR9XcoIvfTYNl != null) {
                p696wr.Jg4Z0Io9 jg4Z0Io9ZDWsfFRp = xR9XcoIvfTYNl.zDWsfFRp(p696wr.Jg4Z0Io9.lxTJQA);
                if (jg4Z0Io9ZDWsfFRp != null) {
                    W7Cnq5 w7Cnq8 = new W7Cnq5();
                    w7Cnq8.eszJ2B0a(p181fs.RFQ3AA8.m7KrVcu);
                    w7Cnq8.eszJ2B0a(new Ctz0A(p696wr.JmXmcSi.zDWsfFRp(jg4Z0Io9ZDWsfFRp.q1ORKN()).ivfTYNl()));
                    w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq8));
                } else {
                    W7Cnq5 w7Cnq9 = new W7Cnq5();
                    w7Cnq9.eszJ2B0a(p181fs.RFQ3AA8.m7KrVcu);
                    w7Cnq9.eszJ2B0a(new Ctz0A(ItX6BnZf.gmzPK));
                    fjjWA4N = new FjjWA4N(w7Cnq9);
                }
            } else {
                W7Cnq5 w7Cnq10 = new W7Cnq5();
                w7Cnq10.eszJ2B0a(p181fs.RFQ3AA8.m7KrVcu);
                w7Cnq10.eszJ2B0a(new Ctz0A(ItX6BnZf.gmzPK));
                fjjWA4N = new FjjWA4N(w7Cnq10);
            }
            w7Cnq5.eszJ2B0a(fjjWA4N);
        }
        return new p486pr.Jg4Z0Io9(SFMiYa.kwniG, aAnYcst.toASN1Primitive(), new Ctz0A(w7Cnq5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UvR31Td createSubjectKeyId(PublicKey publicKey) {
        try {
            return new UvR31Td(getDigest(O0DWnU.ivfTYNl(publicKey.getEncoded())));
        } catch (Exception unused) {
            throw new RuntimeException("error creating key");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void doStore(OutputStream outputStream, char[] cArr, boolean z10) throws IOException {
        AAnYcst aAnYcst;
        p486pr.HicDZW hicDZW;
        boolean z11;
        byte[] bArrWrapKey;
        AAnYcst aAnYcst2;
        boolean z12;
        int size = this.keys.size();
        String str = ASN1Encoding.BER;
        if (size == 0) {
            if (cArr == null) {
                Enumeration enumerationKeys = this.certs.keys();
                W7Cnq5 w7Cnq5 = new W7Cnq5();
                while (enumerationKeys.hasMoreElements()) {
                    try {
                        String str2 = (String) enumerationKeys.nextElement();
                        w7Cnq5.eszJ2B0a(createSafeBag(str2, (Certificate) this.certs.get(str2)));
                    } catch (CertificateEncodingException e10) {
                        throw new IOException("Error encoding certificate: " + e10.toString());
                    }
                }
                JmXmcSi jmXmcSi = SFMiYa.pIeOLUO0;
                if (z10) {
                    new U080F(new p486pr.RFQ3AA8(jmXmcSi, new BcXKTU(new FjjWA4N(new p486pr.RFQ3AA8(jmXmcSi, new BcXKTU(new FjjWA4N(w7Cnq5).getEncoded()))).getEncoded())), null).aXYSYCVY(outputStream, ASN1Encoding.DER);
                    return;
                } else {
                    new U080F(new p486pr.RFQ3AA8(jmXmcSi, new ECK8f(new ZQB7k(new p486pr.RFQ3AA8(jmXmcSi, new ECK8f(new ZQB7k(w7Cnq5).getEncoded()))).getEncoded())), null).aXYSYCVY(outputStream, ASN1Encoding.BER);
                    return;
                }
            }
        } else if (cArr == null) {
            throw new NullPointerException("no password supplied for PKCS#12 KeyStore");
        }
        W7Cnq5 w7Cnq6 = new W7Cnq5();
        for (Enumeration enumerationKeys2 = this.keys.keys(); enumerationKeys2.hasMoreElements(); enumerationKeys2 = enumerationKeys2) {
            byte[] bArr = new byte[20];
            this.random.nextBytes(bArr);
            String str3 = (String) enumerationKeys2.nextElement();
            PrivateKey privateKey = (PrivateKey) this.keys.get(str3);
            if (isPBKDF2(this.keyAlgorithm)) {
                Bv3FS bv3FS = new Bv3FS(bArr, MIN_ITERATIONS, getKeyLength(this.keyAlgorithm), new AAnYcst(SFMiYa.rCZ0V, ROakya.vo5p9AUA));
                JmXmcSi jmXmcSi2 = this.keyAlgorithm;
                p486pr.W7Cnq5 w7Cnq7 = new p486pr.W7Cnq5(jmXmcSi2, getAlgParams(jmXmcSi2));
                aAnYcst2 = new AAnYcst(SFMiYa.pXVfQS, new Lx1jI(new GU39Hcg(SFMiYa.dhljW, bv3FS), w7Cnq7));
                bArrWrapKey = wrapKey(w7Cnq7, privateKey, bv3FS, cArr);
            } else {
                VVpVRy vVpVRy = new VVpVRy(bArr, MIN_ITERATIONS);
                byte[] bArrWrapKey2 = wrapKey(this.keyAlgorithm.d3penA(), privateKey, vVpVRy, cArr);
                AAnYcst aAnYcst3 = new AAnYcst(this.keyAlgorithm, vVpVRy.toASN1Primitive());
                bArrWrapKey = bArrWrapKey2;
                aAnYcst2 = aAnYcst3;
            }
            p486pr.XbU7b xbU7b = new p486pr.XbU7b(aAnYcst2, bArrWrapKey);
            W7Cnq5 w7Cnq8 = new W7Cnq5();
            if (privateKey instanceof p547rs.Lx1jI) {
                p547rs.Lx1jI lx1jI = (p547rs.Lx1jI) privateKey;
                JmXmcSi jmXmcSi3 = SFMiYa.tV9jQB5;
                p211gr.MY3jR mY3jR = (p211gr.MY3jR) lx1jI.getBagAttribute(jmXmcSi3);
                if (mY3jR == null || !mY3jR.getString().equals(str3)) {
                    lx1jI.setBagAttribute(jmXmcSi3, new Q5YIo(str3));
                }
                JmXmcSi jmXmcSi4 = SFMiYa.sxIF4R1;
                if (lx1jI.getBagAttribute(jmXmcSi4) == null) {
                    lx1jI.setBagAttribute(jmXmcSi4, createSubjectKeyId(engineGetCertificate(str3).getPublicKey()));
                }
                Enumeration bagAttributeKeys = lx1jI.getBagAttributeKeys();
                z12 = false;
                while (bagAttributeKeys.hasMoreElements()) {
                    JmXmcSi jmXmcSi5 = (JmXmcSi) bagAttributeKeys.nextElement();
                    W7Cnq5 w7Cnq9 = new W7Cnq5();
                    w7Cnq9.eszJ2B0a(jmXmcSi5);
                    w7Cnq9.eszJ2B0a(new Ctz0A(lx1jI.getBagAttribute(jmXmcSi5)));
                    w7Cnq8.eszJ2B0a(new FjjWA4N(w7Cnq9));
                    z12 = true;
                }
            } else {
                z12 = false;
            }
            if (!z12) {
                W7Cnq5 w7Cnq10 = new W7Cnq5();
                Certificate certificateEngineGetCertificate = engineGetCertificate(str3);
                w7Cnq10.eszJ2B0a(SFMiYa.sxIF4R1);
                w7Cnq10.eszJ2B0a(new Ctz0A(createSubjectKeyId(certificateEngineGetCertificate.getPublicKey())));
                w7Cnq8.eszJ2B0a(new FjjWA4N(w7Cnq10));
                W7Cnq5 w7Cnq11 = new W7Cnq5();
                w7Cnq11.eszJ2B0a(SFMiYa.tV9jQB5);
                w7Cnq11.eszJ2B0a(new Ctz0A(new Q5YIo(str3)));
                w7Cnq8.eszJ2B0a(new FjjWA4N(w7Cnq11));
            }
            w7Cnq6.eszJ2B0a(new p486pr.Jg4Z0Io9(SFMiYa.eGN7m5, xbU7b.toASN1Primitive(), new Ctz0A(w7Cnq8)));
        }
        ECK8f eCK8f = new ECK8f(new FjjWA4N(w7Cnq6).eLbhX59K(ASN1Encoding.DER));
        byte[] bArr2 = new byte[20];
        this.random.nextBytes(bArr2);
        W7Cnq5 w7Cnq12 = new W7Cnq5();
        if (isPBKDF2(this.certAlgorithm)) {
            Bv3FS bv3FS2 = new Bv3FS(bArr2, MIN_ITERATIONS, getKeyLength(this.certAlgorithm), new AAnYcst(SFMiYa.rCZ0V, ROakya.vo5p9AUA));
            JmXmcSi jmXmcSi6 = SFMiYa.pXVfQS;
            GU39Hcg gU39Hcg = new GU39Hcg(SFMiYa.dhljW, bv3FS2);
            JmXmcSi jmXmcSi7 = this.certAlgorithm;
            aAnYcst = new AAnYcst(jmXmcSi6, new Lx1jI(gU39Hcg, new p486pr.W7Cnq5(jmXmcSi7, getAlgParams(jmXmcSi7))));
        } else {
            aAnYcst = new AAnYcst(this.certAlgorithm, new VVpVRy(bArr2, MIN_ITERATIONS).toASN1Primitive());
        }
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys3 = this.keys.keys();
        while (enumerationKeys3.hasMoreElements()) {
            try {
                String str4 = (String) enumerationKeys3.nextElement();
                Certificate certificateEngineGetCertificate2 = engineGetCertificate(str4);
                AAnYcst aAnYcst4 = aAnYcst;
                p486pr.AAnYcst aAnYcst5 = new p486pr.AAnYcst(SFMiYa.rxiMtKDl, new BcXKTU(certificateEngineGetCertificate2.getEncoded()));
                W7Cnq5 w7Cnq13 = new W7Cnq5();
                if (certificateEngineGetCertificate2 instanceof p547rs.Lx1jI) {
                    p547rs.Lx1jI lx1jI2 = (p547rs.Lx1jI) certificateEngineGetCertificate2;
                    JmXmcSi jmXmcSi8 = SFMiYa.tV9jQB5;
                    p211gr.MY3jR mY3jR2 = (p211gr.MY3jR) lx1jI2.getBagAttribute(jmXmcSi8);
                    if (mY3jR2 == null || !mY3jR2.getString().equals(str4)) {
                        lx1jI2.setBagAttribute(jmXmcSi8, new Q5YIo(str4));
                    }
                    JmXmcSi jmXmcSi9 = SFMiYa.sxIF4R1;
                    if (lx1jI2.getBagAttribute(jmXmcSi9) == null) {
                        lx1jI2.setBagAttribute(jmXmcSi9, createSubjectKeyId(certificateEngineGetCertificate2.getPublicKey()));
                    }
                    Enumeration bagAttributeKeys2 = lx1jI2.getBagAttributeKeys();
                    z11 = false;
                    while (bagAttributeKeys2.hasMoreElements()) {
                        JmXmcSi jmXmcSi10 = (JmXmcSi) bagAttributeKeys2.nextElement();
                        Enumeration enumeration = bagAttributeKeys2;
                        W7Cnq5 w7Cnq14 = new W7Cnq5();
                        w7Cnq14.eszJ2B0a(jmXmcSi10);
                        w7Cnq14.eszJ2B0a(new Ctz0A(lx1jI2.getBagAttribute(jmXmcSi10)));
                        w7Cnq13.eszJ2B0a(new FjjWA4N(w7Cnq14));
                        bagAttributeKeys2 = enumeration;
                        str = str;
                        z11 = true;
                    }
                } else {
                    z11 = false;
                }
                String str5 = str;
                if (!z11) {
                    W7Cnq5 w7Cnq15 = new W7Cnq5();
                    w7Cnq15.eszJ2B0a(SFMiYa.sxIF4R1);
                    w7Cnq15.eszJ2B0a(new Ctz0A(createSubjectKeyId(certificateEngineGetCertificate2.getPublicKey())));
                    w7Cnq13.eszJ2B0a(new FjjWA4N(w7Cnq15));
                    W7Cnq5 w7Cnq16 = new W7Cnq5();
                    w7Cnq16.eszJ2B0a(SFMiYa.tV9jQB5);
                    w7Cnq16.eszJ2B0a(new Ctz0A(new Q5YIo(str4)));
                    w7Cnq13.eszJ2B0a(new FjjWA4N(w7Cnq16));
                }
                w7Cnq12.eszJ2B0a(new p486pr.Jg4Z0Io9(SFMiYa.kwniG, aAnYcst5.toASN1Primitive(), new Ctz0A(w7Cnq13)));
                hashtable.put(certificateEngineGetCertificate2, certificateEngineGetCertificate2);
                aAnYcst = aAnYcst4;
                str = str5;
            } catch (CertificateEncodingException e11) {
                throw new IOException("Error encoding certificate: " + e11.toString());
            }
        }
        AAnYcst aAnYcst6 = aAnYcst;
        String str6 = str;
        Enumeration enumerationKeys4 = this.certs.keys();
        while (enumerationKeys4.hasMoreElements()) {
            try {
                String str7 = (String) enumerationKeys4.nextElement();
                Certificate certificate = (Certificate) this.certs.get(str7);
                if (this.keys.get(str7) == null) {
                    w7Cnq12.eszJ2B0a(createSafeBag(str7, certificate));
                    hashtable.put(certificate, certificate);
                }
            } catch (CertificateEncodingException e12) {
                throw new IOException("Error encoding certificate: " + e12.toString());
            }
        }
        Set usedCertificateSet = getUsedCertificateSet();
        Enumeration enumerationKeys5 = this.chainCerts.keys();
        while (enumerationKeys5.hasMoreElements()) {
            try {
                Certificate certificate2 = (Certificate) this.chainCerts.get((CertId) enumerationKeys5.nextElement());
                if (usedCertificateSet.contains(certificate2) && hashtable.get(certificate2) == null) {
                    p486pr.AAnYcst aAnYcst7 = new p486pr.AAnYcst(SFMiYa.rxiMtKDl, new BcXKTU(certificate2.getEncoded()));
                    W7Cnq5 w7Cnq17 = new W7Cnq5();
                    if (certificate2 instanceof p547rs.Lx1jI) {
                        p547rs.Lx1jI lx1jI3 = (p547rs.Lx1jI) certificate2;
                        Enumeration bagAttributeKeys3 = lx1jI3.getBagAttributeKeys();
                        while (bagAttributeKeys3.hasMoreElements()) {
                            JmXmcSi jmXmcSi11 = (JmXmcSi) bagAttributeKeys3.nextElement();
                            if (!jmXmcSi11.mTWLV(SFMiYa.sxIF4R1)) {
                                W7Cnq5 w7Cnq18 = new W7Cnq5();
                                w7Cnq18.eszJ2B0a(jmXmcSi11);
                                w7Cnq18.eszJ2B0a(new Ctz0A(lx1jI3.getBagAttribute(jmXmcSi11)));
                                w7Cnq17.eszJ2B0a(new FjjWA4N(w7Cnq18));
                            }
                        }
                    }
                    w7Cnq12.eszJ2B0a(new p486pr.Jg4Z0Io9(SFMiYa.kwniG, aAnYcst7.toASN1Primitive(), new Ctz0A(w7Cnq17)));
                }
            } catch (CertificateEncodingException e13) {
                throw new IOException("Error encoding certificate: " + e13.toString());
            }
        }
        byte[] bArrCryptData = cryptData(true, aAnYcst6, cArr, false, new FjjWA4N(w7Cnq12).eLbhX59K(ASN1Encoding.DER));
        JmXmcSi jmXmcSi12 = SFMiYa.pIeOLUO0;
        p486pr.RFQ3AA8 rfq3aa8 = new p486pr.RFQ3AA8(jmXmcSi12, new ECK8f(new p486pr.MY3jR(new p486pr.RFQ3AA8[]{new p486pr.RFQ3AA8(jmXmcSi12, eCK8f), new p486pr.RFQ3AA8(SFMiYa.pv6OM, new N1vNRFSd(jmXmcSi12, aAnYcst6, new ECK8f(bArrCryptData)).toASN1Primitive())}).eLbhX59K(z10 ? ASN1Encoding.DER : str6)));
        byte[] bArr3 = new byte[this.saltLength];
        this.random.nextBytes(bArr3);
        byte[] bArrEgsKh = ((Jg4Z0Io9) rfq3aa8.zDWsfFRp()).egsKh();
        if (this.keyAlgorithm.mTWLV(p427nr.AAnYcst.yiLiUsMh)) {
            hicDZW = null;
        } else {
            try {
                hicDZW = new p486pr.HicDZW(new NUIvmoc(this.macAlgorithm, calculatePbeMac(this.macAlgorithm.zDWsfFRp(), bArr3, this.itCount, cArr, false, bArrEgsKh)), bArr3, this.itCount);
            } catch (Exception e14) {
                throw new IOException("error constructing MAC: " + e14.toString());
            }
        }
        new U080F(rfq3aa8, hicDZW).aXYSYCVY(outputStream, z10 ? ASN1Encoding.DER : str6);
    }

    private RkdvoZ getAlgParams(JmXmcSi jmXmcSi) {
        if (jmXmcSi.mTWLV(p427nr.AAnYcst.eImdmIyv) || jmXmcSi.mTWLV(p427nr.AAnYcst.sVizei)) {
            byte[] bArr = new byte[16];
            this.random.nextBytes(bArr);
            return new BcXKTU(bArr);
        }
        if (!jmXmcSi.mTWLV(p427nr.AAnYcst.wtGiK9b) && !jmXmcSi.mTWLV(p427nr.AAnYcst.yiLiUsMh)) {
            throw new IllegalStateException("unknown encryption OID in getAlgParams()");
        }
        byte[] bArr2 = new byte[12];
        this.random.nextBytes(bArr2);
        return new Vr.RFQ3AA8(bArr2, 16).toASN1Primitive();
    }

    private static byte[] getDigest(O0DWnU o0DWnU) {
        LksRT6 lksRT6ELbhX59K = Tr.MY3jR.eLbhX59K();
        byte[] bArr = new byte[lksRT6ELbhX59K.getDigestSize()];
        byte[] bArrWtGiK9b = o0DWnU.dUI84().wtGiK9b();
        lksRT6ELbhX59K.update(bArrWtGiK9b, 0, bArrWtGiK9b.length);
        lksRT6ELbhX59K.doFinal(bArr, 0);
        return bArr;
    }

    private static int getKeyLength(JmXmcSi jmXmcSi) {
        return (jmXmcSi.mTWLV(p427nr.AAnYcst.sVizei) || jmXmcSi.mTWLV(p427nr.AAnYcst.yiLiUsMh)) ? 32 : 16;
    }

    private Set getUsedCertificateSet() {
        HashSet hashSet = new HashSet();
        Enumeration enumerationKeys = this.keys.keys();
        while (enumerationKeys.hasMoreElements()) {
            Certificate[] certificateArrEngineGetCertificateChain = engineGetCertificateChain((String) enumerationKeys.nextElement());
            for (int i10 = 0; i10 != certificateArrEngineGetCertificateChain.length; i10++) {
                hashSet.add(certificateArrEngineGetCertificateChain[i10]);
            }
        }
        Enumeration enumerationKeys2 = this.certs.keys();
        while (enumerationKeys2.hasMoreElements()) {
            hashSet.add(engineGetCertificate((String) enumerationKeys2.nextElement()));
        }
        return hashSet;
    }

    private static boolean isPBKDF2(JmXmcSi jmXmcSi) {
        return jmXmcSi.mTWLV(p427nr.AAnYcst.sVizei) || jmXmcSi.mTWLV(p427nr.AAnYcst.yiLiUsMh) || jmXmcSi.mTWLV(p427nr.AAnYcst.eImdmIyv) || jmXmcSi.mTWLV(p427nr.AAnYcst.wtGiK9b);
    }

    private void processKeyBag(p486pr.Jg4Z0Io9 jg4Z0Io9) throws IOException {
        PrivateKey privateKey = BouncyCastleProvider.getPrivateKey(VI3TfJlk.ivfTYNl(jg4Z0Io9.dUI84()));
        p547rs.Lx1jI lx1jI = (p547rs.Lx1jI) privateKey;
        Enumeration enumerationCeTXybVl = jg4Z0Io9.zDWsfFRp().ceTXybVl();
        Jg4Z0Io9 jg4Z0Io10 = null;
        String string = null;
        while (enumerationCeTXybVl.hasMoreElements()) {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(enumerationCeTXybVl.nextElement());
            JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(aliKj1IEgsKh.ceTXybVl(0));
            p211gr.ItX6BnZf itX6BnZfFk0tr = p211gr.ItX6BnZf.fk0tr(aliKj1IEgsKh.ceTXybVl(1));
            if (itX6BnZfFk0tr.size() > 0) {
                RkdvoZ rkdvoZ = (RkdvoZ) itX6BnZfFk0tr.egsKh(0);
                XbU7b bagAttribute = lx1jI.getBagAttribute(jmXmcSiSgXstV);
                if (bagAttribute == null) {
                    lx1jI.setBagAttribute(jmXmcSiSgXstV, rkdvoZ);
                } else if (!bagAttribute.toASN1Primitive().mTWLV(rkdvoZ)) {
                    throw new IOException("attempt to add existing attribute with different value");
                }
                if (jmXmcSiSgXstV.mTWLV(SFMiYa.tV9jQB5)) {
                    string = ((p211gr.MY3jR) rkdvoZ).getString();
                    this.keys.put(string, privateKey);
                } else if (jmXmcSiSgXstV.mTWLV(SFMiYa.sxIF4R1)) {
                    jg4Z0Io10 = (Jg4Z0Io9) rkdvoZ;
                }
            }
        }
        String str = new String(xt.XbU7b.zDWsfFRp(jg4Z0Io10.egsKh()));
        if (string == null) {
            this.keys.put(str, privateKey);
        } else {
            this.localIds.put(string, str);
        }
    }

    private boolean processShroudedKeyBag(p486pr.Jg4Z0Io9 jg4Z0Io9, char[] cArr, boolean z10) throws IOException {
        String string;
        RkdvoZ rkdvoZ;
        p486pr.XbU7b xbU7bDUI84 = p486pr.XbU7b.dUI84(jg4Z0Io9.dUI84());
        PrivateKey privateKeyUnwrapKey = unwrapKey(xbU7bDUI84.ivfTYNl(), xbU7bDUI84.zDWsfFRp(), cArr, z10);
        Jg4Z0Io9 jg4Z0Io10 = null;
        if (jg4Z0Io9.zDWsfFRp() != null) {
            Enumeration enumerationCeTXybVl = jg4Z0Io9.zDWsfFRp().ceTXybVl();
            string = null;
            Jg4Z0Io9 jg4Z0Io11 = null;
            while (enumerationCeTXybVl.hasMoreElements()) {
                AliKj1I aliKj1I = (AliKj1I) enumerationCeTXybVl.nextElement();
                JmXmcSi jmXmcSi = (JmXmcSi) aliKj1I.ceTXybVl(0);
                p211gr.ItX6BnZf itX6BnZf = (p211gr.ItX6BnZf) aliKj1I.ceTXybVl(1);
                if (itX6BnZf.size() > 0) {
                    rkdvoZ = (RkdvoZ) itX6BnZf.egsKh(0);
                    if (privateKeyUnwrapKey instanceof p547rs.Lx1jI) {
                        p547rs.Lx1jI lx1jI = (p547rs.Lx1jI) privateKeyUnwrapKey;
                        XbU7b bagAttribute = lx1jI.getBagAttribute(jmXmcSi);
                        if (bagAttribute == null) {
                            lx1jI.setBagAttribute(jmXmcSi, rkdvoZ);
                        } else if (!bagAttribute.toASN1Primitive().mTWLV(rkdvoZ)) {
                            throw new IOException("attempt to add existing attribute with different value");
                        }
                    }
                } else {
                    rkdvoZ = null;
                }
                if (jmXmcSi.mTWLV(SFMiYa.tV9jQB5)) {
                    string = ((p211gr.MY3jR) rkdvoZ).getString();
                    this.keys.put(string, privateKeyUnwrapKey);
                } else if (jmXmcSi.mTWLV(SFMiYa.sxIF4R1)) {
                    jg4Z0Io11 = (Jg4Z0Io9) rkdvoZ;
                }
            }
            jg4Z0Io10 = jg4Z0Io11;
        } else {
            string = null;
        }
        if (jg4Z0Io10 == null) {
            this.keys.put("unmarked", privateKeyUnwrapKey);
            return true;
        }
        String str = new String(xt.XbU7b.zDWsfFRp(jg4Z0Io10.egsKh()));
        if (string == null) {
            this.keys.put(str, privateKeyUnwrapKey);
        } else {
            this.localIds.put(string, str);
        }
        return false;
    }

    private int validateIterationCount(BigInteger bigInteger) {
        int iQLLw0g = wt.AAnYcst.qLLw0g(bigInteger);
        if (iQLLw0g < 0) {
            throw new IllegalStateException("negative iteration count found");
        }
        BigInteger bigIntegerEszJ2B0a = wt.U080F.eszJ2B0a(PKCS12_MAX_IT_COUNT_PROPERTY);
        if (bigIntegerEszJ2B0a == null || wt.AAnYcst.qLLw0g(bigIntegerEszJ2B0a) >= iQLLw0g) {
            return iQLLw0g;
        }
        throw new IllegalStateException("iteration count " + iQLLw0g + " greater than " + wt.AAnYcst.qLLw0g(bigIntegerEszJ2B0a));
    }

    public byte[] cryptData(boolean z10, AAnYcst aAnYcst, char[] cArr, boolean z11, byte[] bArr) throws IOException {
        JmXmcSi jmXmcSiZDWsfFRp = aAnYcst.zDWsfFRp();
        int i10 = z10 ? 1 : 2;
        if (jmXmcSiZDWsfFRp.fIz14cTt(SFMiYa.zqwV0)) {
            VVpVRy vVpVRyIvfTYNl = VVpVRy.ivfTYNl(aAnYcst.qLLw0g());
            try {
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(vVpVRyIvfTYNl.zDWsfFRp(), wt.AAnYcst.qLLw0g(vVpVRyIvfTYNl.dUI84()));
                p335ks.HicDZW hicDZW = new p335ks.HicDZW(cArr, z11);
                Cipher cipherEszJ2B0a = this.helper.eszJ2B0a(jmXmcSiZDWsfFRp.d3penA());
                cipherEszJ2B0a.init(i10, hicDZW, pBEParameterSpec);
                return cipherEszJ2B0a.doFinal(bArr);
            } catch (Exception e10) {
                throw new IOException("exception decrypting data - " + e10.toString());
            }
        }
        if (!jmXmcSiZDWsfFRp.mTWLV(SFMiYa.pXVfQS)) {
            throw new IOException("unknown PBE algorithm: " + jmXmcSiZDWsfFRp);
        }
        try {
            return createCipher(i10, cArr, aAnYcst).doFinal(bArr);
        } catch (Exception e11) {
            throw new IOException("exception decrypting data - " + e11.toString());
        }
    }

    @Override // java.security.KeyStoreSpi
    public Enumeration engineAliases() {
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationKeys.hasMoreElements()) {
            hashtable.put(enumerationKeys.nextElement(), "cert");
        }
        Enumeration enumerationKeys2 = this.keys.keys();
        while (enumerationKeys2.hasMoreElements()) {
            String str = (String) enumerationKeys2.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.keys();
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineContainsAlias(String str) {
        return (this.certs.get(str) == null && this.keys.get(str) == null) ? false : true;
    }

    @Override // java.security.KeyStoreSpi
    public void engineDeleteEntry(String str) throws KeyStoreException {
        String str2;
        Certificate certificate;
        Certificate certificate2 = (Certificate) this.certs.remove(str);
        if (certificate2 != null) {
            this.chainCerts.remove(new CertId(certificate2.getPublicKey()));
        }
        if (((Key) this.keys.remove(str)) == null || (str2 = (String) this.localIds.remove(str)) == null || (certificate = (Certificate) this.keyCerts.remove(str2)) == null) {
            return;
        }
        this.chainCerts.remove(new CertId(certificate.getPublicKey()));
    }

    @Override // java.security.KeyStoreSpi
    public Certificate engineGetCertificate(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null alias passed to getCertificate.");
        }
        Certificate certificate = (Certificate) this.certs.get(str);
        if (certificate != null) {
            return certificate;
        }
        String str2 = (String) this.localIds.get(str);
        return (Certificate) (str2 != null ? this.keyCerts.get(str2) : this.keyCerts.get(str));
    }

    @Override // java.security.KeyStoreSpi
    public String engineGetCertificateAlias(Certificate certificate) {
        Enumeration enumerationElements = this.certs.elements();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationElements.hasMoreElements()) {
            Certificate certificate2 = (Certificate) enumerationElements.nextElement();
            String str = (String) enumerationKeys.nextElement();
            if (certificate2.equals(certificate)) {
                return str;
            }
        }
        Enumeration enumerationElements2 = this.keyCerts.elements();
        Enumeration enumerationKeys2 = this.keyCerts.keys();
        while (enumerationElements2.hasMoreElements()) {
            Certificate certificate3 = (Certificate) enumerationElements2.nextElement();
            String str2 = (String) enumerationKeys2.nextElement();
            if (certificate3.equals(certificate)) {
                return str2;
            }
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public Certificate[] engineGetCertificateChain(String str) {
        byte[] bArrIvfTYNl;
        if (str == null) {
            throw new IllegalArgumentException("null alias passed to getCertificateChain.");
        }
        Certificate[] certificateArr = null;
        if (!engineIsKeyEntry(str)) {
            return null;
        }
        Certificate certificateEngineGetCertificate = engineGetCertificate(str);
        if (certificateEngineGetCertificate != null) {
            Vector vector = new Vector();
            while (certificateEngineGetCertificate != null) {
                X509Certificate x509Certificate = (X509Certificate) certificateEngineGetCertificate;
                byte[] extensionValue = x509Certificate.getExtensionValue(p696wr.Jg4Z0Io9.gzG2nSGx.d3penA());
                Certificate certificate = (extensionValue == null || (bArrIvfTYNl = p696wr.HicDZW.zDWsfFRp(Jg4Z0Io9.fk0tr(extensionValue).egsKh()).ivfTYNl()) == null) ? null : (Certificate) this.chainCerts.get(new CertId(bArrIvfTYNl));
                if (certificate == null) {
                    Principal issuerDN = x509Certificate.getIssuerDN();
                    if (!issuerDN.equals(x509Certificate.getSubjectDN())) {
                        Enumeration enumerationKeys = this.chainCerts.keys();
                        while (enumerationKeys.hasMoreElements()) {
                            X509Certificate x509Certificate2 = (X509Certificate) this.chainCerts.get(enumerationKeys.nextElement());
                            if (x509Certificate2.getSubjectDN().equals(issuerDN)) {
                                try {
                                    x509Certificate.verify(x509Certificate2.getPublicKey());
                                    certificate = x509Certificate2;
                                    break;
                                } catch (Exception unused) {
                                    continue;
                                }
                            }
                        }
                    }
                }
                if (!vector.contains(certificateEngineGetCertificate)) {
                    vector.addElement(certificateEngineGetCertificate);
                    if (certificate != certificateEngineGetCertificate) {
                        certificateEngineGetCertificate = certificate;
                    }
                }
                certificateEngineGetCertificate = null;
            }
            int size = vector.size();
            certificateArr = new Certificate[size];
            for (int i10 = 0; i10 != size; i10++) {
                certificateArr[i10] = (Certificate) vector.elementAt(i10);
            }
        }
        return certificateArr;
    }

    @Override // java.security.KeyStoreSpi
    public Date engineGetCreationDate(String str) {
        if (str == null) {
            throw new NullPointerException("alias == null");
        }
        if (this.keys.get(str) == null && this.certs.get(str) == null) {
            return null;
        }
        return new Date();
    }

    @Override // java.security.KeyStoreSpi
    public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
        if (str != null) {
            return (Key) this.keys.get(str);
        }
        throw new IllegalArgumentException("null alias passed to getKey.");
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsCertificateEntry(String str) {
        return this.certs.get(str) != null && this.keys.get(str) == null;
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsKeyEntry(String str) {
        return this.keys.get(str) != null;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0323  */
    /* JADX WARN: Code duplicated, block: B:117:0x032a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0332  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [org.bouncycastle.jcajce.provider.keystore.pkcs12.PKCS12KeyStoreSpi$IgnoresCaseHashtable] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.security.cert.Certificate] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [gr.Jg4Z0Io9] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) throws IOException {
        char[] cArr2;
        boolean z10;
        boolean z11;
        boolean zProcessShroudedKeyBag;
        boolean z12;
        ?? r10;
        ?? string;
        int i10;
        boolean z13;
        if (inputStream == null) {
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        bufferedInputStream.mark(10);
        int i11 = bufferedInputStream.read();
        if (i11 < 0) {
            throw new EOFException("no data in keystore stream");
        }
        if (i11 != 48) {
            throw new IOException("stream does not represent a PKCS12 key store");
        }
        bufferedInputStream.reset();
        try {
            U080F u080fIvfTYNl = U080F.ivfTYNl(new p211gr.U080F(bufferedInputStream).uTIfLNK0());
            p486pr.RFQ3AA8 rfq3aa8ZDWsfFRp = u080fIvfTYNl.zDWsfFRp();
            Vector vector = new Vector();
            int i12 = 0;
            if (u080fIvfTYNl.dUI84() == null) {
                cArr2 = cArr;
                z10 = false;
                z11 = true;
            } else {
                if (cArr == null) {
                    throw new NullPointerException("no password supplied when one expected");
                }
                p486pr.HicDZW hicDZWDUI84 = u080fIvfTYNl.dUI84();
                NUIvmoc nUIvmocDUI84 = hicDZWDUI84.dUI84();
                this.macAlgorithm = nUIvmocDUI84.zDWsfFRp();
                byte[] bArrQLLw0g = hicDZWDUI84.qLLw0g();
                this.itCount = validateIterationCount(hicDZWDUI84.ivfTYNl());
                this.saltLength = bArrQLLw0g.length;
                byte[] bArrEgsKh = ((Jg4Z0Io9) rfq3aa8ZDWsfFRp.zDWsfFRp()).egsKh();
                try {
                    cArr2 = cArr;
                    byte[] bArrCalculatePbeMac = calculatePbeMac(this.macAlgorithm.zDWsfFRp(), bArrQLLw0g, this.itCount, cArr2, false, bArrEgsKh);
                    byte[] bArrIvfTYNl = nUIvmocDUI84.ivfTYNl();
                    if (wt.MY3jR.n84TFkA9(bArrCalculatePbeMac, bArrIvfTYNl)) {
                        z10 = false;
                    } else {
                        if (cArr2.length > 0) {
                            throw new IOException("PKCS12 key store mac invalid - wrong password or corrupted file.");
                        }
                        if (!wt.MY3jR.n84TFkA9(calculatePbeMac(this.macAlgorithm.zDWsfFRp(), bArrQLLw0g, this.itCount, cArr2, true, bArrEgsKh), bArrIvfTYNl)) {
                            throw new IOException("PKCS12 key store mac invalid - wrong password or corrupted file.");
                        }
                        z10 = true;
                    }
                    z11 = false;
                } catch (IOException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new IOException("error constructing MAC: " + e11.toString());
                }
            }
            AnonymousClass1 anonymousClass1 = null;
            this.keys = new IgnoresCaseHashtable();
            this.localIds = new IgnoresCaseHashtable();
            if (rfq3aa8ZDWsfFRp.ivfTYNl().mTWLV(SFMiYa.pIeOLUO0)) {
                p486pr.RFQ3AA8[] rfq3aa8ArrIvfTYNl = p486pr.MY3jR.dUI84(Jg4Z0Io9.fk0tr(rfq3aa8ZDWsfFRp.zDWsfFRp()).egsKh()).ivfTYNl();
                int i13 = 0;
                zProcessShroudedKeyBag = false;
                z12 = true;
                while (i13 != rfq3aa8ArrIvfTYNl.length) {
                    if (rfq3aa8ArrIvfTYNl[i13].ivfTYNl().mTWLV(SFMiYa.pIeOLUO0)) {
                        AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(Jg4Z0Io9.fk0tr(rfq3aa8ArrIvfTYNl[i13].zDWsfFRp()).egsKh());
                        for (int i14 = 0; i14 != aliKj1IEgsKh.size(); i14++) {
                            p486pr.Jg4Z0Io9 jg4Z0Io9QLLw0g = p486pr.Jg4Z0Io9.qLLw0g(aliKj1IEgsKh.ceTXybVl(i14));
                            if (jg4Z0Io9QLLw0g.ivfTYNl().mTWLV(SFMiYa.eGN7m5)) {
                                zProcessShroudedKeyBag = processShroudedKeyBag(jg4Z0Io9QLLw0g, cArr2, z10);
                                z12 = false;
                            } else if (jg4Z0Io9QLLw0g.ivfTYNl().mTWLV(SFMiYa.kwniG)) {
                                vector.addElement(jg4Z0Io9QLLw0g);
                            } else if (jg4Z0Io9QLLw0g.ivfTYNl().mTWLV(SFMiYa.kYt7w)) {
                                processKeyBag(jg4Z0Io9QLLw0g);
                            } else {
                                PrintStream printStream = System.out;
                                Objects.toString(jg4Z0Io9QLLw0g.ivfTYNl());
                                printStream.getClass();
                                PrintStream printStream2 = System.out;
                                p607tr.MY3jR.eLbhX59K(jg4Z0Io9QLLw0g);
                                printStream2.getClass();
                            }
                        }
                        z13 = z10;
                    } else if (rfq3aa8ArrIvfTYNl[i13].ivfTYNl().mTWLV(SFMiYa.pv6OM)) {
                        N1vNRFSd n1vNRFSdDUI84 = N1vNRFSd.dUI84(rfq3aa8ArrIvfTYNl[i13].zDWsfFRp());
                        char[] cArr3 = cArr2;
                        boolean z14 = z10;
                        byte[] bArrCryptData = cryptData(false, n1vNRFSdDUI84.ivfTYNl(), cArr3, z14, n1vNRFSdDUI84.zDWsfFRp().egsKh());
                        z13 = z14;
                        cArr2 = cArr3;
                        AliKj1I aliKj1IEgsKh2 = AliKj1I.egsKh(bArrCryptData);
                        for (int i15 = 0; i15 != aliKj1IEgsKh2.size(); i15++) {
                            p486pr.Jg4Z0Io9 jg4Z0Io9QLLw0g2 = p486pr.Jg4Z0Io9.qLLw0g(aliKj1IEgsKh2.ceTXybVl(i15));
                            if (jg4Z0Io9QLLw0g2.ivfTYNl().mTWLV(SFMiYa.kwniG)) {
                                vector.addElement(jg4Z0Io9QLLw0g2);
                            } else if (jg4Z0Io9QLLw0g2.ivfTYNl().mTWLV(SFMiYa.eGN7m5)) {
                                zProcessShroudedKeyBag = processShroudedKeyBag(jg4Z0Io9QLLw0g2, cArr2, z13);
                            } else if (jg4Z0Io9QLLw0g2.ivfTYNl().mTWLV(SFMiYa.kYt7w)) {
                                processKeyBag(jg4Z0Io9QLLw0g2);
                            } else {
                                PrintStream printStream3 = System.out;
                                Objects.toString(jg4Z0Io9QLLw0g2.ivfTYNl());
                                printStream3.getClass();
                                PrintStream printStream4 = System.out;
                                p607tr.MY3jR.eLbhX59K(jg4Z0Io9QLLw0g2);
                                printStream4.getClass();
                            }
                        }
                        z12 = false;
                    } else {
                        z13 = z10;
                        PrintStream printStream5 = System.out;
                        rfq3aa8ArrIvfTYNl[i13].ivfTYNl().d3penA();
                        printStream5.getClass();
                        PrintStream printStream6 = System.out;
                        p607tr.MY3jR.eLbhX59K(rfq3aa8ArrIvfTYNl[i13].zDWsfFRp());
                        printStream6.getClass();
                    }
                    i13++;
                    z10 = z13;
                }
            } else {
                zProcessShroudedKeyBag = false;
                z12 = true;
            }
            this.certs = new IgnoresCaseHashtable();
            this.chainCerts = new Hashtable();
            this.keyCerts = new Hashtable();
            int i16 = 0;
            while (i16 != vector.size()) {
                p486pr.Jg4Z0Io9 jg4Z0Io9 = (p486pr.Jg4Z0Io9) vector.elementAt(i16);
                p486pr.AAnYcst aAnYcstDUI84 = p486pr.AAnYcst.dUI84(jg4Z0Io9.dUI84());
                if (!aAnYcstDUI84.zDWsfFRp().mTWLV(SFMiYa.rxiMtKDl)) {
                    throw new RuntimeException("Unsupported certificate type: " + aAnYcstDUI84.zDWsfFRp());
                }
                try {
                    ?? GenerateCertificate = this.certFact.generateCertificate(new ByteArrayInputStream(((Jg4Z0Io9) aAnYcstDUI84.ivfTYNl()).egsKh()));
                    if (jg4Z0Io9.zDWsfFRp() != null) {
                        Enumeration enumerationCeTXybVl = jg4Z0Io9.zDWsfFRp().ceTXybVl();
                        r10 = anonymousClass1;
                        string = r10;
                        while (enumerationCeTXybVl.hasMoreElements()) {
                            AliKj1I aliKj1IEgsKh3 = AliKj1I.egsKh(enumerationCeTXybVl.nextElement());
                            JmXmcSi jmXmcSiSgXstV = JmXmcSi.sgXstV(aliKj1IEgsKh3.ceTXybVl(i12));
                            p211gr.ItX6BnZf itX6BnZfFk0tr = p211gr.ItX6BnZf.fk0tr(aliKj1IEgsKh3.ceTXybVl(1));
                            if (itX6BnZfFk0tr.size() > 0) {
                                RkdvoZ rkdvoZ = (RkdvoZ) itX6BnZfFk0tr.egsKh(i12);
                                if (GenerateCertificate instanceof p547rs.Lx1jI) {
                                    p547rs.Lx1jI lx1jI = (p547rs.Lx1jI) GenerateCertificate;
                                    XbU7b bagAttribute = lx1jI.getBagAttribute(jmXmcSiSgXstV);
                                    if (bagAttribute != null) {
                                        if (jmXmcSiSgXstV.mTWLV(SFMiYa.sxIF4R1)) {
                                            String strOsx7Pl0E = xt.XbU7b.osx7Pl0E(((Jg4Z0Io9) rkdvoZ).egsKh());
                                            if (!this.keys.keys.containsKey(strOsx7Pl0E) && !this.localIds.keys.containsKey(strOsx7Pl0E)) {
                                                i12 = 0;
                                            }
                                        }
                                        if (!bagAttribute.toASN1Primitive().mTWLV(rkdvoZ)) {
                                            throw new IOException("attempt to add existing attribute with different value");
                                        }
                                    } else {
                                        i10 = i16;
                                        if (itX6BnZfFk0tr.size() > 1) {
                                            lx1jI.setBagAttribute(jmXmcSiSgXstV, itX6BnZfFk0tr);
                                        } else {
                                            lx1jI.setBagAttribute(jmXmcSiSgXstV, rkdvoZ);
                                        }
                                        if (jmXmcSiSgXstV.mTWLV(SFMiYa.tV9jQB5)) {
                                            r10 = r10;
                                            string = ((p211gr.MY3jR) rkdvoZ).getString();
                                        } else {
                                            r10 = r10;
                                            string = string;
                                            if (jmXmcSiSgXstV.mTWLV(SFMiYa.sxIF4R1)) {
                                                r10 = (Jg4Z0Io9) rkdvoZ;
                                                string = string;
                                            }
                                        }
                                    }
                                }
                                i10 = i16;
                                if (jmXmcSiSgXstV.mTWLV(SFMiYa.tV9jQB5)) {
                                    r10 = r10;
                                    string = ((p211gr.MY3jR) rkdvoZ).getString();
                                } else {
                                    r10 = r10;
                                    string = string;
                                    if (jmXmcSiSgXstV.mTWLV(SFMiYa.sxIF4R1)) {
                                        r10 = (Jg4Z0Io9) rkdvoZ;
                                        string = string;
                                    }
                                }
                            } else {
                                i10 = i16;
                                r10 = r10;
                                string = string;
                            }
                            i16 = i10;
                            i12 = 0;
                        }
                    } else {
                        r10 = 0;
                        string = 0;
                    }
                    int i17 = i16;
                    this.chainCerts.put(new CertId(GenerateCertificate.getPublicKey()), GenerateCertificate);
                    if (!zProcessShroudedKeyBag) {
                        if (r10 != 0) {
                            this.keyCerts.put(new String(xt.XbU7b.zDWsfFRp(r10.egsKh())), GenerateCertificate);
                        }
                        if (string != 0) {
                            this.certs.put(string, GenerateCertificate);
                        }
                    } else if (this.keyCerts.isEmpty()) {
                        String str = new String(xt.XbU7b.zDWsfFRp(createSubjectKeyId(GenerateCertificate.getPublicKey()).zDWsfFRp()));
                        this.keyCerts.put(str, GenerateCertificate);
                        IgnoresCaseHashtable ignoresCaseHashtable = this.keys;
                        ignoresCaseHashtable.put(str, ignoresCaseHashtable.remove("unmarked"));
                    }
                    i16 = i17 + 1;
                    i12 = 0;
                    anonymousClass1 = null;
                } catch (Exception e12) {
                    throw new RuntimeException(e12.toString());
                }
            }
            if (z11 && z12 && cArr2 != null && cArr2.length != 0 && !wt.U080F.zDWsfFRp("org.bouncycastle.pkcs12.ignore_useless_passwd")) {
                throw new IOException("password supplied for keystore that does not require one");
            }
        } catch (Exception e13) {
            throw new IOException(e13.getMessage());
        }
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineProbe(InputStream inputStream) throws IOException {
        return false;
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        if (this.keys.get(str) == null) {
            this.certs.put(str, certificate);
            this.chainCerts.put(new CertId(certificate.getPublicKey()), certificate);
        } else {
            throw new KeyStoreException("There is a key entry with the name " + str + ".");
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        if (!(key instanceof PrivateKey)) {
            throw new KeyStoreException("PKCS12 does not support non-PrivateKeys");
        }
        if (key != null && certificateArr == null) {
            throw new KeyStoreException("no certificate chain for private key");
        }
        if (this.keys.get(str) != null) {
            engineDeleteEntry(str);
        }
        this.keys.put(str, key);
        if (certificateArr != null) {
            this.certs.put(str, certificateArr[0]);
            for (int i10 = 0; i10 != certificateArr.length; i10++) {
                this.chainCerts.put(new CertId(certificateArr[i10].getPublicKey()), certificateArr[i10]);
            }
        }
    }

    @Override // java.security.KeyStoreSpi
    public int engineSize() {
        Hashtable hashtable = new Hashtable();
        Enumeration enumerationKeys = this.certs.keys();
        while (enumerationKeys.hasMoreElements()) {
            hashtable.put(enumerationKeys.nextElement(), "cert");
        }
        Enumeration enumerationKeys2 = this.keys.keys();
        while (enumerationKeys2.hasMoreElements()) {
            String str = (String) enumerationKeys2.nextElement();
            if (hashtable.get(str) == null) {
                hashtable.put(str, "key");
            }
        }
        return hashtable.size();
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) throws IOException {
        doStore(outputStream, cArr, false);
    }

    public void setRandom(SecureRandom secureRandom) {
        this.random = secureRandom;
    }

    public PrivateKey unwrapKey(AAnYcst aAnYcst, byte[] bArr, char[] cArr, boolean z10) throws IOException {
        Key keyUnwrap;
        JmXmcSi jmXmcSiZDWsfFRp = aAnYcst.zDWsfFRp();
        try {
            if (jmXmcSiZDWsfFRp.fIz14cTt(SFMiYa.zqwV0)) {
                VVpVRy vVpVRyIvfTYNl = VVpVRy.ivfTYNl(aAnYcst.qLLw0g());
                PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(vVpVRyIvfTYNl.zDWsfFRp(), validateIterationCount(vVpVRyIvfTYNl.dUI84()));
                Cipher cipherEszJ2B0a = this.helper.eszJ2B0a(jmXmcSiZDWsfFRp.d3penA());
                cipherEszJ2B0a.init(4, new p335ks.HicDZW(cArr, z10), pBEParameterSpec);
                keyUnwrap = cipherEszJ2B0a.unwrap(bArr, "", 2);
            } else {
                if (!jmXmcSiZDWsfFRp.mTWLV(SFMiYa.pXVfQS)) {
                    throw new IOException("exception unwrapping private key - cannot recognise: " + jmXmcSiZDWsfFRp);
                }
                keyUnwrap = createCipher(4, cArr, aAnYcst).unwrap(bArr, "", 2);
            }
            return (PrivateKey) keyUnwrap;
        } catch (Exception e10) {
            throw new IOException("exception unwrapping private key - " + e10.toString());
        }
    }

    public byte[] wrapKey(String str, Key key, VVpVRy vVpVRy, char[] cArr) throws IOException {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr);
        try {
            SecretKeyFactory secretKeyFactoryIvfTYNl = this.helper.ivfTYNl(str);
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(vVpVRy.zDWsfFRp(), wt.AAnYcst.qLLw0g(vVpVRy.dUI84()));
            Cipher cipherEszJ2B0a = this.helper.eszJ2B0a(str);
            cipherEszJ2B0a.init(3, secretKeyFactoryIvfTYNl.generateSecret(pBEKeySpec), pBEParameterSpec);
            return cipherEszJ2B0a.wrap(key);
        } catch (Exception e10) {
            throw new IOException("exception encrypting data - " + e10.toString());
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        if (loadStoreParameter == null) {
            engineLoad(null, null);
            return;
        }
        throw new IllegalArgumentException("no support for 'param' of type " + loadStoreParameter.getClass().getName());
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        throw new RuntimeException("operation not supported");
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        p335ks.Lx1jI lx1jI;
        char[] password;
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'param' arg cannot be null");
        }
        boolean z10 = loadStoreParameter instanceof p335ks.Lx1jI;
        if (!z10 && !(loadStoreParameter instanceof JDKPKCS12StoreParameter)) {
            throw new IllegalArgumentException("No support for 'param' of type " + loadStoreParameter.getClass().getName());
        }
        if (z10) {
            lx1jI = (p335ks.Lx1jI) loadStoreParameter;
        } else {
            JDKPKCS12StoreParameter jDKPKCS12StoreParameter = (JDKPKCS12StoreParameter) loadStoreParameter;
            lx1jI = new p335ks.Lx1jI(jDKPKCS12StoreParameter.getOutputStream(), loadStoreParameter.getProtectionParameter(), jDKPKCS12StoreParameter.isUseDEREncoding());
        }
        KeyStore.ProtectionParameter protectionParameter = loadStoreParameter.getProtectionParameter();
        if (protectionParameter == null) {
            password = null;
        } else {
            if (!(protectionParameter instanceof KeyStore.PasswordProtection)) {
                throw new IllegalArgumentException("No support for protection parameter of type " + protectionParameter.getClass().getName());
            }
            password = ((KeyStore.PasswordProtection) protectionParameter).getPassword();
        }
        doStore(lx1jI.getOutputStream(), password, lx1jI.isForDEREncoding());
    }

    public byte[] wrapKey(p486pr.W7Cnq5 w7Cnq5, Key key, Bv3FS bv3FS, char[] cArr) throws IOException {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bv3FS.q1ORKN(), wt.AAnYcst.qLLw0g(bv3FS.ivfTYNl()), wt.AAnYcst.qLLw0g(bv3FS.dUI84()) * 8);
        try {
            SecretKeyFactory secretKeyFactoryIvfTYNl = this.helper.ivfTYNl("PBKDF2withHMacSHA256");
            Cipher cipherEszJ2B0a = this.helper.eszJ2B0a(w7Cnq5.zDWsfFRp().d3penA());
            AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(w7Cnq5.zDWsfFRp().d3penA());
            algorithmParameters.init(w7Cnq5.dUI84().toASN1Primitive().getEncoded());
            cipherEszJ2B0a.init(3, secretKeyFactoryIvfTYNl.generateSecret(pBEKeySpec), algorithmParameters);
            return cipherEszJ2B0a.wrap(key);
        } catch (Exception e10) {
            throw new IOException("exception encrypting data - " + e10.toString());
        }
    }
}
