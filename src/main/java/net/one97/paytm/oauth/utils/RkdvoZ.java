package net.one97.paytm.oauth.utils;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RkdvoZ extends Lambda implements Function0 {
    final /* synthetic */ Function0 $extrasProducer;
    final /* synthetic */ Lazy $owner$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RkdvoZ(Function0 function0, Lazy lazy) {
        super(0);
        this.$extrasProducer = function0;
        this.$owner$delegate = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    public final giothpj5.MY3jR invoke() {
        giothpj5.MY3jR mY3jR;
        Function0 function0 = this.$extrasProducer;
        if (function0 != null && (mY3jR = (giothpj5.MY3jR) function0.invoke()) != null) {
            return mY3jR;
        }
        androidx.lifecycle.VaiTyLF vaiTyLFELbhX59K = androidx.fragment.app.BgOcqi.eLbhX59K(this.$owner$delegate);
        androidx.lifecycle.SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof androidx.lifecycle.SFMiYa ? (androidx.lifecycle.SFMiYa) vaiTyLFELbhX59K : null;
        return sFMiYa != null ? sFMiYa.getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
    }
}
