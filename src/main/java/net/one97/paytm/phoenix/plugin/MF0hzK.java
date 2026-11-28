package net.one97.paytm.phoenix.plugin;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MF0hzK extends net.one97.paytm.phoenix.core.AAnYcst {
    public MF0hzK() {
        super("testsubscribe");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            if (Intrinsics.areEqual(event.getBridgeName(), "testsubscribe")) {
                JSONObject params = event.getParams();
                if (params == null) {
                    return false;
                }
                if (!params.has("action")) {
                    return true;
                }
                String string = params.getString("action");
                Intent intent = new Intent();
                intent.setAction(string);
                Bundle bundle = new Bundle();
                JSONObject params2 = event.getParams();
                if (params2 != null) {
                    PhoenixCommonUtils.eszJ2B0a.ivfTYNl(params2, bundle);
                }
                intent.putExtras(bundle);
                aedbszp.MY3jR.aXYSYCVY(containerActivity).zDWsfFRp(intent);
                return true;
            }
            sendError(event, Fi.AAnYcst.INVALID_PARAM, "Not valid");
        }
        return false;
    }
}
