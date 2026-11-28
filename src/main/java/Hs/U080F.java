package Hs;

import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class U080F extends O5Z56VT6 {
    public final byte[] njNibPNp;
    public final byte[] vo5p9AUA;

    public U080F(byte[] bArr, byte[] bArr2) {
        this.njNibPNp = wt.MY3jR.oZ7qYn(bArr);
        this.vo5p9AUA = wt.MY3jR.oZ7qYn(bArr2);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        p211gr.W7Cnq5 w7Cnq5 = new p211gr.W7Cnq5();
        w7Cnq5.eszJ2B0a(new p211gr.VI3TfJlk(0L));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.njNibPNp));
        w7Cnq5.eszJ2B0a(new BcXKTU(this.vo5p9AUA));
        return new FjjWA4N(w7Cnq5);
    }
}
