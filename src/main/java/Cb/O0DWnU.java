package Cb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O0DWnU extends ROakya {
    public int aXYSYCVY;
    public long[] eszJ2B0a;

    public O0DWnU(long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = bufferWithData.length;
        aXYSYCVY(10);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        long[] jArr = this.eszJ2B0a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, RangesKt.coerceAtLeast(i10, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = jArrCopyOf;
        }
    }

    public final void ivfTYNl(long j10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        long[] jArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        jArr[iZDWsfFRp] = j10;
    }

    @Override // Cb.ROakya
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public long[] eszJ2B0a() {
        long[] jArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
