package com.paytm.android.chat.usecase.channel;

import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;
import net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface Gyx10a {
    Set aXYSYCVY();

    Object eLbhX59K(List list, PinUnpinOperation pinUnpinOperation, CJRCommonNetworkCall.VerticalId verticalId, String str, String str2, Continuation continuation);

    void eszJ2B0a(String str);

    Object ivfTYNl(boolean z10, String str, Map map, String str2, Continuation continuation);

    Object zDWsfFRp(boolean z10, String str, HashMap map, Map map2, String str2, Continuation continuation);
}
