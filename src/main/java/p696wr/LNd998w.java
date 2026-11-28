package p696wr;

import p211gr.AliKj1I;
import p211gr.Bv3FS;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends O5Z56VT6 {
    public Bv3FS njNibPNp;
    public Bv3FS vo5p9AUA;

    public LNd998w(AliKj1I aliKj1I) {
        if (aliKj1I.size() == 2) {
            this.njNibPNp = Bv3FS.myMyVU(aliKj1I.ceTXybVl(0));
            this.vo5p9AUA = Bv3FS.myMyVU(aliKj1I.ceTXybVl(1));
        } else {
            throw new IllegalArgumentException("Bad sequence size: " + aliKj1I.size());
        }
    }

    public static LNd998w zDWsfFRp(Object obj) {
        if (obj instanceof LNd998w) {
            return (LNd998w) obj;
        }
        if (obj != null) {
            return new LNd998w(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public Bv3FS dUI84() {
        return this.njNibPNp;
    }

    public Bv3FS ivfTYNl() {
        return this.vo5p9AUA;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(this.njNibPNp);
        w7Cnq5.eszJ2B0a(this.vo5p9AUA);
        return new FjjWA4N(w7Cnq5);
    }
}
