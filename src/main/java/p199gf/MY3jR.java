package p199gf;

import Mj.UpiLrnDetails;
import Oa.zP.COsHXoE;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.NUIvmoc;
import net.one97.paytm.upi.transaction.common.models.InstrumentConditionsMeta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String dUI84;
    public final String eLbhX59K;
    public final UpiLrnDetails eszJ2B0a;
    public final String ivfTYNl;
    public final InstrumentConditionsMeta oZ7qYn;
    public final String osx7Pl0E;
    public final String qLLw0g;
    public final NUIvmoc rjljd6i;
    public final String zDWsfFRp;
    public final Double zPJpxWz;

    public MY3jR(UpiLrnDetails lrnDetails, String payerVpa, String pspName, String accRefId, String payeeVpa, String txnId, String payeeName, InstrumentConditionsMeta instrumentConditionsMeta, NUIvmoc credType, Double d10, String str) {
        Intrinsics.checkNotNullParameter(lrnDetails, "lrnDetails");
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        Intrinsics.checkNotNullParameter(credType, "credType");
        this.eszJ2B0a = lrnDetails;
        this.aXYSYCVY = payerVpa;
        this.eLbhX59K = pspName;
        this.zDWsfFRp = accRefId;
        this.ivfTYNl = payeeVpa;
        this.osx7Pl0E = txnId;
        this.dUI84 = payeeName;
        this.oZ7qYn = instrumentConditionsMeta;
        this.rjljd6i = credType;
        this.zPJpxWz = d10;
        this.qLLw0g = str;
    }

    public final Double aXYSYCVY() {
        return this.zPJpxWz;
    }

    public final String dUI84() {
        return this.dUI84;
    }

    public final String eLbhX59K() {
        return this.qLLw0g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, mY3jR.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, mY3jR.dUI84) && Intrinsics.areEqual(this.oZ7qYn, mY3jR.oZ7qYn) && this.rjljd6i == mY3jR.rjljd6i && Intrinsics.areEqual((Object) this.zPJpxWz, (Object) mY3jR.zPJpxWz) && Intrinsics.areEqual(this.qLLw0g, mY3jR.qLLw0g);
    }

    public final String eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31) + this.osx7Pl0E.hashCode()) * 31) + this.dUI84.hashCode()) * 31;
        InstrumentConditionsMeta instrumentConditionsMeta = this.oZ7qYn;
        int iHashCode2 = (((iHashCode + (instrumentConditionsMeta == null ? 0 : instrumentConditionsMeta.hashCode())) * 31) + this.rjljd6i.hashCode()) * 31;
        Double d10 = this.zPJpxWz;
        int iHashCode3 = (iHashCode2 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str = this.qLLw0g;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final UpiLrnDetails ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String oZ7qYn() {
        return this.ivfTYNl;
    }

    public final InstrumentConditionsMeta osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final String qLLw0g() {
        return this.osx7Pl0E;
    }

    public final String rjljd6i() {
        return this.aXYSYCVY;
    }

    public final NUIvmoc zDWsfFRp() {
        return this.rjljd6i;
    }

    public final String zPJpxWz() {
        return this.eLbhX59K;
    }

    public String toString() {
        return COsHXoE.iCtwWYqHT + this.eszJ2B0a + ", payerVpa=" + this.aXYSYCVY + ", pspName=" + this.eLbhX59K + ", accRefId=" + this.zDWsfFRp + ", payeeVpa=" + this.ivfTYNl + ", txnId=" + this.osx7Pl0E + ", payeeName=" + this.dUI84 + ", metaInfo=" + this.oZ7qYn + ", credType=" + this.rjljd6i + ", bioAuthLimit=" + this.zPJpxWz + COsHXoE.bTSfzA + this.qLLw0g + ")";
    }
}
