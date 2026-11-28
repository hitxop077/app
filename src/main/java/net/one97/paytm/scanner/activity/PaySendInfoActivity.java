package net.one97.paytm.scanner.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import com.paytm.network.utils.RedirectTrail;
import net.one97.paytm.base.BaseActivity;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.paytm.scannpay.R;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class PaySendInfoActivity extends BaseActivity {
    public Bundle dNE3s;
    public String fdmP9GD;
    public String gmzPK;
    public Bundle njNibPNp;
    public String pz7TsV;
    public boolean vo5p9AUA;
    public boolean vskcqLTQ;
    public String xINpNt2d;
    public String zYD7SXW6;

    private void kbvYIwF() {
        Ec.MY3jR.eszJ2B0a().callLoginActivity(this);
    }

    private void nimiGA() {
        if (TextUtils.isEmpty(this.xINpNt2d)) {
            this.xINpNt2d = Ec.MY3jR.eszJ2B0a().getStringFromGTM(ScanPayGtmKeys.KEY_RECENT_SCANNER_DEEPLINK_URL, "paytmmp://sflandingslider?url=https://storefront.paytm.com/v2/h/mt-to-mobile-slider&screen=ToMobileNumber&keyboard_state=1&login_required=true");
        }
        Ec.MY3jR.eszJ2B0a().handleDeepLink(this, this.xINpNt2d, new Bundle());
        overridePendingTransition(R.anim.wallet_bottom_up, R.anim.do_not_move);
        QrScanSessionLogger.getInstance().recordTraceOnHawkeye("Search");
        finish();
    }

    @Override // net.one97.paytm.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(Ec.MY3jR.eszJ2B0a().wrapContextByRestring(context));
    }

    public final void ldrPnFf5() {
        Intent intent = new Intent(this, (Class<?>) PaySendActivityV2.class);
        intent.putExtra("scan_only", this.vo5p9AUA);
        if (getIntent() != null && getIntent().getExtras() != null) {
            String stringExtra = getIntent().getStringExtra(SFMiYa.OPEN_TAB);
            if (!TextUtils.isEmpty(stringExtra)) {
                intent.putExtra(SFMiYa.OPEN_TAB, stringExtra);
            }
        }
        Bundle bundle = this.njNibPNp;
        if (bundle != null) {
            intent.putExtra("extra_home_data", bundle);
        }
        intent.setFlags(67108864);
        startActivity(intent);
        finish();
    }

    @Override // net.one97.paytm.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1) {
            if (i10 == 301 && Lx1jI.ywA25jds(this) && TextUtils.isEmpty(this.gmzPK)) {
                ldrPnFf5();
            } else if (i10 == 301 && Lx1jI.ywA25jds(this) && this.gmzPK.equalsIgnoreCase("search_screen_wallet")) {
                nimiGA();
            } else {
                finish();
            }
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.w_activity_paysend_info);
        if (Build.VERSION.SDK_INT < 26) {
            setRequestedOrientation(1);
        }
        Intent intent = getIntent();
        getWindow().setFlags(RedirectTrail.MAX_SERIALIZED_LEN, RedirectTrail.MAX_SERIALIZED_LEN);
        this.njNibPNp = intent.getBundleExtra("resultant activity_bundle");
        this.vo5p9AUA = intent.getBooleanExtra("scan_only", false);
        this.zYD7SXW6 = intent.getStringExtra("qr_code_id");
        this.fdmP9GD = intent.getStringExtra(SFMiYa.QR_SCAN_RESULT);
        this.pz7TsV = intent.getStringExtra("mobile");
        this.vskcqLTQ = intent.getBooleanExtra(ScanNPayPaymentsConstants.FLAG_CONTACT_PICKER, false);
        this.gmzPK = intent.getStringExtra("dest");
        if (intent.hasExtra("toMobileDeeplink")) {
            this.xINpNt2d = intent.getStringExtra("toMobileDeeplink");
        }
        if (intent.hasExtra("UNI_P2P_BUNDLE")) {
            this.dNE3s = intent.getBundleExtra("UNI_P2P_BUNDLE");
        }
        kbvYIwF();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }
}
