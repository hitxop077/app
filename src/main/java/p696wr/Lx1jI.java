package p696wr;

import p211gr.AliKj1I;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import wt.AXWzg4r;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends O5Z56VT6 {
    public AliKj1I njNibPNp;

    public Lx1jI(AliKj1I aliKj1I) {
        this.njNibPNp = aliKj1I;
    }

    public static Lx1jI ivfTYNl(Object obj) {
        if (obj instanceof Lx1jI) {
            return (Lx1jI) obj;
        }
        if (obj != null) {
            return new Lx1jI(AliKj1I.egsKh(obj));
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strZDWsfFRp = AXWzg4r.zDWsfFRp();
        stringBuffer.append("CRLDistPoint:");
        stringBuffer.append(strZDWsfFRp);
        O5Z56VT6[] o5z56vt6ArrZDWsfFRp = zDWsfFRp();
        for (int i10 = 0; i10 != o5z56vt6ArrZDWsfFRp.length; i10++) {
            stringBuffer.append("    ");
            stringBuffer.append(o5z56vt6ArrZDWsfFRp[i10]);
            stringBuffer.append(strZDWsfFRp);
        }
        return stringBuffer.toString();
    }

    public O5Z56VT6[] zDWsfFRp() {
        O5Z56VT6[] o5z56vt6Arr = new O5Z56VT6[this.njNibPNp.size()];
        for (int i10 = 0; i10 != this.njNibPNp.size(); i10++) {
            o5z56vt6Arr[i10] = O5Z56VT6.qLLw0g(this.njNibPNp.ceTXybVl(i10));
        }
        return o5z56vt6Arr;
    }
}
