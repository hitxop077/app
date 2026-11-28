package com.google.android.exoplayer2;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Kb9URZ implements NUIvmoc {
    public final com.google.common.collect.UhFXwfhx njNibPNp;
    public static final Kb9URZ vo5p9AUA = new Kb9URZ(com.google.common.collect.UhFXwfhx.of());
    public static final NUIvmoc.MY3jR gmzPK = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.Ncz6mJ
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final NUIvmoc eszJ2B0a(Bundle bundle) {
            return Kb9URZ.eszJ2B0a(bundle);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements NUIvmoc {
        public static final NUIvmoc.MY3jR xINpNt2d = new NUIvmoc.MY3jR() { // from class: com.google.android.exoplayer2.CkUmZ9
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final NUIvmoc eszJ2B0a(Bundle bundle) {
                return Kb9URZ.MY3jR.eszJ2B0a(bundle);
            }
        };
        public final int gmzPK;
        public final muq3905x.DrXCNOo9 njNibPNp;
        public final int[] vo5p9AUA;
        public final boolean[] zYD7SXW6;

        public MY3jR(muq3905x.DrXCNOo9 drXCNOo9, int[] iArr, int i10, boolean[] zArr) {
            int i11 = drXCNOo9.njNibPNp;
            t3jmd7k.MY3jR.eszJ2B0a(i11 == iArr.length && i11 == zArr.length);
            this.njNibPNp = drXCNOo9;
            this.vo5p9AUA = (int[]) iArr.clone();
            this.gmzPK = i10;
            this.zYD7SXW6 = (boolean[]) zArr.clone();
        }

        public static /* synthetic */ MY3jR eszJ2B0a(Bundle bundle) {
            muq3905x.DrXCNOo9 drXCNOo9 = (muq3905x.DrXCNOo9) t3jmd7k.RFQ3AA8.ivfTYNl(muq3905x.DrXCNOo9.xINpNt2d, bundle.getBundle(oZ7qYn(0)));
            t3jmd7k.MY3jR.ivfTYNl(drXCNOo9);
            return new MY3jR(drXCNOo9, (int[]) com.google.common.base.Lx1jI.eszJ2B0a(bundle.getIntArray(oZ7qYn(1)), new int[drXCNOo9.njNibPNp]), bundle.getInt(oZ7qYn(2), -1), (boolean[]) com.google.common.base.Lx1jI.eszJ2B0a(bundle.getBooleanArray(oZ7qYn(3)), new boolean[drXCNOo9.njNibPNp]));
        }

        private static String oZ7qYn(int i10) {
            return Integer.toString(i10, 36);
        }

        public muq3905x.DrXCNOo9 aXYSYCVY() {
            return this.njNibPNp;
        }

        public boolean dUI84(int i10, boolean z10) {
            int i11 = this.vo5p9AUA[i10];
            if (i11 != 4) {
                return z10 && i11 == 3;
            }
            return true;
        }

        public int eLbhX59K() {
            return this.gmzPK;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && MY3jR.class == obj.getClass()) {
                MY3jR mY3jR = (MY3jR) obj;
                if (this.gmzPK == mY3jR.gmzPK && this.njNibPNp.equals(mY3jR.njNibPNp) && Arrays.equals(this.vo5p9AUA, mY3jR.vo5p9AUA) && Arrays.equals(this.zYD7SXW6, mY3jR.zYD7SXW6)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.njNibPNp.hashCode() * 31) + Arrays.hashCode(this.vo5p9AUA)) * 31) + this.gmzPK) * 31) + Arrays.hashCode(this.zYD7SXW6);
        }

        public boolean ivfTYNl(int i10) {
            return this.zYD7SXW6[i10];
        }

        public boolean osx7Pl0E(int i10) {
            return dUI84(i10, false);
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(oZ7qYn(0), this.njNibPNp.toBundle());
            bundle.putIntArray(oZ7qYn(1), this.vo5p9AUA);
            bundle.putInt(oZ7qYn(2), this.gmzPK);
            bundle.putBooleanArray(oZ7qYn(3), this.zYD7SXW6);
            return bundle;
        }

        public boolean zDWsfFRp() {
            return com.google.common.primitives.MY3jR.eszJ2B0a(this.zYD7SXW6, true);
        }
    }

    public Kb9URZ(List list) {
        this.njNibPNp = com.google.common.collect.UhFXwfhx.copyOf((Collection) list);
    }

    public static /* synthetic */ Kb9URZ eszJ2B0a(Bundle bundle) {
        return new Kb9URZ(t3jmd7k.RFQ3AA8.eLbhX59K(MY3jR.xINpNt2d, bundle.getParcelableArrayList(zDWsfFRp(0)), com.google.common.collect.UhFXwfhx.of()));
    }

    private static String zDWsfFRp(int i10) {
        return Integer.toString(i10, 36);
    }

    public com.google.common.collect.UhFXwfhx aXYSYCVY() {
        return this.njNibPNp;
    }

    public boolean eLbhX59K(int i10) {
        for (int i11 = 0; i11 < this.njNibPNp.size(); i11++) {
            MY3jR mY3jR = (MY3jR) this.njNibPNp.get(i11);
            if (mY3jR.zDWsfFRp() && mY3jR.eLbhX59K() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Kb9URZ.class != obj.getClass()) {
            return false;
        }
        return this.njNibPNp.equals(((Kb9URZ) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(zDWsfFRp(0), t3jmd7k.RFQ3AA8.dUI84(this.njNibPNp));
        return bundle;
    }
}
