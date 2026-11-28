package dyzrs;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends Bv3FS.AAnYcst {
    public final String q1ORKN;
    public final int qLLw0g;
    public final List uTIfLNK0;
    public final int zPJpxWz;

    public XbU7b(int i10, int i11, String str, List list) {
        this.zPJpxWz = i10;
        this.qLLw0g = i11;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.q1ORKN = str;
        if (list == null) {
            throw new NullPointerException("Null typicalSizes");
        }
        this.uTIfLNK0 = list;
    }

    @Override // dyzrs.Bv3FS.AAnYcst
    public int dUI84() {
        return this.zPJpxWz;
    }

    @Override // dyzrs.Bv3FS.AAnYcst
    public int eLbhX59K() {
        return this.qLLw0g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Bv3FS.AAnYcst) {
            Bv3FS.AAnYcst aAnYcst = (Bv3FS.AAnYcst) obj;
            if (this.zPJpxWz == aAnYcst.dUI84() && this.qLLw0g == aAnYcst.eLbhX59K() && this.q1ORKN.equals(aAnYcst.zDWsfFRp()) && this.uTIfLNK0.equals(aAnYcst.osx7Pl0E())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.zPJpxWz ^ 1000003) * 1000003) ^ this.qLLw0g) * 1000003) ^ this.q1ORKN.hashCode()) * 1000003) ^ this.uTIfLNK0.hashCode();
    }

    @Override // dyzrs.Bv3FS.AAnYcst
    public List osx7Pl0E() {
        return this.uTIfLNK0;
    }

    public String toString() {
        return "ConstantQuality{value=" + this.zPJpxWz + ", highSpeedValue=" + this.qLLw0g + ", name=" + this.q1ORKN + ", typicalSizes=" + this.uTIfLNK0 + "}";
    }

    @Override // dyzrs.Bv3FS.AAnYcst
    public String zDWsfFRp() {
        return this.q1ORKN;
    }
}
