package net.one97.paytm.scanner.QRHandler;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VI3TfJlk;
import com.google.gson.Gson;
import com.paytm.network.model.NetworkCustomError;
import net.one97.paytm.scanner.models.networkmodels.CJRExtendedInfoData;
import net.one97.paytm.scanner.models.singleapi.CJRQRInfoResponse;
import net.one97.paytm.scanner.models.singleapi.Resource;
import net.one97.paytm.scanner.models.singleapi.SingleAPIResponseV2;
import net.one97.paytm.scanner.models.singleapi.Status;
import net.one97.paytm.scanner.utils.NetworkSpeedDetector;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scannpay.R;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class N1vNRFSd {
    public static boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements RNKsLmd {
        public final /* synthetic */ FragmentActivity dNE3s;
        public final /* synthetic */ Context fdmP9GD;
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ boolean pz7TsV;
        public final /* synthetic */ QRScanDelegationListener vo5p9AUA;
        public final /* synthetic */ NetworkSpeedDetector vskcqLTQ;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public AAnYcst(String str, QRScanDelegationListener qRScanDelegationListener, boolean z10, String str2, boolean z11, Context context, NetworkSpeedDetector networkSpeedDetector, boolean z12, FragmentActivity fragmentActivity) {
            this.njNibPNp = str;
            this.vo5p9AUA = qRScanDelegationListener;
            this.gmzPK = z10;
            this.zYD7SXW6 = str2;
            this.xINpNt2d = z11;
            this.fdmP9GD = context;
            this.vskcqLTQ = networkSpeedDetector;
            this.pz7TsV = z12;
            this.dNE3s = fragmentActivity;
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Resource resource) {
            Lm.RFQ3AA8.osx7Pl0E().dUI84().removeObserver(this);
            if (!TextUtils.isEmpty(this.njNibPNp)) {
                Lm.RFQ3AA8.osx7Pl0E().zDWsfFRp();
            }
            if (resource.getStatus() != Status.SUCCESS) {
                if (resource.getStatus() == Status.ERROR) {
                    this.vo5p9AUA.hideProgressDialogInFragment();
                    this.vo5p9AUA.enableResultHandling();
                    if (N1vNRFSd.eszJ2B0a) {
                        this.vo5p9AUA.restartCamera();
                        N1vNRFSd.eszJ2B0a = false;
                    }
                    NetworkCustomError networkCustomError = (NetworkCustomError) resource.getError();
                    this.vskcqLTQ.osx7Pl0E();
                    Bundle bundle = new Bundle();
                    bundle.putString("qrCodeId", this.zYD7SXW6);
                    bundle.putBoolean("shouldInvokeRecentFlow", this.pz7TsV);
                    if (this.dNE3s.getLifecycle().aXYSYCVY() != VI3TfJlk.AAnYcst.RESUMED || net.one97.paytm.base.AAnYcst.eszJ2B0a(this.dNE3s, networkCustomError.getStatusCode(), networkCustomError, bundle, ScanNPayPaymentsConstants.SINGLE_API_CALL)) {
                        return;
                    }
                    this.vo5p9AUA.showErrorDialogInFragment(this.fdmP9GD.getString(R.string.wallet_error_qrinfo));
                    return;
                }
                return;
            }
            this.vo5p9AUA.hideProgressDialogInFragment();
            SingleAPIResponseV2 singleAPIResponseV2 = (SingleAPIResponseV2) resource.getData();
            if (singleAPIResponseV2.getBody() == null || singleAPIResponseV2.getBody().getResultInfo() == null || TextUtils.isEmpty(singleAPIResponseV2.getBody().getResultInfo().getResultStatus()) || singleAPIResponseV2.getBody().getResultInfo().getResultStatus().equalsIgnoreCase("F")) {
                if (!this.gmzPK) {
                    this.vo5p9AUA.showErrorDialogInFragment(singleAPIResponseV2.getBody().getQrInfo().getStatusMessage());
                }
                this.vo5p9AUA.enableResultHandling();
                if (N1vNRFSd.eszJ2B0a) {
                    this.vo5p9AUA.restartCamera();
                    N1vNRFSd.eszJ2B0a = false;
                    return;
                }
                return;
            }
            CJRQRInfoResponse qrInfo = singleAPIResponseV2.getBody().getQrInfo();
            if (singleAPIResponseV2.getBody().getPaymentOptions() != null) {
                singleAPIResponseV2.getBody().getPaymentOptions().getActiveMerchant();
            }
            if (!qrInfo.getStatusCode().equalsIgnoreCase("SUCCESS")) {
                if (this.gmzPK) {
                    return;
                }
                this.vo5p9AUA.showErrorDialogInFragment(qrInfo.getStatusMessage());
                return;
            }
            JSONObject response = qrInfo.getResponse();
            try {
                response.put("qr_code_id", this.zYD7SXW6);
            } catch (JSONException unused) {
            }
            if (response != null) {
                if (!"DEEPLINK".equals(response.optString("service"))) {
                    this.vo5p9AUA.showErrorDialogInFragment(this.fdmP9GD.getString(R.string.invalid_qr_legacy));
                    return;
                }
                Gson gson = new Gson();
                new CJRExtendedInfoData();
                CJRExtendedInfoData cJRExtendedInfoData = (CJRExtendedInfoData) gson.fromJson(response.optJSONObject("extendedInfo").toString(), CJRExtendedInfoData.class);
                cJRExtendedInfoData.setQrCodeId(response.optString("qrCodeId"));
                cJRExtendedInfoData.setmQRCodeRefrenceOrderID(response.optString("ORDER_ID"));
                if (TextUtils.isEmpty(cJRExtendedInfoData.getDeepLink())) {
                    this.vo5p9AUA.showErrorDialogInFragment(this.fdmP9GD.getString(R.string.some_went_wrong));
                    return;
                }
                net.one97.paytm.scanner.QRHandler.AAnYcst.eszJ2B0a.rJCQt16("deeplink - " + cJRExtendedInfoData.getDeepLink(), this.xINpNt2d);
                this.vo5p9AUA.onDeepLinkServiceReceived(cJRExtendedInfoData);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements NetworkSpeedDetector.NetworkSpeedDetectionListener {
        public final /* synthetic */ QRScanDelegationListener eszJ2B0a;

        public MY3jR(QRScanDelegationListener qRScanDelegationListener) {
            this.eszJ2B0a = qRScanDelegationListener;
        }

        @Override // net.one97.paytm.scanner.utils.NetworkSpeedDetector.NetworkSpeedDetectionListener
        public void onNetworkSpeedDetected(boolean z10) {
            this.eszJ2B0a.onNetworkSpeedDetected(z10);
        }

        @Override // net.one97.paytm.scanner.utils.NetworkSpeedDetector.NetworkSpeedDetectionListener
        public void onTimeout() {
            this.eszJ2B0a.onTimeOut();
        }
    }

    public static void eLbhX59K(FragmentActivity fragmentActivity, Context context, String str, boolean z10, String str2, boolean z11, String str3, boolean z12, String str4, boolean z13, QRScanDelegationListener qRScanDelegationListener) {
        String[] strArr = {null};
        qRScanDelegationListener.showProgressDialogInFragment();
        boolean[] zArr = {false};
        if (!Lx1jI.ywA25jds(context)) {
            eszJ2B0a = true;
            qRScanDelegationListener.callLoginActivity(str);
            qRScanDelegationListener.hideProgressDialogInFragment();
            return;
        }
        NetworkSpeedDetector networkSpeedDetector = new NetworkSpeedDetector();
        networkSpeedDetector.eLbhX59K(context, new MY3jR(qRScanDelegationListener));
        networkSpeedDetector.osx7Pl0E();
        Lm.RFQ3AA8.osx7Pl0E().ivfTYNl(context, str4, str, z12, 1);
        if (zArr[0]) {
            qRScanDelegationListener.hideProgressDialogInFragment();
        }
        boolean z14 = zArr[0];
        String str5 = strArr[0];
        Lm.RFQ3AA8.osx7Pl0E().dUI84().toString();
        Lm.RFQ3AA8.osx7Pl0E().dUI84().observe(fragmentActivity, new AAnYcst(str5, qRScanDelegationListener, z14, str3, z12, context, networkSpeedDetector, z10, fragmentActivity));
        if (Lx1jI.eGN7m5(context)) {
            return;
        }
        qRScanDelegationListener.hideProgressDialogInFragment();
    }
}
