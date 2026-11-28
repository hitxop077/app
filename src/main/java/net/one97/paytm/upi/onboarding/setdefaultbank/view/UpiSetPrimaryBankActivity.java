package net.one97.paytm.upi.onboarding.setdefaultbank.view;

import Uc.AAnYcst;
import Xj.RFQ3AA8;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.KpPYc30;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.MY3jR;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.VVpVRy;
import net.one97.paytm.upi.onboarding.setdefaultbank.view.UpiSetPrimaryBankActivity;
import net.one97.paytm.upi.onboarding.setdefaultbank.viewmodel.UpiSetPrimaryBankViewModel;
import p362lo.Lx1jI;
import p497q7.LNd998w;
import p539rk.W7Cnq5;
import p688wj.GU39Hcg;
import p688wj.HicDZW;
import p688wj.N1vNRFSd;
import p688wj.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J)\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/upi/onboarding/setdefaultbank/view/UpiSetPrimaryBankActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "ldrPnFf5", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "nimiGA", "njNibPNp", "Lnet/one97/paytm/upi/onboarding/setdefaultbank/viewmodel/UpiSetPrimaryBankViewModel;", "Lnet/one97/paytm/upi/onboarding/setdefaultbank/viewmodel/UpiSetPrimaryBankViewModel;", "setPrimaryBankViewModel", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiSetPrimaryBankActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public UpiSetPrimaryBankViewModel setPrimaryBankViewModel;

    public static final void kbvYIwF(UpiSetPrimaryBankActivity upiSetPrimaryBankActivity) {
        super.finish();
    }

    private final void ldrPnFf5() {
        O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, this, HicDZW.LOCAL, GU39Hcg.OpenScreen, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, null, null, 96, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            super.attachBaseContext(newBase);
        }
        RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        ContextWrapper contextWrapperIvfTYNl = rfq3aa8Osx7Pl0E != null ? rfq3aa8Osx7Pl0E.ivfTYNl(newBase) : null;
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        new Handler().postDelayed(new Runnable() { // from class: lo.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                UpiSetPrimaryBankActivity.kbvYIwF(this.njNibPNp);
            }
        }, 350L);
    }

    public final void nimiGA() {
        Application application = getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        String stringExtra = getIntent().getStringExtra("source");
        if (stringExtra == null) {
            stringExtra = "NA";
        }
        Lk.MY3jR mY3jREszJ2B0a = Lk.MY3jR.zDWsfFRp.eszJ2B0a(this);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.setPrimaryBankViewModel = (UpiSetPrimaryBankViewModel) new KpPYc30(this, new p424no.RFQ3AA8(application, stringExtra, mY3jREszJ2B0a, mY3jR.aXYSYCVY(applicationContext, W7Cnq5.rJCQt16(this, null)))).eszJ2B0a(UpiSetPrimaryBankViewModel.class);
    }

    public final void njNibPNp() {
        Fragment fragmentIQPti = getSupportFragmentManager().iQPti("UPI_OB");
        if (fragmentIQPti != null && ((fragmentIQPti.isAdded() || fragmentIQPti.isVisible() || fragmentIQPti.isResumed()) && (fragmentIQPti instanceof Lx1jI))) {
            O0DWnU.eszJ2B0a("UPI", "UpiSelectDefaultBankBottomSheet:: dialog exist, dismiss it.");
            ((Lx1jI) fragmentIQPti).dismissAllowingStateLoss();
            fragmentIQPti = null;
        }
        if (fragmentIQPti == null) {
            Lx1jI lx1jI = new Lx1jI();
            lx1jI.setArguments(getIntent().getExtras());
            lx1jI.showNow(getSupportFragmentManager(), "UPI_OB");
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != -1 || requestCode != 12) {
            finish();
            return;
        }
        O0DWnU.eszJ2B0a("UPI_OB", "activity onResult: RESULT_OK");
        UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel = this.setPrimaryBankViewModel;
        if (upiSetPrimaryBankViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setPrimaryBankViewModel");
            upiSetPrimaryBankViewModel = null;
        }
        upiSetPrimaryBankViewModel.retry();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Boolean boolAkPTh9t = LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        AAnYcst.q1ORKN(this, boolAkPTh9t.booleanValue(), true);
        VVpVRy.hOK23P5(this);
        super.onCreate(savedInstanceState);
        nimiGA();
        ldrPnFf5();
        njNibPNp();
    }
}
