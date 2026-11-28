package twssb0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final ZKBAd aXYSYCVY;

        public AAnYcst(int i10, ZKBAd zKBAd) {
            super(i10);
            this.aXYSYCVY = zKBAd;
        }
    }

    /* JADX INFO: renamed from: twssb0.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2272MY3jR extends MY3jR {
        public final long aXYSYCVY;
        public final List eLbhX59K;
        public final List zDWsfFRp;

        public C2272MY3jR(int i10, long j10) {
            super(i10);
            this.aXYSYCVY = j10;
            this.eLbhX59K = new ArrayList();
            this.zDWsfFRp = new ArrayList();
        }

        public AAnYcst dUI84(int i10) {
            int size = this.eLbhX59K.size();
            for (int i11 = 0; i11 < size; i11++) {
                AAnYcst aAnYcst = (AAnYcst) this.eLbhX59K.get(i11);
                if (aAnYcst.eszJ2B0a == i10) {
                    return aAnYcst;
                }
            }
            return null;
        }

        public void ivfTYNl(AAnYcst aAnYcst) {
            this.eLbhX59K.add(aAnYcst);
        }

        public C2272MY3jR osx7Pl0E(int i10) {
            int size = this.zDWsfFRp.size();
            for (int i11 = 0; i11 < size; i11++) {
                C2272MY3jR c2272MY3jR = (C2272MY3jR) this.zDWsfFRp.get(i11);
                if (c2272MY3jR.eszJ2B0a == i10) {
                    return c2272MY3jR;
                }
            }
            return null;
        }

        @Override // twssb0.MY3jR
        public String toString() {
            String strEszJ2B0a = MY3jR.eszJ2B0a(this.eszJ2B0a);
            String string = Arrays.toString(this.eLbhX59K.toArray());
            String string2 = Arrays.toString(this.zDWsfFRp.toArray());
            StringBuilder sb2 = new StringBuilder(String.valueOf(strEszJ2B0a).length() + 22 + String.valueOf(string).length() + String.valueOf(string2).length());
            sb2.append(strEszJ2B0a);
            sb2.append(" leaves: ");
            sb2.append(string);
            sb2.append(" containers: ");
            sb2.append(string2);
            return sb2.toString();
        }

        public void zDWsfFRp(C2272MY3jR c2272MY3jR) {
            this.zDWsfFRp.add(c2272MY3jR);
        }
    }

    public MY3jR(int i10) {
        this.eszJ2B0a = i10;
    }

    public static int aXYSYCVY(int i10) {
        return i10 & 16777215;
    }

    public static int eLbhX59K(int i10) {
        return (i10 >> 24) & 255;
    }

    public static String eszJ2B0a(int i10) {
        StringBuilder sb2 = new StringBuilder(4);
        sb2.append((char) ((i10 >> 24) & 255));
        sb2.append((char) ((i10 >> 16) & 255));
        sb2.append((char) ((i10 >> 8) & 255));
        sb2.append((char) (i10 & 255));
        return sb2.toString();
    }

    public String toString() {
        return eszJ2B0a(this.eszJ2B0a);
    }
}
