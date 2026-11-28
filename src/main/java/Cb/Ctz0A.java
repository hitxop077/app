package Cb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Ctz0A extends ROakya {
    public int aXYSYCVY;
    public short[] eszJ2B0a;

    public Ctz0A(short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = bufferWithData.length;
        aXYSYCVY(10);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        short[] sArr = this.eszJ2B0a;
        if (sArr.length < i10) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, RangesKt.coerceAtLeast(i10, sArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = sArrCopyOf;
        }
    }

    public final void ivfTYNl(short s10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        short[] sArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        sArr[iZDWsfFRp] = s10;
    }

    @Override // Cb.ROakya
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public short[] eszJ2B0a() {
        short[] sArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
