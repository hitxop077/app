package net.one97.storefront.repositories;

import android.content.Context;
import android.os.AsyncTask;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lnet/one97/storefront/repositories/RecoDismissalRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "dismissRecoApi", "", "api", "", "onSuccess", "Lkotlin/Function0;", "onFailure", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoDismissalRepository {
    public static final int $stable = 8;
    private final Context context;

    public RecoDismissalRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismissRecoApi$lambda$0(String str, final Function0 function0, final Function0 function1) {
        Context context = SFArtifact.getInstance().getContext();
        CJRCommonNetworkCallBuilder paytmCommonApiListener = new CJRCommonNetworkCallBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.GET).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("/").setUrl(str).setModel(new StringResponseModel()).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.storefront.repositories.RecoDismissalRepository$dismissRecoApi$1$networkCallBuilder$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int p10, IJRPaytmDataModel p11, NetworkCustomError p12) {
                function1.invoke();
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel p10) {
                function0.invoke();
            }
        });
        SFUtils sFUtils = SFUtils.INSTANCE;
        Intrinsics.checkNotNull(context);
        paytmCommonApiListener.setRequestHeaders(sFUtils.getRequestHeaders$storefront_release(context, new HashMap<>()));
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = paytmCommonApiListener.build();
        cJRCommonNetworkCallBuild.setDefaultParamsNeeded(false);
        cJRCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void dismissRecoApi(final String api, final Function0<Unit> onSuccess, final Function0<Unit> onFailure) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.storefront.repositories.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                RecoDismissalRepository.dismissRecoApi$lambda$0(api, onSuccess, onFailure);
            }
        });
    }

    public final Context getContext() {
        return this.context;
    }
}
