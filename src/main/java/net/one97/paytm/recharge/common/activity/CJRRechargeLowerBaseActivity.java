package net.one97.paytm.recharge.common.activity;

import android.content.IntentFilter;
import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.recharge.common.broadcast_reciever.RechargeLoginBroadcastReciever;
import net.one97.paytm.recharge.di.helper.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0006\u0010\u0003R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lnet/one97/paytm/recharge/common/activity/CJRRechargeLowerBaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "onResume", "onPause", "Lnet/one97/paytm/recharge/common/broadcast_reciever/RechargeLoginBroadcastReciever;", "njNibPNp", "Lnet/one97/paytm/recharge/common/broadcast_reciever/RechargeLoginBroadcastReciever;", "getBroadcastReciever", "()Lnet/one97/paytm/recharge/common/broadcast_reciever/RechargeLoginBroadcastReciever;", "broadcastReciever", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CJRRechargeLowerBaseActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final RechargeLoginBroadcastReciever broadcastReciever = new RechargeLoginBroadcastReciever(this, null, 2, 0 == true ? 1 : 0);

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        aedbszp.MY3jR.aXYSYCVY(this).osx7Pl0E(this.broadcastReciever);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (GTMLoader.eszJ2B0a.rxiMtKDl(this)) {
            aedbszp.MY3jR.aXYSYCVY(this).eLbhX59K(this.broadcastReciever, new IntentFilter(RechargeLoginBroadcastReciever.INSTANCE.eszJ2B0a()));
        }
    }
}
