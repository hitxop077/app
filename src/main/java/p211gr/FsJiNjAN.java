package p211gr;

import java.io.IOException;
import java.io.InputStream;
import yt.AAnYcst;

/* JADX INFO: loaded from: classes5.dex */
public class FsJiNjAN implements RFQ3AA8 {
    public GMtmhHQ njNibPNp;
    public Db8eU7XV vo5p9AUA;

    public FsJiNjAN(GMtmhHQ gMtmhHQ) {
        this.njNibPNp = gMtmhHQ;
    }

    public static BgOcqi eszJ2B0a(GMtmhHQ gMtmhHQ) {
        Db8eU7XV db8eU7XV = new Db8eU7XV(gMtmhHQ, false);
        return new BgOcqi(AAnYcst.zDWsfFRp(db8eU7XV), db8eU7XV.ivfTYNl());
    }

    @Override // p211gr.RFQ3AA8
    public InputStream getBitStream() {
        Db8eU7XV db8eU7XV = new Db8eU7XV(this.njNibPNp, false);
        this.vo5p9AUA = db8eU7XV;
        return db8eU7XV;
    }

    @Override // p211gr.XaeRKn
    public RkdvoZ getLoadedObject() {
        return eszJ2B0a(this.njNibPNp);
    }

    @Override // p211gr.RFQ3AA8
    public int getPadBits() {
        return this.vo5p9AUA.ivfTYNl();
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
