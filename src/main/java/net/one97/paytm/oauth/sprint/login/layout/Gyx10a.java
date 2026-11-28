package net.one97.paytm.oauth.sprint.login.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Gyx10a {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String reason) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Invalid(reason=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Gyx10a {
        public final int eszJ2B0a;

        public MY3jR(int i10) {
            super(null);
            this.eszJ2B0a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && this.eszJ2B0a == ((MY3jR) obj).eszJ2B0a;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Integer.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "Accepted(version=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Gyx10a {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public RFQ3AA8(int i10, int i11) {
            super(null);
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return this.eszJ2B0a == rfq3aa8.eszJ2B0a && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "TooNew(version=" + this.eszJ2B0a + ", supported=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ Gyx10a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public Gyx10a() {
    }
}
