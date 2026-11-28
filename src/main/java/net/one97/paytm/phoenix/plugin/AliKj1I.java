package net.one97.paytm.phoenix.plugin;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AliKj1I extends net.one97.paytm.phoenix.core.AAnYcst {
    public AliKj1I() {
        super("paytmInvokeSMSSDK");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        String strFk0tr;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return true;
        }
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (Intrinsics.areEqual((archServiceProviderImpl == null || (mY3jRDUI84 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI84.q1ORKN()) == null || (strFk0tr = mY3jRQ1ORKN.fk0tr()) == null) ? null : Boolean.valueOf(PaytmPhoenixCommonUtil.eszJ2B0a.aXYSYCVY(strFk0tr, "whitelisted_aids_sms")), Boolean.FALSE)) {
            PaytmPhoenixCommonUtil.eszJ2B0a.sMxPLer(event, Fi.AAnYcst.FORBIDDEN, "forbidden!", bridgeContext);
            return false;
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity == null) {
            return true;
        }
        net.one97.paytm.phoenix.bridgeHandlers.smsSDK.AAnYcst.eszJ2B0a.eszJ2B0a(event, bridgeContext, containerActivity);
        return true;
    }
}
