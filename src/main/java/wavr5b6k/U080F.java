package wavr5b6k;

import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class U080F {
    public static final SFMiYa eLbhX59K;
    public static final SFMiYa ivfTYNl;
    public static final SFMiYa osx7Pl0E;
    public static final SFMiYa zDWsfFRp;
    public static final SFMiYa eszJ2B0a = new N1vNRFSd(null, false);
    public static final SFMiYa aXYSYCVY = new N1vNRFSd(null, true);

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RFQ3AA8 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        @Override // wavr5b6k.U080F.RFQ3AA8
        public int eszJ2B0a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iAXYSYCVY = 2;
            while (i10 < i12 && iAXYSYCVY == 2) {
                iAXYSYCVY = U080F.aXYSYCVY(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iAXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class LNd998w implements SFMiYa {
        public final RFQ3AA8 eszJ2B0a;

        public LNd998w(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        public abstract boolean aXYSYCVY();

        public final boolean eLbhX59K(CharSequence charSequence, int i10, int i11) {
            int iEszJ2B0a = this.eszJ2B0a.eszJ2B0a(charSequence, i10, i11);
            if (iEszJ2B0a == 0) {
                return true;
            }
            if (iEszJ2B0a != 1) {
                return aXYSYCVY();
            }
            return false;
        }

        @Override // wavr5b6k.SFMiYa
        public boolean eszJ2B0a(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.eszJ2B0a == null ? aXYSYCVY() : eLbhX59K(charSequence, i10, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RFQ3AA8 {
        public static final MY3jR aXYSYCVY = new MY3jR(true);
        public final boolean eszJ2B0a;

        public MY3jR(boolean z10) {
            this.eszJ2B0a = z10;
        }

        @Override // wavr5b6k.U080F.RFQ3AA8
        public int eszJ2B0a(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iEszJ2B0a = U080F.eszJ2B0a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iEszJ2B0a != 0) {
                    if (iEszJ2B0a != 1) {
                        continue;
                    } else if (!this.eszJ2B0a) {
                        return 1;
                    }
                    i10++;
                    z10 = z10;
                } else if (this.eszJ2B0a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.eszJ2B0a ? 1 : 0;
            }
            return 2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends LNd998w {
        public final boolean aXYSYCVY;

        public N1vNRFSd(RFQ3AA8 rfq3aa8, boolean z10) {
            super(rfq3aa8);
            this.aXYSYCVY = z10;
        }

        @Override // wavr5b6k.U080F.LNd998w
        public boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        int eszJ2B0a(CharSequence charSequence, int i10, int i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b extends LNd998w {
        public static final XbU7b aXYSYCVY = new XbU7b();

        public XbU7b() {
            super(null);
        }

        @Override // wavr5b6k.U080F.LNd998w
        public boolean aXYSYCVY() {
            return VI3TfJlk.eszJ2B0a(Locale.getDefault()) == 1;
        }
    }

    static {
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        eLbhX59K = new N1vNRFSd(aAnYcst, false);
        zDWsfFRp = new N1vNRFSd(aAnYcst, true);
        ivfTYNl = new N1vNRFSd(MY3jR.aXYSYCVY, false);
        osx7Pl0E = XbU7b.aXYSYCVY;
    }

    public static int aXYSYCVY(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }

    public static int eszJ2B0a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }
}
