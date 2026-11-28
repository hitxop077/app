package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$2$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderLazyList$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.LazyList $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
    final /* synthetic */ boolean $hasScroll;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $lastScrollIndex$delegate;
    final /* synthetic */ Map<ActionEvent, List<Action>> $listEventActions;
    final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $scrollJob$delegate;
    int label;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$2$1$1", f = "DynamicLayout.kt", i = {}, l = {3660, 3661, 3670}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ActionDispatcher $actionDispatcher;
        final /* synthetic */ AnalyticsEngine $analyticsEngine;
        final /* synthetic */ BindsValue $bindValue;
        final /* synthetic */ LayoutComponent.LazyList $component;
        final /* synthetic */ String $componentPath;
        final /* synthetic */ int $currentIndex;
        final /* synthetic */ Map<ActionEvent, List<Action>> $listEventActions;
        final /* synthetic */ int $previousIndex;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(LayoutComponent.LazyList lazyList, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, int i10, int i11, Map<ActionEvent, ? extends List<? extends Action>> map, ActionDispatcher actionDispatcher, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$component = lazyList;
            this.$componentPath = str;
            this.$analyticsEngine = analyticsEngine;
            this.$bindValue = bindsValue;
            this.$currentIndex = i10;
            this.$previousIndex = i11;
            this.$listEventActions = map;
            this.$actionDispatcher = actionDispatcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$currentIndex, this.$previousIndex, this.$listEventActions, this.$actionDispatcher, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:32:0x00d0 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c9 -> B:29:0x00cb). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 211
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderLazyList$2$1(LayoutComponent.LazyList lazyList, boolean z10, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue, Map<ActionEvent, ? extends List<? extends Action>> map, ActionDispatcher actionDispatcher, Continuation<? super DynamicLayoutKt$RenderLazyList$2$1> continuation) {
        super(2, continuation);
        this.$component = lazyList;
        this.$hasScroll = z10;
        this.$listState = pGzD6265;
        this.$coroutineScope = qLaNltKD;
        this.$lastScrollIndex$delegate = fjjWA4N;
        this.$scrollJob$delegate = fjjWA4N2;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue;
        this.$listEventActions = map;
        this.$actionDispatcher = actionDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderLazyList$2$1(this.$component, this.$hasScroll, this.$listState, this.$coroutineScope, this.$lastScrollIndex$delegate, this.$scrollJob$delegate, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$listEventActions, this.$actionDispatcher, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$component.getUseLazy() || !this.$hasScroll) {
            return Unit.INSTANCE;
        }
        int iRtsRj = this.$listState.rtsRj();
        if (iRtsRj != DynamicLayoutKt.RenderLazyList$lambda$335(this.$lastScrollIndex$delegate)) {
            int iRenderLazyList$lambda$335 = DynamicLayoutKt.RenderLazyList$lambda$335(this.$lastScrollIndex$delegate);
            DynamicLayoutKt.RenderLazyList$lambda$336(this.$lastScrollIndex$delegate, iRtsRj);
            kotlinx.coroutines.IDClkQ0 iDClkQ0RenderLazyList$lambda$338 = DynamicLayoutKt.RenderLazyList$lambda$338(this.$scrollJob$delegate);
            if (iDClkQ0RenderLazyList$lambda$338 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0RenderLazyList$lambda$338, null, 1, null);
            }
            this.$scrollJob$delegate.setValue(kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$coroutineScope, null, null, new AnonymousClass1(this.$component, this.$componentPath, this.$analyticsEngine, this.$bindValue, iRtsRj, iRenderLazyList$lambda$335, this.$listEventActions, this.$actionDispatcher, null), 3, null));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$RenderLazyList$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
