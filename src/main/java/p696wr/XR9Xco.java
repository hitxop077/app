package p696wr;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import wt.U080F;

/* JADX INFO: loaded from: classes5.dex */
public class XR9Xco extends O5Z56VT6 {
    public Hashtable njNibPNp = new Hashtable();
    public Vector vo5p9AUA = new Vector();

    public XR9Xco(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        while (enumerationD3penA.hasMoreElements()) {
            Jg4Z0Io9 jg4Z0Io9QLLw0g = Jg4Z0Io9.qLLw0g(enumerationD3penA.nextElement());
            if (this.njNibPNp.containsKey(jg4Z0Io9QLLw0g.ivfTYNl()) && !U080F.zDWsfFRp("org.bouncycastle.x509.ignore_repeated_extensions")) {
                throw new IllegalArgumentException("repeated extension found: " + jg4Z0Io9QLLw0g.ivfTYNl());
            }
            this.njNibPNp.put(jg4Z0Io9QLLw0g.ivfTYNl(), jg4Z0Io9QLLw0g);
            this.vo5p9AUA.addElement(jg4Z0Io9QLLw0g.ivfTYNl());
        }
    }

    public static XR9Xco dUI84(Object obj) {
        if (obj instanceof XR9Xco) {
            return (XR9Xco) obj;
        }
        if (obj != null) {
            return new XR9Xco(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static XR9Xco ivfTYNl(AfGFIA afGFIA, boolean z10) {
        return dUI84(AliKj1I.fk0tr(afGFIA, z10));
    }

    public Enumeration qLLw0g() {
        return this.vo5p9AUA.elements();
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(this.vo5p9AUA.size());
        Enumeration enumerationElements = this.vo5p9AUA.elements();
        while (enumerationElements.hasMoreElements()) {
            w7Cnq5.eszJ2B0a((Jg4Z0Io9) this.njNibPNp.get((JmXmcSi) enumerationElements.nextElement()));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public Jg4Z0Io9 zDWsfFRp(JmXmcSi jmXmcSi) {
        return (Jg4Z0Io9) this.njNibPNp.get(jmXmcSi);
    }
}
