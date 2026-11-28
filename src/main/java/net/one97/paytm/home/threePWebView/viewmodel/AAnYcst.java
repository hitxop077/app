package net.one97.paytm.home.threePWebView.viewmodel;

import Id.DealResponse;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: net.one97.paytm.home.threePWebView.viewmodel.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1633AAnYcst extends AAnYcst {
        public static final C1633AAnYcst eszJ2B0a = new C1633AAnYcst();

        public C1633AAnYcst() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C1633AAnYcst);
        }

        public int hashCode() {
            return 2045671731;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Error(message=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public final DealResponse eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(DealResponse data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final DealResponse eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Success(data=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
