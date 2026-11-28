package net.one97.paytm.common.entity.chat.moneytransfer;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/CustomerChatPayeeUser;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "identifier", "", "name", "mobileNo", "displayName", "displayPicture", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getMobileNo", "toMTSDKTransferDetail", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomerChatPayeeUser extends ChatPayeeUser {

    @SerializedName("mobileNo")
    private final String mobileNo;

    @SerializedName("name")
    private final String name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomerChatPayeeUser(String identifier, String str, String str2, String str3, String str4) {
        super(ChatUserType.CUSTOMER, identifier, str3, str4);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.name = str;
        this.mobileNo = str2;
    }

    public final String getMobileNo() {
        return this.mobileNo;
    }

    public final String getName() {
        return this.name;
    }

    @Override // net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser
    public MTSDKTransferDetail toMTSDKTransferDetail() {
        return new MTSDKTransferDetail(1, getIdentifier(), this.mobileNo, null, null, null, null, null, null, null, 1016, null);
    }

    public String toString() {
        return "CustomerChatPayeeUser( identifier=" + getIdentifier() + ", type=" + getType() + ", name=" + this.name + ", mobileNo=" + this.mobileNo + ", displayName=" + getDisplayName() + ", displayPicture=" + getDisplayPicture() + ")";
    }
}
