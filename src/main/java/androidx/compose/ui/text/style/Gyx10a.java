package androidx.compose.ui.text.style;

import fxz8mb.Jg4Z0Io9;
import fxz8mb.XR9Xco;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Gyx10a {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final Gyx10a zDWsfFRp = new Gyx10a(0, 0, 3, null);
    public final long aXYSYCVY;
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gyx10a eszJ2B0a() {
            return Gyx10a.zDWsfFRp;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ Gyx10a(long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11);
    }

    public final long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final long eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Gyx10a)) {
            return false;
        }
        Gyx10a gyx10a = (Gyx10a) obj;
        return Jg4Z0Io9.ivfTYNl(this.eszJ2B0a, gyx10a.eszJ2B0a) && Jg4Z0Io9.ivfTYNl(this.aXYSYCVY, gyx10a.aXYSYCVY);
    }

    public int hashCode() {
        return (Jg4Z0Io9.rjljd6i(this.eszJ2B0a) * 31) + Jg4Z0Io9.rjljd6i(this.aXYSYCVY);
    }

    public String toString() {
        return "TextIndent(firstLine=" + ((Object) Jg4Z0Io9.zPJpxWz(this.eszJ2B0a)) + ", restLine=" + ((Object) Jg4Z0Io9.zPJpxWz(this.aXYSYCVY)) + ')';
    }

    public Gyx10a(long j10, long j11) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
    }

    public /* synthetic */ Gyx10a(long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? XR9Xco.rjljd6i(0) : j10, (i10 & 2) != 0 ? XR9Xco.rjljd6i(0) : j11, null);
    }
}
