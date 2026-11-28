package com.paytm.android.chat.data.models.users.payments;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/paytm/android/chat/data/models/users/payments/MobileNumberChatPayeeUser;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "identifier", "", "name", "displayName", "displayPicture", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "toMTSDKTransferDetail", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKTransferDetail;", "toString", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MobileNumberChatPayeeUser extends ChatPayeeUser {
    public static final int $stable = 8;
    private final String name;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileNumberChatPayeeUser(String identifier, String str, String str2, String str3) {
        super(ChatUserType.MOBILE_NUMBER, identifier, str2, str3);
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.name = str;
    }

    public final String getName() {
        return this.name;
    }

    @Override // net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser
    public MTSDKTransferDetail toMTSDKTransferDetail() {
        return new MTSDKTransferDetail(3, null, getIdentifier(), null, null, null, null, null, null, null, 1018, null);
    }

    public String toString() {
        return "MobileNumberChatPayeeUser( identifier=" + getIdentifier() + ", type=" + getType() + ", name=" + this.name + ", displayName=" + getDisplayName() + ", displayPicture=" + getDisplayPicture() + ")";
    }
}
