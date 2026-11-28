package p653vc;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: vc.GU39Hcg, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0006¨\u0006\u0019"}, d2 = {"Lvc/GU39Hcg;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lvc/HicDZW;", "response", "<init>", "(Lvc/HicDZW;)V", "component1", "()Lvc/HicDZW;", "copy", "(Lvc/HicDZW;)Lvc/GU39Hcg;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lvc/HicDZW;", "getResponse", "setResponse", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PaytmCoinsPassBookModel extends IJRPaytmDataModel implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("response")
    private ResponseModel response;

    public PaytmCoinsPassBookModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PaytmCoinsPassBookModel copy$default(PaytmCoinsPassBookModel paytmCoinsPassBookModel, ResponseModel responseModel, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            responseModel = paytmCoinsPassBookModel.response;
        }
        return paytmCoinsPassBookModel.copy(responseModel);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ResponseModel getResponse() {
        return this.response;
    }

    public final PaytmCoinsPassBookModel copy(ResponseModel response) {
        return new PaytmCoinsPassBookModel(response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PaytmCoinsPassBookModel) && Intrinsics.areEqual(this.response, ((PaytmCoinsPassBookModel) other).response);
    }

    public final ResponseModel getResponse() {
        return this.response;
    }

    public int hashCode() {
        ResponseModel responseModel = this.response;
        if (responseModel == null) {
            return 0;
        }
        return responseModel.hashCode();
    }

    public final void setResponse(ResponseModel responseModel) {
        this.response = responseModel;
    }

    public String toString() {
        return "PaytmCoinsPassBookModel(response=" + this.response + ")";
    }

    public /* synthetic */ PaytmCoinsPassBookModel(ResponseModel responseModel, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : responseModel);
    }

    public PaytmCoinsPassBookModel(ResponseModel responseModel) {
        this.response = responseModel;
    }
}
