package net.one97.paytm.phoenix.plugin;

import android.net.Uri;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Kb9URZ extends net.one97.paytm.phoenix.core.AAnYcst {
    public Kb9URZ() {
        super("paytmEnableCropImage");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        JSONObject params = event.getParams();
        boolean zOptBoolean = params != null ? params.optBoolean("isEnable") : false;
        Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
        if (archServiceProviderImpl != null && (mY3jRDUI84 = archServiceProviderImpl.dUI84()) != null) {
            mY3jRDUI84.eszJ2B0a(zOptBoolean);
        }
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, "Success", false, 4, null);
        return true;
    }

    public final void yxejkub(net.one97.paytm.phoenix.manager.N1vNRFSd handler, List uriData) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(uriData, "uriData");
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixAppUtilityProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixAppUtilityProvider != null) {
            phoenixAppUtilityProvider.getCropper(handler.ivfTYNl(), handler.zDWsfFRp(), handler, uriData);
        } else {
            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PhoenixActivity", DxFIWmn.gzAprOwvGnboMqM);
            handler.yxejkub((Uri[]) uriData.toArray(new Uri[0]));
        }
    }
}
