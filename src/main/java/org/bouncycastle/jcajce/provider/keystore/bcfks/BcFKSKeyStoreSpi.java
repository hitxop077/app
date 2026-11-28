package org.bouncycastle.jcajce.provider.keystore.bcfks;

import Er.AliKj1I;
import Er.ItX6BnZf;
import Or.VX4rr;
import Tr.LNd998w;
import easypay.manager.Constants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.DSAKey;
import java.security.interfaces.RSAKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.text.ParseException;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import kotlin.io.ConstantsKt;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.RNKsLmd;
import org.bouncycastle.crypto.generators.Jg4Z0Io9;
import org.bouncycastle.crypto.generators.O5Z56VT6;
import org.bouncycastle.jcajce.provider.keystore.util.AdaptingKeyStoreSpi;
import p021ai.protectt.app.security.attestation.bouncycastle.asn1.ASN1Encoding;
import p211gr.JmXmcSi;
import p211gr.ROakya;
import p211gr.U080F;
import p272ir.HicDZW;
import p272ir.JQAVH;
import p272ir.VVpVRy;
import p272ir.XbU7b;
import p335ks.MY3jR;
import p457os.RFQ3AA8;
import p486pr.Bv3FS;
import p486pr.GU39Hcg;
import p486pr.Lx1jI;
import p486pr.SFMiYa;
import p486pr.VI3TfJlk;
import p486pr.W7Cnq5;
import p696wr.AAnYcst;
import p696wr.AL02fFI;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
class BcFKSKeyStoreSpi extends KeyStoreSpi {
    private static final BigInteger CERTIFICATE;
    private static final BigInteger PRIVATE_KEY;
    private static final BigInteger PROTECTED_PRIVATE_KEY;
    private static final BigInteger PROTECTED_SECRET_KEY;
    private static final BigInteger SECRET_KEY;
    private static final Map<String, JmXmcSi> oidMap;
    private static final Map<JmXmcSi, String> publicAlgMap;
    private Date creationDate;
    private final RFQ3AA8 helper;
    private AAnYcst hmacAlgorithm;
    private GU39Hcg hmacPkbdAlgorithm;
    private Date lastModifiedDate;
    private AAnYcst signatureAlgorithm;
    private MY3jR validator;
    private PublicKey verificationKey;
    private final Map<String, XbU7b> entries = new HashMap();
    private final Map<String, PrivateKey> privateKeyCache = new HashMap();
    private JmXmcSi storeEncryptionAlgorithm = p427nr.AAnYcst.gOqrBax;

