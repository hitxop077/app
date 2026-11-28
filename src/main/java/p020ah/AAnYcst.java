package p020ah;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: ah.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0273AAnYcst implements AAnYcst {
        public final String eszJ2B0a;

        public C0273AAnYcst(String year) {
            Intrinsics.checkNotNullParameter(year, "year");
            this.eszJ2B0a = year;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0273AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C0273AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Year(year=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final long ivfTYNl;
        public final boolean osx7Pl0E;
        public final long zDWsfFRp;

        public MY3jR(String month, String monthNumber, String year, long j10, long j11, boolean z10) {
            Intrinsics.checkNotNullParameter(month, "month");
            Intrinsics.checkNotNullParameter(monthNumber, "monthNumber");
            Intrinsics.checkNotNullParameter(year, "year");
            this.eszJ2B0a = month;
            this.aXYSYCVY = monthNumber;
            this.eLbhX59K = year;
            this.zDWsfFRp = j10;
            this.ivfTYNl = j11;
            this.osx7Pl0E = z10;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final long eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && this.zDWsfFRp == mY3jR.zDWsfFRp && this.ivfTYNl == mY3jR.ivfTYNl && this.osx7Pl0E == mY3jR.osx7Pl0E;
        }

        public final boolean eszJ2B0a() {
            return this.osx7Pl0E;
        }

        public int hashCode() {
            return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Long.hashCode(this.ivfTYNl)) * 31) + Boolean.hashCode(this.osx7Pl0E);
        }

        public final long ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final String osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "Month(month=" + this.eszJ2B0a + ", monthNumber=" + this.aXYSYCVY + ", year=" + this.eLbhX59K + ", monthStartTime=" + this.zDWsfFRp + ", monthEndTime=" + this.ivfTYNl + ", inAllowedRange=" + this.osx7Pl0E + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }
}
