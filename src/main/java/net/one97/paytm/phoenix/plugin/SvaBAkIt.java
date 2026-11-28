package net.one97.paytm.phoenix.plugin;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixChooseEmiProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SvaBAkIt extends net.one97.paytm.phoenix.core.AAnYcst {
    public SvaBAkIt() {
        super("paytmChooseEMIPlan");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Pi.MY3jR archServiceProviderImpl;
        Oi.MY3jR mY3jRQ1ORKN;
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (Intrinsics.areEqual(event.getMsgType(), "unsubscribe") || (archServiceProviderImpl = getArchServiceProviderImpl()) == null || (mY3jRQ1ORKN = archServiceProviderImpl.q1ORKN()) == null || (containerActivity = mY3jRQ1ORKN.getContainerActivity()) == null) {
            return false;
        }
        Fi.AAnYcst aAnYcst = Fi.AAnYcst.FORBIDDEN;
        if (checkIfAlreadySubscribed(event, "Bridge already subscribed. Please unSubscribe to use it again.", aAnYcst.ordinal())) {
            return false;
        }
        JSONObject params = event.getParams();
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixChooseEmiProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixChooseEmiProvider phoenixChooseEmiProvider = (PhoenixChooseEmiProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixChooseEmiProvider == null) {
            sendError(event, aAnYcst, "No implementation for 'DeferredCheckoutProvider'");
            yxejkub(containerActivity);
            return false;
        }
        Object objOpt = params != null ? params.opt("step") : null;
        if (!(objOpt instanceof String)) {
            sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter : step", ""));
            yxejkub(containerActivity);
            return false;
        }
        String str = (String) objOpt;
        switch (str) {
            case "idle":
                PhoenixCommonUtils.eszJ2B0a.cNOKsX(true);
            case "validate_EMI_plan_completed":
                Object objOpt2 = params.opt(ScanNPayPaymentsConstants.BODY);
                JSONObject jSONObjectOptJSONObject = params.optJSONObject(AddMoneyConstants.THIRD_PARTY_ERROR);
                JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("requestBody");
                if (jSONObjectOptJSONObject != null) {
                    phoenixChooseEmiProvider.validateEmiTenuresCompleted(null, jSONObjectOptJSONObject, jSONObjectOptJSONObject2);
                } else {
                    if (objOpt2 == null || !(objOpt2 instanceof JSONObject)) {
                        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :cart", "validate_EMI_plan_completed"));
                        yxejkub(containerActivity);
                        return false;
                    }
                    Object objOpt3 = ((JSONObject) objOpt2).opt("cart");
                    if (objOpt3 == null || !(objOpt3 instanceof JSONObject)) {
                        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :cart", "validate_EMI_plan_completed"));
                        yxejkub(containerActivity);
                        return false;
                    }
                    if (jSONObjectOptJSONObject2 == null) {
                        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :requestBody", "validate_EMI_plan_completed"));
                        yxejkub(containerActivity);
                        return false;
                    }
                    phoenixChooseEmiProvider.validateEmiTenuresCompleted((JSONObject) objOpt3, jSONObjectOptJSONObject, jSONObjectOptJSONObject2);
                }
            case "get_banks_completed":
                Object objOpt4 = params.opt(ScanNPayPaymentsConstants.BODY);
                Object objOpt5 = params.opt(AddMoneyConstants.THIRD_PARTY_ERROR);
                if (objOpt4 != null && !(objOpt4 instanceof JSONObject)) {
                    sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :body", "get_banks_completed"));
                    yxejkub(containerActivity);
                    return false;
                }
                if (objOpt5 != null && !(objOpt5 instanceof JSONObject)) {
                    sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :error", "get_banks_completed"));
                    yxejkub(containerActivity);
                    return false;
                }
                if (objOpt4 != null && (objOpt4 instanceof JSONObject)) {
                    phoenixChooseEmiProvider.bankEMI((JSONObject) objOpt4, null);
                } else {
                    if (objOpt5 == null || !(objOpt5 instanceof JSONObject)) {
                        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :body", "get_banks_completed"));
                        yxejkub(containerActivity);
                        return false;
                    }
                    phoenixChooseEmiProvider.bankEMI(null, (JSONObject) objOpt5);
                }
            case "fetch_EMI_tenures_completed":
                Object objOpt6 = params.opt(ScanNPayPaymentsConstants.BODY);
                Object objOpt7 = params.opt(AddMoneyConstants.THIRD_PARTY_ERROR);
                if (objOpt7 != null && (objOpt7 instanceof JSONObject)) {
                    phoenixChooseEmiProvider.fetchEmiTenuresCompleted(null, (JSONObject) objOpt7);
                } else {
                    if (objOpt6 == null || !(objOpt6 instanceof JSONObject)) {
                        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :cart", "fetch_EMI_tenures_completed"));
                        yxejkub(containerActivity);
                        return false;
                    }
                    Object objOpt8 = ((JSONObject) objOpt6).opt("cart");
                    if (objOpt8 == null || !(objOpt8 instanceof JSONObject)) {
                        sendResultforActiveSubscribedBridges(event, errorObject("Not a valid value for parameter :cart", "fetch_EMI_tenures_completed"));
                        yxejkub(containerActivity);
                        return false;
                    }
                    phoenixChooseEmiProvider.fetchEmiTenuresCompleted((JSONObject) objOpt8, null);
                }
            default:
                if (str.equals("idle")) {
                    PhoenixCommonUtils.eszJ2B0a.cNOKsX(true);
                }
                return true;
        }
    }

    public final void yxejkub(Context context) {
        PhoenixManager.unRegisterAlwaysActiveReceiver("paytmChooseEMIPlan", context);
    }
}
