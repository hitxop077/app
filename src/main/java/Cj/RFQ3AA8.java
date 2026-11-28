package Cj;

import Ej.CheckBalanceResponseDetails;
import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.GU39Hcg;
import net.one97.paytm.pluginupi.checkbalance.UPICheckBalanceHelper;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final String q1ORKN;
    public final net.one97.paytm.pluginupi.AAnYcst aXYSYCVY;
    public final Function1 dUI84;
    public final UPICheckBalanceWrapper.UPICheckBalanceListener eLbhX59K;
    public final Activity eszJ2B0a;
    public final Dj.MY3jR ivfTYNl;
    public final String oZ7qYn;
    public final Function0 osx7Pl0E;
    public final String rjljd6i;
    public final net.one97.paytm.pluginupi.common.repository.MY3jR zDWsfFRp;
    public static final MY3jR zPJpxWz = new MY3jR(null);
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ UpiSinglePspBankAccount aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public AAnYcst(UpiSinglePspBankAccount upiSinglePspBankAccount, String str) {
            this.aXYSYCVY = upiSinglePspBankAccount;
            this.eLbhX59K = str;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            RFQ3AA8.this.eLbhX59K.onRequestEnd();
            if (!(sFMiYa instanceof CheckBalanceResponseDetails)) {
                RFQ3AA8.this.jAM6dcNA(null, "", this.aXYSYCVY, this.eLbhX59K);
                return;
            }
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = RFQ3AA8.this.eLbhX59K;
            CheckBalanceResponseDetails checkBalanceResponseDetails = (CheckBalanceResponseDetails) sFMiYa;
            String totalBal = checkBalanceResponseDetails.getTotalBal();
            String availableBalance = checkBalanceResponseDetails.getAvailableBalance();
            String accountType = this.aXYSYCVY.getAccountType();
            uPICheckBalanceListener.onFetchBalanceSuccess(totalBal, availableBalance, accountType != null ? accountType : "");
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            RFQ3AA8.this.eLbhX59K.onRequestEnd();
            RFQ3AA8.this.jAM6dcNA(n1vNRFSd, n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null, this.aXYSYCVY, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Zj.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ UpiSinglePspBankAccount eLbhX59K;
        public final /* synthetic */ String zDWsfFRp;

        public LNd998w(String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2) {
            this.aXYSYCVY = str;
            this.eLbhX59K = upiSinglePspBankAccount;
            this.zDWsfFRp = str2;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            RFQ3AA8.this.rtsRj(this.aXYSYCVY, this.eLbhX59K, "", debError, "Failure");
            RFQ3AA8.this.uYRSwDm();
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            if (z10) {
                RFQ3AA8.oyaOvpOs(RFQ3AA8.this, this.aXYSYCVY, this.eLbhX59K, null, null, "Success", 12, null);
                RFQ3AA8.this.dUI84.invoke(this.zDWsfFRp);
            } else {
                RFQ3AA8.this.rtsRj(this.aXYSYCVY, this.eLbhX59K, "", "NA", "Failure");
                RFQ3AA8.this.uYRSwDm();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: Cj.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0021RFQ3AA8 implements JQAVH {
        public final /* synthetic */ RFQ3AA8 aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ String zDWsfFRp;

        public C0021RFQ3AA8(String str, RFQ3AA8 rfq3aa8, String str2, String str3, String str4) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = str2;
            this.zDWsfFRp = str3;
            this.ivfTYNl = str4;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            UpiRespDetails upiRespDetails;
            UpiProfileDetail upiProfileDetail;
            UpiSinglePspBankAccount singlePspInstrumentByAccRefId = null;
            UpiMultiPspProfileResponse upiMultiPspProfileResponse = sFMiYa instanceof UpiMultiPspProfileResponse ? (UpiMultiPspProfileResponse) sFMiYa : null;
            if (upiMultiPspProfileResponse != null && (upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails()) != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null) {
                singlePspInstrumentByAccRefId = upiProfileDetail.getSinglePspInstrumentByAccRefId(this.eszJ2B0a);
            }
            if (singlePspInstrumentByAccRefId == null) {
                this.aXYSYCVY.uYRSwDm();
                return;
            }
            Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
            if (!StringsKt.isBlank(this.eLbhX59K)) {
                n1vNRFSd.setMpin(this.eLbhX59K);
            }
            String str = this.zDWsfFRp;
            if (str != null && !StringsKt.isBlank(str)) {
                n1vNRFSd.setBioAuthCred(this.zDWsfFRp);
            }
            this.aXYSYCVY.mTWLV(n1vNRFSd, this.ivfTYNl, singlePspInstrumentByAccRefId, this.eszJ2B0a);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            this.aXYSYCVY.uYRSwDm();
        }
    }

    static {
        String name = UPICheckBalanceHelper.MY3jR.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        q1ORKN = name;
    }

    public RFQ3AA8(Activity context, net.one97.paytm.pluginupi.AAnYcst aAnYcst, UPICheckBalanceWrapper.UPICheckBalanceListener callback, net.one97.paytm.pluginupi.common.repository.MY3jR commonRepository, Dj.MY3jR checkBalanceRepository, Function0 isNetworkAvailable, Function1 runExistingFlow) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(commonRepository, "commonRepository");
        Intrinsics.checkNotNullParameter(checkBalanceRepository, "checkBalanceRepository");
        Intrinsics.checkNotNullParameter(isNetworkAvailable, "isNetworkAvailable");
        Intrinsics.checkNotNullParameter(runExistingFlow, "runExistingFlow");
        this.eszJ2B0a = context;
        this.aXYSYCVY = aAnYcst;
        this.eLbhX59K = callback;
        this.zDWsfFRp = commonRepository;
        this.ivfTYNl = checkBalanceRepository;
        this.osx7Pl0E = isNetworkAvailable;
        this.dUI84 = runExistingFlow;
        String strZDWsfFRp = aAnYcst != null ? aAnYcst.zDWsfFRp() : null;
        this.oZ7qYn = strZDWsfFRp == null ? "" : strZDWsfFRp;
        String strEszJ2B0a = aAnYcst != null ? aAnYcst.eszJ2B0a() : null;
        String str = strEszJ2B0a != null ? strEszJ2B0a : "";
        this.rjljd6i = str.length() == 0 ? SDKConstants.GA_CHECK_BALANCE_ACTION : str;
    }

    public static final boolean eLbhX59K(Activity activity) {
        return Gyx10a.sVizei(activity);
    }

    public static /* synthetic */ void oyaOvpOs(RFQ3AA8 rfq3aa8, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        rfq3aa8.rtsRj(str, upiSinglePspBankAccount, str2, str3, str4);
    }

    public static final Unit zDWsfFRp(Activity activity, net.one97.paytm.pluginupi.AAnYcst aAnYcst, UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener, String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        GU39Hcg.eszJ2B0a.rjljd6i(accRefId, activity, Gyx10a.eszJ2B0a.z3luKc(), aAnYcst, uPICheckBalanceListener);
        return Unit.INSTANCE;
    }

    public final void jAM6dcNA(N1vNRFSd n1vNRFSd, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2) {
        if (str == null || str.length() == 0) {
            uYRSwDm();
            return;
        }
        if (Intrinsics.areEqual("ZM", str)) {
            uTIfLNK0(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN, qLLw0g(n1vNRFSd));
            return;
        }
        if (Intrinsics.areEqual("1006", str)) {
            this.zDWsfFRp.q1ORKN(false);
            n84TFkA9(upiSinglePspBankAccount, str2);
        } else {
            if (Intrinsics.areEqual("Z6", str)) {
                uTIfLNK0(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES, qLLw0g(n1vNRFSd));
                return;
            }
            if (!Gyx10a.ydGaB1bU(str)) {
                uTIfLNK0(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.UNABLE_TO_CHECK_BALANCE, qLLw0g(n1vNRFSd));
                return;
            }
            Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
            if (rfq3aa8Osx7Pl0E != null) {
                rfq3aa8Osx7Pl0E.mK94T(this.eszJ2B0a, new N1vNRFSd(), this.eszJ2B0a.getLocalClassName(), null, "");
            }
            uTIfLNK0(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.SESSION_TIMEOUT, qLLw0g(n1vNRFSd));
        }
    }

    public final void mTWLV(Ej.N1vNRFSd n1vNRFSd, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2) {
        this.eLbhX59K.onRequestStart();
        this.ivfTYNl.eszJ2B0a(str, n1vNRFSd, upiSinglePspBankAccount, new AAnYcst(upiSinglePspBankAccount, str2), q1ORKN, this.oZ7qYn);
    }

    public final void n84TFkA9(UpiSinglePspBankAccount upiSinglePspBankAccount, String str) {
        String pspName;
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        String str2 = pspName;
        Activity activity = this.eszJ2B0a;
        PaytmActivity paytmActivity = activity instanceof PaytmActivity ? (PaytmActivity) activity : null;
        if (paytmActivity == null) {
            uYRSwDm();
        } else {
            oyaOvpOs(this, str2, upiSinglePspBankAccount, null, null, "Invoked", 12, null);
            Zj.LNd998w.zDWsfFRp(paytmActivity, new LNd998w(str2, upiSinglePspBankAccount, str), false, true, this.rjljd6i, this.oZ7qYn, "checkbalance", "checkbalance", str2, null, null, 1536, null);
        }
    }

    public final HashMap q1ORKN(String str) {
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return MapsKt.hashMapOf(TuplesKt.to(lowerCase, "TPAP_UPI"), TuplesKt.to("screenName", this.oZ7qYn), TuplesKt.to("event_category", "upi_check_balance"), TuplesKt.to("event_action", str));
    }

    public final String qLLw0g(N1vNRFSd n1vNRFSd) {
        String alertMessage;
        if (n1vNRFSd != null && (alertMessage = n1vNRFSd.getAlertMessage()) != null) {
            return alertMessage;
        }
        String string = this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_check_balance_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void rJCQt16(String str, String str2, String str3, String str4) {
        this.zDWsfFRp.oZ7qYn(new C0021RFQ3AA8(str, this, str3, str4, str2), CJRConstants.UPI_CHECK_BALANCE, q1ORKN);
    }

    public final void rtsRj(String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, String str3, String str4) {
        HashMap mapQ1ORKN = q1ORKN("device_binding_status");
        mapQ1ORKN.put("event_label", str);
        String accountType = upiSinglePspBankAccount.getAccountType();
        if (accountType == null) {
            accountType = "";
        }
        mapQ1ORKN.put("event_label2", accountType);
        String ifsc = upiSinglePspBankAccount.getIfsc();
        mapQ1ORKN.put("event_label3", ifsc != null ? ifsc : "");
        mapQ1ORKN.put("event_label4", str4);
        if (str2 != null) {
            mapQ1ORKN.put("event_label5", str2);
        }
        if (str3 != null) {
            mapQ1ORKN.put("event_label6", str3);
        }
        Qq2TyU2J.eszJ2B0a.eLbhX59K(this.eszJ2B0a, mapQ1ORKN);
    }

    public final void uTIfLNK0(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum, String str) {
        this.eLbhX59K.onError(uPICheckBalanceErrorEnum);
        UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.eLbhX59K;
        if (uPICheckBalanceListener instanceof UPICheckBalanceWrapper.RFQ3AA8) {
            ((UPICheckBalanceWrapper.RFQ3AA8) uPICheckBalanceListener).w3z30k(new UPICheckBalanceWrapper.AAnYcst(uPICheckBalanceErrorEnum, str));
        }
    }

    public final void uYRSwDm() {
        UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
        String string = this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_check_balance_technical_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        uTIfLNK0(uPICheckBalanceErrorEnum, string);
    }

    public final void yxejkub(String accRefId, String requestId, String mpin, String str) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        boolean z10 = (StringsKt.isBlank(mpin) && (str == null || StringsKt.isBlank(str))) ? false : true;
        if (StringsKt.isBlank(accRefId)) {
            uYRSwDm();
            return;
        }
        if (StringsKt.isBlank(requestId) || !z10) {
            this.dUI84.invoke(accRefId);
            return;
        }
        if (((Boolean) this.osx7Pl0E.invoke()).booleanValue()) {
            rJCQt16(accRefId, requestId, mpin, str);
            return;
        }
        UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.NO_NETWORK;
        String string = this.eszJ2B0a.getString(p363lp.GU39Hcg.upi_check_balance_network_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        uTIfLNK0(uPICheckBalanceErrorEnum, string);
    }

    public /* synthetic */ RFQ3AA8(final Activity activity, final net.one97.paytm.pluginupi.AAnYcst aAnYcst, final UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener, net.one97.paytm.pluginupi.common.repository.MY3jR mY3jR, Dj.MY3jR mY3jR2, Function0 function0, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, aAnYcst, uPICheckBalanceListener, (i10 & 8) != 0 ? net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, activity, null, 2, null) : mY3jR, (i10 & 16) != 0 ? Dj.AAnYcst.aXYSYCVY.eszJ2B0a(activity) : mY3jR2, (i10 & 32) != 0 ? new Function0() { // from class: Cj.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RFQ3AA8.eLbhX59K(activity));
            }
        } : function0, (i10 & 64) != 0 ? new Function1() { // from class: Cj.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFQ3AA8.zDWsfFRp(activity, aAnYcst, uPICheckBalanceListener, (String) obj);
            }
        } : function1);
    }
}
