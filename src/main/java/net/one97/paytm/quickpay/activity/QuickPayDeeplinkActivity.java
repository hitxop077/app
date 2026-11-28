package net.one97.paytm.quickpay.activity;

import Ac.RFQ3AA8;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.quick_pay.Payload;
import net.one97.paytm.common.entity.quick_pay.QuickListResponse;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.common.entity.quick_pay.SupportingData;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.O0DWnU;
import p601tl.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class QuickPayDeeplinkActivity extends QuickPaymentActivity {
    public String gmzPK;
    public StandingInstructionList vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public MY3jR() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            QuickPayDeeplinkActivity.this.finish();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            Payload payload;
            if (iJRPaytmDataModel != null && (payload = ((QuickListResponse) iJRPaytmDataModel).getPayload()) != null && payload.getStandingInstructionList() != null && payload.getStandingInstructionList().size() > 0) {
                QuickPayDeeplinkActivity.this.vo5p9AUA = payload.getStandingInstructionList().get(0);
                if (QuickPayDeeplinkActivity.this.vo5p9AUA != null) {
                    QuickPayDeeplinkActivity.this.ytgMq();
                    QuickPayDeeplinkActivity quickPayDeeplinkActivity = QuickPayDeeplinkActivity.this;
                    p540rl.MY3jR.eszJ2B0a(quickPayDeeplinkActivity, quickPayDeeplinkActivity.vo5p9AUA);
                }
            }
            QuickPayDeeplinkActivity.this.finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        CJRHomePageItem cJRHomePageItem;
        super.onCreate(bundle);
        setContentView(R.layout.activity_quick_pay_deeplink);
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra("id")) {
                this.gmzPK = intent.getStringExtra("id");
            }
            if (intent.hasExtra("extra_home_data") && (cJRHomePageItem = (CJRHomePageItem) intent.getSerializableExtra("extra_home_data")) != null) {
                this.gmzPK = cJRHomePageItem.getSsId();
            }
        }
        if (TextUtils.isEmpty(this.gmzPK)) {
            finish();
            return;
        }
        StandingInstructionList standingInstructionListIvfTYNl = p540rl.MY3jR.ivfTYNl(this);
        this.vo5p9AUA = standingInstructionListIvfTYNl;
        if (standingInstructionListIvfTYNl == null) {
            sRtu3PUY();
        } else {
            ytgMq();
            finish();
        }
    }

    public final void sRtu3PUY() {
        String strMO2eijT = GTMLoader.pGHyP().mO2eijT("getQuickPaymentsUrl");
        if (TextUtils.isEmpty(strMO2eijT)) {
            return;
        }
        String str = strMO2eijT + "&siId=" + this.gmzPK;
        HashMap map = new HashMap();
        map.put("Authorization", O0DWnU.oZ7qYn(this));
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = LNd998w.aXYSYCVY(this, str, new MY3jR(), map, null, CJRCommonNetworkCall.MethodType.GET, null, new QuickListResponse(), CJRCommonNetworkCall.VerticalId.PAYMENTS, CJRCommonNetworkCall.UserFacing.SILENT);
        if (p497q7.LNd998w.dhljW(this)) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        } else {
            finish();
        }
    }

    public final void ytgMq() {
        SupportingData supportingData = this.vo5p9AUA.getSupportingData();
        String amount = this.vo5p9AUA.getAmount();
        String reminderDisplayName = this.vo5p9AUA.getReminderDisplayName();
        if (supportingData != null) {
            String beneficiaryAccountNumber = supportingData.getBeneficiaryAccountNumber();
            String beneficiaryUpiAddress = supportingData.getBeneficiaryUpiAddress();
            if (!TextUtils.isEmpty(beneficiaryAccountNumber)) {
                String strZ4RQA = z4RQA(true, beneficiaryAccountNumber, supportingData.getBeneficiaryName(), supportingData.getBeneficiaryIfscCode(), supportingData.getBeneficiaryBankName(), amount);
                if (TextUtils.isEmpty(strZ4RQA)) {
                    return;
                }
                p745yi.MY3jR.eszJ2B0a(this, strZ4RQA);
                return;
            }
            if (!TextUtils.isEmpty(beneficiaryUpiAddress)) {
                String strZ4RQA2 = z4RQA(false, beneficiaryUpiAddress, supportingData.getBeneficiaryName(), null, null, amount);
                if (TextUtils.isEmpty(strZ4RQA2)) {
                    return;
                }
                p745yi.MY3jR.eszJ2B0a(this, strZ4RQA2);
                return;
            }
            String beneficiaryMobileNumber = supportingData.getBeneficiaryMobileNumber();
            Intent intent = new Intent();
            intent.putExtra("PHONE_NUMBER", beneficiaryMobileNumber);
            intent.putExtra("NAME", reminderDisplayName);
            if (!TextUtils.isEmpty(amount)) {
                intent.putExtra(RFQ3AA8.GTM_KEY_AMOUNT, amount);
            }
            p454op.MY3jR.fk0tr(intent, this);
        }
    }
}
