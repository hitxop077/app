package net.one97.paytm.nativesdk.network;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00020\u0005¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, d2 = {"networkApiBuilder", "Lcom/paytm/network/CJRCommonNetworkCall;", "T", "", "action", "Lkotlin/Function1;", "Lcom/paytm/network/CJRCommonNetworkCallBuilder;", "Lkotlin/ExtensionFunctionType;", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VolleyKotlinRequestKt {
    public static final <T> CJRCommonNetworkCall networkApiBuilder(Function1<? super CJRCommonNetworkCallBuilder, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        action.invoke(cJRCommonNetworkCallBuilder);
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = cJRCommonNetworkCallBuilder.build();
        Intrinsics.checkNotNullExpressionValue(cJRCommonNetworkCallBuild, "build(...)");
        return cJRCommonNetworkCallBuild;
    }
}
