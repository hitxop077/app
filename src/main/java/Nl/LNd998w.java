package Nl;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LNd998w {
    public static volatile LNd998w eszJ2B0a;

    public static void aXYSYCVY(MY3jR mY3jR) {
        zDWsfFRp(null).eszJ2B0a(mY3jR);
    }

    public static LNd998w zDWsfFRp(Context context) {
        if (eszJ2B0a == null) {
            synchronized (LNd998w.class.getName()) {
                try {
                    if (eszJ2B0a == null) {
                        eszJ2B0a = new LNd998w();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return eszJ2B0a;
    }

    public void eLbhX59K(Context context, String str) {
        CJRCommonNetworkCall.cancelAll(context, str);
    }

    public void eszJ2B0a(MY3jR mY3jR) {
        if (mY3jR instanceof AAnYcst) {
            ((AAnYcst) mY3jR).osx7Pl0E();
        } else if (mY3jR instanceof RFQ3AA8) {
            ((RFQ3AA8) mY3jR).osx7Pl0E();
        }
    }
}
