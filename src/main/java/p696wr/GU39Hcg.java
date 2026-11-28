package p696wr;

import p211gr.AliKj1I;
import p211gr.FjjWA4N;
import p211gr.O5Z56VT6;
import p211gr.RkdvoZ;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg extends O5Z56VT6 {
    public MY3jR[] njNibPNp;

    public GU39Hcg(AliKj1I aliKj1I) {
        if (aliKj1I.size() < 1) {
            throw new IllegalArgumentException("sequence may not be empty");
        }
        this.njNibPNp = new MY3jR[aliKj1I.size()];
        for (int i10 = 0; i10 != aliKj1I.size(); i10++) {
            this.njNibPNp[i10] = MY3jR.dUI84(aliKj1I.ceTXybVl(i10));
        }
    }

    public static GU39Hcg dUI84(Object obj) {
        if (obj instanceof GU39Hcg) {
            return (GU39Hcg) obj;
        }
        if (obj != null) {
            return new GU39Hcg(AliKj1I.egsKh(obj));
        }
        return null;
    }

    public static MY3jR[] zDWsfFRp(MY3jR[] mY3jRArr) {
        MY3jR[] mY3jRArr2 = new MY3jR[mY3jRArr.length];
        System.arraycopy(mY3jRArr, 0, mY3jRArr2, 0, mY3jRArr.length);
        return mY3jRArr2;
    }

    public MY3jR[] ivfTYNl() {
        return zDWsfFRp(this.njNibPNp);
    }

    @Override // p211gr.O5Z56VT6, p211gr.XbU7b
    public RkdvoZ toASN1Primitive() {
        return new FjjWA4N(this.njNibPNp);
    }

    public String toString() {
        return "AuthorityInformationAccess: Oid(" + this.njNibPNp[0].ivfTYNl().d3penA() + ")";
    }
}
