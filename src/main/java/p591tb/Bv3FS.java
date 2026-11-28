package p591tb;

import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public int aXYSYCVY;
    public Bv3FS dUI84;
    public int eLbhX59K;
    public final byte[] eszJ2B0a;
    public boolean ivfTYNl;
    public Bv3FS osx7Pl0E;
    public VVpVRy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ Bv3FS aXYSYCVY(byte[] data, int i10, int i11, VVpVRy vVpVRy, boolean z10) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Bv3FS(data, i10, i11, vVpVRy, z10, null);
        }

        public final /* synthetic */ Bv3FS eszJ2B0a() {
            return new Bv3FS(null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Bv3FS(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final /* synthetic */ byte[] aXYSYCVY(boolean z10) {
        return this.eszJ2B0a;
    }

    public final void bsO5Vo(byte[] src, int i10, int i11) {
        Intrinsics.checkNotNullParameter(src, "src");
        ArraysKt.copyInto(src, this.eszJ2B0a, this.eLbhX59K, i10, i11);
        this.eLbhX59K += i11 - i10;
    }

    public final void c1pvtY(byte b10) {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.eLbhX59K;
        this.eLbhX59K = i10 + 1;
        bArr[i10] = b10;
    }

    public final /* synthetic */ Bv3FS dUI84() {
        return this.dUI84;
    }

    public final void eImdmIyv(Bv3FS sink, int i10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.ivfTYNl) {
            throw new IllegalStateException("only owner can write");
        }
        if (sink.eLbhX59K + i10 > 8192) {
            if (sink.rjljd6i()) {
                throw new IllegalArgumentException();
            }
            int i11 = sink.eLbhX59K;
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

    public final VVpVRy eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final Bv3FS eszJ2B0a() {
        int i10;
        Bv3FS bv3FS = this.dUI84;
        if (bv3FS == null) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(bv3FS);
        if (bv3FS.ivfTYNl) {
            int i11 = this.eLbhX59K - this.aXYSYCVY;
            Bv3FS bv3FS2 = this.dUI84;
            Intrinsics.checkNotNull(bv3FS2);
            int i12 = 8192 - bv3FS2.eLbhX59K;
            Bv3FS bv3FS3 = this.dUI84;
            Intrinsics.checkNotNull(bv3FS3);
            if (bv3FS3.rjljd6i()) {
                i10 = 0;
            } else {
                Bv3FS bv3FS4 = this.dUI84;
                Intrinsics.checkNotNull(bv3FS4);
                i10 = bv3FS4.aXYSYCVY;
            }
            if (i11 <= i12 + i10) {
                Bv3FS bv3FS5 = this.dUI84;
                Intrinsics.checkNotNull(bv3FS5);
                eImdmIyv(bv3FS5, i11);
                if (q1ORKN() != null) {
                    throw new IllegalStateException("Check failed.");
                }
                U080F.zDWsfFRp(this);
                return bv3FS5;
            }
        }
        return this;
    }

    public final /* synthetic */ Bv3FS ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final /* synthetic */ void jAM6dcNA(int i10) {
        this.aXYSYCVY = i10;
    }

    public final /* synthetic */ void mTWLV(int i10) {
        this.eLbhX59K = i10;
    }

    public final Bv3FS n84TFkA9(int i10) {
        Bv3FS bv3FSOsx7Pl0E;
        if (i10 <= 0 || i10 > this.eLbhX59K - this.aXYSYCVY) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            bv3FSOsx7Pl0E = oyaOvpOs();
        } else {
            bv3FSOsx7Pl0E = U080F.osx7Pl0E();
            byte[] bArr = this.eszJ2B0a;
            byte[] bArr2 = bv3FSOsx7Pl0E.eszJ2B0a;
            int i11 = this.aXYSYCVY;
            ArraysKt.copyInto$default(bArr, bArr2, 0, i11, i11 + i10, 2, (Object) null);
        }
        bv3FSOsx7Pl0E.eLbhX59K = bv3FSOsx7Pl0E.aXYSYCVY + i10;
        this.aXYSYCVY += i10;
        Bv3FS bv3FS = this.dUI84;
        if (bv3FS != null) {
            Intrinsics.checkNotNull(bv3FS);
            bv3FS.uTIfLNK0(bv3FSOsx7Pl0E);
            return bv3FSOsx7Pl0E;
        }
        bv3FSOsx7Pl0E.osx7Pl0E = this;
        this.dUI84 = bv3FSOsx7Pl0E;
        return bv3FSOsx7Pl0E;
    }

    public final int oZ7qYn() {
        return this.eszJ2B0a.length - this.eLbhX59K;
    }

    public final /* synthetic */ int osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final Bv3FS oyaOvpOs() {
        VVpVRy vVpVRyOZ7qYn = this.zDWsfFRp;
        if (vVpVRyOZ7qYn == null) {
            vVpVRyOZ7qYn = U080F.oZ7qYn();
            this.zDWsfFRp = vVpVRyOZ7qYn;
        }
        VVpVRy vVpVRy = vVpVRyOZ7qYn;
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        int i11 = this.eLbhX59K;
        vVpVRy.eszJ2B0a();
        Unit unit = Unit.INSTANCE;
        return new Bv3FS(bArr, i10, i11, vVpVRy, false);
    }

    public final Bv3FS q1ORKN() {
        Bv3FS bv3FS = this.osx7Pl0E;
        Bv3FS bv3FS2 = this.dUI84;
        if (bv3FS2 != null) {
            Intrinsics.checkNotNull(bv3FS2);
            bv3FS2.osx7Pl0E = this.osx7Pl0E;
        }
        Bv3FS bv3FS3 = this.osx7Pl0E;
        if (bv3FS3 != null) {
            Intrinsics.checkNotNull(bv3FS3);
            bv3FS3.dUI84 = this.dUI84;
        }
        this.osx7Pl0E = null;
        this.dUI84 = null;
        return bv3FS;
    }

    public final byte qLLw0g(int i10) {
        return this.eszJ2B0a[this.aXYSYCVY + i10];
    }

    public final /* synthetic */ void rJCQt16(Bv3FS bv3FS) {
        this.osx7Pl0E = bv3FS;
    }

    public final boolean rjljd6i() {
        VVpVRy vVpVRy = this.zDWsfFRp;
        if (vVpVRy != null) {
            return vVpVRy.aXYSYCVY();
        }
        return false;
    }

    public final /* synthetic */ void rtsRj(Bv3FS bv3FS) {
        this.dUI84 = bv3FS;
    }

    public final /* synthetic */ void sMxPLer(byte[] data, int i10) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final Bv3FS uTIfLNK0(Bv3FS segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.dUI84 = this;
        segment.osx7Pl0E = this.osx7Pl0E;
        Bv3FS bv3FS = this.osx7Pl0E;
        if (bv3FS != null) {
            Intrinsics.checkNotNull(bv3FS);
            bv3FS.dUI84 = segment;
        }
        this.osx7Pl0E = segment;
        return segment;
    }

    public final byte uYRSwDm() {
        byte[] bArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        this.aXYSYCVY = i10 + 1;
        return bArr[i10];
    }

    public final void yxejkub(byte[] dst, int i10, int i11) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        int i12 = i11 - i10;
        byte[] bArr = this.eszJ2B0a;
        int i13 = this.aXYSYCVY;
        ArraysKt.copyInto(bArr, dst, i10, i13, i13 + i12);
        this.aXYSYCVY += i12;
    }

    public final /* synthetic */ int zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final int zPJpxWz() {
        return this.eLbhX59K - this.aXYSYCVY;
    }

    public /* synthetic */ Bv3FS(byte[] bArr, int i10, int i11, VVpVRy vVpVRy, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, i10, i11, vVpVRy, z10);
    }

    public Bv3FS() {
        this.eszJ2B0a = new byte[8192];
        this.ivfTYNl = true;
        this.zDWsfFRp = null;
    }

    public Bv3FS(byte[] bArr, int i10, int i11, VVpVRy vVpVRy, boolean z10) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = vVpVRy;
        this.ivfTYNl = z10;
    }
}
