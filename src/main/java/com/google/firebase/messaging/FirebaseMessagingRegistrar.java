package com.google.firebase.messaging;

import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging eszJ2B0a(p489q.GMtmhHQ gMtmhHQ, p489q.LNd998w lNd998w) {
        return new FirebaseMessaging((p183g.W7Cnq5) lNd998w.eszJ2B0a(p183g.W7Cnq5.class), (P.MY3jR) lNd998w.eszJ2B0a(P.MY3jR.class), lNd998w.dUI84(p338l0.HicDZW.class), lNd998w.dUI84(N.JQAVH.class), (R.GU39Hcg) lNd998w.eszJ2B0a(R.GU39Hcg.class), lNd998w.oZ7qYn(gMtmhHQ), (M.LNd998w) lNd998w.eszJ2B0a(M.LNd998w.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p489q.RFQ3AA8> getComponents() {
        final p489q.GMtmhHQ gMtmhHQEszJ2B0a = p489q.GMtmhHQ.eszJ2B0a(G.AAnYcst.class, qszy7qz.JQAVH.class);
        return Arrays.asList(p489q.RFQ3AA8.eLbhX59K(FirebaseMessaging.class).oZ7qYn(LIBRARY_NAME).aXYSYCVY(p489q.Gyx10a.qLLw0g(p183g.W7Cnq5.class)).aXYSYCVY(p489q.Gyx10a.oZ7qYn(P.MY3jR.class)).aXYSYCVY(p489q.Gyx10a.rjljd6i(p338l0.HicDZW.class)).aXYSYCVY(p489q.Gyx10a.rjljd6i(N.JQAVH.class)).aXYSYCVY(p489q.Gyx10a.qLLw0g(R.GU39Hcg.class)).aXYSYCVY(p489q.Gyx10a.zPJpxWz(gMtmhHQEszJ2B0a)).aXYSYCVY(p489q.Gyx10a.qLLw0g(M.LNd998w.class)).osx7Pl0E(new p489q.W7Cnq5() { // from class: com.google.firebase.messaging.IMpOqqn
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return FirebaseMessagingRegistrar.eszJ2B0a(gMtmhHQEszJ2B0a, lNd998w);
            }
        }).eLbhX59K().zDWsfFRp(), p338l0.GU39Hcg.aXYSYCVY(LIBRARY_NAME, "24.0.1"));
    }
}
