package net.one97.paytm.moneytransfer.postpayment.presenter;

import Ef.Bv3FS;
import Ef.ErrorMessageConfigModel;
import Jf.O5Z56VT6;
import Jf.U080F;
import Jf.UjGBKKw;
import Jf.VI3TfJlk;
import Jj.UpiPluginLiteTopUpResponse;
import Oj.UpiPluginServiceActionResponse;
import Vn.PYiNAdIe;
import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.base.repository.source.remote.Qq2TyU2J;
import net.one97.paytm.moneytransfer.postpayment.model.CheckStatusRequestModel;
import net.one97.paytm.moneytransfer.postpayment.util.MTPPSUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.lite.UpiPluginUPILiteDataModel;
import net.one97.paytm.pluginupi.common.model.transaction.CTAModelPlugin;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.model.transaction.RNKsLmd;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.repository.HicDZW;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.ppsmapper.WalletDataModel;
import net.one97.paytm.upi.transaction.common.models.VVpVRy;
import org.json.JSONException;
import org.json.JSONObject;
import p332kp.Gyx10a;
import p497q7.Lx1jI;
import p557s7.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MTPostPaymentPresenter implements p775zj.MY3jR {
    public p270ip.AAnYcst aXYSYCVY;
    public Jf.AAnYcst bsO5Vo;
    public O5Z56VT6 c1pvtY;
    public String dUI84;
    public He.LNd998w eLbhX59K;
    public Be.LNd998w eszJ2B0a;
    public p083ck.RFQ3AA8 ivfTYNl;
    public List jAM6dcNA;
    public Bv3FS oZ7qYn;
    public HicDZW osx7Pl0E;
    public Hf.RFQ3AA8 q1ORKN;
    public List rJCQt16;
    public p630uk.AAnYcst zDWsfFRp;
    public boolean rjljd6i = false;
    public String zPJpxWz = "trust";
    public String qLLw0g = "deviceToken";
    public boolean uTIfLNK0 = false;
    public boolean uYRSwDm = false;
    public String yxejkub = null;
    public boolean mTWLV = false;
    public Boolean rtsRj = Boolean.FALSE;
    public boolean oyaOvpOs = false;
    public boolean n84TFkA9 = false;
    public boolean sMxPLer = false;
    public GU39Hcg.MY3jR eImdmIyv = new MY3jR();
    public GU39Hcg.MY3jR mK94T = new AAnYcst();

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.postpayment.presenter.MTPostPaymentPresenter$5, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    class AnonymousClass5 extends ResultReceiver {
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ MTPostPaymentPresenter vo5p9AUA;

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i10, Bundle bundle) {
            super.onReceiveResult(i10, bundle);
            if (this.vo5p9AUA.cSo0B()) {
                if (i10 == 3) {
                    this.vo5p9AUA.eszJ2B0a.kYt7w();
                } else {
                    this.vo5p9AUA.elpzZmY(bundle, this.njNibPNp);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements GU39Hcg.MY3jR {
        public AAnYcst() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MTPostPaymentPresenter.this.cSo0B() && (sFMiYa instanceof UpiPluginLiteTopUpResponse)) {
                UpiPluginLiteTopUpResponse upiPluginLiteTopUpResponse = (UpiPluginLiteTopUpResponse) sFMiYa;
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
                aAnYcst.setCommonPayApi(true);
                aAnYcst.setMessage(upiPluginLiteTopUpResponse.getResponseMessage());
                aAnYcst.setSeqNo(upiPluginLiteTopUpResponse.getTxnId());
                aAnYcst.setBankRRN(upiPluginLiteTopUpResponse.getBankRRN());
                aAnYcst.setResponse(upiPluginLiteTopUpResponse.getResponseCode());
                if (upiPluginLiteTopUpResponse.getStatus().equalsIgnoreCase("PENDING")) {
                    aAnYcst.setSuccess(true);
                    MTPostPaymentPresenter.this.eszJ2B0a.sxIF4R1(aAnYcst);
                } else {
                    MTPostPaymentPresenter.this.eszJ2B0a.pGHyP();
                    MTPostPaymentPresenter.this.eszJ2B0a.sxIF4R1(MTPostPaymentPresenter.this.asrpyB(aAnYcst, 200, true));
                    MTPostPaymentPresenter.this.eszJ2B0a.aNB31q(true, "200", true, aAnYcst.getResponse(), aAnYcst.getMessage());
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) throws wndzh.MY3jR {
            NetworkResponse networkResponse;
            if (MTPostPaymentPresenter.this.cSo0B()) {
                int i10 = (n1vNRFSd == null || (networkResponse = n1vNRFSd.networkResponse) == null) ? -1 : networkResponse.statusCode;
                if (Je.GU39Hcg.n84TFkA9(i10)) {
                    MTPostPaymentPresenter.this.eszJ2B0a.kHUok5hr();
                    return;
                }
                MTPostPaymentPresenter.this.eszJ2B0a.oZuW0(n1vNRFSd.getmErrorCode());
                if ((!MTPostPaymentPresenter.this.jAM6dcNA.contains(String.valueOf(i10)) || !n1vNRFSd.isRequestSent()) && !MTPostPaymentPresenter.this.rJCQt16.contains(String.valueOf(i10))) {
                    MTPostPaymentPresenter.this.eszJ2B0a.cSo0B(MTPostPaymentPresenter.this.asrpyB(null, i10, true));
                    MTPostPaymentPresenter.this.eszJ2B0a.aNB31q(true, String.valueOf(i10), n1vNRFSd.isRequestSent(), null, null);
                    return;
                }
                MTPostPaymentPresenter.this.eszJ2B0a.hk3cm(MTPostPaymentPresenter.this.yeAakhkZ(n1vNRFSd));
                new CLlibHawkeyeEventBuilder().setCustomMessage("statusCode : " + i10 + " isRequestSent : " + n1vNRFSd.isRequestSent() + " isForceEnabled" + UhFXwfhx.kTQyJgB().a3NdtE()).setScreenName("lite-topup").setFlow("txn_error").setVerticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).pushHawkEyeEvent(MTPostPaymentPresenter.this.eszJ2B0a.q621agW());
                MTPostPaymentPresenter.this.eszJ2B0a.aNB31q(false, String.valueOf(i10), n1vNRFSd.isRequestSent(), null, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements He.RFQ3AA8.MY3jR {
        public LNd998w() {
        }

        @Override // He.RFQ3AA8.MY3jR
        public void eszJ2B0a(HashMap map) {
            MTPostPaymentPresenter.this.eszJ2B0a.xtQACAHT(map);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements GU39Hcg.MY3jR {
        public MY3jR() {
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MTPostPaymentPresenter.this.cSo0B()) {
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
                aAnYcst.setCommonPayApi(true);
                boolean z10 = aAnYcst.getResponse().equalsIgnoreCase("92") || aAnYcst.getResponse().equalsIgnoreCase("91") || aAnYcst.getResponse().equalsIgnoreCase("RB");
                if (MTPostPaymentPresenter.this.sMxPLer && VI3TfJlk.ivfTYNl()) {
                    MTPostPaymentPresenter.this.bsO5Vo.sMxPLer(aAnYcst.getResponse());
                    if (z10) {
                        aAnYcst.getResponse();
                        return;
                    }
                }
                if (z10) {
                    MTPostPaymentPresenter.this.eszJ2B0a.sxIF4R1(aAnYcst);
                } else if (MTPostPaymentPresenter.this.uYRSwDm) {
                    MTPostPaymentPresenter.this.eszJ2B0a.sxIF4R1(MTPostPaymentPresenter.this.pv6OM(aAnYcst));
                } else {
                    MTPostPaymentPresenter.this.eszJ2B0a.pGHyP();
                    MTPostPaymentPresenter.this.eszJ2B0a.sxIF4R1(MTPostPaymentPresenter.this.asrpyB(aAnYcst, 200, true));
                    if (!MTPostPaymentPresenter.this.rtsRj.booleanValue()) {
                        MTPostPaymentPresenter.this.k85yoboL(aAnYcst.getResponse(), MTPostPaymentPresenter.this.eszJ2B0a.q621agW().getString(XR9Xco.mt_pps_offline_generic_message_failure), p289jd.Bv3FS.FAILURE, MTPostPaymentPresenter.this.cNOKsX());
                    }
                    MTPostPaymentPresenter.this.eszJ2B0a.aNB31q(true, "200", true, aAnYcst.getResponse(), aAnYcst.getMessage());
                }
                aAnYcst.getResponse();
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.GU39Hcg.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) throws wndzh.MY3jR {
            int i10;
            p289jd.Bv3FS bv3FS;
            NetworkResponse networkResponse;
            if (MTPostPaymentPresenter.this.cSo0B()) {
                p289jd.Bv3FS bv3FS2 = p289jd.Bv3FS.SUCCESS;
                if (n1vNRFSd == null || (networkResponse = n1vNRFSd.networkResponse) == null) {
                    i10 = -1;
                } else {
                    i10 = networkResponse.statusCode;
                    n1vNRFSd.isRequestSent();
                }
                if (Je.GU39Hcg.n84TFkA9(i10)) {
                    MTPostPaymentPresenter.this.eszJ2B0a.kHUok5hr();
                    return;
                }
                boolean z10 = n1vNRFSd != null && n1vNRFSd.isRequestSent();
                MTPostPaymentPresenter.this.eszJ2B0a.oZuW0(String.valueOf(i10));
                if ((MTPostPaymentPresenter.this.jAM6dcNA.contains(String.valueOf(i10)) && z10) || MTPostPaymentPresenter.this.rJCQt16.contains(String.valueOf(i10))) {
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
                    aAnYcst.setSuccess(true);
                    aAnYcst.setCommonPayApi(true);
                    if (MTPostPaymentPresenter.this.uYRSwDm) {
                        aAnYcst.setMerchantStatus(VVpVRy.PENDING.getValue());
                    } else {
                        aAnYcst.setResponse("92");
                    }
                    if (MTPostPaymentPresenter.this.uYRSwDm) {
                        aAnYcst.setMessage(MTPostPaymentPresenter.this.eszJ2B0a.q621agW().getString(XR9Xco.mt_ptc_pending));
                    } else {
                        aAnYcst.setMessage(MTPostPaymentPresenter.this.eszJ2B0a.q621agW().getString(XR9Xco.mt_pps_offline_generic_message_pending));
                    }
                    if (MTPostPaymentPresenter.this.sMxPLer && VI3TfJlk.ivfTYNl()) {
                        MTPostPaymentPresenter.this.bsO5Vo.sMxPLer(aAnYcst.getResponse());
                        if (!MTPostPaymentPresenter.this.uYRSwDm && MTPostPaymentPresenter.this.pfHToxF(aAnYcst.getResponse())) {
                            p289jd.Bv3FS bv3FS3 = p289jd.Bv3FS.PENDING;
                            new CLlibHawkeyeEventBuilder().setCustomMessage("statusCode : " + i10 + " isRequestSent : " + z10).setScreenName("common-pay").setFlow("txn_error").setVerticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).pushHawkEyeEvent(MTPostPaymentPresenter.this.eszJ2B0a.q621agW());
                            if (!MTPostPaymentPresenter.this.rtsRj.booleanValue()) {
                                MTPostPaymentPresenter.this.k85yoboL(String.valueOf(i10), MTPostPaymentPresenter.this.eszJ2B0a.q621agW().getString(XR9Xco.mt_pps_offline_generic_message_failure), bv3FS3, MTPostPaymentPresenter.this.cNOKsX());
                            }
                            aAnYcst.getResponse();
                            return;
                        }
                    }
                    MTPostPaymentPresenter.this.eszJ2B0a.sxIF4R1(aAnYcst);
                    bv3FS = p289jd.Bv3FS.PENDING;
                    new CLlibHawkeyeEventBuilder().setCustomMessage("statusCode : " + i10 + " isRequestSent : " + z10).setScreenName("common-pay").setFlow("txn_error").setVerticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).pushHawkEyeEvent(MTPostPaymentPresenter.this.eszJ2B0a.q621agW());
                } else {
                    if (MTPostPaymentPresenter.this.sMxPLer && VI3TfJlk.ivfTYNl()) {
                        MTPostPaymentPresenter.this.bsO5Vo.eImdmIyv("debit_error");
                    }
                    p289jd.Bv3FS bv3FS4 = p289jd.Bv3FS.FAILURE;
                    if (MTPostPaymentPresenter.this.uYRSwDm) {
                        MTPostPaymentPresenter.this.eszJ2B0a.cSo0B(MTPostPaymentPresenter.this.ixFdeR(n1vNRFSd, i10));
                    } else {
                        MTPostPaymentPresenter.this.eszJ2B0a.cSo0B(MTPostPaymentPresenter.this.asrpyB(null, i10, true));
                    }
                    MTPostPaymentPresenter.this.eszJ2B0a.aNB31q(true, String.valueOf(i10), z10, null, null);
                    bv3FS = bv3FS4;
                }
                if (MTPostPaymentPresenter.this.rtsRj.booleanValue()) {
                    return;
                }
                MTPostPaymentPresenter.this.k85yoboL(String.valueOf(i10), MTPostPaymentPresenter.this.eszJ2B0a.q621agW().getString(XR9Xco.mt_pps_offline_generic_message_failure), bv3FS, MTPostPaymentPresenter.this.cNOKsX());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements p270ip.MY3jR.InterfaceC1457MY3jR {
        public N1vNRFSd() {
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MTPostPaymentPresenter.this.cSo0B()) {
                if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                    Objects.toString(sFMiYa);
                    MTPostPaymentPresenter.this.eszJ2B0a.tF6en9aP();
                    MTPostPaymentPresenter.this.eszJ2B0a.jAMNa31d(null, null);
                } else {
                    net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcstPv6OM = MTPostPaymentPresenter.this.pv6OM((net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa);
                    aAnYcstPv6OM.setCommonPayApi(false);
                    MTPostPaymentPresenter.this.eszJ2B0a.jAMNa31d(aAnYcstPv6OM, null);
                    MTPostPaymentPresenter.this.eszJ2B0a.tF6en9aP();
                }
            }
        }

        @Override // p270ip.MY3jR.InterfaceC1457MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (MTPostPaymentPresenter.this.cSo0B()) {
                MTPostPaymentPresenter.this.eszJ2B0a.oZuW0(n1vNRFSd.getmErrorCode());
                if (Gyx10a.uTIfLNK0.equalsIgnoreCase(n1vNRFSd.getmErrorCode())) {
                    MTPostPaymentPresenter.this.eszJ2B0a.cn2fu();
                } else {
                    MTPostPaymentPresenter.this.eszJ2B0a.jAMNa31d(null, n1vNRFSd);
                    MTPostPaymentPresenter.this.eszJ2B0a.tF6en9aP();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements He.MY3jR {
        public final /* synthetic */ String eszJ2B0a;

        public RFQ3AA8(String str) {
            this.eszJ2B0a = str;
        }

        @Override // He.MY3jR
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (MTPostPaymentPresenter.this.cSo0B()) {
                if (!(sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst)) {
                    Objects.toString(sFMiYa);
                    MTPostPaymentPresenter.this.eszJ2B0a.tF6en9aP();
                    MTPostPaymentPresenter.this.eszJ2B0a.jAMNa31d(null, null);
                    return;
                }
                net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa;
                aAnYcst.setCommonPayApi(false);
                UjGBKKw.uTIfLNK0(this.eszJ2B0a, MTPostPaymentPresenter.ax4dV(aAnYcst), Integer.valueOf(MTPostPaymentPresenter.this.jwHWK()));
                if (!VI3TfJlk.ivfTYNl()) {
                    MTPostPaymentPresenter.oZuW0(aAnYcst, this.eszJ2B0a, "CLASSIC_POLL");
                    MTPostPaymentPresenter.rD35B(aAnYcst, this.eszJ2B0a, "CLASSIC_POLL");
                    MTPostPaymentPresenter.this.eszJ2B0a.jAMNa31d(aAnYcst, null);
                } else if (!MTPostPaymentPresenter.this.bsO5Vo.gOqrBax(aAnYcst, MTPostPaymentPresenter.this.jwHWK())) {
                    Jf.Gyx10a.aXYSYCVY(this.eszJ2B0a, "Ignoring check_status response — orchestration will not update the UI.");
                } else if (MTPostPaymentPresenter.this.bsO5Vo.rtsRj() && !MTPostPaymentPresenter.this.bsO5Vo.rJCQt16()) {
                    MTPostPaymentPresenter.this.h50zL1N();
                }
                MTPostPaymentPresenter.this.eszJ2B0a.tF6en9aP();
            }
        }

        @Override // He.MY3jR
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (MTPostPaymentPresenter.this.cSo0B()) {
                MTPostPaymentPresenter.this.eszJ2B0a.oZuW0(n1vNRFSd.getmErrorCode());
                if ("UPI_POLLING_ERROR".equalsIgnoreCase(n1vNRFSd.getmErrorCode())) {
                    MTPostPaymentPresenter.this.zgyCN88q();
                } else if (VI3TfJlk.ivfTYNl()) {
                    MTPostPaymentPresenter.this.bsO5Vo.wtGiK9b(n1vNRFSd.getmErrorCode());
                } else {
                    MTPostPaymentPresenter.this.eszJ2B0a.jAMNa31d(null, n1vNRFSd);
                    MTPostPaymentPresenter.this.eszJ2B0a.tF6en9aP();
                }
            }
        }
    }

    public MTPostPaymentPresenter(Be.LNd998w lNd998w, p270ip.AAnYcst aAnYcst, He.LNd998w lNd998w2, p630uk.AAnYcst aAnYcst2, HicDZW hicDZW, p083ck.RFQ3AA8 rfq3aa8, Hf.RFQ3AA8 rfq3aa9, List list, List list2, Jf.AAnYcst aAnYcst3) {
        this.eszJ2B0a = lNd998w;
        this.dUI84 = lNd998w.getClass().getSimpleName();
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = lNd998w2;
        this.zDWsfFRp = aAnYcst2;
        this.osx7Pl0E = hicDZW;
        this.ivfTYNl = rfq3aa8;
        this.q1ORKN = rfq3aa9;
        this.rJCQt16 = list;
        this.jAM6dcNA = list2;
        this.bsO5Vo = aAnYcst3 == null ? VI3TfJlk.dUI84() : aAnYcst3;
        this.c1pvtY = new O5Z56VT6(this.bsO5Vo);
    }

    public static String ax4dV(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        CWlPQz9u.MY3jR details;
        if (aAnYcst == null || !(aAnYcst.getMobileAppData() instanceof CWlPQz9u) || (details = ((CWlPQz9u) aAnYcst.getMobileAppData()).getDetails()) == null) {
            return null;
        }
        if (details.getStatus() != null && !details.getStatus().trim().isEmpty()) {
            return details.getStatus();
        }
        if (details.getApiStatus() != null && !details.getApiStatus().trim().isEmpty()) {
            return details.getApiStatus();
        }
        return null;
    }

    public static /* synthetic */ Unit eszJ2B0a(String str, UpiPluginServiceActionResponse upiPluginServiceActionResponse, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        if (upiPluginServiceActionResponse != null || n1vNRFSd == null) {
            return null;
        }
        n1vNRFSd.getAlertMessage();
        return null;
    }

    public static /* synthetic */ void m7KrVcu(HashMap map, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
            jSONObject2.put("credType", jSONObject.keys().next());
            map.put(str, jSONObject2.toString());
        } catch (JSONException e10) {
            ZKBAd.ivfTYNl(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    public static void oZuW0(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, String str, String str2) {
        String str3;
        CWlPQz9u.MY3jR details;
        String status;
        if (aAnYcst == null || !(aAnYcst.getMobileAppData() instanceof CWlPQz9u) || (details = ((CWlPQz9u) aAnYcst.getMobileAppData()).getDetails()) == null || (status = details.getStatus()) == null) {
            str3 = "POLL_UPDATE";
        } else {
            String upperCase = status.trim().toUpperCase();
            if ("SUCCESS".equals(upperCase) || "FAILURE".equals(upperCase) || "DEEMED".equals(upperCase)) {
                str3 = "TERMINAL_FINAL";
            } else {
                str3 = "POLL_UPDATE";
            }
        }
        Jf.Gyx10a.eLbhX59K(str, str2, str3, ax4dV(aAnYcst), aAnYcst != null ? aAnYcst.getResponse() : null, null, true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    public static void rD35B(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, String str, String str2) {
        String str3;
        CWlPQz9u.MY3jR details;
        String status;
        if (aAnYcst == null || !(aAnYcst.getMobileAppData() instanceof CWlPQz9u) || (details = ((CWlPQz9u) aAnYcst.getMobileAppData()).getDetails()) == null || (status = details.getStatus()) == null) {
            str3 = "POLL_UPDATE";
        } else {
            String upperCase = status.trim().toUpperCase();
            if ("SUCCESS".equals(upperCase) || "FAILURE".equals(upperCase) || "DEEMED".equals(upperCase)) {
                str3 = "TERMINAL_FINAL";
            } else {
                str3 = "POLL_UPDATE";
            }
        }
        Jf.Gyx10a.dUI84(str, str2, str3, ax4dV(aAnYcst), aAnYcst != null ? aAnYcst.getResponse() : null, null, "onUpiTransactionStatusResponse");
    }

    public void aB0u11(IJRPaytmDataModel iJRPaytmDataModel) {
        List<String> subTitle;
        String strWtGiK9b;
        boolean z10 = iJRPaytmDataModel instanceof net.one97.paytm.pluginupi.common.model.AAnYcst;
        String string = this.eszJ2B0a.q621agW().getString(XR9Xco.mt_pps_offline_generic_message_failure);
        if (z10) {
            try {
                List<CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList = ((CWlPQz9u) ((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel).getMobileAppData()).getDetails().getBottomSheetList();
                String str = null;
                if (bottomSheetList == null || bottomSheetList.isEmpty()) {
                    subTitle = null;
                    strWtGiK9b = null;
                } else {
                    strWtGiK9b = Je.GU39Hcg.wtGiK9b(bottomSheetList.get(0).getMessage().getTitle());
                    subTitle = bottomSheetList.get(0).getMessage().getSubTitle();
                }
                if (subTitle != null && subTitle.size() > 0) {
                    Iterator<String> it2 = subTitle.iterator();
                    while (it2.hasNext()) {
                        String strWtGiK9b2 = Je.GU39Hcg.wtGiK9b(wavr5b6k.AAnYcst.eszJ2B0a(it2.next(), 0).toString());
                        if (str == null) {
                            str = strWtGiK9b2;
                        } else {
                            str = str + strWtGiK9b2;
                        }
                    }
                }
                if (((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel).getMessage() != null && !((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel).getMessage().isEmpty()) {
                    string = ((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel).getMessage();
                } else if (strWtGiK9b != null && !strWtGiK9b.isEmpty() && str != null && !str.isEmpty()) {
                    string = strWtGiK9b + str;
                } else if (strWtGiK9b != null && !strWtGiK9b.isEmpty() && str == null) {
                    string = strWtGiK9b;
                } else if (strWtGiK9b == null && str != null && !str.isEmpty()) {
                    string = str;
                }
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(this.eszJ2B0a.q621agW(), e10, "MTPostPaymentPresenter.getMessageFromCheckStatusAndFireUThEvent", "build_final_message_for_uth_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            }
            k85yoboL(((net.one97.paytm.pluginupi.common.model.AAnYcst) iJRPaytmDataModel).getResponse(), string, p289jd.Bv3FS.FAILURE, If.MY3jR.CHECK_STATUS);
        }
    }

    public boolean ajI4U(String str) {
        List listGGesuy64;
        return str != null && (listGGesuy64 = gGesuy64()) != null && listGGesuy64.size() > 0 && listGGesuy64.contains(str);
    }

    public net.one97.paytm.pluginupi.common.model.AAnYcst asrpyB(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, int i10, boolean z10) {
        if (aAnYcst == null) {
            aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
        }
        aAnYcst.setCommonPayApi(true);
        aAnYcst.setSuccess(false);
        if (TextUtils.isEmpty(aAnYcst.getResponse())) {
            try {
                aAnYcst.setResponse(String.valueOf(i10));
            } catch (Exception unused) {
            }
        }
        CWlPQz9u.MY3jR mY3jR = new CWlPQz9u.MY3jR();
        VVpVRy vVpVRy = VVpVRy.FAILURE;
        mY3jR.setmStatus(vVpVRy.getValue());
        mY3jR.setTxnId(aAnYcst.getUpiTranlogId());
        mY3jR.setmRrn(aAnYcst.getBankRRN());
        mY3jR.setSeqNo(aAnYcst.getSeqNo());
        mY3jR.setMid(aAnYcst.getMid());
        mY3jR.setOrderId(aAnYcst.getOrderId());
        String strMK94T = UpiUtilsKT.eszJ2B0a.mK94T(this.oZ7qYn.aXYSYCVY(), this.oZ7qYn.ivfTYNl());
        if (!TextUtils.isEmpty(strMK94T)) {
            mY3jR.setmAmount(strMK94T);
        }
        this.eszJ2B0a.n40GqHTQ(this.rjljd6i ? PYiNAdIe.eszJ2B0a.oEfxwFpP() : PYiNAdIe.eszJ2B0a.dzScc(), vVpVRy.getValue());
        mY3jR.setDisplayNewScreen(Boolean.TRUE);
        CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR = new CWlPQz9u.MY3jR.C1869MY3jR();
        JsonObject jsonObjectUYRSwDm = XbU7b.eszJ2B0a.uYRSwDm("pps_fallback_config");
        Objects.toString(jsonObjectUYRSwDm);
        Type type = new TypeToken<Gf.RFQ3AA8>() { // from class: net.one97.paytm.moneytransfer.postpayment.presenter.MTPostPaymentPresenter.8
        }.getType();
        Gf.RFQ3AA8 rfq3aa8 = (jsonObjectUYRSwDm == null || jsonObjectUYRSwDm.isEmpty()) ? (Gf.RFQ3AA8) new Gson().fromJson("{\"defaultConfig\":{\"title\":\"Payment Could Not be Completed\",\"subTitle\":\"Don't worry, no money was deducted. Please try again\",\"ctas\":[{\"label\":\"Try Again\",\"deeplink\":\"RETRY\",\"position\":\"PRIMARY\",\"type\":\"BUTTON_BLUE\"},{\"label\":\"Done\",\"deeplink\":\"DONE\",\"position\":\"TERTIARY\",\"type\":\"DEFAULT\"}]}}", type) : (Gf.RFQ3AA8) new Gson().fromJson(jsonObjectUYRSwDm.toString(), type);
        Objects.toString(rfq3aa8);
        Gf.AAnYcst aAnYcstPIeOLUO0 = pIeOLUO0(String.valueOf(i10), rfq3aa8);
        CWlPQz9u.MY3jR.W7Cnq5 w7Cnq5 = new CWlPQz9u.MY3jR.W7Cnq5();
        w7Cnq5.setTitle(aAnYcstPIeOLUO0.getTitle());
        w7Cnq5.setSubTitle(Collections.singletonList(aAnYcstPIeOLUO0.getSubTitle()));
        c1869MY3jR.setMessage(w7Cnq5);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < aAnYcstPIeOLUO0.getCtas().size(); i11++) {
            Gf.MY3jR mY3jR2 = aAnYcstPIeOLUO0.getCtas().get(i11);
            arrayList.add(new CTAModelPlugin(mY3jR2.getLabel(), mY3jR2.getType(), mY3jR2.getDeeplink(), mY3jR2.getLabel(), mY3jR2.getPosition(), null));
        }
        c1869MY3jR.setCtasList(arrayList);
        mY3jR.setBottomSheet(c1869MY3jR);
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        cWlPQz9u.setmDetails(mY3jR);
        aAnYcst.setMobileAppData(cWlPQz9u);
        return aAnYcst;
    }

    public void bJd1xA(UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin, boolean z10) {
        this.rjljd6i = z10;
        rxiMtKDl(upiPluginCommonPayRequestModelPlugin != null ? upiPluginCommonPayRequestModelPlugin.getMTxnId() : null);
        this.eszJ2B0a.mO2eijT();
        this.ivfTYNl.oZ7qYn(this.eImdmIyv, upiPluginCommonPayRequestModelPlugin);
    }

    public final If.MY3jR cNOKsX() {
        if (this.uTIfLNK0) {
            return If.MY3jR.COLLECT_AUTH;
        }
        return this.rjljd6i ? If.MY3jR.APP_PAY : If.MY3jR.COMMON_PAY;
    }

    public final boolean cSo0B() {
        return this.eszJ2B0a != null;
    }

    public void cn2fu(Jf.AAnYcst aAnYcst) {
        Jf.AAnYcst aAnYcst2 = this.bsO5Vo;
        if (aAnYcst == aAnYcst2) {
            return;
        }
        if (aAnYcst2.jAM6dcNA()) {
            this.bsO5Vo.mK94T("bridge_adopted");
        }
        this.bsO5Vo = aAnYcst;
        this.c1pvtY = new O5Z56VT6(aAnYcst);
    }

    @Override // p775zj.MY3jR
    public void destroy() {
        supclA("presenter_destroyed");
        this.bsO5Vo.hOK23P5(null);
        p270ip.AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a("MT_SDK");
        }
        this.aXYSYCVY.ivfTYNl();
        He.LNd998w lNd998w = this.eLbhX59K;
        if (lNd998w != null) {
            lNd998w.onDestroy();
        }
        this.eszJ2B0a = null;
    }

    public void e13FQ6(String str, String str2, String str3, String str4, String str5, String str6) {
        HashMap map = new HashMap();
        map.put(this.zPJpxWz, str3);
        map.put(this.qLLw0g, this.eLbhX59K.ivfTYNl());
        this.osx7Pl0E.dUI84(str2, str, str4, str5, str6, map);
    }

    public void eLbhX59K(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR) {
        if (cSo0B()) {
            this.eszJ2B0a.mpAwBV(c1889MY3jR);
        }
    }

    public final void elpzZmY(Bundle bundle, boolean z10) {
        String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (string == null || string.isEmpty()) {
            final HashMap map = (HashMap) bundle.getSerializable("credBlocks");
            map.forEach(new BiConsumer() { // from class: net.one97.paytm.moneytransfer.postpayment.presenter.MY3jR
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    MTPostPaymentPresenter.m7KrVcu(map, (String) obj, (String) obj2);
                }
            });
            Iterator it2 = map.keySet().iterator();
            String str = "";
            while (it2.hasNext()) {
                try {
                    JSONObject jSONObject = new JSONObject((String) map.get((String) it2.next()));
                    jSONObject.toString();
                    str = jSONObject.getJSONObject("data").getString("code") + "," + jSONObject.getJSONObject("data").getString("ki") + "," + jSONObject.getJSONObject("data").getString("encryptedBase64String");
                    jSONObject.getJSONObject("data").getString("encryptedBase64String");
                } catch (JSONException e10) {
                    ZKBAd.zDWsfFRp(e10);
                }
            }
            this.eszJ2B0a.wZvYQ(str, "");
        }
    }

    public void g6RGH0(WalletDataModel walletDataModel, Boolean bool) {
        this.uYRSwDm = true;
        this.mTWLV = bool.booleanValue();
        this.eszJ2B0a.mO2eijT();
        String orderId = walletDataModel.getOrderId();
        this.yxejkub = orderId;
        if (orderId == null) {
            this.yxejkub = walletDataModel.getRefId();
        }
        Qq2TyU2J.sMxPLer.eszJ2B0a(this.eszJ2B0a.q621agW()).aB0u11(this.eImdmIyv, walletDataModel);
    }

    public final List gGesuy64() {
        return Arrays.asList(UpiGTMLoader.pv6OM().egsKh().split(","));
    }

    public void h50zL1N() {
        He.LNd998w lNd998w;
        if (this.bsO5Vo.rJCQt16() || (lNd998w = this.eLbhX59K) == null) {
            return;
        }
        lNd998w.uTIfLNK0();
    }

    public void hFmLjv() {
        He.LNd998w lNd998w = this.eLbhX59K;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(new LNd998w());
        }
    }

    public void iQPti(UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        Be.LNd998w lNd998w = this.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.mO2eijT();
        }
        this.uTIfLNK0 = true;
        upiPluginCommonPayRequestModelPlugin.setApiTag("CollectAuth");
        upiPluginCommonPayRequestModelPlugin.setScreenName(this.dUI84);
        this.eLbhX59K.uYRSwDm(this.eImdmIyv, upiPluginCommonPayRequestModelPlugin);
        new Gson().toJson(upiPluginCommonPayRequestModelPlugin);
    }

    public final net.one97.paytm.pluginupi.common.model.AAnYcst ixFdeR(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, int i10) {
        String message;
        HashMap mapZDWsfFRp = MTPPSUtils.eszJ2B0a.zDWsfFRp();
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
        aAnYcst.setCommonPayApi(true);
        aAnYcst.setSuccess(false);
        if (i10 == -1) {
            aAnYcst.setResponse("-1");
        } else {
            aAnYcst.setResponse(n1vNRFSd.getmErrorCode());
        }
        CWlPQz9u.MY3jR mY3jR = new CWlPQz9u.MY3jR();
        VVpVRy vVpVRy = VVpVRy.FAILURE;
        mY3jR.setmStatus(vVpVRy.getValue());
        mY3jR.setmAmount(Lx1jI.gOqrBax(this.oZ7qYn.aXYSYCVY()));
        mY3jR.setMid(aAnYcst.getMid());
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        cWlPQz9u.setmDetails(mY3jR);
        aAnYcst.setMobileAppData(cWlPQz9u);
        if (!mapZDWsfFRp.containsKey(String.valueOf(i10)) || this.n84TFkA9) {
            aAnYcst.setMessage(n1vNRFSd.getAlertMessage());
            ArrayList arrayList = new ArrayList();
            arrayList.add(k1RnCK1W(aAnYcst.getResponse()));
            mY3jR.setCtasList(arrayList);
        } else {
            ErrorMessageConfigModel errorMessageConfigModel = (ErrorMessageConfigModel) mapZDWsfFRp.get(String.valueOf(i10));
            if (TextUtils.isEmpty(errorMessageConfigModel.getErrorMsg())) {
                aAnYcst.setMessage(n1vNRFSd.getAlertMessage());
            } else {
                aAnYcst.setMessage(errorMessageConfigModel.getErrorMsg());
            }
            ArrayList arrayList2 = new ArrayList();
            CTAModelPlugin cTAModelPlugin = new CTAModelPlugin();
            cTAModelPlugin.setType(PassbookAppUtils.CTA_PRIMARY);
            cTAModelPlugin.setPosition("PRIMARY_CENTER");
            cTAModelPlugin.setDeeplink(errorMessageConfigModel.getCtaAction());
            cTAModelPlugin.setLabel(errorMessageConfigModel.getCtaLabel());
            arrayList2.add(cTAModelPlugin);
            mY3jR.setCtasList(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        if (this.uYRSwDm) {
            if (this.yxejkub.isEmpty()) {
                mY3jR.setOrderId(aAnYcst.getOrderId());
            } else {
                mY3jR.setOrderId(this.yxejkub);
                aAnYcst.setOrderId(this.yxejkub);
            }
            message = this.eszJ2B0a.q621agW().getString(XR9Xco.mt_ptc_failure);
        } else {
            message = aAnYcst.getMessage();
        }
        arrayList3.add(new RNKsLmd(SDKConstants.HYBRID_LEVEL_PRIMARY, message));
        mY3jR.setMessageList(arrayList3);
        if (!this.uYRSwDm) {
            if (this.rjljd6i) {
                this.eszJ2B0a.n40GqHTQ(PYiNAdIe.eszJ2B0a.oEfxwFpP(), vVpVRy.getValue());
                return aAnYcst;
            }
            this.eszJ2B0a.n40GqHTQ(PYiNAdIe.eszJ2B0a.dzScc(), vVpVRy.getValue());
        }
        return aAnYcst;
    }

    public void jQ1un5PA(String str, Context context, String str2) {
        QChIE25g.zDWsfFRp().ivfTYNl().sMxPLer(context, str, this.dUI84, str2);
    }

    public int jwHWK() {
        He.LNd998w lNd998w = this.eLbhX59K;
        if (lNd998w != null) {
            return lNd998w.jAM6dcNA();
        }
        return 0;
    }

    public final CTAModelPlugin k1RnCK1W(String str) {
        CTAModelPlugin cTAModelPlugin = new CTAModelPlugin();
        cTAModelPlugin.setType(PassbookAppUtils.CTA_PRIMARY);
        cTAModelPlugin.setPosition("PRIMARY_CENTER");
        Context applicationContext = SvaBAkIt.dUI84().getApplicationContext();
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str) {
                case "INT-RA":
                case "INT-1466":
                    cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.mt_pay_from_another_account_txt));
                    cTAModelPlugin.setDeeplink(BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION);
                    break;
                case "U30-51":
                case "U30-Z9":
                case "Z9":
                    cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.money_transfer_check_acc_bal));
                    cTAModelPlugin.setDeeplink("CHECK_BALANCE");
                    break;
                case "AM":
                    cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.upi_set_mpin));
                    cTAModelPlugin.setDeeplink(BankPPSCTAAction.SET_MPIN_CTA_ACTION);
                    break;
                case "Z6":
                    cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.money_transfer_dont_know_your_upi_pin));
                    cTAModelPlugin.setDeeplink(BankPPSCTAAction.RESET_MPIN_CTA_ACTION);
                    break;
                case "ZM":
                    cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.money_transfer_re_enter_upi_pin));
                    cTAModelPlugin.setDeeplink(BankPPSCTAAction.REENTER_PIN_CTA_ACTION);
                    break;
                case "702":
                    cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.retry));
                    cTAModelPlugin.setDeeplink("RETRY_COMMON_PAY_API");
                    break;
                case "U16":
                case "INT-1204":
                case "INT-1460":
                case "INT-1461":
                    if (str.equals("INT-1460")) {
                        cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.mt_pay_from_another_account_txt));
                        cTAModelPlugin.setDeeplink(BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION);
                        break;
                    } else {
                        if (!str.equals("INT-1461")) {
                            cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.money_transfer_add_bank_account));
                            cTAModelPlugin.setDeeplink(BankPPSCTAAction.ADD_ACCOUNT_CTA_ACTION);
                        } else {
                            cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.mt_try_with_lower_amt_txt));
                            cTAModelPlugin.setDeeplink(BankPPSCTAAction.RETRY_CTA_ACTION);
                        }
                        break;
                    }
                    break;
                case "6000":
                case "6001":
                    cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.retry));
                    cTAModelPlugin.setDeeplink(BankPPSCTAAction.RETRY_CTA_ACTION);
                    break;
                case "INT-1452":
                case "INT-1508":
                case "INT-1509":
                    cTAModelPlugin.setLabel(applicationContext.getString(XR9Xco.mt_try_again));
                    cTAModelPlugin.setDeeplink(BankPPSCTAAction.RETRY_CTA_ACTION);
                    break;
            }
        }
        return cTAModelPlugin;
    }

    public void k85yoboL(String str, String str2, p289jd.Bv3FS bv3FS, If.MY3jR mY3jR) {
        Objects.toString(this.q1ORKN);
        Objects.toString(this.eszJ2B0a.q621agW());
        if (this.q1ORKN == null || this.eszJ2B0a.q621agW() == null) {
            return;
        }
        If.XbU7b.eszJ2B0a.rJCQt16(this.eszJ2B0a.q621agW(), str, str2, bv3FS, this.q1ORKN, this.eszJ2B0a.getUiTimestamp(), mY3jR);
    }

    public void nCkWf(UpiPluginUPILiteDataModel upiPluginUPILiteDataModel, boolean z10) {
        this.rjljd6i = z10;
        this.eszJ2B0a.mO2eijT();
        this.ivfTYNl.dUI84(this.mK94T, upiPluginUPILiteDataModel);
    }

    public Jf.AAnYcst nZaGFW() {
        return this.bsO5Vo;
    }

    public boolean o2Yc6s8() {
        return this.eLbhX59K.bsO5Vo();
    }

    public String oG3PNj() {
        return this.aXYSYCVY.dUI84();
    }

    public void pGHyP(String str, final String str2, String str3, boolean z10, boolean z11, boolean z12) {
        List listEeLOeo0r;
        if (TextUtils.isEmpty(str) || !z10 || z11 || z12 || (listEeLOeo0r = UhFXwfhx.kTQyJgB().eeLOeo0r()) == null || !listEeLOeo0r.contains(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || !cSo0B()) {
            return;
        }
        new Ik.XbU7b().qLLw0g(this.eszJ2B0a.q621agW(), false, false, str2, str3, "Transaction failed with error code: " + str, this.dUI84, Oj.MY3jR.SYSTEM_TXN_ERROR, new Function2() { // from class: net.one97.paytm.moneytransfer.postpayment.presenter.AAnYcst
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MTPostPaymentPresenter.eszJ2B0a(str2, (UpiPluginServiceActionResponse) obj, (N1vNRFSd) obj2);
            }
        });
    }

    public Gf.AAnYcst pIeOLUO0(String str, Gf.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.getErrorGroups() != null) {
            for (Map.Entry<String, List<String>> entry : rfq3aa8.getErrorGroups().entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (value != null && value.contains(str)) {
                    return (rfq3aa8.getSharedConfigs() == null || !rfq3aa8.getSharedConfigs().containsKey(key)) ? rfq3aa8.getDefaultConfig() : rfq3aa8.getSharedConfigs().get(key);
                }
            }
        }
        return rfq3aa8.getDefaultConfig();
    }

    public final boolean pfHToxF(String str) {
        if (str == null) {
            return false;
        }
        return str.equalsIgnoreCase("92") || str.equalsIgnoreCase("91") || str.equalsIgnoreCase("RB");
    }

    public void pjLCAo(Bv3FS bv3FS) {
        this.oZ7qYn = bv3FS;
    }

    public net.one97.paytm.pluginupi.common.model.AAnYcst pv6OM(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst) {
        CWlPQz9u.MY3jR mY3jR = new CWlPQz9u.MY3jR();
        mY3jR.setmStatus(aAnYcst.getMerchantStatus());
        mY3jR.setTxnId(aAnYcst.getSeqNo());
        mY3jR.setSeqNo(aAnYcst.getSeqNo());
        mY3jR.setMid(aAnYcst.getMid());
        if (aAnYcst.getOrderId() == null || aAnYcst.getOrderId().isEmpty()) {
            mY3jR.setOrderId(this.yxejkub);
        } else {
            mY3jR.setOrderId(aAnYcst.getOrderId());
        }
        String strMK94T = UpiUtilsKT.eszJ2B0a.mK94T(this.oZ7qYn.aXYSYCVY(), this.oZ7qYn.ivfTYNl());
        if (strMK94T != null && !TextUtils.isEmpty(strMK94T.trim())) {
            mY3jR.setmAmount(strMK94T);
        }
        if (aAnYcst.getMerchantStatus().equalsIgnoreCase(VVpVRy.SUCCESS.name())) {
            mY3jR.setHeader(this.eszJ2B0a.q621agW().getString(XR9Xco.mt_post_txn_primary_status_success));
            mY3jR.setCtasList(Ef.XbU7b.eLbhX59K(this.eszJ2B0a.q621agW(), aAnYcst.getMerchantStatus(), this.eszJ2B0a.getIsDQR()));
            mY3jR.setTimeline(Ef.XbU7b.zPJpxWz(this.eszJ2B0a.q621agW(), this.eszJ2B0a.uGNMI(), this.mTWLV));
        } else if (aAnYcst.getMerchantStatus().equalsIgnoreCase(VVpVRy.FAILURE.name())) {
            aAnYcst.setMessage(this.eszJ2B0a.q621agW().getString(XR9Xco.mt_ptc_failure));
            mY3jR.setHeader(this.eszJ2B0a.q621agW().getString(XR9Xco.mt_post_txn_primary_status_failed));
        } else {
            aAnYcst.setMessage(this.eszJ2B0a.q621agW().getString(XR9Xco.mt_ptc_pending));
            mY3jR.setHeader(this.eszJ2B0a.q621agW().getString(XR9Xco.mt_post_txn_primary_status_pending));
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RNKsLmd(SDKConstants.HYBRID_LEVEL_PRIMARY, aAnYcst.getMessage()));
        mY3jR.setMessageList(arrayList);
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        cWlPQz9u.setmDetails(mY3jR);
        aAnYcst.setMobileAppData(cWlPQz9u);
        return aAnYcst;
    }

    public void pwNLHN6(String str) {
        supclA(str);
    }

    public void qCP0O(String str, boolean z10) {
        this.rjljd6i = z10;
        this.rtsRj = Boolean.TRUE;
        this.eszJ2B0a.mO2eijT();
        this.ivfTYNl.zDWsfFRp(this.eImdmIyv, str);
    }

    public void r5PETn(String str, Boolean bool, Boolean bool2, int i10, Boolean bool3, String str2) {
        if (this.eLbhX59K != null) {
            if (VI3TfJlk.ivfTYNl() && !this.bsO5Vo.yiLiUsMh()) {
                p771zf.N1vNRFSd n1vNRFSdCeTXybVl = this.bsO5Vo.ceTXybVl();
                U080F.zPJpxWz("presenter_poll_deferred", true, n1vNRFSdCeTXybVl.uYRSwDm() ? "skip_poll_terminal_locked" : "skip_poll_awaiting_readiness", str);
                if (n1vNRFSdCeTXybVl.uYRSwDm()) {
                    Jf.Gyx10a.aXYSYCVY(str, "Skipping check_status — payment already reached a final state.");
                    return;
                } else {
                    Jf.Gyx10a.eszJ2B0a("Waiting for debit or live update before first status check.");
                    return;
                }
            }
            if (!VI3TfJlk.ivfTYNl()) {
                U080F.zPJpxWz("presenter_poll_start", false, "legacy_check_status_polling", str);
                UjGBKKw.rJCQt16(str);
            }
            int iOZ7qYn = VI3TfJlk.oZ7qYn(i10, this.bsO5Vo.jAM6dcNA());
            if (iOZ7qYn > 0) {
                Jf.Gyx10a.aXYSYCVY(str, "First check_status delayed by GTM mt_sse_first_poll_delay_sec (" + (iOZ7qYn / 1000) + "s).");
            }
            this.eLbhX59K.n84TFkA9();
            String strLOS5q = UpiGTMLoader.pv6OM().lOS5q(this.eszJ2B0a.q621agW());
            boolean zGmzPK = UpiGTMLoader.pv6OM().gmzPK();
            boolean zPdXyh7Bq = UpiGTMLoader.pv6OM().pdXyh7Bq();
            boolean z10 = this.oyaOvpOs;
            String str3 = z10 ? "UPI_CIRCLE" : null;
            String str4 = this.dUI84;
            if (str4 == null) {
                str4 = "";
            }
            this.eLbhX59K.zPJpxWz(new RFQ3AA8(str), new CheckStatusRequestModel(str3, str, z10, str2, "MT_SDK", str4, false, this.rtsRj.booleanValue(), bool != null && bool.booleanValue(), bool2 != null && bool2.booleanValue(), bool3 != null && bool3.booleanValue(), zGmzPK, zPdXyh7Bq, strLOS5q, iOZ7qYn, this.rjljd6i, "CHECK_STATUS"));
        }
    }

    public void rCZ0V(UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        rxiMtKDl(upiPluginCommonPayRequestModelPlugin != null ? upiPluginCommonPayRequestModelPlugin.getMTxnId() : null);
        this.eszJ2B0a.mO2eijT();
        upiPluginCommonPayRequestModelPlugin.setApiTag(SDKConstants.GA_LABEL_COMMON_PAY_FLOW);
        upiPluginCommonPayRequestModelPlugin.setScreenName(this.dUI84);
        this.eLbhX59K.q1ORKN(this.eImdmIyv, upiPluginCommonPayRequestModelPlugin);
    }

    public net.one97.paytm.pluginupi.common.model.AAnYcst rE2D9ww() {
        return this.aXYSYCVY.oZ7qYn();
    }

    public final void rxiMtKDl(String str) {
        UjGBKKw.uYRSwDm(str);
        if (this.sMxPLer && VI3TfJlk.ivfTYNl() && this.bsO5Vo.jAM6dcNA()) {
            this.bsO5Vo.c1pvtY();
            He.LNd998w lNd998w = this.eLbhX59K;
            if (lNd998w != null) {
                lNd998w.n84TFkA9();
                this.eLbhX59K.uTIfLNK0();
            }
        }
    }

    public net.one97.paytm.pluginupi.common.model.AAnYcst sgCXktTD(net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst, VVpVRy vVpVRy) {
        CWlPQz9u.MY3jR mY3jR = new CWlPQz9u.MY3jR();
        mY3jR.setmStatus(vVpVRy.getValue());
        mY3jR.setTxnId(aAnYcst.getUpiTranlogId());
        mY3jR.setmRrn(aAnYcst.getBankRRN());
        mY3jR.setSeqNo(aAnYcst.getSeqNo());
        mY3jR.setMid(aAnYcst.getMid());
        mY3jR.setOrderId(aAnYcst.getOrderId());
        String strMK94T = UpiUtilsKT.eszJ2B0a.mK94T(this.oZ7qYn.aXYSYCVY(), this.oZ7qYn.ivfTYNl());
        if (strMK94T != null && !TextUtils.isEmpty(strMK94T.trim())) {
            mY3jR.setmAmount(strMK94T);
        }
        ArrayList arrayList = new ArrayList();
        String message = aAnYcst.getMessage();
        if (this.uYRSwDm) {
            if (vVpVRy == VVpVRy.PENDING) {
                message = this.eszJ2B0a.q621agW().getString(XR9Xco.mt_ptc_pending);
            } else if (vVpVRy == VVpVRy.FAILURE) {
                message = this.eszJ2B0a.q621agW().getString(XR9Xco.mt_ptc_failure);
            }
        }
        arrayList.add(new RNKsLmd(SDKConstants.HYBRID_LEVEL_PRIMARY, message));
        mY3jR.setMessageList(arrayList);
        if (aAnYcst.isCommonPayApi() && !this.rjljd6i) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(k1RnCK1W(aAnYcst.getResponse()));
            mY3jR.setCtasList(arrayList2);
        }
        if (vVpVRy == VVpVRy.PENDING) {
            mY3jR.setHeader(this.eszJ2B0a.q621agW().getString(net.one97.paytm.upi.Gyx10a.mt_post_txn_primary_status_pending));
            try {
                ErrorMessageConfigModel errorMessageConfigModel = (ErrorMessageConfigModel) new Gson().fromJson(UhFXwfhx.kTQyJgB().mMP995(), ErrorMessageConfigModel.class);
                if (!this.n84TFkA9 && errorMessageConfigModel != null && errorMessageConfigModel.getCtaAction() != null && !TextUtils.isEmpty(errorMessageConfigModel.getCtaLabel())) {
                    ArrayList arrayList3 = new ArrayList();
                    CTAModelPlugin cTAModelPlugin = new CTAModelPlugin();
                    cTAModelPlugin.setType(PassbookAppUtils.CTA_PRIMARY);
                    cTAModelPlugin.setPosition("PRIMARY_CENTER");
                    cTAModelPlugin.setDeeplink(errorMessageConfigModel.getCtaAction());
                    cTAModelPlugin.setLabel(errorMessageConfigModel.getCtaLabel());
                    arrayList3.add(cTAModelPlugin);
                    mY3jR.setCtasList(arrayList3);
                }
            } catch (Exception e10) {
                jQ1un5PA(e10.getMessage(), this.eszJ2B0a.q621agW(), "PostTxn");
            }
        }
        if (this.uYRSwDm) {
            if (this.yxejkub.isEmpty()) {
                mY3jR.setOrderId(aAnYcst.getOrderId());
            } else {
                mY3jR.setOrderId(this.yxejkub);
                aAnYcst.setOrderId(this.yxejkub);
            }
        }
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        cWlPQz9u.setmDetails(mY3jR);
        aAnYcst.setMobileAppData(cWlPQz9u);
        return aAnYcst;
    }

    public void supclA(String str) {
        if (VI3TfJlk.ivfTYNl() && this.sMxPLer) {
            p771zf.N1vNRFSd n1vNRFSdCeTXybVl = this.bsO5Vo.ceTXybVl();
            if (!n1vNRFSdCeTXybVl.osx7Pl0E() || n1vNRFSdCeTXybVl.ivfTYNl()) {
                return;
            }
            this.bsO5Vo.mK94T(str);
        }
    }

    public boolean sxIF4R1(String str) {
        if (!VI3TfJlk.ivfTYNl()) {
            U080F.rjljd6i("presenter_sse_summary", false, "skip_sse_summary_orchestration");
            return false;
        }
        if (str == null || str.isEmpty()) {
            U080F.q1ORKN(this.bsO5Vo.zPJpxWz(), "sse_summary_empty", Collections.EMPTY_MAP);
            Jf.Gyx10a.eszJ2B0a("SSE summary was empty — nothing to show.");
            return false;
        }
        UjGBKKw.c1pvtY(this.bsO5Vo.zPJpxWz(), Jf.RNKsLmd.eszJ2B0a(str, this.bsO5Vo.zPJpxWz()));
        boolean zELbhX59K = this.c1pvtY.eLbhX59K(str);
        Jf.Gyx10a.eszJ2B0a(zELbhX59K ? "SSE summary accepted by orchestration — see PPS_RENDER for UI apply." : "SSE summary held by orchestration — not painting PPS yet.");
        return zELbhX59K;
    }

    public void tV9jQB5() {
        if (!VI3TfJlk.ivfTYNl()) {
            U080F.rjljd6i("presenter_sse_received", false, "skip_bridge_onSseReceived");
        } else {
            Jf.Gyx10a.eszJ2B0a("SSE connection is ready — server can push payment updates.");
            this.bsO5Vo.z3luKc();
        }
    }

    public void u4hrVG5i(WalletDataModel walletDataModel) {
        Qq2TyU2J.MY3jR mY3jR = Qq2TyU2J.sMxPLer;
        mY3jR.eszJ2B0a(this.eszJ2B0a.q621agW()).pCNha();
        mY3jR.eszJ2B0a(this.eszJ2B0a.q621agW()).k1RnCK1W(new N1vNRFSd(), walletDataModel, "merchant_status", "post_txn", false);
    }

    public void wzitIAJ8(String str) {
        try {
            Hf.RFQ3AA8 rfq3aa8 = this.q1ORKN;
            if (rfq3aa8 != null) {
                rfq3aa8.updateTxnId(str);
            }
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.AAnYcst.aXYSYCVY(this.eszJ2B0a.q621agW(), e10, "MTPostPaymentPresenter.updateTxnId", "update_offline_event_txn_id_failed", net.one97.paytm.pluginupi.common.utils.AAnYcst.MY3jR.CRITICAL);
            e10.getMessage();
        }
    }

    public boolean xAepMXB(String str) {
        if (!VI3TfJlk.ivfTYNl()) {
            U080F.rjljd6i("presenter_sse_full", false, "skip_sse_full_orchestration");
            return false;
        }
        if (str == null || str.isEmpty()) {
            U080F.q1ORKN(this.bsO5Vo.zPJpxWz(), "sse_full_empty", Collections.EMPTY_MAP);
            Jf.Gyx10a.eszJ2B0a("SSE full-screen update was empty — nothing to show.");
            return false;
        }
        UjGBKKw.jAM6dcNA(this.bsO5Vo.zPJpxWz());
        boolean zAXYSYCVY = this.c1pvtY.aXYSYCVY(str);
        Jf.Gyx10a.eszJ2B0a(zAXYSYCVY ? "SSE full payload accepted by orchestration — see PPS_RENDER for UI apply." : "SSE full held by orchestration — not painting PPS (terminal locked, duplicate, or stale).");
        if (this.bsO5Vo.rtsRj() && !this.bsO5Vo.rJCQt16()) {
            h50zL1N();
        }
        return zAXYSYCVY;
    }

    public void yRhi0ouT(UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        this.oyaOvpOs = true;
        this.eszJ2B0a.mO2eijT();
        upiPluginCommonPayRequestModelPlugin.setApiTag("CircleExecution");
        upiPluginCommonPayRequestModelPlugin.setScreenName(this.dUI84);
        this.eLbhX59K.dUI84(this.eImdmIyv, upiPluginCommonPayRequestModelPlugin);
    }

    public final net.one97.paytm.pluginupi.common.model.AAnYcst yeAakhkZ(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String string;
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.common.model.AAnYcst();
        aAnYcst.setCommonPayApi(true);
        aAnYcst.setSuccess(false);
        aAnYcst.setResponse(n1vNRFSd.getmErrorCode());
        Context contextQ621agW = this.eszJ2B0a.q621agW();
        int i10 = XR9Xco.pending_error_client_message;
        aAnYcst.setMessage(contextQ621agW.getString(i10));
        CWlPQz9u.MY3jR mY3jR = new CWlPQz9u.MY3jR();
        mY3jR.setmStatus(VVpVRy.PENDING.getValue());
        mY3jR.setHeader(this.eszJ2B0a.q621agW().getString(net.one97.paytm.upi.Gyx10a.mt_post_txn_primary_status_pending));
        mY3jR.setMid(aAnYcst.getMid());
        mY3jR.setmAmount(Lx1jI.gOqrBax(this.oZ7qYn.aXYSYCVY()));
        ArrayList arrayList = new ArrayList();
        if (this.uYRSwDm) {
            if (this.yxejkub.isEmpty()) {
                mY3jR.setOrderId(aAnYcst.getOrderId());
            } else {
                mY3jR.setOrderId(this.yxejkub);
                aAnYcst.setOrderId(this.yxejkub);
            }
            string = this.eszJ2B0a.q621agW().getString(XR9Xco.mt_ptc_pending);
        } else {
            string = this.eszJ2B0a.q621agW().getString(i10);
        }
        aAnYcst.setMessage(string);
        arrayList.add(new RNKsLmd(SDKConstants.HYBRID_LEVEL_PRIMARY, string));
        mY3jR.setMessageList(arrayList);
        try {
            ErrorMessageConfigModel errorMessageConfigModel = (ErrorMessageConfigModel) new Gson().fromJson(UhFXwfhx.kTQyJgB().mMP995(), ErrorMessageConfigModel.class);
            if (!this.n84TFkA9 && errorMessageConfigModel != null && errorMessageConfigModel.getCtaAction() != null && !TextUtils.isEmpty(errorMessageConfigModel.getCtaLabel())) {
                ArrayList arrayList2 = new ArrayList();
                CTAModelPlugin cTAModelPlugin = new CTAModelPlugin();
                cTAModelPlugin.setType(PassbookAppUtils.CTA_PRIMARY);
                cTAModelPlugin.setPosition("PRIMARY_CENTER");
                cTAModelPlugin.setDeeplink(errorMessageConfigModel.getCtaAction());
                cTAModelPlugin.setLabel(errorMessageConfigModel.getCtaLabel());
                arrayList2.add(cTAModelPlugin);
                mY3jR.setCtasList(arrayList2);
            }
        } catch (Exception e10) {
            jQ1un5PA(e10.getMessage(), this.eszJ2B0a.q621agW(), "PostTxn");
        }
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        cWlPQz9u.setmDetails(mY3jR);
        aAnYcst.setMobileAppData(cWlPQz9u);
        if (!this.uYRSwDm) {
            if (this.rjljd6i) {
                this.eszJ2B0a.n40GqHTQ(PYiNAdIe.eszJ2B0a.oEfxwFpP(), VVpVRy.PENDING.getValue());
            } else {
                this.eszJ2B0a.n40GqHTQ(PYiNAdIe.eszJ2B0a.dzScc(), VVpVRy.PENDING.getValue());
            }
        }
        return aAnYcst;
    }

    public final void zgyCN88q() {
        if (VI3TfJlk.ivfTYNl()) {
            this.bsO5Vo.jdF33N();
        } else {
            this.eszJ2B0a.cn2fu();
        }
    }
}
