package net.one97.paytm.scanner.utils;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final void aXYSYCVY(Context context, MPCChatChannel chatChannel, MPCChatSourceTracker mpcChatSourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
        p454op.AAnYcst.zDWsfFRp().launchChat(context, CJRCommonNetworkCall.VerticalId.WALLET, chatChannel, null, mpcChatSourceTracker);
    }

    public final ChatPayeeUser eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strMdZSo = p497q7.Lx1jI.mdZSo(context);
        Intrinsics.checkNotNullExpressionValue(strMdZSo, "getUserId(...)");
        return new CustomerChatPayeeUser(strMdZSo, p497q7.Lx1jI.ueK9oLv(context), p497q7.Lx1jI.jQ1un5PA(context), p497q7.Lx1jI.ueK9oLv(context), p497q7.Lx1jI.k3b39g5(context));
    }
}
