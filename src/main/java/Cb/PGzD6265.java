package Cb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PGzD6265 extends ROakya {
    public int aXYSYCVY;
    public float[] eszJ2B0a;

    public PGzD6265(float[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = bufferWithData.length;
        aXYSYCVY(10);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        float[] fArr = this.eszJ2B0a;
        if (fArr.length < i10) {
            float[] fArrCopyOf = Arrays.copyOf(fArr, RangesKt.coerceAtLeast(i10, fArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = fArrCopyOf;
        }
    }

    public final void ivfTYNl(float f10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        float[] fArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        fArr[iZDWsfFRp] = f10;
    }

    @Override // Cb.ROakya
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public float[] eszJ2B0a() {
        float[] fArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fArrCopyOf;
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
