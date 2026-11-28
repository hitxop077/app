package p486pr;

import p211gr.AliKj1I;
import p211gr.HUx1xD;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.ZQB7k;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends O5Z56VT6 {
    public RFQ3AA8[] njNibPNp;
    public boolean vo5p9AUA;

    public MY3jR(AliKj1I aliKj1I) {
        this.vo5p9AUA = true;
        this.njNibPNp = new RFQ3AA8[aliKj1I.size()];
        int i10 = 0;
        while (true) {
            RFQ3AA8[] rfq3aa8Arr = this.njNibPNp;
            if (i10 == rfq3aa8Arr.length) {
                this.vo5p9AUA = aliKj1I instanceof ZQB7k;
                return;
            } else {
                rfq3aa8Arr[i10] = RFQ3AA8.dUI84(aliKj1I.ceTXybVl(i10));
                i10++;
            }
        }
    }

    public static MY3jR dUI84(Object obj) {
        if (obj instanceof MY3jR) {
            return (MY3jR) obj;
        }
        if (obj != null) {
            return new MY3jR(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public RFQ3AA8[] ivfTYNl() {
        return zDWsfFRp(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.vo5p9AUA ? new ZQB7k(this.njNibPNp) : new HUx1xD(this.njNibPNp);
    }

    public final RFQ3AA8[] zDWsfFRp(RFQ3AA8[] rfq3aa8Arr) {
        int length = rfq3aa8Arr.length;
        RFQ3AA8[] rfq3aa8Arr2 = new RFQ3AA8[length];
        System.arraycopy(rfq3aa8Arr, 0, rfq3aa8Arr2, 0, length);
        return rfq3aa8Arr2;
    }

    public MY3jR(RFQ3AA8[] rfq3aa8Arr) {
        this.vo5p9AUA = true;
        this.njNibPNp = zDWsfFRp(rfq3aa8Arr);
    }
}
