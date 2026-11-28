package p696wr;

import java.util.Enumeration;
import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.MCUSO;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class VI3TfJlk extends O5Z56VT6 {
    public SFMiYa njNibPNp;
    public SFMiYa vo5p9AUA;

    public VI3TfJlk(AliKj1I aliKj1I) {
        if (aliKj1I.size() != 1 && aliKj1I.size() != 2) {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
        Enumeration enumerationD3penA = aliKj1I.d3penA();
        while (enumerationD3penA.hasMoreElements()) {
            AfGFIA afGFIAHOK23P5 = AfGFIA.hOK23P5(enumerationD3penA.nextElement());
            if (afGFIAHOK23P5.kOOHmYh() == 0) {
                this.njNibPNp = SFMiYa.ivfTYNl(afGFIAHOK23P5, true);
            } else {
                if (afGFIAHOK23P5.kOOHmYh() != 1) {
                    throw new IllegalArgumentException("Bad tag number: " + afGFIAHOK23P5.kOOHmYh());
                }
                this.vo5p9AUA = SFMiYa.ivfTYNl(afGFIAHOK23P5, true);
            }
        }
    }

    public static VI3TfJlk ivfTYNl(Object obj) {
        if (obj == null || (obj instanceof VI3TfJlk)) {
            return (VI3TfJlk) obj;
        }
        if (obj instanceof AliKj1I) {
            return new VI3TfJlk((AliKj1I) obj);
        }
        throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
    }

    public SFMiYa dUI84() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        SFMiYa sFMiYa = this.njNibPNp;
        if (sFMiYa != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(0, sFMiYa));
        }
        SFMiYa sFMiYa2 = this.vo5p9AUA;
        if (sFMiYa2 != null) {
            w7Cnq5.eszJ2B0a(new MCUSO(1, sFMiYa2));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public SFMiYa zDWsfFRp() {
        return this.njNibPNp;
    }
}
