package net.one97.paytm.recharge.common.broadcast_reciever;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.paytm.network.utils.ErrorUtility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.common.utils.RFQ3AA8;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import p451om.AAnYcst;
import p451om.LNd998w;
import p451om.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/recharge/common/broadcast_reciever/RechargeLoginBroadcastReciever;", "Landroid/content/BroadcastReceiver;", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/Fragment;", "fragment", "<init>", "(Landroid/app/Activity;Landroidx/fragment/app/Fragment;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "eszJ2B0a", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "aXYSYCVY", "Landroidx/fragment/app/Fragment;", "getFragment", "()Landroidx/fragment/app/Fragment;", "eLbhX59K", "MY3jR", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RechargeLoginBroadcastReciever extends BroadcastReceiver {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public final Fragment fragment;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Activity activity;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String zDWsfFRp = "login_session_timeout_broadcast_action_recharge";
    public static final int ivfTYNl = 3;
    public static final String osx7Pl0E = "broadcast_auth_error";

    /* JADX INFO: renamed from: net.one97.paytm.recharge.common.broadcast_reciever.RechargeLoginBroadcastReciever$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return RechargeLoginBroadcastReciever.zDWsfFRp;
        }

        public Companion() {
        }
    }

    public RechargeLoginBroadcastReciever() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (StringsKt.equals(zDWsfFRp, intent != null ? intent.getAction() : null, true)) {
            AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
            aAnYcstRtsRj.rtsRj(N1vNRFSd.AUTH);
            LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i != null) {
                lNd998wRjljd6i.q1ORKN(ErrorUtility.AUTH);
            }
            LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
            if (lNd998wRjljd6i2 != null) {
                lNd998wRjljd6i2.zPJpxWz("BROADCAST_AUTH_ERROR");
            }
            CJRRechargeUtilities.INSTANCE.handleError(osx7Pl0E, this.activity, this.fragment, new RFQ3AA8(), true, ivfTYNl, aAnYcstRtsRj);
        }
    }

    public RechargeLoginBroadcastReciever(Activity activity, Fragment fragment) {
        this.activity = activity;
        this.fragment = fragment;
    }

    public /* synthetic */ RechargeLoginBroadcastReciever(Activity activity, Fragment fragment, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : activity, (i10 & 2) != 0 ? null : fragment);
    }
}
