package com.paytmbank.paymentsBank.paymentsbankH5.bridge;

import Fi.RFQ3AA8;
import android.app.Activity;
import com.paytmbank.paymentsBank.paymentsbankH5.bridge.PaytmBankModuleManagerBridge;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\f\u001a\u00020\u000b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/paymentsBank/paymentsbankH5/bridge/PaytmBankModuleManagerBridge;", "Lnet/one97/paytm/phoenix/core/AAnYcst;", "Lcom/paytmbank/paymentsBank/pblibalias/BankPhoenixBasePlugin;", "<init>", "()V", "Lnet/one97/paytm/phoenix/api/H5Event;", "Lcom/paytmbank/paymentsBank/pblibalias/BankH5Event;", GAUtil.EVENT, "LFi/RFQ3AA8;", "Lcom/paytmbank/paymentsBank/pblibalias/BankH5BridgeContext;", "bridgeContext", "", "handleEvent", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;)Z", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmBankModuleManagerBridge extends AAnYcst {
    public PaytmBankModuleManagerBridge() {
        super("paytmBankCheckCoreModulesInitialised");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleEvent$lambda$0(RFQ3AA8 rfq3aa8, H5Event h5Event, boolean z10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", true);
        jSONObject.put("isBankModuleInitialised", z10);
        rfq3aa8.zDWsfFRp(h5Event, jSONObject);
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, final RFQ3AA8 bridgeContext) {
        PaytmActivity paytmActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return true;
        }
        if (event.getActivity() == null || !(event.getActivity() instanceof PaytmActivity)) {
            paytmActivity = null;
        } else {
            Activity activity = event.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
            paytmActivity = (PaytmActivity) activity;
        }
        if (paytmActivity == null) {
            return false;
        }
        PaymentsBankHelper.getImplListener().checkBankCoreModulesInitialised(paytmActivity, new Function1() { // from class: K8.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PaytmBankModuleManagerBridge.handleEvent$lambda$0(bridgeContext, event, ((Boolean) obj).booleanValue());
            }
        });
        return true;
    }
}
