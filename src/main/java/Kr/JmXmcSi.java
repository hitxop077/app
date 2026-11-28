package Kr;

import Or.Db8eU7XV;
import android.R;
import kotlin.UByte;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi extends CWlPQz9u {
    public byte[] aXYSYCVY;
    public final org.bouncycastle.crypto.N1vNRFSd dUI84;
    public byte[] eLbhX59K;
    public int ivfTYNl;
    public boolean oZ7qYn;
    public final int osx7Pl0E;
    public int rjljd6i;
    public byte[] zDWsfFRp;
    public int zPJpxWz;

    public JmXmcSi(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd) {
        super(n1vNRFSd);
        this.oZ7qYn = true;
        this.dUI84 = n1vNRFSd;
        int iEszJ2B0a = n1vNRFSd.eszJ2B0a();
        this.osx7Pl0E = iEszJ2B0a;
        if (iEszJ2B0a != 8) {
            throw new IllegalArgumentException("GCTR only for 64 bit block ciphers");
        }
        this.aXYSYCVY = new byte[n1vNRFSd.eszJ2B0a()];
        this.eLbhX59K = new byte[n1vNRFSd.eszJ2B0a()];
        this.zDWsfFRp = new byte[n1vNRFSd.eszJ2B0a()];
    }

    public final int dUI84(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] << 24) & p497q7.SFMiYa.QR_KEY_BLACK) + ((bArr[i10 + 2] << 16) & 16711680) + ((bArr[i10 + 1] << 8) & PriceRangeSeekBar.ACTION_POINTER_INDEX_MASK) + (bArr[i10] & UByte.MAX_VALUE);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        processBytes(bArr, i10, this.osx7Pl0E, bArr2, i11);
        return this.osx7Pl0E;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.osx7Pl0E;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.dUI84.getAlgorithmName() + "/GCTR";
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        this.oZ7qYn = true;
        this.rjljd6i = 0;
        this.zPJpxWz = 0;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            int length = bArrEszJ2B0a.length;
            byte[] bArr = this.aXYSYCVY;
            if (length < bArr.length) {
                System.arraycopy(bArrEszJ2B0a, 0, bArr, bArr.length - bArrEszJ2B0a.length, bArrEszJ2B0a.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.aXYSYCVY;
                    if (i10 >= bArr2.length - bArrEszJ2B0a.length) {
                        break;
                    }
                    bArr2[i10] = 0;
                    i10++;
                }
            } else {
                System.arraycopy(bArrEszJ2B0a, 0, bArr, 0, bArr.length);
            }
            reset();
            if (db8eU7XV.aXYSYCVY() == null) {
                return;
            }
            n1vNRFSd = this.dUI84;
            jqavh = db8eU7XV.aXYSYCVY();
        } else {
            reset();
            if (jqavh == null) {
                return;
            } else {
                n1vNRFSd = this.dUI84;
            }
        }
        n1vNRFSd.init(true, jqavh);
    }

    public final void oZ7qYn(int i10, byte[] bArr, int i11) {
        bArr[i11 + 3] = (byte) (i10 >>> 24);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11] = (byte) i10;
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        if (this.ivfTYNl == 0) {
            if (this.oZ7qYn) {
                this.oZ7qYn = false;
                this.dUI84.eLbhX59K(this.eLbhX59K, 0, this.zDWsfFRp, 0);
                this.rjljd6i = dUI84(this.zDWsfFRp, 0);
                this.zPJpxWz = dUI84(this.zDWsfFRp, 4);
            }
            int i10 = this.rjljd6i + R.attr.cacheColorHint;
            this.rjljd6i = i10;
            int i11 = this.zPJpxWz;
            int i12 = i11 + R.attr.hand_minute;
            this.zPJpxWz = i12;
            if (i12 < 16843012 && i12 > 0) {
                this.zPJpxWz = i11 + R.attr.format;
            }
            oZ7qYn(i10, this.eLbhX59K, 0);
            oZ7qYn(this.zPJpxWz, this.eLbhX59K, 4);
            this.dUI84.eLbhX59K(this.eLbhX59K, 0, this.zDWsfFRp, 0);
        }
        byte[] bArr = this.zDWsfFRp;
        int i13 = this.ivfTYNl;
        int i14 = i13 + 1;
        this.ivfTYNl = i14;
        byte b11 = (byte) (b10 ^ bArr[i13]);
        int i15 = this.osx7Pl0E;
        if (i14 == i15) {
            this.ivfTYNl = 0;
            byte[] bArr2 = this.eLbhX59K;
            System.arraycopy(bArr2, i15, bArr2, 0, bArr2.length - i15);
            byte[] bArr3 = this.zDWsfFRp;
            byte[] bArr4 = this.eLbhX59K;
            int length = bArr4.length;
            int i16 = this.osx7Pl0E;
            System.arraycopy(bArr3, 0, bArr4, length - i16, i16);
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        this.oZ7qYn = true;
        this.rjljd6i = 0;
        this.zPJpxWz = 0;
        byte[] bArr = this.aXYSYCVY;
        System.arraycopy(bArr, 0, this.eLbhX59K, 0, bArr.length);
        this.ivfTYNl = 0;
        this.dUI84.reset();
    }
}
