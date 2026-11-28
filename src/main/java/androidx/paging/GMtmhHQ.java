package androidx.paging;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ {
    public H8UuVVi aXYSYCVY;
    public H8UuVVi eLbhX59K;
    public H8UuVVi eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RkdvoZ.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RkdvoZ.PREPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public GMtmhHQ() {
        H8UuVVi.RFQ3AA8.MY3jR mY3jR = H8UuVVi.RFQ3AA8.aXYSYCVY;
        this.eszJ2B0a = mY3jR.aXYSYCVY();
        this.aXYSYCVY = mY3jR.aXYSYCVY();
        this.eLbhX59K = mY3jR.aXYSYCVY();
    }

    public final void aXYSYCVY(LksRT6 states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.eszJ2B0a = states.osx7Pl0E();
        this.eLbhX59K = states.zDWsfFRp();
        this.aXYSYCVY = states.ivfTYNl();
    }

    public final void eLbhX59K(RkdvoZ type, H8UuVVi state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = MY3jR.eszJ2B0a[type.ordinal()];
        if (i10 == 1) {
            this.eszJ2B0a = state;
        } else if (i10 == 2) {
            this.eLbhX59K = state;
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.aXYSYCVY = state;
        }
    }

    public final H8UuVVi eszJ2B0a(RkdvoZ loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i10 = MY3jR.eszJ2B0a[loadType.ordinal()];
        if (i10 == 1) {
            return this.eszJ2B0a;
        }
        if (i10 == 2) {
            return this.eLbhX59K;
        }
        if (i10 == 3) {
            return this.aXYSYCVY;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final LksRT6 zDWsfFRp() {
        return new LksRT6(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
    }
}
