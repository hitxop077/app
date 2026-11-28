package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import Or.AAnYcst;
import Or.TPlO3;
import java.security.SecureRandom;
import kotlin.UByte;
import org.bouncycastle.crypto.Gyx10a;
import org.bouncycastle.crypto.JQAVH;
import org.bouncycastle.crypto.MY3jR;
import org.bouncycastle.crypto.PGzD6265;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
class CustomPKCS1Encoding implements MY3jR {
    private static final int HEADER_LENGTH = 10;
    private byte[] blockBuffer;
    private MY3jR engine;
    private boolean forEncryption;
    private boolean forPrivateKey;
    private SecureRandom random;
    private boolean useStrictLength = useStrict();

    public CustomPKCS1Encoding(MY3jR mY3jR) {
        this.engine = mY3jR;
    }

    private static int checkPkcs1Encoding1(byte[] bArr) {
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

    private static int checkPkcs1Encoding2(byte[] bArr) {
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

    private byte[] decodeBlock(byte[] bArr, int i10, int i11) throws PGzD6265 {
        int outputBlockSize = this.engine.getOutputBlockSize();
        byte[] bArrProcessBlock = this.engine.processBlock(bArr, i10, i11);
        boolean z10 = this.useStrictLength & (bArrProcessBlock.length != outputBlockSize);
        byte[] bArr2 = bArrProcessBlock.length < outputBlockSize ? this.blockBuffer : bArrProcessBlock;
        int iCheckPkcs1Encoding2 = this.forPrivateKey ? checkPkcs1Encoding2(bArr2) : checkPkcs1Encoding1(bArr2);
        if (z10 || (iCheckPkcs1Encoding2 < 0)) {
            wt.MY3jR.mK94T(bArrProcessBlock, (byte) 0);
            byte[] bArr3 = this.blockBuffer;
            wt.MY3jR.eTQUrp(bArr3, 0, Math.max(0, bArr3.length - bArrProcessBlock.length), (byte) 0);
            return null;
        }
        try {
            byte[] bArr4 = new byte[iCheckPkcs1Encoding2];
            System.arraycopy(bArr2, bArr2.length - iCheckPkcs1Encoding2, bArr4, 0, iCheckPkcs1Encoding2);
            return bArr4;
        } finally {
            wt.MY3jR.mK94T(bArrProcessBlock, (byte) 0);
            byte[] bArr5 = this.blockBuffer;
            wt.MY3jR.eTQUrp(bArr5, 0, Math.max(0, bArr5.length - bArrProcessBlock.length), (byte) 0);
        }
    }

    private byte[] encodeBlock(byte[] bArr, int i10, int i11) throws PGzD6265 {
        if (i11 > getInputBlockSize()) {
            throw new IllegalArgumentException("input data too large");
        }
        int inputBlockSize = this.engine.getInputBlockSize();
        byte[] bArr2 = new byte[inputBlockSize];
        if (this.forPrivateKey) {
            bArr2[0] = 1;
            for (int i12 = 1; i12 != (inputBlockSize - i11) - 1; i12++) {
                bArr2[i12] = -1;
            }
        } else {
            this.random.nextBytes(bArr2);
            bArr2[0] = 2;
            for (int i13 = 1; i13 != (inputBlockSize - i11) - 1; i13++) {
                while (bArr2[i13] == 0) {
                    bArr2[i13] = (byte) this.random.nextInt();
                }
            }
        }
        int i14 = inputBlockSize - i11;
        bArr2[i14 - 1] = 0;
        System.arraycopy(bArr, i10, bArr2, i14, i11);
        return this.engine.processBlock(bArr2, 0, inputBlockSize);
    }

    private boolean useStrict() {
        if (U080F.ivfTYNl("org.bouncycastle.pkcs1.not_strict", true)) {
            return false;
        }
        return !U080F.ivfTYNl("org.bouncycastle.pkcs1.strict", false);
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getInputBlockSize() {
        int inputBlockSize = this.engine.getInputBlockSize();
        return this.forEncryption ? inputBlockSize - 10 : inputBlockSize;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public int getOutputBlockSize() {
        int outputBlockSize = this.engine.getOutputBlockSize();
        return this.forEncryption ? outputBlockSize : outputBlockSize - 10;
    }

    public MY3jR getUnderlyingCipher() {
        return this.engine;
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public void init(boolean z10, JQAVH jqavh) {
        AAnYcst aAnYcst;
        if (jqavh instanceof TPlO3) {
            TPlO3 tPlO3 = (TPlO3) jqavh;
            this.random = tPlO3.aXYSYCVY();
            aAnYcst = (AAnYcst) tPlO3.eszJ2B0a();
        } else {
            aAnYcst = (AAnYcst) jqavh;
            if (!aAnYcst.eszJ2B0a() && z10) {
                this.random = Gyx10a.zDWsfFRp();
            }
        }
        this.engine.init(z10, jqavh);
        this.forPrivateKey = aAnYcst.eszJ2B0a();
        this.forEncryption = z10;
        this.blockBuffer = new byte[this.engine.getOutputBlockSize()];
    }

    @Override // org.bouncycastle.crypto.MY3jR
    public byte[] processBlock(byte[] bArr, int i10, int i11) throws PGzD6265 {
        return this.forEncryption ? encodeBlock(bArr, i10, i11) : decodeBlock(bArr, i10, i11);
    }
}
