package G8;

import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IDClkQ0 extends net.one97.paytm.phoenix.core.AAnYcst {
    public IDClkQ0() {
        super("getGtmValues");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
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
                jSONObject.put(str, PaymentsBankHelper.getImplListener().getOCLStringFromGTM(str));
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, jSONObject, false, 4, null);
        return true;
    }
}
