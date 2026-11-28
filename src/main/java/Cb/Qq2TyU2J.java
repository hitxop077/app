package Cb;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Qq2TyU2J extends ROakya {
    public int aXYSYCVY;
    public int[] eszJ2B0a;

    public Qq2TyU2J(int[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = bufferWithData.length;
        aXYSYCVY(10);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        int[] iArr = this.eszJ2B0a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, RangesKt.coerceAtLeast(i10, iArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = iArrCopyOf;
        }
    }

    public final void ivfTYNl(int i10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        int[] iArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        iArr[iZDWsfFRp] = i10;
    }

    @Override // Cb.ROakya
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public int[] eszJ2B0a() {
        int[] iArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
