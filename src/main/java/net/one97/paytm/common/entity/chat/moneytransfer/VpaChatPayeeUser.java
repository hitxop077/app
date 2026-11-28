package net.one97.paytm.common.entity.chat.moneytransfer;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\t\u0010\u0015¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/VpaChatPayeeUser;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "identifier", "", "vpa", HicDZW.KEY_TXN_CATEGORY, "name", "mid", Constants.EVENTS_BANK_NAME, "isVerifiedMerchant", "", "displayName", "displayPicture", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getVpa", "()Ljava/lang/String;", "getTxnCategory", "getName", "getMid", "getBankName", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "toMTSDKTransferDetail", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VpaChatPayeeUser extends ChatPayeeUser {

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private final String bankName;

    @SerializedName("isVerifiedMerchant")
    private final Boolean isVerifiedMerchant;

    @SerializedName("mid")
    private final String mid;

    @SerializedName("name")
    private final String name;

    @SerializedName(HicDZW.KEY_TXN_CATEGORY)
    private final String txnCategory;

    @SerializedName("vpa")
    private final String vpa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VpaChatPayeeUser(String identifier, String vpa, String txnCategory, String str, String str2, String str3, Boolean bool, String str4, String str5) {
        super(ChatUserType.VPA, identifier, str4, str5);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(vpa, "vpa");
        Intrinsics.checkNotNullParameter(txnCategory, "txnCategory");
        this.vpa = vpa;
        this.txnCategory = txnCategory;
        this.name = str;
        this.mid = str2;
        this.bankName = str3;
        this.isVerifiedMerchant = bool;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTxnCategory() {
        return this.txnCategory;
    }

    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: isVerifiedMerchant, reason: from getter */
    public final Boolean getIsVerifiedMerchant() {
        return this.isVerifiedMerchant;
    }

    @Override // net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser
    public MTSDKTransferDetail toMTSDKTransferDetail() {
        return new MTSDKTransferDetail(4, null, null, null, getIdentifier(), null, null, null, null, null, 1006, null);
    }

    public String toString() {
        return "VpaChatPayeeUser( identifier=" + getIdentifier() + ", type=" + getType() + ", vpa=" + this.vpa + ", txnCategory=" + this.txnCategory + ", name=" + this.name + ", mid=" + this.mid + ", bankName=" + this.bankName + ", isVerifiedMerchant=" + this.isVerifiedMerchant + ", displayName=" + getDisplayName() + ", displayPicture=" + getDisplayPicture() + ")";
    }
}
