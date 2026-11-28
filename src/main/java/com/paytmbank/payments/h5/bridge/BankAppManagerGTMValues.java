package com.paytmbank.payments.h5.bridge;

import Fi.RFQ3AA8;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\f\u001a\u00020\u000b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u00062\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/payments/h5/bridge/BankAppManagerGTMValues;", "Lnet/one97/paytm/phoenix/core/AAnYcst;", "Lcom/paytmbank/paymentsBank/pblibalias/BankPhoenixBasePlugin;", "<init>", "()V", "Lnet/one97/paytm/phoenix/api/H5Event;", "Lcom/paytmbank/paymentsBank/pblibalias/BankH5Event;", GAUtil.EVENT, "LFi/RFQ3AA8;", "Lcom/paytmbank/paymentsBank/pblibalias/BankH5BridgeContext;", "bridgeContext", "", "handleEvent", "(Lnet/one97/paytm/phoenix/api/H5Event;LFi/RFQ3AA8;)Z", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankAppManagerGTMValues extends AAnYcst {
    public BankAppManagerGTMValues() {
        super("getBankAppManagerGtmValues");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, RFQ3AA8 bridgeContext) throws JSONException {
        int length;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        int i10 = 0;
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        JSONObject params = event.getParams();
        JSONArray jSONArray = params != null ? params.getJSONArray(CJRConstants.KEY_KEYS) : null;
        JSONObject jSONObject = new JSONObject();
        if (jSONArray != null && (length = jSONArray.length() - 1) >= 0) {
            while (true) {
                Object obj = jSONArray.get(i10);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                String str = (String) obj;
                jSONObject.put(str, PaymentsBankHelper.getImplListener().getStringFromGTM(str));
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        AAnYcst.sendSuccessResult$default(this, event, jSONObject, false, 4, null);
        return true;
    }
}
