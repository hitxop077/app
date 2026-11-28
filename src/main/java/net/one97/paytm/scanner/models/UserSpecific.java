package net.one97.paytm.scanner.models;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/scanner/models/UserSpecific;", "", "isFragmentEnable", "", "isUserOnlyUser", "<init>", "(ZZ)V", "()Z", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserSpecific {
    private final boolean isFragmentEnable;
    private final boolean isUserOnlyUser;

    public UserSpecific(boolean z10, boolean z11) {
        this.isFragmentEnable = z10;
        this.isUserOnlyUser = z11;
    }

    /* JADX INFO: renamed from: isFragmentEnable, reason: from getter */
    public final boolean getIsFragmentEnable() {
        return this.isFragmentEnable;
    }

    /* JADX INFO: renamed from: isUserOnlyUser, reason: from getter */
    public final boolean getIsUserOnlyUser() {
        return this.isUserOnlyUser;
    }
}
