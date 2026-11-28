package net.one97.paytm.recharge.model.automatic;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionListModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "subscriptionModelArrayList", "Ljava/util/ArrayList;", "Lnet/one97/paytm/recharge/model/automatic/CJRAutomaticSubscriptionItemModel;", "getSubscriptionModelArrayList", "()Ljava/util/ArrayList;", "setSubscriptionModelArrayList", "(Ljava/util/ArrayList;)V", "parseResponse", "jsonString", "", "gson", "Lcom/google/gson/Gson;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRAutomaticSubscriptionListModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("subscriptionModelArrayList")
    private ArrayList<CJRAutomaticSubscriptionItemModel> subscriptionModelArrayList = new ArrayList<>();

    public final ArrayList<CJRAutomaticSubscriptionItemModel> getSubscriptionModelArrayList() {
        return this.subscriptionModelArrayList;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String jsonString, Gson gson) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Object objFromJson = gson.fromJson(jsonString, new TypeToken<ArrayList<CJRAutomaticSubscriptionItemModel>>() { // from class: net.one97.paytm.recharge.model.automatic.CJRAutomaticSubscriptionListModel$parseResponse$modelList$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        CJRAutomaticSubscriptionListModel cJRAutomaticSubscriptionListModel = new CJRAutomaticSubscriptionListModel();
        cJRAutomaticSubscriptionListModel.subscriptionModelArrayList = (ArrayList) objFromJson;
        return cJRAutomaticSubscriptionListModel;
    }

    public final void setSubscriptionModelArrayList(ArrayList<CJRAutomaticSubscriptionItemModel> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.subscriptionModelArrayList = arrayList;
    }
}
