package Fr;

import Or.TPlO3;
import java.security.SecureRandom;
import kotlin.jvm.internal.IntCompanionObject;
import org.bouncycastle.crypto.AXWzg4r;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.IMpOqqn;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.PGzD6265;
import wt.Lx1jI;
import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst implements org.bouncycastle.crypto.MY3jR {
    public final LksRT6 aXYSYCVY;
    public final int eLbhX59K;
    public final org.bouncycastle.crypto.MY3jR eszJ2B0a;
    public SecureRandom ivfTYNl;
    public boolean osx7Pl0E;
    public final byte[] zDWsfFRp;

    public AAnYcst(org.bouncycastle.crypto.MY3jR mY3jR, LksRT6 lksRT6, LksRT6 lksRT7, byte[] bArr) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = lksRT7;
        this.eLbhX59K = eLbhX59K(lksRT7);
        byte[] bArr2 = new byte[lksRT6.getDigestSize()];
        this.zDWsfFRp = bArr2;
        lksRT6.reset();
        if (bArr != null) {
            lksRT6.update(bArr, 0, bArr.length);
        }
        lksRT6.doFinal(bArr2, 0);
    }

    public static int eLbhX59K(LksRT6 lksRT6) {
        return ((lksRT6 instanceof Lx1jI) && (lksRT6 instanceof IMpOqqn)) ? ((IMpOqqn) lksRT6).getByteLength() - 1 : IntCompanionObject.MAX_VALUE;
    }

    public byte[] aXYSYCVY(byte[] bArr, int i10, int i11) {
        int inputBlockSize = getInputBlockSize();
        if (i11 > inputBlockSize) {
            throw new AXWzg4r("input data too long");
        }
        int length = inputBlockSize + 1 + (this.zDWsfFRp.length * 2);
        byte[] bArr2 = new byte[length];
        int i12 = length - i11;
        System.arraycopy(bArr, i10, bArr2, i12, i11);
        bArr2[i12 - 1] = 1;
        byte[] bArr3 = this.zDWsfFRp;
        System.arraycopy(bArr3, 0, bArr2, bArr3.length, bArr3.length);
        int length2 = this.zDWsfFRp.length;
        byte[] bArr4 = new byte[length2];
        this.ivfTYNl.nextBytes(bArr4);
        System.arraycopy(bArr4, 0, bArr2, 0, this.zDWsfFRp.length);
        this.aXYSYCVY.reset();
        byte[] bArr5 = this.zDWsfFRp;
        zDWsfFRp(bArr4, 0, length2, bArr2, bArr5.length, length - bArr5.length);
        byte[] bArr6 = this.zDWsfFRp;
        zDWsfFRp(bArr2, bArr6.length, length - bArr6.length, bArr2, 0, bArr6.length);
        return this.eszJ2B0a.processBlock(bArr2, 0, length);
    }

    public byte[] eszJ2B0a(byte[] bArr, int i10, int i11) throws PGzD6265 {
        byte[] bArr2;
        int outputBlockSize = getOutputBlockSize();
        int outputBlockSize2 = this.eszJ2B0a.getOutputBlockSize();
        byte[] bArr3 = new byte[outputBlockSize2];
        byte[] bArrProcessBlock = this.eszJ2B0a.processBlock(bArr, i10, i11);
        int length = ((outputBlockSize2 - bArrProcessBlock.length) | outputBlockSize) >> 31;
        int iMin = Math.min(outputBlockSize2, bArrProcessBlock.length);
        System.arraycopy(bArrProcessBlock, 0, bArr3, outputBlockSize2 - iMin, iMin);
        wt.MY3jR.mK94T(bArrProcessBlock, (byte) 0);
        this.aXYSYCVY.reset();
        byte[] bArr4 = this.zDWsfFRp;
        zDWsfFRp(bArr3, bArr4.length, outputBlockSize2 - bArr4.length, bArr3, 0, bArr4.length);
        byte[] bArr5 = this.zDWsfFRp;
        zDWsfFRp(bArr3, 0, bArr5.length, bArr3, bArr5.length, outputBlockSize2 - bArr5.length);
        int i12 = 0;
        while (true) {
            bArr2 = this.zDWsfFRp;
            if (i12 == bArr2.length) {
                break;
            }
            length |= bArr3[bArr2.length + i12] ^ bArr2[i12];
            i12++;
        }
        int i13 = -1;
        for (int length2 = bArr2.length * 2; length2 != outputBlockSize2; length2++) {
            i13 += (((-(bArr3[length2] & 255)) & i13) >> 31) & length2;
        }
        if (((i13 >> 31) | length | (bArr3[i13 + 1] ^ 1)) != 0) {
            wt.MY3jR.mK94T(bArr3, (byte) 0);
            throw new PGzD6265("data wrong");
        }
        int i14 = i13 + 2;
        int i15 = outputBlockSize2 - i14;
        byte[] bArr6 = new byte[i15];
        System.arraycopy(bArr3, i14, bArr6, 0, i15);
        wt.MY3jR.mK94T(bArr3, (byte) 0);
        return bArr6;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getInputBlockSize() {
        int inputBlockSize = this.eszJ2B0a.getInputBlockSize();
        return this.osx7Pl0E ? (inputBlockSize - 1) - (this.zDWsfFRp.length * 2) : inputBlockSize;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getOutputBlockSize() {
        int outputBlockSize = this.eszJ2B0a.getOutputBlockSize();
        return this.osx7Pl0E ? outputBlockSize : (outputBlockSize - 1) - (this.zDWsfFRp.length * 2);
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public void init(boolean z10, JQAVH jqavh) {
        this.ivfTYNl = z10 ? Gyx10a.ivfTYNl(jqavh instanceof TPlO3 ? ((TPlO3) jqavh).aXYSYCVY() : null) : null;
        this.osx7Pl0E = z10;
        this.eszJ2B0a.init(z10, jqavh);
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public byte[] processBlock(byte[] bArr, int i10, int i11) {
        return this.osx7Pl0E ? aXYSYCVY(bArr, i10, i11) : eszJ2B0a(bArr, i10, i11);
    }

    public final void zDWsfFRp(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        int i14;
        int digestSize = this.aXYSYCVY.getDigestSize();
        byte[] bArr3 = new byte[digestSize];
        byte[] bArr4 = new byte[4];
        int i15 = i13 + i12;
        int i16 = i15 - digestSize;
        this.aXYSYCVY.update(bArr, i10, i11);
        if (i11 > this.eLbhX59K) {
            Lx1jI lx1jI = (Lx1jI) this.aXYSYCVY;
            Lx1jI lx1jICopy = lx1jI.copy();
            i14 = 0;
            while (i12 < i16) {
                SFMiYa.dUI84(i14, bArr4, 0);
                this.aXYSYCVY.update(bArr4, 0, 4);
                this.aXYSYCVY.doFinal(bArr3, 0);
                lx1jI.eszJ2B0a(lx1jICopy);
                wt.RFQ3AA8.aXYSYCVY(digestSize, bArr3, 0, bArr2, i12);
                i12 += digestSize;
                i14++;
            }
        } else {
            int i17 = i12;
            int i18 = 0;
            while (i17 < i16) {
                SFMiYa.dUI84(i18, bArr4, 0);
                this.aXYSYCVY.update(bArr4, 0, 4);
                this.aXYSYCVY.doFinal(bArr3, 0);
                this.aXYSYCVY.update(bArr, i10, i11);
                wt.RFQ3AA8.aXYSYCVY(digestSize, bArr3, 0, bArr2, i17);
                i17 += digestSize;
                i18++;
            }
            i14 = i18;
            i12 = i17;
        }
        SFMiYa.dUI84(i14, bArr4, 0);
        this.aXYSYCVY.update(bArr4, 0, 4);
        this.aXYSYCVY.doFinal(bArr3, 0);
        wt.RFQ3AA8.aXYSYCVY(i15 - i12, bArr3, 0, bArr2, i12);
    }

    public AAnYcst(org.bouncycastle.crypto.MY3jR mY3jR, LksRT6 lksRT6, byte[] bArr) {
        this(mY3jR, lksRT6, lksRT6, bArr);
    }
}
