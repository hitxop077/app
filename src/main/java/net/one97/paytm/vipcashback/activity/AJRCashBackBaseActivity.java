package net.one97.paytm.vipcashback.activity;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010 \u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u000eJ\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\u000eR\u001f\u0010+\u001a\n &*\u0004\u0018\u00010%0%8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R$\u00101\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00100\u001a\u0004\b1\u00102\"\u0004\b,\u00103R\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b'\u0010\u0006¨\u00066"}, d2 = {"Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "ldrPnFf5", "()I", "Landroid/view/View;", "inflatedView", "z4RQA", "(Landroid/view/View;)Landroid/view/View;", "statusBarColorCode", "", "nimiGA", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/paytm/network/model/NetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "gmzPK", "(Lcom/paytm/network/model/NetworkCustomError;)V", "Lcom/paytm/network/CJRCommonNetworkCall;", "request", "xINpNt2d", "(Lcom/paytm/network/CJRCommonNetworkCall;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", SFConstants.VIEW, "setContentView", "(Landroid/view/View;)V", "layoutResID", "statusBarColor", "kbvYIwF", "", "kotlin.jvm.PlatformType", "njNibPNp", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "vo5p9AUA", "I", "colorCode", "", "Ljava/lang/Boolean;", "isFromDrawer", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "zYD7SXW6", "statusBarId", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AJRCashBackBaseActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Boolean isFromDrawer;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final String TAG = getClass().getSimpleName();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int colorCode = Kc.RFQ3AA8.color_002d90;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int statusBarId = -2070227263;

    private final int ldrPnFf5() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? getResources().getDimensionPixelSize(identifier) : (int) (24 * getResources().getDisplayMetrics().density);
    }

    private final View z4RQA(View inflatedView) {
        if (Build.VERSION.SDK_INT < 35) {
            return inflatedView;
        }
        int iLdrPnFf5 = ldrPnFf5();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View view = new View(this);
        view.setId(this.statusBarId);
        view.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, this.colorCode));
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, iLdrPnFf5));
        linearLayout.addView(view);
        inflatedView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        linearLayout.addView(inflatedView);
        return linearLayout;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        if (hicDZWELbhX59K != null) {
            newBase = hicDZWELbhX59K.getBaseContext(newBase);
        }
        super.attachBaseContext(newBase);
        ssvz6b3.MY3jR.aXYSYCVY(this);
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void gmzPK(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        CommonMethods.Companion.e13FQ6(CommonMethods.eszJ2B0a, error, this, this.isFromDrawer, null, 8, null);
    }

    public final void kbvYIwF(int statusBarColor) {
        View viewFindViewById = findViewById(this.statusBarId);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, statusBarColor));
        }
    }

    public final void nimiGA(int statusBarColorCode) {
        this.colorCode = statusBarColorCode;
    }

    /* JADX INFO: renamed from: njNibPNp, reason: from getter */
    public final int getStatusBarId() {
        return this.statusBarId;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getWindow() != null) {
            Window window = getWindow();
            Intrinsics.checkNotNull(window);
            window.setSoftInputMode(16);
            getWindow().clearFlags(67108864);
            getWindow().addFlags(Integer.MIN_VALUE);
            getWindow().setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Kc.RFQ3AA8.color_002d90));
        }
        Configuration configuration = getResources().getConfiguration();
        configuration.fontScale = 1.0f;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        displayMetrics.scaledDensity = configuration.fontScale * displayMetrics.density;
        getBaseContext().getResources().updateConfiguration(configuration, displayMetrics);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        if (view != null) {
            super.setContentView(z4RQA(view));
        }
    }

    public final void vo5p9AUA(Boolean bool) {
        this.isFromDrawer = bool;
    }

    public void xINpNt2d(CJRCommonNetworkCall request) {
        Intrinsics.checkNotNullParameter(request, "request");
        CommonMethods.Companion.xAepMXB(CommonMethods.eszJ2B0a, this, request, false, 4, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        setContentView(getLayoutInflater().inflate(layoutResID, (ViewGroup) null, false));
    }
}
