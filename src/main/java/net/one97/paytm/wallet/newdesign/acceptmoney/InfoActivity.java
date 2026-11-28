package net.one97.paytm.wallet.newdesign.acceptmoney;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import net.one97.paytm.CJRActionBarBaseActivity;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import p227hc.MY3jR;
import p497q7.LNd998w;
import p563se.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class InfoActivity extends CJRActionBarBaseActivity {
    public Bundle pLwVUFgf;
    public String x7Pg0Y;

    private void initUI() {
        if (!TextUtils.isEmpty(this.x7Pg0Y) && this.x7Pg0Y.equalsIgnoreCase("upi")) {
            setTitle(getString(R.string.upi));
        } else if (TextUtils.isEmpty(this.x7Pg0Y) || !this.x7Pg0Y.equalsIgnoreCase("myOrders")) {
            setTitle(getString(R.string.accept_payment));
        } else {
            setTitle(getString(R.string.event_my_orders));
        }
        utI2b6(false);
        qfNLGfG(true);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(W7Cnq5.osx7Pl0E(context));
    }

    public final void dJso1() {
        MY3jR.eszJ2B0a(this);
    }

    public final void nQhc4EwB() {
        net.one97.paytm.upi.onboarding.helper.MY3jR.eszJ2B0a.osx7Pl0E(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 != -1) {
            finish();
            return;
        }
        if (i10 == 301 && LNd998w.iQPti(this)) {
            if (TextUtils.isEmpty(this.x7Pg0Y) || !this.x7Pg0Y.equalsIgnoreCase("upi")) {
                sKXAQ1t();
            } else {
                nQhc4EwB();
            }
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.w_activity_paysend_info);
        this.pLwVUFgf = getIntent().getBundleExtra("resultant activity_bundle");
        this.x7Pg0Y = getIntent().getStringExtra(CJRWalletConstants.RESULTANT_ACTIVITY);
        initUI();
        dJso1();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setSearchButtonVisibility(false);
        setEditViewVisibility(false);
        setNotificationViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    public final void sKXAQ1t() {
        p745yi.MY3jR.eszJ2B0a(this, GTMLoader.pGHyP().oZuW0());
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }
}
