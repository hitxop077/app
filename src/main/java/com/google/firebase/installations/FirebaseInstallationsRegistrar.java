package com.google.firebase.installations;

import N.HicDZW;
import R.GU39Hcg;
import R.W7Cnq5;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p368m.AAnYcst;
import p368m.MY3jR;
import p489q.GMtmhHQ;
import p489q.Gyx10a;
import p489q.LNd998w;
import p489q.RFQ3AA8;
import p519r.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ GU39Hcg eszJ2B0a(LNd998w lNd998w) {
        return new W7Cnq5((p183g.W7Cnq5) lNd998w.eszJ2B0a(p183g.W7Cnq5.class), lNd998w.dUI84(HicDZW.class), (ExecutorService) lNd998w.ivfTYNl(GMtmhHQ.eszJ2B0a(MY3jR.class, ExecutorService.class)), RkdvoZ.aXYSYCVY((Executor) lNd998w.ivfTYNl(GMtmhHQ.eszJ2B0a(AAnYcst.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<RFQ3AA8> getComponents() {
        return Arrays.asList(RFQ3AA8.eLbhX59K(GU39Hcg.class).oZ7qYn(LIBRARY_NAME).aXYSYCVY(Gyx10a.qLLw0g(p183g.W7Cnq5.class)).aXYSYCVY(Gyx10a.rjljd6i(HicDZW.class)).aXYSYCVY(Gyx10a.q1ORKN(GMtmhHQ.eszJ2B0a(MY3jR.class, ExecutorService.class))).aXYSYCVY(Gyx10a.q1ORKN(GMtmhHQ.eszJ2B0a(AAnYcst.class, Executor.class))).osx7Pl0E(new p489q.W7Cnq5() { // from class: R.JQAVH
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebaseInstallationsRegistrar.eszJ2B0a(lNd998w);
            }
        }).zDWsfFRp(), N.GU39Hcg.eszJ2B0a(), p338l0.GU39Hcg.aXYSYCVY(LIBRARY_NAME, "18.0.0"));
    }
}
