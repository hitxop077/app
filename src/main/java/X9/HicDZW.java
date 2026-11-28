package X9;

import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class HicDZW {
    public static Object aXYSYCVY(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object eLbhX59K(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static void eszJ2B0a(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    public static Object zDWsfFRp(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (!str.contains(SDKConstants.Amount_KEY)) {
            throw new IllegalArgumentException("errorMessageTemplate has no format specifiers");
        }
        if (str.indexOf(SDKConstants.Amount_KEY) != str.lastIndexOf(SDKConstants.Amount_KEY)) {
            throw new IllegalArgumentException("errorMessageTemplate has more than one format specifier");
        }
        if (obj2 instanceof Class) {
            obj2 = ((Class) obj2).getCanonicalName();
        }
        throw new NullPointerException(str.replace(SDKConstants.Amount_KEY, String.valueOf(obj2)));
    }

    public static Object ivfTYNl(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(YiyAhAFssd.FUDk);
    }
}
