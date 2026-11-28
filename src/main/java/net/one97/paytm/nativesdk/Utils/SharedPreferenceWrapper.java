package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.PaytmSDK;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/SharedPreferenceWrapper;", "", "<init>", "()V", "LC6/AAnYcst;", "getInstance", "()LC6/AAnYcst;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedPreferenceWrapper {
    public static final int $stable = 0;
    public static final SharedPreferenceWrapper INSTANCE = new SharedPreferenceWrapper();

    private SharedPreferenceWrapper() {
    }

    @JvmStatic
    public static final C6.AAnYcst getInstance() {
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context appContext = PaytmSDK.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        return mY3jR.osx7Pl0E(appContext, CJRCommonNetworkCall.VerticalId.NATIVE_SDK);
    }
}
