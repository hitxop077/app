package net.one97.paytm.upi.onboarding.helper;

import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import kotlin.Metadata;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.view.activity.SingleBankLinkingActivity;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.selectbank.view.activity.UpiPluginBankLAPActivity;
import net.one97.paytm.upi.onboarding.registration.view.UpiLandingPageActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006&"}, d2 = {"Lnet/one97/paytm/upi/onboarding/helper/UpiOnboardingHelperActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "z4RQA", "nimiGA", "", "kbvYIwF", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "bank", "ldrPnFf5", "(Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;)V", "njNibPNp", "Z", "doSelfDestroy", "vo5p9AUA", "fromChat", "", "gmzPK", "Ljava/lang/String;", "screenName", "zYD7SXW6", "flowName", "xINpNt2d", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiOnboardingHelperActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean doSelfDestroy;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean fromChat;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String flowName = "";

    private final boolean kbvYIwF() {
        return Vj.MY3jR.rjljd6i(this, Vj.MY3jR.aXYSYCVY(this, null)).rjljd6i();
    }

    private final void nimiGA() {
        UpiPluginBankLAPActivity.Companion.ivfTYNl(UpiPluginBankLAPActivity.INSTANCE, this, 101, null, this.screenName, null, null, false, null, false, false, false, this.flowName, 2036, null);
    }

    private final void z4RQA() {
        String string;
        String string2;
        String str = "";
        if (getIntent() != null && getIntent().hasExtra("extra_screenName")) {
            Bundle extras = getIntent().getExtras();
            if (extras == null || (string2 = extras.getString("extra_screenName", "")) == null) {
                string2 = "";
            }
            this.screenName = string2;
        }
        if (getIntent() != null && getIntent().hasExtra(SDKConstants.UPI_SCREEN_NAME_PG_KEY)) {
            Bundle extras2 = getIntent().getExtras();
            if (extras2 != null && (string = extras2.getString(SDKConstants.UPI_SCREEN_NAME_PG_KEY, "")) != null) {
                str = string;
            }
            this.flowName = str;
        }
        O0DWnU.eszJ2B0a("UPI_Deb", "UpiOnboardingHelperActivity#[screenName= " + this.screenName + ", flowName=" + this.flowName + " ]");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 101:
                if (resultCode != -1) {
                    finish();
                } else if (data == null) {
                    finish();
                } else {
                    Serializable serializableExtra = data.getSerializableExtra("account_provider");
                    net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = serializableExtra instanceof net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR ? (net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR) serializableExtra : null;
                    if (c1889MY3jR == null) {
                        finish();
                    } else if (!kbvYIwF()) {
                        ldrPnFf5(c1889MY3jR);
                    } else {
                        SingleBankLinkingActivity.Companion.rjljd6i(SingleBankLinkingActivity.INSTANCE, this, c1889MY3jR, "", 103, Boolean.FALSE, this.screenName, this.flowName, "", false, null, 768, null);
                    }
                }
                break;
            case 102:
                if (resultCode == -1) {
                    if (this.doSelfDestroy || this.fromChat) {
                        setResult(-1);
                    } else {
                        MY3jR.eszJ2B0a.osx7Pl0E(this);
                    }
                }
                finish();
                break;
            case 103:
                if (resultCode == -1) {
                    if (this.doSelfDestroy || this.fromChat) {
                        setResult(-1);
                    } else {
                        UpiLandingPageActivity.t6vEnjR(this, this.screenName, this.flowName);
                    }
                }
                finish();
                break;
            case 104:
                if (resultCode != -1) {
                    finish();
                } else {
                    nimiGA();
                }
                break;
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.doSelfDestroy = getIntent().getBooleanExtra("self_destroy", false);
        this.fromChat = getIntent().getBooleanExtra("from_chat", false);
        z4RQA();
        nimiGA();
    }

    public final void ldrPnFf5(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR bank) {
    }
}
