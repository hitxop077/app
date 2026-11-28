package Nd;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w extends CJRDataModelItem {
    public static final int $stable = 8;
    private String rawResponse;

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        String name = LNd998w.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final String getRawResponse() {
        return this.rawResponse;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) {
        this.rawResponse = str;
        return this;
    }

    public final void setRawResponse(String str) {
        this.rawResponse = str;
    }
}
