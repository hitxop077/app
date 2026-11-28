package ay2txtgj;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AfGFIA {
    public static final Comparator oZ7qYn = new Comparator() { // from class: ay2txtgj.EY5bX
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AfGFIA.eszJ2B0a((AfGFIA.AAnYcst) obj, (AfGFIA.AAnYcst) obj2);
        }
    };
    public static final Comparator rjljd6i = new Comparator() { // from class: ay2txtgj.Qq2TyU2J
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Float.compare(((AfGFIA.AAnYcst) obj).eLbhX59K, ((AfGFIA.AAnYcst) obj2).eLbhX59K);
        }
    };
    public int dUI84;
    public final int eszJ2B0a;
    public int ivfTYNl;
    public int osx7Pl0E;
    public final AAnYcst[] eLbhX59K = new AAnYcst[5];
    public final ArrayList aXYSYCVY = new ArrayList();
    public int zDWsfFRp = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public int aXYSYCVY;
        public float eLbhX59K;
        public int eszJ2B0a;

        public AAnYcst() {
        }
    }

    public AfGFIA(int i10) {
        this.eszJ2B0a = i10;
    }

    public static /* synthetic */ int eszJ2B0a(AAnYcst aAnYcst, AAnYcst aAnYcst2) {
        return aAnYcst.eszJ2B0a - aAnYcst2.eszJ2B0a;
    }

    public void dUI84() {
        this.aXYSYCVY.clear();
        this.zDWsfFRp = -1;
        this.ivfTYNl = 0;
        this.osx7Pl0E = 0;
    }

    public void eLbhX59K(int i10, float f10) {
        AAnYcst aAnYcst;
        zDWsfFRp();
        int i11 = this.dUI84;
        if (i11 > 0) {
            AAnYcst[] aAnYcstArr = this.eLbhX59K;
            int i12 = i11 - 1;
            this.dUI84 = i12;
            aAnYcst = aAnYcstArr[i12];
        } else {
            aAnYcst = new AAnYcst();
        }
        int i13 = this.ivfTYNl;
        this.ivfTYNl = i13 + 1;
        aAnYcst.eszJ2B0a = i13;
        aAnYcst.aXYSYCVY = i10;
        aAnYcst.eLbhX59K = f10;
        this.aXYSYCVY.add(aAnYcst);
        this.osx7Pl0E += i10;
        while (true) {
            int i14 = this.osx7Pl0E;
            int i15 = this.eszJ2B0a;
            if (i14 <= i15) {
                return;
            }
            int i16 = i14 - i15;
            AAnYcst aAnYcst2 = (AAnYcst) this.aXYSYCVY.get(0);
            int i17 = aAnYcst2.aXYSYCVY;
            if (i17 <= i16) {
                this.osx7Pl0E -= i17;
                this.aXYSYCVY.remove(0);
                int i18 = this.dUI84;
                if (i18 < 5) {
                    AAnYcst[] aAnYcstArr2 = this.eLbhX59K;
                    this.dUI84 = i18 + 1;
                    aAnYcstArr2[i18] = aAnYcst2;
                }
            } else {
                aAnYcst2.aXYSYCVY = i17 - i16;
                this.osx7Pl0E -= i16;
            }
        }
    }

    public final void ivfTYNl() {
        if (this.zDWsfFRp != 0) {
            Collections.sort(this.aXYSYCVY, rjljd6i);
            this.zDWsfFRp = 0;
        }
    }

    public float osx7Pl0E(float f10) {
        ivfTYNl();
        float f11 = f10 * this.osx7Pl0E;
        int i10 = 0;
        for (int i11 = 0; i11 < this.aXYSYCVY.size(); i11++) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.get(i11);
            i10 += aAnYcst.aXYSYCVY;
            if (i10 >= f11) {
                return aAnYcst.eLbhX59K;
            }
        }
        if (this.aXYSYCVY.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.aXYSYCVY;
        return ((AAnYcst) arrayList.get(arrayList.size() - 1)).eLbhX59K;
    }

    public final void zDWsfFRp() {
        if (this.zDWsfFRp != 1) {
            Collections.sort(this.aXYSYCVY, oZ7qYn);
            this.zDWsfFRp = 1;
        }
    }
}
