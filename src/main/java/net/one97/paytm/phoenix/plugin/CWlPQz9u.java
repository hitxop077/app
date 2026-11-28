package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import android.content.Context;
import com.paytm.network.DeviceIpUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CWlPQz9u extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public CWlPQz9u() {
        super("paytmGetCellularIps");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidUIContext(event)) {
            return false;
        }
        Activity activity = event.getActivity();
        Context applicationContext = activity != null ? activity.getApplicationContext() : null;
        if (applicationContext == null) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.UNKNOWN_ERROR, null, 4, null);
            return true;
        }
        try {
            net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, DeviceIpUtils.getCellularIps(applicationContext).toJson(), false, 4, null);
        } catch (Exception unused) {
            net.one97.paytm.phoenix.core.AAnYcst.sendError$default(this, event, Fi.AAnYcst.UNKNOWN_ERROR, null, 4, null);
        }
        return true;
    }
}
