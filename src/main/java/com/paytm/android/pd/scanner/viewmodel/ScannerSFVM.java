package com.paytm.android.pd.scanner.viewmodel;

import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/paytm/android/pd/scanner/viewmodel/ScannerSFVM;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "remainingCount", "", "wsnPLH", "(I)V", "Lkotlinx/coroutines/flow/AliKj1I;", "njNibPNp", "Lkotlinx/coroutines/flow/AliKj1I;", "_sfItemRemovedFlow", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "vo5p9AUA", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "q621agW", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "sfItemRemovedFlow", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScannerSFVM extends Q5YIo {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final AliKj1I _sfItemRemovedFlow;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Qq2TyU2J sfItemRemovedFlow;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ int $remainingCount;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$remainingCount = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScannerSFVM.this.new MY3jR(this.$remainingCount, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = ScannerSFVM.this._sfItemRemovedFlow;
                Integer numBoxInt = Boxing.boxInt(this.$remainingCount);
                this.label = 1;
                if (aliKj1I.emit(numBoxInt, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ScannerSFVM() {
        AliKj1I aliKj1IAXYSYCVY = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._sfItemRemovedFlow = aliKj1IAXYSYCVY;
        this.sfItemRemovedFlow = Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
    }

    /* JADX INFO: renamed from: q621agW, reason: from getter */
    public final Qq2TyU2J getSfItemRemovedFlow() {
        return this.sfItemRemovedFlow;
    }

    public final void wsnPLH(int remainingCount) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new MY3jR(remainingCount, null), 3, null);
    }
}
