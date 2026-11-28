package net.one97.paytm.design.element;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class BUkEd {
    public static final int eszJ2B0a = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends BUkEd {
        public static final int eLbhX59K = 0;
        public final String aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String hint) {
            super(null);
            Intrinsics.checkNotNullParameter(hint, "hint");
            this.aXYSYCVY = hint;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.aXYSYCVY, ((AAnYcst) obj).aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "SingleHint(hint=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends BUkEd {
        public final List aXYSYCVY;
        public final long eLbhX59K;
        public final int zDWsfFRp;

        public /* synthetic */ MY3jR(List list, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i11 & 2) != 0 ? 2000L : j10, (i11 & 4) != 0 ? p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK : i10);
        }

        public final List aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final long eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            return (((this.aXYSYCVY.hashCode() * 31) + Long.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp);
        }

        public String toString() {
            return "MultipleHints(hints=" + this.aXYSYCVY + ", textSwappingDelay=" + this.eLbhX59K + ", animationTransitionTime=" + this.zDWsfFRp + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(List hints, long j10, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(hints, "hints");
            this.aXYSYCVY = hints;
            this.eLbhX59K = j10;
            this.zDWsfFRp = i10;
            if (j10 < 2000) {
                throw new IllegalArgumentException("textSwappingDelay should be greater than equal to 2000");
            }
            if (500 > i10 || i10 >= 1501) {
                throw new IllegalArgumentException("animationTransitionTime should be in the range of [500, 1500]");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends BUkEd {
        public final String aXYSYCVY;
        public final List eLbhX59K;
        public final int ivfTYNl;
        public final long zDWsfFRp;

        public /* synthetic */ RFQ3AA8(String str, List list, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, list, (i11 & 4) != 0 ? 2000L : j10, (i11 & 8) != 0 ? p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK : i10);
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final List eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.aXYSYCVY, rfq3aa8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K) && this.zDWsfFRp == rfq3aa8.zDWsfFRp && this.ivfTYNl == rfq3aa8.ivfTYNl;
        }

        public final int eszJ2B0a() {
            return this.ivfTYNl;
        }

        public int hashCode() {
            return (((((this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode()) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Integer.hashCode(this.ivfTYNl);
        }

        public String toString() {
            return "SplitMultipleHints(prefix=" + this.aXYSYCVY + ", suffixes=" + this.eLbhX59K + ", textSwappingDelay=" + this.zDWsfFRp + ", animationTransitionTime=" + this.ivfTYNl + ")";
        }

        public final long zDWsfFRp() {
            return this.zDWsfFRp;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String prefix, List suffixes, long j10, int i10) {
            super(null);
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(suffixes, "suffixes");
            this.aXYSYCVY = prefix;
            this.eLbhX59K = suffixes;
            this.zDWsfFRp = j10;
            this.ivfTYNl = i10;
            if (j10 < 2000) {
                throw new IllegalArgumentException("textSwappingDelay should be greater than equal to 2000");
            }
            if (500 > i10 || i10 >= 1501) {
                throw new IllegalArgumentException("animationTransitionTime should be in the range of [500, 1500]");
            }
        }
    }

    public /* synthetic */ BUkEd(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public BUkEd() {
    }
}
