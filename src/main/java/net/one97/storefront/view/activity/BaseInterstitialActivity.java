package net.one97.storefront.view.activity;

import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010\u0010\u001a\u00020\u0005H&R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/view/activity/BaseInterstitialActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "deeplinkFired", "", "getDeeplinkFired", "()Z", "setDeeplinkFired", "(Z)V", "finishCalled", "getFinishCalled", "setFinishCalled", "onPause", "", "finishActivity", "isDismissible", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseInterstitialActivity extends PaytmActivity {
    public static final int $stable = 8;
    private boolean deeplinkFired;
    private boolean finishCalled;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finishActivity$lambda$0(BaseInterstitialActivity baseInterstitialActivity) {
        if (baseInterstitialActivity.finishCalled) {
            return;
        }
        baseInterstitialActivity.finish();
        baseInterstitialActivity.finishCalled = true;
    }

    public final void finishActivity() {
        runOnUiThread(new Runnable() { // from class: net.one97.storefront.view.activity.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                BaseInterstitialActivity.finishActivity$lambda$0(this.njNibPNp);
            }
        });
    }

    public final boolean getDeeplinkFired() {
        return this.deeplinkFired;
    }

    public final boolean getFinishCalled() {
        return this.finishCalled;
    }

    public abstract boolean isDismissible();

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isDismissible() && this.deeplinkFired) {
            finishActivity();
        }
    }

    public final void setDeeplinkFired(boolean z10) {
        this.deeplinkFired = z10;
    }

    public final void setFinishCalled(boolean z10) {
        this.finishCalled = z10;
    }
}
