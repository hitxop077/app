package com.google.firebase.abt.component;

import android.content.Context;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import p245i.MY3jR;
import p338l0.GU39Hcg;
import p489q.Gyx10a;
import p489q.LNd998w;
import p489q.RFQ3AA8;
import p489q.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    public static /* synthetic */ MY3jR eszJ2B0a(LNd998w lNd998w) {
        return new MY3jR((Context) lNd998w.eszJ2B0a(Context.class), lNd998w.dUI84(p306k.MY3jR.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<RFQ3AA8> getComponents() {
        return Arrays.asList(RFQ3AA8.eLbhX59K(MY3jR.class).oZ7qYn(LIBRARY_NAME).aXYSYCVY(Gyx10a.qLLw0g(Context.class)).aXYSYCVY(Gyx10a.rjljd6i(p306k.MY3jR.class)).osx7Pl0E(new W7Cnq5() { // from class: i.AAnYcst
            @Override // p489q.W7Cnq5
            public final Object eszJ2B0a(LNd998w lNd998w) {
                return AbtRegistrar.eszJ2B0a(lNd998w);
            }
        }).zDWsfFRp(), GU39Hcg.aXYSYCVY(LIBRARY_NAME, "21.1.1"));
    }
}
