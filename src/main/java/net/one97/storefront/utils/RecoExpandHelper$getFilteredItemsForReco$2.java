package net.one97.storefront.utils;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)Ljava/util/ArrayList;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.utils.RecoExpandHelper$getFilteredItemsForReco$2", f = "RecoExpandHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RecoExpandHelper$getFilteredItemsForReco$2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super ArrayList<Item>>, Object> {
    final /* synthetic */ View $recoView;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecoExpandHelper$getFilteredItemsForReco$2(View view, Continuation<? super RecoExpandHelper$getFilteredItemsForReco$2> continuation) {
        super(2, continuation);
        this.$recoView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecoExpandHelper$getFilteredItemsForReco$2(this.$recoView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RecoUtils recoUtils = new RecoUtils();
        List<Item> list = this.$recoView.mItems;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
        return RecoUtils.getFilteredItemList$default(recoUtils, (ArrayList) list, false, 2, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super ArrayList<Item>> continuation) {
        return ((RecoExpandHelper$getFilteredItemsForReco$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
