package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ZnYtB8l implements XbU7b, XaeRKn {
    public GMtmhHQ njNibPNp;

    public ZnYtB8l(GMtmhHQ gMtmhHQ) {
        this.njNibPNp = gMtmhHQ;
    }

    public static VX4rr eszJ2B0a(GMtmhHQ gMtmhHQ) {
        return new VX4rr(gMtmhHQ.oZ7qYn());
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
            throw new LksRT6(e10.getMessage(), e10);
        }
    }
}
