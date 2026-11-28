package net.one97.paytm.nativesdk.Utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/GAEventUtils;", "", "<init>", "()V", "gaFlowType", "", "getGaFlowType", "()Ljava/lang/String;", "setGaFlowType", "(Ljava/lang/String;)V", "clearAll", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GAEventUtils {
    public static final GAEventUtils INSTANCE = new GAEventUtils();
    private static String gaFlowType = SDKConstants.GA_FLOWTYPE_ONE_TIME;
    public static final int $stable = 8;

    private GAEventUtils() {
    }

    public final void clearAll() {
        gaFlowType = SDKConstants.GA_FLOWTYPE_ONE_TIME;
    }

    public final String getGaFlowType() {
        return gaFlowType;
    }

    public final void setGaFlowType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        gaFlowType = str;
    }
}
