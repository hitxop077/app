package androidx.paging;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 {
    public static final LksRT6 ivfTYNl;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public final H8UuVVi aXYSYCVY;
    public final H8UuVVi eLbhX59K;
    public final H8UuVVi eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RkdvoZ.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LksRT6 eszJ2B0a() {
            return LksRT6.ivfTYNl;
        }

        public MY3jR() {
        }
    }

    static {
        H8UuVVi.RFQ3AA8.MY3jR mY3jR = H8UuVVi.RFQ3AA8.aXYSYCVY;
        ivfTYNl = new LksRT6(mY3jR.aXYSYCVY(), mY3jR.aXYSYCVY(), mY3jR.aXYSYCVY());
    }

    public LksRT6(H8UuVVi refresh, H8UuVVi prepend, H8UuVVi append) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        this.eszJ2B0a = refresh;
        this.aXYSYCVY = prepend;
        this.eLbhX59K = append;
    }

    public static /* synthetic */ LksRT6 eLbhX59K(LksRT6 lksRT6, H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2, H8UuVVi h8UuVVi3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            h8UuVVi = lksRT6.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            h8UuVVi2 = lksRT6.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            h8UuVVi3 = lksRT6.eLbhX59K;
        }
        return lksRT6.aXYSYCVY(h8UuVVi, h8UuVVi2, h8UuVVi3);
    }

    public final LksRT6 aXYSYCVY(H8UuVVi refresh, H8UuVVi prepend, H8UuVVi append) {
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(prepend, "prepend");
        Intrinsics.checkNotNullParameter(append, "append");
        return new LksRT6(refresh, prepend, append);
    }

    public final LksRT6 dUI84(RkdvoZ loadType, H8UuVVi newState) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i10 = AAnYcst.eszJ2B0a[loadType.ordinal()];
        if (i10 == 1) {
            return eLbhX59K(this, null, null, newState, 3, null);
        }
        if (i10 == 2) {
            return eLbhX59K(this, null, newState, null, 5, null);
        }
        if (i10 == 3) {
            return eLbhX59K(this, newState, null, null, 6, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lksRT6.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lksRT6.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lksRT6.eLbhX59K);
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
    }

    public final H8UuVVi ivfTYNl() {
        return this.aXYSYCVY;
    }

    public final H8UuVVi osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "LoadStates(refresh=" + this.eszJ2B0a + ", prepend=" + this.aXYSYCVY + ", append=" + this.eLbhX59K + ')';
    }

    public final H8UuVVi zDWsfFRp() {
        return this.eLbhX59K;
    }
}
