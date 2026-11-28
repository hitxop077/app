package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.debug.RenderTraceBuffer;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$5$1", f = "DynamicLayout.kt", i = {}, l = {3775}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$RenderLazyList$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ LayoutComponent.LazyList $component;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ androidx.compose.runtime.QwG7ExJ $items$delegate;
    final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $listState;
    final /* synthetic */ List<Integer> $stickyIndices;
    final /* synthetic */ RenderTraceBuffer $stickyTrace;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$RenderLazyList$5$1(androidx.compose.foundation.lazy.PGzD6265 pGzD6265, List<Integer> list, LayoutComponent.LazyList lazyList, String str, RenderTraceBuffer renderTraceBuffer, androidx.compose.runtime.QwG7ExJ qwG7ExJ, Continuation<? super DynamicLayoutKt$RenderLazyList$5$1> continuation) {
        super(2, continuation);
        this.$listState = pGzD6265;
        this.$stickyIndices = list;
        this.$component = lazyList;
        this.$componentPath = str;
        this.$stickyTrace = renderTraceBuffer;
        this.$items$delegate = qwG7ExJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair invokeSuspend$lambda$0(androidx.compose.foundation.lazy.PGzD6265 pGzD6265) {
        return TuplesKt.to(Integer.valueOf(pGzD6265.rtsRj()), Integer.valueOf(pGzD6265.oyaOvpOs()));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$RenderLazyList$5$1(this.$listState, this.$stickyIndices, this.$component, this.$componentPath, this.$stickyTrace, this.$items$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.$listState;
            final kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = androidx.compose.runtime.SvaBAkIt.rtsRj(new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.AJaMBK
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DynamicLayoutKt$RenderLazyList$5$1.invokeSuspend$lambda$0(pGzD6265);
                }
            });
            final List<Integer> list = this.$stickyIndices;
            kotlinx.coroutines.flow.HicDZW hicDZWRJCQt16 = kotlinx.coroutines.flow.Lx1jI.rJCQt16(new kotlinx.coroutines.flow.HicDZW() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$5$1$invokeSuspend$$inlined$map$1

                /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$5$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Obfuscated */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements kotlinx.coroutines.flow.JQAVH {
                    final /* synthetic */ List $stickyIndices$inlined;
                    final /* synthetic */ kotlinx.coroutines.flow.JQAVH $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$5$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$5$1$invokeSuspend$$inlined$map$1$2", f = "DynamicLayout.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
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

                    public AnonymousClass2(kotlinx.coroutines.flow.JQAVH jqavh, List list) {
                        this.$this_unsafeFlow = jqavh;
                        this.$stickyIndices$inlined = list;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.JQAVH
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        Object objPrevious;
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
                            int iIntValue = ((Number) ((Pair) obj).component1()).intValue();
                            List list = this.$stickyIndices$inlined;
                            ListIterator listIterator = list.listIterator(list.size());
                            do {
                                if (!listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                            } while (((Number) objPrevious).intValue() > iIntValue);
                            anonymousClass1.label = 1;
                            if (jqavh.emit(objPrevious, anonymousClass1) == coroutine_suspended) {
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
                    Object objCollect = hicDZWRtsRj.collect(new AnonymousClass2(jqavh, list), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            });
            final LayoutComponent.LazyList lazyList = this.$component;
            final String str = this.$componentPath;
            final androidx.compose.foundation.lazy.PGzD6265 pGzD6266 = this.$listState;
            final RenderTraceBuffer renderTraceBuffer = this.$stickyTrace;
            final androidx.compose.runtime.QwG7ExJ qwG7ExJ = this.$items$delegate;
            kotlinx.coroutines.flow.JQAVH jqavh = new kotlinx.coroutines.flow.JQAVH() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderLazyList$5$1.3
                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                    String id2 = lazyList.getId();
                    if (id2 == null) {
                        id2 = str;
                    }
                    String str2 = id2;
                    int iOyaOvpOs = pGzD6266.oyaOvpOs();
                    Integer num2 = objectRef.element;
                    if (num2 != null) {
                        RenderTraceBuffer renderTraceBuffer2 = renderTraceBuffer;
                        androidx.compose.runtime.QwG7ExJ qwG7ExJ2 = qwG7ExJ;
                        int iIntValue = num2.intValue();
                        renderTraceBuffer2.recordSection(new RenderTraceBuffer.SectionEvent(str2, RenderTraceBuffer.SectionEvent.Kind.STICKY_UNPINNED, DynamicLayoutKt.sectionTraceLabel((JsonElement) CollectionsKt.getOrNull(DynamicLayoutKt.RenderLazyList$lambda$332(qwG7ExJ2), iIntValue), Boxing.boxInt(iIntValue)), Boxing.boxInt(iIntValue), iOyaOvpOs, null, TimeUtils_androidKt.currentTimeMillis()));
                    }
                    if (num != 0) {
                        RenderTraceBuffer renderTraceBuffer3 = renderTraceBuffer;
                        androidx.compose.runtime.QwG7ExJ qwG7ExJ3 = qwG7ExJ;
                        int iIntValue2 = num.intValue();
                        renderTraceBuffer3.recordSection(new RenderTraceBuffer.SectionEvent(str2, RenderTraceBuffer.SectionEvent.Kind.STICKY_PINNED, DynamicLayoutKt.sectionTraceLabel((JsonElement) CollectionsKt.getOrNull(DynamicLayoutKt.RenderLazyList$lambda$332(qwG7ExJ3), iIntValue2), Boxing.boxInt(iIntValue2)), Boxing.boxInt(iIntValue2), iOyaOvpOs, null, TimeUtils_androidKt.currentTimeMillis()));
                    }
                    objectRef.element = num;
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (hicDZWRJCQt16.collect(jqavh, this) == coroutine_suspended) {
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
        return ((DynamicLayoutKt$RenderLazyList$5$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
