package net.one97.paytm.nativesdk.linkPayments;

import android.content.Intent;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.linkPayments.models.P2MPostPaymentDataModel;
import net.one97.paytm.nativesdk.linkPayments.models.P2MTxnInfo;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\f\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/linkPayments/P2MPostTransactionDataMapper;", "", "<init>", "()V", "parseData", "", "response", "Lnet/one97/paytm/nativesdk/common/model/BaseDataModel;", "model", "Lnet/one97/paytm/nativesdk/linkPayments/models/P2MPostPaymentDataModel;", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "toPostPaymentDataModel", "payResponse", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P2MPostTransactionDataMapper {
    public static final int $stable = 0;
    public static final P2MPostTransactionDataMapper INSTANCE = new P2MPostTransactionDataMapper();

    private P2MPostTransactionDataMapper() {
    }

    private final void toPostPaymentDataModel(Intent intent, P2MPostPaymentDataModel model) {
        if (intent != null) {
            model.setPhoneNumber(intent.getStringExtra(ScanNPayPaymentsConstants.KEY_PHONE_NO));
            model.setName(intent.getStringExtra("name"));
            model.setAmount(intent.getStringExtra("amount"));
            model.setPcf(intent.getBooleanExtra("is_pcf", false));
            model.setPcfAmount(intent.getDoubleExtra("pcf_amount", 0.0d));
            model.setEmi(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_EMI_MODE, false));
            model.setEmiMessage(intent.getStringExtra(ScanNPayPaymentsConstants.EMI_MESSAGE));
            model.setComment(intent.getStringExtra("comment"));
            model.setPaymentMode(intent.getStringExtra("pay_mode"));
            model.setPayeeVpa(intent.getStringExtra(SDKConstants.NATIVESDK_PAYEE_VPA));
            model.setPayerVpa(intent.getStringExtra(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA));
            model.setUid(intent.getStringExtra("unique_identifier"));
            model.setLaunchFrom(Integer.valueOf(intent.getIntExtra("launchFrom", 1)));
            model.setOrderId(intent.getStringExtra("order_id"));
            model.setMid(intent.getStringExtra("mid"));
            Serializable serializableExtra = intent.getSerializableExtra(ScanNPayPaymentsConstants.KEY_BUNDLE);
            model.setResponse(serializableExtra instanceof BaseDataModel ? (BaseDataModel) serializableExtra : null);
            model.setUpi(intent.getBooleanExtra(ScanNPayPaymentsConstants.KEY_IS_UPI, false));
            model.setFromDeeplink(intent.getBooleanExtra("is_from_deeplink", false));
            model.setOfflinePG(intent.getBooleanExtra(ScanNPayPaymentsConstants.KEY_OFFLINE_PG, false));
            model.setBackPressOfflinePG(intent.getBooleanExtra(ScanNPayPaymentsConstants.KEY_BACKPRESS_OFFLINE_PG, false));
            model.setMerchantLogo(intent.getStringExtra("merchant_logo"));
            model.setFromMobileNumber(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_FROM_MOBILE_NUMBER, false));
            model.setSbBundle(intent.getExtras());
            model.setStaticQrCode(intent.getBooleanExtra("is_static_qr_code", false));
            model.setScanResult(intent.getStringExtra("scan_result"));
            model.setLinkBasedPayment(intent.getBooleanExtra("is_link_based_payment", false));
            model.setFromAppEvoke(intent.getBooleanExtra("is_from_app_evoke", false));
            model.setFromChat(intent.getBooleanExtra("is_from_chat", false));
            model.setPayResponse(intent.getStringExtra(ScanNPayPaymentsConstants.KEY_PAY_RESPONSE));
            model.setFromRecent(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_FROM_RECENT, false));
            model.setSingleApi(intent.getBooleanExtra(ScanNPayPaymentsConstants.IS_SINGLE_API, false));
            model.setAmountAlreadyPresent(intent.getBooleanExtra("is_amount_already_present", false));
            model.setQrScanTime(intent.getStringExtra("qrScanTime"));
            model.setSuggestedInstrument(intent.getStringExtra("suggestedInstrument"));
            model.setPageLoadTime(intent.getStringExtra("pay_mode_load_time"));
            model.setPageLoadType(intent.getStringExtra("pay_mode_type"));
        }
    }

    public final void parseData(BaseDataModel response, P2MPostPaymentDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String payResponse = model.getPayResponse();
        if (payResponse == null || payResponse.length() == 0) {
            return;
        }
        String payResponse2 = model.getPayResponse();
        Intrinsics.checkNotNull(payResponse2);
        toPostPaymentDataModel(payResponse2, model);
    }

    public final void parseData(Intent intent, P2MPostPaymentDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        toPostPaymentDataModel(intent, model);
    }

    private final void toPostPaymentDataModel(String payResponse, P2MPostPaymentDataModel model) {
        P2MTxnInfo txnInfo;
        try {
            JSONObject jSONObject = new JSONObject(payResponse);
            String strOptString = jSONObject.optString(SDKConstants.TXN_ID);
            String strOptString2 = jSONObject.optString("ORDERID");
            String strOptString3 = jSONObject.optString("MID");
            String strOptString4 = jSONObject.optString("STATUS");
            model.setTxnInfo(new P2MTxnInfo(strOptString3, strOptString2, null, strOptString, null, jSONObject.optString("TXN_DATE"), jSONObject.optString(SDKConstants.AI_TXN_AMOUNT), jSONObject.optString("CHARGEAMOUNT"), strOptString4, null, jSONObject.optString(SDKConstants.RESPMSG), null, null, jSONObject.optString("BANKNAME"), jSONObject.optString(SDKConstants.GA_RESPCODE), 6676, null));
            if (jSONObject.isNull("PRN") || (txnInfo = model.getTxnInfo()) == null) {
                return;
            }
            txnInfo.setPrn(jSONObject.optString("PRN"));
        } catch (Exception unused) {
        }
    }
}
