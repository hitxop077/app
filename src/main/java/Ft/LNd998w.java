package Ft;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LNd998w {
    public static MY3jR eszJ2B0a;

    public static MY3jR eszJ2B0a(Context context, MY3jR.AAnYcst aAnYcst) {
        MY3jR mY3jR;
        synchronized (LNd998w.class) {
            if (eszJ2B0a == null && Build.VERSION.SDK_INT >= 30 && N1vNRFSd.eLbhX59K(context, aAnYcst)) {
                try {
                    eszJ2B0a = new Gt.MY3jR(1);
                } catch (Exception unused) {
                }
            }
            if (eszJ2B0a == null) {
                eszJ2B0a = new XbU7b();
            }
            mY3jR = eszJ2B0a;
        }
        return mY3jR;
    }
}
