package l1vhbl;

import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;
import t3jmd7k.GMtmhHQ;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a {
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final Metadata q1ORKN;
    public final MY3jR qLLw0g;
    public final int rjljd6i;
    public final int zDWsfFRp;
    public final long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final long[] aXYSYCVY;
        public final long[] eszJ2B0a;

        public MY3jR(long[] jArr, long[] jArr2) {
            this.eszJ2B0a = jArr;
            this.aXYSYCVY = jArr2;
        }
    }

    public Gyx10a(byte[] bArr, int i10) {
        GMtmhHQ gMtmhHQ = new GMtmhHQ(bArr);
        gMtmhHQ.mTWLV(i10 * 8);
        this.eszJ2B0a = gMtmhHQ.oZ7qYn(16);
        this.aXYSYCVY = gMtmhHQ.oZ7qYn(16);
        this.eLbhX59K = gMtmhHQ.oZ7qYn(24);
        this.zDWsfFRp = gMtmhHQ.oZ7qYn(24);
        int iOZ7qYn = gMtmhHQ.oZ7qYn(20);
        this.ivfTYNl = iOZ7qYn;
        this.osx7Pl0E = zPJpxWz(iOZ7qYn);
        this.dUI84 = gMtmhHQ.oZ7qYn(3) + 1;
        int iOZ7qYn2 = gMtmhHQ.oZ7qYn(5) + 1;
        this.oZ7qYn = iOZ7qYn2;
        this.rjljd6i = ivfTYNl(iOZ7qYn2);
        this.zPJpxWz = gMtmhHQ.zPJpxWz(36);
        this.qLLw0g = null;
        this.q1ORKN = null;
    }

    public static int ivfTYNl(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 != 20) {
            return i10 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int zPJpxWz(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public Gyx10a aXYSYCVY(MY3jR mY3jR) {
        return new Gyx10a(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.dUI84, this.oZ7qYn, this.zPJpxWz, mY3jR, this.q1ORKN);
    }

    public LzHtV dUI84(byte[] bArr, Metadata metadata) {
        bArr[4] = ByteCompanionObject.MIN_VALUE;
        int i10 = this.zDWsfFRp;
        if (i10 <= 0) {
            i10 = -1;
        }
        return new LzHtV.AAnYcst().pXVfQS("audio/flac").bzHsCEa(i10).egsKh(this.dUI84).baBvqf(this.ivfTYNl).hOK23P5(Collections.singletonList(bArr)).jNLC3lHE(oZ7qYn(metadata)).gA0EO();
    }

    public Gyx10a eLbhX59K(List list) {
        return new Gyx10a(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.dUI84, this.oZ7qYn, this.zPJpxWz, this.qLLw0g, oZ7qYn(PGzD6265.eLbhX59K(list)));
    }

    public Gyx10a eszJ2B0a(List list) {
        return new Gyx10a(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.dUI84, this.oZ7qYn, this.zPJpxWz, this.qLLw0g, oZ7qYn(new Metadata(list)));
    }

    public Metadata oZ7qYn(Metadata metadata) {
        Metadata metadata2 = this.q1ORKN;
        return metadata2 == null ? metadata : metadata2.aXYSYCVY(metadata);
    }

    public long osx7Pl0E() {
        long j10 = this.zPJpxWz;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.ivfTYNl);
    }

    public long rjljd6i(long j10) {
        return YcaGN.rJCQt16((j10 * ((long) this.ivfTYNl)) / 1000000, 0L, this.zPJpxWz - 1);
    }

    public long zDWsfFRp() {
        long j10;
        long j11;
        int i10 = this.zDWsfFRp;
        if (i10 > 0) {
            j10 = (((long) i10) + ((long) this.eLbhX59K)) / 2;
            j11 = 1;
        } else {
            int i11 = this.eszJ2B0a;
            j10 = ((((i11 != this.aXYSYCVY || i11 <= 0) ? 4096L : i11) * ((long) this.dUI84)) * ((long) this.oZ7qYn)) / 8;
            j11 = 64;
        }
        return j10 + j11;
    }

    public Gyx10a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, MY3jR mY3jR, Metadata metadata) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = i13;
        this.ivfTYNl = i14;
        this.osx7Pl0E = zPJpxWz(i14);
        this.dUI84 = i15;
        this.oZ7qYn = i16;
        this.rjljd6i = ivfTYNl(i16);
        this.zPJpxWz = j10;
        this.qLLw0g = mY3jR;
        this.q1ORKN = metadata;
    }
}
