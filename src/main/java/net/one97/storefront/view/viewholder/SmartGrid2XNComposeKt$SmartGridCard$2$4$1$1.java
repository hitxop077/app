package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.SmartGrid2XNComposeKt$SmartGridCard$2$4$1$1", f = "SmartGrid2XNCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SmartGrid2XNComposeKt$SmartGridCard$2$4$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ Item $item;
    final /* synthetic */ Function3<Item, Integer, String, Unit> $onItemEvent;
    final /* synthetic */ int $slot;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SmartGrid2XNComposeKt$SmartGridCard$2$4$1$1(Item item, Function3<? super Item, ? super Integer, ? super String, Unit> function3, int i10, Continuation<? super SmartGrid2XNComposeKt$SmartGridCard$2$4$1$1> continuation) {
        super(2, continuation);
        this.$item = item;
        this.$onItemEvent = function3;
        this.$slot = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SmartGrid2XNComposeKt$SmartGridCard$2$4$1$1(this.$item, this.$onItemEvent, this.$slot, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Item item = this.$item;
        if (item != null) {
            this.$onItemEvent.invoke(item, Boxing.boxInt(this.$slot), SFConstants.GA);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SmartGrid2XNComposeKt$SmartGridCard$2$4$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
