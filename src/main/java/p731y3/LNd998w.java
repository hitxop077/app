package p731y3;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements RFQ3AA8 {
    public final p673w3.MY3jR aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;
        public final /* synthetic */ CJRCommonNetworkCallBuilder vo5p9AUA;

        public MY3jR(Continuation continuation, CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder) {
            this.njNibPNp = continuation;
            this.vo5p9AUA = cJRCommonNetworkCallBuilder;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (networkCustomError != null) {
                Continuation continuation = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(networkCustomError)));
                return;
            }
            Continuation continuation2 = this.njNibPNp;
            Result.Companion companion2 = Result.INSTANCE;
            continuation2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Error " + i10 + ", url: " + this.vo5p9AUA.getUrl()))));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof AAnYcst) {
                this.njNibPNp.resumeWith(Result.m429constructorimpl(iJRPaytmDataModel));
                return;
            }
            Continuation continuation = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Response is null, url: " + this.vo5p9AUA.getUrl()))));
        }
    }

    public LNd998w(Context context, p673w3.MY3jR configStore) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        this.eszJ2B0a = context;
        this.aXYSYCVY = configStore;
    }

    @Override // p731y3.RFQ3AA8
    public Object eszJ2B0a(Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        HashMap mapOsx7Pl0E = Lx1jI.osx7Pl0E(new HashMap(), this.eszJ2B0a);
        CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
        cJRCommonNetworkCallBuilder.setContext(this.eszJ2B0a);
        cJRCommonNetworkCallBuilder.setUrl(this.aXYSYCVY.eszJ2B0a());
        cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.CHAT);
        cJRCommonNetworkCallBuilder.setForceReceiveUiThread(false);
        cJRCommonNetworkCallBuilder.setType(CJRCommonNetworkCall.MethodType.GET);
        cJRCommonNetworkCallBuilder.setRequestHeaders(mapOsx7Pl0E);
        cJRCommonNetworkCallBuilder.setModel(new AAnYcst(null, 1, null));
        cJRCommonNetworkCallBuilder.setDefaultParamsNeeded(true);
        cJRCommonNetworkCallBuilder.setShouldSkipCache(true);
        cJRCommonNetworkCallBuilder.setmEnableHeaderCaching(false);
        cJRCommonNetworkCallBuilder.setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT);
        cJRCommonNetworkCallBuilder.setScreenName("EMQX");
        cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(new MY3jR(safeContinuation, cJRCommonNetworkCallBuilder));
        cJRCommonNetworkCallBuilder.build().performNetworkRequestWithId();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
