package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFGsonUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Lnet/one97/storefront/modal/sfcommon/Item;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Lnet/one97/storefront/modal/sfcommon/Item;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.SFIFrameVH$createItemAndFireDeeplink$tempItem$1", f = "SFIFrameVH.kt", i = {}, l = {482}, m = "invokeSuspend", n = {}, s = {})
public final class SFIFrameVH$createItemAndFireDeeplink$tempItem$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Item>, Object> {
    final /* synthetic */ Item $item;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFIFrameVH$createItemAndFireDeeplink$tempItem$1(Item item, Continuation<? super SFIFrameVH$createItemAndFireDeeplink$tempItem$1> continuation) {
        super(2, continuation);
        this.$item = item;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFIFrameVH$createItemAndFireDeeplink$tempItem$1(this.$item, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
        Item item = this.$item;
        String itemJson = item != null ? item.getItemJson() : null;
        this.label = 1;
        Object pojoFromJson$default = SFGsonUtils.getPojoFromJson$default(sFGsonUtils, itemJson, Item.class, false, this, 4, null);
        return pojoFromJson$default == coroutine_suspended ? coroutine_suspended : pojoFromJson$default;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Item> continuation) {
        return ((SFIFrameVH$createItemAndFireDeeplink$tempItem$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
