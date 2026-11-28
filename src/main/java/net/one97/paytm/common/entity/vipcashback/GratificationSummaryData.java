package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/GratificationSummaryData;", "", "<init>", "()V", CJRQRScanResultModel.KEY_TOTAL_AMOUNT, "", "getTotalAmount", "()Ljava/lang/String;", "setTotalAmount", "(Ljava/lang/String;)V", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "getIcon", "setIcon", "message", "getMessage", "setMessage", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GratificationSummaryData {
    public static final int $stable = 8;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    private String icon;

    @SerializedName("message")
    private String message;

    @SerializedName(CJRQRScanResultModel.KEY_TOTAL_AMOUNT)
    private String totalAmount;

    public final String getIcon() {
        return this.icon;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTotalAmount() {
        return this.totalAmount;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setTotalAmount(String str) {
        this.totalAmount = str;
    }
}
