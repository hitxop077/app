package net.one97.storefront.utils;

import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "net.one97.storefront.utils.SFCacheUtils$Companion", f = "SFCacheUtils.kt", i = {}, l = {Constants.EASY_PAY_MINIMIZE_ASSIST}, m = "updateProgressItemsFromH5", n = {}, s = {})
public final class SFCacheUtils$Companion$updateProgressItemsFromH5$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SFCacheUtils.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFCacheUtils$Companion$updateProgressItemsFromH5$1(SFCacheUtils.Companion companion, Continuation<? super SFCacheUtils$Companion$updateProgressItemsFromH5$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateProgressItemsFromH5(null, null, 0, false, this);
    }
}
