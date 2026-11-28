package t3jmd7k;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy {
    public final SparseBooleanArray eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public boolean aXYSYCVY;
        public final SparseBooleanArray eszJ2B0a = new SparseBooleanArray();

        public AAnYcst aXYSYCVY(VVpVRy vVpVRy) {
            for (int i10 = 0; i10 < vVpVRy.zDWsfFRp(); i10++) {
                eszJ2B0a(vVpVRy.eLbhX59K(i10));
            }
            return this;
        }

        public AAnYcst eLbhX59K(int... iArr) {
            for (int i10 : iArr) {
                eszJ2B0a(i10);
            }
            return this;
        }

        public AAnYcst eszJ2B0a(int i10) {
            t3jmd7k.MY3jR.osx7Pl0E(!this.aXYSYCVY);
            this.eszJ2B0a.append(i10, true);
            return this;
        }

        public VVpVRy ivfTYNl() {
            t3jmd7k.MY3jR.osx7Pl0E(!this.aXYSYCVY);
            this.aXYSYCVY = true;
            return new VVpVRy(this.eszJ2B0a);
        }

        public AAnYcst zDWsfFRp(int i10, boolean z10) {
            return z10 ? eszJ2B0a(i10) : this;
        }
    }

    public boolean aXYSYCVY(int... iArr) {
        for (int i10 : iArr) {
            if (eszJ2B0a(i10)) {
                return true;
            }
        }
        return false;
    }

    public int eLbhX59K(int i10) {
        t3jmd7k.MY3jR.eLbhX59K(i10, 0, zDWsfFRp());
        return this.eszJ2B0a.keyAt(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VVpVRy)) {
            return false;
        }
        VVpVRy vVpVRy = (VVpVRy) obj;
        if (YcaGN.eszJ2B0a >= 24) {
            return this.eszJ2B0a.equals(vVpVRy.eszJ2B0a);
        }
        if (zDWsfFRp() != vVpVRy.zDWsfFRp()) {
            return false;
        }
        for (int i10 = 0; i10 < zDWsfFRp(); i10++) {
            if (eLbhX59K(i10) != vVpVRy.eLbhX59K(i10)) {
                return false;
            }
        }
        return true;
    }

    public boolean eszJ2B0a(int i10) {
        return this.eszJ2B0a.get(i10);
    }

    public int hashCode() {
        if (YcaGN.eszJ2B0a >= 24) {
            return this.eszJ2B0a.hashCode();
        }
        int iZDWsfFRp = zDWsfFRp();
        for (int i10 = 0; i10 < zDWsfFRp(); i10++) {
            iZDWsfFRp = (iZDWsfFRp * 31) + eLbhX59K(i10);
        }
        return iZDWsfFRp;
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a.size();
    }

    public VVpVRy(SparseBooleanArray sparseBooleanArray) {
        this.eszJ2B0a = sparseBooleanArray;
    }
}
