package com.google.firebase.perf;

import R.GU39Hcg;
import Y.AAnYcst;
import Y.N1vNRFSd;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import p034b0.MY3jR;
import p183g.Gyx10a;
import p183g.W7Cnq5;
import p369m0.JmXmcSi;
import p489q.GMtmhHQ;
import p489q.LNd998w;
import p489q.RFQ3AA8;
import qszy7qz.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String EARLY_LIBRARY_NAME = "fire-perf-early";
    private static final String LIBRARY_NAME = "fire-perf";

    public static /* synthetic */ AAnYcst aXYSYCVY(GMtmhHQ gMtmhHQ, LNd998w lNd998w) {
        return new AAnYcst((W7Cnq5) lNd998w.eszJ2B0a(W7Cnq5.class), (Gyx10a) lNd998w.dUI84(Gyx10a.class).get(), (Executor) lNd998w.ivfTYNl(gMtmhHQ));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static N1vNRFSd providesFirebasePerformance(LNd998w lNd998w) {
        lNd998w.eszJ2B0a(AAnYcst.class);
        return MY3jR.aXYSYCVY().aXYSYCVY(new p064c0.MY3jR((W7Cnq5) lNd998w.eszJ2B0a(W7Cnq5.class), (GU39Hcg) lNd998w.eszJ2B0a(GU39Hcg.class), lNd998w.dUI84(JmXmcSi.class), lNd998w.dUI84(JQAVH.class))).eszJ2B0a().eszJ2B0a();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<RFQ3AA8> getComponents() {
        final GMtmhHQ gMtmhHQEszJ2B0a = GMtmhHQ.eszJ2B0a(p368m.LNd998w.class, Executor.class);
        return Arrays.asList(RFQ3AA8.eLbhX59K(N1vNRFSd.class).oZ7qYn(LIBRARY_NAME).aXYSYCVY(p489q.Gyx10a.qLLw0g(W7Cnq5.class)).aXYSYCVY(p489q.Gyx10a.uTIfLNK0(JmXmcSi.class)).aXYSYCVY(p489q.Gyx10a.qLLw0g(GU39Hcg.class)).aXYSYCVY(p489q.Gyx10a.uTIfLNK0(JQAVH.class)).aXYSYCVY(p489q.Gyx10a.qLLw0g(AAnYcst.class)).osx7Pl0E(new p489q.W7Cnq5() { // from class: Y.RFQ3AA8
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebasePerfRegistrar.providesFirebasePerformance(lNd998w);
            }
        }).zDWsfFRp(), RFQ3AA8.eLbhX59K(AAnYcst.class).oZ7qYn(EARLY_LIBRARY_NAME).aXYSYCVY(p489q.Gyx10a.qLLw0g(W7Cnq5.class)).aXYSYCVY(p489q.Gyx10a.rjljd6i(Gyx10a.class)).aXYSYCVY(p489q.Gyx10a.q1ORKN(gMtmhHQEszJ2B0a)).ivfTYNl().osx7Pl0E(new p489q.W7Cnq5() { // from class: Y.LNd998w
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebasePerfRegistrar.aXYSYCVY(gMtmhHQEszJ2B0a, lNd998w);
            }
        }).zDWsfFRp(), p338l0.GU39Hcg.aXYSYCVY(LIBRARY_NAME, "21.0.1"));
    }
}
