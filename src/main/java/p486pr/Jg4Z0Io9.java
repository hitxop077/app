package p486pr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FOuNY;
import p211gr.HUx1xD;
import p211gr.ItX6BnZf;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 extends O5Z56VT6 {
    public ItX6BnZf gmzPK;
    public JmXmcSi njNibPNp;
    public XbU7b vo5p9AUA;

    public Jg4Z0Io9(JmXmcSi jmXmcSi, XbU7b xbU7b, ItX6BnZf itX6BnZf) {
        this.njNibPNp = jmXmcSi;
        this.vo5p9AUA = xbU7b;
        this.gmzPK = itX6BnZf;
    }

    public static Jg4Z0Io9 qLLw0g(Object obj) {
        if (obj instanceof Jg4Z0Io9) {
            return (Jg4Z0Io9) obj;
        }
        if (obj != null) {
            return new Jg4Z0Io9(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public XbU7b dUI84() {
        return this.vo5p9AUA;
    }

    public JmXmcSi ivfTYNl() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(3);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(new FOuNY(true, 0, this.vo5p9AUA));
        ItX6BnZf itX6BnZf = this.gmzPK;
        if (itX6BnZf != null) {
            w7Cnq5.eszJ2B0a(itX6BnZf);
        }
        return new HUx1xD(w7Cnq5);
    }

    public ItX6BnZf zDWsfFRp() {
        return this.gmzPK;
    }

    public Jg4Z0Io9(AliKj1I aliKj1I) {
        this.njNibPNp = (JmXmcSi) aliKj1I.ceTXybVl(0);
        this.vo5p9AUA = ((AfGFIA) aliKj1I.ceTXybVl(1)).aNB31q();
        if (aliKj1I.size() == 3) {
            this.gmzPK = (ItX6BnZf) aliKj1I.ceTXybVl(2);
        }
    }
}
