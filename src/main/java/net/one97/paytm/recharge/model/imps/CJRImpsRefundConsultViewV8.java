package net.one97.paytm.recharge.model.imps;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001e\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u001f\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R \u0010%\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R \u0010(\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010+R \u0010,\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0010\"\u0004\b.\u0010+R \u0010/\u001a\u0004\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001e\u00105\u001a\u0002068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010;\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010@\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010A\u001a\u0002068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00108\"\u0004\bC\u0010:¨\u0006D"}, d2 = {"Lnet/one97/paytm/recharge/model/imps/CJRImpsRefundConsultViewV8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "walletView", "Lnet/one97/paytm/recharge/model/imps/CJRWalletViewV8;", "getWalletView", "()Lnet/one97/paytm/recharge/model/imps/CJRWalletViewV8;", "otherRefundConsultView", "", "Lnet/one97/paytm/recharge/model/imps/CJRRefundConsultViewV8;", "getOtherRefundConsultView", "()Ljava/util/List;", "securityId", "", "getSecurityId", "()Ljava/lang/String;", "usedPaymentSource", "Ljava/util/HashMap;", "", "getUsedPaymentSource", "()Ljava/util/HashMap;", "setUsedPaymentSource", "(Ljava/util/HashMap;)V", "refundAmount", "", "getRefundAmount", "()Ljava/lang/Double;", "setRefundAmount", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "orgSelectedRefundAccount", "Lnet/one97/paytm/recharge/model/imps/CJRRefundAllocatedInfoV8;", "getOrgSelectedRefundAccount", "()Lnet/one97/paytm/recharge/model/imps/CJRRefundAllocatedInfoV8;", "setOrgSelectedRefundAccount", "(Lnet/one97/paytm/recharge/model/imps/CJRRefundAllocatedInfoV8;)V", "locallySelectedRefundAccount", "getLocallySelectedRefundAccount", "setLocallySelectedRefundAccount", "orderId", "getOrderId", "setOrderId", "(Ljava/lang/String;)V", "cancelUrl", "getCancelUrl", "setCancelUrl", "orderSummary", "Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "getOrderSummary", "()Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;", "setOrderSummary", "(Lnet/one97/paytm/common/entity/shopping/CJROrderSummary;)V", "selectedIndex", "", "getSelectedIndex", "()I", "setSelectedIndex", "(I)V", "status", "getStatus", "()Ljava/lang/Integer;", "setStatus", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "orgSelectedRefundAccountIndex", "getOrgSelectedRefundAccountIndex", "setOrgSelectedRefundAccountIndex", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRImpsRefundConsultViewV8 extends IJRPaytmDataModel {

    @SerializedName("cancelUrl")
    private String cancelUrl;

    @SerializedName("locallySelectedRefundAccount")
    private CJRRefundAllocatedInfoV8 locallySelectedRefundAccount;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("orderSummary")
    private CJROrderSummary orderSummary;

    @SerializedName("orgSelectedRefundAccount")
    private CJRRefundAllocatedInfoV8 orgSelectedRefundAccount;

    @SerializedName("refundConsultViews")
    private final List<CJRRefundConsultViewV8> otherRefundConsultView;

    @SerializedName("refundAmount")
    private Double refundAmount;

    @SerializedName("securityId")
    private final String securityId;

    @SerializedName("walletView")
    private final CJRWalletViewV8 walletView;

    @SerializedName("usedPaymentSource")
    private HashMap<String, Boolean> usedPaymentSource = new HashMap<>();

    @SerializedName("selectedIndex")
    private int selectedIndex = -1;

    @SerializedName("status")
    private Integer status = -1;

    @SerializedName("orgSelectedRefundAccountIndex")
    private int orgSelectedRefundAccountIndex = -1;

    public final String getCancelUrl() {
        return this.cancelUrl;
    }

    public final CJRRefundAllocatedInfoV8 getLocallySelectedRefundAccount() {
        return this.locallySelectedRefundAccount;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final CJROrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    public final CJRRefundAllocatedInfoV8 getOrgSelectedRefundAccount() {
        return this.orgSelectedRefundAccount;
    }

    public final int getOrgSelectedRefundAccountIndex() {
        return this.orgSelectedRefundAccountIndex;
    }

    public final List<CJRRefundConsultViewV8> getOtherRefundConsultView() {
        return this.otherRefundConsultView;
    }

    public final Double getRefundAmount() {
        return this.refundAmount;
    }

    public final String getSecurityId() {
        return this.securityId;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final HashMap<String, Boolean> getUsedPaymentSource() {
        return this.usedPaymentSource;
    }

    public final CJRWalletViewV8 getWalletView() {
        return this.walletView;
    }

    public final void setCancelUrl(String str) {
        this.cancelUrl = str;
    }

    public final void setLocallySelectedRefundAccount(CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV8) {
        this.locallySelectedRefundAccount = cJRRefundAllocatedInfoV8;
    }

    public final void setOrderId(String str) {
        this.orderId = str;
    }

    public final void setOrderSummary(CJROrderSummary cJROrderSummary) {
        this.orderSummary = cJROrderSummary;
    }

    public final void setOrgSelectedRefundAccount(CJRRefundAllocatedInfoV8 cJRRefundAllocatedInfoV8) {
        this.orgSelectedRefundAccount = cJRRefundAllocatedInfoV8;
    }

    public final void setOrgSelectedRefundAccountIndex(int i10) {
        this.orgSelectedRefundAccountIndex = i10;
    }

    public final void setRefundAmount(Double d10) {
        this.refundAmount = d10;
    }

    public final void setSelectedIndex(int i10) {
        this.selectedIndex = i10;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setUsedPaymentSource(HashMap<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.usedPaymentSource = map;
    }
}
