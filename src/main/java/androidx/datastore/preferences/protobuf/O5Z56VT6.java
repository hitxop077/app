package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class O5Z56VT6 {
    public static final Gyx10a eszJ2B0a = new NUIvmoc();
    public static final Gyx10a aXYSYCVY = eLbhX59K();

    public static Gyx10a aXYSYCVY() {
        return eszJ2B0a;
    }

    public static Gyx10a eLbhX59K() {
        if (Db8eU7XV.zDWsfFRp) {
            return null;
        }
        try {
            return (Gyx10a) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Gyx10a eszJ2B0a() {
        Gyx10a gyx10a = aXYSYCVY;
        if (gyx10a != null) {
            return gyx10a;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
