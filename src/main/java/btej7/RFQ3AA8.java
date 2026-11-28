package btej7;

import android.media.MediaCodec;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public byte[] aXYSYCVY;
    public int dUI84;
    public int eLbhX59K;
    public byte[] eszJ2B0a;
    public int[] ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public final MediaCodec.CryptoInfo rjljd6i;
    public int[] zDWsfFRp;
    public final AAnYcst zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final MediaCodec.CryptoInfo.Pattern aXYSYCVY;
        public final MediaCodec.CryptoInfo eszJ2B0a;

        public final void aXYSYCVY(int i10, int i11) {
            this.aXYSYCVY.set(i10, i11);
            this.eszJ2B0a.setPattern(this.aXYSYCVY);
        }

        public AAnYcst(MediaCodec.CryptoInfo cryptoInfo) {
            this.eszJ2B0a = cryptoInfo;
            this.aXYSYCVY = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }
    }

    public RFQ3AA8() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.rjljd6i = cryptoInfo;
        this.zPJpxWz = YcaGN.eszJ2B0a >= 24 ? new AAnYcst(cryptoInfo) : null;
    }

    public void aXYSYCVY(int i10) {
        if (i10 == 0) {
            return;
        }
        if (this.zDWsfFRp == null) {
            int[] iArr = new int[1];
            this.zDWsfFRp = iArr;
            this.rjljd6i.numBytesOfClearData = iArr;
        }
        int[] iArr2 = this.zDWsfFRp;
        iArr2[0] = iArr2[0] + i10;
    }

    public void eLbhX59K(int i10, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i11, int i12, int i13) {
        this.osx7Pl0E = i10;
        this.zDWsfFRp = iArr;
        this.ivfTYNl = iArr2;
        this.aXYSYCVY = bArr;
        this.eszJ2B0a = bArr2;
        this.eLbhX59K = i11;
        this.dUI84 = i12;
        this.oZ7qYn = i13;
        MediaCodec.CryptoInfo cryptoInfo = this.rjljd6i;
        cryptoInfo.numSubSamples = i10;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i11;
        if (YcaGN.eszJ2B0a >= 24) {
            ((AAnYcst) t3jmd7k.MY3jR.ivfTYNl(this.zPJpxWz)).aXYSYCVY(i12, i13);
        }
    }

    public MediaCodec.CryptoInfo eszJ2B0a() {
        return this.rjljd6i;
    }
}
