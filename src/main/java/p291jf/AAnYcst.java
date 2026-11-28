package p291jf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final XbU7b aXYSYCVY;
    public final LNd998w eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public final String osx7Pl0E;
    public final String zDWsfFRp;

    public AAnYcst(String conversionRate, XbU7b inTargetCurrency, LNd998w conversionFee, String totalPayingLabel, String totalPayingAmount, String actionButtonText) {
        Intrinsics.checkNotNullParameter(conversionRate, "conversionRate");
        Intrinsics.checkNotNullParameter(inTargetCurrency, "inTargetCurrency");
        Intrinsics.checkNotNullParameter(conversionFee, "conversionFee");
        Intrinsics.checkNotNullParameter(totalPayingLabel, "totalPayingLabel");
        Intrinsics.checkNotNullParameter(totalPayingAmount, "totalPayingAmount");
        Intrinsics.checkNotNullParameter(actionButtonText, "actionButtonText");
        this.eszJ2B0a = conversionRate;
        this.aXYSYCVY = inTargetCurrency;
        this.eLbhX59K = conversionFee;
        this.zDWsfFRp = totalPayingLabel;
        this.ivfTYNl = totalPayingAmount;
        this.osx7Pl0E = actionButtonText;
    }

    public final LNd998w aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E);
    }

    public final String eszJ2B0a() {
        return this.osx7Pl0E;
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode();
    }

    public final String ivfTYNl() {
        return this.ivfTYNl;
    }

    public final String osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "ConversionDetailsUiModel(conversionRate=" + this.eszJ2B0a + ", inTargetCurrency=" + this.aXYSYCVY + ", conversionFee=" + this.eLbhX59K + ", totalPayingLabel=" + this.zDWsfFRp + ", totalPayingAmount=" + this.ivfTYNl + ", actionButtonText=" + this.osx7Pl0E + ")";
    }

    public final XbU7b zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
