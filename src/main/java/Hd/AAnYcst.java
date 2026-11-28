package Hd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: Hd.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0072AAnYcst extends AAnYcst {
        public final String aXYSYCVY;
        public final RFQ3AA8 eszJ2B0a;

        public /* synthetic */ C0072AAnYcst(RFQ3AA8 rfq3aa8, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(rfq3aa8, (i10 & 2) != 0 ? null : str);
        }

        public final RFQ3AA8 aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0072AAnYcst)) {
                return false;
            }
            C0072AAnYcst c0072AAnYcst = (C0072AAnYcst) obj;
            return this.eszJ2B0a == c0072AAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, c0072AAnYcst.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Rejected(reason=" + this.eszJ2B0a + ", diagnosticHost=" + this.aXYSYCVY + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0072AAnYcst(RFQ3AA8 reason, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.eszJ2B0a = reason;
            this.aXYSYCVY = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public final Hd.MY3jR eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Hd.MY3jR url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.eszJ2B0a = url;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final Hd.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Parsed(url=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
