package net.one97.paytm.phoenix.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0006R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/phoenix/ui/StatusBarBaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "ldrPnFf5", "()I", "statusBarColor", "", "kbvYIwF", "(I)V", "njNibPNp", "Landroid/view/View;", SFConstants.VIEW, "setContentView", "(Landroid/view/View;)V", "layoutResID", SFConstants.TOP, "nimiGA", "inflatedView", "z4RQA", "(Landroid/view/View;)Landroid/view/View;", "I", "getStatusBarId", "statusBarId", "vo5p9AUA", "colorCode", "gmzPK", "Landroid/view/View;", "statusBarView", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StatusBarBaseActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public View statusBarView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int statusBarId = -2070227263;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int colorCode = net.one97.paytm.phoenix.Gyx10a.white;

    private final int ldrPnFf5() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? getResources().getDimensionPixelSize(identifier) : (int) (24 * getResources().getDisplayMetrics().density);
    }

    public final void kbvYIwF(int statusBarColor) {
        View view = this.statusBarView;
        if (view != null) {
            view.setBackgroundColor(statusBarColor);
        }
    }

    public final void nimiGA(int top) {
        View view = this.statusBarView;
        if (top <= (view != null ? view.getHeight() : -1)) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, top);
        layoutParams.gravity = 48;
        View view2 = this.statusBarView;
        if (view2 != null) {
            view2.setLayoutParams(layoutParams);
        }
    }

    public final void njNibPNp() {
        View view = this.statusBarView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        if (view != null) {
            super.setContentView(z4RQA(view));
        }
    }

    public final View z4RQA(View inflatedView) {
        if (!net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.rjljd6i()) {
            return inflatedView;
        }
        int iLdrPnFf5 = ldrPnFf5();
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        inflatedView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(inflatedView);
        View view = new View(this);
        view.setId(this.statusBarId);
        view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, this.colorCode));
        this.statusBarView = view;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iLdrPnFf5);
        layoutParams.gravity = 48;
        View view2 = this.statusBarView;
        if (view2 != null) {
            view2.setLayoutParams(layoutParams);
        }
        View view3 = this.statusBarView;
        if (view3 != null) {
            frameLayout.addView(view3);
        }
        return frameLayout;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        setContentView(getLayoutInflater().inflate(layoutResID, (ViewGroup) null, false));
    }
}
