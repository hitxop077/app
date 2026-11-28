package p475pg;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J \u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0012Jp\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u001cJ\u001a\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0012R*\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b*\u0010\u0012R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010+\u001a\u0004\b\n\u0010\u0019\"\u0004\b,\u0010-R\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010+\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u0010-R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00100\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u00103R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010%\u001a\u0004\b4\u0010\u0012\"\u0004\b5\u00106¨\u00067"}, d2 = {"Lpg/PGzD6265;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "pspID", "smsText", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "vmnList", "stateToken", "", "isSmsSent", "verifyTop6SentCheck", "", "statusAPIResponseReceived", "statusAPIDetailResponse", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "()Ljava/util/ArrayList;", "component4", "component5", "()Z", "component6", "component7", "()I", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;ZZILjava/lang/String;)Lpg/PGzD6265;", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPspID", "getSmsText", "Ljava/util/ArrayList;", "getVmnList", "getStateToken", "Z", "setSmsSent", "(Z)V", "getVerifyTop6SentCheck", "setVerifyTop6SentCheck", "I", "getStatusAPIResponseReceived", "setStatusAPIResponseReceived", "(I)V", "getStatusAPIDetailResponse", "setStatusAPIDetailResponse", "(Ljava/lang/String;)V", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PGzD6265 extends IJRPaytmDataModel {
    public static final int $stable = 8;
    private boolean isSmsSent;

    /* JADX INFO: renamed from: pspID, reason: from kotlin metadata and from toString */
    @SerializedName("psp_id")
    private final String psp_id;

    @SerializedName("sms_text")
    private final String smsText;

    /* JADX INFO: renamed from: stateToken, reason: from kotlin metadata and from toString */
    @SerializedName("state_token")
    private final String state_token;
    private String statusAPIDetailResponse;
    private int statusAPIResponseReceived;
    private boolean verifyTop6SentCheck;

    @SerializedName("vmn_list")
    private final ArrayList<String> vmnList;

    public /* synthetic */ PGzD6265(String str, String str2, ArrayList arrayList, String str3, boolean z10, boolean z11, int i10, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, arrayList, str3, (i11 & 16) != 0 ? false : z10, z11, (i11 & 64) != 0 ? 0 : i10, str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PGzD6265 copy$default(PGzD6265 pGzD6265, String str, String str2, ArrayList arrayList, String str3, boolean z10, boolean z11, int i10, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pGzD6265.psp_id;
        }
        if ((i11 & 2) != 0) {
            str2 = pGzD6265.smsText;
        }
        if ((i11 & 4) != 0) {
            arrayList = pGzD6265.vmnList;
        }
        if ((i11 & 8) != 0) {
            str3 = pGzD6265.state_token;
        }
        if ((i11 & 16) != 0) {
            z10 = pGzD6265.isSmsSent;
        }
        if ((i11 & 32) != 0) {
            z11 = pGzD6265.verifyTop6SentCheck;
        }
        if ((i11 & 64) != 0) {
            i10 = pGzD6265.statusAPIResponseReceived;
        }
        if ((i11 & 128) != 0) {
            str4 = pGzD6265.statusAPIDetailResponse;
        }
        int i12 = i10;
        String str5 = str4;
        boolean z12 = z10;
        boolean z13 = z11;
        return pGzD6265.copy(str, str2, arrayList, str3, z12, z13, i12, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPsp_id() {
        return this.psp_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSmsText() {
        return this.smsText;
    }

    public final ArrayList<String> component3() {
        return this.vmnList;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getState_token() {
        return this.state_token;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsSmsSent() {
        return this.isSmsSent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getVerifyTop6SentCheck() {
        return this.verifyTop6SentCheck;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getStatusAPIResponseReceived() {
        return this.statusAPIResponseReceived;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatusAPIDetailResponse() {
        return this.statusAPIDetailResponse;
    }

    public final PGzD6265 copy(String pspID, String smsText, ArrayList<String> vmnList, String stateToken, boolean isSmsSent, boolean verifyTop6SentCheck, int statusAPIResponseReceived, String statusAPIDetailResponse) {
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        Intrinsics.checkNotNullParameter(smsText, "smsText");
        Intrinsics.checkNotNullParameter(vmnList, "vmnList");
        Intrinsics.checkNotNullParameter(stateToken, "stateToken");
        Intrinsics.checkNotNullParameter(statusAPIDetailResponse, "statusAPIDetailResponse");
        return new PGzD6265(pspID, smsText, vmnList, stateToken, isSmsSent, verifyTop6SentCheck, statusAPIResponseReceived, statusAPIDetailResponse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PGzD6265)) {
            return false;
        }
        PGzD6265 pGzD6265 = (PGzD6265) other;
        return Intrinsics.areEqual(this.psp_id, pGzD6265.psp_id) && Intrinsics.areEqual(this.smsText, pGzD6265.smsText) && Intrinsics.areEqual(this.vmnList, pGzD6265.vmnList) && Intrinsics.areEqual(this.state_token, pGzD6265.state_token) && this.isSmsSent == pGzD6265.isSmsSent && this.verifyTop6SentCheck == pGzD6265.verifyTop6SentCheck && this.statusAPIResponseReceived == pGzD6265.statusAPIResponseReceived && Intrinsics.areEqual(this.statusAPIDetailResponse, pGzD6265.statusAPIDetailResponse);
    }

    public final String getPspID() {
        return this.psp_id;
    }

    public final String getSmsText() {
        return this.smsText;
    }

    public final String getStateToken() {
        return this.state_token;
    }

    public final String getStatusAPIDetailResponse() {
        return this.statusAPIDetailResponse;
    }

    public final int getStatusAPIResponseReceived() {
        return this.statusAPIResponseReceived;
    }

    public final boolean getVerifyTop6SentCheck() {
        return this.verifyTop6SentCheck;
    }

    public final ArrayList<String> getVmnList() {
        return this.vmnList;
    }

    public int hashCode() {
        return (((((((((((((this.psp_id.hashCode() * 31) + this.smsText.hashCode()) * 31) + this.vmnList.hashCode()) * 31) + this.state_token.hashCode()) * 31) + Boolean.hashCode(this.isSmsSent)) * 31) + Boolean.hashCode(this.verifyTop6SentCheck)) * 31) + Integer.hashCode(this.statusAPIResponseReceived)) * 31) + this.statusAPIDetailResponse.hashCode();
    }

    public final boolean isSmsSent() {
        return this.isSmsSent;
    }

    public final void setSmsSent(boolean z10) {
        this.isSmsSent = z10;
    }

    public final void setStatusAPIDetailResponse(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.statusAPIDetailResponse = str;
    }

    public final void setStatusAPIResponseReceived(int i10) {
        this.statusAPIResponseReceived = i10;
    }

    public final void setVerifyTop6SentCheck(boolean z10) {
        this.verifyTop6SentCheck = z10;
    }

    public String toString() {
        return "psp_id=" + this.psp_id + ", smsText=" + this.smsText + " vmn_list=" + this.vmnList + ", state_token=" + this.state_token + " isSmsSent: " + this.isSmsSent + ", verifyTop6SentCheck:" + this.verifyTop6SentCheck + ", statusAPIResponseReceived:" + this.statusAPIResponseReceived;
    }

    public PGzD6265(String pspID, String smsText, ArrayList<String> vmnList, String stateToken, boolean z10, boolean z11, int i10, String statusAPIDetailResponse) {
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        Intrinsics.checkNotNullParameter(smsText, "smsText");
        Intrinsics.checkNotNullParameter(vmnList, "vmnList");
        Intrinsics.checkNotNullParameter(stateToken, "stateToken");
        Intrinsics.checkNotNullParameter(statusAPIDetailResponse, "statusAPIDetailResponse");
        this.psp_id = pspID;
        this.smsText = smsText;
        this.vmnList = vmnList;
        this.state_token = stateToken;
        this.isSmsSent = z10;
        this.verifyTop6SentCheck = z11;
        this.statusAPIResponseReceived = i10;
        this.statusAPIDetailResponse = statusAPIDetailResponse;
    }
}
