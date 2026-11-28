package net.one97.paytm.moneytransfer.base.helper;

import Vn.GlDZha1l;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.android.volley.NetworkResponse;
import com.google.gson.JsonObject;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.passbook.OfflineTransactionStatusUpdate;
import net.one97.paytm.moneytransfer.postpayment.model.CheckStatusRequestModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.pluginupi.lite.XVd5q;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.CreateMandateModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MTSDKInteractor {
    public static Map dUI84;
    public static final MTSDKInteractor eszJ2B0a = new MTSDKInteractor();
    public static final String aXYSYCVY = "MtSdk";
    public static final String eLbhX59K = "MTSdkInteractor";
    public static String zDWsfFRp = "";
    public static final Map ivfTYNl = new LinkedHashMap();
    public static final Map osx7Pl0E = new LinkedHashMap();
    public static final Lazy oZ7qYn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.OTtpwH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MTSDKInteractor.akPTh9t();
        }
    });
    public static final Lazy rjljd6i = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.QeEV5ji
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MTSDKInteractor.pXVfQS();
        }
    });
    public static final Lazy zPJpxWz = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.S104V
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MTSDKInteractor.baBvqf();
        }
    });
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements UpiPluginAuthHelper.MY3jR {
        public final /* synthetic */ Function7 aXYSYCVY;
        public final /* synthetic */ Activity eLbhX59K;
        public final /* synthetic */ boolean eszJ2B0a;

        public AAnYcst(boolean z10, Function7 function7, Activity activity) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = function7;
            this.eLbhX59K = activity;
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void eszJ2B0a() {
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            mTSDKInteractor.sVizei();
            SvaBAkIt.MY3jR mY3jR = SvaBAkIt.aXYSYCVY;
            boolean zEszJ2B0a = mY3jR.eLbhX59K().eszJ2B0a();
            mTSDKInteractor.sVizei();
            if (zEszJ2B0a) {
                mTSDKInteractor.sVizei();
                MTSDKInteractor.jNLC3lHE(mTSDKInteractor, true, null, null, false, null, false, null, this.aXYSYCVY, 126, null);
            } else {
                if (!this.eszJ2B0a) {
                    mTSDKInteractor.sVizei();
                    MTSDKInteractor.jNLC3lHE(mTSDKInteractor, false, null, null, false, MTSDKInteractor.d3penA(mTSDKInteractor, "Security Shield Not Enabled", "ss_not_enabled", null, 4, null), false, null, this.aXYSYCVY, 110, null);
                    return;
                }
                mTSDKInteractor.sVizei();
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(UhFXwfhx.pOWyalWZ.q1ORKN().w8CBmK(), Arrays.copyOf(new Object[]{Integer.valueOf(SDKConstants.REQUEST_CODE_UPI_CIRCLE_SHIELD), this.eLbhX59K.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_upi_circle_shield_title), "TPAP_MONEYTRANSFER", Boolean.FALSE}, 4));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                mY3jR.eLbhX59K().checkDeepLinking(this.eLbhX59K, str);
            }
        }

        @Override // net.one97.paytm.pluginupi.lite.UpiPluginAuthHelper.MY3jR
        public void fail(String str) {
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            mTSDKInteractor.sVizei();
            if (str == null) {
                str = "device binding failed";
            }
            MTSDKInteractor.jNLC3lHE(mTSDKInteractor, false, null, null, false, MTSDKInteractor.d3penA(mTSDKInteractor, str, XVd5q.eszJ2B0a.iQPti(), null, 4, null), false, null, this.aXYSYCVY, 110, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function3 eszJ2B0a;

        public LNd998w(Function3 function3) {
            this.eszJ2B0a = function3;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                this.eszJ2B0a.invoke(Boolean.FALSE, null, MTSDKInteractor.d3penA(MTSDKInteractor.eszJ2B0a, "List keys not found", XVd5q.eszJ2B0a.pv6OM(), null, 4, null));
                return;
            }
            net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(UpiPluginUPILiteInteractor.eszJ2B0a.wzitIAJ8(), "ListKeys found -> GetToken");
            ListKeyServiceData respDetails = ((UpiPluginListKeysResponse) sFMiYa).getRespDetails();
            String serviceResponse = respDetails != null ? respDetails.getServiceResponse() : null;
            if (serviceResponse == null || serviceResponse.length() == 0) {
                this.eszJ2B0a.invoke(Boolean.FALSE, null, MTSDKInteractor.d3penA(MTSDKInteractor.eszJ2B0a, "List keys is null or empty", XVd5q.eszJ2B0a.gbFHS2(), null, 4, null));
            } else {
                this.eszJ2B0a.invoke(Boolean.TRUE, serviceResponse, null);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String alertMessage;
            String string;
            NetworkResponse networkResponse;
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            MTSDKInteractor.wZvYQ(mTSDKInteractor, "ListKeys onError" + ((n1vNRFSd == null || (networkResponse = n1vNRFSd.networkResponse) == null) ? null : Integer.valueOf(networkResponse.statusCode)), "mpin_listkeys", null, 4, null);
            Function3 function3 = this.eszJ2B0a;
            Boolean bool = Boolean.FALSE;
            if (n1vNRFSd == null || (alertMessage = n1vNRFSd.getAlertMessage()) == null) {
                alertMessage = "Something went wrong, please try again later";
            }
            String strGbFHS2 = XVd5q.eszJ2B0a.gbFHS2();
            if (n1vNRFSd == null || (string = n1vNRFSd.getmErrorCode()) == null) {
                string = n1vNRFSd != null ? Integer.valueOf(n1vNRFSd.getStatusCode()).toString() : null;
            }
            function3.invoke(bool, null, mTSDKInteractor.ceTXybVl(alertMessage, strGbFHS2, string));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        NONE,
        ATTEMPT,
        FAILURE_AFTER_RETRY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $txnId;
        final /* synthetic */ CJRCommonNetworkCall.VerticalId $verticalId;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements ip.MY3jR.AAnYcst {
            public final /* synthetic */ String eszJ2B0a;

            public MY3jR(String str) {
                this.eszJ2B0a = str;
            }

            @Override // ip.MY3jR.AAnYcst
            public void aXYSYCVY(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                MTSDKInteractor.eszJ2B0a.dhljW(this.eszJ2B0a, sFMiYa, null);
            }

            @Override // ip.MY3jR.AAnYcst
            public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
                MTSDKInteractor.eszJ2B0a.dhljW(this.eszJ2B0a, sFMiYa, null);
            }

            @Override // ip.MY3jR.AAnYcst
            public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
                Intrinsics.checkNotNullParameter(error, "error");
                MTSDKInteractor.eszJ2B0a.dhljW(this.eszJ2B0a, null, error);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, String str2, Context context, CJRCommonNetworkCall.VerticalId verticalId, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$txnId = str;
            this.$screenName = str2;
            this.$context = context;
            this.$verticalId = verticalId;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$txnId, this.$screenName, this.$context, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            mTSDKInteractor.sVizei();
            mTSDKInteractor.eImdmIyv(this.$context, new p332kp.MY3jR("0", net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.oZ7qYn(false, false, false, false, 12, null), this.$txnId, false, this.$screenName, "checkStatusForTxnId"), this.$verticalId, new MY3jR(this.$txnId));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Zj.RFQ3AA8 {
        public final /* synthetic */ UpiPluginAuthHelper.MY3jR eszJ2B0a;

        public RFQ3AA8(UpiPluginAuthHelper.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            UpiPluginAuthHelper.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.fail("device binding failed debError = " + debError);
            }
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (z10) {
                UpiPluginAuthHelper.MY3jR mY3jR = this.eszJ2B0a;
                if (mY3jR != null) {
                    mY3jR.eszJ2B0a();
                    return;
                }
                return;
            }
            UpiPluginAuthHelper.MY3jR mY3jR2 = this.eszJ2B0a;
            if (mY3jR2 != null) {
                mY3jR2.fail("device binding failed isDeviceBind = false");
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements net.one97.paytm.pluginupi.common.utils.JQAVH.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ UpiPluginAuthHelper.MY3jR eLbhX59K;
        public final /* synthetic */ Activity eszJ2B0a;
        public final /* synthetic */ Function7 ivfTYNl;
        public final /* synthetic */ CJRCommonNetworkCall.VerticalId zDWsfFRp;

        public W7Cnq5(Activity activity, String str, UpiPluginAuthHelper.MY3jR mY3jR, CJRCommonNetworkCall.VerticalId verticalId, Function7 function7) {
            this.eszJ2B0a = activity;
            this.aXYSYCVY = str;
            this.eLbhX59K = mY3jR;
            this.zDWsfFRp = verticalId;
            this.ivfTYNl = function7;
        }

        @Override // net.one97.paytm.pluginupi.common.utils.JQAVH.RFQ3AA8
        public void aXYSYCVY(net.one97.paytm.pluginupi.common.network.N1vNRFSd error, net.one97.paytm.pluginupi.common.utils.JQAVH.N1vNRFSd result) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(result, "result");
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            MTSDKInteractor.dUI84 = net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.sVizei();
            MTSDKInteractor.jNLC3lHE(MTSDKInteractor.eszJ2B0a, false, null, null, false, error, false, null, this.ivfTYNl, 110, null);
        }

        @Override // net.one97.paytm.pluginupi.common.utils.JQAVH.RFQ3AA8
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.utils.JQAVH.N1vNRFSd result) {
            Intrinsics.checkNotNullParameter(result, "result");
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            MTSDKInteractor.dUI84 = net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.sVizei();
            MTSDKInteractor.eszJ2B0a.mK94T(false, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, p497q7.SFMiYa.KEY_CIRCLE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements net.one97.paytm.pluginupi.common.repository.JQAVH {
        public final /* synthetic */ Function3 eszJ2B0a;

        public XbU7b(Function3 function3) {
            this.eszJ2B0a = function3;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            if (sFMiYa instanceof net.one97.paytm.pluginupi.common.model.IMpOqqn) {
                this.eszJ2B0a.invoke(Boolean.TRUE, ((net.one97.paytm.pluginupi.common.model.IMpOqqn) sFMiYa).getUpiToken(), null);
            } else {
                this.eszJ2B0a.invoke(Boolean.FALSE, null, MTSDKInteractor.d3penA(MTSDKInteractor.eszJ2B0a, "Token is null", XVd5q.eszJ2B0a.pv6OM(), null, 4, null));
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String string;
            String alertMessage;
            String str;
            String alertMessage2;
            String string2;
            String alertMessage3;
            String string3;
            String alertMessage4;
            String string4;
            String alertMessage5;
            String str2 = n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null;
            MTSDKInteractor mTSDKInteractor = MTSDKInteractor.eszJ2B0a;
            MTSDKInteractor.wZvYQ(mTSDKInteractor, "token onError :: " + str2, "mpin_token", null, 4, null);
            String str3 = "Something went wrong, please try again later";
            if (StringsKt.equals("1006", str2, true)) {
                net.one97.paytm.pluginupi.common.utils.ZTkvew3.rrOpSI();
                Function3 function3 = this.eszJ2B0a;
                Boolean bool = Boolean.FALSE;
                if (n1vNRFSd != null && (alertMessage5 = n1vNRFSd.getAlertMessage()) != null) {
                    str3 = alertMessage5;
                }
                function3.invoke(bool, null, MTSDKInteractor.d3penA(mTSDKInteractor, str3, XVd5q.eszJ2B0a.iQPti(), null, 4, null));
                return;
            }
            if (n1vNRFSd != null) {
                try {
                    str = n1vNRFSd.getmErrorCode();
                } catch (Exception unused) {
                    Function3 function4 = this.eszJ2B0a;
                    Boolean bool2 = Boolean.FALSE;
                    MTSDKInteractor mTSDKInteractor2 = MTSDKInteractor.eszJ2B0a;
                    if (n1vNRFSd != null && (alertMessage = n1vNRFSd.getAlertMessage()) != null) {
                        str3 = alertMessage;
                    }
                    String strGbFHS2 = XVd5q.eszJ2B0a.gbFHS2();
                    if (n1vNRFSd == null || (string = n1vNRFSd.getmErrorCode()) == null) {
                        string = n1vNRFSd != null ? Integer.valueOf(n1vNRFSd.getStatusCode()).toString() : null;
                    }
                    function4.invoke(bool2, null, mTSDKInteractor2.ceTXybVl(str3, strGbFHS2, string));
                    return;
                }
            } else {
                str = null;
            }
            XVd5q xVd5q = XVd5q.eszJ2B0a;
            if (StringsKt.equals$default(str, xVd5q.oG3PNj(), false, 2, null)) {
                Function3 function5 = this.eszJ2B0a;
                Boolean bool3 = Boolean.FALSE;
                if (n1vNRFSd == null || (alertMessage4 = n1vNRFSd.getAlertMessage()) == null) {
                    alertMessage4 = "Something went wrong, please try again later";
                }
                String strOG3PNj = xVd5q.oG3PNj();
                if (n1vNRFSd == null || (string4 = n1vNRFSd.getmErrorCode()) == null) {
                    string4 = n1vNRFSd != null ? Integer.valueOf(n1vNRFSd.getStatusCode()).toString() : null;
                }
                function5.invoke(bool3, null, mTSDKInteractor.ceTXybVl(alertMessage4, strOG3PNj, string4));
                return;
            }
            if (StringsKt.equals$default(n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, xVd5q.cn2fu(), false, 2, null)) {
                Function3 function6 = this.eszJ2B0a;
                Boolean bool4 = Boolean.FALSE;
                if (n1vNRFSd == null || (alertMessage3 = n1vNRFSd.getAlertMessage()) == null) {
                    alertMessage3 = "Something went wrong, please try again later";
                }
                String strCn2fu = xVd5q.cn2fu();
                if (n1vNRFSd == null || (string3 = n1vNRFSd.getmErrorCode()) == null) {
                    string3 = n1vNRFSd != null ? Integer.valueOf(n1vNRFSd.getStatusCode()).toString() : null;
                }
                function6.invoke(bool4, null, mTSDKInteractor.ceTXybVl(alertMessage3, strCn2fu, string3));
                return;
            }
            Function3 function7 = this.eszJ2B0a;
            Boolean bool5 = Boolean.FALSE;
            if (n1vNRFSd == null || (alertMessage2 = n1vNRFSd.getAlertMessage()) == null) {
                alertMessage2 = "Something went wrong, please try again later";
            }
            String strGbFHS3 = xVd5q.gbFHS2();
            if (n1vNRFSd == null || (string2 = n1vNRFSd.getmErrorCode()) == null) {
                string2 = n1vNRFSd != null ? Integer.valueOf(n1vNRFSd.getStatusCode()).toString() : null;
            }
            function7.invoke(bool5, null, mTSDKInteractor.ceTXybVl(alertMessage2, strGbFHS3, string2));
        }
    }

    public static final p539rk.W7Cnq5 akPTh9t() {
        return Vj.MY3jR.aXYSYCVY(null, null);
    }

    public static final Zj.GU39Hcg baBvqf() {
        return Zj.GU39Hcg.ivfTYNl.eszJ2B0a();
    }

    public static /* synthetic */ net.one97.paytm.pluginupi.common.network.N1vNRFSd d3penA(MTSDKInteractor mTSDKInteractor, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return mTSDKInteractor.ceTXybVl(str, str2, str3);
    }

    public static final void eTQUrp(boolean z10, String str, String str2, UpiPluginAuthHelper.MY3jR mY3jR, Activity activity, CJRCommonNetworkCall.VerticalId verticalId) {
        String str3;
        if (z10) {
            str3 = str;
        } else {
            str3 = str;
            if (Intrinsics.areEqual(Zj.LNd998w.eszJ2B0a.ivfTYNl(str3, str2, eLbhX59K), Boolean.TRUE)) {
                if (mY3jR != null) {
                    mY3jR.eszJ2B0a();
                    return;
                }
                return;
            }
        }
        if ((activity instanceof PaytmActivity ? (PaytmActivity) activity : null) != null) {
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new RFQ3AA8(mY3jR), true, z10, "mpin", eLbhX59K, verticalId.value, "", str3, null, null, 1536, null);
        }
    }

    public static /* synthetic */ Map egsKh(MTSDKInteractor mTSDKInteractor, boolean z10, boolean z11, boolean z12, String str, boolean z13, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str = null;
        }
        String str2 = str;
        if ((i10 & 16) != 0) {
            z13 = false;
        }
        return mTSDKInteractor.z3luKc(z10, z11, z12, str2, z13);
    }

    public static final Unit gOqrBax(Function7 function7, net.one97.paytm.pluginupi.common.network.N1vNRFSd error, boolean z10) {
        Intrinsics.checkNotNullParameter(error, "error");
        jNLC3lHE(eszJ2B0a, false, null, null, false, error, z10, null, function7, 78, null);
        return Unit.INSTANCE;
    }

    public static final Unit hOK23P5(Activity activity, CJRCommonNetworkCall.VerticalId verticalId, String str, long j10, long j11, long j12, boolean z10) {
        Activity activity2;
        if (str != null) {
            Je.MY3jR.eLbhX59K(activity, verticalId.value, ZbNvtLI.eszJ2B0a.dhqvP9Xm(), GlDZha1l.eszJ2B0a.yiLiUsMh(), CollectionsKt.arrayListOf(str, j10 == 0 ? "-1" : net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j10), j11 == 0 ? "-1" : net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j11), j12 != 0 ? net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.fk0tr(j12) : "-1"), "");
            activity2 = activity;
        } else {
            activity2 = activity;
        }
        if (net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(activity2, "log_check_timestamps")) {
            SvaBAkIt.aXYSYCVY.eLbhX59K().eLbhX59K(activity2, Long.valueOf(j10), Long.valueOf(j11), Long.valueOf(j12), "TPAP_MONEYTRANSFER", ZbNvtLI.eszJ2B0a.dhqvP9Xm(), eLbhX59K);
        }
        return Unit.INSTANCE;
    }

    public static final void jAM6dcNA(Context context, String str, He.AAnYcst callback, String screenName, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Ce.LNd998w.eszJ2B0a(context).oZ7qYn(new CheckStatusRequestModel(null, str, false, null, "callCheckStatusOnce", screenName, false, false, false, true, false, z10, true, null, 0, false, null, 124361, null), callback);
    }

    public static /* synthetic */ void jNLC3lHE(MTSDKInteractor mTSDKInteractor, boolean z10, String str, String str2, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z12, String str3, Function7 function7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        if ((i10 & 16) != 0) {
            n1vNRFSd = null;
        }
        if ((i10 & 32) != 0) {
            z12 = false;
        }
        if ((i10 & 64) != 0) {
            str3 = null;
        }
        mTSDKInteractor.bzHsCEa(z10, str, str2, z11, n1vNRFSd, z12, str3, function7);
    }

    public static final net.one97.paytm.pluginupi.common.repository.N1vNRFSd pXVfQS() {
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        Context applicationContext = net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext, eszJ2B0a.aNB31q());
    }

    public static /* synthetic */ void rtsRj(Context context, String str, He.AAnYcst aAnYcst, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str2 = "H5";
        }
        if ((i10 & 16) != 0) {
            z10 = UpiGTMLoader.pv6OM().gmzPK();
        }
        jAM6dcNA(context, str, aAnYcst, str2, z10);
    }

    public static /* synthetic */ void wZvYQ(MTSDKInteractor mTSDKInteractor, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        mTSDKInteractor.kOOHmYh(str, str2, str3);
    }

    public static final void ydGaB1bU() {
        net.one97.paytm.pluginupi.common.utils.VVpVRy.rjljd6i();
    }

    public static final Unit yiLiUsMh(Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
        Context applicationContext = net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K, applicationContext, "exception is " + e10.getMessage(), eLbhX59K, "mpin_integrity", null, 16, null);
        return Unit.INSTANCE;
    }

    public final p539rk.W7Cnq5 aNB31q() {
        return (p539rk.W7Cnq5) oZ7qYn.getValue();
    }

    public final void bsO5Vo(Context context, CreateMandateModel model, Df.AAnYcst callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Ce.LNd998w.eszJ2B0a(context).rjljd6i(context, model, callback, verticalId);
    }

    public final void bzHsCEa(boolean z10, String str, String str2, boolean z11, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z12, String str3, Function7 function7) {
        function7.invoke(Boolean.valueOf(z10), str, Boolean.valueOf(z11), n1vNRFSd, Boolean.valueOf(z12), egsKh(this, z10, z11, z12, str2, false, 16, null), str3);
    }

    public final void c1pvtY(Context context, LitePayModel model, Df.AAnYcst callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Ce.LNd998w.eszJ2B0a(context).rtsRj(context, model, callback, verticalId);
    }

    public final net.one97.paytm.pluginupi.common.network.N1vNRFSd ceTXybVl(String str, String str2, String str3) {
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
        n1vNRFSd.setAlertMessage(str);
        n1vNRFSd.setmErrorCode(str2);
        if (str3 != null) {
            str2 = str3;
        } else if (StringsKt.isBlank(str2)) {
            str2 = null;
        }
        n1vNRFSd.setValue(str2);
        return n1vNRFSd;
    }

    public final void dhljW(String str, net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        com.paytm.network.model.NetworkResponse networkResponse;
        String status;
        String rc2;
        List<net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR.C1869MY3jR> bottomSheetList;
        net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR.C1869MY3jR c1869MY3jR;
        net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR.W7Cnq5 message;
        String title;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("txnID", str);
        if (sFMiYa != null) {
            net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = sFMiYa instanceof net.one97.paytm.pluginupi.common.model.AAnYcst ? (net.one97.paytm.pluginupi.common.model.AAnYcst) sFMiYa : null;
            if ((aAnYcst != null ? aAnYcst.getMobileAppData() : null) != null) {
                Object mobileAppData = aAnYcst.getMobileAppData();
                net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u cWlPQz9u = mobileAppData instanceof net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u ? (net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u) mobileAppData : null;
                if ((cWlPQz9u != null ? cWlPQz9u.getDetails() : null) != null) {
                    net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR details = cWlPQz9u.getDetails();
                    net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR mY3jR = details != null ? details : null;
                    if (mY3jR != null && (bottomSheetList = mY3jR.getBottomSheetList()) != null && (c1869MY3jR = (net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR.C1869MY3jR) CollectionsKt.getOrNull(bottomSheetList, 0)) != null && (message = c1869MY3jR.getMessage()) != null && (title = message.getTitle()) != null) {
                        jsonObject.addProperty("message", title);
                    }
                    if (mY3jR != null && (rc2 = mY3jR.getRc()) != null) {
                        jsonObject.addProperty("responseCode", rc2);
                    }
                    net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR details2 = cWlPQz9u.getDetails();
                    if (details2 != null && (status = details2.getStatus()) != null) {
                        jsonObject.addProperty("status", status);
                    }
                    net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u.MY3jR details3 = cWlPQz9u.getDetails();
                    if (details3 != null && (networkResponse = details3.getNetworkResponse()) != null) {
                        jsonObject.addProperty("networkStatusCode", Integer.valueOf(networkResponse.statusCode));
                    }
                }
            }
        }
        if (sFMiYa == null && n1vNRFSd != null) {
            NetworkResponse networkResponse2 = n1vNRFSd.networkResponse;
            if (networkResponse2 != null) {
                jsonObject.addProperty("networkStatusCode", Integer.valueOf(networkResponse2.statusCode));
            }
            jsonObject.addProperty("status", "FAILURE");
            String str2 = n1vNRFSd.getmErrorCode();
            if (str2 != null) {
                jsonObject.addProperty("responseCode", str2);
            }
            String alertMessage = n1vNRFSd.getAlertMessage();
            if (alertMessage != null) {
                jsonObject.addProperty("message", alertMessage);
            }
        }
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.q1ORKN(EventType.MT_OFFLINE_TRANSACTION_STATUS_EVENT, new OfflineTransactionStatusUpdate(string));
    }

    public final Map f4bPf() {
        return dUI84;
    }

    public final String fIz14cTt() {
        return eLbhX59K;
    }

    public final void fk0tr() {
        ivfTYNl.clear();
        osx7Pl0E.clear();
    }

    public final void gA0EO() {
        dUI84 = null;
        net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.wtGiK9b();
    }

    public final MY3jR htsFy(boolean z10, boolean z11, String str, String recoveryErrorCodesGtm) {
        Intrinsics.checkNotNullParameter(recoveryErrorCodesGtm, "recoveryErrorCodesGtm");
        if (z10 && net.one97.paytm.moneytransfer.base.helper.AAnYcst.eszJ2B0a.oZ7qYn(str, recoveryErrorCodesGtm)) {
            return !z11 ? MY3jR.ATTEMPT : MY3jR.FAILURE_AFTER_RETRY;
        }
        return MY3jR.NONE;
    }

    public final void jdF33N(Function3 function3) {
        net.one97.paytm.pluginupi.common.repository.MY3jR.uYRSwDm(m7KrVcu(), new XbU7b(function3), aXYSYCVY, eLbhX59K, null, 8, null);
    }

    public final void kOOHmYh(String str, String str2, String str3) {
        net.one97.paytm.pluginupi.common.utils.O0DWnU.eszJ2B0a(aXYSYCVY, Thread.currentThread().getName() + " | MTSdkInteractor -> " + str);
        try {
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
            Context applicationContext = net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.eszJ2B0a(rfq3aa8ELbhX59K, applicationContext, str, str3, eLbhX59K, str2, null, 32, null);
        } catch (Exception e10) {
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K2 = SvaBAkIt.aXYSYCVY.eLbhX59K();
            Context applicationContext2 = net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K2, applicationContext2, str, eLbhX59K, str2, null, 16, null);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
    }

    public final net.one97.paytm.pluginupi.common.repository.N1vNRFSd m7KrVcu() {
        return (net.one97.paytm.pluginupi.common.repository.N1vNRFSd) rjljd6i.getValue();
    }

    public final void mK94T(final boolean z10, final Activity activityContext, final String pspName, final UpiPluginAuthHelper.MY3jR mY3jR, final CJRCommonNetworkCall.VerticalId verticalId, final String flowName) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        activityContext.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.base.helper.ANdw3bYe
            @Override // java.lang.Runnable
            public final void run() {
                MTSDKInteractor.eTQUrp(z10, pspName, flowName, mY3jR, activityContext, verticalId);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [T, net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor$getMPin$2] */
    public final void myMyVU(Activity activityContext, kotlinx.coroutines.QLaNltKD qLaNltKD, String amount, String payeeVpa, String payerVpa, String str, String str2, net.one97.paytm.pluginupi.common.utils.NUIvmoc credType, ArrayList credBlock, String pspName, net.one97.paytm.pluginupi.common.model.LNd998w lNd998w, CJRCommonNetworkCall.VerticalId verticalId, DeviceIntegrityObserver deviceIntegrityObserver, Double d10, String str3, Map map, Function7 callback) {
        Object obj;
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(payeeVpa, "payeeVpa");
        Intrinsics.checkNotNullParameter(payerVpa, "payerVpa");
        Intrinsics.checkNotNullParameter(credType, "credType");
        Intrinsics.checkNotNullParameter(credBlock, "credBlock");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String string = (map == null || (obj = map.get("collectInitiationTimeStamp")) == null) ? null : obj.toString();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.q1ORKN(activityContext, amount, d10, credBlock, str3, credType, string);
        if (credType != net.one97.paytm.pluginupi.common.utils.NUIvmoc.Collect) {
            string = net.one97.paytm.pluginupi.common.utils.ZTkvew3.sMxPLer(null);
        }
        Je.MY3jR.eLbhX59K(activityContext, verticalId.value, ZbNvtLI.eszJ2B0a.xFmLf4P(), GlDZha1l.eszJ2B0a.yiLiUsMh(), CollectionsKt.arrayListOf(!booleanRef.element ? PYiNAdIe.eszJ2B0a.hebmIOk() : PYiNAdIe.eszJ2B0a.tcDqrv()), "");
        dUI84 = null;
        kOOHmYh("getMPin() ->amount : " + amount + " , payeeVpa : " + payeeVpa + ", payerVpa : " + payerVpa + ", mpinDisplayConfig : " + lNd998w + " txnId : " + str2 + " psp : " + pspName + "VerticalId :" + verticalId.value + " bioAuth : " + booleanRef.element + " credType : " + credType + " credBlock : " + credBlock, "mpin_get", null);
        zDWsfFRp = verticalId.value;
        if (Zj.MY3jR.eszJ2B0a.eszJ2B0a(Zj.MY3jR.EnumC0261MY3jR.SKIP_MPIN)) {
            wZvYQ(this, "skipMpin flag enabled via system property. Returning mocked MPIN response", "mpin_get", null, 4, null);
            jNLC3lHE(this, true, "mockedMpin", null, false, null, false, null, callback, 124, null);
            return;
        }
        if (!p497q7.LNd998w.dhljW(activityContext)) {
            String string2 = activityContext.getString(net.one97.paytm.moneytransfer.XR9Xco.no_internet);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            jNLC3lHE(this, false, null, null, false, d3penA(this, string2, null, null, 6, null), false, null, callback, 110, null);
            return;
        }
        activityContext.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.base.helper.Xad7syi
            @Override // java.lang.Runnable
            public final void run() {
                MTSDKInteractor.ydGaB1bU();
            }
        });
        String strOsx7Pl0E = net.one97.paytm.pluginupi.common.utils.ZTkvew3.osx7Pl0E(amount);
        String strFIz14cTt = TextUtils.isEmpty(str2) ? net.one97.paytm.pluginupi.common.utils.ZTkvew3.fIz14cTt() : str2;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = UhFXwfhx.pOWyalWZ.q1ORKN().vX83xAS8();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str4 = strFIz14cTt;
        objectRef.element = new MTSDKInteractor$getMPin$2(callback, activityContext, intRef, pspName, objectRef, verticalId, booleanRef, string, strOsx7Pl0E, str4, credType, payerVpa, payeeVpa, credBlock, lNd998w, str3, map, booleanRef2);
        rrOpSI(activityContext, str4, deviceIntegrityObserver, verticalId, System.currentTimeMillis(), 0L, 0L, 0L, pspName, (UpiPluginAuthHelper.MY3jR) objectRef.element, booleanRef.element, false, credType, callback);
    }

    public final void n84TFkA9(Context context, CommonPayDataModel model, Df.AAnYcst callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Ce.LNd998w.eszJ2B0a(context).oyaOvpOs(context, model, callback, verticalId);
    }

    public final void nyeBEo(Function3 function3) {
        net.one97.paytm.pluginupi.common.repository.MY3jR.zPJpxWz(m7KrVcu(), new LNd998w(function3), aXYSYCVY, eLbhX59K, null, 8, null);
    }

    public final void oqgjooY(Function0 clearCache, Function3 logRecovery, Function0 emitPulse, Function0 retryFetch) {
        Intrinsics.checkNotNullParameter(clearCache, "clearCache");
        Intrinsics.checkNotNullParameter(logRecovery, "logRecovery");
        Intrinsics.checkNotNullParameter(emitPulse, "emitPulse");
        Intrinsics.checkNotNullParameter(retryFetch, "retryFetch");
        logRecovery.invoke("CL trust recovery eligible error, attempting recovery", "mpin_trust_recovery_attempt", null);
        clearCache.invoke();
        emitPulse.invoke();
        retryFetch.invoke();
    }

    public final void oyaOvpOs(Context context, CommonPayDataModel model, Df.AAnYcst callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Ce.LNd998w.eszJ2B0a(context).yxejkub(context, model, callback, verticalId);
    }

    public final void rJCQt16(Activity activityContext, String pspName, String txnId, CJRCommonNetworkCall.VerticalId verticalId, DeviceIntegrityObserver deviceIntegrityObserver, boolean z10, Function7 callback) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = verticalId.value;
        rrOpSI(activityContext, txnId, deviceIntegrityObserver, verticalId, System.currentTimeMillis(), 0L, 0L, 0L, pspName, new AAnYcst(z10, callback, activityContext), false, false, null, callback);
    }

    public final void rrOpSI(final Activity activityContext, String str, DeviceIntegrityObserver deviceIntegrityObserver, final CJRCommonNetworkCall.VerticalId verticalId, long j10, long j11, long j12, long j13, String pspName, UpiPluginAuthHelper.MY3jR mY3jR, boolean z10, boolean z11, net.one97.paytm.pluginupi.common.utils.NUIvmoc nUIvmoc, final Function7 callback) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(pspName, "pspName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.f4bPf(new net.one97.paytm.pluginupi.common.utils.JQAVH.LNd998w((PaytmActivity) activityContext, verticalId, str, deviceIntegrityObserver, CJRPGTransactionRequestUtils.PAYER_UPI_MPIN, ivfTYNl, osx7Pl0E, j10, j11, j12, j13, z10, z11, null, nUIvmoc, new Function5() { // from class: net.one97.paytm.moneytransfer.base.helper.MHwrO
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return MTSDKInteractor.hOK23P5(activityContext, verticalId, (String) obj, ((Long) obj2).longValue(), ((Long) obj3).longValue(), ((Long) obj4).longValue(), ((Boolean) obj5).booleanValue());
            }
        }, new Function1() { // from class: net.one97.paytm.moneytransfer.base.helper.DuA2vx
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MTSDKInteractor.yiLiUsMh((Exception) obj);
            }
        }, new Function2() { // from class: net.one97.paytm.moneytransfer.base.helper.ArqY6z
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return MTSDKInteractor.gOqrBax(callback, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj, ((Boolean) obj2).booleanValue());
            }
        }, 8192, null), new W7Cnq5(activityContext, pspName, mY3jR, verticalId, callback));
    }

    public final void sMxPLer(Context context, p230hf.AAnYcst request, Df.RFQ3AA8 callback, CJRCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Ce.LNd998w.eszJ2B0a(context).mTWLV(context, request, callback, verticalId);
    }

    public final String sVizei() {
        return aXYSYCVY;
    }

    public final void wtGiK9b(Context context, kotlinx.coroutines.QLaNltKD qLaNltKD, CJRCommonNetworkCall.VerticalId verticalId, String screenName, String txnId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        if (qLaNltKD == null) {
            qLaNltKD = kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY());
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new N1vNRFSd(txnId, screenName, context, verticalId, null), 3, null);
    }

    public final Map z3luKc(boolean z10, boolean z11, boolean z12, String str, boolean z13) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("success", Boolean.valueOf(z10));
            linkedHashMap.put("forgetMPinCase", Boolean.valueOf(z11));
            linkedHashMap.put("suppressError", Boolean.valueOf(z12));
            if (str != null) {
                linkedHashMap.put(Ae.AAnYcst.EnumC0002AAnYcst.INITIAL.getType(), str);
            }
            linkedHashMap.put("isBioAuthFlow", Boolean.valueOf(z13));
            String strOFBLnx7 = net.one97.paytm.pluginupi.common.utils.JQAVH.eszJ2B0a.oFBLnx7();
            if (strOFBLnx7 != null) {
                linkedHashMap.put("integrityChecksJson", strOFBLnx7);
            }
            if (linkedHashMap.isEmpty()) {
                return null;
            }
            return linkedHashMap;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public final void eImdmIyv(Context context, p332kp.MY3jR txnCheckStatusApiData, CJRCommonNetworkCall.VerticalId verticalId, ip.MY3jR.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(txnCheckStatusApiData, "txnCheckStatusApiData");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(aAnYcst, zkhTrzmEWKTQ.SXXncGz);
        Rn.MY3jR.eLbhX59K(context).d3penA(txnCheckStatusApiData, verticalId, aAnYcst);
    }
}
