package p617u6;

import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;
import p580t0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class JmXmcSi extends IJRPaytmDataModel {

    @AAnYcst("actionType")
    private final String actionType;

    @AAnYcst(SFMiYa.AUTOMATIC_EXPIRY_DATE)
    private final String expiryDate;

    @AAnYcst("mid")
    private final String mid;

    @AAnYcst(SDKConstants.SUBS_ID)
    private final String subsId;

    public JmXmcSi() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ JmXmcSi copy$default(JmXmcSi jmXmcSi, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jmXmcSi.expiryDate;
        }
        if ((i10 & 2) != 0) {
            str2 = jmXmcSi.actionType;
        }
        if ((i10 & 4) != 0) {
            str3 = jmXmcSi.subsId;
        }
        if ((i10 & 8) != 0) {
            str4 = jmXmcSi.mid;
        }
        return jmXmcSi.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.expiryDate;
    }

    public final String component2() {
        return this.actionType;
    }

    public final String component3() {
        return this.subsId;
    }

    public final String component4() {
        return this.mid;
    }

    public final JmXmcSi copy(String str, String str2, String str3, String str4) {
        return new JmXmcSi(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JmXmcSi)) {
            return false;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) obj;
        return Intrinsics.areEqual(this.expiryDate, jmXmcSi.expiryDate) && Intrinsics.areEqual(this.actionType, jmXmcSi.actionType) && Intrinsics.areEqual(this.subsId, jmXmcSi.subsId) && Intrinsics.areEqual(this.mid, jmXmcSi.mid);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getSubsId() {
        return this.subsId;
    }

    public int hashCode() {
        String str = this.expiryDate;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.actionType;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.subsId;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.mid;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "EditSubscriptionRequestBody(expiryDate=" + this.expiryDate + ", actionType=" + this.actionType + ", subsId=" + this.subsId + ", mid=" + this.mid + ")";
    }

    public /* synthetic */ JmXmcSi(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public JmXmcSi(String str, String str2, String str3, String str4) {
        this.expiryDate = str;
        this.actionType = str2;
        this.subsId = str3;
        this.mid = str4;
    }
}
