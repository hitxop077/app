package com.paytmbank.walletnew;

import android.app.Application;
import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.gson.Gson;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRAction;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryAction;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRUrlParams;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class A0 extends AndroidViewModel {
    public androidx.lifecycle.AfGFIA aunfN;
    public U080F bBHqyf;
    public SubscriptionStatusModel c7YX1WU9;
    public androidx.lifecycle.AfGFIA cOkM2;
    public androidx.lifecycle.AfGFIA ca3iT;
    public final String dNE3s;
    public final androidx.lifecycle.AfGFIA egwiL;
    public long fdmP9GD;
    public int gmzPK;
    public androidx.lifecycle.AfGFIA gzG2nSGx;
    public final androidx.lifecycle.AfGFIA hPPIn;
    public androidx.databinding.JQAVH i2VlO;
    public androidx.lifecycle.AfGFIA jac3rpKK;
    public androidx.lifecycle.AfGFIA kEFka3;
    public androidx.lifecycle.AfGFIA lw3QOa;
    public PBOrderSummary lxTJQA;
    public androidx.lifecycle.AfGFIA nhkrxQ;
    public String njNibPNp;
    public String pz7TsV;
    public androidx.lifecycle.AfGFIA qLTwSRg;
    public boolean rNBr2J6;
    public androidx.lifecycle.AfGFIA sRtu3PUY;
    public final androidx.lifecycle.AfGFIA tEbMphw;
    public String tsE7SX;
    public androidx.databinding.JQAVH unpHX;
    public boolean vo5p9AUA;
    public int vskcqLTQ;
    public String vzUOf;
    public long xINpNt2d;
    public final androidx.lifecycle.AfGFIA xnFvJEz;
    public androidx.lifecycle.AfGFIA ytgMq;
    public int zYD7SXW6;
    public Q1tGL zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public AAnYcst() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            A0.this.mbqfW().postValue(new Pair(pBNetworkDataModel, pBNetworkCustomError));
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            androidx.lifecycle.AfGFIA afGFIA = A0.this.hPPIn;
            if (afGFIA != null) {
                afGFIA.setValue(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PBNetworkCommonApiListener {
        public LNd998w() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            A0.this.nTsRtF9().postValue(new Pair(pBNetworkDataModel, pBNetworkCustomError));
            A0.this.bbHLTg0(Q1tGL.SUCCESS_INITIAL);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            CJRAction cJRAction;
            CJRAction cJRAction2;
            PBOrderSummary pBOrderSummary = new PBOrderSummary();
            if (pBNetworkDataModel instanceof PBOrderSummary) {
                pBOrderSummary = (PBOrderSummary) pBNetworkDataModel;
            }
            if (pBOrderSummary.getOrderAction() != null) {
                ArrayList<CJRAction> orderAction = pBOrderSummary.getOrderAction();
                CJRUrlParams urlParams = null;
                if (((orderAction == null || (cJRAction2 = orderAction.get(0)) == null) ? null : cJRAction2.getUrlParams()) != null) {
                    MY3jR mY3jR = A0.this.new MY3jR();
                    ArrayList<CJRAction> orderAction2 = pBOrderSummary.getOrderAction();
                    if (orderAction2 != null && (cJRAction = orderAction2.get(0)) != null) {
                        urlParams = cJRAction.getUrlParams();
                    }
                    Intrinsics.checkNotNull(urlParams);
                    mY3jR.execute(urlParams.getUrl(), p497q7.SFMiYa.ORDER_SUMMARY_TYPE_INVOICE);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends AsyncTask {
        public String aXYSYCVY;
        public String eszJ2B0a;

        public MY3jR() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            A0.this.bbHLTg0(Q1tGL.SUCCESS_INITIAL);
            if (str != null) {
                try {
                    if (StringsKt.equals(str, "application/pdf", true)) {
                        androidx.lifecycle.AfGFIA afGFIARJZoEBN = A0.this.rJZoEBN();
                        String str2 = this.aXYSYCVY;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadUrl");
                            str2 = null;
                        }
                        afGFIARJZoEBN.setValue(str2);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... params) {
            Intrinsics.checkNotNullParameter(params, "params");
            try {
                String str = params[1];
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                this.eszJ2B0a = str;
                String str3 = params[0];
                if (str3 != null) {
                    str2 = str3;
                }
                this.aXYSYCVY = str2;
                String str4 = this.aXYSYCVY;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadUrl");
                    str4 = null;
                }
                return ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str4).openConnection())).getContentType();
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PBNetworkCommonApiListener {
        public final /* synthetic */ boolean vo5p9AUA;

        public N1vNRFSd(boolean z10) {
            this.vo5p9AUA = z10;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            A0.this.nTsRtF9().postValue(new Pair(pBNetworkDataModel, pBNetworkCustomError));
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            ArrayList<CJROrderedCart> orderedCartList;
            CJROrderedCart cJROrderedCart;
            CJRFullFillmentObject fullFillmentOject;
            ArrayList<CJROrderedCart> orderedCartList2;
            CJROrderedCart cJROrderedCart2;
            if (pBNetworkDataModel instanceof PBOrderSummary) {
                A0 a10 = A0.this;
                a10.pYrsb((PBOrderSummary) pBNetworkDataModel, this.vo5p9AUA, a10.getApplication());
            }
            if (A0.this.gUh8W() != null) {
                PBOrderSummary pBOrderSummaryGUh8W = A0.this.gUh8W();
                Double dValueOf = null;
                if ((pBOrderSummaryGUh8W != null ? pBOrderSummaryGUh8W.getOrderedCartList() : null) != null) {
                    PBOrderSummary pBOrderSummaryGUh8W2 = A0.this.gUh8W();
                    if (((pBOrderSummaryGUh8W2 == null || (orderedCartList2 = pBOrderSummaryGUh8W2.getOrderedCartList()) == null || (cJROrderedCart2 = orderedCartList2.get(0)) == null) ? null : cJROrderedCart2.getFullFillmentOject()) != null) {
                        PBOrderSummary pBOrderSummaryGUh8W3 = A0.this.gUh8W();
                        if (pBOrderSummaryGUh8W3 != null && (orderedCartList = pBOrderSummaryGUh8W3.getOrderedCartList()) != null && (cJROrderedCart = orderedCartList.get(0)) != null && (fullFillmentOject = cJROrderedCart.getFullFillmentOject()) != null) {
                            dValueOf = Double.valueOf(fullFillmentOject.getBalance());
                        }
                        if (dValueOf != null) {
                            CJRWalletUtility.INSTANCE.setPrefMainWalletBalance(A0.this.getApplication(), dValueOf.doubleValue());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements PBNetworkCommonApiListener {
        public XbU7b() {
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            A0.this.nTsRtF9().postValue(new Pair(pBNetworkDataModel, pBNetworkCustomError));
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            if (pBNetworkDataModel instanceof SubscriptionStatusModel) {
                SubscriptionStatusModel subscriptionStatusModel = (SubscriptionStatusModel) pBNetworkDataModel;
                if (subscriptionStatusModel.getResponseBody() == null) {
                    A0.this.nTsRtF9().postValue(new Pair(pBNetworkDataModel, new PBNetworkCustomError(subscriptionStatusModel.getStatusMessage())));
                    return;
                }
                A0.this.lRish(subscriptionStatusModel);
                A0 a10 = A0.this;
                a10.p5ixf7A(a10.mnnFu());
                androidx.lifecycle.AfGFIA afGFIA = A0.this.egwiL;
                SubscriptionResponseBody responseBody = subscriptionStatusModel.getResponseBody();
                Intrinsics.checkNotNull(responseBody);
                afGFIA.setValue(responseBody);
                A0 a11 = A0.this;
                a11.wsnPLH(a11.getApplication());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A0(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.dNE3s = A0.class.getSimpleName();
        this.i2VlO = new androidx.databinding.JQAVH();
        this.ca3iT = new androidx.lifecycle.AfGFIA();
        this.xnFvJEz = new androidx.lifecycle.AfGFIA();
        this.cOkM2 = new androidx.lifecycle.AfGFIA();
        this.sRtu3PUY = new androidx.lifecycle.AfGFIA();
        this.ytgMq = new androidx.lifecycle.AfGFIA();
        this.lw3QOa = new androidx.lifecycle.AfGFIA();
        this.qLTwSRg = new androidx.lifecycle.AfGFIA();
        this.kEFka3 = new androidx.lifecycle.AfGFIA();
        this.nhkrxQ = new androidx.lifecycle.AfGFIA();
        this.gzG2nSGx = new androidx.lifecycle.AfGFIA();
        this.aunfN = new androidx.lifecycle.AfGFIA();
        this.unpHX = new androidx.databinding.JQAVH();
        this.jac3rpKK = new androidx.lifecycle.AfGFIA();
        this.egwiL = new androidx.lifecycle.AfGFIA();
        this.hPPIn = new androidx.lifecycle.AfGFIA();
        this.tEbMphw = new androidx.lifecycle.AfGFIA();
        this.vzUOf = "";
        this.tsE7SX = "";
    }

    public static /* synthetic */ void i8UtiT(A0 a10, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        a10.mO2eijT(bool);
    }

    public static /* synthetic */ void vY04b(A0 a10, PBOrderSummary pBOrderSummary, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        a10.t6NhO2(pBOrderSummary, z10, z11);
    }

    public static final void vZ7b2(A0 a10, boolean z10, boolean z11) {
        try {
            a10.fxjjp3L(a10.pz7TsV, z10);
        } catch (Exception e10) {
            e10.printStackTrace();
            if (z11) {
                a10.bbHLTg0(Q1tGL.FULLFILMENT_PENDING);
            } else {
                a10.bbHLTg0(Q1tGL.PENDING);
            }
        }
    }

    public final void a() {
        PBCommonNetworkCall pBCommonNetworkCallEszJ2B0a = CjtBh.eszJ2B0a.eszJ2B0a(getApplication(), (String) this.lw3QOa.getValue(), new LNd998w());
        if (pBCommonNetworkCallEszJ2B0a != null) {
            pRC4y(pBCommonNetworkCallEszJ2B0a);
        }
    }

    public final androidx.databinding.JQAVH aJzbOa5L() {
        return this.i2VlO;
    }

    public final void aaT6EaG(String str) {
        this.njNibPNp = str;
    }

    public final androidx.lifecycle.ZKBAd ahxwvx7() {
        return this.egwiL;
    }

    public final void bbHLTg0(Q1tGL state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!this.vo5p9AUA || state != Q1tGL.SUCCESS_INITIAL) {
            this.zigsCJW = state;
            this.ca3iT.setValue(state);
        } else {
            Q1tGL q1tGL = Q1tGL.SUCCESS_DETAIL;
            this.zigsCJW = q1tGL;
            this.ca3iT.setValue(q1tGL);
        }
    }

    public final U080F cS1hSU() {
        return this.bBHqyf;
    }

    public final void dQccS3(boolean z10) {
        this.vo5p9AUA = z10;
    }

    public final androidx.lifecycle.ZKBAd eGN7m5() {
        return this.hPPIn;
    }

    public final androidx.lifecycle.ZKBAd eeGvX4e() {
        return this.tEbMphw;
    }

    public final void fxjjp3L(String str, boolean z10) {
        this.pz7TsV = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.vskcqLTQ++;
        PBCommonNetworkCall pBCommonNetworkCallZDWsfFRp = CjtBh.eszJ2B0a.zDWsfFRp(getApplication(), str, new N1vNRFSd(z10));
        if (pBCommonNetworkCallZDWsfFRp != null) {
            pRC4y(pBCommonNetworkCallZDWsfFRp);
        }
    }

    public final PBOrderSummary gUh8W() {
        return this.lxTJQA;
    }

    public final void hOufK(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tsE7SX = str;
    }

    public final void hk3cm(U080F subscriptionState) {
        Intrinsics.checkNotNullParameter(subscriptionState, "subscriptionState");
        this.bBHqyf = subscriptionState;
        this.xnFvJEz.setValue(subscriptionState);
    }

    public final androidx.databinding.JQAVH jcL6PiUV() {
        return this.unpHX;
    }

    public final void kHUok5hr(String str) {
        PBCommonNetworkCall pBCommonNetworkCallIvfTYNl;
        String bankSSOToken = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBankSSOToken();
        if ((bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null) == null || (pBCommonNetworkCallIvfTYNl = CjtBh.eszJ2B0a.ivfTYNl(getApplication(), str, new XbU7b())) == null) {
            return;
        }
        pRC4y(pBCommonNetworkCallIvfTYNl);
    }

    public final androidx.lifecycle.AfGFIA kYt7w() {
        return this.kEFka3;
    }

    public final androidx.lifecycle.AfGFIA kwniG() {
        return this.ytgMq;
    }

    public final androidx.lifecycle.AfGFIA lJEvO() {
        return this.sRtu3PUY;
    }

    public final Q1tGL lLajV96G() {
        return this.zigsCJW;
    }

    public final void lRish(SubscriptionStatusModel subscriptionStatusModel) {
        this.c7YX1WU9 = subscriptionStatusModel;
    }

    public final androidx.lifecycle.ZKBAd m8rcW6() {
        return this.xnFvJEz;
    }

    public final void mO2eijT(Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            this.gmzPK = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.ADDMONEY_TOTAL_POLLING_THIRDPARTY_APP, 3);
            this.zYD7SXW6 = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.ADDMONEY_POLLING_GAP_IN_SECONDS_THIRD_PARTY_APP, 2);
        } else {
            AddMoneyListenerProvider.Companion companion2 = AddMoneyListenerProvider.INSTANCE;
            this.gmzPK = companion2.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.ADDMONEY_TOTAL_POLLING);
            this.zYD7SXW6 = companion2.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.ADDMONEY_POLLING_GAP_IN_SECONDS);
        }
        this.xINpNt2d = TimeUnit.SECONDS.toMillis(this.zYD7SXW6);
        this.fdmP9GD = this.gmzPK;
    }

    public final androidx.lifecycle.AfGFIA mbqfW() {
        return this.aunfN;
    }

    public final void mdZSo(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.ytgMq.postValue(Integer.valueOf(view.getId()));
    }

    public final SubscriptionStatusModel mnnFu() {
        return this.c7YX1WU9;
    }

    public final androidx.lifecycle.AfGFIA nTsRtF9() {
        return this.gzG2nSGx;
    }

    public final String o8XBpFs() {
        return this.tsE7SX;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    public final void p5ixf7A(SubscriptionStatusModel subscriptionStatusModel) {
        SubscriptionResponseBody responseBody;
        SubscriptionResponseBody responseBody2;
        AddMoneyDetail addMoneyDetail = null;
        SubscriptionDetail subscriptionDetail = (subscriptionStatusModel == null || (responseBody2 = subscriptionStatusModel.getResponseBody()) == null) ? null : responseBody2.getSubscriptionDetail();
        if (subscriptionStatusModel != null && (responseBody = subscriptionStatusModel.getResponseBody()) != null) {
            addMoneyDetail = responseBody.getAddMoneyDetail();
        }
        if (subscriptionDetail != null) {
            String status = subscriptionDetail.getStatus();
            if (status != null) {
                switch (status) {
                    case "SUCCESS":
                        hk3cm(U080F.SUCCESS);
                        break;
                    case "IN_PROGRESS":
                        hk3cm(U080F.PENDING);
                        break;
                    case "FAILURE":
                        hk3cm(U080F.FAILURE);
                        break;
                    case "PENDING":
                        hk3cm(U080F.PENDING);
                        break;
                    case "ACTIVE":
                        hk3cm(U080F.SUCCESS);
                        break;
                    case "FAILED":
                        hk3cm(U080F.FAILURE);
                        break;
                    default:
                        hk3cm(U080F.FAILURE);
                        break;
                }
            } else {
                hk3cm(U080F.FAILURE);
            }
        }
        if (addMoneyDetail != null) {
            String status2 = addMoneyDetail.getStatus();
            if (status2 != null) {
                int iHashCode = status2.hashCode();
                if (iHashCode != -1149187101) {
                    if (iHashCode != -368591510) {
                        if (iHashCode == 35394935 && status2.equals("PENDING")) {
                            bbHLTg0(Q1tGL.PENDING);
                            return;
                        }
                    } else if (status2.equals("FAILURE")) {
                        bbHLTg0(Q1tGL.FAILURE);
                        return;
                    }
                } else if (status2.equals("SUCCESS")) {
                    bbHLTg0(Q1tGL.SUCCESS_INITIAL);
                    return;
                }
            }
            bbHLTg0(Q1tGL.FAILURE);
        }
    }

    public final void pRC4y(PBCommonNetworkCall networkCall) {
        Intrinsics.checkNotNullParameter(networkCall, "networkCall");
        if (!p497q7.Lx1jI.eGN7m5(getApplication())) {
            this.kEFka3.postValue(networkCall);
        } else {
            bbHLTg0(Q1tGL.LOADING);
            networkCall.performNetworkRequest();
        }
    }

    public final void pYrsb(PBOrderSummary pBOrderSummary, boolean z10, Context context) {
        String name;
        this.lxTJQA = pBOrderSummary;
        if (pBOrderSummary == null || pBOrderSummary.getOrderedCartList() == null || pBOrderSummary.getOrderedCartList().size() <= 0) {
            return;
        }
        int orderStatus = pBOrderSummary.getOrderStatus();
        String itemStatus = pBOrderSummary.getOrderedCartList().get(0).getItemStatus();
        try {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, this.dNE3s);
            new RFQ3AA8();
            Method enclosingMethod = RFQ3AA8.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, name);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOG_DATA");
            map.put("flowType", "THIRD_PARTY_APP");
            map.put(HawkEyeUtils.FLOW_DATA, "checkOrderResponse__orderStatus::" + orderStatus + "itemStatus::" + itemStatus + "isFromOrderSummary::" + this.vo5p9AUA);
            map.put(HawkEyeUtils.FLOW_DATA_TYPE, "handling of order summary response");
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map, "", "");
        } catch (Exception e10) {
            e10.getMessage();
        }
        if (2 != orderStatus) {
            if (1 == orderStatus || 3 == orderStatus) {
                vY04b(this, pBOrderSummary, z10, false, 4, null);
                return;
            }
            if (4 == orderStatus || 8 == orderStatus) {
                Q1tGL q1tGL = Q1tGL.FAILURE;
                bbHLTg0(q1tGL);
                this.nhkrxQ.postValue(pBOrderSummary);
                this.tEbMphw.postValue(q1tGL);
                return;
            }
            if (5 == orderStatus) {
                vY04b(this, pBOrderSummary, z10, false, 4, null);
                return;
            } else {
                vY04b(this, pBOrderSummary, z10, false, 4, null);
                return;
            }
        }
        if (StringsKt.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL, itemStatus, true) || StringsKt.equals("7", itemStatus, true)) {
            Q1tGL q1tGL2 = Q1tGL.SUCCESS_INITIAL;
            bbHLTg0(q1tGL2);
            this.nhkrxQ.postValue(pBOrderSummary);
            this.tEbMphw.postValue(q1tGL2);
            return;
        }
        if (StringsKt.equals("2", itemStatus, true) || StringsKt.equals("5", itemStatus, true) || StringsKt.equals("15", itemStatus, true)) {
            t6NhO2(pBOrderSummary, z10, true);
            return;
        }
        if (StringsKt.equals("6", itemStatus, true) || StringsKt.equals("8", itemStatus, true) || StringsKt.equals("18", itemStatus, true)) {
            Q1tGL q1tGL3 = Q1tGL.FAILURE;
            bbHLTg0(q1tGL3);
            pBOrderSummary.setmPaymentText(context.getString(KOcix7AQ.fullfillment_failure_text));
            this.nhkrxQ.postValue(pBOrderSummary);
            this.tEbMphw.postValue(q1tGL3);
        }
    }

    public final String q621agW(PBOrderSummary pBOrderSummary) {
        if (pBOrderSummary.getPaymentInfo() == null || pBOrderSummary.getPaymentInfo().size() <= 0) {
            return null;
        }
        return pBOrderSummary.getPaymentInfo().get(0).getPaymentMethod();
    }

    public final androidx.lifecycle.AfGFIA rGuJugJ() {
        return this.ca3iT;
    }

    public final androidx.lifecycle.AfGFIA rJZoEBN() {
        return this.qLTwSRg;
    }

    public final void rOicYIrx(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vzUOf = str;
    }

    public final void t6NhO2(PBOrderSummary pBOrderSummary, final boolean z10, final boolean z11) {
        if (!z10) {
            if (z11) {
                bbHLTg0(Q1tGL.FULLFILMENT_PENDING);
            } else {
                bbHLTg0(Q1tGL.PENDING);
            }
            androidx.lifecycle.AfGFIA afGFIA = this.nhkrxQ;
            Intrinsics.checkNotNull(pBOrderSummary);
            afGFIA.postValue(pBOrderSummary);
            return;
        }
        if (this.vskcqLTQ <= this.fdmP9GD) {
            new Handler().postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    A0.vZ7b2(this.njNibPNp, z10, z11);
                }
            }, this.xINpNt2d);
            return;
        }
        if (z11) {
            bbHLTg0(Q1tGL.FULLFILMENT_PENDING);
        } else {
            bbHLTg0(Q1tGL.PENDING);
        }
        androidx.lifecycle.AfGFIA afGFIA2 = this.nhkrxQ;
        Intrinsics.checkNotNull(pBOrderSummary);
        afGFIA2.postValue(pBOrderSummary);
    }

    public final androidx.lifecycle.AfGFIA uGNMI() {
        return this.cOkM2;
    }

    public final void vtWRdB6(PBOrderSummary response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String strQ621agW = q621agW(response);
        if (Intrinsics.areEqual(strQ621agW, "CC") || Intrinsics.areEqual(strQ621agW, "CREDIT_CARD")) {
            this.cOkM2.setValue(Boolean.TRUE);
        }
        try {
            Object objFromJson = new Gson().fromJson(response.getOrderedCartList().get(0).getFullFillmentOject().getFulfillmentResponse(), (Class<Object>) HashMap.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            String strValueOf = String.valueOf(((Map) objFromJson).get("invoice_number"));
            if (strValueOf.length() <= 0 || Intrinsics.areEqual(strValueOf, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                return;
            }
            Iterator<CJROrderSummaryAction> it2 = response.getOrderedCartList().get(0).getAction().iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                CJROrderSummaryAction next = it2.next();
                if (next.getmType().equals(p497q7.SFMiYa.WEEX_DOWNLOAD_INVOICE)) {
                    this.sRtu3PUY.setValue(Boolean.TRUE);
                    this.lw3QOa.setValue(next.getUrlParams().getUrl());
                    return;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00af  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bb  */
    public final void wsnPLH(Context context) {
        String status;
        SubscriptionResponseBody responseBody;
        SubscriptionResponseBody responseBody2;
        SubscriptionStatusModel subscriptionStatusModel = this.c7YX1WU9;
        SubscriptionDetail subscriptionDetail = (subscriptionStatusModel == null || (responseBody2 = subscriptionStatusModel.getResponseBody()) == null) ? null : responseBody2.getSubscriptionDetail();
        SubscriptionStatusModel subscriptionStatusModel2 = this.c7YX1WU9;
        AddMoneyDetail addMoneyDetail = (subscriptionStatusModel2 == null || (responseBody = subscriptionStatusModel2.getResponseBody()) == null) ? null : responseBody.getAddMoneyDetail();
        if (Intrinsics.areEqual(subscriptionDetail != null ? subscriptionDetail.getStatus() : null, "ACTIVE")) {
            if (Intrinsics.areEqual(addMoneyDetail != null ? addMoneyDetail.getStatus() : null, "SUCCESS")) {
                MkXy0K3.zDWsfFRp(context, "add_money", "add_money_subscription_success", GAConstants.WALLET_ADD_MONEY, CollectionsKt.arrayListOf(this.njNibPNp), UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
                return;
            }
        }
        if (Intrinsics.areEqual(subscriptionDetail != null ? subscriptionDetail.getStatus() : null, "PENDING")) {
            if (Intrinsics.areEqual(addMoneyDetail != null ? addMoneyDetail.getStatus() : null, "PENDING")) {
                MkXy0K3.zDWsfFRp(context, "add_money", "add_money_subscription_pending", AddMoneyConstants.POST_TRANSACTION_SCREEN_NAME, CollectionsKt.arrayListOf(this.njNibPNp), UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
                return;
            }
        }
        if (Intrinsics.areEqual(subscriptionDetail != null ? subscriptionDetail.getStatus() : null, "FAILURE")) {
            if (addMoneyDetail != null) {
                status = addMoneyDetail.getStatus();
            } else {
                status = null;
            }
            if (Intrinsics.areEqual(status, "FAILURE")) {
                MkXy0K3.zDWsfFRp(context, "add_money", "add_money_subscription_failure", AddMoneyConstants.POST_TRANSACTION_SCREEN_NAME, CollectionsKt.arrayListOf(this.njNibPNp), UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
                return;
            }
        } else {
            if (Intrinsics.areEqual(subscriptionDetail != null ? subscriptionDetail.getStatus() : null, "FAILED")) {
                if (addMoneyDetail != null) {
                    status = addMoneyDetail.getStatus();
                } else {
                    status = null;
                }
                if (Intrinsics.areEqual(status, "FAILURE")) {
                    MkXy0K3.zDWsfFRp(context, "add_money", "add_money_subscription_failure", AddMoneyConstants.POST_TRANSACTION_SCREEN_NAME, CollectionsKt.arrayListOf(this.njNibPNp), UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
                    return;
                }
            }
        }
        if (Intrinsics.areEqual(subscriptionDetail != null ? subscriptionDetail.getStatus() : null, "ACTIVE")) {
            if (Intrinsics.areEqual(addMoneyDetail != null ? addMoneyDetail.getStatus() : null, "FAILURE")) {
                MkXy0K3.zDWsfFRp(context, "add_money", "add_money_fail_subscription_success", AddMoneyConstants.POST_TRANSACTION_SCREEN_NAME, CollectionsKt.arrayListOf(this.njNibPNp), UtilsConstants.EVENT_TYPE_OPEN_SCREEN);
            }
        }
    }

    public final void xaBTL6e(boolean z10) {
        this.rNBr2J6 = z10;
    }

    public final void zY0gbzI(String str, String str2, Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        PBCommonNetworkCall pBCommonNetworkCallAXYSYCVY = CjtBh.eszJ2B0a.aXYSYCVY(new AAnYcst(), this.vzUOf, str, str2, this.dNE3s, mContext);
        if (pBCommonNetworkCallAXYSYCVY != null) {
            pRC4y(pBCommonNetworkCallAXYSYCVY);
        }
    }

    public final void znIff(SubscriptionDetail subscriptionDetail) {
        String paymentMode = subscriptionDetail != null ? subscriptionDetail.getPaymentMode() : null;
        if (Intrinsics.areEqual(paymentMode, "CC") || Intrinsics.areEqual(paymentMode, "CREDIT_CARD")) {
            this.cOkM2.setValue(Boolean.TRUE);
        }
    }

    public final androidx.lifecycle.AfGFIA zqwV0() {
        return this.nhkrxQ;
    }
}
