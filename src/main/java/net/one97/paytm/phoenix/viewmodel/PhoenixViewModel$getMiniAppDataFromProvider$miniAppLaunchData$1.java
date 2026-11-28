package net.one97.paytm.phoenix.viewmodel;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.phoenix.provider.AppData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n"}, d2 = {"<anonymous>", "", "appData", "Lnet/one97/paytm/phoenix/provider/AppData;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "net.one97.paytm.phoenix.viewmodel.PhoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1", f = "PhoenixViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class PhoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1 extends SuspendLambda implements Function2<AppData, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PhoenixViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1(PhoenixViewModel phoenixViewModel, Continuation<? super PhoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1> continuation) {
        super(2, continuation);
        this.this$0 = phoenixViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1 phoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1 = new PhoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1(this.this$0, continuation);
        phoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1.L$0 = obj;
        return phoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AppData appData = (AppData) this.L$0;
        if (appData instanceof AppData.AppDataInvalid) {
            this.this$0.getPhoenixLaunchAnalytics().uYRSwDm(((AppData.AppDataInvalid) appData).getErrorMessage());
        } else if (appData instanceof AppData.AppDataValid) {
            this.this$0.getPhoenixLaunchAnalytics().yxejkub();
        } else if (!(appData instanceof AppData.AppDataPending)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AppData appData, Continuation<? super Unit> continuation) {
        return ((PhoenixViewModel$getMiniAppDataFromProvider$miniAppLaunchData$1) create(appData, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
