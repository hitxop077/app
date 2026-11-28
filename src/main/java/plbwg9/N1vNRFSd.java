package plbwg9;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements RFQ3AA8 {
    @Override // plbwg9.RFQ3AA8
    public AAnYcst eszJ2B0a(Context context, AAnYcst.MY3jR mY3jR) {
        boolean z10 = fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        return z10 ? new LNd998w(context, mY3jR) : new SFMiYa();
    }
}
