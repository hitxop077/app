package com.paytm.sprint.sdk.network;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/paytm/sprint/sdk/network/SprintNetworkBinaryUnsupportedException;", "Ljava/lang/UnsupportedOperationException;", "Lkotlin/UnsupportedOperationException;", "<init>", "()V", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SprintNetworkBinaryUnsupportedException extends UnsupportedOperationException {
    public static final int $stable = 0;

    public SprintNetworkBinaryUnsupportedException() {
        super("executeBinary is not implemented by this SprintNetworkDelegate; override it to enable binary fetches (needed by e.g. sprint-motion for .riv assets over private/authenticated CDNs).");
    }
}