    public static class Def extends BcFKSKeyStoreSpi {
        public Def() {
            super(new p457os.AAnYcst());
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return super.engineAliases();
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return super.engineContainsAlias(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            super.engineDeleteEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return super.engineGetCertificate(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return super.engineGetCertificateAlias(certificate);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return super.engineGetCertificateChain(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return super.engineGetCreationDate(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(str, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return super.engineIsCertificateEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return super.engineIsKeyEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineLoad(inputStream, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            super.engineSetCertificateEntry(str, certificate);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ int engineSize() {
            return super.engineSize();
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineStore(outputStream, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineLoad(loadStoreParameter);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineStore(loadStoreParameter);
        }
    }

    public static class DefCompat extends AdaptingKeyStoreSpi {
        public DefCompat() {
            super(new p457os.AAnYcst(), new BcFKSKeyStoreSpi(new p457os.AAnYcst()));
        }
    }

    public static class DefShared extends SharedKeyStoreSpi {
        public DefShared() {
            super(new p457os.AAnYcst());
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return super.engineAliases();
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return super.engineContainsAlias(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            super.engineDeleteEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return super.engineGetCertificate(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return super.engineGetCertificateAlias(certificate);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return super.engineGetCertificateChain(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return super.engineGetCreationDate(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(str, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return super.engineIsCertificateEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return super.engineIsKeyEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineLoad(inputStream, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            super.engineSetCertificateEntry(str, certificate);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ int engineSize() {
            return super.engineSize();
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineStore(outputStream, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineLoad(loadStoreParameter);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineStore(loadStoreParameter);
        }
    }

    public static class DefSharedCompat extends AdaptingKeyStoreSpi {
        public DefSharedCompat() {
            super(new p457os.AAnYcst(), new BcFKSKeyStoreSpi(new p457os.AAnYcst()));
        }
    }

    public static class ExtKeyStoreException extends KeyStoreException {
        private final Throwable cause;

        public ExtKeyStoreException(String str, Throwable th2) {
            super(str);
            this.cause = th2;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }
    }

    public static class SharedKeyStoreSpi extends BcFKSKeyStoreSpi implements SFMiYa, AL02fFI {
        private final Map<String, byte[]> cache;
        private final byte[] seedKey;

        public SharedKeyStoreSpi(RFQ3AA8 rfq3aa8) {
            super(rfq3aa8);
            try {
                byte[] bArr = new byte[32];
                this.seedKey = bArr;
                rfq3aa8.dUI84(p497q7.SFMiYa.BRAND_STORE_SEARCH_ACTIVITY_KEY).nextBytes(bArr);
                this.cache = new HashMap();
            } catch (GeneralSecurityException e10) {
                throw new IllegalArgumentException("can't create random - " + e10.toString());
            }
        }

        private byte[] calculateMac(String str, char[] cArr) throws NoSuchAlgorithmException, InvalidKeyException {
            return Jg4Z0Io9.rjljd6i(cArr != null ? wt.MY3jR.mTWLV(AXWzg4r.qLLw0g(cArr), AXWzg4r.zPJpxWz(str)) : wt.MY3jR.mTWLV(this.seedKey, AXWzg4r.zPJpxWz(str)), this.seedKey, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE, 8, 1, 32);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public void engineDeleteEntry(String str) throws KeyStoreException {
            throw new KeyStoreException("delete operation not supported in shared mode");
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            try {
                byte[] bArrCalculateMac = calculateMac(str, cArr);
                if (!this.cache.containsKey(str) || wt.MY3jR.n84TFkA9(this.cache.get(str), bArrCalculateMac)) {
                    Key keyEngineGetKey = super.engineGetKey(str, cArr);
                    if (keyEngineGetKey != null && !this.cache.containsKey(str)) {
                        this.cache.put(str, bArrCalculateMac);
                    }
                    return keyEngineGetKey;
                }
                throw new UnrecoverableKeyException("unable to recover key (" + str + ")");
            } catch (InvalidKeyException e10) {
                throw new UnrecoverableKeyException("unable to recover key (" + str + "): " + e10.getMessage());
            }
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            throw new KeyStoreException("set operation not supported in shared mode");
        }
    }

    public static class Std extends BcFKSKeyStoreSpi {
        public Std() {
            super(new p457os.MY3jR());
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return super.engineAliases();
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return super.engineContainsAlias(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            super.engineDeleteEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return super.engineGetCertificate(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return super.engineGetCertificateAlias(certificate);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return super.engineGetCertificateChain(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return super.engineGetCreationDate(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(str, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return super.engineIsCertificateEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return super.engineIsKeyEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineLoad(inputStream, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            super.engineSetCertificateEntry(str, certificate);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ int engineSize() {
            return super.engineSize();
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineStore(outputStream, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineLoad(loadStoreParameter);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineStore(loadStoreParameter);
        }
    }

    public static class StdCompat extends AdaptingKeyStoreSpi {
        public StdCompat() {
            super(new p457os.AAnYcst(), new BcFKSKeyStoreSpi(new p457os.MY3jR()));
        }
    }

    public static class StdShared extends SharedKeyStoreSpi {
        public StdShared() {
            super(new p457os.MY3jR());
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Enumeration engineAliases() {
            return super.engineAliases();
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineContainsAlias(String str) {
            return super.engineContainsAlias(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineDeleteEntry(String str) throws KeyStoreException {
            super.engineDeleteEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Certificate engineGetCertificate(String str) {
            return super.engineGetCertificate(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ String engineGetCertificateAlias(Certificate certificate) {
            return super.engineGetCertificateAlias(certificate);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Certificate[] engineGetCertificateChain(String str) {
            return super.engineGetCertificateChain(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Date engineGetCreationDate(String str) {
            return super.engineGetCreationDate(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ Key engineGetKey(String str, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException {
            return super.engineGetKey(str, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineIsCertificateEntry(String str) {
            return super.engineIsCertificateEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ boolean engineIsKeyEntry(String str) {
            return super.engineIsKeyEntry(str);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineLoad(InputStream inputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineLoad(inputStream, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
            super.engineSetCertificateEntry(str, certificate);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, key, cArr, certificateArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ int engineSize() {
            return super.engineSize();
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineStore(OutputStream outputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineStore(outputStream, cArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineLoad(loadStoreParameter);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.SharedKeyStoreSpi, org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
            super.engineSetKeyEntry(str, bArr, certificateArr);
        }

        @Override // org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi, java.security.KeyStoreSpi
        public /* bridge */ /* synthetic */ void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
            super.engineStore(loadStoreParameter);
        }
    }

    public static class StdSharedCompat extends AdaptingKeyStoreSpi {
        public StdSharedCompat() {
            super(new p457os.MY3jR(), new BcFKSKeyStoreSpi(new p457os.MY3jR()));
        }
    }

    static {
        HashMap map = new HashMap();
        oidMap = map;
        HashMap map2 = new HashMap();
        publicAlgMap = map2;
        JmXmcSi jmXmcSi = p273is.AAnYcst.oZ7qYn;
        map.put("DESEDE", jmXmcSi);
        map.put("TRIPLEDES", jmXmcSi);
        map.put("TDEA", jmXmcSi);
        map.put("HMACSHA1", SFMiYa.yRhi0ouT);
        map.put("HMACSHA224", SFMiYa.iQPti);
        map.put("HMACSHA256", SFMiYa.rCZ0V);
        map.put("HMACSHA384", SFMiYa.pGHyP);
        map.put("HMACSHA512", SFMiYa.zgyCN88q);
        map.put("SEED", p151es.MY3jR.eszJ2B0a);
        map.put("CAMELLIA.128", p243hs.MY3jR.eszJ2B0a);
        map.put("CAMELLIA.192", p243hs.MY3jR.aXYSYCVY);
        map.put("CAMELLIA.256", p243hs.MY3jR.eLbhX59K);
        map.put("ARIA.128", p212gs.MY3jR.oZ7qYn);
        map.put("ARIA.192", p212gs.MY3jR.uTIfLNK0);
        map.put("ARIA.256", p212gs.MY3jR.jAM6dcNA);
        map2.put(SFMiYa.gA0EO, "RSA");
        map2.put(p725xr.SFMiYa.eeLOeo0r, "EC");
        map2.put(p273is.AAnYcst.q1ORKN, "DH");
        map2.put(SFMiYa.gOqrBax, "DH");
        map2.put(p725xr.SFMiYa.pVONR3, "DSA");
        CERTIFICATE = BigInteger.valueOf(0L);
        PRIVATE_KEY = BigInteger.valueOf(1L);
        SECRET_KEY = BigInteger.valueOf(2L);
        PROTECTED_PRIVATE_KEY = BigInteger.valueOf(3L);
        PROTECTED_SECRET_KEY = BigInteger.valueOf(4L);
    }

    public BcFKSKeyStoreSpi(RFQ3AA8 rfq3aa8) {
        this.helper = rfq3aa8;
    }

    private byte[] calculateMac(byte[] bArr, AAnYcst aAnYcst, GU39Hcg gU39Hcg, char[] cArr) throws NoSuchAlgorithmException, IOException, NoSuchProviderException {
        String strD3penA = aAnYcst.zDWsfFRp().d3penA();
        Mac macOZ7qYn = this.helper.oZ7qYn(strD3penA);
        try {
            if (cArr == null) {
                cArr = new char[0];
            }
            macOZ7qYn.init(new SecretKeySpec(generateKey(gU39Hcg, "INTEGRITY_CHECK", cArr, -1), strD3penA));
            return macOZ7qYn.doFinal(bArr);
        } catch (InvalidKeyException e10) {
            throw new IOException("Cannot set up MAC calculation: " + e10.getMessage());
        }
    }

    private Cipher createCipher(String str, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        Cipher cipherEszJ2B0a = this.helper.eszJ2B0a(str);
        cipherEszJ2B0a.init(1, new SecretKeySpec(bArr, Constants.ALGTHM_TYPE_AES));
        return cipherEszJ2B0a;
    }

    private p272ir.RFQ3AA8 createPrivateKeySequence(p486pr.XbU7b xbU7b, Certificate[] certificateArr) throws CertificateEncodingException {
        p696wr.SFMiYa[] sFMiYaArr = new p696wr.SFMiYa[certificateArr.length];
        for (int i10 = 0; i10 != certificateArr.length; i10++) {
            sFMiYaArr[i10] = p696wr.SFMiYa.dUI84(certificateArr[i10].getEncoded());
        }
        return new p272ir.RFQ3AA8(xbU7b, sFMiYaArr);
    }

    private Certificate decodeCertificate(Object obj) {
        RFQ3AA8 rfq3aa8 = this.helper;
        if (rfq3aa8 != null) {
            try {
                return rfq3aa8.zDWsfFRp("X.509").generateCertificate(new ByteArrayInputStream(p696wr.SFMiYa.dUI84(obj).getEncoded()));
            } catch (Exception unused) {
                return null;
            }
        }
        try {
            return CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(p696wr.SFMiYa.dUI84(obj).getEncoded()));
        } catch (Exception unused2) {
            return null;
        }
    }

    private byte[] decryptData(String str, AAnYcst aAnYcst, char[] cArr, byte[] bArr) throws IOException {
        Cipher cipherEszJ2B0a;
        AlgorithmParameters algorithmParametersAXYSYCVY;
        if (!aAnYcst.zDWsfFRp().mTWLV(SFMiYa.pXVfQS)) {
            throw new IOException("BCFKS KeyStore cannot recognize protection algorithm.");
        }
        Lx1jI lx1jIIvfTYNl = Lx1jI.ivfTYNl(aAnYcst.qLLw0g());
        W7Cnq5 w7Cnq5ZDWsfFRp = lx1jIIvfTYNl.zDWsfFRp();
        try {
            if (w7Cnq5ZDWsfFRp.zDWsfFRp().mTWLV(p427nr.AAnYcst.gOqrBax)) {
                cipherEszJ2B0a = this.helper.eszJ2B0a("AES/CCM/NoPadding");
                algorithmParametersAXYSYCVY = this.helper.aXYSYCVY("CCM");
                algorithmParametersAXYSYCVY.init(Vr.MY3jR.ivfTYNl(w7Cnq5ZDWsfFRp.dUI84()).getEncoded());
            } else {
                if (!w7Cnq5ZDWsfFRp.zDWsfFRp().mTWLV(p427nr.AAnYcst.bzHsCEa)) {
                    throw new IOException("BCFKS KeyStore cannot recognize protection encryption algorithm.");
                }
                cipherEszJ2B0a = this.helper.eszJ2B0a("AESKWP");
                algorithmParametersAXYSYCVY = null;
            }
            GU39Hcg gU39HcgDUI84 = lx1jIIvfTYNl.dUI84();
            if (cArr == null) {
                cArr = new char[0];
            }
            cipherEszJ2B0a.init(2, new SecretKeySpec(generateKey(gU39HcgDUI84, str, cArr, 32), Constants.ALGTHM_TYPE_AES), algorithmParametersAXYSYCVY);
            return cipherEszJ2B0a.doFinal(bArr);
        } catch (IOException e10) {
            throw e10;
        } catch (Exception e11) {
            throw new IOException(e11.toString());
        }
    }

    private Date extractCreationDate(XbU7b xbU7b, Date date) {
        try {
            return xbU7b.zDWsfFRp().ceTXybVl();
        } catch (ParseException unused) {
            return date;
        }
    }

    private byte[] generateKey(GU39Hcg gU39Hcg, String str, char[] cArr, int i10) throws IOException {
        byte[] bArrPKCS12PasswordToBytes = RNKsLmd.PKCS12PasswordToBytes(cArr);
        byte[] bArrPKCS12PasswordToBytes2 = RNKsLmd.PKCS12PasswordToBytes(str.toCharArray());
        if (p181fs.RFQ3AA8.aNB31q.mTWLV(gU39Hcg.zDWsfFRp())) {
            p181fs.XbU7b xbU7bDUI84 = p181fs.XbU7b.dUI84(gU39Hcg.dUI84());
            if (xbU7bDUI84.qLLw0g() != null) {
                i10 = xbU7bDUI84.qLLw0g().intValue();
            } else if (i10 == -1) {
                throw new IOException("no keyLength found in ScryptParams");
            }
            return Jg4Z0Io9.rjljd6i(wt.MY3jR.mTWLV(bArrPKCS12PasswordToBytes, bArrPKCS12PasswordToBytes2), xbU7bDUI84.yxejkub(), xbU7bDUI84.ivfTYNl().intValue(), xbU7bDUI84.zDWsfFRp().intValue(), xbU7bDUI84.zDWsfFRp().intValue(), i10);
        }
        if (!gU39Hcg.zDWsfFRp().mTWLV(SFMiYa.dhljW)) {
            throw new IOException("BCFKS KeyStore: unrecognized MAC PBKD.");
        }
        Bv3FS bv3FSZDWsfFRp = Bv3FS.zDWsfFRp(gU39Hcg.dUI84());
        if (bv3FSZDWsfFRp.dUI84() != null) {
            i10 = bv3FSZDWsfFRp.dUI84().intValue();
        } else if (i10 == -1) {
            throw new IOException("no keyLength found in PBKDF2Params");
        }
        if (bv3FSZDWsfFRp.qLLw0g().zDWsfFRp().mTWLV(SFMiYa.zgyCN88q)) {
            O5Z56VT6 o5z56vt6 = new O5Z56VT6(new ItX6BnZf());
            o5z56vt6.init(wt.MY3jR.mTWLV(bArrPKCS12PasswordToBytes, bArrPKCS12PasswordToBytes2), bv3FSZDWsfFRp.q1ORKN(), bv3FSZDWsfFRp.ivfTYNl().intValue());
            return ((VX4rr) o5z56vt6.generateDerivedParameters(i10 * 8)).aXYSYCVY();
        }
        if (bv3FSZDWsfFRp.qLLw0g().zDWsfFRp().mTWLV(p427nr.AAnYcst.jAM6dcNA)) {
            O5Z56VT6 o5z56vt7 = new O5Z56VT6(new AliKj1I(ConstantsKt.MINIMUM_BLOCK_SIZE));
            o5z56vt7.init(wt.MY3jR.mTWLV(bArrPKCS12PasswordToBytes, bArrPKCS12PasswordToBytes2), bv3FSZDWsfFRp.q1ORKN(), bv3FSZDWsfFRp.ivfTYNl().intValue());
            return ((VX4rr) o5z56vt7.generateDerivedParameters(i10 * 8)).aXYSYCVY();
        }
        throw new IOException("BCFKS KeyStore: unrecognized MAC PBKD PRF: " + bv3FSZDWsfFRp.qLLw0g().zDWsfFRp());
    }

    private GU39Hcg generatePkbdAlgorithmIdentifier(LNd998w lNd998w, int i10) {
        JmXmcSi jmXmcSi = p181fs.RFQ3AA8.eszJ2B0a;
        throw null;
    }

    private AAnYcst generateSignatureAlgId(Key key, p335ks.AAnYcst aAnYcst) throws IOException {
        if (key == null) {
            return null;
        }
        if (key instanceof p547rs.MY3jR) {
            if (aAnYcst == p335ks.AAnYcst.SHA512withECDSA) {
                return new AAnYcst(p725xr.SFMiYa.vOPeUOp);
            }
            if (aAnYcst == p335ks.AAnYcst.SHA3_512withECDSA) {
                return new AAnYcst(p427nr.AAnYcst.qCP0O);
            }
        }
        if (key instanceof DSAKey) {
            if (aAnYcst == p335ks.AAnYcst.SHA512withDSA) {
                return new AAnYcst(p427nr.AAnYcst.dhljW);
            }
            if (aAnYcst == p335ks.AAnYcst.SHA3_512withDSA) {
                return new AAnYcst(p427nr.AAnYcst.oFBLnx7);
            }
        }
        if (key instanceof RSAKey) {
            if (aAnYcst == p335ks.AAnYcst.SHA512withRSA) {
                return new AAnYcst(SFMiYa.sVizei, ROakya.vo5p9AUA);
            }
            if (aAnYcst == p335ks.AAnYcst.SHA3_512withRSA) {
                return new AAnYcst(p427nr.AAnYcst.iQPti, ROakya.vo5p9AUA);
            }
        }
        throw new IOException("unknown signature algorithm");
    }

    private SecureRandom getDefaultSecureRandom() {
        return Gyx10a.zDWsfFRp();
    }

    private p272ir.AAnYcst getEncryptedObjectStoreData(AAnYcst aAnYcst, char[] cArr) throws NoSuchAlgorithmException, IOException {
        XbU7b[] xbU7bArr = (XbU7b[]) this.entries.values().toArray(new XbU7b[this.entries.size()]);
        GU39Hcg gU39HcgGeneratePkbdAlgorithmIdentifier = generatePkbdAlgorithmIdentifier(this.hmacPkbdAlgorithm, 32);
        if (cArr == null) {
            cArr = new char[0];
        }
        byte[] bArrGenerateKey = generateKey(gU39HcgGeneratePkbdAlgorithmIdentifier, "STORE_ENCRYPTION", cArr, 32);
        HicDZW hicDZW = new HicDZW(aAnYcst, this.creationDate, this.lastModifiedDate, new p272ir.W7Cnq5(xbU7bArr), null);
        try {
            JmXmcSi jmXmcSi = this.storeEncryptionAlgorithm;
            JmXmcSi jmXmcSi2 = p427nr.AAnYcst.gOqrBax;
            if (!jmXmcSi.mTWLV(jmXmcSi2)) {
                return new p272ir.AAnYcst(new AAnYcst(SFMiYa.pXVfQS, new Lx1jI(gU39HcgGeneratePkbdAlgorithmIdentifier, new W7Cnq5(p427nr.AAnYcst.bzHsCEa))), createCipher("AESKWP", bArrGenerateKey).doFinal(hicDZW.getEncoded()));
            }
            Cipher cipherCreateCipher = createCipher("AES/CCM/NoPadding", bArrGenerateKey);
            return new p272ir.AAnYcst(new AAnYcst(SFMiYa.pXVfQS, new Lx1jI(gU39HcgGeneratePkbdAlgorithmIdentifier, new W7Cnq5(jmXmcSi2, Vr.MY3jR.ivfTYNl(cipherCreateCipher.getParameters().getEncoded())))), cipherCreateCipher.doFinal(hicDZW.getEncoded()));
        } catch (InvalidKeyException e10) {
            throw new IOException(e10.toString());
        } catch (NoSuchProviderException e11) {
            throw new IOException(e11.toString());
        } catch (BadPaddingException e12) {
            throw new IOException(e12.toString());
        } catch (IllegalBlockSizeException e13) {
            throw new IOException(e13.toString());
        } catch (NoSuchPaddingException e14) {
            throw new NoSuchAlgorithmException(e14.toString());
        }
    }

    private static String getPublicKeyAlg(JmXmcSi jmXmcSi) {
        String str = publicAlgMap.get(jmXmcSi);
        return str != null ? str : jmXmcSi.d3penA();
    }

    private boolean isSimilarHmacPbkd(LNd998w lNd998w, GU39Hcg gU39Hcg) {
        throw null;
    }

    private void verifyMac(byte[] bArr, p272ir.Lx1jI lx1jI, char[] cArr) throws NoSuchAlgorithmException, IOException, NoSuchProviderException {
        if (!wt.MY3jR.n84TFkA9(calculateMac(bArr, lx1jI.dUI84(), lx1jI.qLLw0g(), cArr), lx1jI.ivfTYNl())) {
            throw new IOException("BCFKS KeyStore corrupted: MAC calculation failed");
        }
    }

    private void verifySig(p211gr.XbU7b xbU7b, VVpVRy vVpVRy, PublicKey publicKey) throws GeneralSecurityException, IOException {
        Signature signatureCreateSignature = this.helper.createSignature(vVpVRy.qLLw0g().zDWsfFRp().d3penA());
        signatureCreateSignature.initVerify(publicKey);
        signatureCreateSignature.update(xbU7b.toASN1Primitive().eLbhX59K(ASN1Encoding.DER));
        if (!signatureCreateSignature.verify(vVpVRy.dUI84().ceTXybVl())) {
            throw new IOException("BCFKS KeyStore corrupted: signature calculation failed");
        }
    }

    @Override // java.security.KeyStoreSpi
    public Enumeration<String> engineAliases() {
        final Iterator it2 = new HashSet(this.entries.keySet()).iterator();
        return new Enumeration() { // from class: org.bouncycastle.jcajce.provider.keystore.bcfks.BcFKSKeyStoreSpi.1
            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return it2.hasNext();
            }

            @Override // java.util.Enumeration
            public Object nextElement() {
                return it2.next();
            }
        };
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineContainsAlias(String str) {
        if (str != null) {
            return this.entries.containsKey(str);
        }
        throw new NullPointerException("alias value is null");
    }

    @Override // java.security.KeyStoreSpi
    public void engineDeleteEntry(String str) throws KeyStoreException {
        if (this.entries.get(str) == null) {
            return;
        }
        this.privateKeyCache.remove(str);
        this.entries.remove(str);
        this.lastModifiedDate = new Date();
    }

    @Override // java.security.KeyStoreSpi
    public Certificate engineGetCertificate(String str) {
        XbU7b xbU7b = this.entries.get(str);
        if (xbU7b == null) {
            return null;
        }
        if (xbU7b.yxejkub().equals(PRIVATE_KEY) || xbU7b.yxejkub().equals(PROTECTED_PRIVATE_KEY)) {
            return decodeCertificate(p272ir.RFQ3AA8.dUI84(xbU7b.ivfTYNl()).zDWsfFRp()[0]);
        }
        if (xbU7b.yxejkub().equals(CERTIFICATE)) {
            return decodeCertificate(xbU7b.ivfTYNl());
        }
        return null;
    }

    @Override // java.security.KeyStoreSpi
    public String engineGetCertificateAlias(Certificate certificate) {
        if (certificate == null) {
            return null;
        }
        try {
            byte[] encoded = certificate.getEncoded();
            for (String str : this.entries.keySet()) {
                XbU7b xbU7b = this.entries.get(str);
                if (xbU7b.yxejkub().equals(CERTIFICATE)) {
                    if (wt.MY3jR.eLbhX59K(xbU7b.ivfTYNl(), encoded)) {
                        return str;
                    }
                } else if (xbU7b.yxejkub().equals(PRIVATE_KEY) || xbU7b.yxejkub().equals(PROTECTED_PRIVATE_KEY)) {
                    try {
                        if (wt.MY3jR.eLbhX59K(p272ir.RFQ3AA8.dUI84(xbU7b.ivfTYNl()).zDWsfFRp()[0].toASN1Primitive().getEncoded(), encoded)) {
                            return str;
                        }
                    } catch (IOException unused) {
                        continue;
                    }
                }
            }
        } catch (CertificateEncodingException unused2) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.security.KeyStoreSpi
    public Certificate[] engineGetCertificateChain(String str) {
        XbU7b xbU7b = this.entries.get(str);
        if (xbU7b == null) {
            return null;
        }
        if (!xbU7b.yxejkub().equals(PRIVATE_KEY) && !xbU7b.yxejkub().equals(PROTECTED_PRIVATE_KEY)) {
            return null;
        }
        p696wr.SFMiYa[] sFMiYaArrZDWsfFRp = p272ir.RFQ3AA8.dUI84(xbU7b.ivfTYNl()).zDWsfFRp();
        int length = sFMiYaArrZDWsfFRp.length;
        X509Certificate[] x509CertificateArr = new X509Certificate[length];
        for (int i10 = 0; i10 != length; i10++) {
            x509CertificateArr[i10] = decodeCertificate(sFMiYaArrZDWsfFRp[i10]);
        }
        return x509CertificateArr;
    }

    @Override // java.security.KeyStoreSpi
    public Date engineGetCreationDate(String str) {
        XbU7b xbU7b = this.entries.get(str);
        if (xbU7b == null) {
            return null;
        }
        try {
            return xbU7b.q1ORKN().ceTXybVl();
        } catch (ParseException unused) {
            return new Date();
        }
    }

    @Override // java.security.KeyStoreSpi
    public Key engineGetKey(String str, char[] cArr) throws UnrecoverableKeyException, NoSuchAlgorithmException {
        XbU7b xbU7b = this.entries.get(str);
        if (xbU7b == null) {
            return null;
        }
        if (xbU7b.yxejkub().equals(PRIVATE_KEY) || xbU7b.yxejkub().equals(PROTECTED_PRIVATE_KEY)) {
            PrivateKey privateKey = this.privateKeyCache.get(str);
            if (privateKey != null) {
                return privateKey;
            }
            p486pr.XbU7b xbU7bDUI84 = p486pr.XbU7b.dUI84(p272ir.RFQ3AA8.dUI84(xbU7b.ivfTYNl()).ivfTYNl());
            try {
                VI3TfJlk vI3TfJlkIvfTYNl = VI3TfJlk.ivfTYNl(decryptData("PRIVATE_KEY_ENCRYPTION", xbU7bDUI84.ivfTYNl(), cArr, xbU7bDUI84.zDWsfFRp()));
                PrivateKey privateKeyGeneratePrivate = this.helper.osx7Pl0E(getPublicKeyAlg(vI3TfJlkIvfTYNl.qLLw0g().zDWsfFRp())).generatePrivate(new PKCS8EncodedKeySpec(vI3TfJlkIvfTYNl.getEncoded()));
                this.privateKeyCache.put(str, privateKeyGeneratePrivate);
                return privateKeyGeneratePrivate;
            } catch (Exception e10) {
                throw new UnrecoverableKeyException("BCFKS KeyStore unable to recover private key (" + str + "): " + e10.getMessage());
            }
        }
        if (!xbU7b.yxejkub().equals(SECRET_KEY) && !xbU7b.yxejkub().equals(PROTECTED_SECRET_KEY)) {
            throw new UnrecoverableKeyException("BCFKS KeyStore unable to recover secret key (" + str + "): type not recognized");
        }
        p272ir.LNd998w lNd998wIvfTYNl = p272ir.LNd998w.ivfTYNl(xbU7b.ivfTYNl());
        try {
            p272ir.Bv3FS bv3FSZDWsfFRp = p272ir.Bv3FS.zDWsfFRp(decryptData("SECRET_KEY_ENCRYPTION", lNd998wIvfTYNl.dUI84(), cArr, lNd998wIvfTYNl.zDWsfFRp()));
            return this.helper.ivfTYNl(bv3FSZDWsfFRp.ivfTYNl().d3penA()).generateSecret(new SecretKeySpec(bv3FSZDWsfFRp.dUI84(), bv3FSZDWsfFRp.ivfTYNl().d3penA()));
        } catch (Exception e11) {
            throw new UnrecoverableKeyException("BCFKS KeyStore unable to recover secret key (" + str + "): " + e11.getMessage());
        }
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsCertificateEntry(String str) {
        XbU7b xbU7b = this.entries.get(str);
        if (xbU7b != null) {
            return xbU7b.yxejkub().equals(CERTIFICATE);
        }
        return false;
    }

    @Override // java.security.KeyStoreSpi
    public boolean engineIsKeyEntry(String str) {
        XbU7b xbU7b = this.entries.get(str);
        if (xbU7b == null) {
            return false;
        }
        BigInteger bigIntegerYxejkub = xbU7b.yxejkub();
        return bigIntegerYxejkub.equals(PRIVATE_KEY) || bigIntegerYxejkub.equals(SECRET_KEY) || bigIntegerYxejkub.equals(PROTECTED_PRIVATE_KEY) || bigIntegerYxejkub.equals(PROTECTED_SECRET_KEY);
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(InputStream inputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
        AAnYcst aAnYcstQLLw0g;
        HicDZW hicDZWIvfTYNl;
        this.entries.clear();
        this.privateKeyCache.clear();
        this.creationDate = null;
        this.lastModifiedDate = null;
        this.hmacAlgorithm = null;
        if (inputStream == null) {
            Date date = new Date();
            this.creationDate = date;
            this.lastModifiedDate = date;
            this.verificationKey = null;
            this.hmacAlgorithm = new AAnYcst(SFMiYa.zgyCN88q, ROakya.vo5p9AUA);
            this.hmacPkbdAlgorithm = generatePkbdAlgorithmIdentifier(SFMiYa.dhljW, 64);
            return;
        }
        try {
            p272ir.GU39Hcg gU39HcgZDWsfFRp = p272ir.GU39Hcg.zDWsfFRp(new U080F(inputStream).uTIfLNK0());
            JQAVH jqavhIvfTYNl = gU39HcgZDWsfFRp.ivfTYNl();
            if (jqavhIvfTYNl.dUI84() == 0) {
                p272ir.Lx1jI lx1jIZDWsfFRp = p272ir.Lx1jI.zDWsfFRp(jqavhIvfTYNl.ivfTYNl());
                this.hmacAlgorithm = lx1jIZDWsfFRp.dUI84();
                this.hmacPkbdAlgorithm = lx1jIZDWsfFRp.qLLw0g();
                aAnYcstQLLw0g = this.hmacAlgorithm;
                try {
                    verifyMac(gU39HcgZDWsfFRp.dUI84().toASN1Primitive().getEncoded(), lx1jIZDWsfFRp, cArr);
                } catch (NoSuchProviderException e10) {
                    throw new IOException(e10.getMessage());
                }
            } else {
                if (jqavhIvfTYNl.dUI84() != 1) {
                    throw new IOException("BCFKS KeyStore unable to recognize integrity check.");
                }
                VVpVRy vVpVRyIvfTYNl = VVpVRy.ivfTYNl(jqavhIvfTYNl.ivfTYNl());
                aAnYcstQLLw0g = vVpVRyIvfTYNl.qLLw0g();
                try {
                    vVpVRyIvfTYNl.zDWsfFRp();
                    verifySig(gU39HcgZDWsfFRp.dUI84(), vVpVRyIvfTYNl, this.verificationKey);
                } catch (GeneralSecurityException e11) {
                    throw new IOException("error verifying signature: " + e11.getMessage(), e11);
                }
            }
            p211gr.XbU7b xbU7bDUI84 = gU39HcgZDWsfFRp.dUI84();
            if (xbU7bDUI84 instanceof p272ir.AAnYcst) {
                p272ir.AAnYcst aAnYcst = (p272ir.AAnYcst) xbU7bDUI84;
                hicDZWIvfTYNl = HicDZW.ivfTYNl(decryptData("STORE_ENCRYPTION", aAnYcst.ivfTYNl(), cArr, aAnYcst.zDWsfFRp().egsKh()));
            } else {
                hicDZWIvfTYNl = HicDZW.ivfTYNl(xbU7bDUI84);
            }
            try {
                this.creationDate = hicDZWIvfTYNl.zDWsfFRp().ceTXybVl();
                this.lastModifiedDate = hicDZWIvfTYNl.qLLw0g().ceTXybVl();
                if (!hicDZWIvfTYNl.dUI84().equals(aAnYcstQLLw0g)) {
                    throw new IOException("BCFKS KeyStore storeData integrity algorithm does not match store integrity algorithm.");
                }
                Iterator it2 = hicDZWIvfTYNl.q1ORKN().iterator();
                while (it2.hasNext()) {
                    XbU7b xbU7bQLLw0g = XbU7b.qLLw0g(it2.next());
                    this.entries.put(xbU7bQLLw0g.dUI84(), xbU7bQLLw0g);
                }
            } catch (ParseException unused) {
                throw new IOException("BCFKS KeyStore unable to parse store data information.");
            }
        } catch (Exception e12) {
            throw new IOException(e12.getMessage());
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetCertificateEntry(String str, Certificate certificate) throws KeyStoreException {
        Date dateExtractCreationDate;
        XbU7b xbU7b = this.entries.get(str);
        Date date = new Date();
        if (xbU7b == null) {
            dateExtractCreationDate = date;
        } else {
            if (!xbU7b.yxejkub().equals(CERTIFICATE)) {
                throw new KeyStoreException("BCFKS KeyStore already has a key entry with alias " + str);
            }
            dateExtractCreationDate = extractCreationDate(xbU7b, date);
        }
        try {
            this.entries.put(str, new XbU7b(CERTIFICATE, str, dateExtractCreationDate, date, certificate.getEncoded(), null));
            this.lastModifiedDate = date;
        } catch (CertificateEncodingException e10) {
            throw new ExtKeyStoreException("BCFKS KeyStore unable to handle certificate: " + e10.getMessage(), e10);
        }
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, Key key, char[] cArr, Certificate[] certificateArr) throws KeyStoreException {
        p272ir.Bv3FS bv3FS;
        p272ir.LNd998w lNd998w;
        p486pr.XbU7b xbU7b;
        Date date = new Date();
        XbU7b xbU7b2 = this.entries.get(str);
        Date dateExtractCreationDate = xbU7b2 != null ? extractCreationDate(xbU7b2, date) : date;
        this.privateKeyCache.remove(str);
        if (key instanceof PrivateKey) {
            if (certificateArr == null) {
                throw new KeyStoreException("BCFKS KeyStore requires a certificate chain for private key storage.");
            }
            try {
                byte[] encoded = key.getEncoded();
                GU39Hcg gU39HcgGeneratePkbdAlgorithmIdentifier = generatePkbdAlgorithmIdentifier(SFMiYa.dhljW, 32);
                if (cArr == null) {
                    cArr = new char[0];
                }
                byte[] bArrGenerateKey = generateKey(gU39HcgGeneratePkbdAlgorithmIdentifier, "PRIVATE_KEY_ENCRYPTION", cArr, 32);
                JmXmcSi jmXmcSi = this.storeEncryptionAlgorithm;
                JmXmcSi jmXmcSi2 = p427nr.AAnYcst.gOqrBax;
                if (jmXmcSi.mTWLV(jmXmcSi2)) {
                    Cipher cipherCreateCipher = createCipher("AES/CCM/NoPadding", bArrGenerateKey);
                    xbU7b = new p486pr.XbU7b(new AAnYcst(SFMiYa.pXVfQS, new Lx1jI(gU39HcgGeneratePkbdAlgorithmIdentifier, new W7Cnq5(jmXmcSi2, Vr.MY3jR.ivfTYNl(cipherCreateCipher.getParameters().getEncoded())))), cipherCreateCipher.doFinal(encoded));
                } else {
                    xbU7b = new p486pr.XbU7b(new AAnYcst(SFMiYa.pXVfQS, new Lx1jI(gU39HcgGeneratePkbdAlgorithmIdentifier, new W7Cnq5(p427nr.AAnYcst.bzHsCEa))), createCipher("AESKWP", bArrGenerateKey).doFinal(encoded));
                }
                this.entries.put(str, new XbU7b(PRIVATE_KEY, str, dateExtractCreationDate, date, createPrivateKeySequence(xbU7b, certificateArr).getEncoded(), null));
            } catch (Exception e10) {
                throw new ExtKeyStoreException("BCFKS KeyStore exception storing private key: " + e10.toString(), e10);
            }
        } else {
            if (!(key instanceof SecretKey)) {
                throw new KeyStoreException("BCFKS KeyStore unable to recognize key.");
            }
            if (certificateArr != null) {
                throw new KeyStoreException("BCFKS KeyStore cannot store certificate chain with secret key.");
            }
            try {
                byte[] encoded2 = key.getEncoded();
                GU39Hcg gU39HcgGeneratePkbdAlgorithmIdentifier2 = generatePkbdAlgorithmIdentifier(SFMiYa.dhljW, 32);
                if (cArr == null) {
                    cArr = new char[0];
                }
                byte[] bArrGenerateKey2 = generateKey(gU39HcgGeneratePkbdAlgorithmIdentifier2, "SECRET_KEY_ENCRYPTION", cArr, 32);
                String strQ1ORKN = AXWzg4r.q1ORKN(key.getAlgorithm());
                if (strQ1ORKN.indexOf(Constants.ALGTHM_TYPE_AES) > -1) {
                    bv3FS = new p272ir.Bv3FS(p427nr.AAnYcst.sMxPLer, encoded2);
                } else {
                    Map<String, JmXmcSi> map = oidMap;
                    JmXmcSi jmXmcSi3 = map.get(strQ1ORKN);
                    if (jmXmcSi3 != null) {
                        bv3FS = new p272ir.Bv3FS(jmXmcSi3, encoded2);
                    } else {
                        JmXmcSi jmXmcSi4 = map.get(strQ1ORKN + "." + (encoded2.length * 8));
                        if (jmXmcSi4 == null) {
                            throw new KeyStoreException("BCFKS KeyStore cannot recognize secret key (" + strQ1ORKN + ") for storage.");
                        }
                        bv3FS = new p272ir.Bv3FS(jmXmcSi4, encoded2);
                    }
                }
                JmXmcSi jmXmcSi5 = this.storeEncryptionAlgorithm;
                JmXmcSi jmXmcSi6 = p427nr.AAnYcst.gOqrBax;
                if (jmXmcSi5.mTWLV(jmXmcSi6)) {
                    Cipher cipherCreateCipher2 = createCipher("AES/CCM/NoPadding", bArrGenerateKey2);
                    lNd998w = new p272ir.LNd998w(new AAnYcst(SFMiYa.pXVfQS, new Lx1jI(gU39HcgGeneratePkbdAlgorithmIdentifier2, new W7Cnq5(jmXmcSi6, Vr.MY3jR.ivfTYNl(cipherCreateCipher2.getParameters().getEncoded())))), cipherCreateCipher2.doFinal(bv3FS.getEncoded()));
                } else {
                    lNd998w = new p272ir.LNd998w(new AAnYcst(SFMiYa.pXVfQS, new Lx1jI(gU39HcgGeneratePkbdAlgorithmIdentifier2, new W7Cnq5(p427nr.AAnYcst.bzHsCEa))), createCipher("AESKWP", bArrGenerateKey2).doFinal(bv3FS.getEncoded()));
                }
                this.entries.put(str, new XbU7b(SECRET_KEY, str, dateExtractCreationDate, date, lNd998w.getEncoded(), null));
            } catch (Exception e11) {
                throw new ExtKeyStoreException("BCFKS KeyStore exception storing private key: " + e11.toString(), e11);
            }
        }
        this.lastModifiedDate = date;
    }

    @Override // java.security.KeyStoreSpi
    public int engineSize() {
        return this.entries.size();
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(OutputStream outputStream, char[] cArr) throws NoSuchAlgorithmException, IOException, CertificateException {
        GU39Hcg gU39Hcg;
        BigInteger bigIntegerDUI84;
        if (this.creationDate == null) {
            throw new IOException("KeyStore not initialized");
        }
        p272ir.AAnYcst encryptedObjectStoreData = getEncryptedObjectStoreData(this.hmacAlgorithm, cArr);
        if (p181fs.RFQ3AA8.aNB31q.mTWLV(this.hmacPkbdAlgorithm.zDWsfFRp())) {
            p181fs.XbU7b xbU7bDUI84 = p181fs.XbU7b.dUI84(this.hmacPkbdAlgorithm.dUI84());
            gU39Hcg = this.hmacPkbdAlgorithm;
            bigIntegerDUI84 = xbU7bDUI84.qLLw0g();
        } else {
            Bv3FS bv3FSZDWsfFRp = Bv3FS.zDWsfFRp(this.hmacPkbdAlgorithm.dUI84());
            gU39Hcg = this.hmacPkbdAlgorithm;
            bigIntegerDUI84 = bv3FSZDWsfFRp.dUI84();
        }
        this.hmacPkbdAlgorithm = generatePkbdAlgorithmIdentifier(gU39Hcg, bigIntegerDUI84.intValue());
        try {
            outputStream.write(new p272ir.GU39Hcg(encryptedObjectStoreData, new JQAVH(new p272ir.Lx1jI(this.hmacAlgorithm, this.hmacPkbdAlgorithm, calculateMac(encryptedObjectStoreData.getEncoded(), this.hmacAlgorithm, this.hmacPkbdAlgorithm, cArr)))).getEncoded());
            outputStream.flush();
        } catch (NoSuchProviderException e10) {
            throw new IOException("cannot calculate mac: " + e10.getMessage());
        }
    }

    private GU39Hcg generatePkbdAlgorithmIdentifier(JmXmcSi jmXmcSi, int i10) {
        byte[] bArr = new byte[64];
        getDefaultSecureRandom().nextBytes(bArr);
        JmXmcSi jmXmcSi2 = SFMiYa.dhljW;
        if (jmXmcSi2.mTWLV(jmXmcSi)) {
            return new GU39Hcg(jmXmcSi2, new Bv3FS(bArr, 51200, i10, new AAnYcst(SFMiYa.zgyCN88q, ROakya.vo5p9AUA)));
        }
        throw new IllegalStateException("unknown derivation algorithm: " + jmXmcSi);
    }

    @Override // java.security.KeyStoreSpi
    public void engineLoad(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        if (loadStoreParameter == null) {
            engineLoad(null, null);
            return;
        }
        throw new IllegalArgumentException("no support for 'parameter' of type " + loadStoreParameter.getClass().getName());
    }

    @Override // java.security.KeyStoreSpi
    public void engineSetKeyEntry(String str, byte[] bArr, Certificate[] certificateArr) throws KeyStoreException {
        Date date = new Date();
        XbU7b xbU7b = this.entries.get(str);
        Date dateExtractCreationDate = xbU7b != null ? extractCreationDate(xbU7b, date) : date;
        if (certificateArr != null) {
            try {
                p486pr.XbU7b xbU7bDUI84 = p486pr.XbU7b.dUI84(bArr);
                try {
                    this.privateKeyCache.remove(str);
                    this.entries.put(str, new XbU7b(PROTECTED_PRIVATE_KEY, str, dateExtractCreationDate, date, createPrivateKeySequence(xbU7bDUI84, certificateArr).getEncoded(), null));
                } catch (Exception e10) {
                    throw new ExtKeyStoreException("BCFKS KeyStore exception storing protected private key: " + e10.toString(), e10);
                }
            } catch (Exception e11) {
                throw new ExtKeyStoreException("BCFKS KeyStore private key encoding must be an EncryptedPrivateKeyInfo.", e11);
            }
        } else {
            try {
                this.entries.put(str, new XbU7b(PROTECTED_SECRET_KEY, str, dateExtractCreationDate, date, bArr, null));
            } catch (Exception e12) {
                throw new ExtKeyStoreException("BCFKS KeyStore exception storing protected private key: " + e12.toString(), e12);
            }
        }
        this.lastModifiedDate = date;
    }

    @Override // java.security.KeyStoreSpi
    public void engineStore(KeyStore.LoadStoreParameter loadStoreParameter) throws NoSuchAlgorithmException, IOException, CertificateException {
        if (loadStoreParameter == null) {
            throw new IllegalArgumentException("'parameter' arg cannot be null");
        }
        throw new IllegalArgumentException("no support for 'parameter' of type " + loadStoreParameter.getClass().getName());
    }

    private GU39Hcg generatePkbdAlgorithmIdentifier(GU39Hcg gU39Hcg, int i10) {
        JmXmcSi jmXmcSi = p181fs.RFQ3AA8.aNB31q;
        boolean zMTWLV = jmXmcSi.mTWLV(gU39Hcg.zDWsfFRp());
        p211gr.XbU7b xbU7bDUI84 = gU39Hcg.dUI84();
        if (zMTWLV) {
            p181fs.XbU7b xbU7bDUI85 = p181fs.XbU7b.dUI84(xbU7bDUI84);
            byte[] bArr = new byte[xbU7bDUI85.yxejkub().length];
            getDefaultSecureRandom().nextBytes(bArr);
            return new GU39Hcg(jmXmcSi, new p181fs.XbU7b(bArr, xbU7bDUI85.ivfTYNl(), xbU7bDUI85.zDWsfFRp(), xbU7bDUI85.q1ORKN(), BigInteger.valueOf(i10)));
        }
        Bv3FS bv3FSZDWsfFRp = Bv3FS.zDWsfFRp(xbU7bDUI84);
        byte[] bArr2 = new byte[bv3FSZDWsfFRp.q1ORKN().length];
        getDefaultSecureRandom().nextBytes(bArr2);
        return new GU39Hcg(SFMiYa.dhljW, new Bv3FS(bArr2, bv3FSZDWsfFRp.ivfTYNl().intValue(), i10, bv3FSZDWsfFRp.qLLw0g()));
    }
}
