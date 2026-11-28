package net.one97.paytm.oauth.utils;

import androidx.activity.ComponentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AliKj1I extends Lambda implements Function0 {
    final /* synthetic */ ComponentActivity $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliKj1I(ComponentActivity componentActivity) {
        super(0);
        this.$this_viewModels = componentActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final androidx.lifecycle.KpPYc30.RFQ3AA8 invoke() {
        return this.$this_viewModels.getDefaultViewModelProviderFactory();
    }
}
