package net.one97.storefront.modal;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/modal/StringResponseModel;", "Lnet/one97/paytm/common/entity/CJRDataModelItem;", "<init>", "()V", "rawResponse", "", "getRawResponse", "()Ljava/lang/String;", "setRawResponse", "(Ljava/lang/String;)V", "getName", "parseResponse", "Lcom/paytm/network/model/IJRPaytmDataModel;", "response", "parser", "Lcom/google/gson/Gson;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StringResponseModel extends CJRDataModelItem {
    public static final int $stable = 8;
    private String rawResponse;

    @Override // net.one97.paytm.common.entity.CJRDataModelItem
    public String getName() {
        String name = StringResponseModel.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final String getRawResponse() {
        return this.rawResponse;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String response, Gson parser) {
        this.rawResponse = response;
        return this;
    }

    public final void setRawResponse(String str) {
        this.rawResponse = str;
    }
}
