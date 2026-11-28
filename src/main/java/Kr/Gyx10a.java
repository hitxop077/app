package Kr;

import Or.Db8eU7XV;
import Or.Q5YIo;
import Or.TPlO3;
import Or.VX4rr;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a extends CWlPQz9u {
    public static final byte[] osx7Pl0E = {105, 0, 114, 34, 100, -55, 4, 35, -115, 58, -37, -106, 70, -23, 42, -60, 24, -2, -84, -108, 0, -19, 7, 18, -64, -122, -36, -62, -17, 76, -87, 43};
    public final W7Cnq5 aXYSYCVY;
    public VX4rr eLbhX59K;
    public boolean ivfTYNl;
    public long zDWsfFRp;

    public Gyx10a(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        this.zDWsfFRp = 0L;
        this.aXYSYCVY = new W7Cnq5(n1vNRFSd, n1vNRFSd.eszJ2B0a() * 8);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        processBytes(bArr, i10, this.aXYSYCVY.eszJ2B0a(), bArr2, i11);
        return this.aXYSYCVY.eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.aXYSYCVY.eszJ2B0a();
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        String algorithmName = this.aXYSYCVY.getAlgorithmName();
        return algorithmName.substring(0, algorithmName.indexOf(47)) + "/G" + algorithmName.substring(algorithmName.indexOf(47) + 1);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        this.zDWsfFRp = 0L;
        this.aXYSYCVY.init(z10, jqavh);
        this.ivfTYNl = z10;
        if (jqavh instanceof Db8eU7XV) {
            jqavh = ((Db8eU7XV) jqavh).aXYSYCVY();
        }
        if (jqavh instanceof TPlO3) {
            jqavh = ((TPlO3) jqavh).eszJ2B0a();
        }
        if (jqavh instanceof Q5YIo) {
            jqavh = ((Q5YIo) jqavh).eszJ2B0a();
        }
        this.eLbhX59K = (VX4rr) jqavh;
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        long j10 = this.zDWsfFRp;
        if (j10 > 0 && j10 % 1024 == 0) {
            org.bouncycastle.crypto.N1vNRFSd underlyingCipher = this.aXYSYCVY.getUnderlyingCipher();
            underlyingCipher.init(false, this.eLbhX59K);
            byte[] bArr = new byte[32];
            byte[] bArr2 = osx7Pl0E;
            underlyingCipher.eLbhX59K(bArr2, 0, bArr, 0);
            underlyingCipher.eLbhX59K(bArr2, 8, bArr, 8);
            underlyingCipher.eLbhX59K(bArr2, 16, bArr, 16);
            underlyingCipher.eLbhX59K(bArr2, 24, bArr, 24);
            VX4rr vX4rr = new VX4rr(bArr);
            this.eLbhX59K = vX4rr;
            underlyingCipher.init(true, vX4rr);
            byte[] bArrZPJpxWz = this.aXYSYCVY.zPJpxWz();
            underlyingCipher.eLbhX59K(bArrZPJpxWz, 0, bArrZPJpxWz, 0);
            this.aXYSYCVY.init(this.ivfTYNl, new Db8eU7XV(this.eLbhX59K, bArrZPJpxWz));
        }
        this.zDWsfFRp++;
        return this.aXYSYCVY.osx7Pl0E(b10);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        this.zDWsfFRp = 0L;
        this.aXYSYCVY.reset();
    }
}
