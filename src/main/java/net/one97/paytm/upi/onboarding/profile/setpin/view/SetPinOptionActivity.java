package net.one97.paytm.upi.onboarding.profile.setpin.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.NUIvmoc;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.XbU7b;
import p497q7.LNd998w;
import p746yj.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J)\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/setpin/view/SetPinOptionActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "z4RQA", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lnet/one97/paytm/upi/databinding/XbU7b;", "njNibPNp", "Lnet/one97/paytm/upi/databinding/XbU7b;", "binding", "Lnet/one97/paytm/upi/onboarding/profile/setpin/view/MY3jR;", "vo5p9AUA", "Lnet/one97/paytm/upi/onboarding/profile/setpin/view/MY3jR;", "getSetMPinOptionFragment", "()Lnet/one97/paytm/upi/onboarding/profile/setpin/view/MY3jR;", "setSetMPinOptionFragment", "(Lnet/one97/paytm/upi/onboarding/profile/setpin/view/MY3jR;)V", "setMPinOptionFragment", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SetPinOptionActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public XbU7b binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public MY3jR setMPinOptionFragment;

    private final void z4RQA() {
        MY3jR mY3jREszJ2B0a = MY3jR.INSTANCE.eszJ2B0a();
        this.setMPinOptionFragment = mY3jREszJ2B0a;
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.setArguments(getIntent().getExtras());
            getSupportFragmentManager().rtsRj().aXYSYCVY(Bv3FS.fragContainer, mY3jREszJ2B0a).zPJpxWz();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        if (QChIE25g.zDWsfFRp().ivfTYNl() == null) {
            super.attachBaseContext(newBase);
            return;
        }
        ContextWrapper contextWrapperIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl().ivfTYNl(newBase);
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        MY3jR mY3jR;
        MY3jR mY3jR2;
        MY3jR mY3jR3;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 101 || requestCode == 102) {
                setResult(-1, data);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 102) {
            if (StringsKt.equals(data != null ? data.getStringExtra("REDIRECT") : null, "DC", true)) {
                MY3jR mY3jR4 = this.setMPinOptionFragment;
                if (mY3jR4 == null || !mY3jR4.isAdded() || (mY3jR3 = this.setMPinOptionFragment) == null) {
                    return;
                }
                mY3jR3.qi41xwp();
                return;
            }
            if (StringsKt.equals(data != null ? data.getStringExtra("REDIRECT") : null, CJRQRScanResultModel.KEY_ORIGIN, true)) {
                setResult(0, data);
                finish();
            } else {
                if (data == null || !data.getBooleanExtra("AUTO_REFRESH", false) || (mY3jR = this.setMPinOptionFragment) == null || !mY3jR.isAdded() || (mY3jR2 = this.setMPinOptionFragment) == null) {
                    return;
                }
                mY3jR2.eeNMl();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        AfGFIA.osx7Pl0E(AfGFIA.eszJ2B0a, this, "screen_closed", "via_device_back", null, "/aadhaar_dc_selection_screen", 8, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(LNd998w.akPTh9t().booleanValue() ? NUIvmoc.UpiSetMPinDarkModeTheme : NUIvmoc.UpiSetMPinLightModeTheme);
        super.onCreate(savedInstanceState);
        XbU7b xbU7bELbhX59K = XbU7b.eLbhX59K(getLayoutInflater());
        this.binding = xbU7bELbhX59K;
        if (xbU7bELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            xbU7bELbhX59K = null;
        }
        setContentView(xbU7bELbhX59K.getRoot());
        Xn.MY3jR.eszJ2B0a(this);
        if (savedInstanceState == null) {
            z4RQA();
        }
    }
}
