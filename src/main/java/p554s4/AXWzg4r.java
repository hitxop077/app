package p554s4;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AXWzg4r {
    public static final O5Z56VT6 eszJ2B0a(MPCChatChannel mPCChatChannel) {
        Intrinsics.checkNotNullParameter(mPCChatChannel, "<this>");
        ChatPayeeUser chatPayeeUser = mPCChatChannel.userPaymentInfo;
        String str = mPCChatChannel.phoneNumber;
        if (chatPayeeUser instanceof CustomerChatPayeeUser) {
            return new O5Z56VT6.RFQ3AA8(new CustIdDetails(((CustomerChatPayeeUser) chatPayeeUser).getIdentifier(), mPCChatChannel.channelName, null, null, null, str, 28, null));
        }
        if (chatPayeeUser instanceof MerchantChatPayeeUser) {
            return new O5Z56VT6.LNd998w(new MidDetails(((MerchantChatPayeeUser) chatPayeeUser).getIdentifier(), mPCChatChannel.channelName, null, null, null, str, 28, null));
        }
        if (chatPayeeUser instanceof VpaChatPayeeUser) {
            return new O5Z56VT6.XbU7b(new Jg4Z0Io9(((VpaChatPayeeUser) chatPayeeUser).getVpa(), mPCChatChannel.channelName, null, null, null, str, 28, null));
        }
        if (!(chatPayeeUser instanceof BankChatPayeeUser)) {
            if (str == null || str.length() == 0) {
                return null;
            }
            return new O5Z56VT6.AAnYcst(new ContactDetails(str, mPCChatChannel.channelName, null, null, null, 28, null));
        }
        String str2 = mPCChatChannel.channelName;
        BankChatPayeeUser bankChatPayeeUser = (BankChatPayeeUser) chatPayeeUser;
        String accRefId = bankChatPayeeUser.getAccRefId();
        String bankName = bankChatPayeeUser.getBankName();
        String ifsc = bankChatPayeeUser.getIfsc();
        if (ifsc == null) {
            ifsc = "";
        }
        return new O5Z56VT6.MY3jR(new BankDetails(str2, accRefId, bankName, ifsc, bankChatPayeeUser.getMaskedAccNo(), null, null, null, str, 224, null));
    }
}
