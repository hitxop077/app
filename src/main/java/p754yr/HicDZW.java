package p754yr;

import java.io.ByteArrayOutputStream;
import wt.N1vNRFSd;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HicDZW extends IMpOqqn implements N1vNRFSd {
    public abstract void eszJ2B0a(XbU7b xbU7b);

    @Override // wt.N1vNRFSd
    public byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        XbU7b xbU7b = new XbU7b(byteArrayOutputStream);
        xbU7b.zPJpxWz(this);
        xbU7b.close();
        return byteArrayOutputStream.toByteArray();
    }
}
