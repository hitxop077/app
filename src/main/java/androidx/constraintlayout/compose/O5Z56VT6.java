package androidx.constraintlayout.compose;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface O5Z56VT6 {
    public static final AAnYcst eszJ2B0a = AAnYcst.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final /* synthetic */ AAnYcst eszJ2B0a = new AAnYcst();

        /* JADX INFO: renamed from: androidx.constraintlayout.compose.O5Z56VT6$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0568AAnYcst extends Lambda implements Function1 {
            public static final C0568AAnYcst INSTANCE = new C0568AAnYcst();

            public C0568AAnYcst() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final vdb0zgj.AAnYcst invoke(H8UuVVi it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                vdb0zgj.AAnYcst aAnYcstELbhX59K = vdb0zgj.AAnYcst.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(aAnYcstELbhX59K, "Parent()");
                return aAnYcstELbhX59K;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function1 {
            final /* synthetic */ float $dp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(float f10) {
                super(1);
                this.$dp = f10;
            }

            @Override // kotlin.jvm.functions.Function1
            public final vdb0zgj.AAnYcst invoke(H8UuVVi state) {
                Intrinsics.checkNotNullParameter(state, "state");
                vdb0zgj.AAnYcst aAnYcstEszJ2B0a = vdb0zgj.AAnYcst.eszJ2B0a(state.zDWsfFRp(fxz8mb.GU39Hcg.oZ7qYn(this.$dp)));
                Intrinsics.checkNotNullExpressionValue(aAnYcstEszJ2B0a, "Fixed(state.convertDimension(dp))");
                return aAnYcstEszJ2B0a;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final vdb0zgj.AAnYcst invoke(H8UuVVi it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                vdb0zgj.AAnYcst aAnYcstZDWsfFRp = vdb0zgj.AAnYcst.zDWsfFRp(vdb0zgj.AAnYcst.qLLw0g);
                Intrinsics.checkNotNullExpressionValue(aAnYcstZDWsfFRp, "Suggested(SPREAD_DIMENSION)");
                return aAnYcstZDWsfFRp;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends Lambda implements Function1 {
            public static final N1vNRFSd INSTANCE = new N1vNRFSd();

            public N1vNRFSd() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final vdb0zgj.AAnYcst invoke(H8UuVVi it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                vdb0zgj.AAnYcst aAnYcstAXYSYCVY = vdb0zgj.AAnYcst.aXYSYCVY(vdb0zgj.AAnYcst.zPJpxWz);
                Intrinsics.checkNotNullExpressionValue(aAnYcstAXYSYCVY, "Fixed(WRAP_DIMENSION)");
                return aAnYcstAXYSYCVY;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function1 {
            public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

            public RFQ3AA8() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final vdb0zgj.AAnYcst invoke(H8UuVVi it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                vdb0zgj.AAnYcst aAnYcstZDWsfFRp = vdb0zgj.AAnYcst.zDWsfFRp(vdb0zgj.AAnYcst.zPJpxWz);
                Intrinsics.checkNotNullExpressionValue(aAnYcstZDWsfFRp, "Suggested(WRAP_DIMENSION)");
                return aAnYcstZDWsfFRp;
            }
        }

        public final O5Z56VT6 aXYSYCVY() {
            return new AXWzg4r(C0568AAnYcst.INSTANCE);
        }

        public final MY3jR eLbhX59K() {
            return new AXWzg4r(RFQ3AA8.INSTANCE);
        }

        public final MY3jR eszJ2B0a() {
            return new AXWzg4r(MY3jR.INSTANCE);
        }

        public final O5Z56VT6 ivfTYNl(float f10) {
            return new AXWzg4r(new LNd998w(f10));
        }

        public final O5Z56VT6 zDWsfFRp() {
            return new AXWzg4r(N1vNRFSd.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR extends O5Z56VT6 {
    }
}
