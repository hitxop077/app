package com.paytm.sprint.sdk;

import androidx.compose.runtime.QwG7ExJ;
import com.paytm.sprint.sdk.debug.RenderTraceBuffer;
import com.paytm.sprint.sdk.debug.SprintLogger;
import com.paytm.sprint.sdk.monitoring.RenderCycle;
import com.paytm.sprint.sdk.sdui.actions.SheetHeightCacheInfo;
import com.paytm.sprint.sdk.sdui.actions.SprintSheetDebugInfo;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.paytm.sprint.sdk.SprintScreenKt$SprintScreen$10$1", f = "SprintScreen.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
public final class SprintScreenKt$SprintScreen$10$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $contentReady;
    final /* synthetic */ fxz8mb.LNd998w $density;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $lastMeasuredHeightPx$delegate;
    final /* synthetic */ QwG7ExJ $liveDebugMode$delegate;
    final /* synthetic */ SprintModel $model;
    final /* synthetic */ Function1<Double, Unit> $onSheetContentHeight;
    final /* synthetic */ Function1<SheetHeightCacheInfo, Unit> $onSheetHeightCache;
    final /* synthetic */ long $settleMs;
    final /* synthetic */ SprintSheetDebugInfo $sheetDebugInfo;
    final /* synthetic */ QwG7ExJ $uiState$delegate;
    final /* synthetic */ SprintScreenViewModel $vm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SprintScreenKt$SprintScreen$10$1(boolean z10, long j10, fxz8mb.LNd998w lNd998w, SprintModel sprintModel, SprintScreenViewModel sprintScreenViewModel, SprintSheetDebugInfo sprintSheetDebugInfo, Function1<? super Double, Unit> function1, Function1<? super SheetHeightCacheInfo, Unit> function2, androidx.compose.runtime.FjjWA4N fjjWA4N, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, Continuation<? super SprintScreenKt$SprintScreen$10$1> continuation) {
        super(2, continuation);
        this.$contentReady = z10;
        this.$settleMs = j10;
        this.$density = lNd998w;
        this.$model = sprintModel;
        this.$vm = sprintScreenViewModel;
        this.$sheetDebugInfo = sprintSheetDebugInfo;
        this.$onSheetContentHeight = function1;
        this.$onSheetHeightCache = function2;
        this.$lastMeasuredHeightPx$delegate = fjjWA4N;
        this.$uiState$delegate = qwG7ExJ;
        this.$liveDebugMode$delegate = qwG7ExJ2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SprintScreenKt$SprintScreen$10$1(this.$contentReady, this.$settleMs, this.$density, this.$model, this.$vm, this.$sheetDebugInfo, this.$onSheetContentHeight, this.$onSheetHeightCache, this.$lastMeasuredHeightPx$delegate, this.$uiState$delegate, this.$liveDebugMode$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1<SheetHeightCacheInfo, Unit> function1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$contentReady && SprintScreenKt.SprintScreen$lambda$31(this.$lastMeasuredHeightPx$delegate) > 0) {
                long j10 = this.$settleMs;
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        float fSprintScreen$lambda$31 = SprintScreenKt.SprintScreen$lambda$31(this.$lastMeasuredHeightPx$delegate) / this.$density.getDensity();
        Map<String, String> extras = this.$model.getExtras();
        String str = BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY;
        if (!Intrinsics.areEqual(extras.get(BottomSheetDismissPolicyKt.SHEET_HEIGHT_EXTRA_KEY), "wrap_content")) {
            str = "dialog_height";
        }
        SprintLogger sprintLogger = SprintLogger.INSTANCE;
        String str2 = this.$model.getExtras().get("screen");
        if (str2 == null) {
            str2 = Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
        int iSprintScreen$lambda$31 = SprintScreenKt.SprintScreen$lambda$31(this.$lastMeasuredHeightPx$delegate);
        long j11 = this.$settleMs;
        RenderCycle renderCycle = SprintScreenKt.SprintScreen$lambda$5(this.$uiState$delegate).getRenderCycle();
        RenderCycle renderCycle2 = SprintScreenKt.SprintScreen$lambda$5(this.$uiState$delegate).getRenderCycle();
        RenderCycle renderCycle3 = RenderCycle.COMPLETE;
        sprintLogger.d(SprintModalHeightCacheKt.MODAL_HEIGHT_LOG_TAG, "[screen=" + str2 + " " + str + "=wrap_content] measure settled " + iSprintScreen$lambda$31 + "px (" + fSprintScreen$lambda$31 + "dp) settleMs=" + j11 + " renderCycle=" + renderCycle + " persist=" + (renderCycle2 == renderCycle3));
        if (SprintScreenKt.SprintScreen$lambda$28(this.$liveDebugMode$delegate)) {
            RenderTraceBuffer renderTraceBuffer = this.$vm.getRenderTraceBuffer();
            int iSprintScreen$lambda$32 = SprintScreenKt.SprintScreen$lambda$31(this.$lastMeasuredHeightPx$delegate);
            long j12 = this.$settleMs;
            String strName = SprintScreenKt.SprintScreen$lambda$5(this.$uiState$delegate).getRenderCycle().name();
            SprintSheetDebugInfo sprintSheetDebugInfo = this.$sheetDebugInfo;
            Integer peekHeightPx = sprintSheetDebugInfo != null ? sprintSheetDebugInfo.getPeekHeightPx() : null;
            SprintSheetDebugInfo sprintSheetDebugInfo2 = this.$sheetDebugInfo;
            Integer seedHeightPx = sprintSheetDebugInfo2 != null ? sprintSheetDebugInfo2.getSeedHeightPx() : null;
            SprintSheetDebugInfo sprintSheetDebugInfo3 = this.$sheetDebugInfo;
            renderTraceBuffer.setSheetGeometry(new RenderTraceBuffer.SheetGeometryEntry(iSprintScreen$lambda$32, fSprintScreen$lambda$31, j12, strName, peekHeightPx, seedHeightPx, sprintSheetDebugInfo3 != null ? sprintSheetDebugInfo3.getCacheKey() : null));
        }
        Function1<Double, Unit> function2 = this.$onSheetContentHeight;
        if (function2 != null) {
            function2.invoke(Boxing.boxDouble(fSprintScreen$lambda$31));
        }
        if (SprintScreenKt.SprintScreen$lambda$5(this.$uiState$delegate).getRenderCycle() == renderCycle3 && (function1 = this.$onSheetHeightCache) != null) {
            function1.invoke(new SheetHeightCacheInfo(SprintScreenKt.SprintScreen$lambda$31(this.$lastMeasuredHeightPx$delegate), true));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SprintScreenKt$SprintScreen$10$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
