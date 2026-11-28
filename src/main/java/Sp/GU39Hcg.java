package Sp;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GU39Hcg {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String responseBody, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(responseBody, "responseBody");
            this.eszJ2B0a = responseBody;
            this.aXYSYCVY = str;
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
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Success(responseBody=" + this.eszJ2B0a + ", uniqueRequestId=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends GU39Hcg {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final int eszJ2B0a;

        public MY3jR(int i10, String str, String str2) {
            super(null);
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Error(statusCode=" + this.eszJ2B0a + ", errorBody=" + this.aXYSYCVY + ", uniqueRequestId=" + this.eLbhX59K + ')';
        }
    }

    public /* synthetic */ GU39Hcg(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public GU39Hcg() {
    }
}
