package com.paytmbank.bankCommon.utils;

import G8.ZIAa4n;
import android.text.TextUtils;
import android.util.Base64;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import easypay.manager.Constants;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/paytmbank/bankCommon/utils/PasscodeEncryption;", "", "<init>", "()V", "Companion", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PasscodeEncryption {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String rsaJson = "{\"publicKey\": \"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAt+Wjk2eEAiQLkQb113FBywsauqK0yWg+wS+iYq0BLVTc92IZEfh2GZcsMkVCr4kGx1ZJmVXXI4JupJ588/fW/rSpz11Fuf1MqWFQYA88G4aqHTbxyi2Xl7TSR40U4u4z47LQ1vlnB9Lb4G/Dqsly/lUVet2jSzQcy+mzbUO5k0044jNL4sDHeBDkBZBMFtnEjZVAA8gKrvNSVsynTerrHdE6adzkCKf/VG4twAOBvKjVVTvCAQCZtuG9dNLL3zVRfuHq1KhVUudhNVd4bKAee3tWGRamovh+GSiG59bHejWCcgPZr1Y55NMkzUPiBZuHTexJ/7IMmYsMn1EOs8EQ5wIDAQAB\", \"version\": \"V2\"}";

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0013\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\f\u0010\u0011\u001a\u0004\u0018\u00010\u0005*\u00020\u0005J\f\u0010\u0012\u001a\u0004\u0018\u00010\u0005*\u00020\u0005R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/paytmbank/bankCommon/utils/PasscodeEncryption$Companion;", "", "<init>", "()V", "rsaJson", "", "getRsaJson", "()Ljava/lang/String;", "getEncryptedString", "plain", "encryptRsaUsingBase64EncodedUsingOAEP", "pubKey", "getBankPasscodeRsaKeyVersion", "", "()[Ljava/lang/String;", "getBankPasscodeRsaKeyUpdated", "getBankPasscodeRsakeyVersionUpdated", "encryptToken", "decryptToken", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String decryptToken(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            try {
                String strOyaOvpOs = ZIAa4n.uTIfLNK0().oyaOvpOs();
                Intrinsics.checkNotNull(strOyaOvpOs);
                Charset charset = Charsets.UTF_8;
                byte[] bytes = strOyaOvpOs.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (bytes.length < 16) {
                    bytes = Arrays.copyOf(bytes, 16);
                    Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                } else {
                    int length = bytes.length;
                    if (17 > length || length >= 24) {
                        int length2 = bytes.length;
                        if (25 <= length2 && length2 < 32) {
                            bytes = Arrays.copyOf(bytes, 32);
                            Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                        } else if (bytes.length > 32) {
                            bytes = Arrays.copyOf(bytes, 32);
                            Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                        }
                    } else {
                        bytes = Arrays.copyOf(bytes, 24);
                        Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                    }
                }
                SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, Constants.ALGTHM_TYPE_AES);
                Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                cipher.init(2, secretKeySpec);
                byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str, 2));
                Intrinsics.checkNotNull(bArrDoFinal);
                return new String(bArrDoFinal, charset);
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        public final String encryptRsaUsingBase64EncodedUsingOAEP(String plain, String pubKey) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
            Intrinsics.checkNotNullParameter(plain, "plain");
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            Intrinsics.checkNotNull(pubKey);
            Charset charset = Charsets.UTF_8;
            byte[] bytes = pubKey.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(Base64.decode(bytes, 0)));
            Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWITHSHA-256ANDMGF1PADDING");
            Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
            cipher.init(1, publicKeyGeneratePublic);
            byte[] bytes2 = plain.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes2), 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }

        public final String encryptToken(String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            try {
                String strOyaOvpOs = ZIAa4n.uTIfLNK0().oyaOvpOs();
                Intrinsics.checkNotNull(strOyaOvpOs);
                Charset charset = Charsets.UTF_8;
                byte[] bytes = strOyaOvpOs.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (bytes.length < 16) {
                    bytes = Arrays.copyOf(bytes, 16);
                    Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                } else {
                    int length = bytes.length;
                    if (17 > length || length >= 24) {
                        int length2 = bytes.length;
                        if (25 <= length2 && length2 < 32) {
                            bytes = Arrays.copyOf(bytes, 32);
                            Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                        } else if (bytes.length > 32) {
                            bytes = Arrays.copyOf(bytes, 32);
                            Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                        }
                    } else {
                        bytes = Arrays.copyOf(bytes, 24);
                        Intrinsics.checkNotNullExpressionValue(bytes, "copyOf(...)");
                    }
                }
                SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, Constants.ALGTHM_TYPE_AES);
                Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                cipher.init(1, secretKeySpec);
                byte[] bytes2 = str.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                return Base64.encodeToString(cipher.doFinal(bytes2), 2);
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }

        public final String getBankPasscodeRsaKeyUpdated() {
            String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbPasscodeRSAKeyAndroid");
            if (stringFromGTM != null && stringFromGTM.length() != 0) {
                try {
                    String strOptString = new JSONObject(stringFromGTM).optString("publicKey");
                    if (TextUtils.isEmpty(strOptString)) {
                        return null;
                    }
                    return strOptString;
                } catch (JSONException unused) {
                }
            }
            return null;
        }

        public final String[] getBankPasscodeRsaKeyVersion() {
            String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbPasscodeRSAKeyAndroid");
            if (stringFromGTM != null && stringFromGTM.length() != 0) {
                try {
                    JSONObject jSONObject = new JSONObject(stringFromGTM);
                    return new String[]{jSONObject.optString("publicKey"), jSONObject.optString("version")};
                } catch (JSONException e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        public final String getBankPasscodeRsakeyVersionUpdated() {
            String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbPasscodeRSAKeyAndroid");
            if (stringFromGTM != null && stringFromGTM.length() != 0) {
                try {
                    String strOptString = new JSONObject(stringFromGTM).optString("version");
                    if (!TextUtils.isEmpty(strOptString) && getBankPasscodeRsaKeyUpdated() != null) {
                        Intrinsics.checkNotNull(strOptString);
                        return strOptString;
                    }
                } catch (JSONException unused) {
                }
            }
            return "V1";
        }

        @JvmStatic
        public final String getEncryptedString(String plain) {
            String bankPasscodeRsaKeyUpdated;
            if (plain != null && plain.length() != 0) {
                try {
                    String strAXYSYCVY = (Intrinsics.areEqual(getBankPasscodeRsakeyVersionUpdated(), "V1") || getBankPasscodeRsaKeyUpdated() == null || (bankPasscodeRsaKeyUpdated = getBankPasscodeRsaKeyUpdated()) == null || bankPasscodeRsaKeyUpdated.length() == 0) ? R7.MY3jR.aXYSYCVY(ZIAa4n.uTIfLNK0().ivfTYNl(), plain) : encryptRsaUsingBase64EncodedUsingOAEP(plain, getBankPasscodeRsaKeyUpdated());
                    Intrinsics.checkNotNull(strAXYSYCVY);
                    return strAXYSYCVY;
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return "";
        }

        public final String getRsaJson() {
            return PasscodeEncryption.rsaJson;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final String getEncryptedString(String str) {
        return INSTANCE.getEncryptedString(str);
    }
}
