package net.one97.storefront.network;

import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH&J$\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/network/SFDataCallbackListener;", "", "listener", "Lnet/one97/storefront/network/SFCallbackListener;", "<init>", "(Lnet/one97/storefront/network/SFCallbackListener;)V", "onSuccess", "", "data", "Lkotlin/Pair;", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "onFailure", "errorCode", "", "dataModel", "Lcom/paytm/network/model/IJRPaytmDataModel;", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SFDataCallbackListener {
    public static final int $stable = 8;
    private final SFCallbackListener listener;

    public SFDataCallbackListener() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public void onFailure(int errorCode, IJRPaytmDataModel dataModel, NetworkCustomError networkCustomError) {
        SFCallbackListener sFCallbackListener = this.listener;
        if (sFCallbackListener != null) {
            sFCallbackListener.onFailure(errorCode, dataModel, networkCustomError);
        }
    }

    public abstract void onSuccess(Pair<? extends HomeResponse, SanitizedResponseModel> data);

    public SFDataCallbackListener(SFCallbackListener sFCallbackListener) {
        this.listener = sFCallbackListener;
    }

    public /* synthetic */ SFDataCallbackListener(SFCallbackListener sFCallbackListener, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : sFCallbackListener);
    }
}
