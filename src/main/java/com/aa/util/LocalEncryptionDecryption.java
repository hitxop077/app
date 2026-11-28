package com.aa.util;

import android.os.Build;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.TimeZone;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J \u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lcom/aa/util/LocalEncryptionDecryption;", "", "()V", "decrypt", "", "strToDecrypt", "salt", "sharedSecret", "encrypt", "strToEncrypt", "Companion", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LocalEncryptionDecryption {
    private static final String AES_ALGO = "AES";
    private static final String CIPHER = "AES/CBC/PKCS5Padding";
    private static final String KEY_ALGO = "PBKDF2WithHmacSHA256";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] iv = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    private static String SECRET_KEY_DEFAULT = "ac12ghd75kf75r";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/aa/util/LocalEncryptionDecryption$Companion;", "", "()V", "AES_ALGO", "", "CIPHER", "KEY_ALGO", "SECRET_KEY_DEFAULT", "getSECRET_KEY_DEFAULT", "()Ljava/lang/String;", "setSECRET_KEY_DEFAULT", "(Ljava/lang/String;)V", "iv", "", "convertDate", "date", "Ljava/util/Date;", "format", "xor", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "key", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String convertDate(Date date, String format) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
            String str = simpleDateFormat.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "dateFormat.format(date)");
            return str;
        }

        public final String getSECRET_KEY_DEFAULT() {
            return LocalEncryptionDecryption.SECRET_KEY_DEFAULT;
        }

        public final void setSECRET_KEY_DEFAULT(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            LocalEncryptionDecryption.SECRET_KEY_DEFAULT = str;
        }

        public final byte[] xor(byte[] a10, byte[] key) {
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(key, "key");
            byte[] bArr = new byte[a10.length];
            int length = a10.length;
            for (int i10 = 0; i10 < length; i10++) {
                bArr[i10] = (byte) (a10[i10] ^ key[i10 % key.length]);
            }
            return bArr;
        }

        private Companion() {
        }
    }

    public final String decrypt(String strToDecrypt, String salt, String sharedSecret) {
        Intrinsics.checkNotNullParameter(salt, "salt");
        Intrinsics.checkNotNullParameter(sharedSecret, "sharedSecret");
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(KEY_ALGO);
            char[] charArray = sharedSecret.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = salt.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKeyFactory.generateSecret(new PBEKeySpec(charArray, bytes, 65536, 256)).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance(CIPHER);
            cipher.init(2, secretKeySpec, new IvParameterSpec(iv));
            if (Build.VERSION.SDK_INT >= 26) {
                byte[] bArrDoFinal = cipher.doFinal(Base64.getUrlDecoder().decode(strToDecrypt));
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(Base64.ge…r().decode(strToDecrypt))");
                return new String(bArrDoFinal, charset);
            }
            byte[] bArrDoFinal2 = cipher.doFinal(android.util.Base64.decode(strToDecrypt, 0));
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal2, "cipher.doFinal(android.u…oid.util.Base64.DEFAULT))");
            return new String(bArrDoFinal2, charset);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final String encrypt(String strToEncrypt, String salt, String sharedSecret) {
        Intrinsics.checkNotNullParameter(strToEncrypt, "strToEncrypt");
        Intrinsics.checkNotNullParameter(salt, "salt");
        Intrinsics.checkNotNullParameter(sharedSecret, "sharedSecret");
        try {
            SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(KEY_ALGO);
            char[] charArray = sharedSecret.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "this as java.lang.String).toCharArray()");
            byte[] bytes = salt.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(secretKeyFactory.generateSecret(new PBEKeySpec(charArray, bytes, 65536, 256)).getEncoded(), "AES");
            Cipher cipher = Cipher.getInstance(CIPHER);
            cipher.init(1, secretKeySpec, new IvParameterSpec(iv));
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(charsetName)");
            byte[] bytes2 = strToEncrypt.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDoFinal = cipher.doFinal(bytes2);
            return Build.VERSION.SDK_INT >= 26 ? Base64.getUrlEncoder().encodeToString(bArrDoFinal) : android.util.Base64.encodeToString(bArrDoFinal, 0);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
