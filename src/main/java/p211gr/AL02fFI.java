package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class AL02fFI implements XbU7b, XaeRKn {
    public GMtmhHQ njNibPNp;

    public AL02fFI(GMtmhHQ gMtmhHQ) {
        this.njNibPNp = gMtmhHQ;
    }

    public static ZQB7k eszJ2B0a(GMtmhHQ gMtmhHQ) {
        return new ZQB7k(gMtmhHQ.oZ7qYn());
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
            throw new IllegalStateException(e10.getMessage());
        }
    }
}
