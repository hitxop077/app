package net.one97.paytm.oauth.utils;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class B7egvu implements Lazy {
    public Lazy njNibPNp;

    public B7egvu(Lazy implementation) {
        Intrinsics.checkNotNullParameter(implementation, "implementation");
        this.njNibPNp = implementation;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        return this.njNibPNp.getValue();
    }

    @Override // kotlin.Lazy
    public boolean isInitialized() {
        return this.njNibPNp.isInitialized();
    }
}
