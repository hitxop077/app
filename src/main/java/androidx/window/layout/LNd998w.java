package androidx.window.layout;

import android.graphics.Rect;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements RFQ3AA8 {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final AAnYcst aXYSYCVY;
    public final RFQ3AA8.AAnYcst eLbhX59K;
    public final androidx.window.core.AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final MY3jR aXYSYCVY = new MY3jR(null);
        public static final AAnYcst eLbhX59K = new AAnYcst("FOLD");
        public static final AAnYcst zDWsfFRp = new AAnYcst("HINGE");
        public final String eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AAnYcst aXYSYCVY() {
                return AAnYcst.zDWsfFRp;
            }

            public final AAnYcst eszJ2B0a() {
                return AAnYcst.eLbhX59K;
            }

            public MY3jR() {
            }
        }

        public AAnYcst(String str) {
            this.eszJ2B0a = str;
        }

        public String toString() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(androidx.window.core.AAnYcst bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            if (bounds.zDWsfFRp() == 0 && bounds.eszJ2B0a() == 0) {
                throw new IllegalArgumentException("Bounds must be non zero");
            }
            if (bounds.aXYSYCVY() != 0 && bounds.eLbhX59K() != 0) {
                throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
            }
        }

        public MY3jR() {
        }
    }

    public LNd998w(androidx.window.core.AAnYcst featureBounds, AAnYcst type, RFQ3AA8.AAnYcst state) {
        Intrinsics.checkNotNullParameter(featureBounds, "featureBounds");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.eszJ2B0a = featureBounds;
        this.aXYSYCVY = type;
        this.eLbhX59K = state;
        zDWsfFRp.eszJ2B0a(featureBounds);
    }

    @Override // androidx.window.layout.RFQ3AA8
    public boolean aXYSYCVY() {
        AAnYcst aAnYcst = this.aXYSYCVY;
        AAnYcst.MY3jR mY3jR = AAnYcst.aXYSYCVY;
        if (Intrinsics.areEqual(aAnYcst, mY3jR.aXYSYCVY())) {
            return true;
        }
        return Intrinsics.areEqual(this.aXYSYCVY, mY3jR.eszJ2B0a()) && Intrinsics.areEqual(getState(), RFQ3AA8.AAnYcst.zDWsfFRp);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(LNd998w.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(getState(), lNd998w.getState());
    }

    @Override // androidx.window.layout.RFQ3AA8
    public RFQ3AA8.MY3jR eszJ2B0a() {
        return this.eszJ2B0a.zDWsfFRp() > this.eszJ2B0a.eszJ2B0a() ? RFQ3AA8.MY3jR.zDWsfFRp : RFQ3AA8.MY3jR.eLbhX59K;
    }

    @Override // androidx.window.layout.MY3jR
    public Rect getBounds() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    @Override // androidx.window.layout.RFQ3AA8
    public RFQ3AA8.AAnYcst getState() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + getState().hashCode();
    }

    public String toString() {
        return LNd998w.class.getSimpleName() + " { " + this.eszJ2B0a + ", type=" + this.aXYSYCVY + ", state=" + getState() + " }";
    }
}
