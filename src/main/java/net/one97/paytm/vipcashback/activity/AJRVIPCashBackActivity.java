package net.one97.paytm.vipcashback.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.utils.XaeRKn;
import net.one97.paytm.vipcashback.fragment.FJRCashbackFragmentV2;
import net.one97.paytm.vipcashback.utils.GMtmhHQ;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0003R\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/paytm/vipcashback/activity/AJRVIPCashBackActivity;", "Lnet/one97/paytm/vipcashback/activity/AJRCashBackBaseActivity;", "<init>", "()V", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "onBackPressed", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "", "i2VlO", "()Ljava/lang/String;", "sRtu3PUY", "xINpNt2d", "Z", "showHomeOnBack", "Lnet/one97/paytm/vipcashback/fragment/FJRCashbackFragmentV2;", "fdmP9GD", "Lnet/one97/paytm/vipcashback/fragment/FJRCashbackFragmentV2;", "fjrCashbackFragmentV2", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRVIPCashBackActivity extends AJRCashBackBaseActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public FJRCashbackFragmentV2 fjrCashbackFragmentV2;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean showHomeOnBack = true;

    public static final void xnFvJEz(AJRVIPCashBackActivity aJRVIPCashBackActivity) {
        net.one97.paytm.vipcashback.utils.N1vNRFSd n1vNRFSd = net.one97.paytm.vipcashback.utils.N1vNRFSd.eszJ2B0a;
        FragmentManager supportFragmentManager = aJRVIPCashBackActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        n1vNRFSd.eszJ2B0a(supportFragmentManager);
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(newBase);
        GMtmhHQ.eLbhX59K(GMtmhHQ.eszJ2B0a, this, false, 2, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final String i2VlO() {
        String stringExtra;
        Intent intent = getIntent();
        return (intent == null || (stringExtra = intent.getStringExtra("dealIds")) == null) ? "" : stringExtra;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        FJRCashbackFragmentV2 fJRCashbackFragmentV2 = this.fjrCashbackFragmentV2;
        if (fJRCashbackFragmentV2 != null) {
            if (fJRCashbackFragmentV2 != null ? fJRCashbackFragmentV2.onBackPressed() : false) {
                return;
            }
        }
        if (this.showHomeOnBack) {
            net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().openLandingActivity(this);
        } else {
            super.onBackPressed();
        }
    }

    @Override // net.one97.paytm.vipcashback.activity.AJRCashBackBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        boolean zIsDarkModeEnabled;
        View viewFindViewById;
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            zIsDarkModeEnabled = hicDZWELbhX59K != null ? hicDZWELbhX59K.isDarkModeEnabled() : false;
        } catch (Exception unused) {
        }
        Uc.AAnYcst.qLLw0g(this, zIsDarkModeEnabled);
        super.onCreate(savedInstanceState);
        int iAXYSYCVY = AAnYcst.aXYSYCVY(zIsDarkModeEnabled);
        nimiGA(iAXYSYCVY);
        getWindow().setStatusBarColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, iAXYSYCVY));
        setContentView(Mp.GU39Hcg.activity_vip_cashback);
        if (zIsDarkModeEnabled && (viewFindViewById = findViewById(Mp.W7Cnq5.container)) != null) {
            viewFindViewById.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, Mp.LNd998w.color_101010));
        }
        Intent intent = getIntent();
        boolean z10 = !(intent != null && intent.hasExtra(p497q7.SFMiYa.CASHBACK_OFFER_TAG));
        this.showHomeOnBack = getIntent().getBooleanExtra("show_home_on_back", true);
        if (savedInstanceState == null) {
            this.fjrCashbackFragmentV2 = FJRCashbackFragmentV2.INSTANCE.eszJ2B0a(z10, getIntent().getStringExtra("screen"), null);
            UvR31Td uvR31TdRtsRj = getSupportFragmentManager().rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            int i10 = Mp.W7Cnq5.container;
            FJRCashbackFragmentV2 fJRCashbackFragmentV2 = this.fjrCashbackFragmentV2;
            Intrinsics.checkNotNull(fJRCashbackFragmentV2);
            uvR31TdRtsRj.aXYSYCVY(i10, fJRCashbackFragmentV2).qLLw0g();
        }
        if (getIntent().getBooleanExtra("show_accessibility_features", false)) {
            getSupportFragmentManager().qCP0O();
            getWindow().getDecorView().post(new Runnable() { // from class: net.one97.paytm.vipcashback.activity.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AJRVIPCashBackActivity.xnFvJEz(this.njNibPNp);
                }
            });
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FJRCashbackFragmentV2 fJRCashbackFragmentV2 = (FJRCashbackFragmentV2) supportFragmentManager.yRhi0ouT(Mp.W7Cnq5.container);
        if (fJRCashbackFragmentV2 != null) {
            fJRCashbackFragmentV2.yhZm6();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.showHomeOnBack || item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().openLandingActivity(this);
        return true;
    }

    public final void sRtu3PUY() {
        Intent intent = getIntent();
        if (intent != null) {
            intent.removeExtra("dealIds");
        }
    }
}
