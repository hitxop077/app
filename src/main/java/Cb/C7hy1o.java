package Cb;

import java.util.Arrays;
import kotlin.UShortArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class C7hy1o extends ROakya {
    public int aXYSYCVY;
    public short[] eszJ2B0a;

    public /* synthetic */ C7hy1o(short[] sArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(sArr);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        if (UShortArray.m769getSizeimpl(this.eszJ2B0a) < i10) {
            short[] sArr = this.eszJ2B0a;
            short[] sArrCopyOf = Arrays.copyOf(sArr, RangesKt.coerceAtLeast(i10, UShortArray.m769getSizeimpl(sArr) * 2));
            Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = UShortArray.m763constructorimpl(sArrCopyOf);
        }
    }

    @Override // Cb.ROakya
    public /* bridge */ /* synthetic */ Object eszJ2B0a() {
        return UShortArray.m761boximpl(osx7Pl0E());
    }

    public final void ivfTYNl(short s10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        short[] sArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        UShortArray.m773set01HTLdE(sArr, iZDWsfFRp, s10);
    }

    public short[] osx7Pl0E() {
        short[] sArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
        return UShortArray.m763constructorimpl(sArrCopyOf);
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public C7hy1o(short[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = UShortArray.m769getSizeimpl(bufferWithData);
        aXYSYCVY(10);
    }
}
