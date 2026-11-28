package net.one97.paytm.nativesdk.common.view.proceedButton;

import androidx.lifecycle.AfGFIA;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.Qq2TyU2J;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.nativesdk.Utils.SingleLiveEvent;
import net.one97.paytm.nativesdk.common.viewmodel.BaseNativeViewModel;
import net.one97.paytm.nativesdk.flux.PGWalletReactivationEventFluxSubscriber;
import net.one97.paytm.nativesdk.paymethods.listeners.OnWalletReactivationListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0003J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0003R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040#8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b$\u0010%\u0012\u0004\b&\u0010\u0003R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonViewModel;", "Lnet/one97/paytm/nativesdk/common/viewmodel/BaseNativeViewModel;", "<init>", "()V", "", "btnClicked", "", "onProceedButtonClicked", "(Z)V", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "registerProceedButton", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonState;", "state", "updateProceedButtonState", "(Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonState;)V", "stopLoading", "startLoading", "Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationListener;", "listener", "subscribeWalletReactivation", "(Lnet/one97/paytm/nativesdk/paymethods/listeners/OnWalletReactivationListener;)V", "onCleared", "cancelSubscription", "Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "Lnet/one97/paytm/nativesdk/common/view/proceedButton/ProceedButtonEvent;", "eventLiveData", "Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "getEventLiveData", "()Lnet/one97/paytm/nativesdk/Utils/SingleLiveEvent;", "Landroidx/lifecycle/AfGFIA;", "eventStateData", "Landroidx/lifecycle/AfGFIA;", "getEventStateData", "()Landroidx/lifecycle/AfGFIA;", "Lkotlinx/coroutines/flow/AliKj1I;", "channel", "Lkotlinx/coroutines/flow/AliKj1I;", "getChannel$annotations", "Lkotlinx/coroutines/IDClkQ0;", "subscriberJob", "Lkotlinx/coroutines/IDClkQ0;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProceedButtonViewModel extends BaseNativeViewModel {
    public static final int $stable = 8;
    private IDClkQ0 subscriberJob;
    private final SingleLiveEvent<ProceedButtonEvent> eventLiveData = new SingleLiveEvent<>();
    private final AfGFIA eventStateData = new AfGFIA();
    private final AliKj1I channel = RNKsLmd.aXYSYCVY(0, 0, null, 7, null);

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonViewModel$onProceedButtonClicked$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.nativesdk.common.view.proceedButton.ProceedButtonViewModel$onProceedButtonClicked$1", f = "ProceedButtonViewModel.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $btnClicked;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$btnClicked = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ProceedButtonViewModel.this.new AnonymousClass1(this.$btnClicked, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = ProceedButtonViewModel.this.channel;
                Boolean boolBoxBoolean = Boxing.boxBoolean(this.$btnClicked);
                this.label = 1;
                if (aliKj1I.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final void cancelSubscription() {
        IDClkQ0 iDClkQ0 = this.subscriberJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    public final SingleLiveEvent<ProceedButtonEvent> getEventLiveData() {
        return this.eventLiveData;
    }

    public final AfGFIA getEventStateData() {
        return this.eventStateData;
    }

    @Override // net.one97.paytm.nativesdk.common.viewmodel.BaseNativeViewModel, androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        cancelSubscription();
    }

    public final void onProceedButtonClicked(boolean btnClicked) {
        Lx1jI.zDWsfFRp(getViewModelScope(this), null, null, new AnonymousClass1(btnClicked, null), 3, null);
    }

    public final Qq2TyU2J registerProceedButton() {
        return this.channel;
    }

    public final void startLoading() {
        this.eventLiveData.setValue(ProceedButtonEvent.StartProceedProgress.INSTANCE);
    }

    public final void stopLoading() {
        this.eventLiveData.setValue(ProceedButtonEvent.HideProceedProgress.INSTANCE);
    }

    public final void subscribeWalletReactivation(OnWalletReactivationListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.subscriberJob = new PGWalletReactivationEventFluxSubscriber(listener).subscribe();
    }

    public final void updateProceedButtonState(ProceedButtonState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.eventStateData.setValue(state);
    }

    private static /* synthetic */ void getChannel$annotations() {
    }
}
