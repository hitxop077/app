package net.one97.paytm.phoenix.plugin;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String njNibPNp;

    public VVpVRy() {
        super("paytmDismissLoader");
        this.njNibPNp = VVpVRy.class.getSimpleName();
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            return yxejkub(event);
        }
        return false;
    }

    public final boolean yxejkub(H5Event event) throws JSONException {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI86;
        Intrinsics.checkNotNullParameter(event, "event");
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jRDUI86 = archServiceProviderImpl.dUI84()) != null) {
            mY3jRDUI86.wtGiK9b();
        }
        Yi.O5Z56VT6.MY3jR containerData = getContainerData();
        if (containerData != null) {
            containerData.nCkWf(true);
        }
        JSONObject params = event.getParams();
        if (params != null ? params.optBoolean("skipTimeout") : false) {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.eszJ2B0a("loader_flow", "timeout skipped, loader continued");
            addDataInResult("success", Boolean.TRUE);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
        } else {
            net.one97.paytm.phoenix.util.YcaGN ycaGN = net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a;
            String tag = this.njNibPNp;
            Intrinsics.checkNotNullExpressionValue(tag, "tag");
            ycaGN.eszJ2B0a(tag, "loader stopped");
            Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
            if (archServiceProviderImpl2 != null && (mY3jRDUI85 = archServiceProviderImpl2.dUI84()) != null) {
                mY3jRDUI85.egsKh();
            }
            Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
            if (archServiceProviderImpl3 != null && (mY3jRDUI84 = archServiceProviderImpl3.dUI84()) != null) {
                mY3jRDUI84.f4bPf();
            }
            addDataInResult("success", Boolean.TRUE);
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
        }
        return true;
    }
}
