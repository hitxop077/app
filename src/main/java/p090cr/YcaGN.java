package p090cr;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class YcaGN {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public int aXYSYCVY;
    public YcaGN dUI84;
    public int eLbhX59K;
    public final byte[] eszJ2B0a;
    public boolean ivfTYNl;
    public YcaGN osx7Pl0E;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public YcaGN() {
        this.eszJ2B0a = new byte[8192];
        this.ivfTYNl = true;
        this.zDWsfFRp = false;
    }

    public final YcaGN aXYSYCVY() {
        YcaGN ycaGN = this.osx7Pl0E;
        if (ycaGN == this) {
            ycaGN = null;
        }
        YcaGN ycaGN2 = this.dUI84;
        Intrinsics.checkNotNull(ycaGN2);
        ycaGN2.osx7Pl0E = this.osx7Pl0E;
        YcaGN ycaGN3 = this.osx7Pl0E;
        Intrinsics.checkNotNull(ycaGN3);
        ycaGN3.dUI84 = this.dUI84;
        this.osx7Pl0E = null;
        this.dUI84 = null;
        return ycaGN;
    }

    public final void dUI84(YcaGN sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.ivfTYNl) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.eLbhX59K;
        if (i11 + i10 > 8192) {
            if (sink.zDWsfFRp) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.aXYSYCVY;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.eszJ2B0a;
            ArraysKt.copyInto$default(bArr, bArr, 0, i12, i11, 2, (Object) null);
            sink.eLbhX59K -= sink.aXYSYCVY;
            sink.aXYSYCVY = 0;
        }
        byte[] bArr2 = this.eszJ2B0a;
        byte[] bArr3 = sink.eszJ2B0a;
        int i13 = sink.eLbhX59K;
        int i14 = this.aXYSYCVY;
        ArraysKt.copyInto(bArr2, bArr3, i13, i14, i14 + i10);
        sink.eLbhX59K += i10;
        this.aXYSYCVY += i10;
    }

    public final YcaGN eLbhX59K(YcaGN segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.dUI84 = this;
        segment.osx7Pl0E = this.osx7Pl0E;
        YcaGN ycaGN = this.osx7Pl0E;
        Intrinsics.checkNotNull(ycaGN);
        ycaGN.dUI84 = segment;
        this.osx7Pl0E = segment;
        return segment;
    }

    public final void eszJ2B0a() {
        int i10;
        YcaGN ycaGN = this.dUI84;
        if (ycaGN == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(ycaGN);
        if (ycaGN.ivfTYNl) {
            int i11 = this.eLbhX59K - this.aXYSYCVY;
            YcaGN ycaGN2 = this.dUI84;
            Intrinsics.checkNotNull(ycaGN2);
            int i12 = 8192 - ycaGN2.eLbhX59K;
            YcaGN ycaGN3 = this.dUI84;
            Intrinsics.checkNotNull(ycaGN3);
            if (ycaGN3.zDWsfFRp) {
                i10 = 0;
            } else {
                YcaGN ycaGN4 = this.dUI84;
                Intrinsics.checkNotNull(ycaGN4);
                i10 = ycaGN4.aXYSYCVY;
            }
            if (i11 > i12 + i10) {
                return;
            }
            YcaGN ycaGN5 = this.dUI84;
            Intrinsics.checkNotNull(ycaGN5);
            dUI84(ycaGN5, i11);
            aXYSYCVY();
            CWlPQz9u.aXYSYCVY(this);
        }
    }

    public final YcaGN ivfTYNl(int i10) {
        YcaGN ycaGNELbhX59K;
        if (i10 <= 0 || i10 > this.eLbhX59K - this.aXYSYCVY) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            ycaGNELbhX59K = zDWsfFRp();
        } else {
            ycaGNELbhX59K = CWlPQz9u.eLbhX59K();
            byte[] bArr = this.eszJ2B0a;
            byte[] bArr2 = ycaGNELbhX59K.eszJ2B0a;
            int i11 = this.aXYSYCVY;
            ArraysKt.copyInto$default(bArr, bArr2, 0, i11, i11 + i10, 2, (Object) null);
        }
        ycaGNELbhX59K.eLbhX59K = ycaGNELbhX59K.aXYSYCVY + i10;
        this.aXYSYCVY += i10;
        YcaGN ycaGN = this.dUI84;
        Intrinsics.checkNotNull(ycaGN);
        ycaGN.eLbhX59K(ycaGNELbhX59K);
        return ycaGNELbhX59K;
    }

    public final YcaGN osx7Pl0E() {
        byte[] bArr = this.eszJ2B0a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return new YcaGN(bArrCopyOf, this.aXYSYCVY, this.eLbhX59K, false, true);
    }

    public final YcaGN zDWsfFRp() {
        this.zDWsfFRp = true;
        return new YcaGN(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, true, false);
    }

    public YcaGN(byte[] data, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.eszJ2B0a = data;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = z10;
        this.ivfTYNl = z11;
    }
}
