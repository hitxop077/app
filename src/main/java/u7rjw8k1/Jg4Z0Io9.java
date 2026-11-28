package u7rjw8k1;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 {
    public final boolean aXYSYCVY;
    public final boolean eLbhX59K;
    public final ROakya eszJ2B0a;
    public final Object ivfTYNl;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public boolean aXYSYCVY;
        public Object eLbhX59K;
        public ROakya eszJ2B0a;
        public boolean ivfTYNl;
        public boolean zDWsfFRp;

        public final MY3jR aXYSYCVY(Object obj) {
            this.eLbhX59K = obj;
            this.zDWsfFRp = true;
            return this;
        }

        public final MY3jR eLbhX59K(boolean z10) {
            this.aXYSYCVY = z10;
            return this;
        }

        public final Jg4Z0Io9 eszJ2B0a() {
            ROakya rOakyaELbhX59K = this.eszJ2B0a;
            if (rOakyaELbhX59K == null) {
                rOakyaELbhX59K = ROakya.eLbhX59K.eLbhX59K(this.eLbhX59K);
                Intrinsics.checkNotNull(rOakyaELbhX59K, "null cannot be cast to non-null type androidx.navigation.NavType<kotlin.Any?>");
            }
            return new Jg4Z0Io9(rOakyaELbhX59K, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl);
        }

        public final MY3jR zDWsfFRp(ROakya type) {
            Intrinsics.checkNotNullParameter(type, "type");
            this.eszJ2B0a = type;
            return this;
        }
    }

    public Jg4Z0Io9(ROakya type, boolean z10, Object obj, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!type.eLbhX59K() && z10) {
            throw new IllegalArgumentException((type.aXYSYCVY() + " does not allow nullable values").toString());
        }
        if (!z10 && z11 && obj == null) {
            throw new IllegalArgumentException(("Argument with type " + type.aXYSYCVY() + " has null value but is not nullable.").toString());
        }
        this.eszJ2B0a = type;
        this.aXYSYCVY = z10;
        this.ivfTYNl = obj;
        this.eLbhX59K = z11 || z12;
        this.zDWsfFRp = z12;
    }

    public final boolean aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Jg4Z0Io9.class == obj.getClass()) {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) obj;
            if (this.aXYSYCVY != jg4Z0Io9.aXYSYCVY || this.eLbhX59K != jg4Z0Io9.eLbhX59K || !Intrinsics.areEqual(this.eszJ2B0a, jg4Z0Io9.eszJ2B0a)) {
                return false;
            }
            Object obj2 = this.ivfTYNl;
            if (obj2 != null) {
                return Intrinsics.areEqual(obj2, jg4Z0Io9.ivfTYNl);
            }
            if (jg4Z0Io9.ivfTYNl == null) {
                return true;
            }
        }
        return false;
    }

    public final ROakya eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + (this.aXYSYCVY ? 1 : 0)) * 31) + (this.eLbhX59K ? 1 : 0)) * 31;
        Object obj = this.ivfTYNl;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final void ivfTYNl(String name, Bundle bundle) {
        Object obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!this.eLbhX59K || (obj = this.ivfTYNl) == null) {
            return;
        }
        this.eszJ2B0a.oZ7qYn(bundle, name, obj);
    }

    public final boolean osx7Pl0E(String name, Bundle bundle) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!this.aXYSYCVY) {
            Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
            if (sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, name) && sw8h7mi.RFQ3AA8.sMxPLer(bundleEszJ2B0a, name)) {
                return false;
            }
        }
        try {
            this.eszJ2B0a.eszJ2B0a(bundle, name);
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Reflection.getOrCreateKotlinClass(Jg4Z0Io9.class).getSimpleName());
        sb2.append(" Type: " + this.eszJ2B0a);
        sb2.append(" Nullable: " + this.aXYSYCVY);
        if (this.eLbhX59K) {
            sb2.append(" DefaultValue: " + this.ivfTYNl);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
