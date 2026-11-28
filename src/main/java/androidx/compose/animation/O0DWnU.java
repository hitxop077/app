package androidx.compose.animation;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.graphics.FjpcyPCD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface O0DWnU extends androidx.compose.ui.layout.RNKsLmd {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        FjpcyPCD eszJ2B0a(RFQ3AA8 rfq3aa8, fu36n3.HicDZW hicDZW, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final FjjWA4N aXYSYCVY = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        public final Object eszJ2B0a;

        public RFQ3AA8(Object obj) {
            this.eszJ2B0a = obj;
        }

        public final UvR31Td aXYSYCVY() {
            return (UvR31Td) this.aXYSYCVY.getValue();
        }

        public final Object eLbhX59K() {
            return this.eszJ2B0a;
        }

        public final FjpcyPCD eszJ2B0a() {
            return zDWsfFRp().ivfTYNl();
        }

        public final RFQ3AA8 ivfTYNl() {
            UvR31Td uvR31TdRjljd6i = zDWsfFRp().rjljd6i();
            if (uvR31TdRjljd6i != null) {
                return uvR31TdRjljd6i.rJCQt16();
            }
            return null;
        }

        public final void osx7Pl0E(UvR31Td uvR31Td) {
            this.aXYSYCVY.setValue(uvR31Td);
        }

        public final UvR31Td zDWsfFRp() {
            UvR31Td uvR31TdAXYSYCVY = aXYSYCVY();
            if (uvR31TdAXYSYCVY != null) {
                return uvR31TdAXYSYCVY;
            }
            throw new IllegalArgumentException("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not bee initialized.");
        }
    }

    static /* synthetic */ androidx.compose.ui.JQAVH jAM6dcNA(O0DWnU o0DWnU, androidx.compose.ui.JQAVH jqavh, RFQ3AA8 rfq3aa8, JQAVH jqavh2, U080F u080f, AAnYcst aAnYcst, boolean z10, float f10, MY3jR mY3jR, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedElement");
        }
        if ((i10 & 4) != 0) {
            u080f = CWlPQz9u.ivfTYNl;
        }
        U080F u080f2 = u080f;
        if ((i10 & 8) != 0) {
            aAnYcst = AAnYcst.eszJ2B0a.eszJ2B0a();
        }
        return o0DWnU.bsO5Vo(jqavh, rfq3aa8, jqavh2, u080f2, aAnYcst, (i10 & 16) != 0 ? true : z10, (i10 & 32) != 0 ? 0.0f : f10, (i10 & 64) != 0 ? CWlPQz9u.eLbhX59K : mY3jR);
    }

    androidx.compose.ui.JQAVH bsO5Vo(androidx.compose.ui.JQAVH jqavh, RFQ3AA8 rfq3aa8, JQAVH jqavh2, U080F u080f, AAnYcst aAnYcst, boolean z10, float f10, MY3jR mY3jR);

    boolean osx7Pl0E();

    RFQ3AA8 oyaOvpOs(Object obj, androidx.compose.runtime.SFMiYa sFMiYa, int i10);

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

        long eszJ2B0a(long j10, long j11);

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR {
            public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
            public static final AAnYcst aXYSYCVY = C0313MY3jR.aXYSYCVY;
            public static final AAnYcst eLbhX59K = C0312AAnYcst.aXYSYCVY;

            public final AAnYcst eszJ2B0a() {
                return eLbhX59K;
            }

            /* JADX INFO: renamed from: androidx.compose.animation.O0DWnU$AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0312AAnYcst implements AAnYcst {
                public static final C0312AAnYcst aXYSYCVY = new C0312AAnYcst();

                @Override // androidx.compose.animation.O0DWnU.AAnYcst
                public final long eszJ2B0a(long j10, long j11) {
                    return j10;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.animation.O0DWnU$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0313MY3jR implements AAnYcst {
                public static final C0313MY3jR aXYSYCVY = new C0313MY3jR();

                @Override // androidx.compose.animation.O0DWnU.AAnYcst
                public final long eszJ2B0a(long j10, long j11) {
                    return j11;
                }
            }
        }
    }
}
