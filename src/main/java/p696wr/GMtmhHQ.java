package p696wr;

import kotlin.UByte;
import p211gr.AAnYcst;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class GMtmhHQ extends O5Z56VT6 {
    public AAnYcst njNibPNp;

    public GMtmhHQ(AAnYcst aAnYcst) {
        this.njNibPNp = aAnYcst;
    }

    public static GMtmhHQ zDWsfFRp(Object obj) {
        if (obj instanceof GMtmhHQ) {
            return (GMtmhHQ) obj;
        }
        if (obj != null) {
            return new GMtmhHQ(AAnYcst.egsKh(obj));
        }
        return null;
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return this.njNibPNp;
    }

    public String toString() {
        StringBuilder sb2;
        int i10;
        byte[] bArrWtGiK9b = this.njNibPNp.wtGiK9b();
        if (bArrWtGiK9b.length == 1) {
            sb2 = new StringBuilder();
            sb2.append("KeyUsage: 0x");
            i10 = bArrWtGiK9b[0] & UByte.MAX_VALUE;
        } else {
            sb2 = new StringBuilder();
            sb2.append("KeyUsage: 0x");
            i10 = (bArrWtGiK9b[0] & UByte.MAX_VALUE) | ((bArrWtGiK9b[1] & UByte.MAX_VALUE) << 8);
        }
        sb2.append(Integer.toHexString(i10));
        return sb2.toString();
    }
}
