package net.one97.storefront.widgets.component.smarticongrid;

import android.content.Context;
import android.os.AsyncTask;
import androidx.lifecycle.AfGFIA;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SFContainerCacheManager;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.Status;
import net.one97.storefront.utils.CategoryImpressionAndApiHandler;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"net/one97/storefront/widgets/component/smarticongrid/SmartIconGridRepository$callCategoryAPI$request$1", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "onApiSuccess", "", "dataModel", "Lcom/paytm/network/model/IJRPaytmDataModel;", "handleErrorCode", "i", "", "ijrPaytmDataModel", "networkCustomError", "Lcom/paytm/network/model/NetworkCustomError;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconGridRepository$callCategoryAPI$request$1 implements PaytmCommonApiListener {
    final /* synthetic */ String $categoryUrl;
    final /* synthetic */ Context $context;
    final /* synthetic */ boolean $forceCall;
    final /* synthetic */ AfGFIA $liveData;

    public SmartIconGridRepository$callCategoryAPI$request$1(Context context, String str, AfGFIA afGFIA, boolean z10) {
        this.$context = context;
        this.$categoryUrl = str;
        this.$liveData = afGFIA;
        this.$forceCall = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onApiSuccess$lambda$0(IJRPaytmDataModel iJRPaytmDataModel, Context context, String str, AfGFIA afGFIA) {
        CategoryImpressionAndApiHandler.INSTANCE.setFirstApiCallFromCategoryPopup(false);
        HomeResponse parsedResponse = HomeUtils.INSTANCE.getParsedResponse(iJRPaytmDataModel);
        Resource resourceBuild = new Resource.Builder().body(parsedResponse).status(Status.SUCCESS).build();
        new SFContainerCacheManager().writeStoreFrontCacheResponse(context, parsedResponse, str);
        afGFIA.postValue(resourceBuild);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
        Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        try {
            if (this.$forceCall) {
                this.$liveData.setValue(new Resource.Builder().status(Status.FAIL).build());
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(final IJRPaytmDataModel dataModel) {
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        if (dataModel instanceof StringResponseModel) {
            Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
            final Context context = this.$context;
            final String str = this.$categoryUrl;
            final AfGFIA afGFIA = this.$liveData;
            executor.execute(new Runnable() { // from class: net.one97.storefront.widgets.component.smarticongrid.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    SmartIconGridRepository$callCategoryAPI$request$1.onApiSuccess$lambda$0(dataModel, context, str, afGFIA);
                }
            });
        }
    }
}
