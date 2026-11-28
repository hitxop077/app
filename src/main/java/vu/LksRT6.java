package vu;

import android.util.Base64;
import com.aa.util.encryption.AESHelper;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import klo.yui.bnm.NativeInteractor;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LksRT6 {
    public static final byte[] aXYSYCVY;
    public static volatile byte[] eLbhX59K;
    public static final LksRT6 eszJ2B0a = new LksRT6();
    public static volatile byte[] zDWsfFRp;

    static {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        aXYSYCVY = bArr;
    }

    public static String aXYSYCVY(String plainKey, String plainValue) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(plainKey, "plainKey");
        Intrinsics.checkNotNullParameter(plainValue, "plainValue");
        byte[] bArr = eLbhX59K;
        if (bArr == null) {
            throw new IllegalArgumentException("DataStoreCrypto not initialized");
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(dUI84(bArr), Constants.ALGTHM_TYPE_AES);
        byte[] bytes = (plainKey + " " + plainValue).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArr2 = new byte[12];
        new SecureRandom().nextBytes(bArr2);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr2));
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        byte[] bArrPlus = ArraysKt.plus(new byte[]{2}, bArr2);
        Intrinsics.checkNotNull(bArrDoFinal);
        String strEncodeToString = Base64.encodeToString(ArraysKt.plus(bArrPlus, bArrDoFinal), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public static byte[] dUI84(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr2[i10] = (byte) (bArr[i10] ^ aXYSYCVY[i10]);
        }
        return bArr2;
    }

    public static String eszJ2B0a(String stored) {
        Intrinsics.checkNotNullParameter(stored, "stored");
        try {
            byte[] bArrDecode = Base64.decode(stored, 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            return "version=" + ArraysKt.firstOrNull(bArrDecode) + " expected=2 ready=" + zDWsfFRp();
        } catch (Exception e10) {
            return "diagnose failed: " + e10;
        }
    }

    public static String osx7Pl0E(String plainKey) throws NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(plainKey, "plainKey");
        Mac mac = Mac.getInstance("HmacSHA256");
        byte[] bArr = zDWsfFRp;
        if (bArr == null) {
            throw new IllegalArgumentException("DataStoreCrypto not initialized");
        }
        mac.init(new SecretKeySpec(dUI84(bArr), "HmacSHA256"));
        byte[] bytes = plainKey.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(mac.doFinal(bytes), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public static boolean zDWsfFRp() {
        return (eLbhX59K == null || zDWsfFRp == null) ? false : true;
    }

    public final synchronized void eLbhX59K(byte[] salt) {
        Intrinsics.checkNotNullParameter(salt, "salt");
        if (zDWsfFRp()) {
            return;
        }
        try {
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            byte[] bArrDeriveDK = nativeInteractor.deriveDK(salt, 0);
            byte[] bArrDeriveDK2 = nativeInteractor.deriveDK(salt, 1);
            LogUtil logUtil = LogUtil.INSTANCE;
            int length = salt.length;
            int length2 = bArrDeriveDK.length;
            int length3 = bArrDeriveDK2.length;
            logUtil.getClass();
            if (bArrDeriveDK.length == 32 && bArrDeriveDK2.length == 32) {
                eLbhX59K = dUI84(bArrDeriveDK);
                zDWsfFRp = dUI84(bArrDeriveDK2);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "DataStoreCrypto", "native key derive failed: " + e10, null, 4, null);
        }
        if (!zDWsfFRp()) {
            LogUtil.error$default(LogUtil.INSTANCE, "DataStoreCrypto", "crypto unavailable; SecureDataStore cache-only this session", null, 4, null);
        }
    }

    public static Pair ivfTYNl(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(str, fhlIYZ.RupjcdKs);
        byte[] bArr = eLbhX59K;
        if (bArr == null) {
            throw new IllegalArgumentException("DataStoreCrypto not initialized");
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(dUI84(bArr), Constants.ALGTHM_TYPE_AES);
        byte[] bArrDecode = Base64.decode(str, 2);
        Intrinsics.checkNotNull(bArrDecode);
        byte[] bArrCopyOfRange = ArraysKt.copyOfRange(bArrDecode, 1, 13);
        byte[] bArrCopyOfRange2 = ArraysKt.copyOfRange(bArrDecode, 13, bArrDecode.length);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArrCopyOfRange));
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        String str2 = new String(bArrDoFinal, Charsets.UTF_8);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, ' ', 0, false, 6, (Object) null);
        String strSubstring = str2.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = str2.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return TuplesKt.to(strSubstring, strSubstring2);
    }
}
