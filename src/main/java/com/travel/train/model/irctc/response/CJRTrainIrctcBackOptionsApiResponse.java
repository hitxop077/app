package com.travel.train.model.irctc.response;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.travel.train.model.CJRTrainStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/travel/train/model/irctc/response/CJRTrainIrctcBackOptionsApiResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "status", "Lcom/travel/train/model/CJRTrainStatus;", ScanNPayPaymentsConstants.BODY, "Lcom/travel/train/model/irctc/response/CJRIrctcBackOptionsBody;", "<init>", "(Lcom/travel/train/model/CJRTrainStatus;Lcom/travel/train/model/irctc/response/CJRIrctcBackOptionsBody;)V", "getStatus", "()Lcom/travel/train/model/CJRTrainStatus;", "getBody", "()Lcom/travel/train/model/irctc/response/CJRIrctcBackOptionsBody;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CJRTrainIrctcBackOptionsApiResponse extends IJRPaytmDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private final CJRIrctcBackOptionsBody body;

    @SerializedName("status")
    private final CJRTrainStatus status;

    public CJRTrainIrctcBackOptionsApiResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CJRTrainIrctcBackOptionsApiResponse copy$default(CJRTrainIrctcBackOptionsApiResponse cJRTrainIrctcBackOptionsApiResponse, CJRTrainStatus cJRTrainStatus, CJRIrctcBackOptionsBody cJRIrctcBackOptionsBody, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cJRTrainStatus = cJRTrainIrctcBackOptionsApiResponse.status;
        }
        if ((i10 & 2) != 0) {
            cJRIrctcBackOptionsBody = cJRTrainIrctcBackOptionsApiResponse.body;
        }
        return cJRTrainIrctcBackOptionsApiResponse.copy(cJRTrainStatus, cJRIrctcBackOptionsBody);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CJRTrainStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CJRIrctcBackOptionsBody getBody() {
        return this.body;
    }

    public final CJRTrainIrctcBackOptionsApiResponse copy(CJRTrainStatus status, CJRIrctcBackOptionsBody body) {
        return new CJRTrainIrctcBackOptionsApiResponse(status, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRTrainIrctcBackOptionsApiResponse)) {
            return false;
        }
        CJRTrainIrctcBackOptionsApiResponse cJRTrainIrctcBackOptionsApiResponse = (CJRTrainIrctcBackOptionsApiResponse) other;
        return Intrinsics.areEqual(this.status, cJRTrainIrctcBackOptionsApiResponse.status) && Intrinsics.areEqual(this.body, cJRTrainIrctcBackOptionsApiResponse.body);
    }

    public final CJRIrctcBackOptionsBody getBody() {
        return this.body;
    }

    public final CJRTrainStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        CJRTrainStatus cJRTrainStatus = this.status;
        int iHashCode = (cJRTrainStatus == null ? 0 : cJRTrainStatus.hashCode()) * 31;
        CJRIrctcBackOptionsBody cJRIrctcBackOptionsBody = this.body;
        return iHashCode + (cJRIrctcBackOptionsBody != null ? cJRIrctcBackOptionsBody.hashCode() : 0);
    }

    public String toString() {
        return "CJRTrainIrctcBackOptionsApiResponse(status=" + this.status + ", body=" + this.body + ")";
    }

    public /* synthetic */ CJRTrainIrctcBackOptionsApiResponse(CJRTrainStatus cJRTrainStatus, CJRIrctcBackOptionsBody cJRIrctcBackOptionsBody, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : cJRTrainStatus, (i10 & 2) != 0 ? null : cJRIrctcBackOptionsBody);
    }

    public CJRTrainIrctcBackOptionsApiResponse(CJRTrainStatus cJRTrainStatus, CJRIrctcBackOptionsBody cJRIrctcBackOptionsBody) {
        this.status = cJRTrainStatus;
        this.body = cJRIrctcBackOptionsBody;
    }
}
