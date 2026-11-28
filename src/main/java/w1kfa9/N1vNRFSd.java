package w1kfa9;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends JYfojWs.AAnYcst {
    public final List aXYSYCVY;
    public final int eLbhX59K;
    public final List eszJ2B0a;
    public final int ivfTYNl;
    public final int zDWsfFRp;

    public N1vNRFSd(List list, List list2, int i10, int i11, int i12) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = list2;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = i12;
    }

    @Override // w1kfa9.JYfojWs.AAnYcst
    public List aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // w1kfa9.JYfojWs.AAnYcst
    public int eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JYfojWs.AAnYcst) {
            JYfojWs.AAnYcst aAnYcst = (JYfojWs.AAnYcst) obj;
            List list = this.eszJ2B0a;
            if (list != null ? list.equals(aAnYcst.eszJ2B0a()) : aAnYcst.eszJ2B0a() == null) {
                List list2 = this.aXYSYCVY;
                if (list2 != null ? list2.equals(aAnYcst.aXYSYCVY()) : aAnYcst.aXYSYCVY() == null) {
                    if (this.eLbhX59K == aAnYcst.zDWsfFRp() && this.zDWsfFRp == aAnYcst.ivfTYNl() && this.ivfTYNl == aAnYcst.eLbhX59K()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // w1kfa9.JYfojWs.AAnYcst
    public List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        List list = this.eszJ2B0a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        List list2 = this.aXYSYCVY;
        return ((((((iHashCode ^ (list2 != null ? list2.hashCode() : 0)) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp) * 1000003) ^ this.ivfTYNl;
    }

    @Override // w1kfa9.JYfojWs.AAnYcst
    public int ivfTYNl() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "BestSizesAndMaxFpsForConfigs{bestSizes=" + this.eszJ2B0a + ", bestSizesForStreamUseCase=" + this.aXYSYCVY + ", maxFpsForBestSizes=" + this.eLbhX59K + ", maxFpsForStreamUseCase=" + this.zDWsfFRp + ", maxFpsForAllSizes=" + this.ivfTYNl + "}";
    }

    @Override // w1kfa9.JYfojWs.AAnYcst
    public int zDWsfFRp() {
        return this.eLbhX59K;
    }
}
