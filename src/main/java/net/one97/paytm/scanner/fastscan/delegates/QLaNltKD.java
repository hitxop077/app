package net.one97.paytm.scanner.fastscan.delegates;

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.common.entity.p2p.PaytmCommonError;
import net.one97.paytm.scanner.fastscan.BaseScanViewModel;
import net.one97.paytm.scanner.models.networkmodels.NetworkRequestBuilder;
import net.one97.paytm.scanner.models.networkmodels.NetworkResource;
import net.one97.paytm.scanner.models.networkmodels.Status;
import net.one97.paytm.scanner.models.networkmodels.WalletNetworkRequest;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scannpay.R;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class QLaNltKD {
    public final net.one97.paytm.scanner.fastscan.AXWzg4r eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public QLaNltKD(net.one97.paytm.scanner.fastscan.AXWzg4r fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.eszJ2B0a = fragment;
    }

    public static final void dUI84(QLaNltKD qLaNltKD, String str, View view) {
        qLaNltKD.rjljd6i(str);
    }

    public static final void oZ7qYn(QLaNltKD qLaNltKD, DialogInterface dialogInterface) {
        BaseScanViewModel baseScanViewModelYx4qN1St = qLaNltKD.eszJ2B0a.yx4qN1St();
        if (baseScanViewModelYx4qN1St != null) {
            baseScanViewModelYx4qN1St.resetScanner();
        }
    }

    public static final Unit zPJpxWz(QLaNltKD qLaNltKD, NetworkResource networkResource) {
        FragmentActivity activity;
        String url;
        FragmentActivity activity2;
        Intrinsics.checkNotNullParameter(networkResource, "<destruct>");
        Status status = networkResource.getStatus();
        IJRPaytmDataModel data = networkResource.getData();
        PaytmCommonError error = networkResource.getError();
        if (status == Status.SUCCESS) {
            if (qLaNltKD.eszJ2B0a.getActivity() == null || ((activity2 = qLaNltKD.eszJ2B0a.getActivity()) != null && activity2.isFinishing())) {
                return Unit.INSTANCE;
            }
            qLaNltKD.eszJ2B0a.ydWkWRd();
            if (data instanceof WebLogin) {
                WebLogin webLogin = data != null ? (WebLogin) data : null;
                if (webLogin != null && StringsKt.equals("SUCCESS", webLogin.getStatus(), true) && StringsKt.equals(WebLogin.RESPONSE_CODE_SUCCESS, webLogin.getResponseCode(), true)) {
                    Toast.makeText(qLaNltKD.eszJ2B0a.getActivity(), qLaNltKD.eszJ2B0a.getResources().getString(R.string.wallet_login_sucessfully), 0).show();
                    qLaNltKD.eszJ2B0a.requireActivity().finish();
                } else if (webLogin != null) {
                    HashMap map = new HashMap();
                    map.put("screen_name", "PaySendActivityV2");
                    map.put("flowName", ScanNPayPaymentsConstants.FLOW_NAME_OFFLINE);
                    WebLogin webLogin2 = (WebLogin) data;
                    Ec.MY3jR.eszJ2B0a().pushHawkeyeEvent(qLaNltKD.eszJ2B0a.getActivity(), 200, "https://accounts.paytm.com/login/validate/code", "NA", webLogin.getResponseCode(), webLogin2.getNetworkResponse() == null ? 0L : webLogin2.getNetworkResponse().networkTimeMs, CJRCommonNetworkCall.UserFacing.USER_FACING, map, CJRCommonNetworkCall.VerticalId.PAY);
                    BaseScanViewModel baseScanViewModelYx4qN1St = qLaNltKD.eszJ2B0a.yx4qN1St();
                    if (baseScanViewModelYx4qN1St != null) {
                        String string = qLaNltKD.eszJ2B0a.getString(R.string.error);
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String string2 = qLaNltKD.eszJ2B0a.getString(R.string.some_went_wrong_web_login);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        String str = String.format(string2, Arrays.copyOf(new Object[]{webLogin.getResponseCode()}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        baseScanViewModelYx4qN1St.rJZoEBN(string, str, qLaNltKD.eszJ2B0a.getActivity());
                    }
                }
            }
        } else if (status == Status.ERROR) {
            if (qLaNltKD.eszJ2B0a.getActivity() == null || ((activity = qLaNltKD.eszJ2B0a.getActivity()) != null && activity.isFinishing())) {
                return Unit.INSTANCE;
            }
            qLaNltKD.eszJ2B0a.ydWkWRd();
            if (error != null && !qLaNltKD.eszJ2B0a.requireActivity().isFinishing()) {
                if (error.getStatusCode() == 410 || error.getStatusCode() == 401 || error.getStatusCode() == 403) {
                    Ec.MY3jR.eszJ2B0a().handleError(qLaNltKD.eszJ2B0a.getActivity(), error.getNetworkCustomError(), null, null, false);
                } else {
                    NetworkCustomError networkCustomError = error.getNetworkCustomError();
                    if ((networkCustomError != null ? networkCustomError.getMessage() : null) != null && !Ec.MY3jR.eszJ2B0a().checkErrorCode(qLaNltKD.eszJ2B0a.getActivity(), error.getNetworkCustomError())) {
                        NetworkCustomError networkCustomError2 = error.getNetworkCustomError();
                        String str2 = "";
                        if ((networkCustomError2 != null ? networkCustomError2.getMessage() : null) == null || !StringsKt.equals(networkCustomError2.getMessage(), "parsing_error", true)) {
                            String string3 = qLaNltKD.eszJ2B0a.getResources().getString(R.string.network_error_message);
                            if (networkCustomError2 != null && (url = networkCustomError2.getUrl()) != null) {
                                str2 = url;
                            }
                            p497q7.Lx1jI.iu8f9oI(qLaNltKD.eszJ2B0a.getActivity(), qLaNltKD.eszJ2B0a.getResources().getString(R.string.network_error_heading), string3 + " " + str2);
                        } else {
                            FragmentActivity activity3 = qLaNltKD.eszJ2B0a.getActivity();
                            String url2 = networkCustomError2.getUrl();
                            str2 = url2 != null ? url2 : "";
                            int statusCode = error.getStatusCode();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(statusCode);
                            p497q7.Lx1jI.dalcauvV(activity3, str2, sb2.toString());
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final void ivfTYNl(String str) {
        if (!p497q7.Lx1jI.ywA25jds(this.eszJ2B0a.getActivity())) {
            Ec.MY3jR.eszJ2B0a().callLoginActivity(this.eszJ2B0a.getActivity());
        } else if (str != null) {
            osx7Pl0E(str);
        }
    }

    public final void osx7Pl0E(final String qrCodeId) {
        Intrinsics.checkNotNullParameter(qrCodeId, "qrCodeId");
        FragmentActivity activity = this.eszJ2B0a.getActivity();
        if (activity == null || !activity.isFinishing()) {
            Nm.N1vNRFSd.INSTANCE.aXYSYCVY(this.eszJ2B0a.getChildFragmentManager(), new View.OnClickListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.QChIE25g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QLaNltKD.dUI84(this.njNibPNp, qrCodeId, view);
                }
            }, new DialogInterface.OnDismissListener() { // from class: net.one97.paytm.scanner.fastscan.delegates.UvR31Td
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    QLaNltKD.oZ7qYn(this.njNibPNp, dialogInterface);
                }
            });
        }
    }

    public final void rjljd6i(String qrCodeId) {
        androidx.lifecycle.AfGFIA afGFIAPerform;
        Intrinsics.checkNotNullParameter(qrCodeId, "qrCodeId");
        FragmentActivity activity = this.eszJ2B0a.getActivity();
        if (activity != null) {
            if (activity.isFinishing() || !p497q7.Lx1jI.eGN7m5(activity)) {
                BaseScanViewModel baseScanViewModelYx4qN1St = this.eszJ2B0a.yx4qN1St();
                if (baseScanViewModelYx4qN1St != null) {
                    baseScanViewModelYx4qN1St.gUh8W(this.eszJ2B0a.getActivity());
                    return;
                }
                return;
            }
            String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a.getActivity());
            HashMap map = new HashMap();
            map.put("screen_name", this.eszJ2B0a.getClass().getSimpleName());
            if (TextUtils.isEmpty(strZDWsfFRp)) {
                Ec.MY3jR.eszJ2B0a().showSessionTimeoutAlert(this.eszJ2B0a.getActivity());
                return;
            }
            this.eszJ2B0a.aVvcBYIN();
            HashMap map2 = new HashMap();
            map2.put("session_token", strZDWsfFRp);
            map2.put("Authorization", p497q7.Lx1jI.m7KrVcu());
            map2.put("Content-Type", "application/json");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", qrCodeId);
            } catch (JSONException e10) {
                e10.toString();
            }
            NetworkRequestBuilder networkRequestBuilder = new NetworkRequestBuilder(CJRCommonNetworkCall.MethodType.POST, CJRCommonNetworkCall.VerticalId.PAY);
            networkRequestBuilder.setURL(zDWsfFRp());
            networkRequestBuilder.setResultModel(new WebLogin());
            networkRequestBuilder.setQueryParam(map);
            networkRequestBuilder.setHeaders(map2);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            networkRequestBuilder.setRequestBody(string);
            WalletNetworkRequest walletNetworkRequestBuild = networkRequestBuilder.build();
            if (walletNetworkRequestBuild != null && (afGFIAPerform = walletNetworkRequestBuild.perform()) != null) {
                afGFIAPerform.observe(this.eszJ2B0a.getViewLifecycleOwner(), new MY3jR(new Function1() { // from class: net.one97.paytm.scanner.fastscan.delegates.O0DWnU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QLaNltKD.zPJpxWz(this.njNibPNp, (NetworkResource) obj);
                    }
                }));
            }
            this.eszJ2B0a.aVvcBYIN();
        }
    }

    public final String zDWsfFRp() {
        String stringFromGTM = Ec.MY3jR.eszJ2B0a().getStringFromGTM("web_login", "https://accounts.paytm.com/login/validate/code");
        Intrinsics.checkNotNullExpressionValue(stringFromGTM, "getStringFromGTM(...)");
        return stringFromGTM;
    }
}
