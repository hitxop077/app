package p696wr;

import p211gr.AfGFIA;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 extends O5Z56VT6 {
    public final H8UuVVi[] njNibPNp;

    public LksRT6(AliKj1I aliKj1I) {
        this.njNibPNp = new H8UuVVi[aliKj1I.size()];
        for (int i10 = 0; i10 != aliKj1I.size(); i10++) {
            this.njNibPNp[i10] = H8UuVVi.ivfTYNl(aliKj1I.ceTXybVl(i10));
        }
    }

    public static LksRT6 dUI84(Object obj) {
        if (obj instanceof LksRT6) {
            return (LksRT6) obj;
        }
        if (obj != null) {
            return new LksRT6(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static LksRT6 ivfTYNl(AfGFIA afGFIA, boolean z10) {
        return new LksRT6(AliKj1I.fk0tr(afGFIA, z10));
    }

    public static H8UuVVi[] zDWsfFRp(H8UuVVi[] h8UuVViArr) {
        H8UuVVi[] h8UuVViArr2 = new H8UuVVi[h8UuVViArr.length];
        System.arraycopy(h8UuVViArr, 0, h8UuVViArr2, 0, h8UuVViArr.length);
        return h8UuVViArr2;
    }

    public H8UuVVi[] qLLw0g() {
        return zDWsfFRp(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return new FjjWA4N(this.njNibPNp);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append("GeneralNames:");
        stringBuffer.append(strZDWsfFRp);
        for (int i10 = 0; i10 != this.njNibPNp.length; i10++) {
            stringBuffer.append("    ");
            stringBuffer.append(this.njNibPNp[i10]);
            stringBuffer.append(strZDWsfFRp);
        }
        return stringBuffer.toString();
    }

    public LksRT6(H8UuVVi h8UuVVi) {
        this.njNibPNp = new H8UuVVi[]{h8UuVVi};
    }
}
