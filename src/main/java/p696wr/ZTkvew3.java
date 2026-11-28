package p696wr;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.JmXmcSi;
import p211gr.LNd998w;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class ZTkvew3 extends O5Z56VT6 {
    public Hashtable njNibPNp = new Hashtable();
    public Vector vo5p9AUA = new Vector();
    public static final JmXmcSi gmzPK = new JmXmcSi("2.5.29.9");
    public static final JmXmcSi zYD7SXW6 = new JmXmcSi("2.5.29.14");
    public static final JmXmcSi xINpNt2d = new JmXmcSi("2.5.29.15");
    public static final JmXmcSi fdmP9GD = new JmXmcSi("2.5.29.16");
    public static final JmXmcSi vskcqLTQ = new JmXmcSi("2.5.29.17");
    public static final JmXmcSi pz7TsV = new JmXmcSi("2.5.29.18");
    public static final JmXmcSi dNE3s = new JmXmcSi("2.5.29.19");
    public static final JmXmcSi i2VlO = new JmXmcSi("2.5.29.20");
    public static final JmXmcSi zigsCJW = new JmXmcSi("2.5.29.21");
    public static final JmXmcSi ca3iT = new JmXmcSi("2.5.29.23");
    public static final JmXmcSi bBHqyf = new JmXmcSi("2.5.29.24");
    public static final JmXmcSi xnFvJEz = new JmXmcSi("2.5.29.27");
    public static final JmXmcSi cOkM2 = new JmXmcSi("2.5.29.28");
    public static final JmXmcSi sRtu3PUY = new JmXmcSi("2.5.29.29");
    public static final JmXmcSi ytgMq = new JmXmcSi("2.5.29.30");
    public static final JmXmcSi lw3QOa = new JmXmcSi("2.5.29.31");
    public static final JmXmcSi qLTwSRg = new JmXmcSi("2.5.29.32");
    public static final JmXmcSi kEFka3 = new JmXmcSi("2.5.29.33");
    public static final JmXmcSi nhkrxQ = new JmXmcSi("2.5.29.35");
    public static final JmXmcSi gzG2nSGx = new JmXmcSi("2.5.29.36");
    public static final JmXmcSi aunfN = new JmXmcSi("2.5.29.37");
    public static final JmXmcSi lxTJQA = new JmXmcSi("2.5.29.46");
    public static final JmXmcSi c7YX1WU9 = new JmXmcSi("2.5.29.54");
    public static final JmXmcSi unpHX = new JmXmcSi("1.3.6.1.5.5.7.1.1");
    public static final JmXmcSi jac3rpKK = new JmXmcSi("1.3.6.1.5.5.7.1.11");
    public static final JmXmcSi egwiL = new JmXmcSi("1.3.6.1.5.5.7.1.12");
    public static final JmXmcSi hPPIn = new JmXmcSi("1.3.6.1.5.5.7.1.2");
    public static final JmXmcSi tEbMphw = new JmXmcSi("1.3.6.1.5.5.7.1.3");
    public static final JmXmcSi vzUOf = new JmXmcSi("1.3.6.1.5.5.7.1.4");
    public static final JmXmcSi tsE7SX = new JmXmcSi("2.5.29.56");
    public static final JmXmcSi rNBr2J6 = new JmXmcSi("2.5.29.55");

    public ZTkvew3(AliKj1I aliKj1I) {
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        while (enumerationD3penA.hasMoreElements()) {
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(enumerationD3penA.nextElement());
            if (aliKj1IEgsKh.size() == 3) {
                this.njNibPNp.put(aliKj1IEgsKh.ceTXybVl(0), new ECK8f(LNd998w.fk0tr(aliKj1IEgsKh.ceTXybVl(1)), Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(2))));
            } else {
                if (aliKj1IEgsKh.size() != 2) {
                    throw new IllegalArgumentException("Bad sequence size: " + aliKj1IEgsKh.size());
                }
                this.njNibPNp.put(aliKj1IEgsKh.ceTXybVl(0), new ECK8f(false, Jg4Z0Io9.fk0tr(aliKj1IEgsKh.ceTXybVl(1))));
            }
            this.vo5p9AUA.addElement(aliKj1IEgsKh.ceTXybVl(0));
        }
    }

    public static ZTkvew3 zDWsfFRp(Object obj) {
        if (obj == null || (obj instanceof ZTkvew3)) {
            return (ZTkvew3) obj;
        }
        if (obj instanceof AliKj1I) {
            return new ZTkvew3((AliKj1I) obj);
        }
        if (obj instanceof XR9Xco) {
            return new ZTkvew3((AliKj1I) ((XR9Xco) obj).toASN1Primitive());
        }
        if (obj instanceof AfGFIA) {
            return zDWsfFRp(AfGFIA.yiLiUsMh(obj, 128).myMyVU().toASN1Primitive());
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(this.vo5p9AUA.size());
        Enumeration enumerationElements = this.vo5p9AUA.elements();
        while (enumerationElements.hasMoreElements()) {
            W7Cnq5 w7Cnq6 = new W7Cnq5(3);
            JmXmcSi jmXmcSi = (JmXmcSi) enumerationElements.nextElement();
            ECK8f eCK8f = (ECK8f) this.njNibPNp.get(jmXmcSi);
            w7Cnq6.eszJ2B0a(jmXmcSi);
            if (eCK8f.eLbhX59K()) {
                w7Cnq6.eszJ2B0a(LNd998w.zYD7SXW6);
            }
            w7Cnq6.eszJ2B0a(eCK8f.aXYSYCVY());
            w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
