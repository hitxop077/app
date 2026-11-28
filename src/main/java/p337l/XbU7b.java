package p337l;

import android.os.Bundle;
import exng90.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements MY3jR.InterfaceC1358MY3jR {
    public final /* synthetic */ LNd998w eszJ2B0a;

    public XbU7b(LNd998w lNd998w) {
        this.eszJ2B0a = lNd998w;
    }

    @Override // bcbyb2.QLQNwrw
    public final void eszJ2B0a(String str, String str2, Bundle bundle, long j10) {
        if (str == null || !RFQ3AA8.rjljd6i(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j10);
        bundle2.putBundle("params", bundle);
        this.eszJ2B0a.eszJ2B0a.eszJ2B0a(3, bundle2);
    }
}
