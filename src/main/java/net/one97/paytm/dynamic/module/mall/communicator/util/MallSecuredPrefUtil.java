package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/util/MallSecuredPrefUtil;", "", "<init>", "()V", "Companion", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MallSecuredPrefUtil {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final CJRCommonNetworkCall.VerticalId MALL_VERTICAL = CJRCommonNetworkCall.VerticalId.MALL;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/dynamic/module/mall/communicator/util/MallSecuredPrefUtil$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "LC6/AAnYcst;", "getPref", "(Landroid/content/Context;)LC6/AAnYcst;", "Lq7/U080F;", "prefName", "(Landroid/content/Context;Lq7/U080F;)LC6/AAnYcst;", "context", "getLaunchPrefInstance", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "MALL_VERTICAL", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final C6.AAnYcst getLaunchPrefInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
        }

        @JvmStatic
        public final C6.AAnYcst getPref(Context appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            return C6.AAnYcst.aXYSYCVY.osx7Pl0E(appContext, MallSecuredPrefUtil.MALL_VERTICAL);
        }

        private Companion() {
        }

        @JvmStatic
        public final C6.AAnYcst getPref(Context appContext, U080F prefName) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(prefName, "prefName");
            return C6.AAnYcst.aXYSYCVY.dUI84(appContext, MallSecuredPrefUtil.MALL_VERTICAL, prefName);
        }
    }

    @JvmStatic
    public static final C6.AAnYcst getLaunchPrefInstance(Context context) {
        return INSTANCE.getLaunchPrefInstance(context);
    }

    @JvmStatic
    public static final C6.AAnYcst getPref(Context context) {
        return INSTANCE.getPref(context);
    }

    @JvmStatic
    public static final C6.AAnYcst getPref(Context context, U080F u080f) {
        return INSTANCE.getPref(context, u080f);
    }
}
