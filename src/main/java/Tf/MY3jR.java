package Tf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, String cinemaID) {
            super(null);
            Intrinsics.checkNotNullParameter(cinemaID, "cinemaID");
            this.eszJ2B0a = str;
            this.aXYSYCVY = cinemaID;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "CinemaDetail(city=" + this.eszJ2B0a + ", cinemaID=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends MY3jR {
        public final String eszJ2B0a;

        public GU39Hcg(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GU39Hcg) && Intrinsics.areEqual(this.eszJ2B0a, ((GU39Hcg) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "MoviesHome(city=" + this.eszJ2B0a + ")";
        }

        public /* synthetic */ GU39Hcg(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends MY3jR {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String orderID) {
            super(null);
            Intrinsics.checkNotNullParameter(orderID, "orderID");
            this.eszJ2B0a = orderID;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof HicDZW) && Intrinsics.areEqual(this.eszJ2B0a, ((HicDZW) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "OrderSummary(orderID=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public JQAVH(String str, String str2) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof JQAVH)) {
                return false;
            }
            JQAVH jqavh = (JQAVH) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, jqavh.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, jqavh.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.aXYSYCVY;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "UpcomingMoviesList(city=" + this.eszJ2B0a + ", filterParam=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends MY3jR {
        public final String eszJ2B0a;

        public LNd998w(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof LNd998w) && Intrinsics.areEqual(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "Imax(city=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: Tf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0191MY3jR extends MY3jR {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0191MY3jR(String celebrityId) {
            super(null);
            Intrinsics.checkNotNullParameter(celebrityId, "celebrityId");
            this.eszJ2B0a = celebrityId;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0191MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((C0191MY3jR) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ActorDetail(celebrityId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends MY3jR {
        public final String eszJ2B0a;

        public N1vNRFSd(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "LowPriceMoviesHome(city=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends MY3jR {
        public final String eszJ2B0a;

        public RFQ3AA8(String str) {
            super(null);
            this.eszJ2B0a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "CinemaHallList(city=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends MY3jR {
        public final String aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String formatId, String str, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(formatId, "formatId");
            this.eszJ2B0a = formatId;
            this.aXYSYCVY = str;
            this.eLbhX59K = i10;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof W7Cnq5)) {
                return false;
            }
            W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && this.eLbhX59K == w7Cnq5.eLbhX59K;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "MDPWithFormatID(formatId=" + this.eszJ2B0a + ", city=" + this.aXYSYCVY + ", tab=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends MY3jR {
        public final String aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String contentId, String str, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(contentId, "contentId");
            this.eszJ2B0a = contentId;
            this.aXYSYCVY = str;
            this.eLbhX59K = i10;
        }

        public final int aXYSYCVY() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof XbU7b)) {
                return false;
            }
            XbU7b xbU7b = (XbU7b) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, xbU7b.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, xbU7b.aXYSYCVY) && this.eLbhX59K == xbU7b.eLbhX59K;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.eLbhX59K);
        }

        public String toString() {
            return "MDPWithContentID(contentId=" + this.eszJ2B0a + ", city=" + this.aXYSYCVY + ", tab=" + this.eLbhX59K + ")";
        }
    }

    public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public MY3jR() {
    }
}
