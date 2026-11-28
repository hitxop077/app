package net.one97.storefront.view.viewholder;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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
import net.one97.storefront.utils.RecoUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.SFReminderHelper$refreshReminder$1$1", f = "SFReminderHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SFReminderHelper$refreshReminder$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $it;
    int label;
    final /* synthetic */ SFReminderHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFReminderHelper$refreshReminder$1$1(SFReminderHelper sFReminderHelper, View view, Continuation<? super SFReminderHelper$refreshReminder$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sFReminderHelper;
        this.$it = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFReminderHelper$refreshReminder$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ArrayList filterItemListInternal$default;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SFReminderAdapter sFReminderAdapter = null;
        if (this.this$0.reminderItemList.isEmpty()) {
            String unused = this.this$0.TAG;
            RecoUtils recoUtils = new RecoUtils();
            List<Item> list = this.$it.mItems;
            Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
            filterItemListInternal$default = RecoUtils.Companion.getFilterItemListInternal$default(RecoUtils.INSTANCE, recoUtils.getReminderItemTypeList((ArrayList) list), false, 2, null);
        } else {
            String unused2 = this.this$0.TAG;
            filterItemListInternal$default = RecoUtils.Companion.getFilterItemListInternal$default(RecoUtils.INSTANCE, this.this$0.reminderItemList, false, 2, null);
        }
        String unused3 = this.this$0.TAG;
        filterItemListInternal$default.size();
        if (filterItemListInternal$default.size() == 0) {
            String unused4 = this.this$0.TAG;
            Objects.toString(this.this$0.sfFluxManager);
            SFReminderCapable sFReminderCapable = this.this$0.reminderCapableVH;
            View view = this.this$0.view;
            Intrinsics.checkNotNull(view);
            sFReminderCapable.removeWidget(view);
            this.this$0.unregisterFluxManager();
        } else {
            String unused5 = this.this$0.TAG;
            Objects.toString(this.this$0.sfFluxManager);
            this.this$0.updateReminderList(filterItemListInternal$default);
            SFReminderAdapter sFReminderAdapter2 = this.this$0.sfReminderAdapter;
            if (sFReminderAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sfReminderAdapter");
            } else {
                sFReminderAdapter = sFReminderAdapter2;
            }
            sFReminderAdapter.updateAdapterWithItems(filterItemListInternal$default);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFReminderHelper$refreshReminder$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
