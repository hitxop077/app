package Cf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: Cf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0019MY3jR {
        public static /* synthetic */ String eszJ2B0a(MY3jR mY3jR, String str, String str2, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getString");
            }
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            return mY3jR.getString(str, str2);
        }
    }

    String getString(String str, String str2);

    void putString(String str, String str2);
}
