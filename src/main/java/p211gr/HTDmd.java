package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class HTDmd implements XbU7b, XaeRKn {
    public GMtmhHQ njNibPNp;

    public HTDmd(GMtmhHQ gMtmhHQ) {
        this.njNibPNp = gMtmhHQ;
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return IGmZk.eszJ2B0a(this.njNibPNp.oZ7qYn());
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
