package Y2;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ItX6BnZf implements com.paytm.android.chat.base.JQAVH {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ItX6BnZf {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        public AAnYcst() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends ItX6BnZf {
        public final com.paytm.android.chat.viewmodels.GU39Hcg eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(com.paytm.android.chat.viewmodels.GU39Hcg splitResult) {
            super(null);
            Intrinsics.checkNotNullParameter(splitResult, "splitResult");
            this.eszJ2B0a = splitResult;
        }

        public final com.paytm.android.chat.viewmodels.GU39Hcg eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ItX6BnZf {
        public final double eszJ2B0a;

        public GU39Hcg(double d10) {
            super(null);
            this.eszJ2B0a = d10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GU39Hcg) && Double.compare(this.eszJ2B0a, ((GU39Hcg) obj).eszJ2B0a) == 0;
        }

        public final double eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Double.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "RemainingAmountState(remainingAmount=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ItX6BnZf {
        public static final HicDZW eszJ2B0a = new HicDZW();

        public HicDZW() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ItX6BnZf {
        public final Y2.MY3jR eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(Y2.MY3jR actionState) {
            super(null);
            Intrinsics.checkNotNullParameter(actionState, "actionState");
            this.eszJ2B0a = actionState;
        }

        public final Y2.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ItX6BnZf {
        public final List eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(List split) {
            super(null);
            Intrinsics.checkNotNullParameter(split, "split");
            this.eszJ2B0a = split;
        }

        public final List eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends ItX6BnZf {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final boolean eszJ2B0a;

        public Lx1jI(boolean z10, String str, String str2) {
            super(null);
            this.eszJ2B0a = z10;
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        public final String aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Lx1jI)) {
                return false;
            }
            Lx1jI lx1jI = (Lx1jI) obj;
            return this.eszJ2B0a == lx1jI.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, lx1jI.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lx1jI.eLbhX59K);
        }

        public final String eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
            String str = this.aXYSYCVY;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.eLbhX59K;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "SplitErrorState(isMathError=" + this.eszJ2B0a + ", errorMessage=" + this.aXYSYCVY + ", cause=" + this.eLbhX59K + ")";
        }

        public /* synthetic */ Lx1jI(boolean z10, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ItX6BnZf {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String str, String str2) {
            super(null);
            this.eszJ2B0a = str;
            this.aXYSYCVY = str2;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ItX6BnZf {
        public final List aXYSYCVY;
        public final int eLbhX59K;
        public final boolean eszJ2B0a;
        public final int zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(boolean z10, List split, int i10, int i11) {
            super(null);
            Intrinsics.checkNotNullParameter(split, "split");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = split;
            this.eLbhX59K = i10;
            this.zDWsfFRp = i11;
        }

        public final List aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int eLbhX59K() {
            return this.zDWsfFRp;
        }

        public final int eszJ2B0a() {
            return this.eLbhX59K;
        }

        public final boolean zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ItX6BnZf {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ItX6BnZf {
        public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

        public W7Cnq5() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ItX6BnZf {
        public final p672w2.U080F eszJ2B0a;

        public XbU7b(p672w2.U080F u080f) {
            super(null);
            this.eszJ2B0a = u080f;
        }

        public final p672w2.U080F eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public /* synthetic */ ItX6BnZf(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public ItX6BnZf() {
    }
}
