package Xq;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Bv3FS implements Closeable, AutoCloseable {
    public final cr.N1vNRFSd.MY3jR ca3iT;
    public boolean dNE3s;
    public final long fdmP9GD;
    public final Random gmzPK;
    public MY3jR i2VlO;
    public final boolean njNibPNp;
    public final p090cr.N1vNRFSd pz7TsV;
    public final p090cr.XbU7b vo5p9AUA;
    public final p090cr.N1vNRFSd vskcqLTQ;
    public final boolean xINpNt2d;
    public final boolean zYD7SXW6;
    public final byte[] zigsCJW;

    public Bv3FS(boolean z10, p090cr.XbU7b sink, Random random, boolean z11, boolean z12, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(random, "random");
        this.njNibPNp = z10;
        this.vo5p9AUA = sink;
        this.gmzPK = random;
        this.zYD7SXW6 = z11;
        this.xINpNt2d = z12;
        this.fdmP9GD = j10;
        this.vskcqLTQ = new p090cr.N1vNRFSd();
        this.pz7TsV = sink.zDWsfFRp();
        this.zigsCJW = z10 ? new byte[4] : null;
        this.ca3iT = z10 ? new cr.N1vNRFSd.MY3jR() : null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        MY3jR mY3jR = this.i2VlO;
        if (mY3jR != null) {
            mY3jR.close();
        }
    }

    public final void dUI84(p090cr.GU39Hcg payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        ivfTYNl(9, payload);
    }

    public final void eszJ2B0a(int i10, p090cr.GU39Hcg gU39Hcg) {
        p090cr.GU39Hcg gU39HcgYeAakhkZ = p090cr.GU39Hcg.EMPTY;
        if (i10 != 0 || gU39Hcg != null) {
            if (i10 != 0) {
                JQAVH.eszJ2B0a.eLbhX59K(i10);
            }
            p090cr.N1vNRFSd n1vNRFSd = new p090cr.N1vNRFSd();
            n1vNRFSd.cS1hSU(i10);
            if (gU39Hcg != null) {
                n1vNRFSd.kuaYnerb(gU39Hcg);
            }
            gU39HcgYeAakhkZ = n1vNRFSd.yeAakhkZ();
        }
        try {
            ivfTYNl(8, gU39HcgYeAakhkZ);
        } finally {
            this.dNE3s = true;
        }
    }

    public final void ivfTYNl(int i10, p090cr.GU39Hcg gU39Hcg) throws IOException {
        if (this.dNE3s) {
            throw new IOException("closed");
        }
        int size = gU39Hcg.size();
        if (size > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.pz7TsV.bJd1xA(i10 | 128);
        if (this.njNibPNp) {
            this.pz7TsV.bJd1xA(size | 128);
            Random random = this.gmzPK;
            byte[] bArr = this.zigsCJW;
            Intrinsics.checkNotNull(bArr);
            random.nextBytes(bArr);
            this.pz7TsV.pGHyP(this.zigsCJW);
            if (size > 0) {
                long size2 = this.pz7TsV.size();
                this.pz7TsV.kuaYnerb(gU39Hcg);
                p090cr.N1vNRFSd n1vNRFSd = this.pz7TsV;
                cr.N1vNRFSd.MY3jR mY3jR = this.ca3iT;
                Intrinsics.checkNotNull(mY3jR);
                n1vNRFSd.n84TFkA9(mY3jR);
                this.ca3iT.dUI84(size2);
                JQAVH.eszJ2B0a.aXYSYCVY(this.ca3iT, this.zigsCJW);
                this.ca3iT.close();
            }
        } else {
            this.pz7TsV.bJd1xA(size);
            this.pz7TsV.kuaYnerb(gU39Hcg);
        }
        this.vo5p9AUA.flush();
    }

    public final void oZ7qYn(p090cr.GU39Hcg payload) throws IOException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        ivfTYNl(10, payload);
    }

    public final void osx7Pl0E(int i10, p090cr.GU39Hcg data) throws IOException {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.dNE3s) {
            throw new IOException("closed");
        }
        this.vskcqLTQ.kuaYnerb(data);
        int i11 = i10 | 128;
        if (this.zYD7SXW6 && data.size() >= this.fdmP9GD) {
            MY3jR mY3jR = this.i2VlO;
            if (mY3jR == null) {
                mY3jR = new MY3jR(this.xINpNt2d);
                this.i2VlO = mY3jR;
            }
            mY3jR.eszJ2B0a(this.vskcqLTQ);
            i11 = i10 | 192;
        }
        long size = this.vskcqLTQ.size();
        this.pz7TsV.bJd1xA(i11);
        int i12 = this.njNibPNp ? 128 : 0;
        if (size <= 125) {
            this.pz7TsV.bJd1xA(i12 | ((int) size));
        } else if (size <= 65535) {
            this.pz7TsV.bJd1xA(i12 | 126);
            this.pz7TsV.cS1hSU((int) size);
        } else {
            this.pz7TsV.bJd1xA(i12 | 127);
            this.pz7TsV.r5PETn(size);
        }
        if (this.njNibPNp) {
            Random random = this.gmzPK;
            byte[] bArr = this.zigsCJW;
            Intrinsics.checkNotNull(bArr);
            random.nextBytes(bArr);
            this.pz7TsV.pGHyP(this.zigsCJW);
            if (size > 0) {
                p090cr.N1vNRFSd n1vNRFSd = this.vskcqLTQ;
                cr.N1vNRFSd.MY3jR mY3jR2 = this.ca3iT;
                Intrinsics.checkNotNull(mY3jR2);
                n1vNRFSd.n84TFkA9(mY3jR2);
                this.ca3iT.dUI84(0L);
                JQAVH.eszJ2B0a.aXYSYCVY(this.ca3iT, this.zigsCJW);
                this.ca3iT.close();
            }
        }
        this.pz7TsV.write(this.vskcqLTQ, size);
        this.vo5p9AUA.pCNha();
    }
}
