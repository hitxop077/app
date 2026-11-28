package net.one97.paytm.phoenix.plugin;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmmoney.lite.mod.util.PMConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.NewPhoenixContainerData;
import net.one97.paytm.phoenix.data.PhoenixMiniAppDialogItems;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.storefront.utils.ItemViewHolderFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IY86dI extends net.one97.paytm.phoenix.core.AAnYcst {
    public final String gmzPK;
    public final String njNibPNp;
    public final String vo5p9AUA;

    public IY86dI() {
        super("paytmPushWindow", "pushWindow");
        this.njNibPNp = "Invalid parameter. No url could be found in data";
        this.vo5p9AUA = "PaytmPushWindow only supports https urls.";
        this.gmzPK = "https";
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event)) {
            return yxejkub(event);
        }
        return false;
    }

    public final boolean yxejkub(H5Event event) throws JSONException {
        String lastOpenedAppUniqueId;
        JSONObject jSONObject;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI85;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI86;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN2;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI87;
        Yi.O5Z56VT6.MY3jR mY3jRQ1ORKN3;
        String strOptString;
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject params = event.getParams();
        String str = "";
        if (params == null || (lastOpenedAppUniqueId = params.optString("appId")) == null) {
            lastOpenedAppUniqueId = "";
        }
        if (params != null && (strOptString = params.optString("url")) != null) {
            str = strOptString;
        }
        if (params == null || (jSONObject = params.optJSONObject(PMConstants.PARAM)) == null) {
            jSONObject = new JSONObject();
        }
        if (params != null) {
            params.optBoolean("isTransparent");
        }
        boolean zOptBoolean = params != null ? params.optBoolean("setScreenModeSecure") : false;
        boolean zOptBoolean2 = params != null ? params.optBoolean("disablePhoenixBridges") : false;
        if (!TextUtils.isEmpty(str)) {
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            if (phoenixCommonUtils.qCP0O(str)) {
                if (!Intrinsics.areEqual(Uri.parse(str).getScheme(), this.gmzPK)) {
                    sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, this.vo5p9AUA);
                    return false;
                }
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                Bundle bundle3 = new Bundle();
                phoenixCommonUtils.ivfTYNl(jSONObject, bundle2);
                if (StringsKt.isBlank(lastOpenedAppUniqueId)) {
                    lastOpenedAppUniqueId = PhoenixManager.INSTANCE.getLastOpenedAppUniqueId();
                }
                Pi.MY3jR archServiceProviderImpl = getArchServiceProviderImpl();
                PhoenixMiniAppDialogItems phoenixMiniAppDialogItemsAjI4U = (archServiceProviderImpl == null || (mY3jRDUI87 = archServiceProviderImpl.dUI84()) == null || (mY3jRQ1ORKN3 = mY3jRDUI87.q1ORKN()) == null) ? null : mY3jRQ1ORKN3.ajI4U();
                Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
                UrlRedirectionData urlRedirectionDataGGesuy64 = (archServiceProviderImpl2 == null || (mY3jRDUI86 = archServiceProviderImpl2.dUI84()) == null || (mY3jRQ1ORKN2 = mY3jRDUI86.q1ORKN()) == null) ? null : mY3jRQ1ORKN2.gGesuy64();
                bundle3.putString("title", phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getLongLable() : null);
                bundle3.putString("subtitle", phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getShortlable() : null);
                bundle3.putString("deeplink", phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getDeeplink() : null);
                bundle3.putString(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getIcon() : null);
                bundle3.putString("path", phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getPath() : null);
                bundle3.putString("qParam", phoenixMiniAppDialogItemsAjI4U != null ? phoenixMiniAppDialogItemsAjI4U.getQParam() : null);
                bundle3.putBoolean("setScreenModeSecure", zOptBoolean);
                bundle3.putBoolean("disablePhoenixBridges", zOptBoolean2);
                bundle3.putBoolean("isThisPushWindow", true);
                bundle.putBundle("sParams", bundle2);
                Pi.MY3jR archServiceProviderImpl3 = getArchServiceProviderImpl();
                bundle.putString("appType", (archServiceProviderImpl3 == null || (mY3jRDUI85 = archServiceProviderImpl3.dUI84()) == null || (mY3jRQ1ORKN = mY3jRDUI85.q1ORKN()) == null) ? null : mY3jRQ1ORKN.jdF33N());
                PhoenixManager phoenixManager = PhoenixManager.INSTANCE;
                bundle.putBoolean("isFromDeeplink", phoenixManager.isFromDeepLinkStatus$phoenix_release());
                if ((urlRedirectionDataGGesuy64 != null ? urlRedirectionDataGGesuy64.getEnable() : null) != null) {
                    bundle3.putBoolean("enable", urlRedirectionDataGGesuy64.getEnable().booleanValue());
                }
                if ((urlRedirectionDataGGesuy64 != null ? urlRedirectionDataGGesuy64.getAllowRedirection() : null) != null) {
                    bundle3.putBoolean("allowRedirection", urlRedirectionDataGGesuy64.getAllowRedirection().booleanValue());
                }
                bundle3.putBoolean("isFromDeeplink", phoenixManager.isFromDeepLinkStatus$phoenix_release());
                bundle3.putBoolean("isPushWindow", true);
                bundle.putBundle("Phoenix SDK Params", bundle3);
                Pi.MY3jR archServiceProviderImpl4 = getArchServiceProviderImpl();
                if (archServiceProviderImpl4 != null && (mY3jRDUI84 = archServiceProviderImpl4.dUI84()) != null) {
                    mY3jRDUI84.mK94T(new NewPhoenixContainerData(lastOpenedAppUniqueId, str, bundle, getActionName()));
                }
                addDataInResult("success", Boolean.TRUE);
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
                return true;
            }
        }
        sendCustomErrorMessage(event, Fi.AAnYcst.INVALID_PARAM, this.njNibPNp);
        return false;
    }
}
