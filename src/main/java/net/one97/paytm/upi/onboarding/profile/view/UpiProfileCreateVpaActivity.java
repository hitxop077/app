package net.one97.paytm.upi.onboarding.profile.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiProfileCreateVpaActivity extends PaytmActivity {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpiProfileCreateVpaActivity.this.finish();
        }
    }

    public static void kbvYIwF(Fragment fragment, int i10, String str, String str2) {
        Intent intent = new Intent(fragment.getActivity(), (Class<?>) UpiProfileCreateVpaActivity.class);
        intent.putExtra("extra_screenName", str);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str2);
        fragment.startActivityForResult(intent, i10);
    }

    public static void z4RQA(Activity activity, int i10, String str, String str2) {
        Intent intent = new Intent(activity, (Class<?>) UpiProfileCreateVpaActivity.class);
        intent.putExtra("extra_screenName", str);
        intent.putExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY, str2);
        activity.startActivityForResult(intent, i10);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        if (QChIE25g.zDWsfFRp().ivfTYNl() == null) {
            super.attachBaseContext(context);
        }
        ContextWrapper contextWrapperIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl().ivfTYNl(context);
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(context);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(SFMiYa.activity_upi_plugin_registration);
        findViewById(net.one97.paytm.upi.Bv3FS.i_bottom_strip).setVisibility(8);
        ((LinearLayout) findViewById(net.one97.paytm.upi.Bv3FS.ll_upi_toolbar)).setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this, net.one97.paytm.upi.HicDZW.white));
        findViewById(net.one97.paytm.upi.Bv3FS.iv_back).setOnClickListener(new MY3jR());
        RFQ3AA8 rfq3aa8WPmIc = (RFQ3AA8) getSupportFragmentManager().iQPti(RFQ3AA8.class.getSimpleName());
        if (rfq3aa8WPmIc == null) {
            rfq3aa8WPmIc = RFQ3AA8.wPmIc();
            Gyx10a.zDWsfFRp(getSupportFragmentManager(), rfq3aa8WPmIc, net.one97.paytm.upi.Bv3FS.fl_container);
        }
        new net.one97.paytm.upi.onboarding.profile.presenter.AAnYcst(Vj.MY3jR.oZ7qYn(this), rfq3aa8WPmIc);
    }
}
