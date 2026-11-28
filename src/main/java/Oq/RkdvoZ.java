package Oq;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RkdvoZ {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final int[] aXYSYCVY = new int[10];
    public int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final int aXYSYCVY() {
        if ((this.eszJ2B0a & 2) != 0) {
            return this.aXYSYCVY[1];
        }
        return -1;
    }

    public final void dUI84(RkdvoZ other) {
        Intrinsics.checkNotNullParameter(other, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (other.osx7Pl0E(i10)) {
                oZ7qYn(i10, other.eszJ2B0a(i10));
            }
        }
    }

    public final int eLbhX59K() {
        if ((this.eszJ2B0a & 16) != 0) {
            return this.aXYSYCVY[4];
        }
        return 65535;
    }

    public final int eszJ2B0a(int i10) {
        return this.aXYSYCVY[i10];
    }

    public final int ivfTYNl(int i10) {
        return (this.eszJ2B0a & 32) != 0 ? this.aXYSYCVY[5] : i10;
    }

    public final RkdvoZ oZ7qYn(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.aXYSYCVY;
            if (i10 < iArr.length) {
                this.eszJ2B0a = (1 << i10) | this.eszJ2B0a;
                iArr[i10] = i11;
            }
        }
        return this;
    }

    public final boolean osx7Pl0E(int i10) {
        return ((1 << i10) & this.eszJ2B0a) != 0;
    }

    public final int rjljd6i() {
        return Integer.bitCount(this.eszJ2B0a);
    }

    public final int zDWsfFRp() {
        return (this.eszJ2B0a & 8) != 0 ? this.aXYSYCVY[3] : IntCompanionObject.MAX_VALUE;
    }
}
