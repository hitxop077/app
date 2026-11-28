package net.one97.paytm.recharge.common.utils;

import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UvR31Td extends NetworkCustomError {
    private final boolean isFrontEndError;

    public UvR31Td() {
        this(false, 1, null);
    }

    public final boolean isFrontEndError() {
        return this.isFrontEndError;
    }

    public UvR31Td(boolean z10) {
        this.isFrontEndError = z10;
    }

    public /* synthetic */ UvR31Td(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
