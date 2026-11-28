package net.one97.paytm.nativesdk.Utils;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\b\u0010\u0007\u001a\u00020\u0005H\u0007J\b\u0010\b\u001a\u00020\u0005H\u0007J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J\b\u0010\f\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/CryptoIdUtils;", "", "<init>", "()V", "generateSHA256Hash", "", "input", "generateRequestId", "generateRequestIdForCheckStatus", "getEncryptedAuthCode", "singleClickInfo", "getCorrelationId", "padUuid", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CryptoIdUtils {
    public static final int $stable = 0;
    public static final CryptoIdUtils INSTANCE = new CryptoIdUtils();

    private CryptoIdUtils() {
    }

    @JvmStatic
    public static final String generateRequestId() {
        return "Native_" + INSTANCE.padUuid();
    }

    @JvmStatic
    public static final String generateRequestIdForCheckStatus() {
        return "PTM" + INSTANCE.padUuid();
    }

    @JvmStatic
    public static final String generateSHA256Hash(String input) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(input, "input");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = input.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNull(bArrDigest);
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: net.one97.paytm.nativesdk.Utils.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CryptoIdUtils.generateSHA256Hash$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence generateSHA256Hash$lambda$0(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @JvmStatic
    public static final String getCorrelationId(String singleClickInfo) {
        String strOptString;
        if (singleClickInfo != null && singleClickInfo.length() != 0) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(singleClickInfo).optJSONObject("content");
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("partnerOriginalTransactionID")) != null) {
                    return strOptString;
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    @JvmStatic
    public static final String getEncryptedAuthCode(String singleClickInfo) {
        String strOptString;
        if (singleClickInfo != null && singleClickInfo.length() != 0) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(singleClickInfo).optJSONObject("content");
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString(p497q7.SFMiYa.AUTH_CODE_EXTRA)) != null) {
                    return strOptString;
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    private final String padUuid() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = new StringBuilder(StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null));
        if (sb2.length() >= 32) {
            String strSubstring = sb2.substring(0, 32);
            Intrinsics.checkNotNull(strSubstring);
            return strSubstring;
        }
        int length = 32 - sb2.length();
        int i10 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append((char) (i10 + 97));
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
