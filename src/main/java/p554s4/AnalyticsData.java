package p554s4;

import com.google.gson.annotations.SerializedName;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: s4.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0088\u0001\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010 \u001a\u00020\rHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b,\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b-\u0010\u0012R(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00100\u001a\u0004\b1\u0010\u001c¨\u00062"}, d2 = {"Ls4/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "payeeName", "payeeUserId", "payeeMobileNo", SDKConstants.PAYEE_VPA, "payeeAccountRefId", "payeeMid", "txnType", "", "", "ctas", "", ContactsConstant.SCORE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/Map;", "component9", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;)Ls4/MY3jR;", "toString", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPayeeName", "getPayeeUserId", "getPayeeMobileNo", "getPayeeVpa", "getPayeeAccountRefId", "getPayeeMid", "getTxnType", "Ljava/util/Map;", "getCtas", "Ljava/lang/Integer;", "getScore", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnalyticsData extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("ctas")
    private final Map<String, Object> ctas;

    @SerializedName("payeeAccountRefId")
    private final String payeeAccountRefId;

    @SerializedName("payeeMid")
    private final String payeeMid;

    @SerializedName("payeeMobileNo")
    private final String payeeMobileNo;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName("payeeUserId")
    private final String payeeUserId;

    @SerializedName(SDKConstants.PAYEE_VPA)
    private final String payeeVpa;

    @SerializedName(ContactsConstant.SCORE)
    private final Integer score;

    @SerializedName("txnType")
    private final String txnType;

    public AnalyticsData(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, Object> map, Integer num) {
        this.payeeName = str;
        this.payeeUserId = str2;
        this.payeeMobileNo = str3;
        this.payeeVpa = str4;
        this.payeeAccountRefId = str5;
        this.payeeMid = str6;
        this.txnType = str7;
        this.ctas = map;
        this.score = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsData copy$default(AnalyticsData analyticsData, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = analyticsData.payeeName;
        }
        if ((i10 & 2) != 0) {
            str2 = analyticsData.payeeUserId;
        }
        if ((i10 & 4) != 0) {
            str3 = analyticsData.payeeMobileNo;
        }
        if ((i10 & 8) != 0) {
            str4 = analyticsData.payeeVpa;
        }
        if ((i10 & 16) != 0) {
            str5 = analyticsData.payeeAccountRefId;
        }
        if ((i10 & 32) != 0) {
            str6 = analyticsData.payeeMid;
        }
        if ((i10 & 64) != 0) {
            str7 = analyticsData.txnType;
        }
        if ((i10 & 128) != 0) {
            map = analyticsData.ctas;
        }
        if ((i10 & 256) != 0) {
            num = analyticsData.score;
        }
        Map map2 = map;
        Integer num2 = num;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return analyticsData.copy(str, str2, str11, str4, str10, str8, str9, map2, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayeeUserId() {
        return this.payeeUserId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPayeeAccountRefId() {
        return this.payeeAccountRefId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayeeMid() {
        return this.payeeMid;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTxnType() {
        return this.txnType;
    }

    public final Map<String, Object> component8() {
        return this.ctas;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getScore() {
        return this.score;
    }

    public final AnalyticsData copy(String payeeName, String payeeUserId, String payeeMobileNo, String payeeVpa, String payeeAccountRefId, String payeeMid, String txnType, Map<String, Object> ctas, Integer score) {
        return new AnalyticsData(payeeName, payeeUserId, payeeMobileNo, payeeVpa, payeeAccountRefId, payeeMid, txnType, ctas, score);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsData)) {
            return false;
        }
        AnalyticsData analyticsData = (AnalyticsData) other;
        return Intrinsics.areEqual(this.payeeName, analyticsData.payeeName) && Intrinsics.areEqual(this.payeeUserId, analyticsData.payeeUserId) && Intrinsics.areEqual(this.payeeMobileNo, analyticsData.payeeMobileNo) && Intrinsics.areEqual(this.payeeVpa, analyticsData.payeeVpa) && Intrinsics.areEqual(this.payeeAccountRefId, analyticsData.payeeAccountRefId) && Intrinsics.areEqual(this.payeeMid, analyticsData.payeeMid) && Intrinsics.areEqual(this.txnType, analyticsData.txnType) && Intrinsics.areEqual(this.ctas, analyticsData.ctas) && Intrinsics.areEqual(this.score, analyticsData.score);
    }

    public final Map<String, Object> getCtas() {
        return this.ctas;
    }

    public final String getPayeeAccountRefId() {
        return this.payeeAccountRefId;
    }

    public final String getPayeeMid() {
        return this.payeeMid;
    }

    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final String getPayeeUserId() {
        return this.payeeUserId;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final Integer getScore() {
        return this.score;
    }

    public final String getTxnType() {
        return this.txnType;
    }

    public int hashCode() {
        String str = this.payeeName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payeeUserId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.payeeMobileNo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.payeeVpa;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.payeeAccountRefId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.payeeMid;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.txnType;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, Object> map = this.ctas;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.score;
        return iHashCode8 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "AnalyticsData(payeeName=" + this.payeeName + ", payeeUserId=" + this.payeeUserId + ", payeeMobileNo=" + this.payeeMobileNo + ", payeeVpa=" + this.payeeVpa + ", payeeAccountRefId=" + this.payeeAccountRefId + ", payeeMid=" + this.payeeMid + ", txnType=" + this.txnType + ", ctas=" + this.ctas + ", score=" + this.score + ")";
    }
}
