package net.one97.storefront.client;

import androidx.lifecycle.RNKsLmd;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.Status;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0003H&¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/client/SFDataObserver;", "Landroidx/lifecycle/RNKsLmd;", "Lnet/one97/storefront/network/Resource;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "<init>", "()V", "t", "", "onChanged", "(Lnet/one97/storefront/network/Resource;)V", "Lnet/one97/storefront/network/RequestType;", "requestType", "", AddMoneyConstants.THIRD_PARTY_ERROR, "onSanitizationFailure", "(Lnet/one97/storefront/network/RequestType;Ljava/lang/Throwable;)V", "data", "onSanitizationSuccess", "(Lnet/one97/storefront/network/RequestType;Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "onRenderComplete", "", "isAutoRenderEnabled", "()Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SFDataObserver implements RNKsLmd {
    public static final int $stable = 0;

    public boolean isAutoRenderEnabled() {
        return true;
    }

    public abstract void onRenderComplete(RequestType requestType, SanitizedResponseModel data);

    public void onSanitizationFailure(RequestType requestType, Throwable error) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
    }

    public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // androidx.lifecycle.RNKsLmd
    public void onChanged(Resource<SanitizedResponseModel> t10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        LogUtils.d("SFManagerServiceImpl", "SFDataObserver onchange called");
        if (t10.getStatus() != Status.SUCCESS) {
            RequestType requestType = t10.getRequestType();
            Intrinsics.checkNotNullExpressionValue(requestType, "getRequestType(...)");
            onSanitizationFailure(requestType, t10.getError());
        } else {
            RequestType requestType2 = t10.getRequestType();
            Intrinsics.checkNotNullExpressionValue(requestType2, "getRequestType(...)");
            SanitizedResponseModel data = t10.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            onSanitizationSuccess(requestType2, data);
        }
    }
}
