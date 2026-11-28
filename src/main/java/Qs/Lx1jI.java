package Qs;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.WeakHashMap;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends JQAVH {
    public static MY3jR[] bBHqyf;
    public static MY3jR ca3iT;
    public final LksRT6 dNE3s;
    public final byte[] fdmP9GD;
    public final SFMiYa gmzPK;
    public int i2VlO;
    public final int pz7TsV;
    public final byte[] vo5p9AUA;
    public final Map vskcqLTQ;
    public final int xINpNt2d;
    public final N1vNRFSd zYD7SXW6;
    public Bv3FS zigsCJW;

    public static class MY3jR {
        public final int eszJ2B0a;

        public MY3jR(int i10) {
            this.eszJ2B0a = i10;
        }

        public boolean equals(Object obj) {
            return (obj instanceof MY3jR) && ((MY3jR) obj).eszJ2B0a == this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a;
        }
    }

    static {
        MY3jR mY3jR = new MY3jR(1);
        ca3iT = mY3jR;
        MY3jR[] mY3jRArr = new MY3jR[129];
        bBHqyf = mY3jRArr;
        mY3jRArr[1] = mY3jR;
        int i10 = 2;
        while (true) {
            MY3jR[] mY3jRArr2 = bBHqyf;
            if (i10 >= mY3jRArr2.length) {
                return;
            }
            mY3jRArr2[i10] = new MY3jR(i10);
            i10++;
        }
    }

    public Lx1jI(Lx1jI lx1jI, int i10, int i11) {
        super(true);
        SFMiYa sFMiYa = lx1jI.gmzPK;
        this.gmzPK = sFMiYa;
        this.zYD7SXW6 = lx1jI.zYD7SXW6;
        this.i2VlO = i10;
        this.vo5p9AUA = lx1jI.vo5p9AUA;
        this.xINpNt2d = i11;
        this.fdmP9GD = lx1jI.fdmP9GD;
        this.pz7TsV = 1 << sFMiYa.eLbhX59K();
        this.vskcqLTQ = lx1jI.vskcqLTQ;
        this.dNE3s = AAnYcst.zDWsfFRp(sFMiYa);
        this.zigsCJW = lx1jI.zigsCJW;
    }

    public static Lx1jI rjljd6i(Object obj) throws Throwable {
        Throwable th2;
        if (obj instanceof Lx1jI) {
            return (Lx1jI) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("expected version 0 lms private key");
            }
            SFMiYa sFMiYaIvfTYNl = SFMiYa.ivfTYNl(dataInputStream.readInt());
            N1vNRFSd n1vNRFSdOsx7Pl0E = N1vNRFSd.osx7Pl0E(dataInputStream.readInt());
            byte[] bArr = new byte[16];
            dataInputStream.readFully(bArr);
            int i10 = dataInputStream.readInt();
            int i11 = dataInputStream.readInt();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IllegalStateException("secret length less than zero");
            }
            if (i12 <= dataInputStream.available()) {
                byte[] bArr2 = new byte[i12];
                dataInputStream.readFully(bArr2);
                return new Lx1jI(sFMiYaIvfTYNl, n1vNRFSdOsx7Pl0E, i10, bArr, i11, bArr2);
            }
            throw new IOException("secret length exceeded " + dataInputStream.available());
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return rjljd6i(yt.AAnYcst.zDWsfFRp((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                Lx1jI lx1jIRjljd6i = rjljd6i(dataInputStream3);
                dataInputStream3.close();
                return lx1jIRjljd6i;
            } catch (Throwable th3) {
                th2 = th3;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th2;
                }
                dataInputStream2.close();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    public static Lx1jI zPJpxWz(byte[] bArr, byte[] bArr2) throws Throwable {
        Lx1jI lx1jIRjljd6i = rjljd6i(bArr);
        lx1jIRjljd6i.zigsCJW = Bv3FS.aXYSYCVY(bArr2);
        return lx1jIRjljd6i;
    }

    public final byte[] aXYSYCVY(int i10) {
        int iELbhX59K = 1 << yxejkub().eLbhX59K();
        if (i10 >= iELbhX59K) {
            VI3TfJlk.eszJ2B0a(dUI84(), this.dNE3s);
            VI3TfJlk.eLbhX59K(i10, this.dNE3s);
            VI3TfJlk.aXYSYCVY((short) -32126, this.dNE3s);
            VI3TfJlk.eszJ2B0a(U080F.zDWsfFRp(uTIfLNK0(), dUI84(), i10 - iELbhX59K, qLLw0g()), this.dNE3s);
            byte[] bArr = new byte[this.dNE3s.getDigestSize()];
            this.dNE3s.doFinal(bArr, 0);
            return bArr;
        }
        int i11 = i10 * 2;
        byte[] bArrZDWsfFRp = zDWsfFRp(i11);
        byte[] bArrZDWsfFRp2 = zDWsfFRp(i11 + 1);
        VI3TfJlk.eszJ2B0a(dUI84(), this.dNE3s);
        VI3TfJlk.eLbhX59K(i10, this.dNE3s);
        VI3TfJlk.aXYSYCVY((short) -31869, this.dNE3s);
        VI3TfJlk.eszJ2B0a(bArrZDWsfFRp, this.dNE3s);
        VI3TfJlk.eszJ2B0a(bArrZDWsfFRp2, this.dNE3s);
        byte[] bArr2 = new byte[this.dNE3s.getDigestSize()];
        this.dNE3s.doFinal(bArr2, 0);
        return bArr2;
    }

    public byte[] dUI84() {
        return wt.MY3jR.oZ7qYn(this.vo5p9AUA);
    }

    public Lx1jI eLbhX59K(int i10) {
        Lx1jI lx1jI;
        synchronized (this) {
            try {
                int i11 = this.i2VlO;
                if (i11 + i10 >= this.xINpNt2d) {
                    throw new IllegalArgumentException("usageCount exceeds usages remaining");
                }
                lx1jI = new Lx1jI(this, i11, i11 + i10);
                this.i2VlO += i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lx1jI;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        if (this.i2VlO != lx1jI.i2VlO || this.xINpNt2d != lx1jI.xINpNt2d || !wt.MY3jR.eLbhX59K(this.vo5p9AUA, lx1jI.vo5p9AUA)) {
            return false;
        }
        SFMiYa sFMiYa = this.gmzPK;
        if (sFMiYa == null ? lx1jI.gmzPK != null : !sFMiYa.equals(lx1jI.gmzPK)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = this.zYD7SXW6;
        if (n1vNRFSd == null ? lx1jI.zYD7SXW6 == null : n1vNRFSd.equals(lx1jI.zYD7SXW6)) {
            return wt.MY3jR.eLbhX59K(this.fdmP9GD, lx1jI.fdmP9GD);
        }
        return false;
    }

    @Override // Qs.JQAVH, wt.N1vNRFSd
    public byte[] getEncoded() {
        return Qs.MY3jR.osx7Pl0E().rjljd6i(0).rjljd6i(this.gmzPK.osx7Pl0E()).rjljd6i(this.zYD7SXW6.dUI84()).zDWsfFRp(this.vo5p9AUA).rjljd6i(this.i2VlO).rjljd6i(this.xINpNt2d).rjljd6i(this.fdmP9GD.length).zDWsfFRp(this.fdmP9GD).aXYSYCVY();
    }

    public int hashCode() {
        int iZ3luKc = ((this.i2VlO * 31) + wt.MY3jR.z3luKc(this.vo5p9AUA)) * 31;
        SFMiYa sFMiYa = this.gmzPK;
        int iHashCode = (iZ3luKc + (sFMiYa != null ? sFMiYa.hashCode() : 0)) * 31;
        N1vNRFSd n1vNRFSd = this.zYD7SXW6;
        return ((((iHashCode + (n1vNRFSd != null ? n1vNRFSd.hashCode() : 0)) * 31) + this.xINpNt2d) * 31) + wt.MY3jR.z3luKc(this.fdmP9GD);
    }

    public final byte[] ivfTYNl(MY3jR mY3jR) {
        byte[] bArrAXYSYCVY;
        synchronized (this.vskcqLTQ) {
            try {
                bArrAXYSYCVY = (byte[]) this.vskcqLTQ.get(mY3jR);
                if (bArrAXYSYCVY == null) {
                    bArrAXYSYCVY = aXYSYCVY(mY3jR.eszJ2B0a);
                    this.vskcqLTQ.put(mY3jR, bArrAXYSYCVY);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bArrAXYSYCVY;
    }

    public long mTWLV() {
        return this.xINpNt2d - oZ7qYn();
    }

    public synchronized int oZ7qYn() {
        return this.i2VlO;
    }

    public HicDZW osx7Pl0E() {
        int iELbhX59K = yxejkub().eLbhX59K();
        int iOZ7qYn = oZ7qYn();
        XbU7b xbU7bQ1ORKN = q1ORKN();
        int i10 = (1 << iELbhX59K) + iOZ7qYn;
        byte[][] bArr = new byte[iELbhX59K][];
        for (int i11 = 0; i11 < iELbhX59K; i11++) {
            bArr[i11] = zDWsfFRp((i10 / (1 << i11)) ^ 1);
        }
        return xbU7bQ1ORKN.ivfTYNl(yxejkub(), bArr);
    }

    public XbU7b q1ORKN() {
        XbU7b xbU7b;
        synchronized (this) {
            try {
                int i10 = this.i2VlO;
                if (i10 >= this.xINpNt2d) {
                    throw new Is.MY3jR("ots private key exhausted");
                }
                xbU7b = new XbU7b(this.zYD7SXW6, this.vo5p9AUA, i10, this.fdmP9GD);
                rJCQt16();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xbU7b;
    }

    public byte[] qLLw0g() {
        return wt.MY3jR.oZ7qYn(this.fdmP9GD);
    }

    public synchronized void rJCQt16() {
        this.i2VlO++;
    }

    public N1vNRFSd uTIfLNK0() {
        return this.zYD7SXW6;
    }

    public Bv3FS uYRSwDm() {
        Bv3FS bv3FS;
        synchronized (this) {
            try {
                if (this.zigsCJW == null) {
                    this.zigsCJW = new Bv3FS(this.gmzPK, this.zYD7SXW6, ivfTYNl(ca3iT), this.vo5p9AUA);
                }
                bv3FS = this.zigsCJW;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bv3FS;
    }

    public SFMiYa yxejkub() {
        return this.gmzPK;
    }

    public byte[] zDWsfFRp(int i10) {
        if (i10 >= this.pz7TsV) {
            return aXYSYCVY(i10);
        }
        MY3jR[] mY3jRArr = bBHqyf;
        return ivfTYNl(i10 < mY3jRArr.length ? mY3jRArr[i10] : new MY3jR(i10));
    }

    public Lx1jI(SFMiYa sFMiYa, N1vNRFSd n1vNRFSd, int i10, byte[] bArr, int i11, byte[] bArr2) {
        super(true);
        this.gmzPK = sFMiYa;
        this.zYD7SXW6 = n1vNRFSd;
        this.i2VlO = i10;
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(bArr);
        this.xINpNt2d = i11;
        this.fdmP9GD = wt.MY3jR.oZ7qYn(bArr2);
        this.pz7TsV = 1 << (sFMiYa.eLbhX59K() + 1);
        this.vskcqLTQ = new WeakHashMap();
        this.dNE3s = AAnYcst.zDWsfFRp(sFMiYa);
    }
}
