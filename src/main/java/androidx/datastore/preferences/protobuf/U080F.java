package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class U080F {
    public static final Class eszJ2B0a = eLbhX59K();

    public static final VI3TfJlk aXYSYCVY(String str) {
        Class cls = eszJ2B0a;
        if (cls == null) {
            return null;
        }
        try {
            return (VI3TfJlk) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Class eLbhX59K() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static VI3TfJlk eszJ2B0a() {
        VI3TfJlk vI3TfJlkAXYSYCVY = aXYSYCVY("getEmptyRegistry");
        return vI3TfJlkAXYSYCVY != null ? vI3TfJlkAXYSYCVY : VI3TfJlk.eLbhX59K;
    }
}
