package Ir;

import java.io.OutputStream;
import org.bouncycastle.crypto.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg extends OutputStream {
    public ZKBAd njNibPNp;

    public GU39Hcg(ZKBAd zKBAd) {
        this.njNibPNp = zKBAd;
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
