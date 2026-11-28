package Si;

import java.util.HashMap;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Gyx10a {
    public static final boolean eszJ2B0a = true;

    public static /* synthetic */ HashMap aXYSYCVY(H5Event h5Event, Boolean bool, Yi.O5Z56VT6.MY3jR mY3jR, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = null;
        }
        return eszJ2B0a(h5Event, bool, mY3jR);
    }

    public static final HashMap eszJ2B0a(H5Event h5Event, Boolean bool, Yi.O5Z56VT6.MY3jR mY3jR) {
        boolean zOptBoolean;
        JSONObject params;
        if (bool != null) {
            zOptBoolean = bool.booleanValue();
        } else {
            zOptBoolean = (h5Event == null || (params = h5Event.getParams()) == null) ? eszJ2B0a : params.optBoolean("showLoading", eszJ2B0a);
        }
        String strFk0tr = mY3jR != null ? mY3jR.fk0tr() : null;
        String strJNLC3lHE = mY3jR != null ? mY3jR.jNLC3lHE() : null;
        String strSgXstV = mY3jR != null ? mY3jR.sgXstV() : null;
        HashMap map = new HashMap();
        map.put("showLoading", Boolean.valueOf(zOptBoolean));
        if (strJNLC3lHE != null) {
            map.put("deeplink", strJNLC3lHE);
        }
        if (strFk0tr != null) {
            map.put("aid", strFk0tr);
        }
        if (strSgXstV != null) {
            map.put("containerUrl", strSgXstV);
        }
        return map;
    }
}
