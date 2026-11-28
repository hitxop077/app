package vtiwnr1;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final Integer aXYSYCVY;
    public final Integer eLbhX59K;
    public final Integer eszJ2B0a;
    public final Integer zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Integer aXYSYCVY;
        public Integer eLbhX59K;
        public Integer eszJ2B0a;
        public Integer zDWsfFRp;

        public MY3jR aXYSYCVY(int i10) {
            this.eLbhX59K = Integer.valueOf(i10 | p497q7.SFMiYa.QR_KEY_BLACK);
            return this;
        }

        public MY3jR eLbhX59K(int i10) {
            this.zDWsfFRp = Integer.valueOf(i10);
            return this;
        }

        public AAnYcst eszJ2B0a() {
            return new AAnYcst(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        public MY3jR zDWsfFRp(int i10) {
            this.eszJ2B0a = Integer.valueOf(i10 | p497q7.SFMiYa.QR_KEY_BLACK);
            return this;
        }
    }

    public AAnYcst(Integer num, Integer num2, Integer num3, Integer num4) {
        this.eszJ2B0a = num;
        this.aXYSYCVY = num2;
        this.eLbhX59K = num3;
        this.zDWsfFRp = num4;
    }

    public static AAnYcst eszJ2B0a(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle(0);
        }
        return new AAnYcst((Integer) bundle.get("android.support.customtabs.extra.TOOLBAR_COLOR"), (Integer) bundle.get("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR"), (Integer) bundle.get("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR"), (Integer) bundle.get("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR"));
    }

    public Bundle aXYSYCVY() {
        Bundle bundle = new Bundle();
        Integer num = this.eszJ2B0a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.aXYSYCVY;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.eLbhX59K;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.zDWsfFRp;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }

    public AAnYcst eLbhX59K(AAnYcst aAnYcst) {
        Integer num = this.eszJ2B0a;
        if (num == null) {
            num = aAnYcst.eszJ2B0a;
        }
        Integer num2 = this.aXYSYCVY;
        if (num2 == null) {
            num2 = aAnYcst.aXYSYCVY;
        }
        Integer num3 = this.eLbhX59K;
        if (num3 == null) {
            num3 = aAnYcst.eLbhX59K;
        }
        Integer num4 = this.zDWsfFRp;
        if (num4 == null) {
            num4 = aAnYcst.zDWsfFRp;
        }
        return new AAnYcst(num, num2, num3, num4);
    }
}
