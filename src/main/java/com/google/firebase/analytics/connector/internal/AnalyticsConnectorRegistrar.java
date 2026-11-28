package com.google.firebase.analytics.connector.internal;

import M.LNd998w;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p183g.W7Cnq5;
import p306k.AAnYcst;
import p306k.MY3jR;
import p338l0.GU39Hcg;
import p489q.Gyx10a;
import p489q.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<RFQ3AA8> getComponents() {
        return Arrays.asList(RFQ3AA8.eLbhX59K(MY3jR.class).aXYSYCVY(Gyx10a.qLLw0g(W7Cnq5.class)).aXYSYCVY(Gyx10a.qLLw0g(Context.class)).aXYSYCVY(Gyx10a.qLLw0g(LNd998w.class)).osx7Pl0E(new p489q.W7Cnq5() { // from class: l.MY3jR
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return AAnYcst.oZ7qYn((W7Cnq5) lNd998w.eszJ2B0a(W7Cnq5.class), (Context) lNd998w.eszJ2B0a(Context.class), (LNd998w) lNd998w.eszJ2B0a(LNd998w.class));
            }
        }).ivfTYNl().zDWsfFRp(), GU39Hcg.aXYSYCVY("fire-analytics", "22.1.0"));
    }
}
