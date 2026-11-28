package gvghbx0k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum GU39Hcg {
    NORMAL,
    MULTIPLY,
    SCREEN,
    OVERLAY,
    DARKEN,
    LIGHTEN,
    COLOR_DODGE,
    COLOR_BURN,
    HARD_LIGHT,
    SOFT_LIGHT,
    DIFFERENCE,
    EXCLUSION,
    HUE,
    SATURATION,
    COLOR,
    LUMINOSITY,
    ADD,
    HARD_MIX;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GU39Hcg.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[GU39Hcg.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[GU39Hcg.MULTIPLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[GU39Hcg.SCREEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[GU39Hcg.OVERLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[GU39Hcg.DARKEN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[GU39Hcg.LIGHTEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[GU39Hcg.ADD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[GU39Hcg.COLOR_DODGE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[GU39Hcg.COLOR_BURN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[GU39Hcg.HARD_LIGHT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[GU39Hcg.SOFT_LIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[GU39Hcg.DIFFERENCE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                eszJ2B0a[GU39Hcg.EXCLUSION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                eszJ2B0a[GU39Hcg.HUE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                eszJ2B0a[GU39Hcg.SATURATION.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                eszJ2B0a[GU39Hcg.COLOR.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                eszJ2B0a[GU39Hcg.LUMINOSITY.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                eszJ2B0a[GU39Hcg.HARD_MIX.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    public xg1i86h.AAnYcst toNativeBlendMode() {
        switch (MY3jR.eszJ2B0a[ordinal()]) {
            case 2:
                return xg1i86h.AAnYcst.MODULATE;
            case 3:
                return xg1i86h.AAnYcst.SCREEN;
            case 4:
                return xg1i86h.AAnYcst.OVERLAY;
            case 5:
                return xg1i86h.AAnYcst.DARKEN;
            case 6:
                return xg1i86h.AAnYcst.LIGHTEN;
            case 7:
                return xg1i86h.AAnYcst.PLUS;
            default:
                return null;
        }
    }
}
