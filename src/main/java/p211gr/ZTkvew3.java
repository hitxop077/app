package p211gr;

import java.io.IOException;
import java.io.InputStream;
import yt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class ZTkvew3 implements XR9Xco {
    public GMtmhHQ njNibPNp;

    public ZTkvew3(GMtmhHQ gMtmhHQ) {
        this.njNibPNp = gMtmhHQ;
    }

    public static ECK8f eszJ2B0a(GMtmhHQ gMtmhHQ) {
        return new ECK8f(AAnYcst.zDWsfFRp(new TPlO3(gMtmhHQ)));
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return eszJ2B0a(this.njNibPNp);
    }

    @Override // p211gr.XR9Xco
    public InputStream getOctetStream() {
        return new TPlO3(this.njNibPNp);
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
