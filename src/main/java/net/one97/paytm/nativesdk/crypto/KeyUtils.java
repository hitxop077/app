package net.one97.paytm.nativesdk.crypto;

import C6.AAnYcst;
import android.content.Context;
import android.util.Base64;
import com.paytm.network.CJRCommonNetworkCall;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/crypto/KeyUtils;", "", "<init>", "()V", "pemPublicKeyBegin", "", "pemPublicKeyEnd", "isTTLExpired", "", "saveTTLForPublicKey", "", "savePublicKey", "publicKey", "savePublicKeyId", "keyId", "isXDaysPassed", "lastSaveTimestamp", "", "days", "getPublicKey", "Ljava/security/PublicKey;", "getKeyId", "getPublicKeyString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyUtils {
    public static final int $stable = 0;
    public static final KeyUtils INSTANCE = new KeyUtils();
    private static final String pemPublicKeyBegin = "-----BEGIN PUBLIC KEY-----";
    private static final String pemPublicKeyEnd = "-----END PUBLIC KEY-----";

    private KeyUtils() {
    }

    private final boolean isXDaysPassed(long lastSaveTimestamp, long days) {
        String publicKeyString;
        if (lastSaveTimestamp == 0 || ((publicKeyString = getPublicKeyString()) != null && publicKeyString.length() == 0)) {
            AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
            Context appContext = PaytmSDK.getAppContext();
            Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
            mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK).nyeBEo(SDKConstants.KEY_PREF_PK_TIME, System.currentTimeMillis(), false);
            return true;
        }
        if (System.currentTimeMillis() - lastSaveTimestamp < TimeUnit.DAYS.toMillis(days)) {
            return false;
        }
        AAnYcst.MY3jR mY3jR2 = AAnYcst.aXYSYCVY;
        Context appContext2 = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext2, "getAppContext(...)");
        mY3jR2.osx7Pl0E(appContext2, CJRCommonNetworkCall.VerticalId.NATIVE_SDK).nyeBEo(SDKConstants.KEY_PREF_PK_TIME, System.currentTimeMillis(), false);
        return true;
    }

    public final String getKeyId() {
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        return mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK).bsO5Vo(SDKConstants.KEY_PREF_PK_ID, "KP_1", false);
    }

    public final PublicKey getPublicKey() throws InvalidKeySpecException {
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        String strBsO5Vo = mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK).bsO5Vo(SDKConstants.KEY_PREF_PK, "", false);
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode((strBsO5Vo == null || (strReplace$default = StringsKt.replace$default(strBsO5Vo, pemPublicKeyBegin, "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, pemPublicKeyEnd, "", false, 4, (Object) null)) == null || (strReplace$default3 = StringsKt.replace$default(strReplace$default2, "\n", "", false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default3, "\r", "", false, 4, (Object) null), 2)));
        Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
        return (RSAPublicKey) publicKeyGeneratePublic;
    }

    public final String getPublicKeyString() {
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        return mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK).bsO5Vo(SDKConstants.KEY_PREF_PK, "", false);
    }

    public final boolean isTTLExpired() {
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        long jOyaOvpOs = AAnYcst.oyaOvpOs(mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK), SDKConstants.KEY_PREF_PK_TIME, 0L, false, 4, null);
        Integer num = GTMLoader.getInt(SDKConstants.GTM_KEY_PREF_PK_TIME_DAYS, 5);
        if (num != null) {
            return INSTANCE.isXDaysPassed(jOyaOvpOs, num.intValue());
        }
        return true;
    }

    public final void savePublicKey(String publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK).wtGiK9b(SDKConstants.KEY_PREF_PK, publicKey, false);
    }

    public final void savePublicKeyId(String keyId) {
        Intrinsics.checkNotNullParameter(keyId, "keyId");
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK).wtGiK9b(SDKConstants.KEY_PREF_PK_ID, keyId, false);
    }

    public final void saveTTLForPublicKey() {
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK).nyeBEo(SDKConstants.GTM_KEY_PREF_PK_TIME_DAYS, System.currentTimeMillis(), false);
    }
}
