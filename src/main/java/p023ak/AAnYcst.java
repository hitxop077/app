package p023ak;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.helper.model.BankLinkingMetaData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AAnYcst {

    /* JADX INFO: renamed from: ak.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0276AAnYcst extends AAnYcst {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final boolean eszJ2B0a;
        public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR zDWsfFRp;

        public /* synthetic */ C0276AAnYcst(boolean z10, boolean z11, boolean z12, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? true : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? null : c1889MY3jR);
        }

        public final boolean aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final boolean eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0276AAnYcst)) {
                return false;
            }
            C0276AAnYcst c0276AAnYcst = (C0276AAnYcst) obj;
            return this.eszJ2B0a == c0276AAnYcst.eszJ2B0a && this.aXYSYCVY == c0276AAnYcst.aXYSYCVY && this.eLbhX59K == c0276AAnYcst.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, c0276AAnYcst.zDWsfFRp);
        }

        public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a() {
            return this.zDWsfFRp;
        }

        public int hashCode() {
            int iHashCode = ((((Boolean.hashCode(this.eszJ2B0a) * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31;
            net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR = this.zDWsfFRp;
            return iHashCode + (c1889MY3jR == null ? 0 : c1889MY3jR.hashCode());
        }

        public String toString() {
            return "NewUserOnboarding(withBenefitFlow=" + this.eszJ2B0a + ", showCongrats=" + this.aXYSYCVY + ", vpaOnly=" + this.eLbhX59K + ", provider=" + this.zDWsfFRp + ")";
        }

        public final boolean zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public C0276AAnYcst(boolean z10, boolean z11, boolean z12, net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR) {
            super(null);
            this.eszJ2B0a = z10;
            this.aXYSYCVY = z11;
            this.eLbhX59K = z12;
            this.zDWsfFRp = c1889MY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AAnYcst {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public RFQ3AA8() {
            super(null);
        }
    }

    public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AAnYcst {
        public final BankLinkingMetaData eszJ2B0a;

        public /* synthetic */ MY3jR(BankLinkingMetaData bankLinkingMetaData, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i10 & 1) != 0) {
                bankLinkingMetaData = new BankLinkingMetaData(false, false, null, null, null, false, 63, null);
            }
            this(bankLinkingMetaData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final BankLinkingMetaData eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "AddBank(bankLinkingData=" + this.eszJ2B0a + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(BankLinkingMetaData bankLinkingData) {
            super(null);
            Intrinsics.checkNotNullParameter(bankLinkingData, "bankLinkingData");
            this.eszJ2B0a = bankLinkingData;
        }
    }

    public AAnYcst() {
    }
}
