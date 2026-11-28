package net.one97.paytm.pluginupi.selectbank.viewmodel;

import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.selectbank.data.models.BankIfscDetails;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public final ArrayList aXYSYCVY;
    public final boolean dUI84;
    public final ArrayList eLbhX59K;
    public final boolean eszJ2B0a;
    public final BankIfscDetails ivfTYNl;
    public final boolean oZ7qYn;
    public final ArrayList osx7Pl0E;
    public final boolean q1ORKN;
    public final boolean qLLw0g;
    public final N1vNRFSd rjljd6i;
    public final N1vNRFSd zDWsfFRp;
    public final boolean zPJpxWz;

    public AAnYcst(boolean z10, ArrayList arrayList, ArrayList arrayList2, N1vNRFSd n1vNRFSd, BankIfscDetails bankIfscDetails, ArrayList arrayList3, boolean z11, boolean z12, N1vNRFSd n1vNRFSd2, boolean z13, boolean z14, boolean z15) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = arrayList;
        this.eLbhX59K = arrayList2;
        this.zDWsfFRp = n1vNRFSd;
        this.ivfTYNl = bankIfscDetails;
        this.osx7Pl0E = arrayList3;
        this.dUI84 = z11;
        this.oZ7qYn = z12;
        this.rjljd6i = n1vNRFSd2;
        this.zPJpxWz = z13;
        this.qLLw0g = z14;
        this.q1ORKN = z15;
    }

    public final N1vNRFSd aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final boolean dUI84() {
        return this.oZ7qYn;
    }

    public final ArrayList eLbhX59K() {
        return this.osx7Pl0E;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && this.dUI84 == aAnYcst.dUI84 && this.oZ7qYn == aAnYcst.oZ7qYn && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && this.zPJpxWz == aAnYcst.zPJpxWz && this.qLLw0g == aAnYcst.qLLw0g && this.q1ORKN == aAnYcst.q1ORKN;
    }

    public final ArrayList eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        ArrayList arrayList = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList arrayList2 = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        N1vNRFSd n1vNRFSd = this.zDWsfFRp;
        int iHashCode4 = (iHashCode3 + (n1vNRFSd == null ? 0 : n1vNRFSd.hashCode())) * 31;
        BankIfscDetails bankIfscDetails = this.ivfTYNl;
        int iHashCode5 = (iHashCode4 + (bankIfscDetails == null ? 0 : bankIfscDetails.hashCode())) * 31;
        ArrayList arrayList3 = this.osx7Pl0E;
        int iHashCode6 = (((((iHashCode5 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31) + Boolean.hashCode(this.dUI84)) * 31) + Boolean.hashCode(this.oZ7qYn)) * 31;
        N1vNRFSd n1vNRFSd2 = this.rjljd6i;
        return ((((((iHashCode6 + (n1vNRFSd2 != null ? n1vNRFSd2.hashCode() : 0)) * 31) + Boolean.hashCode(this.zPJpxWz)) * 31) + Boolean.hashCode(this.qLLw0g)) * 31) + Boolean.hashCode(this.q1ORKN);
    }

    public final BankIfscDetails ivfTYNl() {
        return this.ivfTYNl;
    }

    public final ArrayList oZ7qYn() {
        return this.aXYSYCVY;
    }

    public final N1vNRFSd osx7Pl0E() {
        return this.rjljd6i;
    }

    public final boolean q1ORKN() {
        return this.qLLw0g;
    }

    public final boolean qLLw0g() {
        return this.eszJ2B0a;
    }

    public final boolean rjljd6i() {
        return this.dUI84;
    }

    public String toString() {
        return "LapUiStates(isLoading=" + this.eszJ2B0a + ", topBanks=" + this.aXYSYCVY + ", allBanks=" + this.eLbhX59K + ", error=" + this.zDWsfFRp + ", ifscDetails=" + this.ivfTYNl + ", filteredBankList=" + this.osx7Pl0E + ", validIfscEntered=" + this.dUI84 + ", noSearchFound=" + this.oZ7qYn + ", noIfscFoundError=" + this.rjljd6i + ", finishActivity=" + this.zPJpxWz + ", isSkipPress=" + this.qLLw0g + ", isIfscFetching=" + this.q1ORKN + ")";
    }

    public final boolean zDWsfFRp() {
        return this.zPJpxWz;
    }

    public final boolean zPJpxWz() {
        return this.q1ORKN;
    }

    public /* synthetic */ AAnYcst(boolean z10, ArrayList arrayList, ArrayList arrayList2, N1vNRFSd n1vNRFSd, BankIfscDetails bankIfscDetails, ArrayList arrayList3, boolean z11, boolean z12, N1vNRFSd n1vNRFSd2, boolean z13, boolean z14, boolean z15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : arrayList, (i10 & 4) != 0 ? null : arrayList2, (i10 & 8) != 0 ? null : n1vNRFSd, (i10 & 16) != 0 ? null : bankIfscDetails, (i10 & 32) != 0 ? null : arrayList3, (i10 & 64) != 0 ? false : z11, (i10 & 128) != 0 ? false : z12, (i10 & 256) == 0 ? n1vNRFSd2 : null, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z13, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z14, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z15);
    }
}
