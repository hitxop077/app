package net.one97.paytm.recharge.common.activity;

import android.content.Context;
import android.content.res.Configuration;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import java.util.Locale;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class CJRRechargeToolbarActivity extends CJRRechargeBaseActivity {
    public Toolbar bBHqyf;

    public void c7YX1WU9() {
        try {
            Context applicationContext = CJRRechargeUtilities.INSTANCE.getApplicationContext();
            Locale locale = new Locale(BgOcqi.eLbhX59K(applicationContext));
            Configuration configuration = applicationContext.getResources().getConfiguration();
            Locale.setDefault(locale);
            configuration.setLocale(locale);
            applicationContext.createConfigurationContext(configuration);
        } catch (Exception e10) {
            CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
        }
    }

    public void nhkrxQ() {
        Toolbar toolbar = (Toolbar) findViewById(VVpVRy.toolbar);
        this.bBHqyf = toolbar;
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        this.zYD7SXW6 = supportActionBar;
        if (supportActionBar != null) {
            supportActionBar.sMxPLer(true);
        }
        i2VlO(true);
        setTitle("");
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        c7YX1WU9();
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity, android.app.Activity
    public void setTitle(CharSequence charSequence) {
        this.fdmP9GD = charSequence;
        if (getSupportActionBar() != null) {
            getSupportActionBar().f4bPf(charSequence);
        }
    }

    @Override // net.one97.paytm.recharge.common.activity.CJRRechargeBaseActivity
    public void setUpActionBar() {
    }
}
