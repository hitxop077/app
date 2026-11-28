package p272ir;

import java.io.IOException;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.MCUSO;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends O5Z56VT6 implements N1vNRFSd {
    public final int njNibPNp;
    public final O5Z56VT6 vo5p9AUA;

    public JQAVH(XbU7b xbU7b) {
        O5Z56VT6 o5z56vt6ZDWsfFRp;
        if ((xbU7b instanceof AliKj1I) || (xbU7b instanceof Lx1jI)) {
            this.njNibPNp = 0;
            o5z56vt6ZDWsfFRp = Lx1jI.zDWsfFRp(xbU7b);
        } else {
            if (!(xbU7b instanceof AfGFIA)) {
                throw new IllegalArgumentException("Unknown check object in integrity check.");
            }
            this.njNibPNp = 1;
            o5z56vt6ZDWsfFRp = VVpVRy.ivfTYNl(((AfGFIA) xbU7b).aNB31q());
        }
        this.vo5p9AUA = o5z56vt6ZDWsfFRp;
    }

    public static JQAVH zDWsfFRp(Object obj) {
        if (obj instanceof JQAVH) {
            return (JQAVH) obj;
        }
        if (obj instanceof byte[]) {
            try {
                return new JQAVH(RkdvoZ.sMxPLer((byte[]) obj));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Unable to parse integrity check details.");
            }
        }
        if (obj != null) {
            return new JQAVH((XbU7b) obj);
        }
        return null;
    }

    public int dUI84() {
        return this.njNibPNp;
    }

    public O5Z56VT6 ivfTYNl() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        O5Z56VT6 o5z56vt6 = this.vo5p9AUA;
        return o5z56vt6 instanceof VVpVRy ? new MCUSO(0, o5z56vt6) : o5z56vt6.toASN1Primitive();
    }

    public JQAVH(Lx1jI lx1jI) {
        this((XbU7b) lx1jI);
    }
}
