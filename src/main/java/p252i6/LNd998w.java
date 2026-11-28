package p252i6;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR {
        public static /* synthetic */ boolean eszJ2B0a(LNd998w lNd998w, String str, Bundle bundle, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleDeeplink");
            }
            if ((i10 & 2) != 0) {
                bundle = null;
            }
            return lNd998w.eszJ2B0a(str, bundle);
        }
    }

    boolean eszJ2B0a(String str, Bundle bundle);

    String getStringFromGTM(String str, String str2);
}
