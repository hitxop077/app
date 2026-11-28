package Gh;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p386mh.HideUnHideResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AAnYcst implements net.one97.paytm.passbook.base.MY3jR {

    /* JADX INFO: renamed from: Gh.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0061AAnYcst extends AAnYcst {
        public final Function0 aXYSYCVY;
        public final Function0 eLbhX59K;
        public final HideUnHideResponse eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0061AAnYcst(HideUnHideResponse response, Function0 closeBtmSheet, Function0 dragHide) {
            super(null);
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(closeBtmSheet, "closeBtmSheet");
            Intrinsics.checkNotNullParameter(dragHide, "dragHide");
            this.eszJ2B0a = response;
            this.aXYSYCVY = closeBtmSheet;
            this.eLbhX59K = dragHide;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0061AAnYcst)) {
                return false;
            }
            C0061AAnYcst c0061AAnYcst = (C0061AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0061AAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0061AAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, c0061AAnYcst.eLbhX59K);
        }

        public final Function0 eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "HideUnHideResponseState(response=" + this.eszJ2B0a + ", closeBtmSheet=" + this.aXYSYCVY + ", dragHide=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public final Object aXYSYCVY;
        public final Function0 eLbhX59K;
        public final Gh.MY3jR eszJ2B0a;
        public final Function0 zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Gh.MY3jR errorType, Object obj, Function0 closeBtmSheet, Function0 dragHide) {
            super(null);
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(closeBtmSheet, "closeBtmSheet");
            Intrinsics.checkNotNullParameter(dragHide, "dragHide");
            this.eszJ2B0a = errorType;
            this.aXYSYCVY = obj;
            this.eLbhX59K = closeBtmSheet;
            this.zDWsfFRp = dragHide;
        }

        public final Gh.MY3jR aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final Object eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
        }

        public final Function0 eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            Object obj = this.aXYSYCVY;
            return ((((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public String toString() {
            return "ErrorState(errorType=" + this.eszJ2B0a + ", response=" + this.aXYSYCVY + ", closeBtmSheet=" + this.eLbhX59K + ", dragHide=" + this.zDWsfFRp + ")";
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AAnYcst() {
    }
}
