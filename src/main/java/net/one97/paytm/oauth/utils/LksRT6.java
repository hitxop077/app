package net.one97.paytm.oauth.utils;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LksRT6 extends Lambda implements Function0 {
    final /* synthetic */ Lazy $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LksRT6(Lazy lazy) {
        super(0);
        this.$owner$delegate = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    public final androidx.lifecycle.PNhZ1c invoke() {
        return androidx.fragment.app.BgOcqi.eLbhX59K(this.$owner$delegate).getViewModelStore();
    }
}
