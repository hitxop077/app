package androidx.work.impl.constraints.controllers;

import kotlin.jvm.internal.Intrinsics;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends MY3jR {
    public final int aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(v1rhqhyl.RFQ3AA8 tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.aXYSYCVY = 5;
    }

    public boolean dUI84(boolean z10) {
        return !z10;
    }

    @Override // androidx.work.impl.constraints.controllers.LNd998w
    public boolean eLbhX59K(JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.zPJpxWz.oZ7qYn();
    }

    @Override // androidx.work.impl.constraints.controllers.MY3jR
    public int ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // androidx.work.impl.constraints.controllers.MY3jR
    public /* bridge */ /* synthetic */ boolean osx7Pl0E(Object obj) {
        return dUI84(((Boolean) obj).booleanValue());
    }
}
