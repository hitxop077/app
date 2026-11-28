package com.paytm.utility.imagelib.compose.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RFQ3AA8 {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        public final Throwable eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Throwable error) {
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

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: renamed from: com.paytm.utility.imagelib.compose.core.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1243RFQ3AA8 extends RFQ3AA8 {
        public final com.paytm.utility.imagelib.compose.core.MY3jR eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1243RFQ3AA8(com.paytm.utility.imagelib.compose.core.MY3jR source) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = source;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1243RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((C1243RFQ3AA8) obj).eszJ2B0a);
        }

        public final com.paytm.utility.imagelib.compose.core.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Success(source=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public RFQ3AA8() {
    }
}
