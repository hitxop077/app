package p604to;

import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w extends IJRPaytmDataModel implements IJRDataModel, Cloneable {
    private String combinationName;
    private String destinationPaymentIdentifier;
    private HashMap<String, String> extendedInfo;
    private RFQ3AA8 limits;
    private String paymentMode;

    public LNd998w() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LNd998w copy$default(LNd998w lNd998w, String str, String str2, RFQ3AA8 rfq3aa8, HashMap map, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lNd998w.destinationPaymentIdentifier;
        }
        if ((i10 & 2) != 0) {
            str2 = lNd998w.combinationName;
        }
        if ((i10 & 4) != 0) {
            rfq3aa8 = lNd998w.limits;
        }
        if ((i10 & 8) != 0) {
            map = lNd998w.extendedInfo;
        }
        if ((i10 & 16) != 0) {
            str3 = lNd998w.paymentMode;
        }
        String str4 = str3;
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        return lNd998w.copy(str, str2, rfq3aa9, map, str4);
    }

    public Object clone() {
        return super.clone();
    }

    public final String component1() {
        return this.destinationPaymentIdentifier;
    }

    public final String component2() {
        return this.combinationName;
    }

    public final RFQ3AA8 component3() {
        return this.limits;
    }

    public final HashMap<String, String> component4() {
        return this.extendedInfo;
    }

    public final String component5() {
        return this.paymentMode;
    }

    public final LNd998w copy(String str, String str2, RFQ3AA8 rfq3aa8, HashMap<String, String> map, String str3) {
        return new LNd998w(str, str2, rfq3aa8, map, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.destinationPaymentIdentifier, lNd998w.destinationPaymentIdentifier) && Intrinsics.areEqual(this.combinationName, lNd998w.combinationName) && Intrinsics.areEqual(this.limits, lNd998w.limits) && Intrinsics.areEqual(this.extendedInfo, lNd998w.extendedInfo) && Intrinsics.areEqual(this.paymentMode, lNd998w.paymentMode);
    }

    public final String getCombinationName() {
        return this.combinationName;
    }

    public final String getDestinationPaymentIdentifier() {
        return this.destinationPaymentIdentifier;
    }

    public final HashMap<String, String> getExtendedInfo() {
        return this.extendedInfo;
    }

    public final RFQ3AA8 getLimits() {
        return this.limits;
    }

    public final String getPaymentMode() {
        return this.paymentMode;
    }

    public int hashCode() {
        String str = this.destinationPaymentIdentifier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.combinationName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RFQ3AA8 rfq3aa8 = this.limits;
        int iHashCode3 = (iHashCode2 + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
        HashMap<String, String> map = this.extendedInfo;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.paymentMode;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setCombinationName(String str) {
        this.combinationName = str;
    }

    public final void setDestinationPaymentIdentifier(String str) {
        this.destinationPaymentIdentifier = str;
    }

    public final void setExtendedInfo(HashMap<String, String> map) {
        this.extendedInfo = map;
    }

    public final void setLimits(RFQ3AA8 rfq3aa8) {
        this.limits = rfq3aa8;
    }

    public final void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public String toString() {
        return "TransactionNodeData(destinationPaymentIdentifier=" + this.destinationPaymentIdentifier + ", combinationName=" + this.combinationName + ", limits=" + this.limits + ", extendedInfo=" + this.extendedInfo + ", paymentMode=" + this.paymentMode + ")";
    }

    public /* synthetic */ LNd998w(String str, String str2, RFQ3AA8 rfq3aa8, HashMap map, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : rfq3aa8, (i10 & 8) != 0 ? null : map, (i10 & 16) != 0 ? null : str3);
    }

    public LNd998w(String str, String str2, RFQ3AA8 rfq3aa8, HashMap<String, String> map, String str3) {
        this.destinationPaymentIdentifier = str;
        this.combinationName = str2;
        this.limits = rfq3aa8;
        this.extendedInfo = map;
        this.paymentMode = str3;
    }
}
