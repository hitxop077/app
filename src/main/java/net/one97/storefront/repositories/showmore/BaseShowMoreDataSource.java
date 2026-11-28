package net.one97.storefront.repositories.showmore;

import android.content.Context;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.Status;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000eJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0002\b\u0012J\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a"}, d2 = {"Lnet/one97/storefront/repositories/showmore/BaseShowMoreDataSource;", "Lnet/one97/storefront/repositories/showmore/IShowMoreDataSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext$storefront_release", "()Landroid/content/Context;", "handleSuccessResponse", "Lnet/one97/storefront/network/Resource;", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "reqType", "Lnet/one97/storefront/network/RequestType;", "response", "handleSuccessResponse$storefront_release", "handleErrorResponse", AddMoneyConstants.THIRD_PARTY_ERROR, "", "handleErrorResponse$storefront_release", "constructCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "errorType", "Lcom/paytm/network/model/NetworkCustomError$ErrorType;", "statusCode", "", "constructCustomError$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseShowMoreDataSource implements IShowMoreDataSource {
    public static final int $stable = 8;
    private final Context context;

    public BaseShowMoreDataSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final NetworkCustomError constructCustomError$storefront_release(NetworkCustomError.ErrorType errorType, int statusCode) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        NetworkCustomError networkCustomError = new NetworkCustomError();
        networkCustomError.setErrorType(errorType);
        networkCustomError.setStatusCode(statusCode);
        return networkCustomError;
    }

    /* JADX INFO: renamed from: getContext$storefront_release, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public final Resource<HomeResponse> handleErrorResponse$storefront_release(RequestType reqType, Throwable error) {
        Intrinsics.checkNotNullParameter(reqType, "reqType");
        Resource<HomeResponse> resourceBuild = new Resource.Builder().requestType(reqType).error(error).status(Status.FAIL).build();
        Intrinsics.checkNotNullExpressionValue(resourceBuild, "build(...)");
        return resourceBuild;
    }

    public final Resource<HomeResponse> handleSuccessResponse$storefront_release(RequestType reqType, HomeResponse response) {
        Intrinsics.checkNotNullParameter(reqType, "reqType");
        Intrinsics.checkNotNullParameter(response, "response");
        Resource<HomeResponse> resourceBuild = new Resource.Builder().requestType(reqType).body(response).status(Status.SUCCESS).build();
        Intrinsics.checkNotNullExpressionValue(resourceBuild, "build(...)");
        return resourceBuild;
    }
}
