package kotlinx.coroutines.channels;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI {
    public static final AAnYcst aXYSYCVY = new AAnYcst(null);
    public static final RFQ3AA8 eLbhX59K = new RFQ3AA8();
    public final Object eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object aXYSYCVY() {
            return Lx1jI.eLbhX59K(Lx1jI.eLbhX59K);
        }

        public final Object eLbhX59K(Object obj) {
            return Lx1jI.eLbhX59K(obj);
        }

        public final Object eszJ2B0a(Throwable th2) {
            return Lx1jI.eLbhX59K(new MY3jR(th2));
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        public final Throwable eszJ2B0a;

        public MY3jR(Throwable th2) {
            this.eszJ2B0a = th2;
        }

        public boolean equals(Object obj) {
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            Throwable th2 = this.eszJ2B0a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @Override // kotlinx.coroutines.channels.Lx1jI.RFQ3AA8
        public String toString() {
            return "Closed(" + this.eszJ2B0a + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public String toString() {
            return "Failed";
        }
    }

    public /* synthetic */ Lx1jI(Object obj) {
        this.eszJ2B0a = obj;
    }

    public static final /* synthetic */ Lx1jI aXYSYCVY(Object obj) {
        return new Lx1jI(obj);
    }

    public static int dUI84(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final Throwable ivfTYNl(Object obj) {
        MY3jR mY3jR = obj instanceof MY3jR ? (MY3jR) obj : null;
        if (mY3jR != null) {
            return mY3jR.eszJ2B0a;
        }
        return null;
    }

    public static final boolean oZ7qYn(Object obj) {
        return obj instanceof MY3jR;
    }

    public static final Object osx7Pl0E(Object obj) {
        if (obj instanceof RFQ3AA8) {
            return null;
        }
        return obj;
    }

    public static final boolean rjljd6i(Object obj) {
        return !(obj instanceof RFQ3AA8);
    }

    public static boolean zDWsfFRp(Object obj, Object obj2) {
        return (obj2 instanceof Lx1jI) && Intrinsics.areEqual(obj, ((Lx1jI) obj2).qLLw0g());
    }

    public static String zPJpxWz(Object obj) {
        if (obj instanceof MY3jR) {
            return ((MY3jR) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return zDWsfFRp(this.eszJ2B0a, obj);
    }

    public int hashCode() {
        return dUI84(this.eszJ2B0a);
    }

    public final /* synthetic */ Object qLLw0g() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return zPJpxWz(this.eszJ2B0a);
    }

    public static Object eLbhX59K(Object obj) {
        return obj;
    }
}
