package Ir;

import java.io.OutputStream;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends OutputStream {
    public LksRT6 njNibPNp;

    public N1vNRFSd(LksRT6 lksRT6) {
        this.njNibPNp = lksRT6;
    }

    public byte[] eszJ2B0a() {
        byte[] bArr = new byte[this.njNibPNp.getDigestSize()];
        this.njNibPNp.doFinal(bArr, 0);
        return bArr;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.njNibPNp.update((byte) i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.njNibPNp.update(bArr, i10, i11);
    }
}
