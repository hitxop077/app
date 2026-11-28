package Vr;

import p211gr.AliKj1I;
import p211gr.BcXKTU;
import p211gr.FjjWA4N;
import p211gr.Jg4Z0Io9;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.VI3TfJlk;
import p211gr.W7Cnq5;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public byte[] njNibPNp;
    public int vo5p9AUA;

    public MY3jR(AliKj1I aliKj1I) {
        this.njNibPNp = Jg4Z0Io9.fk0tr(aliKj1I.ceTXybVl(0)).egsKh();
        this.vo5p9AUA = aliKj1I.size() == 2 ? VI3TfJlk.fk0tr(aliKj1I.ceTXybVl(1)).aNB31q() : 12;
    }

    public static MY3jR ivfTYNl(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public byte[] dUI84() {
        return wt.MY3jR.oZ7qYn(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        W7Cnq5 w7Cnq5 = new W7Cnq5(2);
        w7Cnq5.eszJ2B0a(new BcXKTU(this.njNibPNp));
        if (this.vo5p9AUA != 12) {
            w7Cnq5.eszJ2B0a(new VI3TfJlk(this.vo5p9AUA));
        }
        return new FjjWA4N(w7Cnq5);
    }

    public int zDWsfFRp() {
        return this.vo5p9AUA;
    }

    public MY3jR(byte[] bArr, int i10) {
        this.njNibPNp = wt.MY3jR.oZ7qYn(bArr);
        this.vo5p9AUA = i10;
    }
}
