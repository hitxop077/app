package net.one97.paytm.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.dns.DNSPrefetch;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class CpUzy {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static boolean ivfTYNl;
    public static boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes4.dex */
        public static final class AAnYcst implements PaytmCommonApiListener {
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                CpUzy.zDWsfFRp = false;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                CpUzy.zDWsfFRp = false;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements PaytmCommonApiListener {
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                CpUzy.aXYSYCVY = false;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                CpUzy.aXYSYCVY = false;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b implements PaytmCommonApiListener {
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                CpUzy.eLbhX59K = false;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                CpUzy.eLbhX59K = false;
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void osx7Pl0E(CJRJarvisApplication cJRJarvisApplication) {
            try {
                JSONObject jSONObject = new JSONObject(GTMLoader.pGHyP().kHUok5hr("dnspflist_new", "{\"fg\":[\"storefront.paytm.com\",\"upi.paytm.com\",\"digitalapiproxy.paytm.com\"], \"bg\":[]}"));
                if (cJRJarvisApplication.getIsBackgroundLaunch()) {
                    DNSPrefetch.INSTANCE.preFetchDNSDomains(jSONObject.getString("bg"));
                } else {
                    DNSPrefetch.INSTANCE.preFetchDNSDomains(jSONObject.getString("fg"));
                }
                CpUzy.ivfTYNl = false;
            } catch (Exception e10) {
                e10.toString();
                CpUzy.ivfTYNl = false;
            }
        }

        public final void aXYSYCVY(Context context) {
            String strKHUok5hr;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean zMK94T = GTMLoader.pGHyP().mK94T("isApiPreConnectEnabled", false);
            boolean unused = CpUzy.zDWsfFRp;
            if (CpUzy.zDWsfFRp || !p497q7.LNd998w.dhljW(context) || !zMK94T || (strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("apiPreConnectUrl", "https://api.paytm.com/securegw/preconnect.html")) == null || strKHUok5hr.length() == 0) {
                return;
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setUrl(strKHUok5hr).setScreenName("Application").setDefaultParamsNeeded(false).setRetryCount(0).setVerticalId(CJRCommonNetworkCall.VerticalId.NETWORK_INTERNAL).setModel(new C2074MY3jR()).setPaytmCommonApiListener(new AAnYcst()).setType(CJRCommonNetworkCall.MethodType.HEAD).build();
            cJRCommonNetworkCallBuild.setTag("API_PRECONNECT");
            CpUzy.zDWsfFRp = true;
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }

        public final void eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (CpUzy.aXYSYCVY || !p497q7.LNd998w.dhljW(context) || !GTMLoader.pGHyP().mK94T("payment_preconnect", false) || TextUtils.isEmpty(GTMLoader.pGHyP().mO2eijT(Ac.RFQ3AA8.KEY_PAYMENT_PRECONNECTURL_ONLINE))) {
                return;
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setUrl(GTMLoader.pGHyP().mO2eijT(Ac.RFQ3AA8.KEY_PAYMENT_PRECONNECTURL_ONLINE)).setScreenName("MainActivity").setSubVertical(ScanNPayPaymentsConstants.PAYMENT_MODE_P2M).setDefaultParamsNeeded(false).setVerticalId(CJRCommonNetworkCall.VerticalId.PAY).setModel(new RFQ3AA8()).setPaytmCommonApiListener(new LNd998w()).setType(CJRCommonNetworkCall.MethodType.HEAD).build();
            cJRCommonNetworkCallBuild.setTag("PRECONNECT");
            CpUzy.aXYSYCVY = true;
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }

        public final void ivfTYNl() {
            final CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = CJRJarvisApplication.INSTANCE.aXYSYCVY();
            if (cJRJarvisApplicationAXYSYCVY == null || CpUzy.ivfTYNl) {
                return;
            }
            CpUzy.ivfTYNl = true;
            AsyncTask.THREAD_POOL_EXECUTOR.execute(new Runnable() { // from class: net.one97.paytm.utils.ANa7XE
                @Override // java.lang.Runnable
                public final void run() {
                    CpUzy.MY3jR.osx7Pl0E(cJRJarvisApplicationAXYSYCVY);
                }
            });
        }

        public final void zDWsfFRp(Context context) {
            String strMO2eijT;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean zMK94T = GTMLoader.pGHyP().mK94T("isDAPPrecon", false);
            boolean unused = CpUzy.eLbhX59K;
            if (CpUzy.eLbhX59K || !p497q7.LNd998w.dhljW(context) || !zMK94T || (strMO2eijT = GTMLoader.pGHyP().mO2eijT("dapPreConUrl")) == null || strMO2eijT.length() == 0) {
                return;
            }
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setUrl(strMO2eijT).setScreenName("Application").setDefaultParamsNeeded(false).setRetryCount(0).setVerticalId(CJRCommonNetworkCall.VerticalId.NETWORK_INTERNAL).setModel(new N1vNRFSd()).setPaytmCommonApiListener(new XbU7b()).setType(CJRCommonNetworkCall.MethodType.HEAD).build();
            cJRCommonNetworkCallBuild.setTag("DAP_PRECONNECT");
            CpUzy.eLbhX59K = true;
            cJRCommonNetworkCallBuild.performNetworkRequest();
        }

        public MY3jR() {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends IJRPaytmDataModel {
            @Override // com.paytm.network.model.IJRPaytmDataModel
            public NetworkResponse getNetworkResponse() {
                NetworkResponse networkResponse = super.getNetworkResponse();
                Intrinsics.checkNotNullExpressionValue(networkResponse, "getNetworkResponse(...)");
                return networkResponse;
            }

            @Override // com.paytm.network.model.IJRPaytmDataModel
            public void setNetworkResponse(NetworkResponse networkResponse) {
                super.setNetworkResponse(networkResponse);
            }

            @Override // com.paytm.network.model.IJRPaytmDataModel
            public IJRPaytmDataModel parseResponse(String str, Gson gson) {
                return this;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends IJRPaytmDataModel {
            @Override // com.paytm.network.model.IJRPaytmDataModel
            public NetworkResponse getNetworkResponse() {
                NetworkResponse networkResponse = super.getNetworkResponse();
                Intrinsics.checkNotNullExpressionValue(networkResponse, "getNetworkResponse(...)");
                return networkResponse;
            }

            @Override // com.paytm.network.model.IJRPaytmDataModel
            public void setNetworkResponse(NetworkResponse networkResponse) {
                super.setNetworkResponse(networkResponse);
            }

            @Override // com.paytm.network.model.IJRPaytmDataModel
            public IJRPaytmDataModel parseResponse(String str, Gson gson) {
                return this;
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.utils.CpUzy$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes4.dex */
        public static final class C2074MY3jR extends IJRPaytmDataModel {
            @Override // com.paytm.network.model.IJRPaytmDataModel
            public NetworkResponse getNetworkResponse() {
                NetworkResponse networkResponse = super.getNetworkResponse();
                Intrinsics.checkNotNullExpressionValue(networkResponse, "getNetworkResponse(...)");
                return networkResponse;
            }

            @Override // com.paytm.network.model.IJRPaytmDataModel
            public void setNetworkResponse(NetworkResponse networkResponse) {
                super.setNetworkResponse(networkResponse);
            }

            @Override // com.paytm.network.model.IJRPaytmDataModel
            public IJRPaytmDataModel parseResponse(String str, Gson gson) {
                return this;
            }
        }
    }
}
