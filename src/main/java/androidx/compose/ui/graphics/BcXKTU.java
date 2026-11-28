package androidx.compose.ui.graphics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BcXKTU {
    public static final MY3jR Companion = new MY3jR(null);
    private final long intrinsicSize;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ BcXKTU dUI84(MY3jR mY3jR, List list, long j10, long j11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
            }
            long j12 = j10;
            if ((i11 & 4) != 0) {
                j11 = fu36n3.W7Cnq5.aXYSYCVY.eszJ2B0a();
            }
            long j13 = j11;
            if ((i11 & 8) != 0) {
                i10 = RVhqXS.eszJ2B0a.eszJ2B0a();
            }
            return mY3jR.ivfTYNl(list, j12, j13, i10);
        }

        public static /* synthetic */ BcXKTU eLbhX59K(MY3jR mY3jR, List list, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = RVhqXS.eszJ2B0a.eszJ2B0a();
            }
            return mY3jR.eszJ2B0a(list, f10, f11, i10);
        }

        public static /* synthetic */ BcXKTU jAM6dcNA(MY3jR mY3jR, Pair[] pairArr, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = RVhqXS.eszJ2B0a.eszJ2B0a();
            }
            return mY3jR.mTWLV(pairArr, f10, f11, i10);
        }

        public static /* synthetic */ BcXKTU qLLw0g(MY3jR mY3jR, Pair[] pairArr, long j10, float f10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
            }
            long j11 = j10;
            if ((i11 & 4) != 0) {
                f10 = Float.POSITIVE_INFINITY;
            }
            float f11 = f10;
            if ((i11 & 8) != 0) {
                i10 = RVhqXS.eszJ2B0a.eszJ2B0a();
            }
            return mY3jR.rjljd6i(pairArr, j11, f11, i10);
        }

        public static /* synthetic */ BcXKTU rJCQt16(MY3jR mY3jR, List list, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = RVhqXS.eszJ2B0a.eszJ2B0a();
            }
            return mY3jR.yxejkub(list, f10, f11, i10);
        }

        public static /* synthetic */ BcXKTU uYRSwDm(MY3jR mY3jR, List list, long j10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j10 = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
            }
            return mY3jR.q1ORKN(list, j10);
        }

        public static /* synthetic */ BcXKTU zDWsfFRp(MY3jR mY3jR, Pair[] pairArr, float f10, float f11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f10 = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f11 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = RVhqXS.eszJ2B0a.eszJ2B0a();
            }
            return mY3jR.aXYSYCVY(pairArr, f10, f11, i10);
        }

        public static /* synthetic */ BcXKTU zPJpxWz(MY3jR mY3jR, List list, long j10, float f10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY();
            }
            long j11 = j10;
            if ((i11 & 4) != 0) {
                f10 = Float.POSITIVE_INFINITY;
            }
            float f11 = f10;
            if ((i11 & 8) != 0) {
                i10 = RVhqXS.eszJ2B0a.eszJ2B0a();
            }
            return mY3jR.oZ7qYn(list, j11, f11, i10);
        }

        public final BcXKTU aXYSYCVY(Pair[] pairArr, float f10, float f11, int i10) {
            return osx7Pl0E((Pair[]) Arrays.copyOf(pairArr, pairArr.length), fu36n3.GU39Hcg.eszJ2B0a(f10, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(f11, 0.0f), i10);
        }

        public final BcXKTU eszJ2B0a(List list, float f10, float f11, int i10) {
            return ivfTYNl(list, fu36n3.GU39Hcg.eszJ2B0a(f10, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(f11, 0.0f), i10);
        }

        public final BcXKTU ivfTYNl(List list, long j10, long j11, int i10) {
            return new SUkpKn2(list, null, j10, j11, i10, null);
        }

        public final BcXKTU mTWLV(Pair[] pairArr, float f10, float f11, int i10) {
            return osx7Pl0E((Pair[]) Arrays.copyOf(pairArr, pairArr.length), fu36n3.GU39Hcg.eszJ2B0a(0.0f, f10), fu36n3.GU39Hcg.eszJ2B0a(0.0f, f11), i10);
        }

        public final BcXKTU oZ7qYn(List list, long j10, float f10, int i10) {
            return new IWl30kg(list, null, j10, f10, i10, null);
        }

        public final BcXKTU osx7Pl0E(Pair[] pairArr, long j10, long j11, int i10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair pair : pairArr) {
                arrayList.add(ANa7XE.rjljd6i(((ANa7XE) pair.getSecond()).sMxPLer()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair pair2 : pairArr) {
                arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
            }
            return new SUkpKn2(arrayList, arrayList2, j10, j11, i10, null);
        }

        public final BcXKTU q1ORKN(List list, long j10) {
            return new Kzoay5(j10, list, null, null);
        }

        public final BcXKTU rjljd6i(Pair[] pairArr, long j10, float f10, int i10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair pair : pairArr) {
                arrayList.add(ANa7XE.rjljd6i(((ANa7XE) pair.getSecond()).sMxPLer()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair pair2 : pairArr) {
                arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
            }
            return new IWl30kg(arrayList, arrayList2, j10, f10, i10, null);
        }

        public final BcXKTU uTIfLNK0(Pair[] pairArr, long j10) {
            ArrayList arrayList = new ArrayList(pairArr.length);
            for (Pair pair : pairArr) {
                arrayList.add(ANa7XE.rjljd6i(((ANa7XE) pair.getSecond()).sMxPLer()));
            }
            ArrayList arrayList2 = new ArrayList(pairArr.length);
            for (Pair pair2 : pairArr) {
                arrayList2.add(Float.valueOf(((Number) pair2.getFirst()).floatValue()));
            }
            return new Kzoay5(j10, arrayList, arrayList2, null);
        }

        public final BcXKTU yxejkub(List list, float f10, float f11, int i10) {
            return ivfTYNl(list, fu36n3.GU39Hcg.eszJ2B0a(0.0f, f10), fu36n3.GU39Hcg.eszJ2B0a(0.0f, f11), i10);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ BcXKTU(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public abstract void mo201applyToPq9zytI(long j10, PEHS84h pEHS84h, float f10);

    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public long mo202getIntrinsicSizeNHjbRc() {
        return this.intrinsicSize;
    }

    public BcXKTU() {
        this.intrinsicSize = fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
    }
}
