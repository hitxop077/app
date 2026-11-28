package p725xr;

import p211gr.Gyx10a;
import p211gr.JmXmcSi;
import p211gr.N1vNRFSd;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends O5Z56VT6 implements N1vNRFSd {
    public RkdvoZ njNibPNp;

    public XbU7b(Gyx10a gyx10a) {
        this.njNibPNp = gyx10a;
    }

    public static XbU7b zDWsfFRp(Object obj) {
        if (obj == null || (obj instanceof XbU7b)) {
            return (XbU7b) obj;
        }
        if (obj instanceof RkdvoZ) {
            return new XbU7b((RkdvoZ) obj);
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("unknown object in getInstance()");
        }
        try {
            return new XbU7b(RkdvoZ.sMxPLer((byte[]) obj));
        } catch (Exception e10) {
            throw new IllegalArgumentException("unable to parse encoded data: " + e10.getMessage());
        }
    }

    public boolean dUI84() {
        return this.njNibPNp instanceof Gyx10a;
    }

    public RkdvoZ ivfTYNl() {
        return this.njNibPNp;
    }

    public boolean qLLw0g() {
        return this.njNibPNp instanceof JmXmcSi;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public XbU7b(JmXmcSi jmXmcSi) {
        this.njNibPNp = jmXmcSi;
    }

    public XbU7b(RkdvoZ rkdvoZ) {
        this.njNibPNp = rkdvoZ;
    }

    public XbU7b(GU39Hcg gU39Hcg) {
        this.njNibPNp = null;
        this.njNibPNp = gU39Hcg.toASN1Primitive();
    }
}
