package I9;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.travel.train.model.CJRIRCTCUserStatus;
import com.travel.train.model.CJRTrainForgotPassword;
import com.travel.train.model.CJRTrainMsgResponse;
import com.travel.train.model.CJRTrainOrderStatus;
import com.travel.train.model.CJRTrainRecentBooking;
import com.travel.train.model.irctc.request.CJRTrainIrctcBackOptionsApiRequest;
import com.travel.train.model.irctc.request.CJRTrainIrctcChangeUserIdApiRequest;
import com.travel.train.model.irctc.response.CJRTrainIrctcBackOptionsApiResponse;
import com.travel.train.utils.CJRTrainUtils;
import com.travel.train.utils.SFMiYa;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import p497q7.IJQvNt;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements I9.AAnYcst {
    public final String aXYSYCVY;
    public CJRCommonNetworkCall eLbhX59K;
    public Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ PaytmCommonApiListener njNibPNp;
        public final /* synthetic */ PaytmCommonApiListener vo5p9AUA;

        public AAnYcst(PaytmCommonApiListener paytmCommonApiListener, PaytmCommonApiListener paytmCommonApiListener2) {
            this.njNibPNp = paytmCommonApiListener;
            this.vo5p9AUA = paytmCommonApiListener2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            this.vo5p9AUA.handleErrorCode(i10, ijrPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            this.njNibPNp.onApiSuccess(ijrPaytmDataModel);
        }
    }

    /* JADX INFO: renamed from: I9.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0078MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ PaytmCommonApiListener njNibPNp;
        public final /* synthetic */ PaytmCommonApiListener vo5p9AUA;

        public C0078MY3jR(PaytmCommonApiListener paytmCommonApiListener, PaytmCommonApiListener paytmCommonApiListener2) {
            this.njNibPNp = paytmCommonApiListener;
            this.vo5p9AUA = paytmCommonApiListener2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            this.vo5p9AUA.handleErrorCode(i10, ijrPaytmDataModel, networkCustomError);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            this.njNibPNp.onApiSuccess(ijrPaytmDataModel);
        }
    }

    public MY3jR(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.eszJ2B0a = mContext;
        this.aXYSYCVY = "CJRTrainCommonRemoteDataSource";
    }

    public static /* synthetic */ void oZ7qYn(MY3jR mY3jR, PaytmCommonApiListener paytmCommonApiListener, PaytmCommonApiListener paytmCommonApiListener2, IJRPaytmDataModel iJRPaytmDataModel, String str, HashMap map, boolean z10, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            z10 = true;
        }
        mY3jR.dUI84(paytmCommonApiListener, paytmCommonApiListener2, iJRPaytmDataModel, str, map, z10);
    }

    @Override // I9.AAnYcst
    public void aXYSYCVY(PaytmCommonApiListener onApiSuccess, PaytmCommonApiListener handleErrorCode, HashMap headers) {
        Intrinsics.checkNotNullParameter(onApiSuccess, "onApiSuccess");
        Intrinsics.checkNotNullParameter(handleErrorCode, "handleErrorCode");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (this.eszJ2B0a == null) {
            return;
        }
        String appManagerStringValue = SFMiYa.eszJ2B0a().getAppManagerStringValue("TrainRecentBookings", "");
        if (!TextUtils.isEmpty(appManagerStringValue) && URLUtil.isValidUrl(appManagerStringValue) && Lx1jI.ywA25jds(this.eszJ2B0a)) {
            String strELbhX59K = Lx1jI.eLbhX59K(this.eszJ2B0a, appManagerStringValue);
            Context context = this.eszJ2B0a;
            Intrinsics.checkNotNull(strELbhX59K);
            oZ7qYn(this, onApiSuccess, handleErrorCode, new CJRTrainRecentBooking(), CJRTrainUtils.osx7Pl0E(context, strELbhX59K), headers, false, 32, null);
        }
    }

    public final void dUI84(PaytmCommonApiListener paytmCommonApiListener, PaytmCommonApiListener paytmCommonApiListener2, IJRPaytmDataModel iJRPaytmDataModel, String str, HashMap map, boolean z10) {
        try {
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_search_page").setType(CJRCommonNetworkCall.MethodType.GET).setUrl(str).setRequestHeaders(map).setModel(iJRPaytmDataModel).setDefaultParamsNeeded(false).setmEnableHeaderCaching(z10).setPaytmCommonApiListener(new C0078MY3jR(paytmCommonApiListener, paytmCommonApiListener2)).build();
            this.eLbhX59K = cJRCommonNetworkCallBuild;
            if (Lx1jI.eGN7m5(this.eszJ2B0a)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
                return;
            }
            NetworkCustomError networkCustomError = new NetworkCustomError();
            networkCustomError.setErrorType(NetworkCustomError.ErrorType.NetworkError);
            paytmCommonApiListener2.handleErrorCode(-1, null, networkCustomError);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // I9.AAnYcst
    public void eLbhX59K(String apiUrl, HashMap headers, CJRTrainIrctcBackOptionsApiRequest requestBody, PaytmCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        rjljd6i(paytmCommonApiListener, paytmCommonApiListener, new CJRTrainIrctcBackOptionsApiResponse(null, null, 3, null), apiUrl, headers, new JSONObject(requestBody.toString()), false);
    }

    @Override // I9.AAnYcst
    public void eszJ2B0a(String irctcUserId, PaytmCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(irctcUserId, "irctcUserId");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        oZ7qYn(this, paytmCommonApiListener, paytmCommonApiListener, new CJRIRCTCUserStatus(), CJRTrainUtils.osx7Pl0E(this.eszJ2B0a, Lx1jI.eLbhX59K(this.eszJ2B0a, CJRTrainUtils.ivfTYNl(this.eszJ2B0a, SFMiYa.eszJ2B0a().getAppManagerStringValue("IRCTCuserStatus", "") + irctcUserId))), CJRTrainUtils.zPJpxWz(this.eszJ2B0a), false, 32, null);
    }

    @Override // I9.AAnYcst
    public void ivfTYNl(String irctcUserId, String emailOrMobile, boolean z10, PaytmCommonApiListener paytmCommonApiListener) {
        String strEszJ2B0a;
        Intrinsics.checkNotNullParameter(irctcUserId, "irctcUserId");
        Intrinsics.checkNotNullParameter(emailOrMobile, "emailOrMobile");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        String appManagerStringValue = SFMiYa.eszJ2B0a().getAppManagerStringValue("forgotIRCTCpassword", "");
        if (!TextUtils.isEmpty(appManagerStringValue) && URLUtil.isValidUrl(appManagerStringValue) && Lx1jI.ywA25jds(this.eszJ2B0a)) {
            String strELbhX59K = Lx1jI.eLbhX59K(this.eszJ2B0a, appManagerStringValue);
            Context context = this.eszJ2B0a;
            Intrinsics.checkNotNull(strELbhX59K);
            String strOsx7Pl0E = CJRTrainUtils.osx7Pl0E(context, strELbhX59K);
            if (z10) {
                strEszJ2B0a = IJQvNt.eszJ2B0a(strOsx7Pl0E, "&email=" + emailOrMobile + "&userLoginId=" + irctcUserId + "&otpType=E");
            } else {
                strEszJ2B0a = IJQvNt.eszJ2B0a(strOsx7Pl0E, "&mobile=" + CJRTrainUtils.fk0tr(StringsKt.trim((CharSequence) emailOrMobile).toString()) + "&userLoginId=" + irctcUserId + "&otpType=M");
            }
            String str = strEszJ2B0a;
            CJRTrainForgotPassword cJRTrainForgotPassword = new CJRTrainForgotPassword();
            Intrinsics.checkNotNull(str);
            oZ7qYn(this, paytmCommonApiListener, paytmCommonApiListener, cJRTrainForgotPassword, str, CJRTrainUtils.zPJpxWz(this.eszJ2B0a), false, 32, null);
        }
    }

    @Override // I9.AAnYcst
    public void osx7Pl0E(PaytmCommonApiListener onApiSuccess, PaytmCommonApiListener handleErrorCode, HashMap headers) {
        Intrinsics.checkNotNullParameter(onApiSuccess, "onApiSuccess");
        Intrinsics.checkNotNullParameter(handleErrorCode, "handleErrorCode");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (this.eszJ2B0a == null) {
            return;
        }
        String appManagerStringValue = SFMiYa.eszJ2B0a().getAppManagerStringValue("trainServerMsgsURL", "");
        if (TextUtils.isEmpty(appManagerStringValue) || !URLUtil.isValidUrl(appManagerStringValue)) {
            return;
        }
        String strELbhX59K = Lx1jI.eLbhX59K(this.eszJ2B0a, appManagerStringValue);
        Context context = this.eszJ2B0a;
        Intrinsics.checkNotNull(strELbhX59K);
        oZ7qYn(this, onApiSuccess, handleErrorCode, new CJRTrainMsgResponse(), CJRTrainUtils.osx7Pl0E(context, strELbhX59K), headers, false, 32, null);
    }

    public final void rjljd6i(PaytmCommonApiListener paytmCommonApiListener, PaytmCommonApiListener paytmCommonApiListener2, IJRPaytmDataModel iJRPaytmDataModel, String str, HashMap map, JSONObject jSONObject, boolean z10) {
        try {
            CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(this.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.TRAIN).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("train_search_page").setType(CJRCommonNetworkCall.MethodType.POST).setUrl(str).setRequestHeaders(map).setRequestBody(jSONObject != null ? jSONObject.toString() : null).setModel(iJRPaytmDataModel).setRetryCount(1).setDefaultParamsNeeded(false).setmEnableHeaderCaching(z10).setPaytmCommonApiListener(new AAnYcst(paytmCommonApiListener, paytmCommonApiListener2)).build();
            this.eLbhX59K = cJRCommonNetworkCallBuild;
            if (Lx1jI.eGN7m5(this.eszJ2B0a)) {
                cJRCommonNetworkCallBuild.performNetworkRequest();
                return;
            }
            NetworkCustomError networkCustomError = new NetworkCustomError();
            networkCustomError.setErrorType(NetworkCustomError.ErrorType.NetworkError);
            paytmCommonApiListener2.handleErrorCode(-1, null, networkCustomError);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // I9.AAnYcst
    public void zDWsfFRp(String apiUrl, HashMap headers, CJRTrainIrctcChangeUserIdApiRequest requestBody, PaytmCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        rjljd6i(paytmCommonApiListener, paytmCommonApiListener, new CJRTrainOrderStatus(), apiUrl, headers, new JSONObject(requestBody.toString()), false);
    }
}
