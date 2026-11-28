package net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements LNd998w {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof AAnYcst);
        }

        public int hashCode() {
            return -2030075305;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1744LNd998w implements LNd998w {
        public final boolean aXYSYCVY;
        public final Function0 eLbhX59K;
        public final net.one97.paytm.passbook.v2.util.AAnYcst eszJ2B0a;

        public C1744LNd998w(net.one97.paytm.passbook.v2.util.AAnYcst tagList, boolean z10, Function0 onBottomReached) {
            Intrinsics.checkNotNullParameter(tagList, "tagList");
            Intrinsics.checkNotNullParameter(onBottomReached, "onBottomReached");
            this.eszJ2B0a = tagList;
            this.aXYSYCVY = z10;
            this.eLbhX59K = onBottomReached;
        }

        public static /* synthetic */ C1744LNd998w aXYSYCVY(C1744LNd998w c1744LNd998w, net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, boolean z10, Function0 function0, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                aAnYcst = c1744LNd998w.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                z10 = c1744LNd998w.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                function0 = c1744LNd998w.eLbhX59K;
            }
            return c1744LNd998w.eszJ2B0a(aAnYcst, z10, function0);
        }

        public final Function0 eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1744LNd998w)) {
                return false;
            }
            C1744LNd998w c1744LNd998w = (C1744LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c1744LNd998w.eszJ2B0a) && this.aXYSYCVY == c1744LNd998w.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, c1744LNd998w.eLbhX59K);
        }

        public final C1744LNd998w eszJ2B0a(net.one97.paytm.passbook.v2.util.AAnYcst tagList, boolean z10, Function0 onBottomReached) {
            Intrinsics.checkNotNullParameter(tagList, "tagList");
            Intrinsics.checkNotNullParameter(onBottomReached, "onBottomReached");
            return new C1744LNd998w(tagList, z10, onBottomReached);
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode();
        }

        public final boolean ivfTYNl() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "TagList(tagList=" + this.eszJ2B0a + ", isPageLoading=" + this.aXYSYCVY + ", onBottomReached=" + this.eLbhX59K + ")";
        }

        public final net.one97.paytm.passbook.v2.util.AAnYcst zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements LNd998w {
        public final String aXYSYCVY;
        public final boolean eLbhX59K;
        public final int eszJ2B0a;
        public final Function0 ivfTYNl;
        public final Gh.MY3jR zDWsfFRp;

        public MY3jR(int i10, String str, boolean z10, Gh.MY3jR mY3jR, Function0 onRetryClick) {
            Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
            this.eszJ2B0a = i10;
            this.aXYSYCVY = str;
            this.eLbhX59K = z10;
            this.zDWsfFRp = mY3jR;
            this.ivfTYNl = onRetryClick;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final Function0 eLbhX59K() {
            return this.ivfTYNl;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl);
        }

        public final Gh.MY3jR eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
            Gh.MY3jR mY3jR = this.zDWsfFRp;
            return ((iHashCode2 + (mY3jR != null ? mY3jR.hashCode() : 0)) * 31) + this.ivfTYNl.hashCode();
        }

        public String toString() {
            return "Error(statusCode=" + this.eszJ2B0a + ", message=" + this.aXYSYCVY + ", isRetryable=" + this.eLbhX59K + ", errorType=" + this.zDWsfFRp + ", onRetryClick=" + this.ivfTYNl + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements LNd998w {
        public final Function0 eszJ2B0a;

        public RFQ3AA8(Function0 onButtonClicked) {
            Intrinsics.checkNotNullParameter(onButtonClicked, "onButtonClicked");
            this.eszJ2B0a = onButtonClicked;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
        }

        public final Function0 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "MonthOutOfLimit(onButtonClicked=" + this.eszJ2B0a + ")";
        }
    }
}
