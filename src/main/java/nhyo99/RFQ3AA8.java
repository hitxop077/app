package nhyo99;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends FsJiNjAN.AAnYcst {
    public final List aXYSYCVY;
    public final UjGBKKw eszJ2B0a;

    public RFQ3AA8(UjGBKKw ujGBKKw, List list) {
        if (ujGBKKw == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.eszJ2B0a = ujGBKKw;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.aXYSYCVY = list;
    }

    @Override // nhyo99.FsJiNjAN.AAnYcst
    public UjGBKKw aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FsJiNjAN.AAnYcst) {
            FsJiNjAN.AAnYcst aAnYcst = (FsJiNjAN.AAnYcst) obj;
            if (this.eszJ2B0a.equals(aAnYcst.aXYSYCVY()) && this.aXYSYCVY.equals(aAnYcst.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // nhyo99.FsJiNjAN.AAnYcst
    public List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "In{surfaceEdge=" + this.eszJ2B0a + ", outConfigs=" + this.aXYSYCVY + "}";
    }
}
