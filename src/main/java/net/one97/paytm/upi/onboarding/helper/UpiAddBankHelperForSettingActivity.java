package net.one97.paytm.upi.onboarding.helper;

import Wn.VVpVRy;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import bvyou.JQAVH;
import by9d0b1.AAnYcst;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData;
import net.one97.paytm.upi.onboarding.helper.UpiAddBankHelperForSettingActivity;
import net.one97.paytm.upi.onboarding.registration.view.UPISettingsActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0016\u0010\u0011\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/upi/onboarding/helper/UpiAddBankHelperForSettingActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "nimiGA", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "njNibPNp", "Ljava/lang/String;", "virtualAddress", "vo5p9AUA", "screenName", "gmzPK", "flowName", "Lby9d0b1/AAnYcst;", "Landroid/content/Intent;", "zYD7SXW6", "Lby9d0b1/AAnYcst;", "openLAPForSetting", "xINpNt2d", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiAddBankHelperForSettingActivity extends PaytmActivity {
    public static int fdmP9GD;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String virtualAddress;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String flowName = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final AAnYcst openLAPForSetting = registerForActivityResult(new JQAVH(), new by9d0b1.MY3jR() { // from class: Wn.RFQ3AA8
        @Override // by9d0b1.MY3jR
        public final void eszJ2B0a(Object obj) {
            UpiAddBankHelperForSettingActivity.njNibPNp(this.eszJ2B0a, (ActivityResult) obj);
        }
    });

    public static final p023ak.AAnYcst ldrPnFf5(BankLinkingMetaData bankLinkingMetaData) {
        return new ak.AAnYcst.MY3jR(bankLinkingMetaData);
    }

    private final void nimiGA() {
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
        O0DWnU.eszJ2B0a("UPI_Deb", "UpiAddBankHelperForSettingActivity#[screenName= " + this.screenName + ", flowName=" + this.flowName + " ]");
    }

    public static final void njNibPNp(UpiAddBankHelperForSettingActivity upiAddBankHelperForSettingActivity, ActivityResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intent data = result.getData();
        if (data != null && data.hasExtra("result")) {
            Intent data2 = result.getData();
            if (!StringsKt.equals$default(data2 != null ? data2.getStringExtra("result") : null, "success", false, 2, null)) {
                int i10 = fdmP9GD;
                Intent data3 = result.getData();
                O0DWnU.eszJ2B0a("OpenSettingAfterLAP", "resultForBankLinking : " + result + " | SELF_DESTROY: " + i10 + " data: " + (data3 != null ? data3.getStringExtra("result") : null));
                upiAddBankHelperForSettingActivity.finish();
                return;
            }
        }
        O0DWnU.eszJ2B0a("OpenSettingAfterLAP", "resultForBankLinking : " + result + " | SELF_DESTROY: " + fdmP9GD);
        if (result.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() == -1) {
            int i11 = fdmP9GD;
            if (i11 == 0) {
                MY3jR.eszJ2B0a.osx7Pl0E(upiAddBankHelperForSettingActivity);
            } else if (i11 != 1213) {
                upiAddBankHelperForSettingActivity.setResult(-1);
            } else {
                Intent intent = new Intent(upiAddBankHelperForSettingActivity, (Class<?>) UPISettingsActivity.class);
                intent.setFlags(100663296);
                upiAddBankHelperForSettingActivity.startActivity(intent);
            }
        }
        upiAddBankHelperForSettingActivity.finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra("vpa");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.virtualAddress = stringExtra;
        fdmP9GD = getIntent().getIntExtra("self_destroy", 0);
        nimiGA();
        Bundle extras = getIntent().getExtras();
        if (extras == null || !extras.containsKey("upi_plugin_bank_linking_data")) {
            return;
        }
        final BankLinkingMetaData bankLinkingMetaData = (BankLinkingMetaData) getIntent().getParcelableExtra("upi_plugin_bank_linking_data");
        if (fdmP9GD == -1 || bankLinkingMetaData == null) {
            return;
        }
        bankLinkingMetaData.getInvocationSource();
        bankLinkingMetaData.getIsMultiBankFlow();
        bankLinkingMetaData.getWillShowCongratulation();
        VVpVRy.osx7Pl0E(VVpVRy.eszJ2B0a, this, null, 0, new Function0() { // from class: Wn.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpiAddBankHelperForSettingActivity.ldrPnFf5(bankLinkingMetaData);
            }
        }, this.openLAPForSetting, this.screenName, this.flowName, 6, null);
    }
}
