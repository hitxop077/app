package net.one97.paytm.oauth.utils;

import androidx.activity.ComponentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GMtmhHQ extends Lambda implements Function0 {
    final /* synthetic */ Function0 $extrasProducer;
    final /* synthetic */ ComponentActivity $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GMtmhHQ(Function0 function0, ComponentActivity componentActivity) {
        super(0);
        this.$extrasProducer = function0;
        this.$this_viewModels = componentActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final giothpj5.MY3jR invoke() {
        giothpj5.MY3jR mY3jR;
        Function0 function0 = this.$extrasProducer;
        return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
    }
}
