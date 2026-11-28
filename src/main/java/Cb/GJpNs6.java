package Cb;

import java.util.Arrays;
import kotlin.ULongArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GJpNs6 extends ROakya {
    public int aXYSYCVY;
    public long[] eszJ2B0a;

    public /* synthetic */ GJpNs6(long[] jArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(jArr);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        if (ULongArray.m664getSizeimpl(this.eszJ2B0a) < i10) {
            long[] jArr = this.eszJ2B0a;
            long[] jArrCopyOf = Arrays.copyOf(jArr, RangesKt.coerceAtLeast(i10, ULongArray.m664getSizeimpl(jArr) * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = ULongArray.m658constructorimpl(jArrCopyOf);
        }
    }

    @Override // Cb.ROakya
    public /* bridge */ /* synthetic */ Object eszJ2B0a() {
        return ULongArray.m656boximpl(osx7Pl0E());
    }

    public final void ivfTYNl(long j10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        long[] jArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        ULongArray.m668setk8EXiF4(jArr, iZDWsfFRp, j10);
    }

    public long[] osx7Pl0E() {
        long[] jArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        return ULongArray.m658constructorimpl(jArrCopyOf);
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public GJpNs6(long[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = ULongArray.m664getSizeimpl(bufferWithData);
        aXYSYCVY(10);
    }
}
