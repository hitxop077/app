package p090cr;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O0DWnU implements XbU7b {
    public boolean gmzPK;
    public final FsJiNjAN njNibPNp;
    public final N1vNRFSd vo5p9AUA;

    public O0DWnU(FsJiNjAN sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.njNibPNp = sink;
        this.vo5p9AUA = new N1vNRFSd();
    }

    @Override // p090cr.XbU7b
    public XbU7b bJd1xA(int i10) {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.bJd1xA(i10);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b
    public XbU7b cNOKsX(long j10) {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.cNOKsX(j10);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b
    public XbU7b cS1hSU(int i10) {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.cS1hSU(i10);
        return wsnPLH();
    }

    @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.gmzPK) {
            return;
        }
        if (this.vo5p9AUA.size() > 0) {
            FsJiNjAN fsJiNjAN = this.njNibPNp;
            N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            fsJiNjAN.write(n1vNRFSd, n1vNRFSd.size());
        }
        th = null;
        try {
            this.njNibPNp.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.gmzPK = true;
        if (th != null) {
            throw th;
        }
    }

    public XbU7b eszJ2B0a(int i10) {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.nZaGFW(i10);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b, p090cr.FsJiNjAN, java.io.Flushable
    public void flush() {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        if (this.vo5p9AUA.size() > 0) {
            FsJiNjAN fsJiNjAN = this.njNibPNp;
            N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            fsJiNjAN.write(n1vNRFSd, n1vNRFSd.size());
        }
        this.njNibPNp.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.gmzPK;
    }

    @Override // p090cr.XbU7b
    public XbU7b ixFdeR(long j10) {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.ixFdeR(j10);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b
    public XbU7b kuaYnerb(GU39Hcg byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.kuaYnerb(byteString);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b
    public XbU7b p5ixf7A(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.p5ixf7A(string);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b
    public XbU7b pCNha() {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        long size = this.vo5p9AUA.size();
        if (size > 0) {
            this.njNibPNp.write(this.vo5p9AUA, size);
        }
        return this;
    }

    @Override // p090cr.XbU7b
    public XbU7b pGHyP(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.pGHyP(source);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b
    public XbU7b supclA(String string, int i10, int i11) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.supclA(string, i10, i11);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b
    public XbU7b tLvuDX9(int i10) {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.tLvuDX9(i10);
        return wsnPLH();
    }

    @Override // p090cr.FsJiNjAN
    public ECK8f timeout() {
        return this.njNibPNp.timeout();
    }

    public String toString() {
        return "buffer(" + this.njNibPNp + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.vo5p9AUA.write(source);
        wsnPLH();
        return iWrite;
    }

    @Override // p090cr.XbU7b
    public XbU7b wsnPLH() {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        long jOsx7Pl0E = this.vo5p9AUA.osx7Pl0E();
        if (jOsx7Pl0E > 0) {
            this.njNibPNp.write(this.vo5p9AUA, jOsx7Pl0E);
        }
        return this;
    }

    @Override // p090cr.XbU7b
    public XbU7b yiLiUsMh(int i10) {
        if (this.gmzPK) {
            throw new IllegalStateException("closed");
        }
        this.vo5p9AUA.yiLiUsMh(i10);
        return wsnPLH();
    }

    @Override // p090cr.XbU7b
    public long ywA25jds(Kuh1mAB7 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this.vo5p9AUA, 8192L);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
            wsnPLH();
        }
    }

    @Override // p090cr.XbU7b
    public N1vNRFSd zDWsfFRp() {
        return this.vo5p9AUA;
    }

    @Override // p090cr.FsJiNjAN
    public void write(N1vNRFSd source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.gmzPK) {
            this.vo5p9AUA.write(source, j10);
            wsnPLH();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p090cr.XbU7b
    public XbU7b write(byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.gmzPK) {
            this.vo5p9AUA.write(source, i10, i11);
            return wsnPLH();
        }
        throw new IllegalStateException("closed");
    }
}
