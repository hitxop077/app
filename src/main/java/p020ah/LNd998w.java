package p020ah;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;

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
            return -346209353;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements LNd998w {
        public final C0274LNd998w eszJ2B0a;

        public MY3jR(C0274LNd998w previous) {
            Intrinsics.checkNotNullParameter(previous, "previous");
            this.eszJ2B0a = previous;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final C0274LNd998w eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "ActionRefreshing(previous=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements LNd998w {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final p020ah.RFQ3AA8 eszJ2B0a;
        public final boolean ivfTYNl;
        public final boolean zDWsfFRp;

        public RFQ3AA8(p020ah.RFQ3AA8 data, boolean z10, boolean z11, boolean z12, boolean z13) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.eszJ2B0a = data;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
            this.zDWsfFRp = z12;
            this.ivfTYNl = z13;
        }

        public static /* synthetic */ RFQ3AA8 aXYSYCVY(RFQ3AA8 rfq3aa8, p020ah.RFQ3AA8 rfq3aa9, boolean z10, boolean z11, boolean z12, boolean z13, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                rfq3aa9 = rfq3aa8.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                z10 = rfq3aa8.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                z11 = rfq3aa8.eLbhX59K;
            }
            if ((i10 & 8) != 0) {
                z12 = rfq3aa8.zDWsfFRp;
            }
            if ((i10 & 16) != 0) {
                z13 = rfq3aa8.ivfTYNl;
            }
            boolean z14 = z13;
            boolean z15 = z11;
            return rfq3aa8.eszJ2B0a(rfq3aa9, z10, z15, z12, z14);
        }

        public final boolean dUI84() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.zDWsfFRp;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, rfq3aa8.eszJ2B0a) && this.aXYSYCVY == rfq3aa8.aXYSYCVY && this.eLbhX59K == rfq3aa8.eLbhX59K && this.zDWsfFRp == rfq3aa8.zDWsfFRp && this.ivfTYNl == rfq3aa8.ivfTYNl;
        }

        public final RFQ3AA8 eszJ2B0a(p020ah.RFQ3AA8 data, boolean z10, boolean z11, boolean z12, boolean z13) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new RFQ3AA8(data, z10, z11, z12, z13);
        }

        public int hashCode() {
            return (((((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl);
        }

        public final p020ah.RFQ3AA8 ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final boolean osx7Pl0E() {
            return this.eLbhX59K;
        }

        public final boolean zDWsfFRp() {
            return this.ivfTYNl;
        }

        public String toString() {
            return "RevampCard(data=" + this.eszJ2B0a + jGfEYZZVjlBl.xpYtFqz + this.aXYSYCVY + ", showSetSpendLimit=" + this.eLbhX59K + ", budgetEditable=" + this.zDWsfFRp + ", budgetLoading=" + this.ivfTYNl + ")";
        }

        public /* synthetic */ RFQ3AA8(p020ah.RFQ3AA8 rfq3aa8, boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(rfq3aa8, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11, (i10 & 8) != 0 ? false : z12, (i10 & 16) != 0 ? false : z13);
        }
    }

    /* JADX INFO: renamed from: ah.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0274LNd998w implements LNd998w {
        public final Integer aXYSYCVY;
        public final net.one97.paytm.passbook.v2.util.AAnYcst eszJ2B0a;

        public C0274LNd998w(net.one97.paytm.passbook.v2.util.AAnYcst tagSummary, Integer num) {
            Intrinsics.checkNotNullParameter(tagSummary, "tagSummary");
            this.eszJ2B0a = tagSummary;
            this.aXYSYCVY = num;
        }

        public final net.one97.paytm.passbook.v2.util.AAnYcst aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0274LNd998w)) {
                return false;
            }
            C0274LNd998w c0274LNd998w = (C0274LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0274LNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0274LNd998w.aXYSYCVY);
        }

        public final Integer eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = this.eszJ2B0a.hashCode() * 31;
            Integer num = this.aXYSYCVY;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        public String toString() {
            return "TagSummaryList(tagSummary=" + this.eszJ2B0a + ", noteRes=" + this.aXYSYCVY + ")";
        }

        public /* synthetic */ C0274LNd998w(net.one97.paytm.passbook.v2.util.AAnYcst aAnYcst, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(aAnYcst, (i10 & 2) != 0 ? null : num);
        }
    }
}
