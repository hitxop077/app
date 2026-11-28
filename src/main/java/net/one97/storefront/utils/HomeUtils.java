package net.one97.storefront.utils;

import android.content.Context;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SFContainerImpl;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.ForceReloadHomeModel;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0004*\u00012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0003R\u001a\u0010\u001d\u001a\u00020\u001c8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u001c8\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R(\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b\u0014\u0010)R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0#8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R#\u00101\u001a\n ,*\u0004\u0018\u00010\u00060\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00065"}, d2 = {"Lnet/one97/storefront/utils/HomeUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "getMoneyTransferUrl", "(Landroid/content/Context;)Ljava/lang/String;", "message", "", "threadNameRequired", "", "d", "(Ljava/lang/String;Z)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "isProhibittedView", "(Lnet/one97/storefront/modal/sfcommon/View;)Z", "uniqueOrderID", "setForceRefreshLiveData", "(Ljava/lang/String;)V", "Lcom/paytm/network/model/IJRPaytmDataModel;", "dataModel", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getParsedResponse", "(Lcom/paytm/network/model/IJRPaytmDataModel;)Lnet/one97/storefront/view/viewmodel/HomeResponse;", "resetLiveData", "", "DATA_SOURCE_UNKNOWN", "I", "getDATA_SOURCE_UNKNOWN", "()I", "DATA_SOURCE_NETWORK", "getDATA_SOURCE_NETWORK", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/modal/ForceReloadHomeModel;", "forceRefreshLiveData", "Landroidx/lifecycle/AfGFIA;", "getForceRefreshLiveData", "()Landroidx/lifecycle/AfGFIA;", "(Landroidx/lifecycle/AfGFIA;)V", "widgetRefreshOnTransactionLiveData", "getWidgetRefreshOnTransactionLiveData", "kotlin.jvm.PlatformType", "TAG$delegate", "Lkotlin/Lazy;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "net/one97/storefront/utils/HomeUtils$disAllowedViews$1", "disAllowedViews", "Lnet/one97/storefront/utils/HomeUtils$disAllowedViews$1;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeUtils {
    public static final HomeUtils INSTANCE = new HomeUtils();
    private static final int DATA_SOURCE_UNKNOWN = 1004;
    private static final int DATA_SOURCE_NETWORK = 1005;
    private static androidx.lifecycle.AfGFIA forceRefreshLiveData = new androidx.lifecycle.AfGFIA();
    private static final androidx.lifecycle.AfGFIA widgetRefreshOnTransactionLiveData = new androidx.lifecycle.AfGFIA();

    /* JADX INFO: renamed from: TAG$delegate, reason: from kotlin metadata */
    private static final Lazy TAG = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.utils.RkdvoZ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeUtils.TAG_delegate$lambda$0();
        }
    });
    private static final HomeUtils$disAllowedViews$1 disAllowedViews = new HomeUtils$disAllowedViews$1();
    public static final int $stable = 8;

    private HomeUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TAG_delegate$lambda$0() {
        return HomeUtils.class.getSimpleName();
    }

    @JvmStatic
    public static final void d(String message, boolean threadNameRequired) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        if (LogUtils.isLogsEnabled()) {
            if (threadNameRequired) {
                str = " Thread = " + Thread.currentThread().getName();
            } else {
                str = "";
            }
            LogUtils.d(INSTANCE.getTAG(), message + str);
        }
    }

    public static /* synthetic */ void d$default(String str, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        d(str, z10);
    }

    @JvmStatic
    public static final String getMoneyTransferUrl(Context context) {
        ISFCommunicationListener communicationListener;
        Intrinsics.checkNotNullParameter(context, "context");
        SFArtifact sFArtifact = SFArtifact.getInstance();
        String gTMUrl = (sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) ? null : communicationListener.getGTMUrl(SFConstants.KEY_HOME_MONEY_TRANSFER_URL);
        if (gTMUrl == null || gTMUrl.length() == 0) {
            gTMUrl = SFConstants.NEW_HOME_MONEY_TRANSFER_URL;
        }
        StringBuilder sb2 = new StringBuilder(gTMUrl);
        sb2.append(p497q7.Bv3FS.eLbhX59K(context, false));
        sb2.append("&device=android");
        sb2.append("&resolution=" + p497q7.LNd998w.zDWsfFRp(context));
        return sb2.toString();
    }

    private final String getTAG() {
        return (String) TAG.getValue();
    }

    public final int getDATA_SOURCE_NETWORK() {
        return DATA_SOURCE_NETWORK;
    }

    public final int getDATA_SOURCE_UNKNOWN() {
        return DATA_SOURCE_UNKNOWN;
    }

    public final androidx.lifecycle.AfGFIA getForceRefreshLiveData() {
        return forceRefreshLiveData;
    }

    public final HomeResponse getParsedResponse(IJRPaytmDataModel dataModel) {
        d$default("Converting to Home pojo wrt SF" + Thread.currentThread().getName(), false, 2, null);
        return dataModel instanceof StringResponseModel ? (HomeResponse) SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, ((StringResponseModel) dataModel).getRawResponse(), HomeResponse.class, false, 4, null) : (HomeResponse) SFGsonUtils.INSTANCE.getSFPojoWithoutCoroutine(dataModel, HomeResponse.class);
    }

    public final androidx.lifecycle.AfGFIA getWidgetRefreshOnTransactionLiveData() {
        return widgetRefreshOnTransactionLiveData;
    }

    public final boolean isProhibittedView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return disAllowedViews.contains((Object) view.getType());
    }

    public final void resetLiveData() {
        forceRefreshLiveData = new androidx.lifecycle.AfGFIA();
    }

    public final void setForceRefreshLiveData(androidx.lifecycle.AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        forceRefreshLiveData = afGFIA;
    }

    public final void setForceRefreshLiveData(String uniqueOrderID) {
        Intrinsics.checkNotNullParameter(uniqueOrderID, "uniqueOrderID");
        SFInterface sFInterface = SFInterface.INSTANCE;
        sFInterface.log("In HomeUtils calling updating " + forceRefreshLiveData + " with value (" + uniqueOrderID + ")");
        forceRefreshLiveData.setValue(new ForceReloadHomeModel(uniqueOrderID));
        androidx.lifecycle.AfGFIA afGFIA = forceRefreshLiveData;
        sFInterface.log("In HomeUtils after updating " + afGFIA + " with value (" + afGFIA.getValue() + ")");
        if (uniqueOrderID.equals(SFContainerImpl.REFRESH_TAG) || uniqueOrderID.equals(p497q7.SFMiYa.URL_TYPE_FLYOUT)) {
            return;
        }
        widgetRefreshOnTransactionLiveData.setValue(Boolean.TRUE);
    }
}
