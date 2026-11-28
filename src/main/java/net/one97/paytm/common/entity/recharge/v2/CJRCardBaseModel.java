package net.one97.paytm.common.entity.recharge.v2;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/common/entity/recharge/v2/CJRCardBaseModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "operatorIimageUrl", "", "getOperatorIimageUrl", "()Ljava/lang/String;", "setOperatorIimageUrl", "(Ljava/lang/String;)V", "operaterCardTypeImageUrl", "getOperaterCardTypeImageUrl", "setOperaterCardTypeImageUrl", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CJRCardBaseModel extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("operaterCardTypeImageUrl")
    private String operaterCardTypeImageUrl;

    @SerializedName("operatorIimageUrl")
    private String operatorIimageUrl;

    public final String getOperaterCardTypeImageUrl() {
        return this.operaterCardTypeImageUrl;
    }

    public final String getOperatorIimageUrl() {
        return this.operatorIimageUrl;
    }

    public final void setOperaterCardTypeImageUrl(String str) {
        this.operaterCardTypeImageUrl = str;
    }

    public final void setOperatorIimageUrl(String str) {
        this.operatorIimageUrl = str;
    }
}
