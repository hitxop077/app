package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$LazyEndReachedEffect$1$1", f = "DynamicLayout.kt", i = {}, l = {3543}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$LazyEndReachedEffect$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LazyPaginationBinding $binding;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ List<Action> $endReachedActions;
    final /* synthetic */ Function0<Integer> $itemCount;
    final /* synthetic */ Function0<Integer> $lastVisibleIndex;
    final /* synthetic */ int $prefetchDistance;
    int label;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$LazyEndReachedEffect$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.JQAVH {
        final /* synthetic */ ActionDispatcher $actionDispatcher;
        final /* synthetic */ BindsValue $bindValue;
        final /* synthetic */ LazyPaginationBinding $binding;
        final /* synthetic */ List<Action> $endReachedActions;
        final /* synthetic */ int $prefetchDistance;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(int i10, LazyPaginationBinding lazyPaginationBinding, BindsValue bindsValue, ActionDispatcher actionDispatcher, List<? extends Action> list) {
            this.$prefetchDistance = i10;
            this.$binding = lazyPaginationBinding;
            this.$bindValue = bindsValue;
            this.$actionDispatcher = actionDispatcher;
            this.$endReachedActions = list;
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((Pair<Integer, Integer>) obj, (Continuation<? super Unit>) continuation);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:36:0x00db A[LOOP:0: B:31:0x00b2->B:36:0x00db, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:40:0x00da A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:8:0x0018  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x009a, code lost:
        
            if (r3.maybeLoadNextPage(r4, r1, r6, r7, r8, r9, r10) == r2) goto L35;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(kotlin.Pair<java.lang.Integer, java.lang.Integer> r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
            /*
                Method dump skipped, instruction units count: 225
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$LazyEndReachedEffect$1$1.AnonymousClass2.emit(kotlin.Pair, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$LazyEndReachedEffect$1$1(boolean z10, Function0<Integer> function0, Function0<Integer> function1, int i10, LazyPaginationBinding lazyPaginationBinding, BindsValue bindsValue, ActionDispatcher actionDispatcher, List<? extends Action> list, Continuation<? super DynamicLayoutKt$LazyEndReachedEffect$1$1> continuation) {
        super(2, continuation);
        this.$enabled = z10;
        this.$lastVisibleIndex = function0;
        this.$itemCount = function1;
        this.$prefetchDistance = i10;
        this.$binding = lazyPaginationBinding;
        this.$bindValue = bindsValue;
        this.$actionDispatcher = actionDispatcher;
        this.$endReachedActions = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair invokeSuspend$lambda$0(Function0 function0, Function0 function1) {
        return TuplesKt.to(function0.invoke(), function1.invoke());
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$LazyEndReachedEffect$1$1(this.$enabled, this.$lastVisibleIndex, this.$itemCount, this.$prefetchDistance, this.$binding, this.$bindValue, this.$actionDispatcher, this.$endReachedActions, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$enabled) {
                return Unit.INSTANCE;
            }
            final Function0<Integer> function0 = this.$lastVisibleIndex;
            final Function0<Integer> function1 = this.$itemCount;
            kotlinx.coroutines.flow.HicDZW hicDZWRJCQt16 = kotlinx.coroutines.flow.Lx1jI.rJCQt16(androidx.compose.runtime.SvaBAkIt.rtsRj(new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.OkJT6HP
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DynamicLayoutKt$LazyEndReachedEffect$1$1.invokeSuspend$lambda$0(function0, function1);
                }
            }));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$prefetchDistance, this.$binding, this.$bindValue, this.$actionDispatcher, this.$endReachedActions);
            this.label = 1;
            if (hicDZWRJCQt16.collect(anonymousClass2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$LazyEndReachedEffect$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
