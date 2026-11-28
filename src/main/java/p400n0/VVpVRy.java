package p400n0;

import R.GU39Hcg;
import android.content.Context;
import com.google.firebase.remoteconfig.internal.LNd998w;
import com.google.firebase.remoteconfig.internal.N1vNRFSd;
import com.google.firebase.remoteconfig.internal.RFQ3AA8;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import p183g.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy {
    public final N1vNRFSd aXYSYCVY;
    public final Context dUI84;
    public final RFQ3AA8 eLbhX59K;
    public final Set eszJ2B0a;
    public final GU39Hcg ivfTYNl;
    public final String oZ7qYn;
    public final N1vNRFSd osx7Pl0E;
    public final LNd998w rjljd6i;
    public final W7Cnq5 zDWsfFRp;
    public final ScheduledExecutorService zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements p369m0.LNd998w {
        public final p369m0.RFQ3AA8 eszJ2B0a;

        public MY3jR(p369m0.RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }
    }

    public VVpVRy(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8, N1vNRFSd n1vNRFSd, Context context, String str, LNd998w lNd998w, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.eszJ2B0a = linkedHashSet;
        this.aXYSYCVY = new N1vNRFSd(w7Cnq5, gU39Hcg, rfq3aa8, n1vNRFSd, context, str, linkedHashSet, lNd998w, scheduledExecutorService);
        this.zDWsfFRp = w7Cnq5;
        this.eLbhX59K = rfq3aa8;
        this.ivfTYNl = gU39Hcg;
        this.osx7Pl0E = n1vNRFSd;
        this.dUI84 = context;
        this.oZ7qYn = str;
        this.rjljd6i = lNd998w;
        this.zPJpxWz = scheduledExecutorService;
    }

    public final synchronized void aXYSYCVY() {
        if (!this.eszJ2B0a.isEmpty()) {
            this.aXYSYCVY.eTQUrp();
        }
    }

    public synchronized void eLbhX59K(boolean z10) {
        this.aXYSYCVY.c1pvtY(z10);
        if (!z10) {
            aXYSYCVY();
        }
    }

    public synchronized p369m0.LNd998w eszJ2B0a(p369m0.RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a.add(rfq3aa8);
        aXYSYCVY();
        return new MY3jR(rfq3aa8);
    }
}
