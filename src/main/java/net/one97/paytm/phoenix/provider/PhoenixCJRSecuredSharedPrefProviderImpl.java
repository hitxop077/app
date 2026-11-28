package net.one97.paytm.phoenix.provider;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.phoenix.util.YcaGN;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J3\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixCJRSecuredSharedPrefProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixCJRSecuredSharedPrefProvider;", "<init>", "()V", "", HawkEyeUtils.FILE_NAME, "prefName", "LC6/AAnYcst;", "getPrefInstance", "(Ljava/lang/String;Ljava/lang/String;)LC6/AAnYcst;", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lq7/U080F;", "getPrivatePref", "(Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/String;)Lq7/U080F;", "", "isValidFileName", "(Ljava/lang/String;)Z", "isValidPrefName", "(Ljava/lang/String;Ljava/lang/String;)Z", "key", "", "getData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "value", "setData", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Z", "removeData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixCJRSecuredSharedPrefProviderImpl implements PhoenixCJRSecuredSharedPrefProvider {
    public static final int $stable = 0;
    private final String TAG = "PhoenixCJRSecuredSharedPrefProviderImpl";

    private final C6.AAnYcst getPrefInstance(String fileName, String prefName) throws Exception {
        return prefName != null ? C6.AAnYcst.aXYSYCVY.dUI84(CJRJarvisApplication.INSTANCE.aXYSYCVY(), CJRCommonNetworkCall.VerticalId.valueOf(fileName), getPrivatePref(CJRCommonNetworkCall.VerticalId.valueOf(fileName), prefName)) : C6.AAnYcst.aXYSYCVY.osx7Pl0E(CJRJarvisApplication.INSTANCE.aXYSYCVY(), CJRCommonNetworkCall.VerticalId.valueOf(fileName));
    }

    private final p497q7.U080F getPrivatePref(CJRCommonNetworkCall.VerticalId verticalId, String prefName) throws IllegalAccessException {
        for (p497q7.U080F u080f : p497q7.U080F.values()) {
            if (u080f.getVerticalID() == verticalId && Intrinsics.areEqual(prefName, u080f.getPrefname())) {
                return u080f;
            }
        }
        throw new IllegalAccessException();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixCJRSecuredSharedPrefProvider
    public Object getData(String key, String fileName, String prefName) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        C6.AAnYcst prefInstance = getPrefInstance(fileName, prefName);
        if (!prefInstance.dUI84(key, false)) {
            return null;
        }
        String strBsO5Vo = prefInstance.bsO5Vo(key, null, false);
        if (strBsO5Vo != null) {
            return strBsO5Vo;
        }
        Integer numValueOf = Integer.valueOf(prefInstance.rJCQt16(key, -404, false));
        boolean zAreEqual = Intrinsics.areEqual((Object) numValueOf, (Object) (-404));
        Object obj = numValueOf;
        if (zAreEqual) {
            Float fValueOf = Float.valueOf(prefInstance.uTIfLNK0(key, -404.0f, false));
            boolean zAreEqual2 = Intrinsics.areEqual(fValueOf, -404.0f);
            obj = fValueOf;
            if (zAreEqual2) {
                Long lValueOf = Long.valueOf(prefInstance.rtsRj(key, -404L, false));
                return lValueOf.longValue() == -404 ? Boolean.valueOf(prefInstance.qLLw0g(key, false, false)) : lValueOf;
            }
        }
        return obj;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixCJRSecuredSharedPrefProvider
    public boolean isValidFileName(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            getPrefInstance(fileName, null);
            return true;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY(this.TAG, e10.getMessage());
            return false;
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixCJRSecuredSharedPrefProvider
    public boolean isValidPrefName(String fileName, String prefName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            getPrefInstance(fileName, prefName);
            return true;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.aXYSYCVY(this.TAG, e10.getMessage());
            return false;
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixCJRSecuredSharedPrefProvider
    public boolean removeData(String key, String fileName, String prefName) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        C6.AAnYcst prefInstance = getPrefInstance(fileName, prefName);
        if (!prefInstance.dUI84(key, false)) {
            return false;
        }
        prefInstance.oZ7qYn(key, false);
        return true;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixCJRSecuredSharedPrefProvider
    public boolean setData(String key, Object value, String fileName, String prefName) throws Exception {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        C6.AAnYcst prefInstance = getPrefInstance(fileName, prefName);
        if (value instanceof String) {
            prefInstance.wtGiK9b(key, (String) value, false);
            return true;
        }
        if (value instanceof Integer) {
            prefInstance.eTQUrp(key, ((Number) value).intValue(), false);
            return true;
        }
        if (value instanceof Float) {
            prefInstance.mK94T(key, ((Number) value).floatValue(), false);
            return true;
        }
        if (value instanceof Long) {
            prefInstance.nyeBEo(key, ((Number) value).longValue(), false);
            return true;
        }
        if (!(value instanceof Boolean)) {
            return false;
        }
        prefInstance.eImdmIyv(key, ((Boolean) value).booleanValue(), false);
        return true;
    }
}
