package fe722t;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import app.metrics.analytics.NativeCrypto;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.spec.ECGenParameterSpec;
import java.util.Base64;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ {
    public static volatile boolean aXYSYCVY;
    public static volatile PublicKey dUI84;
    public static volatile PrivateKey oZ7qYn;
    public static volatile String osx7Pl0E;
    public static volatile boolean q1ORKN;
    public static volatile Boolean qLLw0g;
    public static volatile boolean rjljd6i;
    public static volatile KPH7ZX6 zPJpxWz;
    public static final GMtmhHQ eszJ2B0a = new GMtmhHQ();
    public static final p349lb.MY3jR eLbhX59K = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public static final p349lb.MY3jR zDWsfFRp = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public static final long[] ivfTYNl = {50, 150, 400};
    public static final Lazy uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: fe722t.LksRT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return GMtmhHQ.c1pvtY();
        }
    });

    public static String bsO5Vo() {
        return (String) NativeCrypto.yxejkub.getValue();
    }

    public static final KeyStore c1pvtY() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance((String) NativeCrypto.osx7Pl0E.getValue());
        keyStore.load(null);
        return keyStore;
    }

    public static final Unit jAM6dcNA(int i10) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        rtsRj(i10, true);
        return Unit.INSTANCE;
    }

    public static KPH7ZX6 nyeBEo() throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException {
        Key key = ((KeyStore) uTIfLNK0.getValue()).getKey(bsO5Vo(), null);
        PrivateKey privateKey = key instanceof PrivateKey ? (PrivateKey) key : null;
        if (privateKey == null) {
            return KPH7ZX6.O010OlO1O1;
        }
        KeyInfo keyInfo = (KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), (String) NativeCrypto.osx7Pl0E.getValue()).getKeySpec(privateKey, KeyInfo.class);
        if (Build.VERSION.SDK_INT < 31) {
            return keyInfo.isInsideSecureHardware() ? KPH7ZX6.IIO011l0l1 : KPH7ZX6.O010OlO1O1;
        }
        int securityLevel = keyInfo.getSecurityLevel();
        if (securityLevel != 1) {
            return securityLevel != 2 ? KPH7ZX6.O010OlO1O1 : KPH7ZX6.IIllllIO;
        }
        return KPH7ZX6.IIO011l0l1;
    }

    public static String osx7Pl0E() {
        return (String) NativeCrypto.rJCQt16.getValue();
    }

    public static void oyaOvpOs(Context context) {
        if (!q1ORKN(context)) {
            aXYSYCVY = true;
            return;
        }
        try {
            Lazy lazy = NativeCrypto.jAM6dcNA;
            context.getSharedPreferences((String) lazy.getValue(), 0).edit().clear().commit();
            context.deleteSharedPreferences((String) lazy.getValue());
        } catch (Exception unused) {
        }
        aXYSYCVY = true;
    }

    public static boolean q1ORKN(Context context) {
        try {
            return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), ((String) NativeCrypto.jAM6dcNA.getValue()) + ".xml").exists();
        } catch (Exception unused) {
            return true;
        }
    }

    public static final Unit qLLw0g(int i10) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        rtsRj(i10, false);
        return Unit.INSTANCE;
    }

    public static final SecretKey rJCQt16() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(osx7Pl0E(), 3);
        builder.setBlockModes((String) NativeCrypto.q1ORKN.getValue());
        builder.setEncryptionPaddings((String) NativeCrypto.uTIfLNK0.getValue());
        builder.setKeySize(256);
        KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
        KeyGenerator keyGenerator = KeyGenerator.getInstance((String) NativeCrypto.qLLw0g.getValue(), (String) NativeCrypto.osx7Pl0E.getValue());
        keyGenerator.init(keyGenParameterSpecBuild);
        return keyGenerator.generateKey();
    }

    public static void rtsRj(int i10, boolean z10) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(bsO5Vo(), i10);
        builder.setAlgorithmParameterSpec(new ECGenParameterSpec((String) NativeCrypto.ivfTYNl.getValue()));
        builder.setDigests((String) NativeCrypto.rjljd6i.getValue());
        if (z10) {
            builder.setIsStrongBoxBacked(true);
        }
        KeyGenParameterSpec keyGenParameterSpecBuild = builder.build();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance((String) NativeCrypto.eLbhX59K.getValue(), (String) NativeCrypto.osx7Pl0E.getValue());
        keyPairGenerator.initialize(keyGenParameterSpecBuild);
        keyPairGenerator.generateKeyPair();
    }

    public static final Unit zDWsfFRp() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        rtsRj(4, false);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        rtsRj(4, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r7 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object aXYSYCVY(android.content.Context r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof fe722t.UvR31Td
            if (r0 == 0) goto L13
            r0 = r7
            fe722t.UvR31Td r0 = (fe722t.UvR31Td) r0
            int r1 = r0.OIII1llI0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OIII1llI0 = r1
            goto L18
        L13:
            fe722t.UvR31Td r0 = new fe722t.UvR31Td
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.IIO011l0l1
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.OIII1llI0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L68
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            android.content.Context r6 = r0.O010OlO1O1
            fe722t.GMtmhHQ r2 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            java.security.PublicKey r7 = fe722t.GMtmhHQ.dUI84
            if (r7 == 0) goto L44
            return r7
        L44:
            r0.OI0Ol00lIIll = r5
            r0.O010OlO1O1 = r6
            r0.OIII1llI0 = r4
            java.lang.Object r7 = r5.uTIfLNK0(r6, r0)
            if (r7 != r1) goto L51
            goto L67
        L51:
            r2 = r5
        L52:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L6b
            r0.OI0Ol00lIIll = r2
            r7 = 0
            r0.O010OlO1O1 = r7
            r0.OIII1llI0 = r3
            java.lang.Object r7 = r2.dUI84(r6, r0)
            if (r7 != r1) goto L68
        L67:
            return r1
        L68:
            java.security.PublicKey r7 = (java.security.PublicKey) r7
            goto L82
        L6b:
            r2.getClass()
            kotlin.Lazy r6 = fe722t.GMtmhHQ.uTIfLNK0
            java.lang.Object r6 = r6.getValue()
            java.security.KeyStore r6 = (java.security.KeyStore) r6
            java.lang.String r7 = bsO5Vo()
            java.security.cert.Certificate r6 = r6.getCertificate(r7)
            java.security.PublicKey r7 = r6.getPublicKey()
        L82:
            fe722t.GMtmhHQ.dUI84 = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.aXYSYCVY(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r7 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object dUI84(android.content.Context r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof fe722t.Qq2TyU2J
            if (r0 == 0) goto L13
            r0 = r7
            fe722t.Qq2TyU2J r0 = (fe722t.Qq2TyU2J) r0
            int r1 = r0.IIllllIO
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.IIllllIO = r1
            goto L18
        L13:
            fe722t.Qq2TyU2J r0 = new fe722t.Qq2TyU2J
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.O010OlO1O1
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IIllllIO
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3a
            if (r2 == r3) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5c
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            android.content.Context r6 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            fe722t.GMtmhHQ r7 = fe722t.GMtmhHQ.eszJ2B0a
            r0.OI0Ol00lIIll = r6
            r0.IIllllIO = r3
            java.lang.Object r7 = r7.n84TFkA9(r6, r0)
            if (r7 != r1) goto L4a
            goto L5b
        L4a:
            fe722t.JyjRhy r7 = fe722t.JyjRhy.eszJ2B0a
            java.lang.String r2 = fe722t.JyjRhy.ivfTYNl()
            r3 = 0
            r0.OI0Ol00lIIll = r3
            r0.IIllllIO = r4
            java.lang.Object r7 = r7.zPJpxWz(r6, r2, r0)
            if (r7 != r1) goto L5c
        L5b:
            return r1
        L5c:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L89
            int r6 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            if (r6 < r0) goto L6f
            java.util.Base64$Decoder r6 = fe722t.Jg4Z0Io9.eszJ2B0a()
            byte[] r6 = fe722t.XR9Xco.eszJ2B0a(r6, r7)
            goto L73
        L6f:
            byte[] r6 = android.util.Base64.decode(r7, r4)
        L73:
            kotlin.Lazy r7 = app.metrics.analytics.NativeCrypto.eLbhX59K
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            java.security.KeyFactory r7 = java.security.KeyFactory.getInstance(r7)
            java.security.spec.X509EncodedKeySpec r0 = new java.security.spec.X509EncodedKeySpec
            r0.<init>(r6)
            java.security.PublicKey r6 = r7.generatePublic(r0)
            return r6
        L89:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            kotlin.Lazy r7 = app.metrics.analytics.NativeCrypto.c1pvtY
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.dUI84(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a2 A[Catch: Exception -> 0x00be, PHI: r9
  0x00a2: PHI (r9v8 ??) = (r9v0 ??), (r9v12 ??), (r9v12 ??) binds: [B:50:0x00a2, B:33:0x007b, B:35:0x0087] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {Exception -> 0x00be, blocks: (B:15:0x0031, B:44:0x00bb, B:41:0x00a2), top: B:51:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b8, code lost:
    
        if (r9.yxejkub(r10, r2, r0) == r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [fe722t.GMtmhHQ] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [fe722t.GMtmhHQ] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [fe722t.GMtmhHQ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v8, types: [fe722t.GMtmhHQ, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eImdmIyv(android.content.Context r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) throws javax.crypto.BadPaddingException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.InvalidKeyException, java.security.KeyStoreException, java.security.InvalidAlgorithmParameterException {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.eImdmIyv(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Context context, ContinuationImpl continuationImpl) {
        JnxaAci jnxaAci;
        KPH7ZX6 kph7zx6NyeBEo;
        GMtmhHQ gMtmhHQ;
        if (continuationImpl instanceof JnxaAci) {
            jnxaAci = (JnxaAci) continuationImpl;
            int i10 = jnxaAci.IIllllIO;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jnxaAci.IIllllIO = i10 - Integer.MIN_VALUE;
            } else {
                jnxaAci = new JnxaAci(this, continuationImpl);
            }
        } else {
            jnxaAci = new JnxaAci(this, continuationImpl);
        }
        Object objUTIfLNK0 = jnxaAci.O010OlO1O1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jnxaAci.IIllllIO;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objUTIfLNK0);
                KPH7ZX6 kph7zx6 = zPJpxWz;
                if (kph7zx6 != null) {
                    return kph7zx6;
                }
                jnxaAci.OI0Ol00lIIll = this;
                jnxaAci.IIllllIO = 1;
                objUTIfLNK0 = uTIfLNK0(context, jnxaAci);
                if (objUTIfLNK0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gMtmhHQ = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gMtmhHQ = jnxaAci.OI0Ol00lIIll;
                ResultKt.throwOnFailure(objUTIfLNK0);
            }
            if (((Boolean) objUTIfLNK0).booleanValue()) {
                kph7zx6NyeBEo = KPH7ZX6.O010OlO1O1;
            } else {
                gMtmhHQ.getClass();
                kph7zx6NyeBEo = nyeBEo();
            }
        } catch (Exception unused) {
            kph7zx6NyeBEo = KPH7ZX6.O010OlO1O1;
        }
        zPJpxWz = kph7zx6NyeBEo;
        return kph7zx6NyeBEo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eTQUrp(Context context, ContinuationImpl continuationImpl) {
        AXWzg4r aXWzg4r;
        if (continuationImpl instanceof AXWzg4r) {
            aXWzg4r = (AXWzg4r) continuationImpl;
            int i10 = aXWzg4r.IIO011l0l1;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aXWzg4r.IIO011l0l1 = i10 - Integer.MIN_VALUE;
            } else {
                aXWzg4r = new AXWzg4r(this, continuationImpl);
            }
        } else {
            aXWzg4r = new AXWzg4r(this, continuationImpl);
        }
        Object objGA0EO = aXWzg4r.OI0Ol00lIIll;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aXWzg4r.IIO011l0l1;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objGA0EO);
                aXWzg4r.IIO011l0l1 = 1;
                objGA0EO = gA0EO(context, aXWzg4r);
                if (objGA0EO == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objGA0EO);
            }
            oZ7qYn = (PrivateKey) objGA0EO;
        } catch (Exception unused) {
            z10 = false;
        }
        return Boxing.boxBoolean(z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r6.wtGiK9b(r7, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object eszJ2B0a(android.content.Context r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof fe722t.VI3TfJlk
            if (r0 == 0) goto L13
            r0 = r7
            fe722t.VI3TfJlk r0 = (fe722t.VI3TfJlk) r0
            int r1 = r0.OIII1llI0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OIII1llI0 = r1
            goto L18
        L13:
            fe722t.VI3TfJlk r0 = new fe722t.VI3TfJlk
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.IIO011l0l1
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.OIII1llI0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            fe722t.GMtmhHQ r6 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r7)
            goto L60
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            android.content.Context r6 = r0.O010OlO1O1
            fe722t.GMtmhHQ r2 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r2
            goto L52
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.OI0Ol00lIIll = r5
            r0.O010OlO1O1 = r6
            r0.OIII1llI0 = r4
            java.lang.Object r7 = r5.mTWLV(r0)
            if (r7 != r1) goto L50
            goto L5f
        L50:
            r7 = r6
            r6 = r5
        L52:
            r0.OI0Ol00lIIll = r6
            r2 = 0
            r0.O010OlO1O1 = r2
            r0.OIII1llI0 = r3
            java.lang.Object r7 = r6.wtGiK9b(r7, r0)
            if (r7 != r1) goto L60
        L5f:
            return r1
        L60:
            r6.getClass()     // Catch: java.lang.Exception -> L72
            kotlin.Lazy r6 = fe722t.GMtmhHQ.uTIfLNK0     // Catch: java.lang.Exception -> L72
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Exception -> L72
            java.security.KeyStore r6 = (java.security.KeyStore) r6     // Catch: java.lang.Exception -> L72
            java.lang.String r7 = bsO5Vo()     // Catch: java.lang.Exception -> L72
            r6.deleteEntry(r7)     // Catch: java.lang.Exception -> L72
        L72:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            fe722t.GMtmhHQ.qLLw0g = r6
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.eszJ2B0a(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r8 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object gA0EO(android.content.Context r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.InvalidKeyException, java.security.KeyStoreException, java.security.InvalidAlgorithmParameterException {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.gA0EO(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ab A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b6 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c5 A[Catch: all -> 0x003b, PHI: r2 r11 r12
  0x00c5: PHI (r2v7 ??) = (r2v21 ??), (r2v22 ??) binds: [B:52:0x00c2, B:26:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r11v8 lb.MY3jR) = (r11v7 lb.MY3jR), (r11v15 lb.MY3jR) binds: [B:52:0x00c2, B:26:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r12v18 java.lang.Object) = (r12v16 java.lang.Object), (r12v1 java.lang.Object) binds: [B:52:0x00c2, B:26:0x0057] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00de A[Catch: all -> 0x003b, PHI: r2 r11
  0x00de: PHI (r2v8 ??) = (r2v17 ??), (r2v18 ??), (r2v19 ??), (r2v20 ??) binds: [B:50:0x00b4, B:55:0x00cb, B:57:0x00db, B:23:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x00de: PHI (r11v9 lb.MY3jR) = (r11v7 lb.MY3jR), (r11v8 lb.MY3jR), (r11v8 lb.MY3jR), (r11v16 lb.MY3jR) binds: [B:50:0x00b4, B:55:0x00cb, B:57:0x00db, B:23:0x004c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f7 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fa A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0105 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:16:0x0036, B:71:0x010a, B:23:0x004c, B:59:0x00de, B:61:0x00ec, B:64:0x00f7, B:65:0x00fa, B:68:0x0105, B:26:0x0057, B:54:0x00c5, B:56:0x00cd, B:29:0x0062, B:45:0x00a3, B:47:0x00ab, B:49:0x00b2, B:51:0x00b6), top: B:80:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0107, code lost:
    
        if (r12 == r1) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [lb.MY3jR] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r12v15, types: [fe722t.GMtmhHQ] */
    /* JADX WARN: Type inference failed for: r12v21, types: [fe722t.GMtmhHQ] */
    /* JADX WARN: Type inference failed for: r12v23, types: [fe722t.GMtmhHQ] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3, types: [fe722t.GMtmhHQ] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.content.Context] */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ivfTYNl(android.content.Context r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.ivfTYNl(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r7 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jdF33N(android.content.Context r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws javax.crypto.NoSuchPaddingException, java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException, java.security.InvalidKeyException, java.security.KeyStoreException, java.security.InvalidAlgorithmParameterException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof fe722t.Sk4GIh
            if (r0 == 0) goto L13
            r0 = r7
            fe722t.Sk4GIh r0 = (fe722t.Sk4GIh) r0
            int r1 = r0.OIII1llI0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OIII1llI0 = r1
            goto L18
        L13:
            fe722t.Sk4GIh r0 = new fe722t.Sk4GIh
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.IIO011l0l1
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.OIII1llI0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            goto L68
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            android.content.Context r6 = r0.O010OlO1O1
            fe722t.GMtmhHQ r2 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            java.security.PrivateKey r7 = fe722t.GMtmhHQ.oZ7qYn
            if (r7 == 0) goto L44
            return r7
        L44:
            r0.OI0Ol00lIIll = r5
            r0.O010OlO1O1 = r6
            r0.OIII1llI0 = r4
            java.lang.Object r7 = r5.uTIfLNK0(r6, r0)
            if (r7 != r1) goto L51
            goto L67
        L51:
            r2 = r5
        L52:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r4 = 0
            if (r7 == 0) goto L6b
            r0.OI0Ol00lIIll = r2
            r0.O010OlO1O1 = r4
            r0.OIII1llI0 = r3
            java.lang.Object r7 = r2.gA0EO(r6, r0)
            if (r7 != r1) goto L68
        L67:
            return r1
        L68:
            java.security.PrivateKey r7 = (java.security.PrivateKey) r7
            goto L81
        L6b:
            r2.getClass()
            kotlin.Lazy r6 = fe722t.GMtmhHQ.uTIfLNK0
            java.lang.Object r6 = r6.getValue()
            java.security.KeyStore r6 = (java.security.KeyStore) r6
            java.lang.String r7 = bsO5Vo()
            java.security.Key r6 = r6.getKey(r7, r4)
            r7 = r6
            java.security.PrivateKey r7 = (java.security.PrivateKey) r7
        L81:
            fe722t.GMtmhHQ.oZ7qYn = r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.jdF33N(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        if (r8 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mK94T(android.content.Context r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof fe722t.QeEV5ji
            if (r0 == 0) goto L13
            r0 = r8
            fe722t.QeEV5ji r0 = (fe722t.QeEV5ji) r0
            int r1 = r0.OIII1llI0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.OIII1llI0 = r1
            goto L18
        L13:
            fe722t.QeEV5ji r0 = new fe722t.QeEV5ji
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.IIO011l0l1
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.OIII1llI0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> Lad
            goto L68
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            android.content.Context r7 = r0.O010OlO1O1
            fe722t.GMtmhHQ r2 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> Lad
            goto L52
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = fe722t.JyjRhy.aXYSYCVY     // Catch: java.lang.Exception -> Lad
            if (r8 == 0) goto L44
            goto Lad
        L44:
            r0.OI0Ol00lIIll = r6     // Catch: java.lang.Exception -> Lad
            r0.O010OlO1O1 = r7     // Catch: java.lang.Exception -> Lad
            r0.OIII1llI0 = r4     // Catch: java.lang.Exception -> Lad
            java.lang.Object r8 = r6.uTIfLNK0(r7, r0)     // Catch: java.lang.Exception -> Lad
            if (r8 != r1) goto L51
            goto L67
        L51:
            r2 = r6
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> Lad
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Exception -> Lad
            r5 = 0
            if (r8 == 0) goto L6f
            r0.OI0Ol00lIIll = r5     // Catch: java.lang.Exception -> Lad
            r0.O010OlO1O1 = r5     // Catch: java.lang.Exception -> Lad
            r0.OIII1llI0 = r3     // Catch: java.lang.Exception -> Lad
            java.lang.Object r8 = r2.eTQUrp(r7, r0)     // Catch: java.lang.Exception -> Lad
            if (r8 != r1) goto L68
        L67:
            return r1
        L68:
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Exception -> Lad
            boolean r4 = r8.booleanValue()     // Catch: java.lang.Exception -> Lad
            goto Lae
        L6f:
            r2.getClass()     // Catch: java.lang.Exception -> Lad
            kotlin.Lazy r7 = fe722t.GMtmhHQ.uTIfLNK0     // Catch: java.lang.Exception -> Lad
            java.lang.Object r8 = r7.getValue()     // Catch: java.lang.Exception -> Lad
            java.security.KeyStore r8 = (java.security.KeyStore) r8     // Catch: java.lang.Exception -> Lad
            java.lang.String r0 = bsO5Vo()     // Catch: java.lang.Exception -> Lad
            boolean r8 = r8.containsAlias(r0)     // Catch: java.lang.Exception -> Lad
            if (r8 == 0) goto Lad
            java.lang.Object r8 = r7.getValue()     // Catch: java.lang.Exception -> Lad
            java.security.KeyStore r8 = (java.security.KeyStore) r8     // Catch: java.lang.Exception -> Lad
            java.lang.String r0 = bsO5Vo()     // Catch: java.lang.Exception -> Lad
            java.security.cert.Certificate r8 = r8.getCertificate(r0)     // Catch: java.lang.Exception -> Lad
            if (r8 == 0) goto L99
            java.security.PublicKey r8 = r8.getPublicKey()     // Catch: java.lang.Exception -> Lad
            goto L9a
        L99:
            r8 = r5
        L9a:
            if (r8 == 0) goto Lad
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Exception -> Lad
            java.security.KeyStore r7 = (java.security.KeyStore) r7     // Catch: java.lang.Exception -> Lad
            java.lang.String r8 = bsO5Vo()     // Catch: java.lang.Exception -> Lad
            java.security.Key r7 = r7.getKey(r8, r5)     // Catch: java.lang.Exception -> Lad
            if (r7 == 0) goto Lad
            goto Lae
        Lad:
            r4 = 0
        Lae:
            java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.mK94T(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object mTWLV(ContinuationImpl continuationImpl) throws Exception {
        if (((KeyStore) uTIfLNK0.getValue()).containsAlias(osx7Pl0E())) {
            return Unit.INSTANCE;
        }
        Object objYxejkub = yxejkub(osx7Pl0E(), new Function0() { // from class: fe722t.ItX6BnZf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GMtmhHQ.rJCQt16();
            }
        }, continuationImpl);
        return objYxejkub == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYxejkub : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e6, code lost:
    
        if (r9.q1ORKN(r12, r2, r0) == r1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n84TFkA9(android.content.Context r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.n84TFkA9(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ab, code lost:
    
        if (r2.eszJ2B0a(r8, r0) == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object oZ7qYn(android.content.Context r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof fe722t.JmXmcSi
            if (r0 == 0) goto L13
            r0 = r9
            fe722t.JmXmcSi r0 = (fe722t.JmXmcSi) r0
            int r1 = r0.l01OO00l11l1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l01OO00l11l1 = r1
            goto L18
        L13:
            fe722t.JmXmcSi r0 = new fe722t.JmXmcSi
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.IIllllIO
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.l01OO00l11l1
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4e
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lae
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            android.content.Context r8 = r0.O010OlO1O1
            fe722t.GMtmhHQ r2 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> La0
            goto L9d
        L40:
            int r8 = r0.IIO011l0l1
            android.content.Context r2 = r0.O010OlO1O1
            fe722t.GMtmhHQ r5 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L4a
            goto L80
        L4a:
            r6 = r8
            r8 = r2
            r2 = r5
            goto L84
        L4e:
            kotlin.ResultKt.throwOnFailure(r9)
            int r9 = android.os.Build.VERSION.SDK_INT
            r2 = 28
            r6 = 68
            if (r9 < r2) goto L83
            android.content.pm.PackageManager r9 = r8.getPackageManager()
            java.lang.String r2 = "android.hardware.strongbox_keystore"
            boolean r9 = r9.hasSystemFeature(r2)
            if (r9 == 0) goto L83
            java.lang.String r9 = bsO5Vo()     // Catch: java.lang.Exception -> L83
            fe722t.RkdvoZ r2 = new fe722t.RkdvoZ     // Catch: java.lang.Exception -> L83
            r2.<init>()     // Catch: java.lang.Exception -> L83
            r0.OI0Ol00lIIll = r7     // Catch: java.lang.Exception -> L83
            r0.O010OlO1O1 = r8     // Catch: java.lang.Exception -> L83
            r0.IIO011l0l1 = r6     // Catch: java.lang.Exception -> L83
            r0.l01OO00l11l1 = r5     // Catch: java.lang.Exception -> L83
            java.lang.Object r9 = r7.yxejkub(r9, r2, r0)     // Catch: java.lang.Exception -> L83
            if (r9 != r1) goto L7d
            goto Lad
        L7d:
            r5 = r7
            r2 = r8
            r8 = r6
        L80:
            fe722t.KPH7ZX6 r8 = fe722t.KPH7ZX6.IIllllIO     // Catch: java.lang.Exception -> L4a
            return r8
        L83:
            r2 = r7
        L84:
            r2.getClass()     // Catch: java.lang.Exception -> La0
            java.lang.String r9 = bsO5Vo()     // Catch: java.lang.Exception -> La0
            fe722t.IMpOqqn r5 = new fe722t.IMpOqqn     // Catch: java.lang.Exception -> La0
            r5.<init>()     // Catch: java.lang.Exception -> La0
            r0.OI0Ol00lIIll = r2     // Catch: java.lang.Exception -> La0
            r0.O010OlO1O1 = r8     // Catch: java.lang.Exception -> La0
            r0.l01OO00l11l1 = r4     // Catch: java.lang.Exception -> La0
            java.lang.Object r9 = r2.yxejkub(r9, r5, r0)     // Catch: java.lang.Exception -> La0
            if (r9 != r1) goto L9d
            goto Lad
        L9d:
            fe722t.KPH7ZX6 r8 = fe722t.KPH7ZX6.IIO011l0l1     // Catch: java.lang.Exception -> La0
            goto Lb0
        La0:
            r9 = 0
            r0.OI0Ol00lIIll = r9
            r0.O010OlO1O1 = r9
            r0.l01OO00l11l1 = r3
            java.lang.Object r8 = r2.eszJ2B0a(r8, r0)
            if (r8 != r1) goto Lae
        Lad:
            return r1
        Lae:
            fe722t.KPH7ZX6 r8 = fe722t.KPH7ZX6.O010OlO1O1
        Lb0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.oZ7qYn(android.content.Context, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(Context context, ContinuationImpl continuationImpl) {
        Kb9URZ kb9URZ;
        GMtmhHQ gMtmhHQ;
        if (continuationImpl instanceof Kb9URZ) {
            kb9URZ = (Kb9URZ) continuationImpl;
            int i10 = kb9URZ.OIII1llI0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kb9URZ.OIII1llI0 = i10 - Integer.MIN_VALUE;
            } else {
                kb9URZ = new Kb9URZ(this, continuationImpl);
            }
        } else {
            kb9URZ = new Kb9URZ(this, continuationImpl);
        }
        Object obj = kb9URZ.IIO011l0l1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = kb9URZ.OIII1llI0;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ((KeyStore) uTIfLNK0.getValue()).deleteEntry(bsO5Vo());
            } catch (Exception unused) {
            }
            try {
                ((KeyStore) uTIfLNK0.getValue()).deleteEntry(osx7Pl0E());
            } catch (Exception unused2) {
            }
            try {
                ((KeyStore) uTIfLNK0.getValue()).deleteEntry((String) NativeCrypto.mTWLV.getValue());
            } catch (Exception unused3) {
            }
            try {
                JyjRhy jyjRhy = JyjRhy.eszJ2B0a;
                kb9URZ.OI0Ol00lIIll = this;
                kb9URZ.O010OlO1O1 = context;
                kb9URZ.OIII1llI0 = 1;
                Object objZDWsfFRp = jyjRhy.zDWsfFRp(context, CollectionsKt.listOf((Object[]) new String[]{(String) NativeCrypto.rtsRj.getValue(), (String) NativeCrypto.oyaOvpOs.getValue(), JyjRhy.ivfTYNl()}), kb9URZ);
                if (objZDWsfFRp != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objZDWsfFRp = Unit.INSTANCE;
                }
                if (objZDWsfFRp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception unused4) {
            }
            gMtmhHQ = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = kb9URZ.O010OlO1O1;
            gMtmhHQ = kb9URZ.OI0Ol00lIIll;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused5) {
            }
        }
        gMtmhHQ.getClass();
        oyaOvpOs(context);
        osx7Pl0E = null;
        dUI84 = null;
        oZ7qYn = null;
        rjljd6i = false;
        zPJpxWz = null;
        qLLw0g = null;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sMxPLer(Context context, ContinuationImpl continuationImpl) {
        S104V s104v;
        GMtmhHQ gMtmhHQ;
        if (continuationImpl instanceof S104V) {
            s104v = (S104V) continuationImpl;
            int i10 = s104v.IIllllIO;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                s104v.IIllllIO = i10 - Integer.MIN_VALUE;
            } else {
                s104v = new S104V(this, continuationImpl);
            }
        } else {
            s104v = new S104V(this, continuationImpl);
        }
        Object objAXYSYCVY = s104v.O010OlO1O1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = s104v.IIllllIO;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            String str = osx7Pl0E;
            if (str != null) {
                return str;
            }
            s104v.OI0Ol00lIIll = this;
            s104v.IIllllIO = 1;
            objAXYSYCVY = aXYSYCVY(context, s104v);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            gMtmhHQ = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gMtmhHQ = s104v.OI0Ol00lIIll;
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        byte[] encoded = ((PublicKey) objAXYSYCVY).getEncoded();
        gMtmhHQ.getClass();
        String strEncodeToString = Build.VERSION.SDK_INT >= 26 ? Base64.getEncoder().encodeToString(encoded) : android.util.Base64.encodeToString(encoded, 2);
        osx7Pl0E = strEncodeToString;
        return strEncodeToString;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(Context context, ContinuationImpl continuationImpl) {
        QLaNltKD qLaNltKD;
        if (continuationImpl instanceof QLaNltKD) {
            qLaNltKD = (QLaNltKD) continuationImpl;
            int i10 = qLaNltKD.IIO011l0l1;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qLaNltKD.IIO011l0l1 = i10 - Integer.MIN_VALUE;
            } else {
                qLaNltKD = new QLaNltKD(this, continuationImpl);
            }
        } else {
            qLaNltKD = new QLaNltKD(this, continuationImpl);
        }
        Object objZPJpxWz = qLaNltKD.OI0Ol00lIIll;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = qLaNltKD.IIO011l0l1;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objZPJpxWz);
                Boolean bool = qLLw0g;
                if (bool != null) {
                    return Boxing.boxBoolean(bool.booleanValue());
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    JyjRhy jyjRhy = JyjRhy.eszJ2B0a;
                    String strIvfTYNl = JyjRhy.ivfTYNl();
                    qLaNltKD.IIO011l0l1 = 1;
                    objZPJpxWz = jyjRhy.zPJpxWz(context, strIvfTYNl, qLaNltKD);
                    if (objZPJpxWz == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                qLLw0g = Boxing.boxBoolean(z10);
                return Boxing.boxBoolean(z10);
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZPJpxWz);
            if (objZPJpxWz == null) {
                z10 = false;
            }
        } catch (Exception unused) {
        }
        qLLw0g = Boxing.boxBoolean(z10);
        return Boxing.boxBoolean(z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uYRSwDm(Context context, ContinuationImpl continuationImpl) {
        O0DWnU o0DWnU;
        if (continuationImpl instanceof O0DWnU) {
            o0DWnU = (O0DWnU) continuationImpl;
            int i10 = o0DWnU.IIO011l0l1;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o0DWnU.IIO011l0l1 = i10 - Integer.MIN_VALUE;
            } else {
                o0DWnU = new O0DWnU(this, continuationImpl);
            }
        } else {
            o0DWnU = new O0DWnU(this, continuationImpl);
        }
        Object objZPJpxWz = o0DWnU.OI0Ol00lIIll;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = o0DWnU.IIO011l0l1;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objZPJpxWz);
                Lazy lazy = uTIfLNK0;
                if (!((KeyStore) lazy.getValue()).containsAlias(bsO5Vo()) && !((KeyStore) lazy.getValue()).containsAlias(osx7Pl0E())) {
                    JyjRhy jyjRhy = JyjRhy.eszJ2B0a;
                    String strIvfTYNl = JyjRhy.ivfTYNl();
                    o0DWnU.IIO011l0l1 = 1;
                    objZPJpxWz = jyjRhy.zPJpxWz(context, strIvfTYNl, o0DWnU);
                    if (objZPJpxWz == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Boxing.boxBoolean(z10);
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZPJpxWz);
            if (objZPJpxWz == null) {
                z10 = false;
            }
        } catch (Exception unused) {
        }
        return Boxing.boxBoolean(z10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object wtGiK9b(Context context, ContinuationImpl continuationImpl) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, UnrecoverableKeyException, InvalidKeyException, KeyStoreException, InvalidAlgorithmParameterException {
        KeEzd6Yp keEzd6Yp;
        GMtmhHQ gMtmhHQ;
        if (continuationImpl instanceof KeEzd6Yp) {
            keEzd6Yp = (KeEzd6Yp) continuationImpl;
            int i10 = keEzd6Yp.OIII1llI0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                keEzd6Yp.OIII1llI0 = i10 - Integer.MIN_VALUE;
            } else {
                keEzd6Yp = new KeEzd6Yp(this, continuationImpl);
            }
        } else {
            keEzd6Yp = new KeEzd6Yp(this, continuationImpl);
        }
        Object obj = keEzd6Yp.IIO011l0l1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = keEzd6Yp.OIII1llI0;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance((String) NativeCrypto.eLbhX59K.getValue());
            keyPairGenerator.initialize(new ECGenParameterSpec((String) NativeCrypto.ivfTYNl.getValue()));
            KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
            Key key = ((KeyStore) uTIfLNK0.getValue()).getKey(osx7Pl0E(), null);
            SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
            if (secretKey == null) {
                throw new UnrecoverableKeyException();
            }
            Cipher cipher = Cipher.getInstance((String) NativeCrypto.dUI84.getValue());
            cipher.init(1, secretKey);
            byte[] iv = cipher.getIV();
            byte[] bArrDoFinal = cipher.doFinal(keyPairGenerateKeyPair.getPrivate().getEncoded());
            JyjRhy jyjRhy = JyjRhy.eszJ2B0a;
            String str = (String) NativeCrypto.rtsRj.getValue();
            int i12 = Build.VERSION.SDK_INT;
            Pair pair = TuplesKt.to(str, i12 >= 26 ? Base64.getEncoder().encodeToString(bArrDoFinal) : android.util.Base64.encodeToString(bArrDoFinal, 2));
            Pair pair2 = TuplesKt.to((String) NativeCrypto.oyaOvpOs.getValue(), i12 >= 26 ? Base64.getEncoder().encodeToString(iv) : android.util.Base64.encodeToString(iv, 2));
            String strIvfTYNl = JyjRhy.ivfTYNl();
            byte[] encoded = keyPairGenerateKeyPair.getPublic().getEncoded();
            Map mapMapOf = MapsKt.mapOf(pair, pair2, TuplesKt.to(strIvfTYNl, i12 >= 26 ? Base64.getEncoder().encodeToString(encoded) : android.util.Base64.encodeToString(encoded, 2)));
            keEzd6Yp.OI0Ol00lIIll = this;
            keEzd6Yp.O010OlO1O1 = context;
            keEzd6Yp.OIII1llI0 = 1;
            if (jyjRhy.q1ORKN(context, mapMapOf, keEzd6Yp) == coroutine_suspended) {
                return coroutine_suspended;
            }
            gMtmhHQ = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = keEzd6Yp.O010OlO1O1;
            gMtmhHQ = keEzd6Yp.OI0Ol00lIIll;
            ResultKt.throwOnFailure(obj);
        }
        gMtmhHQ.getClass();
        oyaOvpOs(context);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:28|35|17|18) */
    /* JADX WARN: Can't wrap try/catch for region: R(5:19|37|20|21|(2:23|(1:25)(1:26))(1:26)) */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        r6.getClass();
        ((java.security.KeyStore) fe722t.GMtmhHQ.uTIfLNK0.getValue()).deleteEntry(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        r5 = fe722t.GMtmhHQ.ivfTYNl;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r2 < r5.length) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0062, code lost:
    
        r7 = r5[r2];
        r0.OI0Ol00lIIll = r6;
        r0.O010OlO1O1 = r11;
        r0.IIO011l0l1 = r12;
        r0.IIllllIO = r4;
        r0.OIII1llI0 = r2;
        r0.l01OO00l11l1 = r13;
        r0.IOI0lIIO0I = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if (kotlinx.coroutines.VX4rr.aXYSYCVY(r7, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        r4 = r12;
        r12 = r2;
        r2 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
    
        r4 = r12;
        r12 = r2;
        r2 = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object yxejkub(java.lang.String r11, kotlin.jvm.functions.Function0 r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Exception {
        /*
            r10 = this;
            boolean r0 = r13 instanceof fe722t.I1KGSb0S
            if (r0 == 0) goto L13
            r0 = r13
            fe722t.I1KGSb0S r0 = (fe722t.I1KGSb0S) r0
            int r1 = r0.IOI0lIIO0I
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.IOI0lIIO0I = r1
            goto L18
        L13:
            fe722t.I1KGSb0S r0 = new fe722t.I1KGSb0S
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.l1IIOI011llI
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IOI0lIIO0I
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            int r11 = r0.l01OO00l11l1
            int r12 = r0.OIII1llI0
            java.lang.Exception r2 = r0.IIllllIO
            kotlin.jvm.functions.Function0 r4 = r0.IIO011l0l1
            java.lang.String r5 = r0.O010OlO1O1
            fe722t.GMtmhHQ r6 = r0.OI0Ol00lIIll
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r11
            r11 = r5
            goto L7d
        L37:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3f:
            kotlin.ResultKt.throwOnFailure(r13)
            long[] r13 = fe722t.GMtmhHQ.ivfTYNl
            int r13 = r13.length
            if (r13 < 0) goto L83
            r2 = 0
            r6 = r10
        L49:
            java.lang.Object r11 = r12.invoke()     // Catch: java.lang.Exception -> L4e
            return r11
        L4e:
            r4 = move-exception
            r6.getClass()     // Catch: java.lang.Exception -> L5d
            kotlin.Lazy r5 = fe722t.GMtmhHQ.uTIfLNK0     // Catch: java.lang.Exception -> L5d
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Exception -> L5d
            java.security.KeyStore r5 = (java.security.KeyStore) r5     // Catch: java.lang.Exception -> L5d
            r5.deleteEntry(r11)     // Catch: java.lang.Exception -> L5d
        L5d:
            long[] r5 = fe722t.GMtmhHQ.ivfTYNl
            int r7 = r5.length
            if (r2 >= r7) goto L79
            r7 = r5[r2]
            r0.OI0Ol00lIIll = r6
            r0.O010OlO1O1 = r11
            r0.IIO011l0l1 = r12
            r0.IIllllIO = r4
            r0.OIII1llI0 = r2
            r0.l01OO00l11l1 = r13
            r0.IOI0lIIO0I = r3
            java.lang.Object r5 = kotlinx.coroutines.VX4rr.aXYSYCVY(r7, r0)
            if (r5 != r1) goto L79
            return r1
        L79:
            r9 = r4
            r4 = r12
            r12 = r2
            r2 = r9
        L7d:
            if (r12 == r13) goto L84
            int r2 = r12 + 1
            r12 = r4
            goto L49
        L83:
            r2 = 0
        L84:
            if (r2 == 0) goto L87
            goto L8c
        L87:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>()
        L8c:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: fe722t.GMtmhHQ.yxejkub(java.lang.String, kotlin.jvm.functions.Function0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
