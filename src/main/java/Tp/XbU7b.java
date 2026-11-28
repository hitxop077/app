package Tp;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b {
    public final Rp.MY3jR aXYSYCVY;
    public final Tp.MY3jR eLbhX59K;
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Tp.MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();

        @Override // Tp.MY3jR
        public Integer aXYSYCVY(String str) {
            return Tp.MY3jR.C0193MY3jR.aXYSYCVY(this, str);
        }

        @Override // Tp.MY3jR
        public String eLbhX59K(String key, String buildType) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(buildType, "buildType");
            return null;
        }

        @Override // Tp.MY3jR
        public String eszJ2B0a(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }

        @Override // Tp.MY3jR
        public Boolean zDWsfFRp(String str) {
            return Tp.MY3jR.C0193MY3jR.eszJ2B0a(this, str);
        }
    }

    public XbU7b(AAnYcst source, Rp.MY3jR config, Tp.MY3jR apiUrlDefaultsProvider) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(apiUrlDefaultsProvider, "apiUrlDefaultsProvider");
        this.eszJ2B0a = source;
        this.aXYSYCVY = config;
        this.eLbhX59K = apiUrlDefaultsProvider;
    }

    public final int aXYSYCVY(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.aXYSYCVY.zDWsfFRp() && this.aXYSYCVY.eLbhX59K()) {
            Integer numAXYSYCVY = this.eLbhX59K.aXYSYCVY(key);
            if (numAXYSYCVY != null) {
                return numAXYSYCVY.intValue();
            }
        } else {
            if (!this.aXYSYCVY.zDWsfFRp()) {
                return this.eszJ2B0a.getInt(key, i10);
            }
            Integer numAXYSYCVY2 = this.eLbhX59K.aXYSYCVY(key);
            if (numAXYSYCVY2 != null) {
                return numAXYSYCVY2.intValue();
            }
        }
        return i10;
    }

    public final String eLbhX59K(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.aXYSYCVY.zDWsfFRp() && this.aXYSYCVY.eLbhX59K()) {
            return this.eLbhX59K.eszJ2B0a(key);
        }
        if (this.aXYSYCVY.zDWsfFRp()) {
            return this.eLbhX59K.eLbhX59K(key, this.aXYSYCVY.eszJ2B0a());
        }
        String string = this.eszJ2B0a.getString(key);
        if (string == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final boolean eszJ2B0a(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.aXYSYCVY.zDWsfFRp() && this.aXYSYCVY.eLbhX59K()) {
            Boolean boolZDWsfFRp = this.eLbhX59K.zDWsfFRp(key);
            if (boolZDWsfFRp != null) {
                return boolZDWsfFRp.booleanValue();
            }
        } else {
            if (!this.aXYSYCVY.zDWsfFRp()) {
                return this.eszJ2B0a.getBoolean(key, z10);
            }
            Boolean boolZDWsfFRp2 = this.eLbhX59K.zDWsfFRp(key);
            if (boolZDWsfFRp2 != null) {
                return boolZDWsfFRp2.booleanValue();
            }
        }
        return z10;
    }

    public /* synthetic */ XbU7b(AAnYcst aAnYcst, Rp.MY3jR mY3jR, Tp.MY3jR mY3jR2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, mY3jR, (i10 & 4) != 0 ? MY3jR.eszJ2B0a : mY3jR2);
    }
}
