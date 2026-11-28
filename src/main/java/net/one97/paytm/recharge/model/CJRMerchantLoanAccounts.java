package net.one97.paytm.recharge.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/recharge/model/CJRMerchantLoanAccounts;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "value", "", "Lnet/one97/paytm/recharge/model/CJRMerchantLoanAccountItem;", "accounts", "getAccounts", "()Ljava/util/List;", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMerchantLoanAccounts extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("accounts")
    private List<CJRMerchantLoanAccountItem> accounts;

    public final List<CJRMerchantLoanAccountItem> getAccounts() {
        return this.accounts;
    }
}
