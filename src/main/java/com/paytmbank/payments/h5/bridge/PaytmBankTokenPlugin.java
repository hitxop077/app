package com.paytmbank.payments.h5.bridge;

import Fi.RFQ3AA8;
import G8.ANdw3bYe;
import android.app.Activity;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/paytmbank/payments/h5/bridge/PaytmBankTokenPlugin;", "Lnet/one97/paytm/phoenix/core/AAnYcst;", "<init>", "()V", "LFi/RFQ3AA8;", "bridgeContext", "", "callBridge", "(LFi/RFQ3AA8;)Z", "", "vertical", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "getMappedVerticalId", "(Ljava/lang/String;)Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "handleEvent", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;)Z", "h5Event", "Lnet/one97/paytm/phoenix/api/H5Event;", "LFi/RFQ3AA8;", "getBridgeContext", "()LFi/RFQ3AA8;", "setBridgeContext", "(LFi/RFQ3AA8;)V", "Ljava/lang/String;", "msgInvalidVertical", "PAYMENTSBANK", "H5", "WALLET", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmBankTokenPlugin extends AAnYcst {
    private final String H5;
    private final String PAYMENTSBANK;
    private final String WALLET;
    public RFQ3AA8 bridgeContext;
    private H5Event h5Event;
    private final String msgInvalidVertical;
    private final String vertical;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class MY3jR implements BankTokenRefreshListener {
        public final /* synthetic */ PaytmBankTokenPlugin aXYSYCVY;
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        public MY3jR(RFQ3AA8 rfq3aa8, PaytmBankTokenPlugin paytmBankTokenPlugin) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = paytmBankTokenPlugin;
        }

        @Override // com.paytmbank.payments.h5.bridge.BankTokenRefreshListener
        public void onError(String errorMessage, boolean z10) throws JSONException {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            if (z10) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "-1");
                jSONObject.put("message", errorMessage);
                jSONObject.put("isUserCancelled", z10);
                PaytmBankTokenPlugin paytmBankTokenPlugin = this.aXYSYCVY;
                H5Event h5Event = paytmBankTokenPlugin.h5Event;
                if (h5Event == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("h5Event");
                    h5Event = null;
                }
                paytmBankTokenPlugin.sendError(h5Event, jSONObject);
            }
        }

        @Override // com.paytmbank.payments.h5.bridge.BankTokenRefreshListener
        public void onSuccess() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tokenGenerated", true);
            RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            H5Event h5Event = this.aXYSYCVY.h5Event;
            if (h5Event == null) {
                Intrinsics.throwUninitializedPropertyAccessException("h5Event");
                h5Event = null;
            }
            rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        }
    }

    public PaytmBankTokenPlugin() {
        super("paytmbankGetBankToken", "paytmbankInitiateBankTokenflow");
        this.vertical = "vertical";
        this.msgInvalidVertical = "vertical string not passed!";
        this.PAYMENTSBANK = "PAYMENTSBANK";
        this.H5 = "H5";
        this.WALLET = "WALLET";
    }

    private final boolean callBridge(RFQ3AA8 bridgeContext) throws JSONException {
        H5Event h5Event = this.h5Event;
        H5Event h5Event2 = null;
        if (h5Event == null) {
            Intrinsics.throwUninitializedPropertyAccessException("h5Event");
            h5Event = null;
        }
        JSONObject params = h5Event.getParams();
        String strOptString = params != null ? params.optString(this.vertical, null) : null;
        String strOptString2 = params != null ? params.optString("flowName", null) : null;
        String strOptString3 = params != null ? params.optString("screenName", null) : null;
        String strOptString4 = params != null ? params.optString("passcodeState", null) : null;
        if (strOptString == null) {
            H5Event h5Event3 = this.h5Event;
            if (h5Event3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("h5Event");
            } else {
                h5Event2 = h5Event3;
            }
            sendError(h5Event2, Fi.AAnYcst.INVALID_PARAM, this.msgInvalidVertical);
            return false;
        }
        H5Event h5Event4 = this.h5Event;
        if (h5Event4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("h5Event");
            h5Event4 = null;
        }
        Activity activity = h5Event4.getActivity();
        if (activity != null) {
            H5Event h5Event5 = this.h5Event;
            if (h5Event5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("h5Event");
                h5Event5 = null;
            }
            String bridgeName = h5Event5.getBridgeName();
            if (Intrinsics.areEqual(bridgeName, "paytmbankGetBankToken")) {
                String token = BankTokenManager.INSTANCE.getToken(getMappedVerticalId(strOptString));
                JSONObject jSONObject = new JSONObject();
                if (token == null || token.length() == 0) {
                    jSONObject.put(AddMoneyConstants.THIRD_PARTY_ERROR, "-1");
                } else {
                    jSONObject.put(ScanNPayPaymentsConstants.BANK_SCOPE_TOKEN, token);
                }
                H5Event h5Event6 = this.h5Event;
                if (h5Event6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("h5Event");
                } else {
                    h5Event2 = h5Event6;
                }
                bridgeContext.zDWsfFRp(h5Event2, jSONObject);
                return true;
            }
            if (Intrinsics.areEqual(bridgeName, "paytmbankInitiateBankTokenflow")) {
                ANdw3bYe.MY3jR.eszJ2B0a(BankTokenManager.INSTANCE, activity, getMappedVerticalId(strOptString), strOptString2 == null ? "" : strOptString2, strOptString3 == null ? "" : strOptString3, strOptString4 == null ? "" : strOptString4, new MY3jR(bridgeContext, this), false, true, 64, null);
            }
        }
        return true;
    }

    private final PBCommonNetworkCall.VerticalId getMappedVerticalId(String vertical) {
        if (Intrinsics.areEqual(vertical, this.PAYMENTSBANK)) {
            return PBCommonNetworkCall.VerticalId.PB_CASA;
        }
        if (Intrinsics.areEqual(vertical, this.H5)) {
            return PBCommonNetworkCall.VerticalId.PB_H5;
        }
        return Intrinsics.areEqual(vertical, this.WALLET) ? PBCommonNetworkCall.VerticalId.PB_WALLET : PBCommonNetworkCall.VerticalId.PB_CASA;
    }

    public final RFQ3AA8 getBridgeContext() {
        RFQ3AA8 rfq3aa8 = this.bridgeContext;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bridgeContext");
        return null;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        event.hashCode();
        bridgeContext.hashCode();
        this.h5Event = event;
        setBridgeContext(bridgeContext);
        super.handleEvent(event, bridgeContext);
        if (isValidEvent(event, bridgeContext)) {
            return callBridge(bridgeContext);
        }
        return true;
    }

    public final void setBridgeContext(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.bridgeContext = rfq3aa8;
    }
}
