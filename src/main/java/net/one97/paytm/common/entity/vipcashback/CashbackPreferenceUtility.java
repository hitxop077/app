package net.one97.paytm.common.entity.vipcashback;

import C6.AAnYcst;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CashbackPreferenceUtility;", "", "<init>", "()V", "Companion", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashbackPreferenceUtility {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CJRCommonNetworkCall.VerticalId VERTICAL_ID = CJRCommonNetworkCall.VerticalId.CASHBACK;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0007\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CashbackPreferenceUtility$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LC6/AAnYcst;", "getPref", "(Landroid/content/Context;)LC6/AAnYcst;", "getLaunchPref", "getHomeLaunchPreference", "Lq7/U080F;", "prefName", "(Landroid/content/Context;Lq7/U080F;)LC6/AAnYcst;", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "VERTICAL_ID", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst getHomeLaunchPreference(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AAnYcst homePref = N1vNRFSd.eLbhX59K().getHomePref(context);
            Intrinsics.checkNotNullExpressionValue(homePref, "getHomePref(...)");
            return homePref;
        }

        public final AAnYcst getLaunchPref(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AAnYcst.aXYSYCVY.dUI84(context, CashbackPreferenceUtility.VERTICAL_ID, U080F.LAUNCH);
        }

        public final AAnYcst getPref(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AAnYcst.aXYSYCVY.osx7Pl0E(context, CashbackPreferenceUtility.VERTICAL_ID);
        }

        private Companion() {
        }

        public final AAnYcst getPref(Context context, U080F prefName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(prefName, "prefName");
            return AAnYcst.aXYSYCVY.dUI84(context, CashbackPreferenceUtility.VERTICAL_ID, prefName);
        }
    }
}
