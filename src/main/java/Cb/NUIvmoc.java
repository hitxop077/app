package Cb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc extends ROakya {
    public int aXYSYCVY;
    public double[] eszJ2B0a;

    public NUIvmoc(double[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = bufferWithData.length;
        aXYSYCVY(10);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        double[] dArr = this.eszJ2B0a;
        if (dArr.length < i10) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, RangesKt.coerceAtLeast(i10, dArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = dArrCopyOf;
        }
    }

    public final void ivfTYNl(double d10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        double[] dArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        dArr[iZDWsfFRp] = d10;
    }

    @Override // Cb.ROakya
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public double[] eszJ2B0a() {
        double[] dArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
