package com.paytm.android.emqx.provider;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: com.paytm.android.emqx.provider.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1073AAnYcst extends AAnYcst {
        public final p702x3.RFQ3AA8 eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1073AAnYcst(p702x3.RFQ3AA8 message) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.eszJ2B0a = message;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1073AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C1073AAnYcst) obj).eszJ2B0a);
        }

        public final p702x3.RFQ3AA8 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "MessageReceived(message=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public final String aXYSYCVY;
        public final boolean eszJ2B0a;

        public MY3jR(boolean z10, String str) {
            super(null);
            this.eszJ2B0a = z10;
            this.aXYSYCVY = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ConnectionComplete(reconnect=" + this.eszJ2B0a + ", serverURI=" + this.aXYSYCVY + ")";
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
