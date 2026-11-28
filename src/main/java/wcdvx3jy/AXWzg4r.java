package wcdvx3jy;

import androidx.compose.runtime.CpUzy;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r {
    public int aXYSYCVY;
    public final bb5cu.N1vNRFSd eLbhX59K;
    public int eszJ2B0a;
    public Object[] zDWsfFRp;
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public static final AXWzg4r dUI84 = new AXWzg4r(0, 0, new Object[0]);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final int aXYSYCVY;
        public AXWzg4r eszJ2B0a;

        public AAnYcst(AXWzg4r aXWzg4r, int i10) {
            this.eszJ2B0a = aXWzg4r;
            this.aXYSYCVY = i10;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void eLbhX59K(AXWzg4r aXWzg4r) {
            this.eszJ2B0a = aXWzg4r;
        }

        public final AXWzg4r eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AXWzg4r eszJ2B0a() {
            return AXWzg4r.dUI84;
        }

        public MY3jR() {
        }
    }

    public AXWzg4r(int i10, int i11, Object[] objArr, bb5cu.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = n1vNRFSd;
        this.zDWsfFRp = objArr;
    }

    public final int aNB31q(int i10) {
        return (this.zDWsfFRp.length - 1) - Integer.bitCount((i10 - 1) & this.aXYSYCVY);
    }

    public final AAnYcst aXYSYCVY() {
        return new AAnYcst(this, 1);
    }

    public final AXWzg4r bsO5Vo(int i10, int i11, int i12, Object obj, Object obj2, int i13) {
        return new AXWzg4r(this.eszJ2B0a ^ i11, this.aXYSYCVY | i11, zDWsfFRp(i10, i11, i12, obj, obj2, i13, null));
    }

    public final Object bzHsCEa(int i10) {
        return this.zDWsfFRp[i10 + 1];
    }

    public final AXWzg4r c1pvtY(AXWzg4r aXWzg4r, bb5cu.AAnYcst aAnYcst, bb5cu.N1vNRFSd n1vNRFSd) {
        bb5cu.MY3jR.eszJ2B0a(this.aXYSYCVY == 0);
        bb5cu.MY3jR.eszJ2B0a(this.eszJ2B0a == 0);
        bb5cu.MY3jR.eszJ2B0a(aXWzg4r.aXYSYCVY == 0);
        bb5cu.MY3jR.eszJ2B0a(aXWzg4r.eszJ2B0a == 0);
        Object[] objArr = this.zDWsfFRp;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + aXWzg4r.zDWsfFRp.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        int length = this.zDWsfFRp.length;
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, aXWzg4r.zDWsfFRp.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (osx7Pl0E(aXWzg4r.zDWsfFRp[first])) {
                    aAnYcst.eLbhX59K(aAnYcst.eszJ2B0a() + 1);
                } else {
                    Object[] objArr2 = aXWzg4r.zDWsfFRp;
                    objArrCopyOf[length] = objArr2[first];
                    objArrCopyOf[length + 1] = objArr2[first + 1];
                    length += 2;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        if (length == this.zDWsfFRp.length) {
            return this;
        }
        if (length == aXWzg4r.zDWsfFRp.length) {
            return aXWzg4r;
        }
        if (length == objArrCopyOf.length) {
            return new AXWzg4r(0, 0, objArrCopyOf, n1vNRFSd);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
        return new AXWzg4r(0, 0, objArrCopyOf2, n1vNRFSd);
    }

    public final AXWzg4r ceTXybVl(int i10, int i11, XbU7b xbU7b) {
        xbU7b.q1ORKN(xbU7b.size() - 1);
        xbU7b.zPJpxWz(bzHsCEa(i10));
        if (this.zDWsfFRp.length == 2) {
            return null;
        }
        if (this.eLbhX59K != xbU7b.oZ7qYn()) {
            return new AXWzg4r(i11 ^ this.eszJ2B0a, this.aXYSYCVY, H8UuVVi.oZ7qYn(this.zDWsfFRp, i10), xbU7b.oZ7qYn());
        }
        this.zDWsfFRp = H8UuVVi.oZ7qYn(this.zDWsfFRp, i10);
        this.eszJ2B0a ^= i11;
        return this;
    }

    public final AXWzg4r d3penA(int i10, int i11, bb5cu.N1vNRFSd n1vNRFSd) {
        Object[] objArr = this.zDWsfFRp;
        if (objArr.length == 1) {
            return null;
        }
        if (this.eLbhX59K != n1vNRFSd) {
            return new AXWzg4r(this.eszJ2B0a, i11 ^ this.aXYSYCVY, H8UuVVi.rjljd6i(objArr, i10), n1vNRFSd);
        }
        this.zDWsfFRp = H8UuVVi.rjljd6i(objArr, i10);
        this.aXYSYCVY ^= i11;
        return this;
    }

    public final Object dUI84(Object obj) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.zDWsfFRp.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (!Intrinsics.areEqual(obj, oyaOvpOs(first))) {
            if (first == last) {
                return null;
            }
            first += step;
        }
        return bzHsCEa(first);
    }

    public final AXWzg4r eImdmIyv(Object obj, Object obj2, XbU7b xbU7b) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.zDWsfFRp.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (Intrinsics.areEqual(obj, oyaOvpOs(first)) && Intrinsics.areEqual(obj2, bzHsCEa(first))) {
                    return eTQUrp(first, xbU7b);
                }
                if (first != last) {
                    first += step;
                }
            }
        }
        return this;
    }

    public final AAnYcst eLbhX59K() {
        return new AAnYcst(this, 0);
    }

    public final AXWzg4r eTQUrp(int i10, XbU7b xbU7b) {
        xbU7b.q1ORKN(xbU7b.size() - 1);
        xbU7b.zPJpxWz(bzHsCEa(i10));
        if (this.zDWsfFRp.length == 2) {
            return null;
        }
        if (this.eLbhX59K != xbU7b.oZ7qYn()) {
            return new AXWzg4r(0, 0, H8UuVVi.oZ7qYn(this.zDWsfFRp, i10), xbU7b.oZ7qYn());
        }
        this.zDWsfFRp = H8UuVVi.oZ7qYn(this.zDWsfFRp, i10);
        return this;
    }

    public final AXWzg4r egsKh(int i10, Object obj, Object obj2, int i11, XbU7b xbU7b) {
        int iOsx7Pl0E = 1 << H8UuVVi.osx7Pl0E(i10, i11);
        if (rJCQt16(iOsx7Pl0E)) {
            int iUYRSwDm = uYRSwDm(iOsx7Pl0E);
            if (Intrinsics.areEqual(obj, oyaOvpOs(iUYRSwDm)) && Intrinsics.areEqual(obj2, bzHsCEa(iUYRSwDm))) {
                return ceTXybVl(iUYRSwDm, iOsx7Pl0E, xbU7b);
            }
        } else if (jAM6dcNA(iOsx7Pl0E)) {
            int iANB31q = aNB31q(iOsx7Pl0E);
            AXWzg4r aXWzg4rYdGaB1bU = ydGaB1bU(iANB31q);
            return f4bPf(aXWzg4rYdGaB1bU, i11 == 30 ? aXWzg4rYdGaB1bU.eImdmIyv(obj, obj2, xbU7b) : aXWzg4rYdGaB1bU.egsKh(i10, obj, obj2, i11 + 5, xbU7b), iANB31q, iOsx7Pl0E, xbU7b.oZ7qYn());
        }
        return this;
    }

    public final AXWzg4r f4bPf(AXWzg4r aXWzg4r, AXWzg4r aXWzg4r2, int i10, int i11, bb5cu.N1vNRFSd n1vNRFSd) {
        if (aXWzg4r2 == null) {
            return d3penA(i10, i11, n1vNRFSd);
        }
        return (this.eLbhX59K == n1vNRFSd || aXWzg4r != aXWzg4r2) ? myMyVU(i10, aXWzg4r2, n1vNRFSd) : this;
    }

    public final AAnYcst fIz14cTt(int i10, Object obj, Object obj2, int i11) {
        AAnYcst aAnYcstFIz14cTt;
        int iOsx7Pl0E = 1 << H8UuVVi.osx7Pl0E(i10, i11);
        if (rJCQt16(iOsx7Pl0E)) {
            int iUYRSwDm = uYRSwDm(iOsx7Pl0E);
            if (!Intrinsics.areEqual(obj, oyaOvpOs(iUYRSwDm))) {
                return bsO5Vo(iUYRSwDm, iOsx7Pl0E, i10, obj, obj2, i11).aXYSYCVY();
            }
            if (bzHsCEa(iUYRSwDm) == obj2) {
                return null;
            }
            return gOqrBax(iUYRSwDm, obj2).eLbhX59K();
        }
        if (!jAM6dcNA(iOsx7Pl0E)) {
            return rtsRj(iOsx7Pl0E, obj, obj2).aXYSYCVY();
        }
        int iANB31q = aNB31q(iOsx7Pl0E);
        AXWzg4r aXWzg4rYdGaB1bU = ydGaB1bU(iANB31q);
        if (i11 == 30) {
            aAnYcstFIz14cTt = aXWzg4rYdGaB1bU.oZ7qYn(obj, obj2);
            if (aAnYcstFIz14cTt == null) {
                return null;
            }
        } else {
            aAnYcstFIz14cTt = aXWzg4rYdGaB1bU.fIz14cTt(i10, obj, obj2, i11 + 5);
            if (aAnYcstFIz14cTt == null) {
                return null;
            }
        }
        aAnYcstFIz14cTt.eLbhX59K(yiLiUsMh(iANB31q, iOsx7Pl0E, aAnYcstFIz14cTt.eszJ2B0a()));
        return aAnYcstFIz14cTt;
    }

    public final AXWzg4r fk0tr(AXWzg4r aXWzg4r, int i10, int i11, bb5cu.AAnYcst aAnYcst, XbU7b xbU7b) {
        if (jAM6dcNA(i10)) {
            AXWzg4r aXWzg4rYdGaB1bU = ydGaB1bU(aNB31q(i10));
            if (aXWzg4r.jAM6dcNA(i10)) {
                return aXWzg4rYdGaB1bU.gA0EO(aXWzg4r.ydGaB1bU(aXWzg4r.aNB31q(i10)), i11 + 5, aAnYcst, xbU7b);
            }
            if (!aXWzg4r.rJCQt16(i10)) {
                return aXWzg4rYdGaB1bU;
            }
            int iUYRSwDm = aXWzg4r.uYRSwDm(i10);
            Object objOyaOvpOs = aXWzg4r.oyaOvpOs(iUYRSwDm);
            Object objBzHsCEa = aXWzg4r.bzHsCEa(iUYRSwDm);
            int size = xbU7b.size();
            AXWzg4r aXWzg4rJdF33N = aXWzg4rYdGaB1bU.jdF33N(objOyaOvpOs != null ? objOyaOvpOs.hashCode() : 0, objOyaOvpOs, objBzHsCEa, i11 + 5, xbU7b);
            if (xbU7b.size() == size) {
                aAnYcst.eLbhX59K(aAnYcst.eszJ2B0a() + 1);
            }
            return aXWzg4rJdF33N;
        }
        if (!aXWzg4r.jAM6dcNA(i10)) {
            int iUYRSwDm2 = uYRSwDm(i10);
            Object objOyaOvpOs2 = oyaOvpOs(iUYRSwDm2);
            Object objBzHsCEa2 = bzHsCEa(iUYRSwDm2);
            int iUYRSwDm3 = aXWzg4r.uYRSwDm(i10);
            Object objOyaOvpOs3 = aXWzg4r.oyaOvpOs(iUYRSwDm3);
            return n84TFkA9(objOyaOvpOs2 != null ? objOyaOvpOs2.hashCode() : 0, objOyaOvpOs2, objBzHsCEa2, objOyaOvpOs3 != null ? objOyaOvpOs3.hashCode() : 0, objOyaOvpOs3, aXWzg4r.bzHsCEa(iUYRSwDm3), i11 + 5, xbU7b.oZ7qYn());
        }
        AXWzg4r aXWzg4rYdGaB1bU2 = aXWzg4r.ydGaB1bU(aXWzg4r.aNB31q(i10));
        if (!rJCQt16(i10)) {
            return aXWzg4rYdGaB1bU2;
        }
        int iUYRSwDm4 = uYRSwDm(i10);
        Object objOyaOvpOs4 = oyaOvpOs(iUYRSwDm4);
        int i12 = i11 + 5;
        if (!aXWzg4rYdGaB1bU2.qLLw0g(objOyaOvpOs4 != null ? objOyaOvpOs4.hashCode() : 0, objOyaOvpOs4, i12)) {
            return aXWzg4rYdGaB1bU2.jdF33N(objOyaOvpOs4 != null ? objOyaOvpOs4.hashCode() : 0, objOyaOvpOs4, bzHsCEa(iUYRSwDm4), i12, xbU7b);
        }
        aAnYcst.eLbhX59K(aAnYcst.eszJ2B0a() + 1);
        return aXWzg4rYdGaB1bU2;
    }

    public final AXWzg4r gA0EO(AXWzg4r aXWzg4r, int i10, bb5cu.AAnYcst aAnYcst, XbU7b xbU7b) {
        if (this == aXWzg4r) {
            aAnYcst.aXYSYCVY(ivfTYNl());
            return this;
        }
        int i11 = i10;
        if (i11 > 30) {
            return c1pvtY(aXWzg4r, aAnYcst, xbU7b.oZ7qYn());
        }
        int i12 = this.aXYSYCVY | aXWzg4r.aXYSYCVY;
        int i13 = this.eszJ2B0a;
        int i14 = aXWzg4r.eszJ2B0a;
        int i15 = (i13 ^ i14) & (~i12);
        int i16 = i13 & i14;
        while (i16 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i16);
            if (Intrinsics.areEqual(oyaOvpOs(uYRSwDm(iLowestOneBit)), aXWzg4r.oyaOvpOs(aXWzg4r.uYRSwDm(iLowestOneBit)))) {
                i15 |= iLowestOneBit;
            } else {
                i12 |= iLowestOneBit;
            }
            i16 ^= iLowestOneBit;
        }
        int i17 = 0;
        if (!((i12 & i15) == 0)) {
            CpUzy.aXYSYCVY("Check failed.");
        }
        AXWzg4r aXWzg4r2 = (Intrinsics.areEqual(this.eLbhX59K, xbU7b.oZ7qYn()) && this.eszJ2B0a == i15 && this.aXYSYCVY == i12) ? this : new AXWzg4r(i15, i12, new Object[(Integer.bitCount(i15) * 2) + Integer.bitCount(i12)]);
        int i18 = i12;
        int i19 = 0;
        while (i18 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i18);
            Object[] objArr = aXWzg4r2.zDWsfFRp;
            objArr[(objArr.length - 1) - i19] = fk0tr(aXWzg4r, iLowestOneBit2, i11, aAnYcst, xbU7b);
            i19++;
            i18 ^= iLowestOneBit2;
            i11 = i10;
        }
        while (i15 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i15);
            int i20 = i17 * 2;
            if (aXWzg4r.rJCQt16(iLowestOneBit3)) {
                int iUYRSwDm = aXWzg4r.uYRSwDm(iLowestOneBit3);
                aXWzg4r2.zDWsfFRp[i20] = aXWzg4r.oyaOvpOs(iUYRSwDm);
                aXWzg4r2.zDWsfFRp[i20 + 1] = aXWzg4r.bzHsCEa(iUYRSwDm);
                if (rJCQt16(iLowestOneBit3)) {
                    aAnYcst.eLbhX59K(aAnYcst.eszJ2B0a() + 1);
                }
            } else {
                int iUYRSwDm2 = uYRSwDm(iLowestOneBit3);
                aXWzg4r2.zDWsfFRp[i20] = oyaOvpOs(iUYRSwDm2);
                aXWzg4r2.zDWsfFRp[i20 + 1] = bzHsCEa(iUYRSwDm2);
            }
            i17++;
            i15 ^= iLowestOneBit3;
        }
        if (q1ORKN(aXWzg4r2)) {
            return this;
        }
        return aXWzg4r.q1ORKN(aXWzg4r2) ? aXWzg4r : aXWzg4r2;
    }

    public final AXWzg4r gOqrBax(int i10, Object obj) {
        Object[] objArr = this.zDWsfFRp;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10 + 1] = obj;
        return new AXWzg4r(this.eszJ2B0a, this.aXYSYCVY, objArrCopyOf);
    }

    public final AXWzg4r hOK23P5(AXWzg4r aXWzg4r, AXWzg4r aXWzg4r2, int i10, int i11) {
        if (aXWzg4r2 == null) {
            return rrOpSI(i10, i11);
        }
        return aXWzg4r != aXWzg4r2 ? yiLiUsMh(i10, i11, aXWzg4r2) : this;
    }

    public final int ivfTYNl() {
        if (this.aXYSYCVY == 0) {
            return this.zDWsfFRp.length / 2;
        }
        int iBitCount = Integer.bitCount(this.eszJ2B0a);
        int length = this.zDWsfFRp.length;
        for (int i10 = iBitCount * 2; i10 < length; i10++) {
            iBitCount += ydGaB1bU(i10).ivfTYNl();
        }
        return iBitCount;
    }

    public final boolean jAM6dcNA(int i10) {
        return (i10 & this.aXYSYCVY) != 0;
    }

    public final AXWzg4r jdF33N(int i10, Object obj, Object obj2, int i11, XbU7b xbU7b) {
        XbU7b xbU7b2;
        AXWzg4r aXWzg4rJdF33N;
        int iOsx7Pl0E = 1 << H8UuVVi.osx7Pl0E(i10, i11);
        if (rJCQt16(iOsx7Pl0E)) {
            int iUYRSwDm = uYRSwDm(iOsx7Pl0E);
            if (Intrinsics.areEqual(obj, oyaOvpOs(iUYRSwDm))) {
                xbU7b.zPJpxWz(bzHsCEa(iUYRSwDm));
                return bzHsCEa(iUYRSwDm) == obj2 ? this : sgXstV(iUYRSwDm, obj2, xbU7b);
            }
            xbU7b.q1ORKN(xbU7b.size() + 1);
            return wtGiK9b(iUYRSwDm, iOsx7Pl0E, i10, obj, obj2, i11, xbU7b.oZ7qYn());
        }
        if (!jAM6dcNA(iOsx7Pl0E)) {
            xbU7b.q1ORKN(xbU7b.size() + 1);
            return nyeBEo(iOsx7Pl0E, obj, obj2, xbU7b.oZ7qYn());
        }
        int iANB31q = aNB31q(iOsx7Pl0E);
        AXWzg4r aXWzg4rYdGaB1bU = ydGaB1bU(iANB31q);
        if (i11 == 30) {
            aXWzg4rJdF33N = aXWzg4rYdGaB1bU.sMxPLer(obj, obj2, xbU7b);
            xbU7b2 = xbU7b;
        } else {
            xbU7b2 = xbU7b;
            aXWzg4rJdF33N = aXWzg4rYdGaB1bU.jdF33N(i10, obj, obj2, i11 + 5, xbU7b2);
        }
        return aXWzg4rYdGaB1bU == aXWzg4rJdF33N ? this : myMyVU(iANB31q, aXWzg4rJdF33N, xbU7b2.oZ7qYn());
    }

    public final AXWzg4r m7KrVcu(int i10, int i11) {
        Object[] objArr = this.zDWsfFRp;
        if (objArr.length == 2) {
            return null;
        }
        return new AXWzg4r(i11 ^ this.eszJ2B0a, this.aXYSYCVY, H8UuVVi.oZ7qYn(objArr, i10));
    }

    public final AXWzg4r mK94T(Object obj, XbU7b xbU7b) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.zDWsfFRp.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, oyaOvpOs(first))) {
                if (first != last) {
                    first += step;
                }
            }
            return eTQUrp(first, xbU7b);
        }
        return this;
    }

    public final Object[] mTWLV() {
        return this.zDWsfFRp;
    }

    public final AXWzg4r myMyVU(int i10, AXWzg4r aXWzg4r, bb5cu.N1vNRFSd n1vNRFSd) {
        Object[] objArr = this.zDWsfFRp;
        if (objArr.length == 1 && aXWzg4r.zDWsfFRp.length == 2 && aXWzg4r.aXYSYCVY == 0) {
            aXWzg4r.eszJ2B0a = this.aXYSYCVY;
            return aXWzg4r;
        }
        if (this.eLbhX59K == n1vNRFSd) {
            objArr[i10] = aXWzg4r;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10] = aXWzg4r;
        return new AXWzg4r(this.eszJ2B0a, this.aXYSYCVY, objArrCopyOf, n1vNRFSd);
    }

    public final AXWzg4r n84TFkA9(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, bb5cu.N1vNRFSd n1vNRFSd) {
        if (i12 > 30) {
            return new AXWzg4r(0, 0, new Object[]{obj, obj2, obj3, obj4}, n1vNRFSd);
        }
        int iOsx7Pl0E = H8UuVVi.osx7Pl0E(i10, i12);
        int iOsx7Pl0E2 = H8UuVVi.osx7Pl0E(i11, i12);
        if (iOsx7Pl0E != iOsx7Pl0E2) {
            return new AXWzg4r((1 << iOsx7Pl0E) | (1 << iOsx7Pl0E2), 0, iOsx7Pl0E < iOsx7Pl0E2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, n1vNRFSd);
        }
        return new AXWzg4r(0, 1 << iOsx7Pl0E, new Object[]{n84TFkA9(i10, obj, obj2, i11, obj3, obj4, i12 + 5, n1vNRFSd)}, n1vNRFSd);
    }

    public final AXWzg4r nyeBEo(int i10, Object obj, Object obj2, bb5cu.N1vNRFSd n1vNRFSd) {
        int iUYRSwDm = uYRSwDm(i10);
        if (this.eLbhX59K != n1vNRFSd) {
            return new AXWzg4r(i10 | this.eszJ2B0a, this.aXYSYCVY, H8UuVVi.dUI84(this.zDWsfFRp, iUYRSwDm, obj, obj2), n1vNRFSd);
        }
        this.zDWsfFRp = H8UuVVi.dUI84(this.zDWsfFRp, iUYRSwDm, obj, obj2);
        this.eszJ2B0a = i10 | this.eszJ2B0a;
        return this;
    }

    public final AAnYcst oZ7qYn(Object obj, Object obj2) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.zDWsfFRp.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, oyaOvpOs(first))) {
                if (first != last) {
                    first += step;
                }
            }
            if (obj2 == bzHsCEa(first)) {
                return null;
            }
            Object[] objArr = this.zDWsfFRp;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[first + 1] = obj2;
            return new AXWzg4r(0, 0, objArrCopyOf).eLbhX59K();
        }
        return new AXWzg4r(0, 0, H8UuVVi.dUI84(this.zDWsfFRp, 0, obj, obj2)).aXYSYCVY();
    }

    public final boolean osx7Pl0E(Object obj) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.zDWsfFRp.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, this.zDWsfFRp[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return true;
        }
        return false;
    }

    public final Object oyaOvpOs(int i10) {
        return this.zDWsfFRp[i10];
    }

    public final boolean q1ORKN(AXWzg4r aXWzg4r) {
        if (this == aXWzg4r) {
            return true;
        }
        if (this.aXYSYCVY != aXWzg4r.aXYSYCVY || this.eszJ2B0a != aXWzg4r.eszJ2B0a) {
            return false;
        }
        int length = this.zDWsfFRp.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (this.zDWsfFRp[i10] != aXWzg4r.zDWsfFRp[i10]) {
                return false;
            }
        }
        return true;
    }

    public final boolean qLLw0g(int i10, Object obj, int i11) {
        int iOsx7Pl0E = 1 << H8UuVVi.osx7Pl0E(i10, i11);
        if (rJCQt16(iOsx7Pl0E)) {
            return Intrinsics.areEqual(obj, oyaOvpOs(uYRSwDm(iOsx7Pl0E)));
        }
        if (!jAM6dcNA(iOsx7Pl0E)) {
            return false;
        }
        AXWzg4r aXWzg4rYdGaB1bU = ydGaB1bU(aNB31q(iOsx7Pl0E));
        return i11 == 30 ? aXWzg4rYdGaB1bU.osx7Pl0E(obj) : aXWzg4rYdGaB1bU.qLLw0g(i10, obj, i11 + 5);
    }

    public final boolean rJCQt16(int i10) {
        return (i10 & this.eszJ2B0a) != 0;
    }

    public final AXWzg4r rjljd6i(Object obj) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.zDWsfFRp.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, oyaOvpOs(first))) {
                if (first != last) {
                    first += step;
                }
            }
            return zPJpxWz(first);
        }
        return this;
    }

    public final AXWzg4r rrOpSI(int i10, int i11) {
        Object[] objArr = this.zDWsfFRp;
        if (objArr.length == 1) {
            return null;
        }
        return new AXWzg4r(this.eszJ2B0a, i11 ^ this.aXYSYCVY, H8UuVVi.rjljd6i(objArr, i10));
    }

    public final AXWzg4r rtsRj(int i10, Object obj, Object obj2) {
        return new AXWzg4r(i10 | this.eszJ2B0a, this.aXYSYCVY, H8UuVVi.dUI84(this.zDWsfFRp, uYRSwDm(i10), obj, obj2));
    }

    public final AXWzg4r sMxPLer(Object obj, Object obj2, XbU7b xbU7b) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.zDWsfFRp.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(obj, oyaOvpOs(first))) {
                if (first != last) {
                    first += step;
                }
            }
            xbU7b.zPJpxWz(bzHsCEa(first));
            if (this.eLbhX59K == xbU7b.oZ7qYn()) {
                this.zDWsfFRp[first + 1] = obj2;
                return this;
            }
            xbU7b.rjljd6i(xbU7b.osx7Pl0E() + 1);
            Object[] objArr = this.zDWsfFRp;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[first + 1] = obj2;
            return new AXWzg4r(0, 0, objArrCopyOf, xbU7b.oZ7qYn());
        }
        xbU7b.q1ORKN(xbU7b.size() + 1);
        return new AXWzg4r(0, 0, H8UuVVi.dUI84(this.zDWsfFRp, 0, obj, obj2), xbU7b.oZ7qYn());
    }

    public final AXWzg4r sVizei(int i10, Object obj, int i11) {
        int iOsx7Pl0E = 1 << H8UuVVi.osx7Pl0E(i10, i11);
        if (rJCQt16(iOsx7Pl0E)) {
            int iUYRSwDm = uYRSwDm(iOsx7Pl0E);
            if (Intrinsics.areEqual(obj, oyaOvpOs(iUYRSwDm))) {
                return m7KrVcu(iUYRSwDm, iOsx7Pl0E);
            }
        } else if (jAM6dcNA(iOsx7Pl0E)) {
            int iANB31q = aNB31q(iOsx7Pl0E);
            AXWzg4r aXWzg4rYdGaB1bU = ydGaB1bU(iANB31q);
            return hOK23P5(aXWzg4rYdGaB1bU, i11 == 30 ? aXWzg4rYdGaB1bU.rjljd6i(obj) : aXWzg4rYdGaB1bU.sVizei(i10, obj, i11 + 5), iANB31q, iOsx7Pl0E);
        }
        return this;
    }

    public final AXWzg4r sgXstV(int i10, Object obj, XbU7b xbU7b) {
        if (this.eLbhX59K == xbU7b.oZ7qYn()) {
            this.zDWsfFRp[i10 + 1] = obj;
            return this;
        }
        xbU7b.rjljd6i(xbU7b.osx7Pl0E() + 1);
        Object[] objArr = this.zDWsfFRp;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i10 + 1] = obj;
        return new AXWzg4r(this.eszJ2B0a, this.aXYSYCVY, objArrCopyOf, xbU7b.oZ7qYn());
    }

    public final int uTIfLNK0() {
        return Integer.bitCount(this.eszJ2B0a);
    }

    public final int uYRSwDm(int i10) {
        return Integer.bitCount((i10 - 1) & this.eszJ2B0a) * 2;
    }

    public final AXWzg4r wtGiK9b(int i10, int i11, int i12, Object obj, Object obj2, int i13, bb5cu.N1vNRFSd n1vNRFSd) {
        if (this.eLbhX59K != n1vNRFSd) {
            return new AXWzg4r(this.eszJ2B0a ^ i11, i11 | this.aXYSYCVY, zDWsfFRp(i10, i11, i12, obj, obj2, i13, n1vNRFSd), n1vNRFSd);
        }
        this.zDWsfFRp = zDWsfFRp(i10, i11, i12, obj, obj2, i13, n1vNRFSd);
        this.eszJ2B0a ^= i11;
        this.aXYSYCVY |= i11;
        return this;
    }

    public final AXWzg4r ydGaB1bU(int i10) {
        Object obj = this.zDWsfFRp[i10];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (AXWzg4r) obj;
    }

    public final AXWzg4r yiLiUsMh(int i10, int i11, AXWzg4r aXWzg4r) {
        Object[] objArr = aXWzg4r.zDWsfFRp;
        if (objArr.length != 2 || aXWzg4r.aXYSYCVY != 0) {
            Object[] objArr2 = this.zDWsfFRp;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i10] = aXWzg4r;
            return new AXWzg4r(this.eszJ2B0a, this.aXYSYCVY, objArrCopyOf);
        }
        if (this.zDWsfFRp.length == 1) {
            aXWzg4r.eszJ2B0a = this.aXYSYCVY;
            return aXWzg4r;
        }
        return new AXWzg4r(this.eszJ2B0a ^ i11, i11 ^ this.aXYSYCVY, H8UuVVi.qLLw0g(this.zDWsfFRp, i10, uYRSwDm(i11), objArr[0], objArr[1]));
    }

    public final Object yxejkub(int i10, Object obj, int i11) {
        int iOsx7Pl0E = 1 << H8UuVVi.osx7Pl0E(i10, i11);
        if (rJCQt16(iOsx7Pl0E)) {
            int iUYRSwDm = uYRSwDm(iOsx7Pl0E);
            if (Intrinsics.areEqual(obj, oyaOvpOs(iUYRSwDm))) {
                return bzHsCEa(iUYRSwDm);
            }
            return null;
        }
        if (!jAM6dcNA(iOsx7Pl0E)) {
            return null;
        }
        AXWzg4r aXWzg4rYdGaB1bU = ydGaB1bU(aNB31q(iOsx7Pl0E));
        return i11 == 30 ? aXWzg4rYdGaB1bU.dUI84(obj) : aXWzg4rYdGaB1bU.yxejkub(i10, obj, i11 + 5);
    }

    public final AXWzg4r z3luKc(int i10, Object obj, int i11, XbU7b xbU7b) {
        int iOsx7Pl0E = 1 << H8UuVVi.osx7Pl0E(i10, i11);
        if (rJCQt16(iOsx7Pl0E)) {
            int iUYRSwDm = uYRSwDm(iOsx7Pl0E);
            if (Intrinsics.areEqual(obj, oyaOvpOs(iUYRSwDm))) {
                return ceTXybVl(iUYRSwDm, iOsx7Pl0E, xbU7b);
            }
        } else if (jAM6dcNA(iOsx7Pl0E)) {
            int iANB31q = aNB31q(iOsx7Pl0E);
            AXWzg4r aXWzg4rYdGaB1bU = ydGaB1bU(iANB31q);
            return f4bPf(aXWzg4rYdGaB1bU, i11 == 30 ? aXWzg4rYdGaB1bU.mK94T(obj, xbU7b) : aXWzg4rYdGaB1bU.z3luKc(i10, obj, i11 + 5, xbU7b), iANB31q, iOsx7Pl0E, xbU7b.oZ7qYn());
        }
        return this;
    }

    public final Object[] zDWsfFRp(int i10, int i11, int i12, Object obj, Object obj2, int i13, bb5cu.N1vNRFSd n1vNRFSd) {
        Object objOyaOvpOs = oyaOvpOs(i10);
        return H8UuVVi.zPJpxWz(this.zDWsfFRp, i10, aNB31q(i11) + 1, n84TFkA9(objOyaOvpOs != null ? objOyaOvpOs.hashCode() : 0, objOyaOvpOs, bzHsCEa(i10), i12, obj, obj2, i13 + 5, n1vNRFSd));
    }

    public final AXWzg4r zPJpxWz(int i10) {
        Object[] objArr = this.zDWsfFRp;
        if (objArr.length == 2) {
            return null;
        }
        return new AXWzg4r(0, 0, H8UuVVi.oZ7qYn(objArr, i10));
    }

    public AXWzg4r(int i10, int i11, Object[] objArr) {
        this(i10, i11, objArr, null);
    }
}
