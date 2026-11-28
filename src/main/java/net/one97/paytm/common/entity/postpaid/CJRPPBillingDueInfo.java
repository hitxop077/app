package net.one97.paytm.common.entity.postpaid;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/common/entity/postpaid/CJRPPBillingDueInfo;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "billDueText", "", "getBillDueText", "()Ljava/lang/String;", "setBillDueText", "(Ljava/lang/String;)V", "billDateText", "getBillDateText", "setBillDateText", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRPPBillingDueInfo extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("billDateText")
    private String billDateText;

    @SerializedName("billDueText")
    private String billDueText;

    public final String getBillDateText() {
        return this.billDateText;
    }

    public final String getBillDueText() {
        return this.billDueText;
    }

    public final void setBillDateText(String str) {
        this.billDateText = str;
    }

    public final void setBillDueText(String str) {
        this.billDueText = str;
    }
}
