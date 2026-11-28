package androidx.work.impl.constraints.controllers;

import androidx.work.H8UuVVi;
import androidx.work.LksRT6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import weea2.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 extends androidx.work.impl.constraints.controllers.MY3jR {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final String zDWsfFRp;
    public final int aXYSYCVY;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    static {
        String strRjljd6i = H8UuVVi.rjljd6i("NetworkNotRoamingCtrlr");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        zDWsfFRp = strRjljd6i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(v1rhqhyl.W7Cnq5 tracker) {
        super(tracker);
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.aXYSYCVY = 7;
    }

    @Override // androidx.work.impl.constraints.controllers.MY3jR
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public boolean osx7Pl0E(androidx.work.impl.constraints.N1vNRFSd value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return (value.eszJ2B0a() && value.eLbhX59K()) ? false : true;
    }

    @Override // androidx.work.impl.constraints.controllers.LNd998w
    public boolean eLbhX59K(JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return workSpec.zPJpxWz.osx7Pl0E() == LksRT6.NOT_ROAMING;
    }

    @Override // androidx.work.impl.constraints.controllers.MY3jR
    public int ivfTYNl() {
        return this.aXYSYCVY;
    }
}
