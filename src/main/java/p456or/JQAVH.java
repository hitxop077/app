package p456or;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends O5Z56VT6 {
    public JmXmcSi njNibPNp;
    public Jg4Z0Io9 vo5p9AUA;

    public JQAVH(AliKj1I aliKj1I) {
        this.njNibPNp = (JmXmcSi) aliKj1I.ceTXybVl(0);
        this.vo5p9AUA = (Jg4Z0Io9) aliKj1I.ceTXybVl(1);
    }

    public static JQAVH ivfTYNl(Object obj) {
        if (obj instanceof JQAVH) {
            return (JQAVH) obj;
        }
        if (obj != null) {
            return new JQAVH(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static JQAVH zDWsfFRp(AfGFIA afGFIA, boolean z10) {
        return ivfTYNl(AliKj1I.fk0tr(afGFIA, z10));
    }

    public Jg4Z0Io9 dUI84() {
        return this.vo5p9AUA;
    }

    public JmXmcSi qLLw0g() {
        return this.njNibPNp;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }
}
