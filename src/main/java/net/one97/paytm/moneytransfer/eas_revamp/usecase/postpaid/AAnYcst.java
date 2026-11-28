package net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p230hf.PostpaidTransactionEligibilityResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1670AAnYcst extends AAnYcst {
        public static final C1670AAnYcst eszJ2B0a = new C1670AAnYcst();

        public C1670AAnYcst() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C1670AAnYcst);
        }

        public int hashCode() {
            return 98009577;
        }

        public String toString() {
            return "Skipped";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AAnYcst {
        public static final LNd998w eszJ2B0a = new LNd998w();

        public LNd998w() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof LNd998w);
        }

        public int hashCode() {
            return 931620890;
        }

        public String toString() {
            return "Timeout";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public MY3jR() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MY3jR);
        }

        public int hashCode() {
            return 505825025;
        }

        public String toString() {
            return "Error";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public final String aXYSYCVY;
        public final PostpaidTransactionEligibilityResponse eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(PostpaidTransactionEligibilityResponse response, String rawResponse) {
            super(null);
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
            this.eszJ2B0a = response;
            this.aXYSYCVY = rawResponse;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY);
        }

        public final PostpaidTransactionEligibilityResponse eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Success(response=" + this.eszJ2B0a + ", rawResponse=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
