package net.one97.paytm.common.entity.chat.moneytransfer;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/BankChatPayeeUser;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "identifier", "", Constants.EVENTS_BANK_NAME, HicDZW.KEY_ACC_REF_ID, "maskedAccNo", "name", "mobileNo", "bankLogoUrl", "ifsc", "displayName", "displayPicture", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBankName", "()Ljava/lang/String;", "getAccRefId", "getMaskedAccNo", "getName", "getMobileNo", "getBankLogoUrl", "getIfsc", "toMTSDKTransferDetail", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankChatPayeeUser extends ChatPayeeUser {

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private final String accRefId;

    @SerializedName("bankLogoUrl")
    private final String bankLogoUrl;

    @SerializedName(Constants.EVENTS_BANK_NAME)
    private final String bankName;

    @SerializedName("ifsc")
    private final String ifsc;

    @SerializedName("maskedAccNo")
    private final String maskedAccNo;

    @SerializedName("mobileNo")
    private final String mobileNo;

    @SerializedName("name")
    private final String name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankChatPayeeUser(String identifier, String bankName, String accRefId, String maskedAccNo, String str, String str2, String str3, String str4, String str5, String str6) {
        super(ChatUserType.BANK, identifier, str5, str6);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(maskedAccNo, "maskedAccNo");
        this.bankName = bankName;
        this.accRefId = accRefId;
        this.maskedAccNo = maskedAccNo;
        this.name = str;
        this.mobileNo = str2;
        this.bankLogoUrl = str3;
        this.ifsc = str4;
    }

    public final String getAccRefId() {
        return this.accRefId;
    }

    public final String getBankLogoUrl() {
        return this.bankLogoUrl;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getMaskedAccNo() {
        return this.maskedAccNo;
    }

    public final String getMobileNo() {
        return this.mobileNo;
    }

    public final String getName() {
        return this.name;
    }

    @Override // net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser
    public MTSDKTransferDetail toMTSDKTransferDetail() {
        return new MTSDKTransferDetail(2, null, null, null, null, null, null, getIdentifier(), null, null, 894, null);
    }

    public String toString() {
        return "BankChatPayeeUser( identifier=" + getIdentifier() + ", type=" + getType() + ", bankName=" + this.bankName + ", accRefId=" + this.accRefId + ", maskedAccNo=" + this.maskedAccNo + ", name=" + this.name + ", mobileNo=" + this.mobileNo + ", bankLogoUrl=" + this.bankLogoUrl + ", ifsc=" + this.ifsc + ", displayName=" + getDisplayName() + ", displayPicture=" + getDisplayPicture() + ")";
    }
}
