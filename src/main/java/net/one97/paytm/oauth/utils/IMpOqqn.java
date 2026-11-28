package net.one97.paytm.oauth.utils;

import androidx.fragment.app.Fragment;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class IMpOqqn extends Lambda implements Function0 {
    final /* synthetic */ Lazy $owner$delegate;
    final /* synthetic */ Fragment $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMpOqqn(Fragment fragment, Lazy lazy) {
        super(0);
        this.$this_viewModels = fragment;
        this.$owner$delegate = lazy;
    }

    @Override // kotlin.jvm.functions.Function0
    public final androidx.lifecycle.KpPYc30.RFQ3AA8 invoke() {
        androidx.lifecycle.KpPYc30.RFQ3AA8 defaultViewModelProviderFactory;
        androidx.lifecycle.VaiTyLF vaiTyLFELbhX59K = androidx.fragment.app.BgOcqi.eLbhX59K(this.$owner$delegate);
        androidx.lifecycle.SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof androidx.lifecycle.SFMiYa ? (androidx.lifecycle.SFMiYa) vaiTyLFELbhX59K : null;
        return (sFMiYa == null || (defaultViewModelProviderFactory = sFMiYa.getDefaultViewModelProviderFactory()) == null) ? this.$this_viewModels.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
    }
}
