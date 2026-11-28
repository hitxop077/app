package Gr;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public class CuakH3s9 extends Q5YIo {
    @Override // Gr.Q5YIo
    public void eszJ2B0a(byte[] bArr, byte[] bArr2) {
        this.eLbhX59K = (byte) 0;
        this.aXYSYCVY = new byte[256];
        for (int i10 = 0; i10 < 256; i10++) {
            this.aXYSYCVY[i10] = (byte) i10;
        }
        for (int i11 = 0; i11 < 768; i11++) {
            byte[] bArr3 = this.aXYSYCVY;
            byte b10 = this.eLbhX59K;
            int i12 = i11 & 255;
            byte b11 = bArr3[i12];
            byte b12 = bArr3[(b10 + b11 + bArr[i11 % bArr.length]) & 255];
            this.eLbhX59K = b12;
            bArr3[i12] = bArr3[b12 & UByte.MAX_VALUE];
            bArr3[b12 & UByte.MAX_VALUE] = b11;
        }
        for (int i13 = 0; i13 < 768; i13++) {
            byte[] bArr4 = this.aXYSYCVY;
            byte b13 = this.eLbhX59K;
            int i14 = i13 & 255;
            byte b14 = bArr4[i14];
            byte b15 = bArr4[(b13 + b14 + bArr2[i13 % bArr2.length]) & 255];
            this.eLbhX59K = b15;
            bArr4[i14] = bArr4[b15 & UByte.MAX_VALUE];
            bArr4[b15 & UByte.MAX_VALUE] = b14;
        }
        for (int i15 = 0; i15 < 768; i15++) {
            byte[] bArr5 = this.aXYSYCVY;
            byte b16 = this.eLbhX59K;
            int i16 = i15 & 255;
            byte b17 = bArr5[i16];
            byte b18 = bArr5[(b16 + b17 + bArr[i15 % bArr.length]) & 255];
            this.eLbhX59K = b18;
            bArr5[i16] = bArr5[b18 & UByte.MAX_VALUE];
            bArr5[b18 & UByte.MAX_VALUE] = b17;
        }
        this.eszJ2B0a = (byte) 0;
    }

    @Override // Gr.Q5YIo, org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "VMPC-KSA3";
    }
}
