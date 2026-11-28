package net.one97.paytm.recharge.automatic.activity;

import android.app.ActionBar;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import p481pm.AAnYcst;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AJRAutomaticPaymentFAQs extends PaytmActivity {
    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(CJRRechargeUtilities.INSTANCE.getRestringValue(context));
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Lx1jI.uYRSwDm(this);
        super.onCreate(bundle);
        setContentView(SFMiYa.activity_automatic_payment_faqs);
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
        AAnYcst.eszJ2B0a.dUI84(getClass().getSimpleName() + " Activity Created");
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        setTitle(Gyx10a.pa_faq_title);
        return super.onPrepareOptionsMenu(menu);
    }
}
