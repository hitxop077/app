package net.one97.paytm.passbook.uthlisting.data.repo;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final Integer eszJ2B0a;

        public AAnYcst(Integer num, String str, String str2) {
            this.eszJ2B0a = num;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        public final String aXYSYCVY() {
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

        public final Integer eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            Integer num = this.eszJ2B0a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "ServerError(httpCode=" + this.eszJ2B0a + ", responseCode=" + this.aXYSYCVY + ", message=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements LNd998w {
        public final N1vNRFSd eszJ2B0a;

        public MY3jR(N1vNRFSd error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.eszJ2B0a = error;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && this.eszJ2B0a == ((MY3jR) obj).eszJ2B0a;
        }

        public final N1vNRFSd eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "LocalError(error=" + this.eszJ2B0a + ")";
        }
    }
}
