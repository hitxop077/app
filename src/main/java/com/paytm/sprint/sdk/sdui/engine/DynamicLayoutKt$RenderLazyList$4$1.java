package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.debug.RenderTraceBuffer;
import com.paytm.sprint.sdk.sdui.actions.Action;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$4$1", f = "DynamicLayout.kt", i = {}, l = {3716}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderLazyList$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ int $activationOffsetPx;
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.LazyList $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $items$delegate;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $lastDispatchedSection$delegate;
    final /* synthetic */ Map<ActionEvent, List<Action>> $listEventActions;
    final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
    final /* synthetic */ BindsValue $rootBinds;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $sectionHeaderIndices$delegate;
    final /* synthetic */ RenderTraceBuffer $sectionTrace;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderLazyList$4$1(androidx.compose.foundation.lazy.PGzD6265 pGzD6265, int i10, androidx.compose.runtime.QwG7ExJ qwG7ExJ, BindsValue bindsValue, LayoutComponent.LazyList lazyList, RenderTraceBuffer renderTraceBuffer, String str, AnalyticsEngine analyticsEngine, BindsValue bindsValue2, Map<ActionEvent, ? extends List<? extends Action>> map, androidx.compose.runtime.QwG7ExJ qwG7ExJ2, androidx.compose.runtime.FjjWA4N fjjWA4N, ActionDispatcher actionDispatcher, Continuation<? super DynamicLayoutKt$RenderLazyList$4$1> continuation) {
        super(2, continuation);
        this.$listState = pGzD6265;
        this.$activationOffsetPx = i10;
        this.$sectionHeaderIndices$delegate = qwG7ExJ;
        this.$rootBinds = bindsValue;
        this.$component = lazyList;
        this.$sectionTrace = renderTraceBuffer;
        this.$componentPath = str;
        this.$analyticsEngine = analyticsEngine;
        this.$bindValue = bindsValue2;
        this.$listEventActions = map;
        this.$items$delegate = qwG7ExJ2;
        this.$lastDispatchedSection$delegate = fjjWA4N;
        this.$actionDispatcher = actionDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair invokeSuspend$lambda$0(androidx.compose.foundation.lazy.PGzD6265 pGzD6265) {
        return TuplesKt.to(Integer.valueOf(pGzD6265.rtsRj()), Integer.valueOf(pGzD6265.oyaOvpOs()));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderLazyList$4$1(this.$listState, this.$activationOffsetPx, this.$sectionHeaderIndices$delegate, this.$rootBinds, this.$component, this.$sectionTrace, this.$componentPath, this.$analyticsEngine, this.$bindValue, this.$listEventActions, this.$items$delegate, this.$lastDispatchedSection$delegate, this.$actionDispatcher, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            final androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.$listState;
            final kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = androidx.compose.runtime.SvaBAkIt.rtsRj(new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.IulfvIP
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DynamicLayoutKt$RenderLazyList$4$1.invokeSuspend$lambda$0(pGzD6265);
                }
            });
            final int i11 = this.$activationOffsetPx;
            final androidx.compose.runtime.QwG7ExJ qwG7ExJ = this.$sectionHeaderIndices$delegate;
            kotlinx.coroutines.flow.HicDZW hicDZWRJCQt16 = kotlinx.coroutines.flow.Lx1jI.rJCQt16(new kotlinx.coroutines.flow.HicDZW() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$4$1$invokeSuspend$$inlined$map$1

                /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$4$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Obfuscated */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.JQAVH {
                    final /* synthetic */ int $activationOffsetPx$inlined;
                    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $sectionHeaderIndices$delegate$inlined;
                    final /* synthetic */ kotlinx.coroutines.flow.JQAVH $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$4$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$4$1$invokeSuspend$$inlined$map$1$2", f = "DynamicLayout.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(kotlinx.coroutines.flow.JQAVH jqavh, int i10, androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
                        this.$this_unsafeFlow = jqavh;
                        this.$activationOffsetPx$inlined = i10;
                        this.$sectionHeaderIndices$delegate$inlined = qwG7ExJ;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i10 = anonymousClass1.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i10 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            kotlinx.coroutines.flow.JQAVH jqavh = this.$this_unsafeFlow;
                            Pair pair = (Pair) obj;
                            Integer numActiveHeaderRenderIndex = LazyListSectionPolicy.INSTANCE.activeHeaderRenderIndex(DynamicLayoutKt.RenderLazyList$lambda$345(this.$sectionHeaderIndices$delegate$inlined), ((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue(), this.$activationOffsetPx$inlined);
                            anonymousClass1.label = 1;
                            if (jqavh.emit(numActiveHeaderRenderIndex, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // kotlinx.coroutines.flow.HicDZW
                public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                    Object objCollect = hicDZWRtsRj.collect(new AnonymousClass2(jqavh, i11, qwG7ExJ), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            });
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$rootBinds, this.$component, this.$sectionTrace, this.$componentPath, this.$activationOffsetPx, this.$analyticsEngine, this.$bindValue, this.$listEventActions, this.$items$delegate, this.$lastDispatchedSection$delegate, this.$actionDispatcher);
            this.label = 1;
            if (hicDZWRJCQt16.collect(anonymousClass3, this) == coroutine_suspended) {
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
        return ((DynamicLayoutKt$RenderLazyList$4$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$4$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass3<T> implements kotlinx.coroutines.flow.JQAVH {
        final /* synthetic */ ActionDispatcher $actionDispatcher;
        final /* synthetic */ int $activationOffsetPx;
        final /* synthetic */ AnalyticsEngine $analyticsEngine;
        final /* synthetic */ BindsValue $bindValue;
        final /* synthetic */ LayoutComponent.LazyList $component;
        final /* synthetic */ String $componentPath;
        final /* synthetic */ androidx.compose.runtime.QwG7ExJ $items$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $lastDispatchedSection$delegate;
        final /* synthetic */ Map<ActionEvent, List<Action>> $listEventActions;
        final /* synthetic */ BindsValue $rootBinds;
        final /* synthetic */ RenderTraceBuffer $sectionTrace;

        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(BindsValue bindsValue, LayoutComponent.LazyList lazyList, RenderTraceBuffer renderTraceBuffer, String str, int i10, AnalyticsEngine analyticsEngine, BindsValue bindsValue2, Map<ActionEvent, ? extends List<? extends Action>> map, androidx.compose.runtime.QwG7ExJ qwG7ExJ, androidx.compose.runtime.FjjWA4N fjjWA4N, ActionDispatcher actionDispatcher) {
            this.$rootBinds = bindsValue;
            this.$component = lazyList;
            this.$sectionTrace = renderTraceBuffer;
            this.$componentPath = str;
            this.$activationOffsetPx = i10;
            this.$analyticsEngine = analyticsEngine;
            this.$bindValue = bindsValue2;
            this.$listEventActions = map;
            this.$items$delegate = qwG7ExJ;
            this.$lastDispatchedSection$delegate = fjjWA4N;
            this.$actionDispatcher = actionDispatcher;
        }

        /* JADX WARN: Code duplicated, block: B:48:0x0143  */
        /* JADX WARN: Code duplicated, block: B:53:0x0166  */
        /* JADX WARN: Code duplicated, block: B:61:0x0173 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0166 -> B:54:0x016b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object emit(java.lang.Integer r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
            /*
                Method dump skipped, instruction units count: 387
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$4$1.AnonymousClass3.emit(java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((Integer) obj, (Continuation<? super Unit>) continuation);
        }
    }
}
