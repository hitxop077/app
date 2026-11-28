package p090cr;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CWlPQz9u {
    public static final AtomicReference[] ivfTYNl;
    public static final int zDWsfFRp;
    public static final CWlPQz9u eszJ2B0a = new CWlPQz9u();
    public static final int aXYSYCVY = 65536;
    public static final YcaGN eLbhX59K = new YcaGN(new byte[0], 0, 0, false, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        zDWsfFRp = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference();
        }
        ivfTYNl = atomicReferenceArr;
    }

    public static final void aXYSYCVY(YcaGN segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.osx7Pl0E != null || segment.dUI84 != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.zDWsfFRp) {
            return;
        }
        AtomicReference atomicReferenceEszJ2B0a = eszJ2B0a.eszJ2B0a();
        YcaGN ycaGN = eLbhX59K;
        YcaGN ycaGN2 = (YcaGN) atomicReferenceEszJ2B0a.getAndSet(ycaGN);
        if (ycaGN2 == ycaGN) {
            return;
        }
        int i10 = ycaGN2 != null ? ycaGN2.eLbhX59K : 0;
        if (i10 >= aXYSYCVY) {
            atomicReferenceEszJ2B0a.set(ycaGN2);
            return;
        }
        segment.osx7Pl0E = ycaGN2;
        segment.aXYSYCVY = 0;
        segment.eLbhX59K = i10 + 8192;
        atomicReferenceEszJ2B0a.set(segment);
    }

    public static final YcaGN eLbhX59K() {
        AtomicReference atomicReferenceEszJ2B0a = eszJ2B0a.eszJ2B0a();
        YcaGN ycaGN = eLbhX59K;
        YcaGN ycaGN2 = (YcaGN) atomicReferenceEszJ2B0a.getAndSet(ycaGN);
        if (ycaGN2 == ycaGN) {
            return new YcaGN();
        }
        if (ycaGN2 == null) {
            atomicReferenceEszJ2B0a.set(null);
            return new YcaGN();
        }
        atomicReferenceEszJ2B0a.set(ycaGN2.osx7Pl0E);
        ycaGN2.osx7Pl0E = null;
        ycaGN2.eLbhX59K = 0;
        return ycaGN2;
    }

    public final AtomicReference eszJ2B0a() {
        return ivfTYNl[(int) (Thread.currentThread().getId() & (((long) zDWsfFRp) - 1))];
    }
}
