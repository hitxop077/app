package net.one97.paytm.passbook.common.compose;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class IMpOqqn {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends IMpOqqn {
        public final int eszJ2B0a;

        public AAnYcst(int i10) {
            super(null);
            this.eszJ2B0a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Integer.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "Resource(resId=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends IMpOqqn {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String title, String subtitle) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            this.eszJ2B0a = str;
            this.aXYSYCVY = title;
            this.eLbhX59K = subtitle;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            String str = this.eszJ2B0a;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "BankDetails(logo=" + this.eszJ2B0a + ", title=" + this.aXYSYCVY + ", subtitle=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends IMpOqqn {
        public final String eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.eszJ2B0a = url;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Url(url=" + this.eszJ2B0a + ")";
        }
    }

    public /* synthetic */ IMpOqqn(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public IMpOqqn() {
    }
}
