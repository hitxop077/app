package com.paytm.network.cronet;

import com.paytm.network.model.ConnectionMatrices;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"copyCustomDnsMatrices", "", "dst", "Lcom/paytm/network/model/ConnectionMatrices;", p497q7.SFMiYa.SOURCE_PARAM, "Lcom/paytm/network/cronet/CronetMatrices;", "networkmodule_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CronetRequestKt {
    public static final void copyCustomDnsMatrices(ConnectionMatrices dst, CronetMatrices src) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        Intrinsics.checkNotNullParameter(src, "src");
        dst.setCustomDNSUsed(src.getCustomDnsUsed());
        dst.setCustomDnsResolver(src.getCustomDnsResolver());
        dst.setCustomDnsAttemptIndex(src.getCustomDnsAttemptIndex());
        dst.setCustomDnsLatencyMs(src.getCustomDnsLatencyMs());
        dst.setRedirectTrail(src.getRedirectTrail());
    }
}
