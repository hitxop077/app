package Kg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Kg.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0012\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b#\u0010\u001fJ\u0012\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b$\u0010\u001fJ¦\u0001\u0010%\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010\u001fJ\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b1\u0010\u0017R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00100\u001a\u0004\b2\u0010\u0017R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b3\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b7\u0010\u001dR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00108\u001a\u0004\b9\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b:\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b;\u0010\u001fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\b<\u0010\u001fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00108\u001a\u0004\b=\u0010\u001fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00108\u001a\u0004\b>\u0010\u001f¨\u0006?"}, d2 = {"LKg/GU39Hcg;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "LKg/AAnYcst;", "ctaList", "LKg/RFQ3AA8;", "messageList", "LKg/W7Cnq5;", "timeline", "LKg/N1vNRFSd;", "payerDetails", "LKg/LNd998w;", "payeeDetails", "", "amount", "rc", "requestId", "rrn", "txnId", "txnStatus", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;LKg/N1vNRFSd;LKg/LNd998w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "()LKg/N1vNRFSd;", "component5", "()LKg/LNd998w;", "component6", "()Ljava/lang/String;", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;LKg/N1vNRFSd;LKg/LNd998w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LKg/GU39Hcg;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getCtaList", "getMessageList", "getTimeline", "LKg/N1vNRFSd;", "getPayerDetails", "LKg/LNd998w;", "getPayeeDetails", "Ljava/lang/String;", "getAmount", "getRc", "getRequestId", "getRrn", "getTxnId", "getTxnStatus", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TimelineResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("ctaList")
    private final List<Cta> ctaList;

    @SerializedName("messageList")
    private final List<Message> messageList;

    @SerializedName("payeeDetails")
    private final PayeeDetails payeeDetails;

    @SerializedName("payerDetails")
    private final PayerDetails payerDetails;

    @SerializedName("rc")
    private final String rc;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("rrn")
    private final String rrn;

    @SerializedName("timeline")
    private final List<TimelineDetail> timeline;

    @SerializedName("txnId")
    private final String txnId;

    @SerializedName("txnStatus")
    private final String txnStatus;

    public TimelineResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TimelineResponse copy$default(TimelineResponse timelineResponse, List list, List list2, List list3, PayerDetails payerDetails, PayeeDetails payeeDetails, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = timelineResponse.ctaList;
        }
        if ((i10 & 2) != 0) {
            list2 = timelineResponse.messageList;
        }
        if ((i10 & 4) != 0) {
            list3 = timelineResponse.timeline;
        }
        if ((i10 & 8) != 0) {
            payerDetails = timelineResponse.payerDetails;
        }
        if ((i10 & 16) != 0) {
            payeeDetails = timelineResponse.payeeDetails;
        }
        if ((i10 & 32) != 0) {
            str = timelineResponse.amount;
        }
        if ((i10 & 64) != 0) {
            str2 = timelineResponse.rc;
        }
        if ((i10 & 128) != 0) {
            str3 = timelineResponse.requestId;
        }
        if ((i10 & 256) != 0) {
            str4 = timelineResponse.rrn;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str5 = timelineResponse.txnId;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str6 = timelineResponse.txnStatus;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        String str11 = str;
        String str12 = str2;
        PayeeDetails payeeDetails2 = payeeDetails;
        List list4 = list3;
        return timelineResponse.copy(list, list2, list4, payerDetails, payeeDetails2, str11, str12, str9, str10, str7, str8);
    }

    public final List<Cta> component1() {
        return this.ctaList;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public final List<Message> component2() {
        return this.messageList;
    }

    public final List<TimelineDetail> component3() {
        return this.timeline;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PayerDetails getPayerDetails() {
        return this.payerDetails;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PayeeDetails getPayeeDetails() {
        return this.payeeDetails;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRc() {
        return this.rc;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    public final TimelineResponse copy(List<Cta> ctaList, List<Message> messageList, List<TimelineDetail> timeline, PayerDetails payerDetails, PayeeDetails payeeDetails, String amount, String rc2, String requestId, String rrn, String txnId, String txnStatus) {
        return new TimelineResponse(ctaList, messageList, timeline, payerDetails, payeeDetails, amount, rc2, requestId, rrn, txnId, txnStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimelineResponse)) {
            return false;
        }
        TimelineResponse timelineResponse = (TimelineResponse) other;
        return Intrinsics.areEqual(this.ctaList, timelineResponse.ctaList) && Intrinsics.areEqual(this.messageList, timelineResponse.messageList) && Intrinsics.areEqual(this.timeline, timelineResponse.timeline) && Intrinsics.areEqual(this.payerDetails, timelineResponse.payerDetails) && Intrinsics.areEqual(this.payeeDetails, timelineResponse.payeeDetails) && Intrinsics.areEqual(this.amount, timelineResponse.amount) && Intrinsics.areEqual(this.rc, timelineResponse.rc) && Intrinsics.areEqual(this.requestId, timelineResponse.requestId) && Intrinsics.areEqual(this.rrn, timelineResponse.rrn) && Intrinsics.areEqual(this.txnId, timelineResponse.txnId) && Intrinsics.areEqual(this.txnStatus, timelineResponse.txnStatus);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final List<Cta> getCtaList() {
        return this.ctaList;
    }

    public final List<Message> getMessageList() {
        return this.messageList;
    }

    public final PayeeDetails getPayeeDetails() {
        return this.payeeDetails;
    }

    public final PayerDetails getPayerDetails() {
        return this.payerDetails;
    }

    public final String getRc() {
        return this.rc;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final List<TimelineDetail> getTimeline() {
        return this.timeline;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getTxnStatus() {
        return this.txnStatus;
    }

    public int hashCode() {
        List<Cta> list = this.ctaList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Message> list2 = this.messageList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<TimelineDetail> list3 = this.timeline;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        PayerDetails payerDetails = this.payerDetails;
        int iHashCode4 = (iHashCode3 + (payerDetails == null ? 0 : payerDetails.hashCode())) * 31;
        PayeeDetails payeeDetails = this.payeeDetails;
        int iHashCode5 = (iHashCode4 + (payeeDetails == null ? 0 : payeeDetails.hashCode())) * 31;
        String str = this.amount;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rc;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.requestId;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.rrn;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.txnId;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.txnStatus;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "TimelineResponse(ctaList=" + this.ctaList + ", messageList=" + this.messageList + ", timeline=" + this.timeline + ", payerDetails=" + this.payerDetails + ", payeeDetails=" + this.payeeDetails + ", amount=" + this.amount + ", rc=" + this.rc + ", requestId=" + this.requestId + ", rrn=" + this.rrn + ", txnId=" + this.txnId + ", txnStatus=" + this.txnStatus + ")";
    }

    public /* synthetic */ TimelineResponse(List list, List list2, List list3, PayerDetails payerDetails, PayeeDetails payeeDetails, String str, String str2, String str3, String str4, String str5, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? CollectionsKt.emptyList() : list, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list3, (i10 & 8) != 0 ? null : payerDetails, (i10 & 16) != 0 ? null : payeeDetails, (i10 & 32) != 0 ? null : str, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? null : str4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str6);
    }

    public TimelineResponse(List<Cta> list, List<Message> list2, List<TimelineDetail> list3, PayerDetails payerDetails, PayeeDetails payeeDetails, String str, String str2, String str3, String str4, String str5, String str6) {
        this.ctaList = list;
        this.messageList = list2;
        this.timeline = list3;
        this.payerDetails = payerDetails;
        this.payeeDetails = payeeDetails;
        this.amount = str;
        this.rc = str2;
        this.requestId = str3;
        this.rrn = str4;
        this.txnId = str5;
        this.txnStatus = str6;
    }
}
