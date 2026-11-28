package p464p4;

import androidx.recyclerview.widget.JQAVH;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(com.paytm.android.pd.tomobilenew.viewmodels.MY3jR oldItem, com.paytm.android.pd.tomobilenew.viewmodels.MY3jR newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) && (newItem instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR)) {
            return Intrinsics.areEqual(((com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) oldItem).eszJ2B0a().getMpcChatChannel().channelUrl, ((com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) newItem).eszJ2B0a().getMpcChatChannel().channelUrl);
        }
        if ((oldItem instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst) && (newItem instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst)) {
            com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst aAnYcst = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst) oldItem;
            com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst aAnYcst2 = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst) newItem;
            if (Intrinsics.areEqual(aAnYcst.aXYSYCVY(), aAnYcst2.aXYSYCVY()) && Intrinsics.areEqual(aAnYcst.eszJ2B0a(), aAnYcst2.eszJ2B0a())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(com.paytm.android.pd.tomobilenew.viewmodels.MY3jR oldItem, com.paytm.android.pd.tomobilenew.viewmodels.MY3jR newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (!(oldItem instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) || !(newItem instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR)) {
            if ((oldItem instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst) && (newItem instanceof com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst)) {
                com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst aAnYcst = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst) oldItem;
                com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst aAnYcst2 = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst) newItem;
                if (Intrinsics.areEqual(aAnYcst.aXYSYCVY(), aAnYcst2.aXYSYCVY()) && Intrinsics.areEqual(aAnYcst.eszJ2B0a(), aAnYcst2.eszJ2B0a())) {
                    return true;
                }
            }
            return false;
        }
        com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) oldItem;
        ChatPayeeUser chatPayeeUser = c1149MY3jR.eszJ2B0a().getMpcChatChannel().userPaymentInfo;
        com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR2 = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) newItem;
        ChatPayeeUser chatPayeeUser2 = c1149MY3jR2.eszJ2B0a().getMpcChatChannel().userPaymentInfo;
        if (c1149MY3jR.eszJ2B0a().isBusinessProfile() != c1149MY3jR2.eszJ2B0a().isBusinessProfile() || c1149MY3jR.eszJ2B0a().getApplyBlur() != c1149MY3jR2.eszJ2B0a().getApplyBlur() || c1149MY3jR.eszJ2B0a().getShowVerifiedTick() != c1149MY3jR2.eszJ2B0a().getShowVerifiedTick() || c1149MY3jR.eszJ2B0a().getShowVerifiedNameInTitle() != c1149MY3jR2.eszJ2B0a().getShowVerifiedNameInTitle() || c1149MY3jR.eszJ2B0a().getShowSubtitle() != c1149MY3jR2.eszJ2B0a().getShowSubtitle() || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getIdentifierLine(), c1149MY3jR2.eszJ2B0a().getIdentifierLine()) || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getPreviewTextAndDate(), c1149MY3jR2.eszJ2B0a().getPreviewTextAndDate()) || c1149MY3jR.eszJ2B0a().getRecentListPosition() != c1149MY3jR2.eszJ2B0a().getRecentListPosition() || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().channelUrl, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().channelUrl) || c1149MY3jR.eszJ2B0a().getMpcChatChannel().isMute != c1149MY3jR2.eszJ2B0a().getMpcChatChannel().isMute || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().subtitle, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().subtitle) || c1149MY3jR.eszJ2B0a().getMpcChatChannel().isPinned != c1149MY3jR2.eszJ2B0a().getMpcChatChannel().isPinned || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().channelImageUrl, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().channelImageUrl) || c1149MY3jR.eszJ2B0a().getMpcChatChannel().unreadCount != c1149MY3jR2.eszJ2B0a().getMpcChatChannel().unreadCount || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().channelName, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().channelName) || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().contactImgUri, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().contactImgUri) || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().contactName, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().contactName) || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().customType, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().customType) || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().getInitials(), c1149MY3jR2.eszJ2B0a().getMpcChatChannel().getInitials()) || c1149MY3jR.eszJ2B0a().getMpcChatChannel().uniqueId != c1149MY3jR2.eszJ2B0a().getMpcChatChannel().uniqueId || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().phoneNumber, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().phoneNumber) || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().verifiedName, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().verifiedName) || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().lastMessage, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().lastMessage) || !Intrinsics.areEqual(c1149MY3jR.eszJ2B0a().getMpcChatChannel().userPaymentInfo, c1149MY3jR2.eszJ2B0a().getMpcChatChannel().userPaymentInfo)) {
            return false;
        }
        if ((chatPayeeUser != null ? chatPayeeUser.getType() : null) != (chatPayeeUser2 != null ? chatPayeeUser2.getType() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(chatPayeeUser != null ? chatPayeeUser.getIdentifier() : null, chatPayeeUser2 != null ? chatPayeeUser2.getIdentifier() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(chatPayeeUser != null ? chatPayeeUser.getDisplayName() : null, chatPayeeUser2 != null ? chatPayeeUser2.getDisplayName() : null)) {
            return false;
        }
        if (!Intrinsics.areEqual(chatPayeeUser != null ? chatPayeeUser.getDisplayPicture() : null, chatPayeeUser2 != null ? chatPayeeUser2.getDisplayPicture() : null)) {
            return false;
        }
        LastMessage lastMessage = c1149MY3jR.eszJ2B0a().getMpcChatChannel().lastMessage;
        LastMessage lastMessage2 = c1149MY3jR2.eszJ2B0a().getMpcChatChannel().lastMessage;
        if ((lastMessage instanceof LastMessage.PaymentMessage) && (lastMessage2 instanceof LastMessage.PaymentMessage)) {
            LastMessage.PaymentMessage paymentMessage = (LastMessage.PaymentMessage) lastMessage;
            LastMessage.PaymentMessage paymentMessage2 = (LastMessage.PaymentMessage) lastMessage2;
            return paymentMessage.isSender() == paymentMessage2.isSender() && Intrinsics.areEqual(paymentMessage.getAmount(), paymentMessage2.getAmount()) && paymentMessage.getTxnStatus() == paymentMessage2.getTxnStatus() && paymentMessage.getTxnTimestamp() == paymentMessage2.getTxnTimestamp() && paymentMessage.getMessageStatus() == paymentMessage2.getMessageStatus() && Intrinsics.areEqual(paymentMessage.getMessageType(), paymentMessage2.getMessageType()) && paymentMessage.getPrefixIcon() != paymentMessage2.getPrefixIcon();
        }
        if (!(lastMessage instanceof LastMessage.OtherMessage) || !(lastMessage2 instanceof LastMessage.OtherMessage)) {
            return true;
        }
        LastMessage.OtherMessage otherMessage = (LastMessage.OtherMessage) lastMessage;
        LastMessage.OtherMessage otherMessage2 = (LastMessage.OtherMessage) lastMessage2;
        return otherMessage.isSender() == otherMessage2.isSender() && otherMessage.getMessageStatus() == otherMessage2.getMessageStatus() && Intrinsics.areEqual(otherMessage.getMessageType(), otherMessage2.getMessageType()) && Intrinsics.areEqual(otherMessage.getPreviewText(), otherMessage2.getPreviewText()) && otherMessage.getTimestamp() == otherMessage2.getTimestamp() && otherMessage.getPrefixIcon() != otherMessage2.getPrefixIcon();
    }
}
