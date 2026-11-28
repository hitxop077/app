package p211gr;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class IDClkQ0 implements RFQ3AA8 {
    public final MNBnd njNibPNp;
    public int vo5p9AUA = 0;

    public IDClkQ0(MNBnd mNBnd) {
        this.njNibPNp = mNBnd;
    }

    public final InputStream eszJ2B0a(boolean z10) throws IOException {
        int iOsx7Pl0E = this.njNibPNp.osx7Pl0E();
        if (iOsx7Pl0E < 1) {
            throw new IllegalStateException("content octets cannot be empty");
        }
        int i10 = this.njNibPNp.read();
        this.vo5p9AUA = i10;
        if (i10 > 0) {
            if (iOsx7Pl0E < 2) {
                throw new IllegalStateException("zero length data with non-zero pad bits");
            }
            if (i10 > 7) {
                throw new IllegalStateException("pad bits cannot be greater than 7 or less than 0");
            }
            if (z10) {
                throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.vo5p9AUA);
            }
        }
        return this.njNibPNp;
    }

    @Override // p211gr.RFQ3AA8
    public InputStream getBitStream() {
        return eszJ2B0a(false);
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return AAnYcst.nyeBEo(this.njNibPNp.oZ7qYn());
    }

    @Override // p211gr.RFQ3AA8
    public int getPadBits() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new LksRT6("IOException converting stream to byte array: " + e10.getMessage(), e10);
        }
    }
}
