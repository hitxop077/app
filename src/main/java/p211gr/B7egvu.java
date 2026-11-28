package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class B7egvu implements XbU7b, XaeRKn {
    public final GMtmhHQ gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;

    public B7egvu(int i10, int i11, GMtmhHQ gMtmhHQ) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = gMtmhHQ;
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return this.gmzPK.eLbhX59K(this.njNibPNp, this.vo5p9AUA);
    }

    @Override // p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        try {
            return getLoadedObject();
        } catch (IOException e10) {
            throw new LksRT6(e10.getMessage());
        }
    }
}
