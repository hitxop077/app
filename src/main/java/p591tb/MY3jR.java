package p591tb;

import java.io.EOFException;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import p710xb.AAnYcst;
import p710xb.LNd998w;
import p710xb.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements Gyx10a, VI3TfJlk {
    public long gmzPK;
    public Bv3FS njNibPNp;
    public Bv3FS vo5p9AUA;

    @Override // p591tb.VI3TfJlk
    public void ax4dV(HicDZW source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        long j11 = j10;
        while (j11 > 0) {
            long jRFPiQv6 = source.rFPiQv6(this, j11);
            if (jRFPiQv6 == -1) {
                throw new EOFException("Source exhausted before reading " + j10 + " bytes. Only " + (j10 - j11) + " were read.");
            }
            j11 -= jRFPiQv6;
        }
    }

    @Override // p591tb.Gyx10a
    public void ceTXybVl(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (rjljd6i() >= j10) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + rjljd6i() + ", required: " + j10 + ')');
    }

    @Override // p591tb.Gyx10a
    public boolean d3penA() {
        return rjljd6i() == 0;
    }

    public final byte dUI84(long j10) {
        long j11 = 0;
        if (j10 < 0 || j10 >= rjljd6i()) {
            throw new IndexOutOfBoundsException("position (" + j10 + ") is not within the range [0..size(" + rjljd6i() + "))");
        }
        if (j10 == 0) {
            Bv3FS bv3FS = this.njNibPNp;
            Intrinsics.checkNotNull(bv3FS);
            return bv3FS.qLLw0g(0);
        }
        if (oZ7qYn() == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (rjljd6i() - j10 >= j10) {
            Bv3FS bv3FSOZ7qYn = oZ7qYn();
            while (bv3FSOZ7qYn != null) {
                long jZDWsfFRp = ((long) (bv3FSOZ7qYn.zDWsfFRp() - bv3FSOZ7qYn.osx7Pl0E())) + j11;
                if (jZDWsfFRp > j10) {
                    break;
                }
                bv3FSOZ7qYn = bv3FSOZ7qYn.ivfTYNl();
                j11 = jZDWsfFRp;
            }
            Intrinsics.checkNotNull(bv3FSOZ7qYn);
            return bv3FSOZ7qYn.qLLw0g((int) (j10 - j11));
        }
        Bv3FS bv3FSQLLw0g = qLLw0g();
        long jRjljd6i = rjljd6i();
        while (bv3FSQLLw0g != null && jRjljd6i > j10) {
            jRjljd6i -= (long) (bv3FSQLLw0g.zDWsfFRp() - bv3FSQLLw0g.osx7Pl0E());
            if (jRjljd6i <= j10) {
                break;
            }
            bv3FSQLLw0g = bv3FSQLLw0g.dUI84();
        }
        Intrinsics.checkNotNull(bv3FSQLLw0g);
        return bv3FSQLLw0g.qLLw0g((int) (j10 - jRjljd6i));
    }

    public final void eszJ2B0a() throws EOFException {
        skip(rjljd6i());
    }

    @Override // p591tb.Gyx10a
    public int gUh8W(byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        AXWzg4r.eszJ2B0a(sink.length, i10, i11);
        Bv3FS bv3FS = this.njNibPNp;
        if (bv3FS == null) {
            return -1;
        }
        int iMin = Math.min(i11 - i10, bv3FS.zPJpxWz());
        bv3FS.yxejkub(sink, i10, i10 + iMin);
        this.gmzPK -= (long) iMin;
        if (SFMiYa.eszJ2B0a(bv3FS)) {
            q1ORKN();
        }
        return iMin;
    }

    public final long ivfTYNl() {
        long jRjljd6i = rjljd6i();
        if (jRjljd6i == 0) {
            return 0L;
        }
        Bv3FS bv3FS = this.vo5p9AUA;
        Intrinsics.checkNotNull(bv3FS);
        return (bv3FS.zDWsfFRp() >= 8192 || !bv3FS.ivfTYNl) ? jRjljd6i : jRjljd6i - ((long) (bv3FS.zDWsfFRp() - bv3FS.osx7Pl0E()));
    }

    public final Void jAM6dcNA(long j10) throws EOFException {
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + rjljd6i() + ", required: " + j10 + ')');
    }

    @Override // p591tb.VI3TfJlk
    public long nMgzJAb(HicDZW source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long jRFPiQv6 = source.rFPiQv6(this, 8192L);
            if (jRFPiQv6 == -1) {
                return j10;
            }
            j10 += jRFPiQv6;
        }
    }

    public final /* synthetic */ Bv3FS oZ7qYn() {
        return this.njNibPNp;
    }

    @Override // p591tb.VI3TfJlk
    public void oZuW0(byte b10) {
        rtsRj(1).c1pvtY(b10);
        this.gmzPK++;
    }

    public final void osx7Pl0E(MY3jR out, long j10, long j11) {
        Intrinsics.checkNotNullParameter(out, "out");
        AXWzg4r.eszJ2B0a(rjljd6i(), j10, j11);
        if (j10 == j11) {
            return;
        }
        long jZDWsfFRp = j11 - j10;
        out.gmzPK += jZDWsfFRp;
        Bv3FS bv3FSIvfTYNl = this.njNibPNp;
        long jZDWsfFRp2 = j10;
        while (true) {
            Intrinsics.checkNotNull(bv3FSIvfTYNl);
            if (jZDWsfFRp2 < bv3FSIvfTYNl.zDWsfFRp() - bv3FSIvfTYNl.osx7Pl0E()) {
                break;
            }
            jZDWsfFRp2 -= (long) (bv3FSIvfTYNl.zDWsfFRp() - bv3FSIvfTYNl.osx7Pl0E());
            bv3FSIvfTYNl = bv3FSIvfTYNl.ivfTYNl();
        }
        while (jZDWsfFRp > 0) {
            Intrinsics.checkNotNull(bv3FSIvfTYNl);
            Bv3FS bv3FSOyaOvpOs = bv3FSIvfTYNl.oyaOvpOs();
            bv3FSOyaOvpOs.jAM6dcNA(bv3FSOyaOvpOs.osx7Pl0E() + ((int) jZDWsfFRp2));
            bv3FSOyaOvpOs.mTWLV(Math.min(bv3FSOyaOvpOs.osx7Pl0E() + ((int) jZDWsfFRp), bv3FSOyaOvpOs.zDWsfFRp()));
            if (out.oZ7qYn() == null) {
                out.uYRSwDm(bv3FSOyaOvpOs);
                out.rJCQt16(bv3FSOyaOvpOs);
            } else {
                Bv3FS bv3FSQLLw0g = out.qLLw0g();
                Intrinsics.checkNotNull(bv3FSQLLw0g);
                out.rJCQt16(bv3FSQLLw0g.uTIfLNK0(bv3FSOyaOvpOs));
            }
            jZDWsfFRp -= (long) (bv3FSOyaOvpOs.zDWsfFRp() - bv3FSOyaOvpOs.osx7Pl0E());
            bv3FSIvfTYNl = bv3FSIvfTYNl.ivfTYNl();
            jZDWsfFRp2 = 0;
        }
    }

    @Override // p591tb.Gyx10a
    public Gyx10a peek() {
        return LNd998w.eszJ2B0a(new W7Cnq5(this));
    }

    public final void q1ORKN() {
        Bv3FS bv3FS = this.njNibPNp;
        Intrinsics.checkNotNull(bv3FS);
        Bv3FS bv3FSIvfTYNl = bv3FS.ivfTYNl();
        this.njNibPNp = bv3FSIvfTYNl;
        if (bv3FSIvfTYNl == null) {
            this.vo5p9AUA = null;
        } else {
            bv3FSIvfTYNl.rtsRj(null);
        }
        bv3FS.rJCQt16(null);
        U080F.zDWsfFRp(bv3FS);
    }

    @Override // p591tb.GU39Hcg
    public void q621agW(MY3jR source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source == this) {
            throw new IllegalArgumentException("source == this");
        }
        AXWzg4r.aXYSYCVY(source.gmzPK, 0L, j10);
        while (j10 > 0) {
            Bv3FS bv3FS = source.njNibPNp;
            Intrinsics.checkNotNull(bv3FS);
            if (j10 < bv3FS.zPJpxWz()) {
                Bv3FS bv3FS2 = this.vo5p9AUA;
                if (bv3FS2 != null && bv3FS2.ivfTYNl) {
                    if ((((long) bv3FS2.zDWsfFRp()) + j10) - ((long) (bv3FS2.rjljd6i() ? 0 : bv3FS2.osx7Pl0E())) <= 8192) {
                        Bv3FS bv3FS3 = source.njNibPNp;
                        Intrinsics.checkNotNull(bv3FS3);
                        bv3FS3.eImdmIyv(bv3FS2, (int) j10);
                        source.gmzPK -= j10;
                        this.gmzPK += j10;
                        return;
                    }
                }
                Bv3FS bv3FS4 = source.njNibPNp;
                Intrinsics.checkNotNull(bv3FS4);
                source.njNibPNp = bv3FS4.n84TFkA9((int) j10);
            }
            Bv3FS bv3FS5 = source.njNibPNp;
            Intrinsics.checkNotNull(bv3FS5);
            long jZPJpxWz = bv3FS5.zPJpxWz();
            Bv3FS bv3FSQ1ORKN = bv3FS5.q1ORKN();
            source.njNibPNp = bv3FSQ1ORKN;
            if (bv3FSQ1ORKN == null) {
                source.vo5p9AUA = null;
            }
            if (oZ7qYn() == null) {
                uYRSwDm(bv3FS5);
                rJCQt16(bv3FS5);
            } else {
                Bv3FS bv3FSQLLw0g = qLLw0g();
                Intrinsics.checkNotNull(bv3FSQLLw0g);
                rJCQt16(bv3FSQLLw0g.uTIfLNK0(bv3FS5).eszJ2B0a());
                Bv3FS bv3FSQLLw0g2 = qLLw0g();
                Intrinsics.checkNotNull(bv3FSQLLw0g2);
                if (bv3FSQLLw0g2.dUI84() == null) {
                    uYRSwDm(qLLw0g());
                }
            }
            source.gmzPK -= jZPJpxWz;
            this.gmzPK += jZPJpxWz;
            j10 -= jZPJpxWz;
        }
    }

    public final /* synthetic */ Bv3FS qLLw0g() {
        return this.vo5p9AUA;
    }

    @Override // p591tb.HicDZW
    public long rFPiQv6(MY3jR sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        if (rjljd6i() == 0) {
            return -1L;
        }
        if (j10 > rjljd6i()) {
            j10 = rjljd6i();
        }
        sink.q621agW(this, j10);
        return j10;
    }

    public final /* synthetic */ void rJCQt16(Bv3FS bv3FS) {
        this.vo5p9AUA = bv3FS;
    }

    @Override // p591tb.Gyx10a
    public byte readByte() throws EOFException {
        Bv3FS bv3FS = this.njNibPNp;
        if (bv3FS == null) {
            jAM6dcNA(1L);
            throw new KotlinNothingValueException();
        }
        int iZPJpxWz = bv3FS.zPJpxWz();
        if (iZPJpxWz == 0) {
            q1ORKN();
            return readByte();
        }
        byte bUYRSwDm = bv3FS.uYRSwDm();
        this.gmzPK--;
        if (iZPJpxWz == 1) {
            q1ORKN();
        }
        return bUYRSwDm;
    }

    @Override // p591tb.Gyx10a
    public boolean request(long j10) {
        if (j10 >= 0) {
            return rjljd6i() >= j10;
        }
        throw new IllegalArgumentException(("byteCount: " + j10 + " < 0").toString());
    }

    public final long rjljd6i() {
        return this.gmzPK;
    }

    public final /* synthetic */ Bv3FS rtsRj(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException(("unexpected capacity (" + i10 + "), should be in range [1, 8192]").toString());
        }
        Bv3FS bv3FS = this.vo5p9AUA;
        if (bv3FS == null) {
            Bv3FS bv3FSOsx7Pl0E = U080F.osx7Pl0E();
            this.njNibPNp = bv3FSOsx7Pl0E;
            this.vo5p9AUA = bv3FSOsx7Pl0E;
            return bv3FSOsx7Pl0E;
        }
        Intrinsics.checkNotNull(bv3FS);
        if (bv3FS.zDWsfFRp() + i10 <= 8192 && bv3FS.ivfTYNl) {
            return bv3FS;
        }
        Bv3FS bv3FSUTIfLNK0 = bv3FS.uTIfLNK0(U080F.osx7Pl0E());
        this.vo5p9AUA = bv3FSUTIfLNK0;
        return bv3FSUTIfLNK0;
    }

    public void skip(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        long j11 = j10;
        while (j11 > 0) {
            Bv3FS bv3FS = this.njNibPNp;
            if (bv3FS == null) {
                throw new EOFException("Buffer exhausted before skipping " + j10 + " bytes.");
            }
            int iMin = (int) Math.min(j11, bv3FS.zDWsfFRp() - bv3FS.osx7Pl0E());
            long j12 = iMin;
            this.gmzPK -= j12;
            j11 -= j12;
            bv3FS.jAM6dcNA(bv3FS.osx7Pl0E() + iMin);
            if (bv3FS.osx7Pl0E() == bv3FS.zDWsfFRp()) {
                q1ORKN();
            }
        }
    }

    public String toString() {
        if (rjljd6i() == 0) {
            return "Buffer(size=0)";
        }
        long j10 = 64;
        int iMin = (int) Math.min(j10, rjljd6i());
        StringBuilder sb2 = new StringBuilder((iMin * 2) + (rjljd6i() > j10 ? 1 : 0));
        LNd998w lNd998w = LNd998w.eszJ2B0a;
        int i10 = 0;
        for (Bv3FS bv3FSOZ7qYn = oZ7qYn(); bv3FSOZ7qYn != null; bv3FSOZ7qYn = bv3FSOZ7qYn.ivfTYNl()) {
            AAnYcst aAnYcst = N1vNRFSd.eszJ2B0a;
            int i11 = 0;
            while (i10 < iMin && i11 < bv3FSOZ7qYn.zPJpxWz()) {
                int i12 = i11 + 1;
                byte bEszJ2B0a = aAnYcst.eszJ2B0a(bv3FSOZ7qYn, i11);
                i10++;
                sb2.append(AXWzg4r.eLbhX59K()[(bEszJ2B0a >> 4) & 15]);
                sb2.append(AXWzg4r.eLbhX59K()[bEszJ2B0a & 15]);
                i11 = i12;
            }
        }
        if (rjljd6i() > j10) {
            sb2.append(Typography.ellipsis);
        }
        return "Buffer(size=" + rjljd6i() + " hex=" + ((Object) sb2) + ')';
    }

    @Override // p591tb.Gyx10a
    public void u4hrVG5i(GU39Hcg sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount (" + j10 + ") < 0").toString());
        }
        if (rjljd6i() >= j10) {
            sink.q621agW(this, j10);
            return;
        }
        sink.q621agW(this, rjljd6i());
        throw new EOFException("Buffer exhausted before writing " + j10 + " bytes. Only " + rjljd6i() + " bytes were written.");
    }

    public final /* synthetic */ void uTIfLNK0() {
        Bv3FS bv3FS = this.vo5p9AUA;
        Intrinsics.checkNotNull(bv3FS);
        Bv3FS bv3FSDUI84 = bv3FS.dUI84();
        this.vo5p9AUA = bv3FSDUI84;
        if (bv3FSDUI84 == null) {
            this.njNibPNp = null;
        } else {
            bv3FSDUI84.rJCQt16(null);
        }
        bv3FS.rtsRj(null);
        U080F.zDWsfFRp(bv3FS);
    }

    public final /* synthetic */ void uYRSwDm(Bv3FS bv3FS) {
        this.njNibPNp = bv3FS;
    }

    @Override // p591tb.VI3TfJlk
    public void write(byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        AXWzg4r.eszJ2B0a(source.length, i10, i11);
        int i12 = i10;
        while (i12 < i11) {
            Bv3FS bv3FSRtsRj = rtsRj(1);
            int iMin = Math.min(i11 - i12, bv3FSRtsRj.oZ7qYn()) + i12;
            bv3FSRtsRj.bsO5Vo(source, i12, iMin);
            i12 = iMin;
        }
        this.gmzPK += (long) (i11 - i10);
    }

    @Override // p591tb.Gyx10a
    public long ygu2r(GU39Hcg sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long jRjljd6i = rjljd6i();
        if (jRjljd6i > 0) {
            sink.q621agW(this, jRjljd6i);
        }
        return jRjljd6i;
    }

    public final /* synthetic */ void yxejkub(long j10) {
        this.gmzPK = j10;
    }

    public final /* synthetic */ long zPJpxWz() {
        return this.gmzPK;
    }

    @Override // p591tb.HicDZW, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    @Override // p591tb.Gyx10a
    public MY3jR zDWsfFRp() {
        return this;
    }
}
