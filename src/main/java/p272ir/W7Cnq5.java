package p272ir;

import java.util.Iterator;
import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;
import p211gr.XbU7b;
import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends O5Z56VT6 implements Iterable {
    public final XbU7b[] njNibPNp;

    public W7Cnq5(AliKj1I aliKj1I) {
        this.njNibPNp = new XbU7b[aliKj1I.size()];
        int i10 = 0;
        while (true) {
            XbU7b[] xbU7bArr = this.njNibPNp;
            if (i10 == xbU7bArr.length) {
                return;
            }
            xbU7bArr[i10] = XbU7b.qLLw0g(aliKj1I.ceTXybVl(i10));
            i10++;
        }
    }

    public static W7Cnq5 zDWsfFRp(Object obj) {
        if (obj instanceof W7Cnq5) {
            return (W7Cnq5) obj;
        }
        if (obj != null) {
            return new W7Cnq5(AliKj1I.egsKh(obj));
        }
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new MY3jR.C2324MY3jR(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return new FjjWA4N(this.njNibPNp);
    }

    public W7Cnq5(XbU7b[] xbU7bArr) {
        XbU7b[] xbU7bArr2 = new XbU7b[xbU7bArr.length];
        this.njNibPNp = xbU7bArr2;
        System.arraycopy(xbU7bArr, 0, xbU7bArr2, 0, xbU7bArr.length);
    }
}
