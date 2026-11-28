package net.one97.storefront.view.viewholder;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.databinding.LytComboTiBinding;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.ComboTableVH$refreshReminder$1$2", f = "ComboTableVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ComboTableVH$refreshReminder$1$2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ComboTableVH this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboTableVH$refreshReminder$1$2(ComboTableVH comboTableVH, Continuation<? super ComboTableVH$refreshReminder$1$2> continuation) {
        super(2, continuation);
        this.this$0 = comboTableVH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComboTableVH$refreshReminder$1$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ComboTableVH comboTableVH = this.this$0;
        LytComboTiBinding llRight = comboTableVH.binding.llRight;
        Intrinsics.checkNotNullExpressionValue(llRight, "llRight");
        RecyclerView recyclerview = this.this$0.binding.llRight.recyclerview;
        Intrinsics.checkNotNullExpressionValue(recyclerview, "recyclerview");
        comboTableVH.updateAdapter(llRight, recyclerview, this.this$0.rightSubView, String.valueOf(this.this$0.getAdapterPosition() + 1), SFConstants.RIGHT_SUB_VIEW);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ComboTableVH$refreshReminder$1$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
