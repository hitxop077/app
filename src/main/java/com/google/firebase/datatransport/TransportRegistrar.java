package com.google.firebase.datatransport;

import G.AAnYcst;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import hd07qwtb.JmXmcSi;
import java.util.Arrays;
import java.util.List;
import mf6yt.MY3jR;
import p338l0.GU39Hcg;
import p489q.GMtmhHQ;
import p489q.Gyx10a;
import p489q.LNd998w;
import p489q.RFQ3AA8;
import p489q.W7Cnq5;
import qszy7qz.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ JQAVH aXYSYCVY(LNd998w lNd998w) {
        JmXmcSi.osx7Pl0E((Context) lNd998w.eszJ2B0a(Context.class));
        return JmXmcSi.eLbhX59K().dUI84(MY3jR.oZ7qYn);
    }

    public static /* synthetic */ JQAVH eLbhX59K(LNd998w lNd998w) {
        JmXmcSi.osx7Pl0E((Context) lNd998w.eszJ2B0a(Context.class));
        return JmXmcSi.eLbhX59K().dUI84(MY3jR.oZ7qYn);
    }

    public static /* synthetic */ JQAVH eszJ2B0a(LNd998w lNd998w) {
        JmXmcSi.osx7Pl0E((Context) lNd998w.eszJ2B0a(Context.class));
        return JmXmcSi.eLbhX59K().dUI84(MY3jR.dUI84);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<RFQ3AA8> getComponents() {
        return Arrays.asList(RFQ3AA8.eLbhX59K(JQAVH.class).oZ7qYn(LIBRARY_NAME).aXYSYCVY(Gyx10a.qLLw0g(Context.class)).osx7Pl0E(new W7Cnq5() { // from class: G.RFQ3AA8
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return TransportRegistrar.eLbhX59K(lNd998w);
            }
        }).zDWsfFRp(), RFQ3AA8.ivfTYNl(GMtmhHQ.eszJ2B0a(G.MY3jR.class, JQAVH.class)).aXYSYCVY(Gyx10a.qLLw0g(Context.class)).osx7Pl0E(new W7Cnq5() { // from class: G.LNd998w
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return TransportRegistrar.aXYSYCVY(lNd998w);
            }
        }).zDWsfFRp(), RFQ3AA8.ivfTYNl(GMtmhHQ.eszJ2B0a(AAnYcst.class, JQAVH.class)).aXYSYCVY(Gyx10a.qLLw0g(Context.class)).osx7Pl0E(new W7Cnq5() { // from class: G.N1vNRFSd
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(p489q.LNd998w lNd998w) {
                return TransportRegistrar.eszJ2B0a(lNd998w);
            }
        }).zDWsfFRp(), GU39Hcg.aXYSYCVY(LIBRARY_NAME, "19.0.0"));
    }
}
