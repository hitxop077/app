package net.one97.storefront.utils;

import android.content.Context;
import android.net.Uri;
import android.os.Trace;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.storefront.client.SFInitEventModel;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.network.SFDataCallbackListener;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"net/one97/storefront/utils/SFNetworkHelper$fetchStorefrontResponse$networkCallBuilder$1", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "onApiSuccess", "", "model", "Lcom/paytm/network/model/IJRPaytmDataModel;", "handleErrorCode", "errorCode", "", "networkModel", "Lcom/paytm/network/model/NetworkCustomError;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFNetworkHelper$fetchStorefrontResponse$networkCallBuilder$1 implements PaytmCommonApiListener {
    final /* synthetic */ int $clientType;
    final /* synthetic */ Context $context;
    final /* synthetic */ IGAEnableListener $gaEnableListener;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ SFDataCallbackListener $listener;
    final /* synthetic */ Ref.ObjectRef<String> $modifiedUrl;
    final /* synthetic */ Function0<SanitizedResponseModel> $previousResponseModel;
    final /* synthetic */ RecoUtils $recoUtils;
    final /* synthetic */ SFInitEventModel $sfInitEventModel;
    final /* synthetic */ String $url;
    final /* synthetic */ VRequestModel $vRequestModel;
    final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
    final /* synthetic */ String $verticalName;

    public SFNetworkHelper$fetchStorefrontResponse$networkCallBuilder$1(String str, CJRCommonNetworkCall.VerticalId verticalId, Ref.ObjectRef<String> objectRef, SFInitEventModel sFInitEventModel, boolean z10, SFDataCallbackListener sFDataCallbackListener, String str2, int i10, IGAEnableListener iGAEnableListener, Function0<SanitizedResponseModel> function0, RecoUtils recoUtils, VRequestModel vRequestModel, Context context) {
        this.$url = str;
        this.$verticalId = verticalId;
        this.$modifiedUrl = objectRef;
        this.$sfInitEventModel = sFInitEventModel;
        this.$isRefresh = z10;
        this.$listener = sFDataCallbackListener;
        this.$verticalName = str2;
        this.$clientType = i10;
        this.$gaEnableListener = iGAEnableListener;
        this.$previousResponseModel = function0;
        this.$recoUtils = recoUtils;
        this.$vRequestModel = vRequestModel;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onApiSuccess$lambda$2(String str, final IJRPaytmDataModel iJRPaytmDataModel, CJRCommonNetworkCall.VerticalId verticalId, SFInitEventModel sFInitEventModel, final SFDataCallbackListener sFDataCallbackListener, final String str2, final int i10, final IGAEnableListener iGAEnableListener, final Function0 function0, final boolean z10, final RecoUtils recoUtils, final VRequestModel vRequestModel) {
        try {
            Trace.beginSection("parse-" + Uri.parse(str).getPath());
        } catch (Exception e10) {
            LogUtils.e("SFNetworkHelper", "Unexpected exception", e10);
        }
        final HomeResponse parsedResponseImpl = SFNetworkHelper.INSTANCE.getParsedResponseImpl(iJRPaytmDataModel, verticalId);
        Trace.endSection();
        if (sFInitEventModel != null && !sFInitEventModel.getDataMap().isEmpty() && parsedResponseImpl != null) {
            GaHandler gaHandler = GaHandler.getInstance();
            SFJsonObject dataMap = sFInitEventModel.getDataMap();
            String gaKey = parsedResponseImpl.getGaKey();
            Long pageId = parsedResponseImpl.getPageId();
            gaHandler.submitSFInitEvent(GAUtil.SF_INIT_EVENT, dataMap, gaKey, pageId != null ? pageId.toString() : null, sFInitEventModel.getPriority(), sFInitEventModel.getIsEncrypted());
        }
        Utils.runOnMainThread(new Runnable() { // from class: net.one97.storefront.utils.TPlO3
            @Override // java.lang.Runnable
            public final void run() {
                SFNetworkHelper$fetchStorefrontResponse$networkCallBuilder$1.onApiSuccess$lambda$2$lambda$1(iJRPaytmDataModel, sFDataCallbackListener, str2, i10, iGAEnableListener, function0, z10, recoUtils, parsedResponseImpl, vRequestModel);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onApiSuccess$lambda$2$lambda$1(IJRPaytmDataModel iJRPaytmDataModel, SFDataCallbackListener sFDataCallbackListener, String str, int i10, IGAEnableListener iGAEnableListener, Function0 function0, boolean z10, RecoUtils recoUtils, HomeResponse homeResponse, VRequestModel vRequestModel) {
        SFNetworkHelper.INSTANCE.handleApiResponseImpl(iJRPaytmDataModel, sFDataCallbackListener, str, i10, iGAEnableListener, function0, z10, recoUtils, homeResponse, vRequestModel);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int errorCode, IJRPaytmDataModel model, NetworkCustomError networkModel) {
        SFInitEventModel sFInitEventModel = this.$sfInitEventModel;
        if (sFInitEventModel != null) {
            String str = this.$url;
            if (!sFInitEventModel.getDataMap().isEmpty()) {
                GaHandler.getInstance().submitSFInitEvent(GAUtil.SF_INIT_EVENT, sFInitEventModel.getDataMap(), (String) StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null).get(0), null, sFInitEventModel.getPriority(), sFInitEventModel.getIsEncrypted());
            }
        }
        this.$listener.onFailure(errorCode, model, networkModel);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(final IJRPaytmDataModel model) {
        ISFCommunicationListener communicationListener;
        Long pageId;
        String string;
        if (!SFNetworkHelper.INSTANCE.isCallerVerticalHomeImpl(this.$url)) {
            Objects.toString(Thread.currentThread());
            final String str = this.$url;
            final CJRCommonNetworkCall.VerticalId verticalId = this.$verticalId;
            final SFInitEventModel sFInitEventModel = this.$sfInitEventModel;
            final SFDataCallbackListener sFDataCallbackListener = this.$listener;
            final String str2 = this.$verticalName;
            final int i10 = this.$clientType;
            final IGAEnableListener iGAEnableListener = this.$gaEnableListener;
            final Function0<SanitizedResponseModel> function0 = this.$previousResponseModel;
            final boolean z10 = this.$isRefresh;
            final RecoUtils recoUtils = this.$recoUtils;
            final VRequestModel vRequestModel = this.$vRequestModel;
            Utils.runBGTask(new Runnable() { // from class: net.one97.storefront.utils.Db8eU7XV
                @Override // java.lang.Runnable
                public final void run() {
                    SFNetworkHelper$fetchStorefrontResponse$networkCallBuilder$1.onApiSuccess$lambda$2(str, model, verticalId, sFInitEventModel, sFDataCallbackListener, str2, i10, iGAEnableListener, function0, z10, recoUtils, vRequestModel);
                }
            });
            return;
        }
        Objects.toString(Thread.currentThread());
        try {
            Trace.beginSection("parse-" + Uri.parse(this.$url).getPath());
        } catch (Exception e10) {
            LogUtils.e("SFNetworkHelper", "Unexpected exception", e10);
        }
        SFNetworkHelper sFNetworkHelper = SFNetworkHelper.INSTANCE;
        HomeResponse parsedResponseImpl = sFNetworkHelper.getParsedResponseImpl(model, this.$verticalId);
        String languageFromUrl = UrlUtils.getLanguageFromUrl(this.$modifiedUrl.element);
        if (languageFromUrl != null && languageFromUrl.length() != 0 && parsedResponseImpl != null) {
            parsedResponseImpl.setLanguageId(languageFromUrl);
        }
        Trace.endSection();
        SFInitEventModel sFInitEventModel2 = this.$sfInitEventModel;
        if (sFInitEventModel2 != null && !sFInitEventModel2.getDataMap().isEmpty() && parsedResponseImpl != null) {
            GaHandler gaHandler = GaHandler.getInstance();
            SFJsonObject dataMap = sFInitEventModel2.getDataMap();
            String gaKey = parsedResponseImpl.getGaKey();
            Long pageId2 = parsedResponseImpl.getPageId();
            gaHandler.submitSFInitEvent(GAUtil.SF_INIT_EVENT, dataMap, gaKey, pageId2 != null ? pageId2.toString() : null, sFInitEventModel2.getPriority(), sFInitEventModel2.getIsEncrypted());
        }
        if (!this.$isRefresh && (communicationListener = SFArtifact.getInstance().getCommunicationListener()) != null) {
            HashMap<String, Object> map = new HashMap<>();
            Context context = this.$context;
            map.put("event_action", SFConstants.SF_API_RESPONSE_RECEIVED);
            map.put(GAUtil.EVENT, "custom_event");
            map.put("vertical_name", parsedResponseImpl != null ? parsedResponseImpl.getVerticalName() : null);
            map.put("screenName", parsedResponseImpl != null ? parsedResponseImpl.getGaKey() : null);
            ISFCommunicationListener communicationListener2 = SFArtifact.getInstance().getCommunicationListener();
            map.put(GAUtil.CUSTOMER_ID, communicationListener2 != null ? communicationListener2.getUserId(context) : null);
            if (parsedResponseImpl != null && (pageId = parsedResponseImpl.getPageId()) != null && (string = pageId.toString()) != null) {
                map.put(GAUtil.STOREFRONT_ID, string);
            }
            Unit unit = Unit.INSTANCE;
            communicationListener.sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
        }
        sFNetworkHelper.handleApiResponseImpl(model, this.$listener, this.$verticalName, this.$clientType, this.$gaEnableListener, this.$previousResponseModel, this.$isRefresh, this.$recoUtils, parsedResponseImpl, this.$vRequestModel);
    }
}
