package bdf11f7;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final List eszJ2B0a;

    public GU39Hcg(List list) {
        this.eLbhX59K = list;
        this.eszJ2B0a = new ArrayList(list.size());
        this.aXYSYCVY = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.eszJ2B0a.add(((gvghbx0k.HicDZW) list.get(i10)).aXYSYCVY().eszJ2B0a());
            this.aXYSYCVY.add(((gvghbx0k.HicDZW) list.get(i10)).eLbhX59K().eszJ2B0a());
        }
    }

    public List aXYSYCVY() {
        return this.eLbhX59K;
    }

    public List eLbhX59K() {
        return this.aXYSYCVY;
    }

    public List eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
