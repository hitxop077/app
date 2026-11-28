package p202gi;

import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        public static final AAnYcst eszJ2B0a = new AAnYcst();
        public static final int aXYSYCVY = SFMiYa.visibility_off;
        public static final int eLbhX59K = Gyx10a.pb_listing_hide;
        public static final String zDWsfFRp = "HIDE";

        @Override // p202gi.LNd998w
        public int aXYSYCVY() {
            return aXYSYCVY;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        @Override // p202gi.LNd998w
        public int eszJ2B0a() {
            return eLbhX59K;
        }

        @Override // p202gi.LNd998w
        public String getName() {
            return zDWsfFRp;
        }

        public int hashCode() {
            return -787476917;
        }

        public String toString() {
            return "Hide";
        }
    }

    /* JADX INFO: renamed from: gi.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1381LNd998w implements LNd998w {
        public static final C1381LNd998w eszJ2B0a = new C1381LNd998w();
        public static final int aXYSYCVY = SFMiYa.visibility_on;
        public static final int eLbhX59K = Gyx10a.pb_unhide;
        public static final String zDWsfFRp = "UNHIDE";

        @Override // p202gi.LNd998w
        public int aXYSYCVY() {
            return aXYSYCVY;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C1381LNd998w);
        }

        @Override // p202gi.LNd998w
        public int eszJ2B0a() {
            return eLbhX59K;
        }

        @Override // p202gi.LNd998w
        public String getName() {
            return zDWsfFRp;
        }

        public int hashCode() {
            return -474150364;
        }

        public String toString() {
            return "Unhide";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements LNd998w {
        public static final MY3jR eszJ2B0a = new MY3jR();
        public static final int aXYSYCVY = SFMiYa.ic_add_tag;
        public static final int eLbhX59K = Gyx10a.pb_listing_edit_tag;
        public static final String zDWsfFRp = "EDIT_TAG";

        @Override // p202gi.LNd998w
        public int aXYSYCVY() {
            return aXYSYCVY;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        @Override // p202gi.LNd998w
        public int eszJ2B0a() {
            return eLbhX59K;
        }

        @Override // p202gi.LNd998w
        public String getName() {
            return zDWsfFRp;
        }

        public int hashCode() {
            return 880995207;
        }

        public String toString() {
            return "EditTag";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements LNd998w {
        public final int aXYSYCVY = SFMiYa.pb_pay_again;
        public final String eLbhX59K = "PAY_AGAIN";
        public final int eszJ2B0a;

        public RFQ3AA8(int i10) {
            this.eszJ2B0a = i10;
        }

        @Override // p202gi.LNd998w
        public int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && this.eszJ2B0a == ((RFQ3AA8) obj).eszJ2B0a;
        }

        @Override // p202gi.LNd998w
        public int eszJ2B0a() {
            int i10 = this.eszJ2B0a;
            if (i10 == p141ei.RFQ3AA8.DEBIT.getValue()) {
                return Gyx10a.pb_listing_pay_again;
            }
            if (i10 == p141ei.RFQ3AA8.CREDIT.getValue()) {
                return Gyx10a.pb_listing_pay;
            }
            return i10 == p141ei.RFQ3AA8.ALL_SELF.getValue() ? Gyx10a.pb_listing_pay_again_all_self : Gyx10a.pb_listing_pay_again_default;
        }

        @Override // p202gi.LNd998w
        public String getName() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return Integer.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "PayAgain(indicator=" + this.eszJ2B0a + ")";
        }
    }

    int aXYSYCVY();

    int eszJ2B0a();

    String getName();
}
