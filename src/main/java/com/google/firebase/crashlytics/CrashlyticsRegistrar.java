package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import p183g.W7Cnq5;
import p368m.AAnYcst;
import p368m.MY3jR;
import p489q.GMtmhHQ;
import p489q.Gyx10a;
import p489q.LNd998w;
import p489q.RFQ3AA8;
import p549s.GU39Hcg;
import p698x.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public final GMtmhHQ eszJ2B0a = GMtmhHQ.eszJ2B0a(MY3jR.class, ExecutorService.class);
    public final GMtmhHQ aXYSYCVY = GMtmhHQ.eszJ2B0a(AAnYcst.class, ExecutorService.class);

    static {
        com.google.firebase.sessions.api.MY3jR.eszJ2B0a(com.google.firebase.sessions.api.AAnYcst.MY3jR.CRASHLYTICS);
    }

    public final GU39Hcg aXYSYCVY(LNd998w lNd998w) {
        XbU7b.osx7Pl0E(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        GU39Hcg gU39HcgELbhX59K = GU39Hcg.eLbhX59K((W7Cnq5) lNd998w.eszJ2B0a(W7Cnq5.class), (R.GU39Hcg) lNd998w.eszJ2B0a(R.GU39Hcg.class), lNd998w.rjljd6i(p579t.MY3jR.class), lNd998w.rjljd6i(p306k.MY3jR.class), lNd998w.rjljd6i(p460p0.MY3jR.class), (ExecutorService) lNd998w.ivfTYNl(this.eszJ2B0a), (ExecutorService) lNd998w.ivfTYNl(this.aXYSYCVY));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return gU39HcgELbhX59K;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(RFQ3AA8.eLbhX59K(GU39Hcg.class).oZ7qYn("fire-cls").aXYSYCVY(Gyx10a.qLLw0g(W7Cnq5.class)).aXYSYCVY(Gyx10a.qLLw0g(R.GU39Hcg.class)).aXYSYCVY(Gyx10a.q1ORKN(this.eszJ2B0a)).aXYSYCVY(Gyx10a.q1ORKN(this.aXYSYCVY)).aXYSYCVY(Gyx10a.eszJ2B0a(p579t.MY3jR.class)).aXYSYCVY(Gyx10a.eszJ2B0a(p306k.MY3jR.class)).aXYSYCVY(Gyx10a.eszJ2B0a(p460p0.MY3jR.class)).osx7Pl0E(new p489q.W7Cnq5() { // from class: s.XbU7b
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return this.eszJ2B0a.aXYSYCVY(lNd998w);
            }
        }).ivfTYNl().zDWsfFRp(), p338l0.GU39Hcg.aXYSYCVY("fire-cls", "19.2.0"));
    }
}
