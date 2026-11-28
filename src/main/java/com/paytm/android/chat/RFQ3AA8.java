package com.paytm.android.chat;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.List;
import kotlin.coroutines.Continuation;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface RFQ3AA8 {
    Object aXYSYCVY(List list, PinUnpinOperation pinUnpinOperation, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, Continuation continuation);

    W7Cnq5 eLbhX59K(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery);

    Object eszJ2B0a(List list, Continuation continuation);

    kotlinx.coroutines.flow.HicDZW ivfTYNl(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery);

    kotlinx.coroutines.flow.HicDZW zDWsfFRp(CJRCommonNetworkCall.VerticalId verticalId, ChatChannelQuery chatChannelQuery);
}
