package p576sr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public int gmzPK;
    public int njNibPNp;
    public int vo5p9AUA;
    public int zYD7SXW6;

    public MY3jR(AliKj1I aliKj1I) {
        this.njNibPNp = VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(0)).sgXstV();
        if (aliKj1I.ceTXybVl(1) instanceof VI3TfJlk) {
            this.vo5p9AUA = ((VI3TfJlk) aliKj1I.ceTXybVl(1)).sgXstV();
        } else {
            if (!(aliKj1I.ceTXybVl(1) instanceof AliKj1I)) {
                throw new IllegalArgumentException("object parse error");
            }
            AliKj1I aliKj1IEgsKh = AliKj1I.egsKh(aliKj1I.ceTXybVl(1));
            this.vo5p9AUA = VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(0)).sgXstV();
            this.gmzPK = VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(1)).sgXstV();
            this.zYD7SXW6 = VI3TfJlk.fk0tr(aliKj1IEgsKh.ceTXybVl(2)).sgXstV();
        }
    }

    public static MY3jR zDWsfFRp(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public int dUI84() {
        return this.gmzPK;
    }

    public int ivfTYNl() {
        return this.vo5p9AUA;
    }

    public int q1ORKN() {
        return this.njNibPNp;
    }

    public int qLLw0g() {
        return this.zYD7SXW6;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(new VI3TfJlk(this.njNibPNp));
        if (this.gmzPK == 0) {
            w7Cnq5.eszJ2B0a(new VI3TfJlk(this.vo5p9AUA));
        } else {
            W7Cnq5 w7Cnq6 = new W7Cnq5(3);
            w7Cnq6.eszJ2B0a(new VI3TfJlk(this.vo5p9AUA));
            w7Cnq6.eszJ2B0a(new VI3TfJlk(this.gmzPK));
            w7Cnq6.eszJ2B0a(new VI3TfJlk(this.zYD7SXW6));
            w7Cnq5.eszJ2B0a(new FjjWA4N(w7Cnq6));
        }
        return new FjjWA4N(w7Cnq5);
    }
}
