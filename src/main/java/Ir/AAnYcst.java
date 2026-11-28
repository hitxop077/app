package Ir;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.bouncycastle.crypto.BgOcqi;
import org.bouncycastle.crypto.PGzD6265;
import org.bouncycastle.crypto.YcaGN;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends FilterInputStream implements AutoCloseable {
    public int ca3iT;
    public int dNE3s;
    public byte[] fdmP9GD;
    public org.bouncycastle.crypto.W7Cnq5 gmzPK;
    public boolean i2VlO;
    public YcaGN njNibPNp;
    public int pz7TsV;
    public byte[] vo5p9AUA;
    public byte[] vskcqLTQ;
    public Kr.MY3jR xINpNt2d;
    public BgOcqi zYD7SXW6;
    public long zigsCJW;

    public AAnYcst(InputStream inputStream, org.bouncycastle.crypto.W7Cnq5 w7Cnq5) {
        this(inputStream, w7Cnq5, EmiUtil.EMI_PLAN_REQUEST_CODE);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        return this.dNE3s - this.pz7TsV;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterInputStream) this).in.close();
            if (!this.i2VlO) {
                ivfTYNl();
            }
            this.pz7TsV = 0;
            this.dNE3s = 0;
            this.ca3iT = 0;
            this.zigsCJW = 0L;
            byte[] bArr = this.vskcqLTQ;
            if (bArr != null) {
                wt.MY3jR.mK94T(bArr, (byte) 0);
                this.vskcqLTQ = null;
            }
            byte[] bArr2 = this.fdmP9GD;
            if (bArr2 != null) {
                wt.MY3jR.mK94T(bArr2, (byte) 0);
                this.fdmP9GD = null;
            }
            wt.MY3jR.mK94T(this.vo5p9AUA, (byte) 0);
        } catch (Throwable th2) {
            if (!this.i2VlO) {
                ivfTYNl();
            }
            throw th2;
        }
    }

    public final void eszJ2B0a(int i10, boolean z10) {
        if (z10) {
            org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = this.gmzPK;
            if (w7Cnq5 != null) {
                i10 = w7Cnq5.eLbhX59K(i10);
            } else {
                Kr.MY3jR mY3jR = this.xINpNt2d;
                if (mY3jR != null) {
                    i10 = mY3jR.getOutputSize(i10);
                }
            }
        } else {
            org.bouncycastle.crypto.W7Cnq5 w7Cnq6 = this.gmzPK;
            if (w7Cnq6 != null) {
                i10 = w7Cnq6.ivfTYNl(i10);
            } else {
                Kr.MY3jR mY3jR2 = this.xINpNt2d;
                if (mY3jR2 != null) {
                    i10 = mY3jR2.getUpdateOutputSize(i10);
                }
            }
        }
        byte[] bArr = this.fdmP9GD;
        if (bArr == null || bArr.length < i10) {
            this.fdmP9GD = new byte[i10];
        }
    }

    public final void ivfTYNl() throws IOException {
        int iDoFinal;
        try {
            this.i2VlO = true;
            eszJ2B0a(0, true);
            org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = this.gmzPK;
            if (w7Cnq5 != null) {
                iDoFinal = w7Cnq5.eszJ2B0a(this.fdmP9GD, 0);
            } else {
                Kr.MY3jR mY3jR = this.xINpNt2d;
                if (mY3jR == null) {
                    this.dNE3s = 0;
                    return;
                }
                iDoFinal = mY3jR.doFinal(this.fdmP9GD, 0);
            }
            this.dNE3s = iDoFinal;
        } catch (PGzD6265 e10) {
            throw new XbU7b("Error finalising cipher", e10);
        } catch (Exception e11) {
            throw new IOException("Error finalising cipher " + e11);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        ((FilterInputStream) this).in.mark(i10);
        YcaGN ycaGN = this.njNibPNp;
        if (ycaGN != null) {
            this.zigsCJW = ycaGN.getPosition();
        }
        byte[] bArr = this.fdmP9GD;
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.vskcqLTQ = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        this.ca3iT = this.pz7TsV;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        if (this.njNibPNp != null) {
            return ((FilterInputStream) this).in.markSupported();
        }
        return false;
    }

    public final int osx7Pl0E() throws IOException {
        int iOZ7qYn;
        if (this.i2VlO) {
            return -1;
        }
        this.pz7TsV = 0;
        this.dNE3s = 0;
        while (true) {
            int i10 = this.dNE3s;
            if (i10 != 0) {
                return i10;
            }
            int i11 = ((FilterInputStream) this).in.read(this.vo5p9AUA);
            if (i11 == -1) {
                ivfTYNl();
                int i12 = this.dNE3s;
                if (i12 == 0) {
                    return -1;
                }
                return i12;
            }
            try {
                eszJ2B0a(i11, false);
                org.bouncycastle.crypto.W7Cnq5 w7Cnq5 = this.gmzPK;
                if (w7Cnq5 != null) {
                    iOZ7qYn = w7Cnq5.oZ7qYn(this.vo5p9AUA, 0, i11, this.fdmP9GD, 0);
                } else {
                    Kr.MY3jR mY3jR = this.xINpNt2d;
                    if (mY3jR != null) {
                        iOZ7qYn = mY3jR.processBytes(this.vo5p9AUA, 0, i11, this.fdmP9GD, 0);
                    } else {
                        this.zYD7SXW6.processBytes(this.vo5p9AUA, 0, i11, this.fdmP9GD, 0);
                        this.dNE3s = i11;
                    }
                }
                this.dNE3s = iOZ7qYn;
            } catch (Exception e10) {
                throw new MY3jR("Error processing stream ", e10);
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        if (this.pz7TsV >= this.dNE3s && osx7Pl0E() < 0) {
            return -1;
        }
        byte[] bArr = this.fdmP9GD;
        int i10 = this.pz7TsV;
        this.pz7TsV = i10 + 1;
        return bArr[i10] & UByte.MAX_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        if (this.njNibPNp == null) {
            throw new IOException("cipher must implement SkippingCipher to be used with reset()");
        }
        ((FilterInputStream) this).in.reset();
        this.njNibPNp.rjljd6i(this.zigsCJW);
        byte[] bArr = this.vskcqLTQ;
        if (bArr != null) {
            this.fdmP9GD = bArr;
        }
        this.pz7TsV = this.ca3iT;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        if (j10 <= 0) {
            return 0L;
        }
        if (this.njNibPNp == null) {
            int iMin = (int) Math.min(j10, available());
            this.pz7TsV += iMin;
            return iMin;
        }
        long jAvailable = available();
        if (j10 <= jAvailable) {
            this.pz7TsV = (int) (((long) this.pz7TsV) + j10);
            return j10;
        }
        this.pz7TsV = this.dNE3s;
        long jSkip = ((FilterInputStream) this).in.skip(j10 - jAvailable);
        if (jSkip == this.njNibPNp.skip(jSkip)) {
            return jSkip + jAvailable;
        }
        throw new IOException("Unable to skip cipher " + jSkip + " bytes.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AAnYcst(InputStream inputStream, org.bouncycastle.crypto.W7Cnq5 w7Cnq5, int i10) {
        super(inputStream);
        this.gmzPK = w7Cnq5;
        this.vo5p9AUA = new byte[i10];
        this.njNibPNp = w7Cnq5 instanceof YcaGN ? (YcaGN) w7Cnq5 : null;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (this.pz7TsV >= this.dNE3s && osx7Pl0E() < 0) {
            return -1;
        }
        int iMin = Math.min(i11, available());
        System.arraycopy(this.fdmP9GD, this.pz7TsV, bArr, i10, iMin);
        this.pz7TsV += iMin;
        return iMin;
    }
}
