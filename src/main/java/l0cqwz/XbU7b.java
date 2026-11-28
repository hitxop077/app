package l0cqwz;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends FsJiNjAN.MY3jR {
    public final nhyo99.JmXmcSi aXYSYCVY;
    public final int eLbhX59K;
    public final nhyo99.JmXmcSi eszJ2B0a;
    public final List zDWsfFRp;

    public XbU7b(nhyo99.JmXmcSi jmXmcSi, nhyo99.JmXmcSi jmXmcSi2, int i10, List list) {
        if (jmXmcSi == null) {
            throw new NullPointerException("Null edge");
        }
        this.eszJ2B0a = jmXmcSi;
        if (jmXmcSi2 == null) {
            throw new NullPointerException("Null postviewEdge");
        }
        this.aXYSYCVY = jmXmcSi2;
        this.eLbhX59K = i10;
        if (list == null) {
            throw new NullPointerException("Null outputFormats");
        }
        this.zDWsfFRp = list;
    }

    @Override // l0cqwz.FsJiNjAN.MY3jR
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // l0cqwz.FsJiNjAN.MY3jR
    public List eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FsJiNjAN.MY3jR) {
            FsJiNjAN.MY3jR mY3jR = (FsJiNjAN.MY3jR) obj;
            if (this.eszJ2B0a.equals(mY3jR.eszJ2B0a()) && this.aXYSYCVY.equals(mY3jR.zDWsfFRp()) && this.eLbhX59K == mY3jR.aXYSYCVY() && this.zDWsfFRp.equals(mY3jR.eLbhX59K())) {
                return true;
            }
        }
        return false;
    }

    @Override // l0cqwz.FsJiNjAN.MY3jR
    public nhyo99.JmXmcSi eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return ((((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K) * 1000003) ^ this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "In{edge=" + this.eszJ2B0a + ", postviewEdge=" + this.aXYSYCVY + ", inputFormat=" + this.eLbhX59K + ", outputFormats=" + this.zDWsfFRp + "}";
    }

    @Override // l0cqwz.FsJiNjAN.MY3jR
    public nhyo99.JmXmcSi zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
