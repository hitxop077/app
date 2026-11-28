package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.analytics.AnalyticsEngine;
import com.paytm.sprint.sdk.platform.TimeUtils_androidKt;
import com.paytm.sprint.sdk.sdui.actions.ActionEvent;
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
@DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$3$1", f = "DynamicLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class DynamicLayoutKt$SprintSimpleNudgeHost$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ AnalyticsEngine $analyticsEngine;
    final /* synthetic */ LayoutComponent $anchorComponent;
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ String $componentPath;
    final /* synthetic */ kotlinx.coroutines.QLaNltKD $coroutineScope;
    final /* synthetic */ androidx.compose.runtime.AjKBk $displayCount$delegate;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $hasBeenVisible$delegate;
    final /* synthetic */ androidx.compose.runtime.Wg91SLQ $lastDismissedMs$delegate;
    final /* synthetic */ SimpleNudgeSpec $spec;
    final /* synthetic */ androidx.compose.material3.HTDmd $tooltipState;
    int label;

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$3$1$1", f = "DynamicLayout.kt", i = {}, l = {1460}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnalyticsEngine $analyticsEngine;
        final /* synthetic */ LayoutComponent $anchorComponent;
        final /* synthetic */ BindsValue $bindValue;
        final /* synthetic */ String $componentPath;
        final /* synthetic */ String $tmpl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LayoutComponent layoutComponent, BindsValue bindsValue, AnalyticsEngine analyticsEngine, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$anchorComponent = layoutComponent;
            this.$bindValue = bindsValue;
            this.$analyticsEngine = analyticsEngine;
            this.$tmpl = str;
            this.$componentPath = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$anchorComponent, this.$bindValue, this.$analyticsEngine, this.$tmpl, this.$componentPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LayoutComponent layoutComponent = this.$anchorComponent;
                BindsValue bindsValue = this.$bindValue;
                AnalyticsEngine analyticsEngine = this.$analyticsEngine;
                String str = this.$tmpl;
                String str2 = this.$componentPath + "/nudge";
                ActionEvent actionEvent = ActionEvent.ON_APPEAR;
                this.label = 1;
                if (DynamicLayoutKt.emitSimpleNudgeNamedAnalytics$default(layoutComponent, bindsValue, analyticsEngine, str, str2, actionEvent, null, this, 64, null) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$3$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$SprintSimpleNudgeHost$3$1$2", f = "DynamicLayout.kt", i = {}, l = {1474}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnalyticsEngine $analyticsEngine;
        final /* synthetic */ LayoutComponent $anchorComponent;
        final /* synthetic */ BindsValue $bindValue;
        final /* synthetic */ String $componentPath;
        final /* synthetic */ SimpleNudgeSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LayoutComponent layoutComponent, BindsValue bindsValue, AnalyticsEngine analyticsEngine, SimpleNudgeSpec simpleNudgeSpec, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$anchorComponent = layoutComponent;
            this.$bindValue = bindsValue;
            this.$analyticsEngine = analyticsEngine;
            this.$spec = simpleNudgeSpec;
            this.$componentPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$anchorComponent, this.$bindValue, this.$analyticsEngine, this.$spec, this.$componentPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LayoutComponent layoutComponent = this.$anchorComponent;
                BindsValue bindsValue = this.$bindValue;
                AnalyticsEngine analyticsEngine = this.$analyticsEngine;
                SimpleNudgeAnalyticsConfig analytics = this.$spec.getAnalytics();
                String dismissEvent = analytics != null ? analytics.getDismissEvent() : null;
                String str = this.$componentPath + "/nudge";
                ActionEvent actionEvent = ActionEvent.ON_DISAPPEAR;
                this.label = 1;
                if (DynamicLayoutKt.emitSimpleNudgeNamedAnalytics$default(layoutComponent, bindsValue, analyticsEngine, dismissEvent, str, actionEvent, null, this, 64, null) == coroutine_suspended) {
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
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLayoutKt$SprintSimpleNudgeHost$3$1(androidx.compose.material3.HTDmd hTDmd, SimpleNudgeSpec simpleNudgeSpec, kotlinx.coroutines.QLaNltKD qLaNltKD, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.AjKBk ajKBk, LayoutComponent layoutComponent, BindsValue bindsValue, AnalyticsEngine analyticsEngine, String str, androidx.compose.runtime.Wg91SLQ wg91SLQ, Continuation<? super DynamicLayoutKt$SprintSimpleNudgeHost$3$1> continuation) {
        super(2, continuation);
        this.$tooltipState = hTDmd;
        this.$spec = simpleNudgeSpec;
        this.$coroutineScope = qLaNltKD;
        this.$hasBeenVisible$delegate = fjjWA4N;
        this.$displayCount$delegate = ajKBk;
        this.$anchorComponent = layoutComponent;
        this.$bindValue = bindsValue;
        this.$analyticsEngine = analyticsEngine;
        this.$componentPath = str;
        this.$lastDismissedMs$delegate = wg91SLQ;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DynamicLayoutKt$SprintSimpleNudgeHost$3$1(this.$tooltipState, this.$spec, this.$coroutineScope, this.$hasBeenVisible$delegate, this.$displayCount$delegate, this.$anchorComponent, this.$bindValue, this.$analyticsEngine, this.$componentPath, this.$lastDismissedMs$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$tooltipState.isVisible()) {
            DynamicLayoutKt.SprintSimpleNudgeHost$lambda$160(this.$hasBeenVisible$delegate, true);
            androidx.compose.runtime.AjKBk ajKBk = this.$displayCount$delegate;
            ajKBk.dUI84(ajKBk.zDWsfFRp() + 1);
            String strPickSimpleImpressionTemplate = DynamicLayoutKt.pickSimpleImpressionTemplate(this.$spec);
            if (strPickSimpleImpressionTemplate != null) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$coroutineScope, null, null, new AnonymousClass1(this.$anchorComponent, this.$bindValue, this.$analyticsEngine, strPickSimpleImpressionTemplate, this.$componentPath, null), 3, null);
            }
        } else if (DynamicLayoutKt.SprintSimpleNudgeHost$lambda$159(this.$hasBeenVisible$delegate)) {
            this.$lastDismissedMs$delegate.nyeBEo(TimeUtils_androidKt.currentTimeMillis());
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$coroutineScope, null, null, new AnonymousClass2(this.$anchorComponent, this.$bindValue, this.$analyticsEngine, this.$spec, this.$componentPath, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((DynamicLayoutKt$SprintSimpleNudgeHost$3$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
