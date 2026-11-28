package D5;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.security.keystore.StrongBoxUnavailableException;
import android.util.Base64;
import com.aa.util.EncryptionUtil;
import com.aa.util.encryption.AESHelper;
import easypay.manager.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p346l8.IjfY.LwAUqfUpxBRxY;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final byte[] aXYSYCVY = {55, -111, 76, -88, 111, 29, -30, 91};
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: D5.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.zDWsfFRp();
        }
    });
    public static volatile String zDWsfFRp = "tee|sb=na|att=full";
    public static volatile String ivfTYNl = "0";
    public static volatile String osx7Pl0E = "";

    public static Throwable dUI84(KeyStore keyStore, byte[] bArr, String str, boolean z10, boolean z11, ArrayList arrayList) {
        try {
            q1ORKN(bArr, false, z10, z11);
            return null;
        } catch (Throwable th2) {
            arrayList.add(str + SFMiYa.COLON + ivfTYNl(th2));
            try {
                Result.Companion companion = Result.INSTANCE;
                keyStore.deleteEntry("paytm_batch_signing_v3");
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            return th2;
        }
    }

    public static final String eszJ2B0a() {
        Object objM429constructorimpl;
        String strOsx7Pl0E;
        RFQ3AA8 rfq3aa8 = eszJ2B0a;
        try {
            Result.Companion companion = Result.INSTANCE;
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias("paytm_batch_signing_v3")) {
                Intrinsics.checkNotNull(keyStore);
                rfq3aa8.getClass();
                strOsx7Pl0E = osx7Pl0E(keyStore);
            } else {
                strOsx7Pl0E = null;
            }
            objM429constructorimpl = Result.m429constructorimpl(strOsx7Pl0E);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
    }

    public static Pair oZ7qYn(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("paytm_batch_signing_v3", null);
        Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.PrivateKeyEntry");
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(((KeyStore.PrivateKeyEntry) entry).getPrivateKey());
        signature.update(bArr);
        signature.update(bArr2);
        signature.update(bArr3);
        if (bArr4 != null) {
            signature.update(bArr4);
        }
        byte[] bArrSign = signature.sign();
        Certificate[] certificateChain = keyStore.getCertificateChain("paytm_batch_signing_v3");
        if (certificateChain == null) {
            throw new IllegalStateException("attestation chain missing");
        }
        if (certificateChain.length > 1) {
            certificateChain = (Certificate[]) ArraysKt.copyOfRange(certificateChain, 0, certificateChain.length - 1);
        }
        return TuplesKt.to(bArrSign, certificateChain);
    }

    public static String osx7Pl0E(KeyStore keyStore) throws InvalidKeySpecException, NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        KeyStore.Entry entry = keyStore.getEntry("paytm_batch_signing_v3", null);
        Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.PrivateKeyEntry");
        PrivateKey privateKey = ((KeyStore.PrivateKeyEntry) entry).getPrivateKey();
        KeySpec keySpec = KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class);
        Intrinsics.checkNotNull(keySpec, "null cannot be cast to non-null type android.security.keystore.KeyInfo");
        KeyInfo keyInfo = (KeyInfo) keySpec;
        if (Build.VERSION.SDK_INT < 31) {
            return keyInfo.isInsideSecureHardware() ? "tee" : "software";
        }
        int securityLevel = keyInfo.getSecurityLevel();
        if (securityLevel == 0) {
            return "software";
        }
        if (securityLevel == 1) {
            return "tee";
        }
        if (securityLevel != 2) {
            return keyInfo.isInsideSecureHardware() ? "tee" : "software";
        }
        return "strongbox";
    }

    public static void q1ORKN(byte[] bArr, boolean z10, boolean z11, boolean z12) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder("paytm_batch_signing_v3", 12).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("SHA-256");
        Intrinsics.checkNotNullExpressionValue(digests, "setDigests(...)");
        if (z11) {
            digests.setAttestationChallenge(bArr);
        }
        if (z10 && Build.VERSION.SDK_INT >= 28) {
            digests.setIsStrongBoxBacked(true);
        }
        if (z11 && z12 && Build.VERSION.SDK_INT >= 31) {
            digests.setDevicePropertiesAttestationIncluded(true);
        }
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        keyPairGenerator.initialize(digests.build());
        keyPairGenerator.generateKeyPair();
    }

    public static void qLLw0g(KeyStore keyStore, String str, String str2, ArrayList arrayList) throws InvalidKeySpecException, NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        String strOsx7Pl0E = osx7Pl0E(keyStore);
        if (Intrinsics.areEqual(strOsx7Pl0E, "software")) {
            str2 = "sw";
        }
        zDWsfFRp = strOsx7Pl0E + "|sb=" + str + "|att=" + str2;
        osx7Pl0E = CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public static Triple rjljd6i(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode((String) eLbhX59K.getValue(), 0)));
        Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        KeyAgreement keyAgreement = KeyAgreement.getInstance(EncryptionUtil.ECDH);
        keyAgreement.init(keyPairGenerateKeyPair.getPrivate());
        keyAgreement.doPhase((ECPublicKey) publicKeyGeneratePublic, true);
        byte[] bArrGenerateSecret = keyAgreement.generateSecret();
        Intrinsics.checkNotNull(bArrGenerateSecret);
        byte[] bytes = "paytm-xdfp-v3-ecies".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(new byte[32], "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(bArrGenerateSecret);
        Mac mac2 = Mac.getInstance("HmacSHA256");
        mac2.init(new SecretKeySpec(bArrDoFinal, "HmacSHA256"));
        mac2.update(bytes);
        mac2.update((byte) 1);
        byte[] bArrDoFinal2 = mac2.doFinal();
        Intrinsics.checkNotNull(bArrDoFinal2);
        byte[] bArrCopyOf = Arrays.copyOf(bArrDoFinal2, 32);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArr2 = new byte[12];
        new SecureRandom().nextBytes(bArr2);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(1, new SecretKeySpec(bArrCopyOf, Constants.ALGTHM_TYPE_AES), new GCMParameterSpec(128, bArr2));
        byte[] bArrDoFinal3 = cipher.doFinal(bArr);
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        Intrinsics.checkNotNull(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        BigInteger affineX = eCPublicKey.getW().getAffineX();
        Intrinsics.checkNotNullExpressionValue(affineX, "getAffineX(...)");
        byte[] byteArray = affineX.toByteArray();
        byte[] bArr3 = new byte[32];
        if (byteArray.length == 32) {
            Intrinsics.checkNotNull(byteArray);
        } else {
            if (byteArray.length > 32) {
                System.arraycopy(byteArray, byteArray.length - 32, bArr3, 0, 32);
            } else {
                System.arraycopy(byteArray, 0, bArr3, 32 - byteArray.length, byteArray.length);
            }
            byteArray = bArr3;
        }
        BigInteger affineY = eCPublicKey.getW().getAffineY();
        Intrinsics.checkNotNullExpressionValue(affineY, "getAffineY(...)");
        byte[] byteArray2 = affineY.toByteArray();
        byte[] bArr4 = new byte[32];
        if (byteArray2.length == 32) {
            Intrinsics.checkNotNull(byteArray2);
        } else {
            if (byteArray2.length > 32) {
                System.arraycopy(byteArray2, byteArray2.length - 32, bArr4, 0, 32);
            } else {
                System.arraycopy(byteArray2, 0, bArr4, 32 - byteArray2.length, byteArray2.length);
            }
            byteArray2 = bArr4;
        }
        byte[] bArr5 = new byte[65];
        bArr5[0] = 4;
        System.arraycopy(byteArray, 0, bArr5, 1, 32);
        System.arraycopy(byteArray2, 0, bArr5, 33, 32);
        return new Triple(bArr5, bArr2, bArrDoFinal3);
    }

    public static final String zDWsfFRp() {
        byte[] bArrDecode = Base64.decode("etcn3ypquxN8/hbhFXfSGHbAFeEkcrgSTft87C5MgR9m9g3tJW+Vbk/aJ80WfpQOeckE5Q4qhmxl1TzGVmiDP2/ZO8QpV4UyY8I7/SRqsy9FwRWdP2uhDFjlPM1ZTNRrUeIlmwBfi2J5qHneOCS1DBymGuM8bq4UQPZxlQ==", 0);
        byte[] bArr = new byte[bArrDecode.length];
        int length = bArrDecode.length;
        for (int i10 = 0; i10 < length; i10++) {
            bArr[i10] = (byte) (bArrDecode[i10] ^ aXYSYCVY[i10 % 8]);
        }
        return new String(bArr, Charsets.US_ASCII);
    }

    public static void zPJpxWz(DataOutputStream dataOutputStream, byte[] bArr) throws IOException {
        if (bArr.length <= 65535) {
            dataOutputStream.writeShort(bArr.length);
            dataOutputStream.write(bArr);
        } else {
            throw new IllegalArgumentException(("field too large for u16 length prefix: " + bArr.length).toString());
        }
    }

    public final String aXYSYCVY(Context context, String fingerprint, byte[] bArr) throws LNd998w {
        Pair pairOZ7qYn;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        ivfTYNl = "0";
        osx7Pl0E = "";
        try {
            RFQ3AA8 rfq3aa8 = eszJ2B0a;
            byte[] bytes = fingerprint.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            rfq3aa8.getClass();
            Triple tripleRjljd6i = rjljd6i(bytes);
            byte[] bArr2 = (byte[]) tripleRjljd6i.component1();
            byte[] bArr3 = (byte[]) tripleRjljd6i.component2();
            byte[] bArr4 = (byte[]) tripleRjljd6i.component3();
            try {
                rfq3aa8.uTIfLNK0();
                Unit unit = Unit.INSTANCE;
                try {
                    pairOZ7qYn = oZ7qYn(bArr2, bArr3, bArr4, bArr);
                } catch (Throwable th2) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                        keyStore.load(null);
                        keyStore.deleteEntry("paytm_batch_signing_v3");
                        Result.m429constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m429constructorimpl(ResultKt.createFailure(th3));
                        } catch (LNd998w e10) {
                            throw e10;
                        } catch (Throwable th4) {
                            throw new LNd998w("sign" + SFMiYa.COLON + th4.getClass().getSimpleName(), th4);
                        }
                    }
                    eszJ2B0a.uTIfLNK0();
                    ivfTYNl = ivfTYNl(th2);
                    try {
                        pairOZ7qYn = oZ7qYn(bArr2, bArr3, bArr4, bArr);
                    } catch (Throwable th5) {
                        throw new LNd998w("sign:" + th2.getClass().getSimpleName() + "|retry:" + th5.getClass().getSimpleName(), th5);
                    }
                }
                byte[] bArr5 = (byte[]) pairOZ7qYn.component1();
                Certificate[] certificateArr = (Certificate[]) pairOZ7qYn.component2();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    try {
                        dataOutputStream.writeByte(bArr != null ? 5 : 4);
                        dataOutputStream.writeByte(certificateArr.length);
                        eszJ2B0a.getClass();
                        zPJpxWz(dataOutputStream, bArr2);
                        zPJpxWz(dataOutputStream, bArr3);
                        zPJpxWz(dataOutputStream, bArr4);
                        zPJpxWz(dataOutputStream, bArr5);
                        for (Certificate certificate : certificateArr) {
                            RFQ3AA8 rfq3aa9 = eszJ2B0a;
                            byte[] encoded = certificate.getEncoded();
                            Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
                            rfq3aa9.getClass();
                            zPJpxWz(dataOutputStream, encoded);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(dataOutputStream, null);
                        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "stage(...)");
                        return strEncodeToString;
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } catch (Throwable th7) {
                            CloseableKt.closeFinally(dataOutputStream, th6);
                            throw th7;
                        }
                    }
                } catch (LNd998w e11) {
                    throw e11;
                } catch (Throwable th8) {
                    throw new LNd998w("pack" + SFMiYa.COLON + th8.getClass().getSimpleName(), th8);
                }
            } catch (LNd998w e12) {
                throw e12;
            } catch (Throwable th9) {
                throw new LNd998w("keygen" + SFMiYa.COLON + th9.getClass().getSimpleName(), th9);
            }
        } catch (LNd998w e13) {
            throw e13;
        } catch (Throwable th10) {
            throw new LNd998w("encrypt" + SFMiYa.COLON + th10.getClass().getSimpleName(), th10);
        }
    }

    public final String eLbhX59K() {
        String str;
        String str2 = zDWsfFRp;
        String str3 = ivfTYNl;
        if (osx7Pl0E.length() == 0) {
            str = "";
        } else {
            str = "|via=" + osx7Pl0E;
        }
        return str2 + "|regen=" + str3 + str;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00de A[Catch: all -> 0x0033, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:11:0x0038, B:22:0x0063, B:26:0x0089, B:28:0x0094, B:32:0x00ba, B:33:0x00c3, B:39:0x00d1, B:41:0x00de, B:43:0x00e8, B:45:0x00f2, B:48:0x00f9, B:49:0x012e, B:50:0x012f, B:53:0x0136, B:15:0x0050, B:23:0x007b, B:29:0x00ac), top: B:58:0x0001, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8 A[Catch: all -> 0x0033, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:11:0x0038, B:22:0x0063, B:26:0x0089, B:28:0x0094, B:32:0x00ba, B:33:0x00c3, B:39:0x00d1, B:41:0x00de, B:43:0x00e8, B:45:0x00f2, B:48:0x00f9, B:49:0x012e, B:50:0x012f, B:53:0x0136, B:15:0x0050, B:23:0x007b, B:29:0x00ac), top: B:58:0x0001, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:11:0x0038, B:22:0x0063, B:26:0x0089, B:28:0x0094, B:32:0x00ba, B:33:0x00c3, B:39:0x00d1, B:41:0x00de, B:43:0x00e8, B:45:0x00f2, B:48:0x00f9, B:49:0x012e, B:50:0x012f, B:53:0x0136, B:15:0x0050, B:23:0x007b, B:29:0x00ac), top: B:58:0x0001, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9 A[Catch: all -> 0x0033, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:11:0x0038, B:22:0x0063, B:26:0x0089, B:28:0x0094, B:32:0x00ba, B:33:0x00c3, B:39:0x00d1, B:41:0x00de, B:43:0x00e8, B:45:0x00f2, B:48:0x00f9, B:49:0x012e, B:50:0x012f, B:53:0x0136, B:15:0x0050, B:23:0x007b, B:29:0x00ac), top: B:58:0x0001, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x012f A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:11:0x0038, B:22:0x0063, B:26:0x0089, B:28:0x0094, B:32:0x00ba, B:33:0x00c3, B:39:0x00d1, B:41:0x00de, B:43:0x00e8, B:45:0x00f2, B:48:0x00f9, B:49:0x012e, B:50:0x012f, B:53:0x0136, B:15:0x0050, B:23:0x007b, B:29:0x00ac), top: B:58:0x0001, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0136 A[Catch: all -> 0x0033, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:11:0x0038, B:22:0x0063, B:26:0x0089, B:28:0x0094, B:32:0x00ba, B:33:0x00c3, B:39:0x00d1, B:41:0x00de, B:43:0x00e8, B:45:0x00f2, B:48:0x00f9, B:49:0x012e, B:50:0x012f, B:53:0x0136, B:15:0x0050, B:23:0x007b, B:29:0x00ac), top: B:58:0x0001, inners: #1, #2, #3, #4 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x00f9, please report this as an issue */
    public final synchronized void uTIfLNK0() {
        String str;
        Throwable thDUI84;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias("paytm_batch_signing_v3")) {
            Intrinsics.checkNotNull(keyStore);
            zDWsfFRp = osx7Pl0E(keyStore) + "|sb=reused|att=reused";
            osx7Pl0E = "";
            return;
        }
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        ArrayList arrayList = new ArrayList(5);
        boolean z10 = false;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                try {
                    q1ORKN(bArr, true, true, true);
                    Intrinsics.checkNotNull(keyStore);
                    qLLw0g(keyStore, "ok", "full", arrayList);
                    return;
                } catch (Throwable th2) {
                    arrayList.add("sb:" + ivfTYNl(th2));
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        keyStore.deleteEntry("paytm_batch_signing_v3");
                        Result.m429constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m429constructorimpl(ResultKt.createFailure(th3));
                    }
                    z10 = true;
                    if (Build.VERSION.SDK_INT < 28) {
                        str = "na";
                    } else if (z10) {
                        str = "failed";
                    } else {
                        str = "absent";
                    }
                    Intrinsics.checkNotNull(keyStore);
                    if (dUI84(keyStore, bArr, "tee", true, true, arrayList) == null) {
                        qLLw0g(keyStore, str, "full", arrayList);
                        return;
                    }
                    if (dUI84(keyStore, bArr, "nodp", true, false, arrayList) == null) {
                        qLLw0g(keyStore, str, "nodp", arrayList);
                        return;
                    }
                    thDUI84 = dUI84(keyStore, bArr, "unatt", false, false, arrayList);
                    if (thDUI84 == null) {
                        qLLw0g(keyStore, str, "none", arrayList);
                        return;
                    }
                    throw new LNd998w("keygen:" + thDUI84.getClass().getSimpleName() + "|j=" + CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null), thDUI84);
                }
            } catch (StrongBoxUnavailableException e10) {
                arrayList.add("sb:" + ivfTYNl(e10));
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    keyStore.deleteEntry("paytm_batch_signing_v3");
                    Result.m429constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th4));
                }
                if (Build.VERSION.SDK_INT < 28) {
                    str = "na";
                } else if (z10) {
                    str = "failed";
                } else {
                    str = "absent";
                }
                Intrinsics.checkNotNull(keyStore);
                if (dUI84(keyStore, bArr, "tee", true, true, arrayList) == null) {
                    qLLw0g(keyStore, str, "full", arrayList);
                    return;
                }
                if (dUI84(keyStore, bArr, "nodp", true, false, arrayList) == null) {
                    qLLw0g(keyStore, str, "nodp", arrayList);
                    return;
                }
                thDUI84 = dUI84(keyStore, bArr, "unatt", false, false, arrayList);
                if (thDUI84 == null) {
                    qLLw0g(keyStore, str, "none", arrayList);
                    return;
                }
                throw new LNd998w("keygen:" + thDUI84.getClass().getSimpleName() + "|j=" + CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null), thDUI84);
            }
        }
        if (Build.VERSION.SDK_INT < 28) {
            str = "na";
        } else if (z10) {
            str = "failed";
        } else {
            str = "absent";
        }
        Intrinsics.checkNotNull(keyStore);
        if (dUI84(keyStore, bArr, "tee", true, true, arrayList) == null) {
            qLLw0g(keyStore, str, "full", arrayList);
            return;
        }
        if (dUI84(keyStore, bArr, "nodp", true, false, arrayList) == null) {
            qLLw0g(keyStore, str, "nodp", arrayList);
            return;
        }
        thDUI84 = dUI84(keyStore, bArr, "unatt", false, false, arrayList);
        if (thDUI84 == null) {
            qLLw0g(keyStore, str, "none", arrayList);
            return;
        }
        throw new LNd998w("keygen:" + thDUI84.getClass().getSimpleName() + "|j=" + CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null), thDUI84);
    }

    public static String ivfTYNl(Throwable th2) {
        String simpleName = th2.getClass().getSimpleName();
        switch (simpleName.hashCode()) {
            case -1667070750:
                if (simpleName.equals("KeyPermanentlyInvalidatedException")) {
                    return "KPIE";
                }
                break;
            case -1068769241:
                if (simpleName.equals("InvalidKeyException")) {
                    return "IKE";
                }
                break;
            case -635673961:
                if (simpleName.equals("SignatureException")) {
                    return "SE";
                }
                break;
            case -432322242:
                if (simpleName.equals("ProviderException")) {
                    return "PE";
                }
                break;
            case -360836985:
                if (simpleName.equals(LwAUqfUpxBRxY.gFkqPG)) {
                    return "KSE";
                }
                break;
            case -292571559:
                if (simpleName.equals("NullPointerException")) {
                    return "NPE";
                }
                break;
            case 946163867:
                if (simpleName.equals("NoSuchElementException")) {
                    return "NSEE";
                }
                break;
            case 1004993677:
                if (simpleName.equals("KeyStoreException")) {
                    return "KSE";
                }
                break;
            case 1174710163:
                if (simpleName.equals("StrongBoxUnavailableException")) {
                    return "SBU";
                }
                break;
            case 1467328436:
                if (simpleName.equals("IllegalStateException")) {
                    return "ISE";
                }
                break;
            case 1692506549:
                if (simpleName.equals("UnrecoverableKeyException")) {
                    return "UKE";
                }
                break;
            case 2097301917:
                if (simpleName.equals("UnsupportedOperationException")) {
                    return "UOE";
                }
                break;
        }
        String simpleName2 = th2.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
        return simpleName2;
    }
}
