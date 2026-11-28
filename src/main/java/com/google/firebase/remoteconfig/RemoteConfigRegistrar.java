package com.google.firebase.remoteconfig;

import R.GU39Hcg;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import p183g.W7Cnq5;
import p245i.MY3jR;
import p368m.AAnYcst;
import p369m0.JmXmcSi;
import p489q.GMtmhHQ;
import p489q.Gyx10a;
import p489q.LNd998w;
import p489q.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    public static /* synthetic */ JmXmcSi eszJ2B0a(GMtmhHQ gMtmhHQ, LNd998w lNd998w) {
        return new JmXmcSi((Context) lNd998w.eszJ2B0a(Context.class), (ScheduledExecutorService) lNd998w.ivfTYNl(gMtmhHQ), (W7Cnq5) lNd998w.eszJ2B0a(W7Cnq5.class), (GU39Hcg) lNd998w.eszJ2B0a(GU39Hcg.class), ((MY3jR) lNd998w.eszJ2B0a(MY3jR.class)).aXYSYCVY("frc"), lNd998w.dUI84(p306k.MY3jR.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<RFQ3AA8> getComponents() {
        final GMtmhHQ gMtmhHQEszJ2B0a = GMtmhHQ.eszJ2B0a(AAnYcst.class, ScheduledExecutorService.class);
        return Arrays.asList(RFQ3AA8.zDWsfFRp(JmXmcSi.class, p460p0.MY3jR.class).oZ7qYn(LIBRARY_NAME).aXYSYCVY(Gyx10a.qLLw0g(Context.class)).aXYSYCVY(Gyx10a.q1ORKN(gMtmhHQEszJ2B0a)).aXYSYCVY(Gyx10a.qLLw0g(W7Cnq5.class)).aXYSYCVY(Gyx10a.qLLw0g(GU39Hcg.class)).aXYSYCVY(Gyx10a.qLLw0g(MY3jR.class)).aXYSYCVY(Gyx10a.rjljd6i(p306k.MY3jR.class)).osx7Pl0E(new p489q.W7Cnq5() { // from class: m0.Jg4Z0Io9
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return RemoteConfigRegistrar.eszJ2B0a(gMtmhHQEszJ2B0a, lNd998w);
            }
        }).ivfTYNl().zDWsfFRp(), p338l0.GU39Hcg.aXYSYCVY(LIBRARY_NAME, "22.0.0"));
    }
}
