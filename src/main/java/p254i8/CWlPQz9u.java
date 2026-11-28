package p254i8;

import com.google.gson.Gson;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CWlPQz9u {
    public static final Gson eszJ2B0a = new Gson();

    public static synchronized String eszJ2B0a(PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload) {
        if (pBHawkEyePayload == null) {
            return null;
        }
        return eszJ2B0a.toJson(pBHawkEyePayload);
    }
}
