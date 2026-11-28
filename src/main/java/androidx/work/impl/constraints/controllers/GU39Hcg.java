package androidx.work.impl.constraints.controllers;

import android.os.Build;
import androidx.work.LksRT6;
import kotlin.jvm.internal.Intrinsics;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends MY3jR {
    public final int aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(v1rhqhyl.W7Cnq5 tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.aXYSYCVY = 7;
    }

    @Override // androidx.work.impl.constraints.controllers.MY3jR
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public boolean osx7Pl0E(androidx.work.impl.constraints.N1vNRFSd value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return !value.eszJ2B0a() || value.aXYSYCVY();
    }

    @Override // androidx.work.impl.constraints.controllers.LNd998w
    public boolean eLbhX59K(JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        LksRT6 lksRT6Osx7Pl0E = workSpec.zPJpxWz.osx7Pl0E();
        if (lksRT6Osx7Pl0E != LksRT6.UNMETERED) {
            return Build.VERSION.SDK_INT >= 30 && lksRT6Osx7Pl0E == LksRT6.TEMPORARILY_UNMETERED;
        }
        return true;
    }

    @Override // androidx.work.impl.constraints.controllers.MY3jR
    public int ivfTYNl() {
        return this.aXYSYCVY;
    }
}
