package Fs;

import java.io.OutputStream;
import org.bouncycastle.crypto.QLaNltKD;

/* JADX INFO: loaded from: classes5.dex */
public class SFMiYa extends OutputStream {
    public QLaNltKD njNibPNp;

    public SFMiYa(QLaNltKD qLaNltKD) {
        this.njNibPNp = qLaNltKD;
    }

    @Override // java.io.OutputStream
    public void write(int i10) {
        this.njNibPNp.update((byte) i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.njNibPNp.update(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) {
        this.njNibPNp.update(bArr, i10, i11);
    }
}
