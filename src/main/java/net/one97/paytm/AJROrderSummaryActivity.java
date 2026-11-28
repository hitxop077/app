package net.one97.paytm;

import android.os.Bundle;
import androidx.appcompat.app.ActionBar;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.finance.JarvisFinanceHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AJROrderSummaryActivity extends AJROrderSummaryActivityBase {
    @Override // net.one97.paytm.AJROrderSummaryActivityBase
    public void kMsy29Bg(CJROrderSummary cJROrderSummary, String str, String str2, String str3) {
        if (lKnpM7O()) {
            JarvisFinanceHelper.getInstance().getFinanceAccessProviderListener().sendGoldEvent(getApplicationContext(), cJROrderSummary, str, str2, str3);
        }
    }

    @Override // net.one97.paytm.AJROrderSummaryActivityBase, net.one97.paytm.CJROrderBaseActivity, net.one97.paytm.CJRActionBarBaseActivity, com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof CJROrderSummary) {
            CJROrderSummary cJROrderSummary = (CJROrderSummary) iJRPaytmDataModel;
            if (Pjwub.eszJ2B0a.eszJ2B0a(this, cJROrderSummary) || p360lm.W7Cnq5.eszJ2B0a.oyaOvpOs(this, cJROrderSummary)) {
                finish();
                overridePendingTransition(0, android.R.anim.fade_out);
                return;
            }
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.sgXstV();
        }
        super.onApiSuccess(iJRPaytmDataModel);
    }

    @Override // net.one97.paytm.AJROrderSummaryActivityBase, net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.uTIfLNK0();
        }
    }

    @Override // net.one97.paytm.AJROrderSummaryActivityBase
    public void izL1tQ93() {
    }

    @Override // net.one97.paytm.AJROrderSummaryActivityBase
    public void pLtJR(CJROrderSummary cJROrderSummary) {
    }
}
