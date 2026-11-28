package net.one97.paytm.upi.onboarding.profile.adhaar.presentation;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/SetPinAadhaarCardActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/content/Context;", "newBase", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "z4RQA", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/Q5YIo;", "njNibPNp", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/Q5YIo;", "getSetMPinAadhaarCardFragment", "()Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/Q5YIo;", "setSetMPinAadhaarCardFragment", "(Lnet/one97/paytm/upi/onboarding/profile/adhaar/presentation/Q5YIo;)V", "setMPinAadhaarCardFragment", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SetPinAadhaarCardActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Q5YIo setMPinAadhaarCardFragment;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        if (net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl() == null) {
            super.attachBaseContext(newBase);
            return;
        }
        ContextWrapper contextWrapperIvfTYNl = net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().ivfTYNl(newBase);
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 101) {
            setResult(resultCode, data);
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        p746yj.AfGFIA.osx7Pl0E(p746yj.AfGFIA.eszJ2B0a, this, "screen_closed", "via_device_back", null, "/aadhaar_number_entry_screen", 8, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(p497q7.LNd998w.akPTh9t().booleanValue() ? net.one97.paytm.upi.NUIvmoc.UpiSetMPinDarkModeTheme : net.one97.paytm.upi.NUIvmoc.UpiSetMPinLightModeTheme);
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 26) {
            getWindow().getDecorView().setImportantForAutofill(4);
        }
        setContentView(net.one97.paytm.upi.SFMiYa.adhaar_card_layout);
        Xn.MY3jR.eszJ2B0a(this);
        z4RQA();
    }

    public final void z4RQA() {
        Q5YIo q5YIoEszJ2B0a = Q5YIo.INSTANCE.eszJ2B0a();
        this.setMPinAadhaarCardFragment = q5YIoEszJ2B0a;
        if (q5YIoEszJ2B0a != null) {
            q5YIoEszJ2B0a.setArguments(getIntent().getExtras());
            getSupportFragmentManager().rtsRj().aXYSYCVY(net.one97.paytm.upi.Bv3FS.container, q5YIoEszJ2B0a).zPJpxWz();
        }
    }
}
