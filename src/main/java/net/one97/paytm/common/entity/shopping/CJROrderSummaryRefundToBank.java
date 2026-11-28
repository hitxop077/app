package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJROrderSummaryRefundToBank implements IJRDataModel {
    private static final long serialVersionUID = 1;

    @SerializedName("bankRefund")
    private boolean mBankRefundButtons;

    @SerializedName("message")
    private String mMessage;

    @SerializedName("title")
    private String mTitle;

    @SerializedName("walletGuId")
    private String mWalletGuid;

    public boolean getBankRefundButtons() {
        return this.mBankRefundButtons;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getWalletGuid() {
        return this.mWalletGuid;
    }
}
