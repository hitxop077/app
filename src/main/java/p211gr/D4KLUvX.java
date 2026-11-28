package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class D4KLUvX implements XbU7b, XaeRKn {
    public GMtmhHQ njNibPNp;

    public D4KLUvX(GMtmhHQ gMtmhHQ) {
        this.njNibPNp = gMtmhHQ;
    }

    public static PI2oT3rO eszJ2B0a(GMtmhHQ gMtmhHQ) throws HicDZW {
        try {
            return new PI2oT3rO(new HUx1xD(gMtmhHQ.oZ7qYn()));
        } catch (IllegalArgumentException e10) {
            throw new HicDZW(e10.getMessage(), e10);
        }
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return eszJ2B0a(this.njNibPNp);
    }

    @Override // p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new LksRT6("unable to get DER object", e10);
        } catch (IllegalArgumentException e11) {
            throw new LksRT6("unable to get DER object", e11);
        }
    }
}
