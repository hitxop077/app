package com.paytm.network.networkstate;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/paytm/network/networkstate/NetworkStateConstants;", "", "<init>", "()V", "ERROR_MSG_LOW_NETWORK", "", "ERROR_MSG_NO_NETWORK", "ERROR_FLOW_NAME", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkStateConstants {
    public static final String ERROR_FLOW_NAME = "LowNetwork";
    public static final String ERROR_MSG_LOW_NETWORK = "Low Network";
    public static final String ERROR_MSG_NO_NETWORK = "No Network";
    public static final NetworkStateConstants INSTANCE = new NetworkStateConstants();

    private NetworkStateConstants() {
    }
}
