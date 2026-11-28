package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Io.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\\\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b'\u0010\u0013¨\u0006("}, d2 = {"LIo/JQAVH;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "status", SDKConstants.SEQUENCE_NUMBER, "respCode", "respMessage", "", "LIo/HicDZW;", "mandateItemList", "renewableMandate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)LIo/JQAVH;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getSeqNo", "getRespCode", "getRespMessage", "Ljava/util/List;", "getMandateItemList", "getRenewableMandate", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MandateListResponseModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("mandates")
    private final List<MandateItem> mandateItemList;

    @SerializedName("renewalMandates")
    private final List<MandateItem> renewableMandate;

    @SerializedName(alternate = {"responseCode"}, value = "respCode")
    private final String respCode;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName(SDKConstants.SEQUENCE_NUMBER)
    private final String seqNo;

    @SerializedName("status")
    private final String status;

    public MandateListResponseModelPlugin() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MandateListResponseModelPlugin copy$default(MandateListResponseModelPlugin mandateListResponseModelPlugin, String str, String str2, String str3, String str4, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mandateListResponseModelPlugin.status;
        }
        if ((i10 & 2) != 0) {
            str2 = mandateListResponseModelPlugin.seqNo;
        }
        if ((i10 & 4) != 0) {
            str3 = mandateListResponseModelPlugin.respCode;
        }
        if ((i10 & 8) != 0) {
            str4 = mandateListResponseModelPlugin.respMessage;
        }
        if ((i10 & 16) != 0) {
            list = mandateListResponseModelPlugin.mandateItemList;
        }
        if ((i10 & 32) != 0) {
            list2 = mandateListResponseModelPlugin.renewableMandate;
        }
        List list3 = list;
        List list4 = list2;
        return mandateListResponseModelPlugin.copy(str, str2, str3, str4, list3, list4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    public final List<MandateItem> component5() {
        return this.mandateItemList;
    }

    public final List<MandateItem> component6() {
        return this.renewableMandate;
    }

    public final MandateListResponseModelPlugin copy(String status, String seqNo, String respCode, String respMessage, List<MandateItem> mandateItemList, List<MandateItem> renewableMandate) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        return new MandateListResponseModelPlugin(status, seqNo, respCode, respMessage, mandateItemList, renewableMandate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandateListResponseModelPlugin)) {
            return false;
        }
        MandateListResponseModelPlugin mandateListResponseModelPlugin = (MandateListResponseModelPlugin) other;
        return Intrinsics.areEqual(this.status, mandateListResponseModelPlugin.status) && Intrinsics.areEqual(this.seqNo, mandateListResponseModelPlugin.seqNo) && Intrinsics.areEqual(this.respCode, mandateListResponseModelPlugin.respCode) && Intrinsics.areEqual(this.respMessage, mandateListResponseModelPlugin.respMessage) && Intrinsics.areEqual(this.mandateItemList, mandateListResponseModelPlugin.mandateItemList) && Intrinsics.areEqual(this.renewableMandate, mandateListResponseModelPlugin.renewableMandate);
    }

    public final List<MandateItem> getMandateItemList() {
        return this.mandateItemList;
    }

    public final List<MandateItem> getRenewableMandate() {
        return this.renewableMandate;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((this.status.hashCode() * 31) + this.seqNo.hashCode()) * 31) + this.respCode.hashCode()) * 31) + this.respMessage.hashCode()) * 31;
        List<MandateItem> list = this.mandateItemList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<MandateItem> list2 = this.renewableMandate;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "MandateListResponseModelPlugin(status=" + this.status + ", seqNo=" + this.seqNo + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", mandateItemList=" + this.mandateItemList + ", renewableMandate=" + this.renewableMandate + ")";
    }

    public /* synthetic */ MandateListResponseModelPlugin(String str, String str2, String str3, String str4, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : list2);
    }

    public MandateListResponseModelPlugin(String status, String seqNo, String respCode, String respMessage, List<MandateItem> list, List<MandateItem> list2) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(respCode, "respCode");
        Intrinsics.checkNotNullParameter(respMessage, "respMessage");
        this.status = status;
        this.seqNo = seqNo;
        this.respCode = respCode;
        this.respMessage = respMessage;
        this.mandateItemList = list;
        this.renewableMandate = list2;
    }
}
