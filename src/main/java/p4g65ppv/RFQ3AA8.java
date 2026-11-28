package p4g65ppv;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static ArrayList aXYSYCVY(Bundle bundle, String str, Class cls) {
            return bundle.getParcelableArrayList(str, cls);
        }

        public static Object eszJ2B0a(Bundle bundle, String str, Class cls) {
            return bundle.getParcelable(str, cls);
        }
    }

    public static ArrayList aXYSYCVY(Bundle bundle, String str, Class cls) {
        return Build.VERSION.SDK_INT >= 34 ? MY3jR.aXYSYCVY(bundle, str, cls) : bundle.getParcelableArrayList(str);
    }

    public static Object eszJ2B0a(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return MY3jR.eszJ2B0a(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }
}
