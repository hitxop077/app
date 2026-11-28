package ui8rywy;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum W7Cnq5 {
    NONE(false),
    FACEBOOK_APPLICATION_WEB(true),
    FACEBOOK_APPLICATION_NATIVE(true),
    FACEBOOK_APPLICATION_SERVICE(true),
    WEB_VIEW(true),
    CHROME_CUSTOM_TAB(true),
    TEST_USER(true),
    CLIENT_TOKEN(true),
    DEVICE_AUTH(true),
    INSTAGRAM_APPLICATION_WEB(true),
    INSTAGRAM_CUSTOM_CHROME_TAB(true),
    INSTAGRAM_WEB_VIEW(true);

    private final boolean canExtendToken;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.valuesCustom().length];
            iArr[W7Cnq5.INSTAGRAM_APPLICATION_WEB.ordinal()] = 1;
            iArr[W7Cnq5.INSTAGRAM_CUSTOM_CHROME_TAB.ordinal()] = 2;
            iArr[W7Cnq5.INSTAGRAM_WEB_VIEW.ordinal()] = 3;
            eszJ2B0a = iArr;
        }
    }

    W7Cnq5(boolean z10) {
        this.canExtendToken = z10;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static W7Cnq5[] valuesCustom() {
        W7Cnq5[] w7Cnq5ArrValuesCustom = values();
        return (W7Cnq5[]) Arrays.copyOf(w7Cnq5ArrValuesCustom, w7Cnq5ArrValuesCustom.length);
    }

    public final boolean canExtendToken() {
        return this.canExtendToken;
    }

    public final boolean fromInstagram() {
        int i10 = MY3jR.eszJ2B0a[ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }
}
