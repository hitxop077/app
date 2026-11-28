package p658vi;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends N1vNRFSd {
        public final RFQ3AA8 aXYSYCVY;
        public final Map eLbhX59K;
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(List data, RFQ3AA8 rfq3aa8, Map map) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = map;
        }

        public final List aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final RFQ3AA8 eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final Map eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
            Map map = this.eLbhX59K;
            return iHashCode2 + (map != null ? map.hashCode() : 0);
        }

        public String toString() {
            return "Success(data=" + this.eszJ2B0a + ", topWidget=" + this.aXYSYCVY + ", bottomSheetMap=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends N1vNRFSd {
        public final LNd998w eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LNd998w error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.eszJ2B0a = error;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final LNd998w eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Error(error=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ N1vNRFSd(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public N1vNRFSd() {
    }
}
