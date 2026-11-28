package Fr;

import Or.TPlO3;
import java.security.SecureRandom;
import kotlin.UByte;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.PGzD6265;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 implements org.bouncycastle.crypto.MY3jR {
    public org.bouncycastle.crypto.MY3jR aXYSYCVY;
    public boolean eLbhX59K;
    public SecureRandom eszJ2B0a;
    public byte[] oZ7qYn;
    public boolean zDWsfFRp;
    public int osx7Pl0E = -1;
    public byte[] dUI84 = null;
    public boolean ivfTYNl = dUI84();

    public RFQ3AA8(org.bouncycastle.crypto.MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static int aXYSYCVY(byte[] bArr) {
        int i10 = 0;
        int i11 = -((bArr[0] & UByte.MAX_VALUE) ^ 2);
        int i12 = 0;
        for (int i13 = 1; i13 < bArr.length; i13++) {
            int i14 = ((bArr[i13] & UByte.MAX_VALUE) - 1) >> 31;
            i10 ^= ((~i12) & i13) & i14;
            i12 |= i14;
        }
        return ((bArr.length - 1) - i10) | ((i11 | (i10 - 9)) >> 31);
    }

    public static int eLbhX59K(byte[] bArr, int i10) {
        int i11 = -((bArr[0] & 255) ^ 2);
        int length = (bArr.length - 1) - i10;
        int i12 = (length - 9) | i11;
        for (int i13 = 1; i13 < length; i13++) {
            i12 |= (bArr[i13] & 255) - 1;
        }
        return ((-(bArr[length] & 255)) | i12) >> 31;
    }

    public static int eszJ2B0a(byte[] bArr) {
        int i10 = 0;
        int i11 = -((bArr[0] & UByte.MAX_VALUE) ^ 1);
        int i12 = 0;
        for (int i13 = 1; i13 < bArr.length; i13++) {
            int i14 = bArr[i13] & UByte.MAX_VALUE;
            int i15 = (i14 - 1) >> 31;
            i10 ^= ((~i12) & i13) & i15;
            i12 |= i15;
            i11 |= ~((((i14 ^ 255) - 1) >> 31) | i12);
        }
        return ((bArr.length - 1) - i10) | (((i10 - 9) | i11) >> 31);
    }

    private byte[] osx7Pl0E(byte[] bArr, int i10, int i11) {
        if (i11 > getInputBlockSize()) {
            throw new IllegalArgumentException("input data too large");
        }
        int inputBlockSize = this.aXYSYCVY.getInputBlockSize();
        byte[] bArr2 = new byte[inputBlockSize];
        if (this.zDWsfFRp) {
            bArr2[0] = 1;
            for (int i12 = 1; i12 != (inputBlockSize - i11) - 1; i12++) {
                bArr2[i12] = -1;
            }
        } else {
            this.eszJ2B0a.nextBytes(bArr2);
            bArr2[0] = 2;
            for (int i13 = 1; i13 != (inputBlockSize - i11) - 1; i13++) {
                while (bArr2[i13] == 0) {
                    bArr2[i13] = (byte) this.eszJ2B0a.nextInt();
                }
            }
        }
        int i14 = inputBlockSize - i11;
        bArr2[i14 - 1] = 0;
        System.arraycopy(bArr, i10, bArr2, i14, i11);
        return this.aXYSYCVY.processBlock(bArr2, 0, inputBlockSize);
    }

    private byte[] zDWsfFRp(byte[] bArr, int i10, int i11) {
        if (this.zDWsfFRp && this.osx7Pl0E != -1) {
            return ivfTYNl(bArr, i10, i11);
        }
        int outputBlockSize = this.aXYSYCVY.getOutputBlockSize();
        byte[] bArrProcessBlock = this.aXYSYCVY.processBlock(bArr, i10, i11);
        boolean z10 = this.ivfTYNl & (bArrProcessBlock.length != outputBlockSize);
        byte[] bArr2 = bArrProcessBlock.length < outputBlockSize ? this.oZ7qYn : bArrProcessBlock;
        int iAXYSYCVY = this.zDWsfFRp ? aXYSYCVY(bArr2) : eszJ2B0a(bArr2);
        try {
            if (iAXYSYCVY < 0) {
                throw new PGzD6265("block incorrect");
            }
            if (z10) {
                throw new PGzD6265("block incorrect size");
            }
            byte[] bArr3 = new byte[iAXYSYCVY];
            System.arraycopy(bArr2, bArr2.length - iAXYSYCVY, bArr3, 0, iAXYSYCVY);
            wt.MY3jR.mK94T(bArrProcessBlock, (byte) 0);
            byte[] bArr4 = this.oZ7qYn;
            wt.MY3jR.eTQUrp(bArr4, 0, Math.max(0, bArr4.length - bArrProcessBlock.length), (byte) 0);
            return bArr3;
        } catch (Throwable th2) {
            wt.MY3jR.mK94T(bArrProcessBlock, (byte) 0);
            byte[] bArr5 = this.oZ7qYn;
            wt.MY3jR.eTQUrp(bArr5, 0, Math.max(0, bArr5.length - bArrProcessBlock.length), (byte) 0);
            throw th2;
        }
    }

    public final boolean dUI84() {
        if (U080F.ivfTYNl("org.bouncycastle.pkcs1.not_strict", true)) {
            return false;
        }
        return !U080F.ivfTYNl("org.bouncycastle.pkcs1.strict", false);
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getInputBlockSize() {
        int inputBlockSize = this.aXYSYCVY.getInputBlockSize();
        return this.eLbhX59K ? inputBlockSize - 10 : inputBlockSize;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getOutputBlockSize() {
        int outputBlockSize = this.aXYSYCVY.getOutputBlockSize();
        return this.eLbhX59K ? outputBlockSize : outputBlockSize - 10;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public void init(boolean z10, JQAVH jqavh) {
        Or.AAnYcst aAnYcst;
        if (jqavh instanceof TPlO3) {
            TPlO3 tPlO3 = (TPlO3) jqavh;
            this.eszJ2B0a = tPlO3.aXYSYCVY();
            aAnYcst = (Or.AAnYcst) tPlO3.eszJ2B0a();
        } else {
            aAnYcst = (Or.AAnYcst) jqavh;
            if (!aAnYcst.eszJ2B0a() && z10) {
                this.eszJ2B0a = Gyx10a.zDWsfFRp();
            }
        }
        this.aXYSYCVY.init(z10, jqavh);
        this.zDWsfFRp = aAnYcst.eszJ2B0a();
        this.eLbhX59K = z10;
        this.oZ7qYn = new byte[this.aXYSYCVY.getOutputBlockSize()];
        if (this.osx7Pl0E > 0 && this.dUI84 == null && this.eszJ2B0a == null) {
            throw new IllegalArgumentException("encoder requires random");
        }
    }

    public final byte[] ivfTYNl(byte[] bArr, int i10, int i11) throws PGzD6265 {
        if (!this.zDWsfFRp) {
            throw new PGzD6265("sorry, this method is only for decryption, not for signing");
        }
        int i12 = this.osx7Pl0E;
        byte[] bArr2 = this.dUI84;
        if (bArr2 == null) {
            bArr2 = new byte[i12];
            this.eszJ2B0a.nextBytes(bArr2);
        }
        int outputBlockSize = this.aXYSYCVY.getOutputBlockSize();
        byte[] bArrProcessBlock = this.aXYSYCVY.processBlock(bArr, i10, i11);
        byte[] bArr3 = (bArrProcessBlock.length == outputBlockSize || (!this.ivfTYNl && bArrProcessBlock.length >= outputBlockSize)) ? bArrProcessBlock : this.oZ7qYn;
        int iELbhX59K = eLbhX59K(bArr3, i12);
        int length = bArr3.length - i12;
        byte[] bArr4 = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr4[i13] = (byte) ((bArr3[length + i13] & (~iELbhX59K)) | (bArr2[i13] & iELbhX59K));
        }
        wt.MY3jR.mK94T(bArrProcessBlock, (byte) 0);
        byte[] bArr5 = this.oZ7qYn;
        wt.MY3jR.eTQUrp(bArr5, 0, Math.max(0, bArr5.length - bArrProcessBlock.length), (byte) 0);
        return bArr4;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public byte[] processBlock(byte[] bArr, int i10, int i11) {
        return this.eLbhX59K ? osx7Pl0E(bArr, i10, i11) : zDWsfFRp(bArr, i10, i11);
    }
}
