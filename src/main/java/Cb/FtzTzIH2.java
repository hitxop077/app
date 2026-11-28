package Cb;

import java.util.Arrays;
import kotlin.UIntArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FtzTzIH2 extends ROakya {
    public int aXYSYCVY;
    public int[] eszJ2B0a;

    public /* synthetic */ FtzTzIH2(int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        if (UIntArray.m585getSizeimpl(this.eszJ2B0a) < i10) {
            int[] iArr = this.eszJ2B0a;
            int[] iArrCopyOf = Arrays.copyOf(iArr, RangesKt.coerceAtLeast(i10, UIntArray.m585getSizeimpl(iArr) * 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = UIntArray.m579constructorimpl(iArrCopyOf);
        }
    }

    @Override // Cb.ROakya
    public /* bridge */ /* synthetic */ Object eszJ2B0a() {
        return UIntArray.m577boximpl(osx7Pl0E());
    }

    public final void ivfTYNl(int i10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        int[] iArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        UIntArray.m589setVXSXFK8(iArr, iZDWsfFRp, i10);
    }

    public int[] osx7Pl0E() {
        int[] iArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        return UIntArray.m579constructorimpl(iArrCopyOf);
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public FtzTzIH2(int[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = UIntArray.m585getSizeimpl(bufferWithData);
        aXYSYCVY(10);
    }
}
