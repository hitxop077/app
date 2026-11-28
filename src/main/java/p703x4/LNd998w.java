package p703x4;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface LNd998w extends B3.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return 1606499595;
        }

        public String toString() {
            return "ShowAutoContactPermission";
        }
    }

    /* JADX INFO: renamed from: x4.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2330LNd998w implements LNd998w {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final boolean eszJ2B0a;
        public final long ivfTYNl;
        public final long zDWsfFRp;

        public C2330LNd998w(boolean z10, boolean z11, boolean z12, long j10, long j11) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
            this.eLbhX59K = z12;
            this.zDWsfFRp = j10;
            this.ivfTYNl = j11;
        }

        public final long aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2330LNd998w)) {
                return false;
            }
            C2330LNd998w c2330LNd998w = (C2330LNd998w) obj;
            return this.eszJ2B0a == c2330LNd998w.eszJ2B0a && this.aXYSYCVY == c2330LNd998w.aXYSYCVY && this.eLbhX59K == c2330LNd998w.eLbhX59K && this.zDWsfFRp == c2330LNd998w.zDWsfFRp && this.ivfTYNl == c2330LNd998w.ivfTYNl;
        }

        public final long eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Long.hashCode(this.ivfTYNl);
        }

        public final boolean ivfTYNl() {
            return this.eLbhX59K;
        }

        public String toString() {
            return "ShowReminderIcon(showReminder=" + this.eszJ2B0a + ", showAnim=" + this.aXYSYCVY + ", showTooltip=" + this.eLbhX59K + ", showAfterMillis=" + this.zDWsfFRp + ", autoDismissMills=" + this.ivfTYNl + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements LNd998w {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        public int hashCode() {
            return -400993092;
        }

        public String toString() {
            return "CheckIsReadContactBlocked";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements LNd998w {
        public final List eszJ2B0a;

        public N1vNRFSd(List suggestedFavouritesList) {
            Intrinsics.checkNotNullParameter(suggestedFavouritesList, "suggestedFavouritesList");
            this.eszJ2B0a = suggestedFavouritesList;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ShowSuggestedFavouritesPopup(suggestedFavouritesList=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements LNd998w {
        public final int aXYSYCVY;
        public final String eszJ2B0a;

        public RFQ3AA8(String customType, int i10) {
            Intrinsics.checkNotNullParameter(customType, "customType");
            this.eszJ2B0a = customType;
            this.aXYSYCVY = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "ShowFavError(customType=" + this.eszJ2B0a + ", maxCount=" + this.aXYSYCVY + ")";
        }
    }
}
