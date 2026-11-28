package Cb;

import java.util.Arrays;
import kotlin.UByteArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IDClkQ0 extends ROakya {
    public int aXYSYCVY;
    public byte[] eszJ2B0a;

    public /* synthetic */ IDClkQ0(byte[] bArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr);
    }

    @Override // Cb.ROakya
    public void aXYSYCVY(int i10) {
        if (UByteArray.m506getSizeimpl(this.eszJ2B0a) < i10) {
            byte[] bArr = this.eszJ2B0a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, RangesKt.coerceAtLeast(i10, UByteArray.m506getSizeimpl(bArr) * 2));
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.eszJ2B0a = UByteArray.m500constructorimpl(bArrCopyOf);
        }
    }

    @Override // Cb.ROakya
    public /* bridge */ /* synthetic */ Object eszJ2B0a() {
        return UByteArray.m498boximpl(osx7Pl0E());
    }

    public final void ivfTYNl(byte b10) {
        ROakya.eLbhX59K(this, 0, 1, null);
        byte[] bArr = this.eszJ2B0a;
        int iZDWsfFRp = zDWsfFRp();
        this.aXYSYCVY = iZDWsfFRp + 1;
        UByteArray.m510setVurrAj0(bArr, iZDWsfFRp, b10);
    }

    public byte[] osx7Pl0E() {
        byte[] bArrCopyOf = Arrays.copyOf(this.eszJ2B0a, zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return UByteArray.m500constructorimpl(bArrCopyOf);
    }

    @Override // Cb.ROakya
    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public IDClkQ0(byte[] bufferWithData) {
        Intrinsics.checkNotNullParameter(bufferWithData, "bufferWithData");
        this.eszJ2B0a = bufferWithData;
        this.aXYSYCVY = UByteArray.m506getSizeimpl(bufferWithData);
        aXYSYCVY(10);
    }
}
