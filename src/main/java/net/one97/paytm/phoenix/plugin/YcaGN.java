package net.one97.paytm.phoenix.plugin;

import com.paytm.network.E2EEnvelopeEncryptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class YcaGN extends net.one97.paytm.phoenix.core.AAnYcst {
    public YcaGN() {
        super("fetchAptToken");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        JSONObject params = event.getParams();
        String str = null;
        if (params != null && (strOptString = params.optString(E2EEnvelopeEncryptor.INNER_NONCE_KEY, "")) != null && !StringsKt.isBlank(strOptString)) {
            str = strOptString;
        }
        if (str == null) {
            sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "nonce parameter missing or is not valid");
            return false;
        }
        try {
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, net.one97.paytm.integrity.HicDZW.eszJ2B0a.zPJpxWz(str), false, 4, null);
            return true;
        } catch (Exception unused) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.UNKNOWN_ERROR, null, 4, null);
            return true;
        }
    }
}
