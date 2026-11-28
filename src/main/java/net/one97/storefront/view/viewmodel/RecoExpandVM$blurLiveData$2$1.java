package net.one97.storefront.view.viewmodel;

import android.graphics.Bitmap;
import androidx.lifecycle.AfGFIA;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.utils.RecoExpandHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewmodel.RecoExpandVM$blurLiveData$2$1", f = "RecoExpandVM.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
public final class RecoExpandVM$blurLiveData$2$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ AfGFIA $livedata;
    final /* synthetic */ RecoExpandHelper $recoExpandHelper;
    int label;
    final /* synthetic */ RecoExpandVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecoExpandVM$blurLiveData$2$1(RecoExpandHelper recoExpandHelper, RecoExpandVM recoExpandVM, AfGFIA afGFIA, Continuation<? super RecoExpandVM$blurLiveData$2$1> continuation) {
        super(2, continuation);
        this.$recoExpandHelper = recoExpandHelper;
        this.this$0 = recoExpandVM;
        this.$livedata = afGFIA;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecoExpandVM$blurLiveData$2$1(this.$recoExpandHelper, this.this$0, this.$livedata, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            RecoExpandHelper recoExpandHelper = this.$recoExpandHelper;
            String str = this.this$0.blurFileName;
            this.label = 1;
            obj = recoExpandHelper.getBlurImage$storefront_release(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.$livedata.setValue(bitmap);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((RecoExpandVM$blurLiveData$2$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
