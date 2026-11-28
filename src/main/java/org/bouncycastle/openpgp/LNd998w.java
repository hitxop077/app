package org.bouncycastle.openpgp;

import java.io.IOException;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements EY5bX {
    public OutputStream aXYSYCVY;
    public List dUI84;
    public boolean eLbhX59K;
    public p754yr.XbU7b eszJ2B0a;
    public OutputStream ivfTYNl;
    public int oZ7qYn;
    public Es.Lx1jI osx7Pl0E;
    public SecureRandom rjljd6i;
    public Es.Bv3FS zDWsfFRp;

    public class MY3jR extends p754yr.XbU7b {
        public MY3jR(OutputStream outputStream, int i10, long j10) {
            super(outputStream, i10, j10);
        }

        @Override // p754yr.XbU7b, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            eszJ2B0a();
        }

        public MY3jR(OutputStream outputStream, int i10, long j10, boolean z10) {
            super(outputStream, i10, j10, z10);
        }

        public MY3jR(OutputStream outputStream, int i10, byte[] bArr) {
            super(outputStream, i10, bArr);
        }
    }

    public LNd998w(Es.Lx1jI lx1jI) {
        this(lx1jI, false);
    }

    public void aXYSYCVY(Es.SFMiYa sFMiYa) {
        this.dUI84.add(sFMiYa);
    }

    @Override // org.bouncycastle.openpgp.EY5bX
    public void close() throws IOException {
        if (this.aXYSYCVY != null) {
            if (this.zDWsfFRp != null) {
                new p754yr.XbU7b(this.ivfTYNl, 19, 20L).flush();
                this.aXYSYCVY.write(this.zDWsfFRp.aXYSYCVY());
            }
            this.aXYSYCVY.close();
            this.aXYSYCVY = null;
            this.eszJ2B0a = null;
        }
    }

    public final byte[] eLbhX59K(int i10, byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 3];
        bArr2[0] = (byte) i10;
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        eszJ2B0a(bArr2);
        return bArr2;
    }

    public final void eszJ2B0a(byte[] bArr) {
        int i10 = 0;
        for (int i11 = 1; i11 != bArr.length - 2; i11++) {
            i10 += bArr[i11] & UByte.MAX_VALUE;
        }
        bArr[bArr.length - 2] = (byte) (i10 >> 8);
        bArr[bArr.length - 1] = (byte) i10;
    }

    public OutputStream ivfTYNl(OutputStream outputStream, byte[] bArr) {
        return zDWsfFRp(outputStream, 0L, bArr);
    }

    public final OutputStream zDWsfFRp(OutputStream outputStream, long j10, byte[] bArr) throws XbU7b {
        byte[] bArrZDWsfFRp;
        if (this.aXYSYCVY != null) {
            throw new IllegalStateException("generator already in open state");
        }
        if (this.dUI84.size() == 0) {
            throw new IllegalStateException("no encryption methods specified");
        }
        this.eszJ2B0a = new p754yr.XbU7b(outputStream);
        this.oZ7qYn = this.osx7Pl0E.getAlgorithm();
        this.rjljd6i = this.osx7Pl0E.aXYSYCVY();
        if (this.dUI84.size() == 1) {
            this.dUI84.get(0);
            bArrZDWsfFRp = ZKBAd.zDWsfFRp(this.oZ7qYn, this.rjljd6i);
            this.eszJ2B0a.zPJpxWz(((Es.SFMiYa) this.dUI84.get(0)).eszJ2B0a(this.oZ7qYn, eLbhX59K(this.oZ7qYn, bArrZDWsfFRp)));
        } else {
            bArrZDWsfFRp = ZKBAd.zDWsfFRp(this.oZ7qYn, this.rjljd6i);
            byte[] bArrELbhX59K = eLbhX59K(this.oZ7qYn, bArrZDWsfFRp);
            for (int i10 = 0; i10 != this.dUI84.size(); i10++) {
                this.eszJ2B0a.zPJpxWz(((Es.SFMiYa) this.dUI84.get(i10)).eszJ2B0a(this.oZ7qYn, bArrELbhX59K));
            }
        }
        try {
            Es.JQAVH jqavhEszJ2B0a = this.osx7Pl0E.eszJ2B0a(bArrZDWsfFRp);
            Es.Bv3FS bv3FSAXYSYCVY = jqavhEszJ2B0a.aXYSYCVY();
            this.zDWsfFRp = bv3FSAXYSYCVY;
            if (bArr == null) {
                if (bv3FSAXYSYCVY != null) {
                    MY3jR mY3jR = new MY3jR(outputStream, 18, ((long) jqavhEszJ2B0a.eszJ2B0a()) + j10 + 25);
                    this.eszJ2B0a = mY3jR;
                    mY3jR.write(1);
                } else {
                    this.eszJ2B0a = new MY3jR(outputStream, 9, 2 + ((long) jqavhEszJ2B0a.eszJ2B0a()) + j10, this.eLbhX59K);
                }
            } else if (bv3FSAXYSYCVY != null) {
                MY3jR mY3jR2 = new MY3jR(outputStream, 18, bArr);
                this.eszJ2B0a = mY3jR2;
                mY3jR2.write(1);
            } else {
                this.eszJ2B0a = new MY3jR(outputStream, 9, bArr);
            }
            OutputStream outputStreamELbhX59K = jqavhEszJ2B0a.eLbhX59K(this.eszJ2B0a);
            this.aXYSYCVY = outputStreamELbhX59K;
            this.ivfTYNl = outputStreamELbhX59K;
            if (this.zDWsfFRp != null) {
                this.ivfTYNl = new yt.LNd998w(this.zDWsfFRp.eszJ2B0a(), this.aXYSYCVY);
            }
            int iEszJ2B0a = jqavhEszJ2B0a.eszJ2B0a();
            byte[] bArr2 = new byte[iEszJ2B0a + 2];
            this.rjljd6i.nextBytes(bArr2);
            bArr2[iEszJ2B0a + 1] = bArr2[iEszJ2B0a - 1];
            bArr2[iEszJ2B0a] = bArr2[iEszJ2B0a - 2];
            this.ivfTYNl.write(bArr2);
            return new Qq2TyU2J(this.ivfTYNl, this);
        } catch (Exception e10) {
            throw new XbU7b("Exception creating cipher", e10);
        }
    }

    public LNd998w(Es.Lx1jI lx1jI, boolean z10) {
        this.eLbhX59K = false;
        this.dUI84 = new ArrayList();
        this.osx7Pl0E = lx1jI;
        this.eLbhX59K = z10;
        this.oZ7qYn = lx1jI.getAlgorithm();
        this.rjljd6i = this.osx7Pl0E.aXYSYCVY();
    }
}
