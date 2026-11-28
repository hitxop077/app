package G8;

import android.os.Bundle;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import com.paytmbank.paymentsBank.utils.PDCSingletonHolder;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HUwff extends net.one97.paytm.phoenix.core.AAnYcst implements IGmZk {
    public H5Event njNibPNp;

    public HUwff() {
        super("bankAddMoney");
    }

    @Override // G8.IGmZk
    public void eszJ2B0a(Bundle bundle) throws JSONException {
        H5Event h5Event;
        PDCSingletonHolder.getInstance().setH5CallBack(null);
        if (bundle != null) {
            addDataInResult("status", Integer.valueOf(bundle.getInt("status")));
        }
        H5Event h5Event2 = this.njNibPNp;
        if (h5Event2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ev");
            h5Event = null;
        } else {
            h5Event = h5Event2;
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        this.njNibPNp = event;
        JSONObject params = event.getParams();
        String string = params != null ? params.getString("amount") : null;
        JSONObject params2 = event.getParams();
        Boolean boolValueOf = params2 != null ? Boolean.valueOf(params2.optBoolean("hit_ps", false)) : null;
        JSONObject params3 = event.getParams();
        Boolean boolValueOf2 = params3 != null ? Boolean.valueOf(params3.optBoolean("hide_upi", false)) : null;
        String str = DeeplinkManager.deeplinkSchemaName() + "cash_wallet?featuretype=bank_landing&amount=" + string + "&hide_isa_fd=true&hit_ps=" + boolValueOf + "&hide_upi=" + boolValueOf2;
        PDCSingletonHolder.getInstance().setH5CallBack(this);
        PaymentsBankHelper.getImplListener().checkDeepLink(event.getActivity(), str);
        return true;
    }
}
