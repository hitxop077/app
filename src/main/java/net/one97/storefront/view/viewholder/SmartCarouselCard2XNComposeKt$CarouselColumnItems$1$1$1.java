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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.SmartCarouselCard2XNComposeKt$CarouselColumnItems$1$1$1", f = "SmartCarouselCard2XNCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SmartCarouselCard2XNComposeKt$CarouselColumnItems$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ Item $item;
    final /* synthetic */ int $itemIndex;
    final /* synthetic */ Function4<Item, Integer, Integer, String, Unit> $onColumnItemEvent;
    final /* synthetic */ int $subViewPos;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SmartCarouselCard2XNComposeKt$CarouselColumnItems$1$1$1(Function4<? super Item, ? super Integer, ? super Integer, ? super String, Unit> function4, Item item, int i10, int i11, Continuation<? super SmartCarouselCard2XNComposeKt$CarouselColumnItems$1$1$1> continuation) {
        super(2, continuation);
        this.$onColumnItemEvent = function4;
        this.$item = item;
        this.$subViewPos = i10;
        this.$itemIndex = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SmartCarouselCard2XNComposeKt$CarouselColumnItems$1$1$1(this.$onColumnItemEvent, this.$item, this.$subViewPos, this.$itemIndex, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function4<Item, Integer, Integer, String, Unit> function4 = this.$onColumnItemEvent;
        Item item = this.$item;
        Intrinsics.checkNotNull(item);
        function4.invoke(item, Boxing.boxInt(this.$subViewPos), Boxing.boxInt(this.$itemIndex), SFConstants.GA);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SmartCarouselCard2XNComposeKt$CarouselColumnItems$1$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
