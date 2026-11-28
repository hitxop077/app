package net.one97.paytm.recharge.model.rechargeutility;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lnet/one97/paytm/recharge/model/rechargeutility/CJRRechargeHomePageItem;", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "<init>", "()V", "verifyResponse", "Lnet/one97/paytm/common/entity/CJRRechargeCart;", "getVerifyResponse", "()Lnet/one97/paytm/common/entity/CJRRechargeCart;", "setVerifyResponse", "(Lnet/one97/paytm/common/entity/CJRRechargeCart;)V", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRechargeHomePageItem extends CJRHomePageItem {

    @SerializedName("verifyResponse")
    private CJRRechargeCart verifyResponse;

    public final CJRRechargeCart getVerifyResponse() {
        return this.verifyResponse;
    }

    public final void setVerifyResponse(CJRRechargeCart cJRRechargeCart) {
        this.verifyResponse = cJRRechargeCart;
    }
}
