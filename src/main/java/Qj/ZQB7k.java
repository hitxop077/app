package Qj;

import Jj.UpiPluginDeregisterUpiLiteResponse;
import Lj.GetOtpV3Response;
import Lj.SetPinAsyncV2Response;
import Lj.UpiPluginCreateSignatureResponse;
import Lj.UpiPluginDeleteBankDataModel;
import Lj.UpiPluginGetOtpPollConfig;
import Lj.UpiPluginGetOtpResponse;
import Lj.UpiPluginGetOtpV3StatusModel;
import Lj.UpiPluginSetDefaultBankDataModel;
import Lj.UpiPluginSetPinPollConfig;
import Lj.UpiPluginSetPinV2StatusModel;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiSinglePspBankAccount;
import Nj.UpiRefreshAccountResponse;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginSmartTransferReponse;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.setmpin.model.UpiPluginAOTPSupportDataModel;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class ZQB7k implements net.one97.paytm.pluginupi.common.repository.GU39Hcg {
    public static ZQB7k qLLw0g;
    public long dUI84;
    public final Context eszJ2B0a;
    public int oZ7qYn;
    public final int[] aXYSYCVY = {0, 1000, 1000, 1000, 2000, 2000, 5000, 5000};
    public final CJRCommonNetworkCall eLbhX59K = null;
    public final String ivfTYNl = "PulseEventTimeTracking";
    public boolean osx7Pl0E = false;
    public long rjljd6i = 0;
    public long zPJpxWz = 0;
    public final Handler zDWsfFRp = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eLbhX59K;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.model.ItX6BnZf eszJ2B0a;

        public AAnYcst(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
            this.eszJ2B0a = itX6BnZf;
            this.aXYSYCVY = str;
            this.eLbhX59K = mY3jR;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void aXYSYCVY(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR mY3jR) {
            if (mY3jR == null) {
                mY3jR = new net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR(-1, net.one97.paytm.pluginupi.common.utils.RNKsLmd.RFQ3AA8.NETWORK_ERROR);
            }
            if (sFMiYa instanceof UpiPluginSetPinV2StatusModel) {
                UpiPluginSetPinV2StatusModel upiPluginSetPinV2StatusModel = (UpiPluginSetPinV2StatusModel) sFMiYa;
                p746yj.GMtmhHQ.eszJ2B0a.eszJ2B0a(ZQB7k.this.eszJ2B0a, "upi_set_mpin", ZQB7k.this.ajI4U(), this.eszJ2B0a.getSelectedBankAccount().getPspLinkedAccount().getPspName(), "Success", upiPluginSetPinV2StatusModel.getRespCode(), upiPluginSetPinV2StatusModel.getRespMessage(), String.valueOf(mY3jR.eszJ2B0a()), ZQB7k.this.iQPti(), this.aXYSYCVY);
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
                aAnYcst.setSuccess(true);
                aAnYcst.setResponse(upiPluginSetPinV2StatusModel.getRespCode());
                this.eLbhX59K.eszJ2B0a(aAnYcst);
                return;
            }
            p746yj.GMtmhHQ gMtmhHQ = p746yj.GMtmhHQ.eszJ2B0a;
            Context context = ZQB7k.this.eszJ2B0a;
            String strAjI4U = ZQB7k.this.ajI4U();
            String pspName = this.eszJ2B0a.getSelectedBankAccount().getPspLinkedAccount().getPspName();
            p746yj.ZKBAd zKBAd = p746yj.ZKBAd.UPI_POLLING_TYPE_MISMATCH_ERROR;
            gMtmhHQ.eszJ2B0a(context, "upi_set_mpin", strAjI4U, pspName, "Failure", zKBAd.getErrorCode(), zKBAd.getErrorMessage(), String.valueOf(mY3jR.eszJ2B0a()), ZQB7k.this.iQPti(), this.aXYSYCVY);
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR mY3jR) {
            if (n1vNRFSd == null) {
                n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setmErrorCode("-1");
                n1vNRFSd.setAlertMessage(ZQB7k.this.eszJ2B0a.getString(p363lp.GU39Hcg.network_error_message));
            }
            if (mY3jR == null) {
                mY3jR = new net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR(-1, net.one97.paytm.pluginupi.common.utils.RNKsLmd.RFQ3AA8.NETWORK_ERROR);
            }
            p746yj.GMtmhHQ.eszJ2B0a.eszJ2B0a(ZQB7k.this.eszJ2B0a, "upi_set_mpin", ZQB7k.this.ajI4U(), this.eszJ2B0a.getSelectedBankAccount().getPspLinkedAccount().getPspName(), "Failure", n1vNRFSd.getmErrorCode(), n1vNRFSd.getAlertMessage(), String.valueOf(mY3jR.eszJ2B0a()), ZQB7k.this.iQPti(), this.aXYSYCVY);
            ZQB7k.this.r1Qlf(this.eLbhX59K, n1vNRFSd.getmErrorCode(), n1vNRFSd.getAlertMessage());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR eLbhX59K;
        public final /* synthetic */ net.one97.paytm.pluginupi.common.model.ItX6BnZf eszJ2B0a;
        public final /* synthetic */ Mk.MY3jR zDWsfFRp;

        public MY3jR(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, Mk.MY3jR mY3jR2) {
            this.eszJ2B0a = itX6BnZf;
            this.aXYSYCVY = str;
            this.eLbhX59K = mY3jR;
            this.zDWsfFRp = mY3jR2;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void aXYSYCVY(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR mY3jR) {
            net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR mY3jR2 = mY3jR == null ? new net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR(-1, net.one97.paytm.pluginupi.common.utils.RNKsLmd.RFQ3AA8.NETWORK_ERROR) : mY3jR;
            if (sFMiYa instanceof UpiPluginGetOtpV3StatusModel) {
                UpiPluginGetOtpV3StatusModel upiPluginGetOtpV3StatusModel = (UpiPluginGetOtpV3StatusModel) sFMiYa;
                p746yj.GMtmhHQ.eszJ2B0a.eszJ2B0a(ZQB7k.this.eszJ2B0a, "upi_generate_otp", net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a(), this.eszJ2B0a.getSelectedBankAccount().getPspLinkedAccount().getPspName(), "Success", upiPluginGetOtpV3StatusModel.getRespCode(), upiPluginGetOtpV3StatusModel.getRespMessage(), String.valueOf(mY3jR2.eszJ2B0a()), ZQB7k.this.iQPti(), this.aXYSYCVY);
            } else {
                p746yj.GMtmhHQ gMtmhHQ = p746yj.GMtmhHQ.eszJ2B0a;
                Context context = ZQB7k.this.eszJ2B0a;
                String strEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a();
                String pspName = this.eszJ2B0a.getSelectedBankAccount().getPspLinkedAccount().getPspName();
                p746yj.ZKBAd zKBAd = p746yj.ZKBAd.UPI_POLLING_TYPE_MISMATCH_ERROR;
                gMtmhHQ.eszJ2B0a(context, "upi_generate_otp", strEszJ2B0a, pspName, "Failure", zKBAd.getErrorCode(), zKBAd.getErrorMessage(), String.valueOf(mY3jR2.eszJ2B0a()), ZQB7k.this.iQPti(), this.aXYSYCVY);
            }
            this.eLbhX59K.eszJ2B0a(sFMiYa);
            ZQB7k.this.pe41HzYS(this.zDWsfFRp, false);
        }

        @Override // net.one97.paytm.pluginupi.common.utils.RNKsLmd.AAnYcst
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR mY3jR) {
            if (n1vNRFSd == null) {
                n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                n1vNRFSd.setmErrorCode("-1");
                n1vNRFSd.setAlertMessage(ZQB7k.this.eszJ2B0a.getString(p363lp.GU39Hcg.network_error_message));
            }
            if (mY3jR == null) {
                mY3jR = new net.one97.paytm.pluginupi.common.utils.RNKsLmd.MY3jR(-1, net.one97.paytm.pluginupi.common.utils.RNKsLmd.RFQ3AA8.NETWORK_ERROR);
            }
            p746yj.GMtmhHQ.eszJ2B0a.eszJ2B0a(ZQB7k.this.eszJ2B0a, "upi_generate_otp", net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a(), this.eszJ2B0a.getSelectedBankAccount().getPspLinkedAccount().getPspName(), "Failure", n1vNRFSd.getmErrorCode(), n1vNRFSd.getAlertMessage(), String.valueOf(mY3jR.eszJ2B0a()), ZQB7k.this.iQPti(), this.aXYSYCVY);
            ZQB7k.this.pe41HzYS(this.zDWsfFRp, false);
            ZQB7k.this.kuaYnerb(this.eLbhX59K, n1vNRFSd.getmErrorCode(), n1vNRFSd.getAlertMessage());
        }
    }

    public ZQB7k(Context context) {
        this.eszJ2B0a = context;
    }

    public static ZQB7k cn2fu(Context context) {
        if (qLLw0g == null) {
            synchronized (ZQB7k.class) {
                try {
                    if (qLLw0g == null) {
                        qLLw0g = new ZQB7k(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return qLLw0g;
    }

    public static /* synthetic */ void gA0EO(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.AAnYcst aAnYcst, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof UpiPluginSmartTransferReponse) {
            ((UpiPluginSmartTransferReponse) iJRPaytmDataModel).setAction(str);
            aAnYcst.eszJ2B0a(iJRPaytmDataModel);
        }
    }

    public static /* synthetic */ void jAM6dcNA(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setmErrorCode(volleyError.networkResponse.statusCode + "");
        mY3jR.onError(n1vNRFSd);
    }

    public static /* synthetic */ void rJCQt16(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.AAnYcst aAnYcst, VolleyError volleyError) {
        NetworkResponse networkResponse;
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setValue(str);
        if (volleyError != null && (networkResponse = volleyError.networkResponse) != null && net.one97.paytm.pluginupi.common.utils.Gyx10a.ydGaB1bU(String.valueOf(networkResponse.statusCode))) {
            n1vNRFSd.setmErrorCode("401");
            aAnYcst.onError(n1vNRFSd);
        } else if (volleyError == null || TextUtils.isEmpty(volleyError.getMessage())) {
            aAnYcst.onError(n1vNRFSd);
        } else {
            n1vNRFSd.setAlertMessage(volleyError.getMessage());
            aAnYcst.onError(n1vNRFSd);
        }
    }

    public static /* synthetic */ void wtGiK9b(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof UpiPluginGetOtpResponse)) {
            mY3jR.onError(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
            return;
        }
        UpiPluginGetOtpResponse upiPluginGetOtpResponse = (UpiPluginGetOtpResponse) iJRPaytmDataModel;
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
        aAnYcst.setSuccess(upiPluginGetOtpResponse.getRespCode().equals("0") && "success".equalsIgnoreCase(upiPluginGetOtpResponse.getStatus()));
        aAnYcst.setResponse(upiPluginGetOtpResponse.getRespCode());
        aAnYcst.setMessage(upiPluginGetOtpResponse.getRespMessage());
        mY3jR.eszJ2B0a(aAnYcst);
    }

    public static /* synthetic */ void yxejkub(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof UpiPluginDeregisterUpiLiteResponse) {
            mY3jR.eszJ2B0a((UpiPluginDeregisterUpiLiteResponse) iJRPaytmDataModel);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setStatusCode(iJRPaytmDataModel.getNetworkResponse().statusCode);
        n1vNRFSd.setUrl(Pk.MY3jR.eLbhX59K());
        mY3jR.onError(n1vNRFSd);
    }

    public void aB0u11(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, final String str, final net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (dhljW() > 0) {
            gbFHS2().postDelayed(new Runnable() { // from class: Qj.QLaNltKD
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.pwNLHN6(mY3jR, str, itX6BnZf);
                }
            }, this.dUI84);
        } else {
            iQJlO(mY3jR);
        }
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void aXYSYCVY(List list, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        m7KrVcu(list, mY3jR, str, str2);
    }

    public String ajI4U() {
        return Pk.MY3jR.N1vNRFSd.zDWsfFRp();
    }

    public void akPTh9t(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2, boolean z10) {
        yeAakhkZ(mY3jR, net.one97.paytm.pluginupi.common.network.LNd998w.GU39Hcg.eszJ2B0a(), net.one97.paytm.pluginupi.common.network.LNd998w.GU39Hcg.aXYSYCVY(this.eszJ2B0a, z10), net.one97.paytm.pluginupi.common.network.LNd998w.ivfTYNl(this.eszJ2B0a), new net.one97.paytm.pluginupi.common.model.AAnYcst(), str);
    }

    public void asrpyB(final GetOtpV3Response getOtpV3Response, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, final Mk.MY3jR mY3jR2, final net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (getOtpV3Response != null && "PENDING".equalsIgnoreCase(getOtpV3Response.getStatus()) && "106".equalsIgnoreCase(getOtpV3Response.getRespCode())) {
            if (getOtpV3Response.getRespDetails() == null || getOtpV3Response.getRespDetails().getPollConfig() == null) {
                e0iijGfH(mY3jR);
                return;
            }
            this.dUI84 = getOtpV3Response.getRespDetails().getPollConfig().getPollingTimeMilliSec();
            this.oZ7qYn = getOtpV3Response.getRespDetails().getPollConfig().getMaxRetriesInt();
            gbFHS2().postDelayed(new Runnable() { // from class: Qj.PGzD6265
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.bJd1xA(mY3jR2, mY3jR, getOtpV3Response, itX6BnZf);
                }
            }, getOtpV3Response.getRespDetails().getPollConfig().getInitialDelayMilliSec());
            return;
        }
        if (getOtpV3Response == null || !"FAILURE".equalsIgnoreCase(getOtpV3Response.getStatus())) {
            pe41HzYS(mY3jR2, false);
            e0iijGfH(mY3jR);
        } else {
            pe41HzYS(mY3jR2, false);
            fJF5ikJ(mY3jR, getOtpV3Response.getRespCode(), getOtpV3Response.getRespMessage());
        }
    }

    public void ax4dV(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, SetPinAsyncV2Response setPinAsyncV2Response, List list) {
        if (list == null || list.isEmpty()) {
            list = net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a.dUI84();
        }
        nZaGFW(itX6BnZf, mY3jR, str, setPinAsyncV2Response.getRequestId(), list);
    }

    public final /* synthetic */ void bJd1xA(Mk.MY3jR mY3jR, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR2, GetOtpV3Response getOtpV3Response, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (dhljW() > 0) {
            pe41HzYS(mY3jR, true);
            rD35B(mY3jR2, getOtpV3Response.getRequestId(), mY3jR, itX6BnZf);
        } else {
            pe41HzYS(mY3jR, false);
            e0iijGfH(mY3jR2);
        }
    }

    public void bYzRfh(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, String str, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str2, String str3) {
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd);
            return;
        }
        String strZ3luKc = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc();
        String str4 = net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.eszJ2B0a, UpiGTMLoader.pv6OM().vX83xAS8()) + "&requestId=" + strZ3luKc + "&timestamp=" + System.currentTimeMillis();
        new Gson();
        HashMap map = (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(map, itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getPspName());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("deviceId", net.one97.paytm.pluginupi.common.utils.Gyx10a.rtsRj(this.eszJ2B0a));
            jSONObject.put("mobile", net.one97.paytm.pluginupi.common.utils.ZTkvew3.fk0tr(this.eszJ2B0a, Boolean.FALSE));
            jSONObject.put("requestId", strZ3luKc);
            UpiSinglePspBankAccount selectedBankAccount = itX6BnZf.getSelectedBankAccount();
            jSONObject.put("operationType", str);
            if (selectedBankAccount != null) {
                jSONObject.put("prefferedAccRefId", selectedBankAccount.getDerivedAccRefId());
                jSONObject.put("preferredAccRefId", selectedBankAccount.getDerivedAccRefId());
                jSONObject.put("preferredAccountRefId", selectedBankAccount.getDerivedAccRefId());
                jSONObject.put("payerName", selectedBankAccount.getName());
                jSONObject.put("payerVa", itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getVpa());
            }
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, str4, new UpiRefreshAccountResponse("", "", "", "", null), (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a), map, jSONObject.toString(), new Response.Listener() { // from class: Qj.Gyx10a
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) ((IJRPaytmDataModel) obj));
            }
        }, new Response.ErrorListener() { // from class: Qj.NUIvmoc
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                mY3jR.onError((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError);
            }
        }, str2));
    }

    public final Map baBvqf(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a((HashMap) mapOZ7qYn, itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getPspName());
        return mapOZ7qYn;
    }

    public void bzHsCEa(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, Context context, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        fIz14cTt(Pk.MY3jR.AAnYcst.eszJ2B0a(this.eszJ2B0a), upiPluginCommonPayRequestModelPlugin, mY3jR, (HashMap) Pk.MY3jR.AAnYcst.aXYSYCVY(this.eszJ2B0a, upiPluginCommonPayRequestModelPlugin));
    }

    public void cNOKsX(UpiPluginGetOtpV3StatusModel upiPluginGetOtpV3StatusModel, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, Mk.MY3jR mY3jR2, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (upiPluginGetOtpV3StatusModel != null && "PENDING".equalsIgnoreCase(upiPluginGetOtpV3StatusModel.getStatus()) && "106".equalsIgnoreCase(upiPluginGetOtpV3StatusModel.getRespCode())) {
            pIeOLUO0(mY3jR, str, mY3jR2, itX6BnZf);
            return;
        }
        if (upiPluginGetOtpV3StatusModel != null && "SUCCESS".equalsIgnoreCase(upiPluginGetOtpV3StatusModel.getStatus()) && "0".equalsIgnoreCase(upiPluginGetOtpV3StatusModel.getRespCode())) {
            mY3jR.eszJ2B0a(upiPluginGetOtpV3StatusModel);
            pe41HzYS(mY3jR2, false);
            return;
        }
        pe41HzYS(mY3jR2, false);
        if (upiPluginGetOtpV3StatusModel != null) {
            kuaYnerb(mY3jR, upiPluginGetOtpV3StatusModel.getRespCode(), upiPluginGetOtpV3StatusModel.getRespMessage());
        } else {
            xtDvlagA(mY3jR);
        }
    }

    public final /* synthetic */ void cSo0B(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof UpiMultiPspProfileResponse)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(p363lp.GU39Hcg.cant_get_upi_profile_message));
            n1vNRFSd.setUrl(UpiGTMLoader.pv6OM().fxjjp3L());
            mY3jR.onError(n1vNRFSd);
            return;
        }
        UpiMultiPspProfileResponse upiMultiPspProfileResponse = (UpiMultiPspProfileResponse) iJRPaytmDataModel;
        if (upiMultiPspProfileResponse.getStatus().equalsIgnoreCase("SUCCESS") && "0".equalsIgnoreCase(upiMultiPspProfileResponse.getRespCode())) {
            mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd2.setAlertMessage(upiMultiPspProfileResponse.getRespMessage());
        n1vNRFSd2.setUniqueReference(upiMultiPspProfileResponse.getRespCode());
        n1vNRFSd2.setUrl(UpiGTMLoader.pv6OM().fxjjp3L());
        mY3jR.onError(n1vNRFSd2);
    }

    public final int dhljW() {
        int i10 = this.oZ7qYn;
        this.oZ7qYn = i10 - 1;
        return i10;
    }

    public void e0iijGfH(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(pXVfQS().getString(p363lp.GU39Hcg.upi_aotp_subheading_generate_otp_failed_retry));
        n1vNRFSd.setUrl(oFBLnx7());
        mY3jR.onError(n1vNRFSd);
    }

    public final String e13FQ6(String str) {
        return net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.eszJ2B0a, ajI4U()) + "&requestId=" + str;
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void eLbhX59K(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.AAnYcst aAnYcst, String str, final String str2) {
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.eszJ2B0a, UpiGTMLoader.pv6OM().ouycaSm());
        HashMap map = new HashMap();
        map.put("requestId", net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt());
        String strZDWsfFRp = net.one97.paytm.pluginupi.common.utils.VVpVRy.zDWsfFRp(this.eszJ2B0a, strAXYSYCVY, map);
        HashMap map2 = new HashMap();
        map2.put("Content-Type", "application/json");
        map2.put("channel-token", p497q7.LNd998w.d3penA(this.eszJ2B0a));
        map2.put("channel", Pk.MY3jR.eszJ2B0a);
        net.one97.paytm.pluginupi.common.model.transaction.GU39Hcg gU39Hcg = new net.one97.paytm.pluginupi.common.model.transaction.GU39Hcg(str, str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(gU39Hcg);
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.dUI84(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, strZDWsfFRp, new UpiPluginSmartTransferReponse("", null, null, "", ""), null, map2, new Gson().toJson(new net.one97.paytm.pluginupi.common.model.transaction.RkdvoZ(net.one97.paytm.pluginupi.common.utils.ZTkvew3.c1pvtY(this.eszJ2B0a), arrayList, net.one97.paytm.pluginupi.common.utils.ZTkvew3.fk0tr(this.eszJ2B0a, Boolean.FALSE))), new Response.Listener() { // from class: Qj.LksRT6
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                ZQB7k.gA0EO(str2, aAnYcst, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.RkdvoZ
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                ZQB7k.rJCQt16(str2, aAnYcst, volleyError);
            }
        }, ""), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, false);
    }

    public final /* synthetic */ void elpzZmY(Mk.MY3jR mY3jR, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR2, VolleyError volleyError) {
        pe41HzYS(mY3jR, false);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a());
        mY3jR2.onError(n1vNRFSd);
    }

    @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg
    public void eszJ2B0a(List list, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        sVizei(list, mY3jR, str, str2);
    }

    public void fDw2PHn(String str, final String str2, String str3, String str4, Ej.N1vNRFSd n1vNRFSd, final net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, final String str5) {
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.setUrl(yRhi0ouT());
            n1vNRFSd2.setAlertMessage(pXVfQS().getString(p363lp.GU39Hcg.network_error_message));
            n1vNRFSd2.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd2);
            return;
        }
        String strELbhX59K = Pk.MY3jR.N1vNRFSd.eLbhX59K();
        if (UpiGTMLoader.pv6OM().qTUhfZ()) {
            p746yj.GMtmhHQ.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, "upi_set_mpin", strELbhX59K, itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getPspName(), "Called", "", "", "", "", str5);
        }
        this.rjljd6i = System.currentTimeMillis();
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.eszJ2B0a, strELbhX59K);
        HashMap map = (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(map, itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getPspName());
        Map mapAXYSYCVY = Pk.MY3jR.N1vNRFSd.aXYSYCVY(str2);
        mapAXYSYCVY.put("fetchNewPollConfig", String.valueOf(UpiGTMLoader.pv6OM().qTUhfZ()));
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY, new SetPinAsyncV2Response("", "", "", "", new UpiPluginSetPinPollConfig()), (HashMap) mapAXYSYCVY, map, Pk.MY3jR.N1vNRFSd.eszJ2B0a(this.eszJ2B0a, n1vNRFSd, itX6BnZf, str3, str4, str).toString(), new Response.Listener() { // from class: Qj.AliKj1I
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.njNibPNp.k85yoboL(itX6BnZf, mY3jR, str5, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.ItX6BnZf
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.njNibPNp.pjLCAo(itX6BnZf, mY3jR, str5, str2, volleyError);
            }
        }, ""));
    }

    public final void fIz14cTt(final String str, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, HashMap map) {
        HashMap mapSupclA = supclA();
        if (upiPluginCommonPayRequestModelPlugin.getPspName() != null && !upiPluginCommonPayRequestModelPlugin.getPspName().isEmpty()) {
            mapSupclA = net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(mapSupclA, upiPluginCommonPayRequestModelPlugin.getPspName());
        }
        if (upiPluginCommonPayRequestModelPlugin.isPaytmMerchant()) {
            mapSupclA = net.one97.paytm.pluginupi.common.network.LNd998w.uTIfLNK0(mapSupclA, "PAYTM_QR_MERCHANTS");
        }
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.dUI84(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, str, new net.one97.paytm.pluginupi.common.model.AAnYcst(), null, mapSupclA, UpiUtilsKT.wtGiK9b(map, upiPluginCommonPayRequestModelPlugin.getExtendedInfo(), upiPluginCommonPayRequestModelPlugin.getIntlTxnReqDetails(), upiPluginCommonPayRequestModelPlugin.getInvoiceDetails()), new Response.Listener() { // from class: Qj.XR9Xco
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) ((IJRPaytmDataModel) obj));
            }
        }, new Response.ErrorListener() { // from class: Qj.H8UuVVi
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.njNibPNp.gGesuy64(str, mY3jR, volleyError);
            }
        }, upiPluginCommonPayRequestModelPlugin.getApiTag()), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
    }

    public void fJF5ikJ(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(str2);
        n1vNRFSd.setmErrorCode(str);
        n1vNRFSd.setUrl(oFBLnx7());
        mY3jR.onError(n1vNRFSd);
    }

    /* JADX INFO: renamed from: g6RGH0, reason: merged with bridge method [inline-methods] */
    public void pwNLHN6(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, final net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.GET, e13FQ6(str), new UpiPluginSetPinV2StatusModel(), null, (HashMap) qCP0O(itX6BnZf), "", new Response.Listener() { // from class: Qj.UvR31Td
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    this.njNibPNp.rxiMtKDl(mY3jR, itX6BnZf, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Qj.O0DWnU
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    this.njNibPNp.jQ1un5PA(mY3jR, volleyError);
                }
            }, ""));
            return;
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setUrl(ajI4U());
        n1vNRFSd.setAlertMessage(pXVfQS().getString(p363lp.GU39Hcg.network_error_message));
        n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
        mY3jR.onError(n1vNRFSd);
    }

    public final /* synthetic */ void gGesuy64(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd(volleyError);
        if (volleyError instanceof net.one97.paytm.pluginupi.common.network.N1vNRFSd) {
            n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
            n1vNRFSd.setmErrorCode("6000");
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_post_txn_error));
            n1vNRFSd.setUrl(str);
        } else {
            n1vNRFSd.setmErrorCode("6000");
            n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_post_txn_error));
            n1vNRFSd.setUrl(str);
        }
        mY3jR.onError(n1vNRFSd);
    }

    public void gOqrBax(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str2, String str3) {
        yeAakhkZ(mY3jR, Pk.MY3jR.C0158MY3jR.eszJ2B0a(), Pk.MY3jR.C0158MY3jR.aXYSYCVY(this.eszJ2B0a, str), net.one97.paytm.pluginupi.common.network.LNd998w.ivfTYNl(this.eszJ2B0a), new net.one97.paytm.pluginupi.common.model.AAnYcst(), str2);
    }

    public Handler gbFHS2() {
        return this.zDWsfFRp;
    }

    public final /* synthetic */ void h50zL1N(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("PulseEventTimeTracking", "In UpiProfileRemoteDataSource: ${System.currentTimeMillis()}, url: " + str);
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) iJRPaytmDataModel);
    }

    public final /* synthetic */ void hFmLjv(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, Mk.MY3jR mY3jR2, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, IJRPaytmDataModel iJRPaytmDataModel) {
        if (iJRPaytmDataModel instanceof UpiPluginGetOtpV3StatusModel) {
            UpiPluginGetOtpV3StatusModel upiPluginGetOtpV3StatusModel = (UpiPluginGetOtpV3StatusModel) iJRPaytmDataModel;
            cNOKsX(upiPluginGetOtpV3StatusModel, mY3jR, upiPluginGetOtpV3StatusModel.getRequestId(), mY3jR2, itX6BnZf);
        } else {
            pe41HzYS(mY3jR2, false);
            xtDvlagA(mY3jR);
        }
    }

    public void hOK23P5(String str, String str2, String str3, String str4, String str5, HashMap map) {
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.eszJ2B0a, UpiGTMLoader.pv6OM().nuVNgEgU() + UpiGTMLoader.pv6OM().mbqfW());
        HashMap map2 = new HashMap();
        map2.put("Content-Type", "application/json");
        map2.put("channel-token", p497q7.LNd998w.d3penA(this.eszJ2B0a));
        map2.put("channel", Pk.MY3jR.eszJ2B0a);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("appVersion", net.one97.paytm.pluginupi.common.utils.VVpVRy.qLLw0g(this.eszJ2B0a));
            jSONObject2.put("deviceId", net.one97.paytm.pluginupi.common.utils.ZTkvew3.c1pvtY(this.eszJ2B0a));
            jSONObject2.put("appId", net.one97.paytm.pluginupi.common.utils.ZTkvew3.yxejkub(this.eszJ2B0a));
            jSONObject2.put("osVersion", net.one97.paytm.pluginupi.common.utils.VVpVRy.bsO5Vo());
            jSONObject2.put("client", "androidapp");
            JSONArray jSONArray = new JSONArray();
            for (Iterator it2 = map.entrySet().iterator(); it2.hasNext(); it2 = it2) {
                Map.Entry entry = (Map.Entry) it2.next();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("paramName", entry.getKey());
                jSONObject3.put("paramValue", entry.getValue());
                jSONArray.put(jSONObject3);
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("txnID", str2);
            jSONObject4.put("txnAmount", str3);
            jSONObject4.put("deviceId", net.one97.paytm.pluginupi.common.utils.ZTkvew3.c1pvtY(this.eszJ2B0a));
            jSONObject4.put("appId", net.one97.paytm.pluginupi.common.utils.ZTkvew3.yxejkub(this.eszJ2B0a));
            Context context = this.eszJ2B0a;
            Boolean bool = Boolean.TRUE;
            jSONObject4.put("mobileNumber", net.one97.paytm.pluginupi.common.utils.ZTkvew3.fk0tr(context, bool));
            jSONObject4.put("payerAddr", str4);
            jSONObject4.put("payeeAddr", str5);
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("paramName", "salt");
            jSONObject5.put("paramValue", jSONObject4);
            jSONArray.put(jSONObject5);
            jSONObject.put("respCode", str);
            jSONObject.put("txnID", str2);
            jSONObject.put("mobileNumber", net.one97.paytm.pluginupi.common.utils.ZTkvew3.fk0tr(this.eszJ2B0a, bool));
            jSONObject.put("deviceInfo", jSONObject2);
            jSONObject.put("data", jSONArray);
        } catch (Exception unused) {
        }
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY, new Lj.U080F(), (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a), map2, jSONObject.toString(), new Response.Listener() { // from class: Qj.CWlPQz9u
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                ZQB7k.q1ORKN((IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.BgOcqi
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                ZQB7k.rtsRj(volleyError);
            }
        }, ""));
    }

    public void htsFy(final net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, Ej.N1vNRFSd n1vNRFSd, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, UpiPluginAOTPSupportDataModel upiPluginAOTPSupportDataModel, final Mk.MY3jR mY3jR2, final String str) {
        String str2;
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd2.setUrl(oFBLnx7());
            n1vNRFSd2.setAlertMessage(this.eszJ2B0a.getString(p363lp.GU39Hcg.network_error_message));
            n1vNRFSd2.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd2);
            return;
        }
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.aXYSYCVY();
        this.rjljd6i = System.currentTimeMillis();
        if (UpiGTMLoader.pv6OM().tF6en9aP()) {
            p746yj.GMtmhHQ.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, "upi_generate_otp", strAXYSYCVY, itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getPspName(), "Called", "", "", "", "", str);
            str2 = strAXYSYCVY;
        } else {
            str2 = strAXYSYCVY;
        }
        HashMap map = (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(map, itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getPspName());
        net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI lx1jI = net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a;
        Map mapZDWsfFRp = lx1jI.zDWsfFRp(this.eszJ2B0a);
        final String strFIz14cTt = upiPluginAOTPSupportDataModel.getIsResendBankOTP() ? net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt() : upiPluginAOTPSupportDataModel.getAotpRequestId();
        mapZDWsfFRp.put("requestId", strFIz14cTt);
        mapZDWsfFRp.put("fetchNewPollConfig", String.valueOf(UpiGTMLoader.pv6OM().tF6en9aP()));
        JSONObject jSONObjectELbhX59K = lx1jI.eLbhX59K(itX6BnZf, this.eszJ2B0a);
        try {
            jSONObjectELbhX59K.put(p524r4.HicDZW.KEY_ACC_REF_ID, itX6BnZf.getSelectedBankAccount().getDerivedAccRefId());
            jSONObjectELbhX59K.put(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, n1vNRFSd.getExpiryDate());
            jSONObjectELbhX59K.put("cardDigits", n1vNRFSd.getCardDigits());
            jSONObjectELbhX59K.put("format", upiPluginAOTPSupportDataModel.getFormat());
            jSONObjectELbhX59K.put("vpa", itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getVpa());
            if ("FORMAT3".equalsIgnoreCase(upiPluginAOTPSupportDataModel.getFormat())) {
                jSONObjectELbhX59K.put("aadhaarDigits", upiPluginAOTPSupportDataModel.getAadhaarDigits());
                jSONObjectELbhX59K.put("otpRequestType", upiPluginAOTPSupportDataModel.getSubType());
                jSONObjectELbhX59K.put("aadhaarTimeStamp", upiPluginAOTPSupportDataModel.getAadhaarTimeStamp());
            }
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, str2, new GetOtpV3Response("", "", "", "", new UpiPluginGetOtpPollConfig()), (HashMap) mapZDWsfFRp, map, jSONObjectELbhX59K.toString(), new Response.Listener() { // from class: Qj.JmXmcSi
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.njNibPNp.pfHToxF(itX6BnZf, mY3jR, mY3jR2, str, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.Jg4Z0Io9
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.njNibPNp.o2Yc6s8(itX6BnZf, mY3jR, mY3jR2, str, strFIz14cTt, volleyError);
            }
        }, ""));
    }

    public void iQJlO(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(pXVfQS().getString(p363lp.GU39Hcg.upi_aotp_pin_status_failed_subheading));
        n1vNRFSd.setUrl(ajI4U());
        n1vNRFSd.setmErrorCode("106");
        mY3jR.onError(n1vNRFSd);
    }

    public final String iQPti() {
        this.zPJpxWz = System.currentTimeMillis();
        return (this.zPJpxWz - this.rjljd6i) + "";
    }

    public void ixFdeR(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, final String str, Map map, Map map2, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            new Gson();
            net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, str, sFMiYa, (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.eLbhX59K(this.eszJ2B0a), (HashMap) map2, new JSONObject(map).toString(), new Response.Listener() { // from class: Qj.O5Z56VT6
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    this.njNibPNp.h50zL1N(str, mY3jR, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Qj.AXWzg4r
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    this.njNibPNp.xAepMXB(str, mY3jR, volleyError);
                }
            }, ""));
        }
    }

    public void jNLC3lHE(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        fIz14cTt(Pk.MY3jR.RFQ3AA8.eszJ2B0a(Boolean.valueOf(upiPluginCommonPayRequestModelPlugin.isMandateAFA())), upiPluginCommonPayRequestModelPlugin, mY3jR, (HashMap) Pk.MY3jR.RFQ3AA8.aXYSYCVY(this.eszJ2B0a, upiPluginCommonPayRequestModelPlugin));
    }

    public final /* synthetic */ void jQ1un5PA(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
        n1vNRFSd.setUrl(ajI4U());
        mY3jR.onError(n1vNRFSd);
    }

    public final /* synthetic */ void jwHWK(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setmErrorCode(volleyError.networkResponse.statusCode + "");
        n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(p363lp.GU39Hcg.time_out_error_message));
        n1vNRFSd.setUrl(str);
        mY3jR.onError(n1vNRFSd);
    }

    public void k1RnCK1W(final SetPinAsyncV2Response setPinAsyncV2Response, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, final net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (setPinAsyncV2Response != null && setPinAsyncV2Response.getRespDetails() != null && setPinAsyncV2Response.getRespDetails().getPollConfig() != null && "PENDING".equalsIgnoreCase(setPinAsyncV2Response.getStatus()) && "106".equalsIgnoreCase(setPinAsyncV2Response.getRespCode())) {
            this.dUI84 = setPinAsyncV2Response.getRespDetails().getPollConfig().getPollingTimeMilliSec();
            this.oZ7qYn = setPinAsyncV2Response.getRespDetails().getPollConfig().getMaxRetriesInt();
            gbFHS2().postDelayed(new Runnable() { // from class: Qj.AfGFIA
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.oZuW0(mY3jR, setPinAsyncV2Response, itX6BnZf);
                }
            }, setPinAsyncV2Response.getRespDetails().getPollConfig().getInitialDelayMilliSec());
        } else if (setPinAsyncV2Response == null || !"FAILURE".equalsIgnoreCase(setPinAsyncV2Response.getStatus())) {
            k3b39g5(mY3jR);
        } else {
            r1Qlf(mY3jR, setPinAsyncV2Response.getRespCode(), setPinAsyncV2Response.getRespMessage());
        }
    }

    public void k3b39g5(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(pXVfQS().getString(p363lp.GU39Hcg.upi_aotp_pin_status_failed_subheading));
        n1vNRFSd.setUrl(yRhi0ouT());
        mY3jR.onError(n1vNRFSd);
    }

    public void kOOHmYh(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, Context context, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        fIz14cTt(Pk.MY3jR.LNd998w.aXYSYCVY(this.eszJ2B0a, true), upiPluginCommonPayRequestModelPlugin, mY3jR, (HashMap) Pk.MY3jR.LNd998w.osx7Pl0E(this.eszJ2B0a, upiPluginCommonPayRequestModelPlugin));
    }

    public final void kuaYnerb(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        if (str2 == null) {
            str2 = pXVfQS().getString(p363lp.GU39Hcg.upi_aotp_subheading_generate_otp_failed_retry);
        }
        n1vNRFSd.setAlertMessage(str2);
        if (str == null) {
            str = "106";
        }
        n1vNRFSd.setmErrorCode(str);
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a());
        mY3jR.onError(n1vNRFSd);
    }

    public final void m7KrVcu(List list, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        String json;
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd);
            return;
        }
        String strAXYSYCVY = Pk.MY3jR.XbU7b.aXYSYCVY(this.eszJ2B0a);
        Map mapQLLw0g = net.one97.paytm.pluginupi.common.network.LNd998w.qLLw0g(this.eszJ2B0a);
        Map mapEszJ2B0a = Pk.MY3jR.XbU7b.eszJ2B0a(this.eszJ2B0a);
        HashMap map = new HashMap();
        map.put("accountRefIds", list);
        try {
            json = new Gson().toJson(map);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.ivfTYNl(e10);
            json = "";
        }
        String str3 = json;
        final String strAXYSYCVY2 = net.one97.paytm.pluginupi.common.utils.ZTkvew3.aXYSYCVY(this.eszJ2B0a, strAXYSYCVY);
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY2, new UpiPluginSetDefaultBankDataModel(), (HashMap) mapEszJ2B0a, (HashMap) mapQLLw0g, str3, new Response.Listener() { // from class: Qj.FsJiNjAN
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) ((IJRPaytmDataModel) obj));
            }
        }, new Response.ErrorListener() { // from class: Qj.Kuh1mAB7
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.njNibPNp.r5PETn(strAXYSYCVY2, mY3jR, volleyError);
            }
        }, ""));
    }

    public void nCkWf(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, final String str, Map map, Map map2, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, String str2, final int i10) {
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.dUI84(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, str, new net.one97.paytm.pluginupi.common.model.AAnYcst(), null, (HashMap) map2, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.nyeBEo(map), new Response.Listener() { // from class: Qj.ECK8f
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    this.njNibPNp.tV9jQB5(str, mY3jR, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Qj.ZTkvew3
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    this.njNibPNp.sxIF4R1(str, i10, mY3jR, volleyError);
                }
            }, str2), CJRCommonNetworkCall.VerticalId.TPAP_UPI, CJRCommonNetworkCall.UserFacing.USER_FACING, -1, -1, true);
        } else {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd);
        }
    }

    public final void nZaGFW(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2, List list) {
        net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a.zPJpxWz(list, new AAnYcst(itX6BnZf, str, mY3jR), "", this.eszJ2B0a, e13FQ6(str2), (HashMap) qCP0O(itX6BnZf), null, "", new UpiPluginSetPinV2StatusModel());
    }

    public final /* synthetic */ void o2Yc6s8(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, Mk.MY3jR mY3jR2, String str, String str2, VolleyError volleyError) {
        if (UpiGTMLoader.pv6OM().tF6en9aP()) {
            net.one97.paytm.pluginupi.common.utils.RNKsLmd rNKsLmd = net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a;
            if (rNKsLmd.qLLw0g((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError)) {
                pv6OM(itX6BnZf, mY3jR, mY3jR2, str, str2, rNKsLmd.dUI84());
                return;
            }
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
        n1vNRFSd.setUrl(oFBLnx7());
        mY3jR.onError(n1vNRFSd);
    }

    public String oFBLnx7() {
        return net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.aXYSYCVY();
    }

    public final boolean oG3PNj(SetPinAsyncV2Response setPinAsyncV2Response) {
        return setPinAsyncV2Response.getRespDetails() == null || setPinAsyncV2Response.getRespDetails().getPollConfig() == null;
    }

    public final /* synthetic */ void oZuW0(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, SetPinAsyncV2Response setPinAsyncV2Response, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (dhljW() > 0) {
            pwNLHN6(mY3jR, setPinAsyncV2Response.getRequestId(), itX6BnZf);
        } else {
            k3b39g5(mY3jR);
        }
    }

    public void oqgjooY(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        String strAXYSYCVY = net.one97.paytm.pluginupi.common.utils.ZTkvew3.aXYSYCVY(this.eszJ2B0a, net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.eszJ2B0a, Pk.MY3jR.eLbhX59K()));
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        Map mapEszJ2B0a = Pk.MY3jR.eszJ2B0a(this.eszJ2B0a);
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY, new UpiPluginDeregisterUpiLiteResponse("", "", ""), (HashMap) mapEszJ2B0a, (HashMap) mapOZ7qYn, Pk.MY3jR.aXYSYCVY(str, str2, str3, str4, str5, this.eszJ2B0a), new Response.Listener() { // from class: Qj.I1KGSb0S
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                ZQB7k.yxejkub(mY3jR, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.QChIE25g
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                mY3jR.onError((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError);
            }
        }, ""));
    }

    /* JADX INFO: renamed from: pGHyP, reason: merged with bridge method [inline-methods] */
    public void pfHToxF(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, Mk.MY3jR mY3jR2, String str, IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof GetOtpV3Response)) {
            e0iijGfH(mY3jR);
            return;
        }
        GetOtpV3Response getOtpV3Response = (GetOtpV3Response) iJRPaytmDataModel;
        if (!UpiGTMLoader.pv6OM().tF6en9aP()) {
            asrpyB(getOtpV3Response, mY3jR, mY3jR2, itX6BnZf);
            return;
        }
        UpiPluginGetOtpPollConfig respDetails = getOtpV3Response.getRespDetails();
        List<Integer> pollIntervalList = respDetails != null ? respDetails.getPollIntervalList() : null;
        if ("FAILURE".equalsIgnoreCase(getOtpV3Response.getStatus()) || ((pollIntervalList == null || pollIntervalList.isEmpty()) && !rE2D9ww(getOtpV3Response))) {
            asrpyB(getOtpV3Response, mY3jR, mY3jR2, itX6BnZf);
        } else {
            zgyCN88q(itX6BnZf, mY3jR, mY3jR2, str, getOtpV3Response, pollIntervalList);
        }
    }

    public void pIeOLUO0(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, final String str, final Mk.MY3jR mY3jR2, final net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (dhljW() > 0) {
            gbFHS2().postDelayed(new Runnable() { // from class: Qj.RNKsLmd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.rD35B(mY3jR, str, mY3jR2, itX6BnZf);
                }
            }, this.dUI84);
        } else {
            pe41HzYS(mY3jR2, false);
            xtDvlagA(mY3jR);
        }
    }

    public Context pXVfQS() {
        return this.eszJ2B0a;
    }

    public void pe41HzYS(Mk.MY3jR mY3jR, boolean z10) {
        if (mY3jR != null) {
            if (z10) {
                mY3jR.eszJ2B0a();
            } else {
                mY3jR.aXYSYCVY();
            }
        }
    }

    public final /* synthetic */ void pjLCAo(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2, VolleyError volleyError) {
        if (UpiGTMLoader.pv6OM().qTUhfZ()) {
            net.one97.paytm.pluginupi.common.utils.RNKsLmd rNKsLmd = net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a;
            if (rNKsLmd.qLLw0g((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError)) {
                nZaGFW(itX6BnZf, mY3jR, str, str2, rNKsLmd.dUI84());
                return;
            }
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError;
        n1vNRFSd.setUrl(yRhi0ouT());
        n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
        mY3jR.onError(n1vNRFSd);
    }

    public final void pv6OM(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, Mk.MY3jR mY3jR2, String str, String str2, List list) {
        net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a.zPJpxWz(list, new MY3jR(itX6BnZf, str, mY3jR, mY3jR2), "", this.eszJ2B0a, zlPyDfl(str2), (HashMap) baBvqf(itX6BnZf), null, "", new UpiPluginGetOtpV3StatusModel());
    }

    public final Map qCP0O(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        Map mapOZ7qYn = net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a((HashMap) mapOZ7qYn, itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getPspName());
        return mapOZ7qYn;
    }

    public final void r1Qlf(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(str2);
        n1vNRFSd.setmErrorCode(str);
        n1vNRFSd.setUrl(yRhi0ouT());
        mY3jR.onError(n1vNRFSd);
    }

    public final /* synthetic */ void r5PETn(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setmErrorCode(volleyError.networkResponse.statusCode + "");
        n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(p363lp.GU39Hcg.time_out_error_message));
        n1vNRFSd.setUrl(str);
        mY3jR.onError(n1vNRFSd);
    }

    public void rCZ0V(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str) {
        HashMap map = new HashMap();
        map.put(p497q7.SFMiYa.KEY_SESSION_TOKEN, p497q7.LNd998w.d3penA(this.eszJ2B0a));
        map.put(p497q7.SFMiYa.KEY_DEVICE_ID, net.one97.paytm.pluginupi.common.utils.ZTkvew3.c1pvtY(this.eszJ2B0a));
        map.put("channel", Pk.MY3jR.eszJ2B0a);
        map.put("Content-Type", "application/x-www-form-urlencoded");
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.GET, net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.eszJ2B0a, UpiGTMLoader.pv6OM().fxjjp3L()) + "&fetchInactiveProfile=true&seq-no=" + net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt(), new UpiMultiPspProfileResponse(), null, map, "", new Response.Listener() { // from class: Qj.UjGBKKw
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                this.njNibPNp.cSo0B(mY3jR, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.YcaGN
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                mY3jR.onError((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError);
            }
        }, str));
    }

    public final boolean rE2D9ww(GetOtpV3Response getOtpV3Response) {
        return getOtpV3Response.getRespDetails() == null || getOtpV3Response.getRespDetails().getPollConfig() == null;
    }

    public void rrOpSI(String str) {
        net.one97.paytm.pluginupi.common.network.Lx1jI.eszJ2B0a.eLbhX59K(this.eszJ2B0a, str);
    }

    public final /* synthetic */ void rxiMtKDl(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof UpiPluginSetPinV2StatusModel)) {
            iQJlO(mY3jR);
        } else {
            UpiPluginSetPinV2StatusModel upiPluginSetPinV2StatusModel = (UpiPluginSetPinV2StatusModel) iJRPaytmDataModel;
            sgCXktTD(upiPluginSetPinV2StatusModel, mY3jR, upiPluginSetPinV2StatusModel.getRequestId(), itX6BnZf);
        }
    }

    public final void sVizei(List list, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, String str2) {
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.eszJ2B0a)) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
            n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
            mY3jR.onError(n1vNRFSd);
            return;
        }
        String strEszJ2B0a = net.one97.paytm.pluginupi.common.network.LNd998w.W7Cnq5.eszJ2B0a(this.eszJ2B0a);
        Map mapZDWsfFRp = net.one97.paytm.pluginupi.common.network.LNd998w.zDWsfFRp(this.eszJ2B0a);
        Map mapAXYSYCVY = net.one97.paytm.pluginupi.common.network.LNd998w.W7Cnq5.aXYSYCVY(this.eszJ2B0a);
        HashMap map = new HashMap();
        map.put("accountRefIds", list);
        String json = "";
        map.put("reason", "");
        try {
            json = new Gson().toJson(map);
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.ivfTYNl(e10);
        }
        String str3 = json;
        final String strAXYSYCVY = net.one97.paytm.pluginupi.common.utils.ZTkvew3.aXYSYCVY(this.eszJ2B0a, strEszJ2B0a);
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, strAXYSYCVY, new UpiPluginDeleteBankDataModel(), (HashMap) mapAXYSYCVY, (HashMap) mapZDWsfFRp, str3, new Response.Listener() { // from class: Qj.VI3TfJlk
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.SFMiYa) ((IJRPaytmDataModel) obj));
            }
        }, new Response.ErrorListener() { // from class: Qj.IMpOqqn
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                this.njNibPNp.jwHWK(strAXYSYCVY, mY3jR, volleyError);
            }
        }, str));
    }

    public void sgCXktTD(UpiPluginSetPinV2StatusModel upiPluginSetPinV2StatusModel, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (upiPluginSetPinV2StatusModel != null && "PENDING".equalsIgnoreCase(upiPluginSetPinV2StatusModel.getStatus()) && "106".equalsIgnoreCase(upiPluginSetPinV2StatusModel.getRespCode())) {
            aB0u11(mY3jR, str, itX6BnZf);
            return;
        }
        if (upiPluginSetPinV2StatusModel != null && "SUCCESS".equalsIgnoreCase(upiPluginSetPinV2StatusModel.getStatus()) && "0".equalsIgnoreCase(upiPluginSetPinV2StatusModel.getRespCode())) {
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
            aAnYcst.setSuccess(true);
            aAnYcst.setResponse(upiPluginSetPinV2StatusModel.getRespCode());
            mY3jR.eszJ2B0a(aAnYcst);
            return;
        }
        if (upiPluginSetPinV2StatusModel != null) {
            r1Qlf(mY3jR, upiPluginSetPinV2StatusModel.getRespCode(), upiPluginSetPinV2StatusModel.getRespMessage());
        } else {
            iQJlO(mY3jR);
        }
    }

    public final HashMap supclA() {
        return (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
    }

    public final /* synthetic */ void sxIF4R1(String str, int i10, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("PulseEventTimeTracking", "In UpiProfileRemoteDataSource: ${System.currentTimeMillis()}, url: " + str);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setmErrorCode(volleyError.networkResponse.statusCode + "");
        if (i10 == 13) {
            p746yj.Qq2TyU2J.aXYSYCVY(this.eszJ2B0a, "upi_onb_v1", "va_availability_response_failure", n1vNRFSd.getmErrorCode(), "", "", "/upi_onb_device_binding_process", "PayTM");
        }
        n1vNRFSd.setAlertMessage(this.eszJ2B0a.getString(p363lp.GU39Hcg.time_out_error_message));
        n1vNRFSd.setUrl(str);
        mY3jR.onError(n1vNRFSd);
    }

    public final /* synthetic */ void tV9jQB5(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, IJRPaytmDataModel iJRPaytmDataModel) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("PulseEventTimeTracking", "In UpiProfileRemoteDataSource: ${System.currentTimeMillis()}, url: " + str);
        mY3jR.eszJ2B0a((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel);
    }

    /* JADX INFO: renamed from: u4hrVG5i, reason: merged with bridge method [inline-methods] */
    public void k85yoboL(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof SetPinAsyncV2Response)) {
            k3b39g5(mY3jR);
            return;
        }
        SetPinAsyncV2Response setPinAsyncV2Response = (SetPinAsyncV2Response) iJRPaytmDataModel;
        if (!UpiGTMLoader.pv6OM().qTUhfZ()) {
            k1RnCK1W(setPinAsyncV2Response, mY3jR, itX6BnZf);
            return;
        }
        UpiPluginSetPinPollConfig respDetails = setPinAsyncV2Response.getRespDetails();
        List<Integer> pollIntervalList = respDetails != null ? respDetails.getPollIntervalList() : null;
        if ("FAILURE".equalsIgnoreCase(setPinAsyncV2Response.getStatus()) || ((pollIntervalList == null || pollIntervalList.isEmpty()) && !oG3PNj(setPinAsyncV2Response))) {
            k1RnCK1W(setPinAsyncV2Response, mY3jR, itX6BnZf);
        } else {
            ax4dV(itX6BnZf, mY3jR, str, setPinAsyncV2Response, pollIntervalList);
        }
    }

    public void wZvYQ(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str2, String str3) {
        ixFdeR(mY3jR, net.one97.paytm.pluginupi.common.network.LNd998w.XbU7b.eszJ2B0a(this.eszJ2B0a), net.one97.paytm.pluginupi.common.network.LNd998w.XbU7b.aXYSYCVY(this.eszJ2B0a, str), net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a), new UpiPluginCreateSignatureResponse());
    }

    /* JADX INFO: renamed from: wzitIAJ8, reason: merged with bridge method [inline-methods] */
    public void rD35B(final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, final Mk.MY3jR mY3jR2, final net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf) {
        if (net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(pXVfQS())) {
            net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.ivfTYNl(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.GET, zlPyDfl(str), new UpiPluginGetOtpV3StatusModel(), null, (HashMap) baBvqf(itX6BnZf), "", new Response.Listener() { // from class: Qj.EY5bX
                @Override // com.android.volley.Response.Listener
                public final void onResponse(Object obj) {
                    this.njNibPNp.hFmLjv(mY3jR, mY3jR2, itX6BnZf, (IJRPaytmDataModel) obj);
                }
            }, new Response.ErrorListener() { // from class: Qj.Qq2TyU2J
                @Override // com.android.volley.Response.ErrorListener
                public final void onErrorResponse(VolleyError volleyError) {
                    this.njNibPNp.elpzZmY(mY3jR2, mY3jR, volleyError);
                }
            }, ""));
            return;
        }
        pe41HzYS(mY3jR2, false);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a());
        n1vNRFSd.setAlertMessage(pXVfQS().getString(p363lp.GU39Hcg.network_error_message));
        n1vNRFSd.setmErrorCode(p497q7.SFMiYa.NETWORK_ERROR_CODE);
        mY3jR.onError(n1vNRFSd);
    }

    public final /* synthetic */ void xAepMXB(String str, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, VolleyError volleyError) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a("PulseEventTimeTracking", "In UpiProfileRemoteDataSource: ${System.currentTimeMillis()}, url: " + str);
        mY3jR.onError((net.one97.paytm.pluginupi.common.network.N1vNRFSd) volleyError);
    }

    public void xtDvlagA(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setmErrorCode("106");
        n1vNRFSd.setAlertMessage(pXVfQS().getString(p363lp.GU39Hcg.upi_aotp_subheading_generate_otp_failed_retry));
        n1vNRFSd.setUrl(net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a());
        mY3jR.onError(n1vNRFSd);
    }

    public String yRhi0ouT() {
        return Pk.MY3jR.N1vNRFSd.eLbhX59K();
    }

    public void yeAakhkZ(net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str, Map map, Map map2, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, String str2) {
        nCkWf(mY3jR, str, map, map2, sFMiYa, str2, -1);
    }

    public void yiLiUsMh(String str, Ej.N1vNRFSd n1vNRFSd, net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, final net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, String str2, String str3) {
        HashMap map = (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.oZ7qYn(this.eszJ2B0a);
        net.one97.paytm.pluginupi.common.network.LNd998w.eszJ2B0a(map, itX6BnZf.getSelectedBankAccount().getPspLinkedAccount().getPspName());
        net.one97.paytm.pluginupi.common.network.HicDZW.eszJ2B0a.osx7Pl0E(this.eszJ2B0a, new net.one97.paytm.pluginupi.common.model.U080F(CJRCommonNetworkCall.MethodType.POST, net.one97.paytm.pluginupi.common.network.LNd998w.RFQ3AA8.eLbhX59K(), new UpiPluginGetOtpResponse("", "", "", ""), (HashMap) net.one97.paytm.pluginupi.common.network.LNd998w.RFQ3AA8.aXYSYCVY(str), map, net.one97.paytm.pluginupi.common.network.LNd998w.RFQ3AA8.eszJ2B0a(this.eszJ2B0a, itX6BnZf, n1vNRFSd), new Response.Listener() { // from class: Qj.GMtmhHQ
            @Override // com.android.volley.Response.Listener
            public final void onResponse(Object obj) {
                ZQB7k.wtGiK9b(mY3jR, (IJRPaytmDataModel) obj);
            }
        }, new Response.ErrorListener() { // from class: Qj.ZKBAd
            @Override // com.android.volley.Response.ErrorListener
            public final void onErrorResponse(VolleyError volleyError) {
                ZQB7k.jAM6dcNA(mY3jR, volleyError);
            }
        }, str2), CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER);
    }

    public void zgyCN88q(net.one97.paytm.pluginupi.common.model.ItX6BnZf itX6BnZf, net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR mY3jR, Mk.MY3jR mY3jR2, String str, GetOtpV3Response getOtpV3Response, List list) {
        if (list == null || list.isEmpty()) {
            list = net.one97.paytm.pluginupi.common.utils.RNKsLmd.eszJ2B0a.dUI84();
        }
        pv6OM(itX6BnZf, mY3jR, mY3jR2, str, getOtpV3Response.getRequestId(), list);
    }

    public final String zlPyDfl(String str) {
        return net.one97.paytm.pluginupi.common.utils.VVpVRy.aXYSYCVY(this.eszJ2B0a, net.one97.paytm.pluginupi.common.network.LNd998w.Lx1jI.eszJ2B0a()) + "&requestId=" + str;
    }

    public static /* synthetic */ void q1ORKN(IJRPaytmDataModel iJRPaytmDataModel) {
    }

    public static /* synthetic */ void rtsRj(VolleyError volleyError) {
    }
}
