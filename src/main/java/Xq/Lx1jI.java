package Xq;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Lx1jI implements Closeable, AutoCloseable {
    public final p090cr.N1vNRFSd bBHqyf;
    public final byte[] cOkM2;
    public final p090cr.N1vNRFSd ca3iT;
    public boolean dNE3s;
    public boolean fdmP9GD;
    public final MY3jR gmzPK;
    public boolean i2VlO;
    public final boolean njNibPNp;
    public long pz7TsV;
    public final cr.N1vNRFSd.MY3jR sRtu3PUY;
    public final p090cr.W7Cnq5 vo5p9AUA;
    public int vskcqLTQ;
    public final boolean xINpNt2d;
    public RFQ3AA8 xnFvJEz;
    public final boolean zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(int i10, String str);

        void eLbhX59K(String str);

        void eszJ2B0a(p090cr.GU39Hcg gU39Hcg);

        void ivfTYNl(p090cr.GU39Hcg gU39Hcg);

        void zDWsfFRp(p090cr.GU39Hcg gU39Hcg);
    }

    public Lx1jI(boolean z10, p090cr.W7Cnq5 source, MY3jR frameCallback, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(frameCallback, "frameCallback");
        this.njNibPNp = z10;
        this.vo5p9AUA = source;
        this.gmzPK = frameCallback;
        this.zYD7SXW6 = z11;
        this.xINpNt2d = z12;
        this.ca3iT = new p090cr.N1vNRFSd();
        this.bBHqyf = new p090cr.N1vNRFSd();
        this.cOkM2 = z10 ? null : new byte[4];
        this.sRtu3PUY = z10 ? null : new cr.N1vNRFSd.MY3jR();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        RFQ3AA8 rfq3aa8 = this.xnFvJEz;
        if (rfq3aa8 != null) {
            rfq3aa8.close();
        }
    }

    public final void dUI84() throws IOException {
        while (!this.fdmP9GD) {
            long j10 = this.pz7TsV;
            if (j10 > 0) {
                this.vo5p9AUA.h50zL1N(this.bBHqyf, j10);
                if (!this.njNibPNp) {
                    p090cr.N1vNRFSd n1vNRFSd = this.bBHqyf;
                    cr.N1vNRFSd.MY3jR mY3jR = this.sRtu3PUY;
                    Intrinsics.checkNotNull(mY3jR);
                    n1vNRFSd.n84TFkA9(mY3jR);
                    this.sRtu3PUY.dUI84(this.bBHqyf.size() - this.pz7TsV);
                    JQAVH jqavh = JQAVH.eszJ2B0a;
                    cr.N1vNRFSd.MY3jR mY3jR2 = this.sRtu3PUY;
                    byte[] bArr = this.cOkM2;
                    Intrinsics.checkNotNull(bArr);
                    jqavh.aXYSYCVY(mY3jR2, bArr);
                    this.sRtu3PUY.close();
                }
            }
            if (this.dNE3s) {
                return;
            }
            rjljd6i();
            if (this.vskcqLTQ != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Hq.Lx1jI.sMxPLer(this.vskcqLTQ));
            }
        }
        throw new IOException("closed");
    }

    public final void eszJ2B0a() throws IOException {
        osx7Pl0E();
        if (this.i2VlO) {
            ivfTYNl();
        } else {
            oZ7qYn();
        }
    }

    public final void ivfTYNl() throws ProtocolException, EOFException {
        short s10;
        String strJdF33N;
        long j10 = this.pz7TsV;
        if (j10 > 0) {
            this.vo5p9AUA.h50zL1N(this.ca3iT, j10);
            if (!this.njNibPNp) {
                p090cr.N1vNRFSd n1vNRFSd = this.ca3iT;
                cr.N1vNRFSd.MY3jR mY3jR = this.sRtu3PUY;
                Intrinsics.checkNotNull(mY3jR);
                n1vNRFSd.n84TFkA9(mY3jR);
                this.sRtu3PUY.dUI84(0L);
                JQAVH jqavh = JQAVH.eszJ2B0a;
                cr.N1vNRFSd.MY3jR mY3jR2 = this.sRtu3PUY;
                byte[] bArr = this.cOkM2;
                Intrinsics.checkNotNull(bArr);
                jqavh.aXYSYCVY(mY3jR2, bArr);
                this.sRtu3PUY.close();
            }
        }
        switch (this.vskcqLTQ) {
            case 8:
                long size = this.ca3iT.size();
                if (size == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (size != 0) {
                    s10 = this.ca3iT.readShort();
                    strJdF33N = this.ca3iT.jdF33N();
                    String strEszJ2B0a = JQAVH.eszJ2B0a.eszJ2B0a(s10);
                    if (strEszJ2B0a != null) {
                        throw new ProtocolException(strEszJ2B0a);
                    }
                } else {
                    s10 = 1005;
                    strJdF33N = "";
                }
                this.gmzPK.aXYSYCVY(s10, strJdF33N);
                this.fdmP9GD = true;
                return;
            case 9:
                this.gmzPK.ivfTYNl(this.ca3iT.yeAakhkZ());
                return;
            case 10:
                this.gmzPK.zDWsfFRp(this.ca3iT.yeAakhkZ());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Hq.Lx1jI.sMxPLer(this.vskcqLTQ));
        }
    }

    public final void oZ7qYn() throws IOException {
        int i10 = this.vskcqLTQ;
        if (i10 != 1 && i10 != 2) {
            throw new ProtocolException("Unknown opcode: " + Hq.Lx1jI.sMxPLer(i10));
        }
        dUI84();
        if (this.zigsCJW) {
            RFQ3AA8 rfq3aa8 = this.xnFvJEz;
            if (rfq3aa8 == null) {
                rfq3aa8 = new RFQ3AA8(this.xINpNt2d);
                this.xnFvJEz = rfq3aa8;
            }
            rfq3aa8.eszJ2B0a(this.bBHqyf);
        }
        if (i10 == 1) {
            this.gmzPK.eLbhX59K(this.bBHqyf.jdF33N());
        } else {
            this.gmzPK.eszJ2B0a(this.bBHqyf.yeAakhkZ());
        }
    }

    public final void osx7Pl0E() throws IOException {
        boolean z10;
        if (this.fdmP9GD) {
            throw new IOException("closed");
        }
        long jRjljd6i = this.vo5p9AUA.timeout().rjljd6i();
        this.vo5p9AUA.timeout().eLbhX59K();
        try {
            int iAXYSYCVY = Hq.GU39Hcg.aXYSYCVY(this.vo5p9AUA.readByte(), 255);
            this.vo5p9AUA.timeout().oZ7qYn(jRjljd6i, TimeUnit.NANOSECONDS);
            int i10 = iAXYSYCVY & 15;
            this.vskcqLTQ = i10;
            boolean z11 = (iAXYSYCVY & 128) != 0;
            this.dNE3s = z11;
            boolean z12 = (iAXYSYCVY & 8) != 0;
            this.i2VlO = z12;
            if (z12 && !z11) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z13 = (iAXYSYCVY & 64) != 0;
            if (i10 == 1 || i10 == 2) {
                if (!z13) {
                    z10 = false;
                } else {
                    if (!this.zYD7SXW6) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z10 = true;
                }
                this.zigsCJW = z10;
            } else if (z13) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iAXYSYCVY & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iAXYSYCVY & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iAXYSYCVY2 = Hq.GU39Hcg.aXYSYCVY(this.vo5p9AUA.readByte(), 255);
            boolean z14 = (iAXYSYCVY2 & 128) != 0;
            if (z14 == this.njNibPNp) {
                throw new ProtocolException(this.njNibPNp ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j10 = iAXYSYCVY2 & 127;
            this.pz7TsV = j10;
            if (j10 == 126) {
                this.pz7TsV = Hq.GU39Hcg.eLbhX59K(this.vo5p9AUA.readShort(), 65535);
            } else if (j10 == 127) {
                long j11 = this.vo5p9AUA.readLong();
                this.pz7TsV = j11;
                if (j11 < 0) {
                    throw new ProtocolException("Frame length 0x" + Hq.Lx1jI.c1pvtY(this.pz7TsV) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.i2VlO && this.pz7TsV > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z14) {
                p090cr.W7Cnq5 w7Cnq5 = this.vo5p9AUA;
                byte[] bArr = this.cOkM2;
                Intrinsics.checkNotNull(bArr);
                w7Cnq5.readFully(bArr);
            }
        } catch (Throwable th2) {
            this.vo5p9AUA.timeout().oZ7qYn(jRjljd6i, TimeUnit.NANOSECONDS);
            throw th2;
        }
    }

    public final void rjljd6i() throws IOException {
        while (!this.fdmP9GD) {
            osx7Pl0E();
            if (!this.i2VlO) {
                return;
            } else {
                ivfTYNl();
            }
        }
    }
}
