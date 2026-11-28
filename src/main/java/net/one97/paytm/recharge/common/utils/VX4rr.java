package net.one97.paytm.recharge.common.utils;

import com.paytm.network.model.NetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class VX4rr extends NetworkCustomError {
    private final NetworkCustomError error;

    public VX4rr(NetworkCustomError networkCustomError) {
        this.error = networkCustomError;
    }

    public final NetworkCustomError getError() {
        return this.error;
    }
}
