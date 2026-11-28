package net.one97.paytm.recharge.model;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRFrequentOrderList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRRechargeFrequentOrderList;", "Lnet/one97/paytm/common/entity/recharge/CJRFrequentOrderList;", "<init>", "()V", "parseResponse", "Lcom/paytm/network/model/IJRPaytmDataModel;", "jsonString", "", "gson", "Lcom/google/gson/Gson;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRechargeFrequentOrderList extends CJRFrequentOrderList {
    @Override // net.one97.paytm.common.entity.recharge.CJRFrequentOrderList, com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String jsonString, Gson gson) throws Exception {
        try {
            Intrinsics.checkNotNull(gson);
            CJRRechargeFrequentOrder[] cJRRechargeFrequentOrderArr = (CJRRechargeFrequentOrder[]) gson.fromJson(jsonString, CJRRechargeFrequentOrder[].class);
            if (cJRRechargeFrequentOrderArr != null) {
                setOrderList(ArraysKt.asList(cJRRechargeFrequentOrderArr));
                return this;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        IJRPaytmDataModel response = super.parseResponse(jsonString, gson);
        Intrinsics.checkNotNullExpressionValue(response, "parseResponse(...)");
        return response;
    }
}
