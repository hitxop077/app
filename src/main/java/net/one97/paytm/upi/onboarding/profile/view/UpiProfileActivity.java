package net.one97.paytm.upi.onboarding.profile.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class UpiProfileActivity extends PaytmActivity {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UpiProfileActivity.this.finish();
        }
    }

    private void z4RQA() {
        Toolbar toolbar = (Toolbar) findViewById(net.one97.paytm.upi.Bv3FS.toolbar);
        ((TextView) toolbar.findViewById(net.one97.paytm.upi.Bv3FS.tv_toolbar_title)).setText(Gyx10a.saved_payment_method);
        toolbar.findViewById(net.one97.paytm.upi.Bv3FS.iv_back_arrow).setOnClickListener(new MY3jR());
        setSupportActionBar(toolbar);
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
        setContentView(SFMiYa.activity_upi_plugin_container_toolbar);
        z4RQA();
        N1vNRFSd n1vNRFSdWPmIc = (N1vNRFSd) getSupportFragmentManager().iQPti(N1vNRFSd.class.getSimpleName());
        if (n1vNRFSdWPmIc == null) {
            n1vNRFSdWPmIc = N1vNRFSd.wPmIc();
        }
        net.one97.paytm.pluginupi.common.utils.Gyx10a.jNLC3lHE(getSupportFragmentManager(), n1vNRFSdWPmIc, net.one97.paytm.upi.Bv3FS.fragment_container);
    }
}
