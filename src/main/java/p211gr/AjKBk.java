package p211gr;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class AjKBk implements XR9Xco {
    public MNBnd njNibPNp;

    public AjKBk(MNBnd mNBnd) {
        this.njNibPNp = mNBnd;
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return new BcXKTU(this.njNibPNp.oZ7qYn());
    }

    @Override // p211gr.XR9Xco
    public InputStream getOctetStream() {
        return this.njNibPNp;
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
