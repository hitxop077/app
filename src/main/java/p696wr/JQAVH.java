package p696wr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.LNd998w;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class JQAVH extends O5Z56VT6 {
    public LNd998w njNibPNp;
    public VI3TfJlk vo5p9AUA;

    public JQAVH(AliKj1I aliKj1I) {
        this.njNibPNp = LNd998w.egsKh(false);
        this.vo5p9AUA = null;
        if (aliKj1I.size() == 0) {
            this.njNibPNp = null;
            this.vo5p9AUA = null;
            return;
        }
        if (aliKj1I.ceTXybVl(0) instanceof LNd998w) {
            this.njNibPNp = LNd998w.fk0tr(aliKj1I.ceTXybVl(0));
        } else {
            this.njNibPNp = null;
            this.vo5p9AUA = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0));
        }
        if (aliKj1I.size() > 1) {
            if (this.njNibPNp == null) {
                throw new IllegalArgumentException("wrong sequence in constructor");
            }
            this.vo5p9AUA = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(1));
        }
    }

    public static JQAVH zDWsfFRp(Object obj) {
        if (obj instanceof JQAVH) {
            return (JQAVH) obj;
        }
        if (obj instanceof ECK8f) {
            return zDWsfFRp(ECK8f.eszJ2B0a((ECK8f) obj));
        }
        if (obj != null) {
            return new JQAVH(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public boolean dUI84() {
        LNd998w lNd998w = this.njNibPNp;
        return lNd998w != null && lNd998w.ceTXybVl();
    }

    public VI3TfJlk ivfTYNl() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            w7Cnq5.eszJ2B0a(lNd998w);
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            w7Cnq5.eszJ2B0a(vI3TfJlk);
        }
        return new FjjWA4N(w7Cnq5);
    }

    public String toString() {
        StringBuilder sb2;
        if (this.vo5p9AUA == null) {
            sb2 = new StringBuilder();
            sb2.append("BasicConstraints: isCa(");
            sb2.append(dUI84());
            sb2.append(")");
        } else {
            sb2 = new StringBuilder();
            sb2.append("BasicConstraints: isCa(");
            sb2.append(dUI84());
            sb2.append("), pathLenConstraint = ");
            sb2.append(this.vo5p9AUA.ceTXybVl());
        }
        return sb2.toString();
    }
}
