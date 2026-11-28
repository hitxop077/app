package p045bc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: bc.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JF\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\u000e\"\u0004\b \u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010%R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lbc/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "status", "Lbc/MY3jR;", "data", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "errors", "<init>", "(Ljava/lang/Integer;Lbc/MY3jR;Ljava/util/ArrayList;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Lbc/MY3jR;", "component3", "()Ljava/util/ArrayList;", "copy", "(Ljava/lang/Integer;Lbc/MY3jR;Ljava/util/ArrayList;)Lbc/AAnYcst;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getStatus", "setStatus", "(Ljava/lang/Integer;)V", "Lbc/MY3jR;", "getData", "setData", "(Lbc/MY3jR;)V", "Ljava/util/ArrayList;", "getErrors", "setErrors", "(Ljava/util/ArrayList;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReferalResponse extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("data")
    private ReferalData data;

    @SerializedName("errors")
    private ArrayList<Object> errors;

    @SerializedName("status")
    private Integer status;

    public ReferalResponse() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReferalResponse copy$default(ReferalResponse referalResponse, Integer num, ReferalData referalData, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = referalResponse.status;
        }
        if ((i10 & 2) != 0) {
            referalData = referalResponse.data;
        }
        if ((i10 & 4) != 0) {
            arrayList = referalResponse.errors;
        }
        return referalResponse.copy(num, referalData, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ReferalData getData() {
        return this.data;
    }

    public final ArrayList<Object> component3() {
        return this.errors;
    }

    public final ReferalResponse copy(Integer status, ReferalData data, ArrayList<Object> errors) {
        return new ReferalResponse(status, data, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferalResponse)) {
            return false;
        }
        ReferalResponse referalResponse = (ReferalResponse) other;
        return Intrinsics.areEqual(this.status, referalResponse.status) && Intrinsics.areEqual(this.data, referalResponse.data) && Intrinsics.areEqual(this.errors, referalResponse.errors);
    }

    public final ReferalData getData() {
        return this.data;
    }

    public final ArrayList<Object> getErrors() {
        return this.errors;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        Integer num = this.status;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        ReferalData referalData = this.data;
        int iHashCode2 = (iHashCode + (referalData == null ? 0 : referalData.hashCode())) * 31;
        ArrayList<Object> arrayList = this.errors;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setData(ReferalData referalData) {
        this.data = referalData;
    }

    public final void setErrors(ArrayList<Object> arrayList) {
        this.errors = arrayList;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public String toString() {
        return "ReferalResponse(status=" + this.status + ", data=" + this.data + ", errors=" + this.errors + ")";
    }

    public /* synthetic */ ReferalResponse(Integer num, ReferalData referalData, ArrayList arrayList, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : referalData, (i10 & 4) != 0 ? null : arrayList);
    }

    public ReferalResponse(Integer num, ReferalData referalData, ArrayList<Object> arrayList) {
        this.status = num;
        this.data = referalData;
        this.errors = arrayList;
    }
}
