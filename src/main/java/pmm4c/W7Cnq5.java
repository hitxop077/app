package pmm4c;

import androidx.compose.runtime.ArqY6z;
import androidx.compose.runtime.CpUzy;
import androidx.compose.runtime.MkXy0K3;
import com.paytm.network.utils.RedirectTrail;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends GU39Hcg {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final int zPJpxWz = 8;
    public int aXYSYCVY;
    public int dUI84;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int zDWsfFRp;
    public LNd998w[] eszJ2B0a = new LNd998w[16];
    public int[] eLbhX59K = new int[16];
    public Object[] ivfTYNl = new Object[16];

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements N1vNRFSd {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;

        public AAnYcst() {
        }

        @Override // pmm4c.N1vNRFSd
        public int aXYSYCVY(int i10) {
            return W7Cnq5.this.eLbhX59K[this.aXYSYCVY + i10];
        }

        public final LNd998w eLbhX59K() {
            LNd998w lNd998w = W7Cnq5.this.eszJ2B0a[this.eszJ2B0a];
            Intrinsics.checkNotNull(lNd998w);
            return lNd998w;
        }

        @Override // pmm4c.N1vNRFSd
        public Object eszJ2B0a(int i10) {
            return W7Cnq5.this.ivfTYNl[this.eLbhX59K + i10];
        }

        public final boolean zDWsfFRp() {
            if (this.eszJ2B0a >= W7Cnq5.this.aXYSYCVY) {
                return false;
            }
            LNd998w lNd998wELbhX59K = eLbhX59K();
            this.aXYSYCVY += lNd998wELbhX59K.aXYSYCVY();
            this.eLbhX59K += lNd998wELbhX59K.zDWsfFRp();
            int i10 = this.eszJ2B0a + 1;
            this.eszJ2B0a = i10;
            return i10 < W7Cnq5.this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final LNd998w bsO5Vo() {
        LNd998w lNd998w = this.eszJ2B0a[this.aXYSYCVY - 1];
        Intrinsics.checkNotNull(lNd998w);
        return lNd998w;
    }

    public final void c1pvtY(LNd998w lNd998w) {
        if (!(lNd998w.aXYSYCVY() == 0 && lNd998w.zDWsfFRp() == 0)) {
            CpUzy.eszJ2B0a("Cannot push " + lNd998w + " without arguments because it expects " + lNd998w.aXYSYCVY() + " ints and " + lNd998w.zDWsfFRp() + " objects.");
        }
        eImdmIyv(lNd998w);
    }

    public final void eImdmIyv(LNd998w lNd998w) {
        this.dUI84 = 0;
        this.oZ7qYn = 0;
        int i10 = this.aXYSYCVY;
        if (i10 == this.eszJ2B0a.length) {
            Object[] objArrCopyOf = Arrays.copyOf(this.eszJ2B0a, this.aXYSYCVY + RangesKt.coerceAtMost(i10, RedirectTrail.MAX_SERIALIZED_LEN));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.eszJ2B0a = (LNd998w[]) objArrCopyOf;
        }
        mTWLV(this.zDWsfFRp + lNd998w.aXYSYCVY());
        rJCQt16(this.osx7Pl0E + lNd998w.zDWsfFRp());
        LNd998w[] lNd998wArr = this.eszJ2B0a;
        int i11 = this.aXYSYCVY;
        this.aXYSYCVY = i11 + 1;
        lNd998wArr[i11] = lNd998w;
        this.zDWsfFRp += lNd998w.aXYSYCVY();
        this.osx7Pl0E += lNd998w.zDWsfFRp();
    }

    public final int eTQUrp(int i10) {
        return (this.osx7Pl0E - bsO5Vo().zDWsfFRp()) + i10;
    }

    public final void jAM6dcNA(androidx.compose.runtime.XbU7b xbU7b, ArqY6z arqY6z, MkXy0K3 mkXy0K3) {
        if (n84TFkA9()) {
            AAnYcst aAnYcst = new AAnYcst();
            do {
                aAnYcst.eLbhX59K().eszJ2B0a(aAnYcst, xbU7b, arqY6z, mkXy0K3);
            } while (aAnYcst.zDWsfFRp());
        }
        uTIfLNK0();
    }

    public final int mK94T(int i10) {
        return (this.zDWsfFRp - bsO5Vo().aXYSYCVY()) + i10;
    }

    public final void mTWLV(int i10) {
        int[] iArr = this.eLbhX59K;
        int length = iArr.length;
        if (i10 > length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, yxejkub(length, i10));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.eLbhX59K = iArrCopyOf;
        }
    }

    public final boolean n84TFkA9() {
        return rtsRj() != 0;
    }

    public final boolean oyaOvpOs() {
        return rtsRj() == 0;
    }

    public final void rJCQt16(int i10) {
        Object[] objArr = this.ivfTYNl;
        int length = objArr.length;
        if (i10 > length) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, yxejkub(length, i10));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.ivfTYNl = objArrCopyOf;
        }
    }

    public final int rtsRj() {
        return this.aXYSYCVY;
    }

    public final void sMxPLer(W7Cnq5 w7Cnq5) {
        if (oyaOvpOs()) {
            throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
        }
        LNd998w[] lNd998wArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY - 1;
        this.aXYSYCVY = i10;
        LNd998w lNd998w = lNd998wArr[i10];
        Intrinsics.checkNotNull(lNd998w);
        this.eszJ2B0a[this.aXYSYCVY] = null;
        w7Cnq5.eImdmIyv(lNd998w);
        int i11 = this.osx7Pl0E;
        int i12 = w7Cnq5.osx7Pl0E;
        int iZDWsfFRp = lNd998w.zDWsfFRp();
        for (int i13 = 0; i13 < iZDWsfFRp; i13++) {
            i12--;
            i11--;
            Object[] objArr = w7Cnq5.ivfTYNl;
            Object[] objArr2 = this.ivfTYNl;
            objArr[i12] = objArr2[i11];
            objArr2[i11] = null;
        }
        int i14 = this.zDWsfFRp;
        int i15 = w7Cnq5.zDWsfFRp;
        int iAXYSYCVY = lNd998w.aXYSYCVY();
        for (int i16 = 0; i16 < iAXYSYCVY; i16++) {
            i15--;
            i14--;
            int[] iArr = w7Cnq5.eLbhX59K;
            int[] iArr2 = this.eLbhX59K;
            iArr[i15] = iArr2[i14];
            iArr2[i14] = 0;
        }
        this.osx7Pl0E -= lNd998w.zDWsfFRp();
        this.zDWsfFRp -= lNd998w.aXYSYCVY();
    }

    public String toString() {
        return super.toString();
    }

    public final void uTIfLNK0() {
        this.aXYSYCVY = 0;
        this.zDWsfFRp = 0;
        ArraysKt.fill(this.ivfTYNl, (Object) null, 0, this.osx7Pl0E);
        this.osx7Pl0E = 0;
    }

    public final int uYRSwDm(int i10) {
        if (i10 == 0) {
            return 0;
        }
        return (-1) >>> (32 - i10);
    }

    public final int yxejkub(int i10, int i11) {
        return RangesKt.coerceAtLeast(i10 + RangesKt.coerceAtMost(i10, RedirectTrail.MAX_SERIALIZED_LEN), i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final LNd998w aXYSYCVY(W7Cnq5 w7Cnq5) {
            return w7Cnq5.bsO5Vo();
        }

        public static final void eLbhX59K(W7Cnq5 w7Cnq5, int i10, int i11) {
            int i12 = 1 << i10;
            if (!((w7Cnq5.dUI84 & i12) == 0)) {
                CpUzy.aXYSYCVY("Already pushed argument " + aXYSYCVY(w7Cnq5).ivfTYNl(i10));
            }
            w7Cnq5.dUI84 |= i12;
            w7Cnq5.eLbhX59K[w7Cnq5.mK94T(i10)] = i11;
        }

        public static final void zDWsfFRp(W7Cnq5 w7Cnq5, int i10, Object obj) {
            int i11 = 1 << i10;
            if (!((w7Cnq5.oZ7qYn & i11) == 0)) {
                CpUzy.aXYSYCVY("Already pushed argument " + aXYSYCVY(w7Cnq5).osx7Pl0E(i10));
            }
            w7Cnq5.oZ7qYn |= i11;
            w7Cnq5.ivfTYNl[w7Cnq5.eTQUrp(i10)] = obj;
        }

        public static W7Cnq5 eszJ2B0a(W7Cnq5 w7Cnq5) {
            return w7Cnq5;
        }
    }
}
