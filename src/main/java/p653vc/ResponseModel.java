package p653vc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: vc.HicDZW, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010&R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lvc/HicDZW;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lvc/JQAVH;", "result", "Ljava/util/ArrayList;", "Lvc/N1vNRFSd;", "loyaltyPoints", "Lvc/W7Cnq5;", "paginator", "<init>", "(Lvc/JQAVH;Ljava/util/ArrayList;Lvc/W7Cnq5;)V", "component1", "()Lvc/JQAVH;", "component2", "()Ljava/util/ArrayList;", "component3", "()Lvc/W7Cnq5;", "copy", "(Lvc/JQAVH;Ljava/util/ArrayList;Lvc/W7Cnq5;)Lvc/HicDZW;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lvc/JQAVH;", "getResult", "setResult", "(Lvc/JQAVH;)V", "Ljava/util/ArrayList;", "getLoyaltyPoints", "setLoyaltyPoints", "(Ljava/util/ArrayList;)V", "Lvc/W7Cnq5;", "getPaginator", "setPaginator", "(Lvc/W7Cnq5;)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ResponseModel extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("loyaltyPoints")
    private ArrayList<N1vNRFSd> loyaltyPoints;

    @SerializedName("paginator")
    private PaginatorModel paginator;

    @SerializedName("result")
    private ResultModel result;

    public ResponseModel() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResponseModel copy$default(ResponseModel responseModel, ResultModel resultModel, ArrayList arrayList, PaginatorModel paginatorModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            resultModel = responseModel.result;
        }
        if ((i10 & 2) != 0) {
            arrayList = responseModel.loyaltyPoints;
        }
        if ((i10 & 4) != 0) {
            paginatorModel = responseModel.paginator;
        }
        return responseModel.copy(resultModel, arrayList, paginatorModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResultModel getResult() {
        return this.result;
    }

    public final ArrayList<N1vNRFSd> component2() {
        return this.loyaltyPoints;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaginatorModel getPaginator() {
        return this.paginator;
    }

    public final ResponseModel copy(ResultModel result, ArrayList<N1vNRFSd> loyaltyPoints, PaginatorModel paginator) {
        return new ResponseModel(result, loyaltyPoints, paginator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResponseModel)) {
            return false;
        }
        ResponseModel responseModel = (ResponseModel) other;
        return Intrinsics.areEqual(this.result, responseModel.result) && Intrinsics.areEqual(this.loyaltyPoints, responseModel.loyaltyPoints) && Intrinsics.areEqual(this.paginator, responseModel.paginator);
    }

    public final ArrayList<N1vNRFSd> getLoyaltyPoints() {
        return this.loyaltyPoints;
    }

    public final PaginatorModel getPaginator() {
        return this.paginator;
    }

    public final ResultModel getResult() {
        return this.result;
    }

    public int hashCode() {
        ResultModel resultModel = this.result;
        int iHashCode = (resultModel == null ? 0 : resultModel.hashCode()) * 31;
        ArrayList<N1vNRFSd> arrayList = this.loyaltyPoints;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        PaginatorModel paginatorModel = this.paginator;
        return iHashCode2 + (paginatorModel != null ? paginatorModel.hashCode() : 0);
    }

    public final void setLoyaltyPoints(ArrayList<N1vNRFSd> arrayList) {
        this.loyaltyPoints = arrayList;
    }

    public final void setPaginator(PaginatorModel paginatorModel) {
        this.paginator = paginatorModel;
    }

    public final void setResult(ResultModel resultModel) {
        this.result = resultModel;
    }

    public String toString() {
        return "ResponseModel(result=" + this.result + ", loyaltyPoints=" + this.loyaltyPoints + ", paginator=" + this.paginator + ")";
    }

    public /* synthetic */ ResponseModel(ResultModel resultModel, ArrayList arrayList, PaginatorModel paginatorModel, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : resultModel, (i10 & 2) != 0 ? null : arrayList, (i10 & 4) != 0 ? null : paginatorModel);
    }

    public ResponseModel(ResultModel resultModel, ArrayList<N1vNRFSd> arrayList, PaginatorModel paginatorModel) {
        this.result = resultModel;
        this.loyaltyPoints = arrayList;
        this.paginator = paginatorModel;
    }
}
