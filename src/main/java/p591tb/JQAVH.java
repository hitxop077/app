package p591tb;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JQAVH implements Gyx10a {
    public final MY3jR gmzPK;
    public final HicDZW njNibPNp;
    public boolean vo5p9AUA;

    public JQAVH(HicDZW source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.njNibPNp = source;
        this.gmzPK = new MY3jR();
    }

    @Override // p591tb.Gyx10a
    public void ceTXybVl(long j10) throws EOFException {
        if (request(j10)) {
            return;
        }
        throw new EOFException("Source doesn't contain required number of bytes (" + j10 + ").");
    }

    @Override // p591tb.HicDZW, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.vo5p9AUA) {
            return;
        }
        this.vo5p9AUA = true;
        this.njNibPNp.close();
        this.gmzPK.eszJ2B0a();
    }

    @Override // p591tb.Gyx10a
    public boolean d3penA() {
        if (this.vo5p9AUA) {
            throw new IllegalStateException("Source is closed.");
        }
        return this.gmzPK.d3penA() && this.njNibPNp.rFPiQv6(this.gmzPK, 8192L) == -1;
    }

    @Override // p591tb.Gyx10a
    public int gUh8W(byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        AXWzg4r.eszJ2B0a(sink.length, i10, i11);
        if (this.gmzPK.rjljd6i() == 0 && this.njNibPNp.rFPiQv6(this.gmzPK, 8192L) == -1) {
            return -1;
        }
        return this.gmzPK.gUh8W(sink, i10, ((int) Math.min(i11 - i10, this.gmzPK.rjljd6i())) + i10);
    }

    @Override // p591tb.Gyx10a
    public Gyx10a peek() {
        if (this.vo5p9AUA) {
            throw new IllegalStateException("Source is closed.");
        }
        return LNd998w.eszJ2B0a(new W7Cnq5(this));
    }

    @Override // p591tb.HicDZW
    public long rFPiQv6(MY3jR sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.vo5p9AUA) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.gmzPK.rjljd6i() == 0 && this.njNibPNp.rFPiQv6(this.gmzPK, 8192L) == -1) {
            return -1L;
        }
        return this.gmzPK.rFPiQv6(sink, Math.min(j10, this.gmzPK.rjljd6i()));
    }

    @Override // p591tb.Gyx10a
    public byte readByte() throws EOFException {
        ceTXybVl(1L);
        return this.gmzPK.readByte();
    }

    @Override // p591tb.Gyx10a
    public boolean request(long j10) {
        if (this.vo5p9AUA) {
            throw new IllegalStateException("Source is closed.");
        }
        if (j10 >= 0) {
            while (this.gmzPK.rjljd6i() < j10) {
                if (this.njNibPNp.rFPiQv6(this.gmzPK, 8192L) == -1) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException(("byteCount: " + j10).toString());
    }

    public String toString() {
        return "buffered(" + this.njNibPNp + ')';
    }

    @Override // p591tb.Gyx10a
    public void u4hrVG5i(GU39Hcg sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            ceTXybVl(j10);
            this.gmzPK.u4hrVG5i(sink, j10);
        } catch (EOFException e10) {
            sink.q621agW(this.gmzPK, this.gmzPK.rjljd6i());
            throw e10;
        }
    }

    @Override // p591tb.Gyx10a
    public long ygu2r(GU39Hcg sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = 0;
        while (this.njNibPNp.rFPiQv6(this.gmzPK, 8192L) != -1) {
            long jIvfTYNl = this.gmzPK.ivfTYNl();
            if (jIvfTYNl > 0) {
                j10 += jIvfTYNl;
                sink.q621agW(this.gmzPK, jIvfTYNl);
            }
        }
        if (this.gmzPK.rjljd6i() <= 0) {
            return j10;
        }
        long jRjljd6i = j10 + this.gmzPK.rjljd6i();
        MY3jR mY3jR = this.gmzPK;
        sink.q621agW(mY3jR, mY3jR.rjljd6i());
        return jRjljd6i;
    }

    @Override // p591tb.Gyx10a
    public MY3jR zDWsfFRp() {
        return this.gmzPK;
    }
}
