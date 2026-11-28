package p591tb;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import p738ya.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class U080F {
    public static final int dUI84;
    public static final int ivfTYNl;
    public static final int oZ7qYn;
    public static final String osx7Pl0E;
    public static final AtomicReferenceArray rjljd6i;
    public static final int zDWsfFRp;
    public static final AtomicReferenceArray zPJpxWz;
    public static final U080F eszJ2B0a = new U080F();
    public static final int aXYSYCVY = 65536;
    public static final Bv3FS eLbhX59K = Bv3FS.oZ7qYn.aXYSYCVY(new byte[0], 0, 0, null, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        zDWsfFRp = iHighestOneBit;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iHighestOneBit / 2, 1);
        ivfTYNl = iCoerceAtLeast;
        String str = Intrinsics.areEqual(System.getProperty("java.vm.name"), "Dalvik") ? "0" : "4194304";
        osx7Pl0E = str;
        String property = System.getProperty("kotlinx.io.pool.size.bytes", str);
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        Integer intOrNull = StringsKt.toIntOrNull(property);
        int iCoerceAtLeast2 = intOrNull != null ? RangesKt.coerceAtLeast(intOrNull.intValue(), 0) : 0;
        dUI84 = iCoerceAtLeast2;
        oZ7qYn = RangesKt.coerceAtLeast(iCoerceAtLeast2 / iCoerceAtLeast, 8192);
        rjljd6i = new AtomicReferenceArray(iHighestOneBit);
        zPJpxWz = new AtomicReferenceArray(iCoerceAtLeast);
    }

    public static final Bv3FS dUI84() {
        AtomicReferenceArray atomicReferenceArray = zPJpxWz;
        int iELbhX59K = eszJ2B0a.eLbhX59K();
        int i10 = 0;
        while (true) {
            Bv3FS bv3FS = eLbhX59K;
            Bv3FS bv3FS2 = (Bv3FS) atomicReferenceArray.getAndSet(iELbhX59K, bv3FS);
            if (!Intrinsics.areEqual(bv3FS2, bv3FS)) {
                if (bv3FS2 != null) {
                    atomicReferenceArray.set(iELbhX59K, bv3FS2.ivfTYNl());
                    bv3FS2.rJCQt16(null);
                    bv3FS2.mTWLV(0);
                    return bv3FS2;
                }
                atomicReferenceArray.set(iELbhX59K, null);
                int i11 = ivfTYNl;
                if (i10 >= i11) {
                    return Bv3FS.oZ7qYn.eszJ2B0a();
                }
                iELbhX59K = (iELbhX59K + 1) & (i11 - 1);
                i10++;
            }
        }
    }

    public static final void ivfTYNl(Bv3FS bv3FS) {
        bv3FS.jAM6dcNA(0);
        bv3FS.ivfTYNl = true;
        int iELbhX59K = eszJ2B0a.eLbhX59K();
        AtomicReferenceArray atomicReferenceArray = zPJpxWz;
        int i10 = 0;
        while (true) {
            Bv3FS bv3FS2 = (Bv3FS) atomicReferenceArray.get(iELbhX59K);
            if (bv3FS2 != eLbhX59K) {
                int iZDWsfFRp = (bv3FS2 != null ? bv3FS2.zDWsfFRp() : 0) + 8192;
                if (iZDWsfFRp > oZ7qYn) {
                    int i11 = ivfTYNl;
                    if (i10 >= i11) {
                        return;
                    }
                    i10++;
                    iELbhX59K = (iELbhX59K + 1) & (i11 - 1);
                } else {
                    bv3FS.rJCQt16(bv3FS2);
                    bv3FS.mTWLV(iZDWsfFRp);
                    if (RFQ3AA8.eszJ2B0a(atomicReferenceArray, iELbhX59K, bv3FS2, bv3FS)) {
                        return;
                    }
                }
            }
        }
    }

    public static final VVpVRy oZ7qYn() {
        return new Lx1jI();
    }

    public static final Bv3FS osx7Pl0E() {
        Bv3FS bv3FS;
        Bv3FS bv3FS2;
        AtomicReferenceArray atomicReferenceArray = rjljd6i;
        int iAXYSYCVY = eszJ2B0a.aXYSYCVY();
        do {
            bv3FS = eLbhX59K;
            bv3FS2 = (Bv3FS) atomicReferenceArray.getAndSet(iAXYSYCVY, bv3FS);
        } while (Intrinsics.areEqual(bv3FS2, bv3FS));
        if (bv3FS2 == null) {
            atomicReferenceArray.set(iAXYSYCVY, null);
            return dUI84 > 0 ? dUI84() : Bv3FS.oZ7qYn.eszJ2B0a();
        }
        atomicReferenceArray.set(iAXYSYCVY, bv3FS2.ivfTYNl());
        bv3FS2.rJCQt16(null);
        bv3FS2.mTWLV(0);
        return bv3FS2;
    }

    public static final void zDWsfFRp(Bv3FS segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.ivfTYNl() != null || segment.dUI84() != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        VVpVRy vVpVRyELbhX59K = segment.eLbhX59K();
        if (vVpVRyELbhX59K != null && vVpVRyELbhX59K.eLbhX59K()) {
            return;
        }
        AtomicReferenceArray atomicReferenceArray = rjljd6i;
        int iAXYSYCVY = eszJ2B0a.aXYSYCVY();
        segment.jAM6dcNA(0);
        segment.ivfTYNl = true;
        while (true) {
            Bv3FS bv3FS = (Bv3FS) atomicReferenceArray.get(iAXYSYCVY);
            if (bv3FS != eLbhX59K) {
                int iZDWsfFRp = bv3FS != null ? bv3FS.zDWsfFRp() : 0;
                if (iZDWsfFRp >= aXYSYCVY) {
                    if (dUI84 > 0) {
                        ivfTYNl(segment);
                        return;
                    }
                    return;
                } else {
                    segment.rJCQt16(bv3FS);
                    segment.mTWLV(iZDWsfFRp + 8192);
                    if (RFQ3AA8.eszJ2B0a(atomicReferenceArray, iAXYSYCVY, bv3FS, segment)) {
                        return;
                    }
                }
            }
        }
    }

    public final int aXYSYCVY() {
        return eszJ2B0a(((long) zDWsfFRp) - 1);
    }

    public final int eLbhX59K() {
        return eszJ2B0a(((long) ivfTYNl) - 1);
    }

    public final int eszJ2B0a(long j10) {
        return (int) (j10 & Thread.currentThread().getId());
    }
}
