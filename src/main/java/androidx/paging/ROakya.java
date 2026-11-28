package androidx.paging;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ROakya {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ROakya {
        public AAnYcst(int i10, int i11, int i12, int i13) {
            super(i10, i11, i12, i13, null);
        }

        public String toString() {
            return StringsKt.trimMargin$default("ViewportHint.Initial(\n            |    presentedItemsBefore=" + zDWsfFRp() + ",\n            |    presentedItemsAfter=" + eLbhX59K() + ",\n            |    originalPageOffsetFirst=" + eszJ2B0a() + ",\n            |    originalPageOffsetLast=" + aXYSYCVY() + ",\n            |)", null, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ROakya {
        public final int ivfTYNl;
        public final int osx7Pl0E;

        public MY3jR(int i10, int i11, int i12, int i13, int i14, int i15) {
            super(i12, i13, i14, i15, null);
            this.ivfTYNl = i10;
            this.osx7Pl0E = i11;
        }

        public final int dUI84() {
            return this.ivfTYNl;
        }

        @Override // androidx.paging.ROakya
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.ivfTYNl == mY3jR.ivfTYNl && this.osx7Pl0E == mY3jR.osx7Pl0E && zDWsfFRp() == mY3jR.zDWsfFRp() && eLbhX59K() == mY3jR.eLbhX59K() && eszJ2B0a() == mY3jR.eszJ2B0a() && aXYSYCVY() == mY3jR.aXYSYCVY();
        }

        @Override // androidx.paging.ROakya
        public int hashCode() {
            return super.hashCode() + Integer.hashCode(this.ivfTYNl) + Integer.hashCode(this.osx7Pl0E);
        }

        public final int osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public String toString() {
            return StringsKt.trimMargin$default("ViewportHint.Access(\n            |    pageOffset=" + this.ivfTYNl + ",\n            |    indexInPage=" + this.osx7Pl0E + ",\n            |    presentedItemsBefore=" + zDWsfFRp() + ",\n            |    presentedItemsAfter=" + eLbhX59K() + ",\n            |    originalPageOffsetFirst=" + eszJ2B0a() + ",\n            |    originalPageOffsetLast=" + aXYSYCVY() + ",\n            |)", null, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RkdvoZ.values().length];
            try {
                iArr[RkdvoZ.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RkdvoZ.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RkdvoZ.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public /* synthetic */ ROakya(int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12, i13);
    }

    public final int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ROakya)) {
            return false;
        }
        ROakya rOakya = (ROakya) obj;
        return this.eszJ2B0a == rOakya.eszJ2B0a && this.aXYSYCVY == rOakya.aXYSYCVY && this.eLbhX59K == rOakya.eLbhX59K && this.zDWsfFRp == rOakya.zDWsfFRp;
    }

    public final int eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return Integer.hashCode(this.eszJ2B0a) + Integer.hashCode(this.aXYSYCVY) + Integer.hashCode(this.eLbhX59K) + Integer.hashCode(this.zDWsfFRp);
    }

    public final int ivfTYNl(RkdvoZ loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i10 = RFQ3AA8.eszJ2B0a[loadType.ordinal()];
        if (i10 == 1) {
            throw new IllegalArgumentException("Cannot get presentedItems for loadType: REFRESH");
        }
        if (i10 == 2) {
            return this.eszJ2B0a;
        }
        if (i10 == 3) {
            return this.aXYSYCVY;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public ROakya(int i10, int i11, int i12, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
    }
}
