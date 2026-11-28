package net.one97.paytm.recharge.model.v4;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001c\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006J\u001c\u0010\f\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R \u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRProductsItemMap;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "productHashMap", "Ljava/util/HashMap;", "", "setProductHashMap", "", Item.CTA_URL_TYPE_MAP, "getProductHashMap", "parseResponse", "response", "gson", "Lcom/google/gson/Gson;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRProductsItemMap extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("productHashMap")
    private HashMap<String, String> productHashMap;

    public final HashMap<String, String> getProductHashMap() {
        return this.productHashMap;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String response, Gson gson) throws Exception {
        HashMap<String, String> map;
        if (gson != null) {
            try {
                map = (HashMap) gson.fromJson(response, (Class) new HashMap().getClass());
            } catch (JsonParseException e10) {
                e10.getMessage();
                IJRPaytmDataModel response2 = super.parseResponse(response, gson);
                Intrinsics.checkNotNullExpressionValue(response2, "parseResponse(...)");
                return response2;
            }
        } else {
            map = null;
        }
        CJRProductsItemMap cJRProductsItemMap = new CJRProductsItemMap();
        cJRProductsItemMap.productHashMap = map;
        return cJRProductsItemMap;
    }

    public final void setProductHashMap(HashMap<String, String> map) {
        this.productHashMap = map;
    }
}
