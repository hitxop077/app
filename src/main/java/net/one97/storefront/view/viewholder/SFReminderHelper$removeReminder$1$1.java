package net.one97.storefront.view.viewholder;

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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.SFReminderHelper$removeReminder$1$1", f = "SFReminderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SFReminderHelper$removeReminder$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<Item> $list;
    int label;
    final /* synthetic */ SFReminderHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SFReminderHelper$removeReminder$1$1(List<? extends Item> list, SFReminderHelper sFReminderHelper, Continuation<? super SFReminderHelper$removeReminder$1$1> continuation) {
        super(2, continuation);
        this.$list = list;
        this.this$0 = sFReminderHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFReminderHelper$removeReminder$1$1(this.$list, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$list.isEmpty()) {
            SFReminderCapable sFReminderCapable = this.this$0.reminderCapableVH;
            View view = this.this$0.view;
            Intrinsics.checkNotNull(view);
            sFReminderCapable.removeWidget(view);
        } else {
            SFReminderAdapter sFReminderAdapter = this.this$0.sfReminderAdapter;
            if (sFReminderAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfReminderAdapter");
                sFReminderAdapter = null;
            }
            sFReminderAdapter.updateAdapterWithItems(this.$list);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFReminderHelper$removeReminder$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
