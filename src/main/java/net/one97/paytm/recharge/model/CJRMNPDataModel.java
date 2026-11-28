package net.one97.paytm.recharge.model;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.common.utils.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\r¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRMNPDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/recharge/common/utils/AfGFIA;", "data", "<init>", "(Lnet/one97/paytm/recharge/common/utils/AfGFIA;)V", "", "string", "Lcom/google/gson/Gson;", "gson", "parseResponse", "(Ljava/lang/String;Lcom/google/gson/Gson;)Lcom/paytm/network/model/IJRPaytmDataModel;", "component1", "()Lnet/one97/paytm/recharge/common/utils/AfGFIA;", "copy", "(Lnet/one97/paytm/recharge/common/utils/AfGFIA;)Lnet/one97/paytm/recharge/model/CJRMNPDataModel;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/recharge/common/utils/AfGFIA;", "getData", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRMNPDataModel extends IJRPaytmDataModel {

    @SerializedName("data")
    private final AfGFIA data;

    public CJRMNPDataModel() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CJRMNPDataModel copy$default(CJRMNPDataModel cJRMNPDataModel, AfGFIA afGFIA, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            afGFIA = cJRMNPDataModel.data;
        }
        return cJRMNPDataModel.copy(afGFIA);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AfGFIA getData() {
        return this.data;
    }

    public final CJRMNPDataModel copy(AfGFIA data) {
        return new CJRMNPDataModel(data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CJRMNPDataModel) && Intrinsics.areEqual(this.data, ((CJRMNPDataModel) other).data);
    }

    public final AfGFIA getData() {
        return this.data;
    }

    public int hashCode() {
        AfGFIA afGFIA = this.data;
        if (afGFIA == null) {
            return 0;
        }
        return afGFIA.hashCode();
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String string, Gson gson) {
        return new CJRMNPDataModel(gson != null ? (AfGFIA) gson.fromJson(string, AfGFIA.class) : null);
    }

    public String toString() {
        return "CJRMNPDataModel(data=" + this.data + ")";
    }

    public CJRMNPDataModel(AfGFIA afGFIA) {
        this.data = afGFIA;
    }

    public /* synthetic */ CJRMNPDataModel(AfGFIA afGFIA, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : afGFIA);
    }
}
