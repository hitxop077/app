package Lg;

import Mg.JmXmcSi;
import Mj.UpiSinglePspBankAccount;
import androidx.compose.ui.graphics.ANa7XE;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 extends JmXmcSi {
    public static final int $stable = 8;
    private final UpiSinglePspBankAccount bank;
    private MY3jR checkBalanceStatus;
    private List<ANa7XE> gradientColor;
    private final Boolean isPrimary;
    private List<UpiBannerItem> upiBanner;

    public /* synthetic */ RFQ3AA8(UpiSinglePspBankAccount upiSinglePspBankAccount, Boolean bool, MY3jR mY3jR, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(upiSinglePspBankAccount, bool, mY3jR, (i10 & 8) != 0 ? null : list, (i10 & 16) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, UpiSinglePspBankAccount upiSinglePspBankAccount, Boolean bool, MY3jR mY3jR, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            upiSinglePspBankAccount = rfq3aa8.bank;
        }
        if ((i10 & 2) != 0) {
            bool = rfq3aa8.isPrimary;
        }
        if ((i10 & 4) != 0) {
            mY3jR = rfq3aa8.checkBalanceStatus;
        }
        if ((i10 & 8) != 0) {
            list = rfq3aa8.upiBanner;
        }
        if ((i10 & 16) != 0) {
            list2 = rfq3aa8.gradientColor;
        }
        List list3 = list2;
        MY3jR mY3jR2 = mY3jR;
        return rfq3aa8.copy(upiSinglePspBankAccount, bool, mY3jR2, list, list3);
    }

    @Override // Mg.JmXmcSi
    public Object clone() {
        return super.clone();
    }

    public final UpiSinglePspBankAccount component1() {
        return this.bank;
    }

    public final Boolean component2() {
        return this.isPrimary;
    }

    public final MY3jR component3() {
        return this.checkBalanceStatus;
    }

    public final List<UpiBannerItem> component4() {
        return this.upiBanner;
    }

    public final List<ANa7XE> component5() {
        return this.gradientColor;
    }

    public final RFQ3AA8 copy(UpiSinglePspBankAccount bank, Boolean bool, MY3jR mY3jR, List<UpiBannerItem> list, List<ANa7XE> list2) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        return new RFQ3AA8(bank, bool, mY3jR, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.bank, rfq3aa8.bank) && Intrinsics.areEqual(this.isPrimary, rfq3aa8.isPrimary) && Intrinsics.areEqual(this.checkBalanceStatus, rfq3aa8.checkBalanceStatus) && Intrinsics.areEqual(this.upiBanner, rfq3aa8.upiBanner) && Intrinsics.areEqual(this.gradientColor, rfq3aa8.gradientColor);
    }

    public final UpiSinglePspBankAccount getBank() {
        return this.bank;
    }

    public final MY3jR getCheckBalanceStatus() {
        return this.checkBalanceStatus;
    }

    public final List<ANa7XE> getGradientColor() {
        return this.gradientColor;
    }

    public final List<UpiBannerItem> getUpiBanner() {
        return this.upiBanner;
    }

    public int hashCode() {
        int iHashCode = this.bank.hashCode() * 31;
        Boolean bool = this.isPrimary;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        MY3jR mY3jR = this.checkBalanceStatus;
        int iHashCode3 = (iHashCode2 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        List<UpiBannerItem> list = this.upiBanner;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<ANa7XE> list2 = this.gradientColor;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
    }

    public final void setCheckBalanceStatus(MY3jR mY3jR) {
        this.checkBalanceStatus = mY3jR;
    }

    public final void setGradientColor(List<ANa7XE> list) {
        this.gradientColor = list;
    }

    public final void setUpiBanner(List<UpiBannerItem> list) {
        this.upiBanner = list;
    }

    public String toString() {
        return "UpiItem(bank=" + this.bank + ", isPrimary=" + this.isPrimary + ", checkBalanceStatus=" + this.checkBalanceStatus + ", upiBanner=" + this.upiBanner + ", gradientColor=" + this.gradientColor + ")";
    }

    public RFQ3AA8(UpiSinglePspBankAccount bank, Boolean bool, MY3jR mY3jR, List<UpiBannerItem> list, List<ANa7XE> list2) {
        Intrinsics.checkNotNullParameter(bank, "bank");
        this.bank = bank;
        this.isPrimary = bool;
        this.checkBalanceStatus = mY3jR;
        this.upiBanner = list;
        this.gradientColor = list2;
    }
}
