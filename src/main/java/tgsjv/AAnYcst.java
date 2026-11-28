package tgsjv;

import java.util.List;
import nhyo99.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends NUIvmoc.AAnYcst {
    public final UjGBKKw aXYSYCVY;
    public final List eLbhX59K;
    public final UjGBKKw eszJ2B0a;

    public AAnYcst(UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, List list) {
        if (ujGBKKw == null) {
            throw new NullPointerException("Null primarySurfaceEdge");
        }
        this.eszJ2B0a = ujGBKKw;
        if (ujGBKKw2 == null) {
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        this.aXYSYCVY = ujGBKKw2;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.eLbhX59K = list;
    }

    @Override // tgsjv.NUIvmoc.AAnYcst
    public UjGBKKw aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // tgsjv.NUIvmoc.AAnYcst
    public UjGBKKw eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof NUIvmoc.AAnYcst) {
            NUIvmoc.AAnYcst aAnYcst = (NUIvmoc.AAnYcst) obj;
            if (this.eszJ2B0a.equals(aAnYcst.aXYSYCVY()) && this.aXYSYCVY.equals(aAnYcst.eLbhX59K()) && this.eLbhX59K.equals(aAnYcst.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // tgsjv.NUIvmoc.AAnYcst
    public List eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return ((((this.eszJ2B0a.hashCode() ^ 1000003) * 1000003) ^ this.aXYSYCVY.hashCode()) * 1000003) ^ this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "In{primarySurfaceEdge=" + this.eszJ2B0a + ", secondarySurfaceEdge=" + this.aXYSYCVY + ", outConfigs=" + this.eLbhX59K + "}";
    }
}
