package p696wr;

import java.util.Enumeration;
import java.util.Hashtable;
import p211gr.AliKj1I;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi extends O5Z56VT6 {
    public Hashtable njNibPNp = new Hashtable();
    public AliKj1I vo5p9AUA;

    public JmXmcSi(AliKj1I aliKj1I) {
        this.vo5p9AUA = aliKj1I;
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        while (enumerationD3penA.hasMoreElements()) {
            XbU7b xbU7b = (XbU7b) enumerationD3penA.nextElement();
            if (!(xbU7b.toASN1Primitive() instanceof p211gr.JmXmcSi)) {
                throw new IllegalArgumentException("Only ASN1ObjectIdentifiers allowed in ExtendedKeyUsage.");
            }
            this.njNibPNp.put(xbU7b, xbU7b);
        }
    }

    public static JmXmcSi zDWsfFRp(Object obj) {
        if (obj instanceof JmXmcSi) {
            return (JmXmcSi) obj;
        }
        if (obj != null) {
            return new JmXmcSi(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public ItX6BnZf[] ivfTYNl() {
        ItX6BnZf[] itX6BnZfArr = new ItX6BnZf[this.vo5p9AUA.size()];
        Enumeration enumerationD3penA = this.vo5p9AUA.d3penA();
        int i10 = 0;
        while (enumerationD3penA.hasMoreElements()) {
            itX6BnZfArr[i10] = ItX6BnZf.ivfTYNl(enumerationD3penA.nextElement());
            i10++;
        }
        return itX6BnZfArr;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.vo5p9AUA;
    }
}
