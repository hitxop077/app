package p696wr;

import p211gr.AliKj1I;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class BgOcqi extends O5Z56VT6 {
    public AliKj1I njNibPNp;

    public BgOcqi(AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I;
    }

    public static BgOcqi zDWsfFRp(Object obj) {
        if (obj instanceof BgOcqi) {
            return (BgOcqi) obj;
        }
        if (obj != null) {
            return new BgOcqi(AliKj1I.egsKh(obj));
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }
}
