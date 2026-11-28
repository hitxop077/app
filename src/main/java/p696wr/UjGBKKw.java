package p696wr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.JmXmcSi;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;
import p211gr.XbU7b;

/* JADX INFO: loaded from: classes5.dex */
public class UjGBKKw extends O5Z56VT6 {
    public JmXmcSi njNibPNp;
    public XbU7b vo5p9AUA;

    public UjGBKKw(AliKj1I aliKj1I) {
        if (aliKj1I.size() == 2) {
            this.njNibPNp = JmXmcSi.sgXstV(aliKj1I.ceTXybVl(0));
            this.vo5p9AUA = aliKj1I.ceTXybVl(1);
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
    }

    public static UjGBKKw zDWsfFRp(Object obj) {
        if (obj instanceof UjGBKKw) {
            return (UjGBKKw) obj;
        }
        if (obj != null) {
            return new UjGBKKw(AliKj1I.egsKh(obj));
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }

    public String toString() {
        return "PolicyQualifierInfo[" + this.njNibPNp + ", " + this.vo5p9AUA + "]";
    }
}
