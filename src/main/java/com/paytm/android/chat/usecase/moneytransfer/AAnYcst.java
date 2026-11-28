package com.paytm.android.chat.usecase.moneytransfer;

import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements MY3jR {
    public final com.paytm.android.chat.AAnYcst eszJ2B0a;

    public AAnYcst(com.paytm.android.chat.AAnYcst chatCommunicator) {
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        this.eszJ2B0a = chatCommunicator;
    }

    @Override // com.paytm.android.chat.usecase.moneytransfer.MY3jR
    public Object eszJ2B0a(G2.VI3TfJlk vI3TfJlk, String str, String str2, Continuation continuation) {
        ChatUserType chatUserTypeSgXstV = vI3TfJlk.sgXstV();
        ChatPayeeUser chatPayeeUserF4bPf = vI3TfJlk.f4bPf();
        if (chatUserTypeSgXstV == null) {
            return kotlinx.coroutines.flow.Lx1jI.sMxPLer();
        }
        if (chatPayeeUserF4bPf == null) {
            return kotlinx.coroutines.flow.Lx1jI.sMxPLer();
        }
        return ((chatPayeeUserF4bPf instanceof CustomerChatPayeeUser) || (chatPayeeUserF4bPf instanceof MobileNumberChatPayeeUser) || (chatPayeeUserF4bPf instanceof BankChatPayeeUser)) ? this.eszJ2B0a.aNB31q(str, str2) : kotlinx.coroutines.flow.Lx1jI.sMxPLer();
    }
}
