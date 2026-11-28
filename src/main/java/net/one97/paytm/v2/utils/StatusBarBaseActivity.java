package net.one97.paytm.v2.utils;

import Mp.LNd998w;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.vipcashback.helper.HicDZW;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\n¨\u0006#"}, d2 = {"Lnet/one97/paytm/v2/utils/StatusBarBaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/view/View;", "inflatedView", "z4RQA", "(Landroid/view/View;)Landroid/view/View;", "", "ldrPnFf5", "()I", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "statusBarColorCode", "kbvYIwF", "(I)V", SFConstants.VIEW, "setContentView", "(Landroid/view/View;)V", "layoutResID", "statusBarColor", "nimiGA", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "njNibPNp", "I", "colorCode", "vo5p9AUA", "getStatusBarId", "statusBarId", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StatusBarBaseActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int colorCode = LNd998w.white;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int statusBarId = -2070227263;

    private final int ldrPnFf5() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? getResources().getDimensionPixelSize(identifier) : (int) (24 * getResources().getDisplayMetrics().density);
    }

    private final View z4RQA(View inflatedView) {
        if (Build.VERSION.SDK_INT < 36) {
            return inflatedView;
        }
        int iLdrPnFf5 = ldrPnFf5();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View view = new View(this);
        view.setId(this.statusBarId);
        view.setBackgroundColor(RFQ3AA8.eLbhX59K(this, this.colorCode));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, iLdrPnFf5));
        linearLayout.addView(view);
        inflatedView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        linearLayout.addView(inflatedView);
        return linearLayout;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        HicDZW hicDZWELbhX59K = N1vNRFSd.eLbhX59K();
        if (hicDZWELbhX59K != null) {
            newBase = hicDZWELbhX59K.getBaseContext(newBase);
        }
        super.attachBaseContext(newBase);
    }

    public final void kbvYIwF(int statusBarColorCode) {
        this.colorCode = statusBarColorCode;
    }

    public final void nimiGA(int statusBarColor) {
        View viewFindViewById = findViewById(this.statusBarId);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(statusBarColor);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        if (view != null) {
            super.setContentView(z4RQA(view));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        setContentView(getLayoutInflater().inflate(layoutResID, (ViewGroup) null, false));
    }
}
