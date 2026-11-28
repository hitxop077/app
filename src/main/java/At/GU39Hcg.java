package At;

import wt.VI3TfJlk;

/* JADX INFO: loaded from: classes5.dex */
public class GU39Hcg implements VI3TfJlk {
    public JQAVH gmzPK;
    public HicDZW njNibPNp;
    public HicDZW vo5p9AUA;

    public void aXYSYCVY(HicDZW hicDZW) {
        this.vo5p9AUA = hicDZW;
    }

    public Object clone() {
        GU39Hcg gU39Hcg = new GU39Hcg();
        gU39Hcg.gmzPK = this.gmzPK;
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW != null) {
            gU39Hcg.eszJ2B0a((HicDZW) hicDZW.clone());
        }
        HicDZW hicDZW2 = this.vo5p9AUA;
        if (hicDZW2 != null) {
            gU39Hcg.aXYSYCVY((HicDZW) hicDZW2.clone());
        }
        return gU39Hcg;
    }

    public void eszJ2B0a(HicDZW hicDZW) {
        this.njNibPNp = hicDZW;
    }

    @Override // wt.VI3TfJlk
    public boolean match(Object obj) {
        try {
            if (!(obj instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) obj;
            HicDZW hicDZW = this.njNibPNp;
            if (hicDZW != null && !hicDZW.match((Object) jqavh.eszJ2B0a())) {
                return false;
            }
            HicDZW hicDZW2 = this.vo5p9AUA;
            if (hicDZW2 != null && !hicDZW2.match((Object) jqavh.aXYSYCVY())) {
                return false;
            }
            JQAVH jqavh2 = this.gmzPK;
            if (jqavh2 != null) {
                return jqavh2.equals(obj);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
