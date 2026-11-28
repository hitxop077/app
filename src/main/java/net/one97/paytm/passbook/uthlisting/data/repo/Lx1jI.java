package net.one97.paytm.passbook.uthlisting.data.repo;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface Lx1jI {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Lx1jI {
        public final boolean aXYSYCVY;
        public final List eLbhX59K;
        public final List eszJ2B0a;
        public final List zDWsfFRp;

        public AAnYcst(List txns, boolean z10, List newIds, List statusDiffs) {
            Intrinsics.checkNotNullParameter(txns, "txns");
            Intrinsics.checkNotNullParameter(newIds, "newIds");
            Intrinsics.checkNotNullParameter(statusDiffs, "statusDiffs");
            this.eszJ2B0a = txns;
            this.aXYSYCVY = z10;
            this.eLbhX59K = newIds;
            this.zDWsfFRp = statusDiffs;
        }

        public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, List list, boolean z10, List list2, List list3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = aAnYcst.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                z10 = aAnYcst.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                list2 = aAnYcst.eLbhX59K;
            }
            if ((i10 & 8) != 0) {
                list3 = aAnYcst.zDWsfFRp;
            }
            return aAnYcst.eszJ2B0a(list, z10, list2, list3);
        }

        public final List eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
        }

        public final AAnYcst eszJ2B0a(List txns, boolean z10, List newIds, List statusDiffs) {
            Intrinsics.checkNotNullParameter(txns, "txns");
            Intrinsics.checkNotNullParameter(newIds, "newIds");
            Intrinsics.checkNotNullParameter(statusDiffs, "statusDiffs");
            return new AAnYcst(txns, z10, newIds, statusDiffs);
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public final List ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final boolean osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "Success(txns=" + this.eszJ2B0a + ", isDataCleared=" + this.aXYSYCVY + ", newIds=" + this.eLbhX59K + ", statusDiffs=" + this.zDWsfFRp + ")";
        }

        public final List zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Lx1jI {
        public final LNd998w eszJ2B0a;

        public MY3jR(LNd998w error) {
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
}
