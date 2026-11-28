package net.one97.paytm.nativesdk.common.viewmodel;

import androidx.lifecycle.Q5YIo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.PaytmSDK;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0013\u001a\u00020\u0010*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/nativesdk/common/viewmodel/BaseNativeViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "onCleared", "Lkotlinx/coroutines/IMpOqqn;", "job", "Lkotlinx/coroutines/IMpOqqn;", "getJob", "()Lkotlinx/coroutines/IMpOqqn;", "Lkotlinx/coroutines/QChIE25g;", "handler", "Lkotlinx/coroutines/QChIE25g;", "getHandler", "()Lkotlinx/coroutines/QChIE25g;", "Lkotlinx/coroutines/QLaNltKD;", "getViewModelScope", "(Landroidx/lifecycle/Q5YIo;)Lkotlinx/coroutines/QLaNltKD;", "viewModelScope", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseNativeViewModel extends Q5YIo {
    public static final int $stable = 8;
    private final IMpOqqn job = S104V.aXYSYCVY(null, 1, null);
    private final QChIE25g handler = new BaseNativeViewModel$special$$inlined$CoroutineExceptionHandler$1(QChIE25g.mK94T);

    public final QChIE25g getHandler() {
        return this.handler;
    }

    public final IMpOqqn getJob() {
        return this.job;
    }

    public final QLaNltKD getViewModelScope(Q5YIo q5YIo) {
        Intrinsics.checkNotNullParameter(q5YIo, "<this>");
        return YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K().plus(this.job).plus(this.handler));
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        try {
            IDClkQ0.MY3jR.eszJ2B0a(this.job, null, 1, null);
        } catch (Exception e10) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException("BaseNativeViewModel", "Coroutine clear exception caught", e10);
            }
        } catch (Throwable th2) {
            if (PaytmSDK.getCallbackListener() != null) {
                PaytmSDK.getCallbackListener().logException("BaseNativeViewModel", "Coroutine verify exception caught", th2);
            }
        }
        super.onCleared();
    }
}
