package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.PBNetworkVolley;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TDJqxgsH implements KFGW4MXH {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static TDJqxgsH zPJpxWz;
    public final String aXYSYCVY;
    public final long dUI84;
    public final Activity eLbhX59K;
    public final Context eszJ2B0a;
    public final int ivfTYNl;
    public int oZ7qYn;
    public final int osx7Pl0E;
    public RkdvoZ zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBNetworkCommonApiListener {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ DuP75 njNibPNp;
        public final /* synthetic */ TDJqxgsH vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        public AAnYcst(DuP75 duP75, TDJqxgsH tDJqxgsH, boolean z10, String str, String str2) {
            this.njNibPNp = duP75;
            this.vo5p9AUA = tDJqxgsH;
            this.gmzPK = z10;
            this.zYD7SXW6 = str;
            this.xINpNt2d = str2;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            PBOrderSummary pBOrderSummary = (PBOrderSummary) pBNetworkDataModel;
            if (pBOrderSummary == null || pBOrderSummary.getOrderedCartList() == null || pBOrderSummary.getOrderedCartList().size() <= 0) {
                return;
            }
            int orderStatus = pBOrderSummary.getOrderStatus();
            String itemStatus = pBOrderSummary.getOrderedCartList().get(0).getItemStatus();
            Intrinsics.checkNotNullExpressionValue(itemStatus, "getItemStatus(...)");
            if (2 != orderStatus) {
                if (1 == orderStatus || 3 == orderStatus) {
                    this.vo5p9AUA.wtGiK9b(pBOrderSummary, this.gmzPK, this.njNibPNp, this.zYD7SXW6, this.xINpNt2d);
                    return;
                }
                if (4 == orderStatus || 8 == orderStatus) {
                    this.njNibPNp.onSuccess(pBNetworkDataModel);
                    return;
                } else if (5 == orderStatus) {
                    this.vo5p9AUA.wtGiK9b(pBOrderSummary, this.gmzPK, this.njNibPNp, this.zYD7SXW6, this.xINpNt2d);
                    return;
                } else {
                    this.vo5p9AUA.wtGiK9b(pBOrderSummary, this.gmzPK, this.njNibPNp, this.zYD7SXW6, this.xINpNt2d);
                    return;
                }
            }
            if (StringsKt.equals(itemStatus, p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL, true) || StringsKt.equals(itemStatus, "7", true)) {
                this.njNibPNp.onSuccess(pBNetworkDataModel);
                return;
            }
            if (StringsKt.equals(itemStatus, "2", true) || StringsKt.equals(itemStatus, "5", true) || StringsKt.equals(itemStatus, "15", true)) {
                this.vo5p9AUA.wtGiK9b(pBOrderSummary, this.gmzPK, this.njNibPNp, this.zYD7SXW6, this.xINpNt2d);
            } else if (StringsKt.equals(itemStatus, "6", true) || StringsKt.equals(itemStatus, "8", true) || StringsKt.equals(itemStatus, "18", true)) {
                this.njNibPNp.onSuccess(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public LNd998w(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized TDJqxgsH eszJ2B0a(Context context, Activity activity) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (TDJqxgsH.zPJpxWz == null) {
                    TDJqxgsH.zPJpxWz = new TDJqxgsH(context, activity, null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return TDJqxgsH.zPJpxWz;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public N1vNRFSd(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PBNetworkCommonApiListener {
        public final /* synthetic */ DuP75 njNibPNp;

        public RFQ3AA8(DuP75 duP75) {
            this.njNibPNp = duP75;
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            this.njNibPNp.onError(pBNetworkCustomError);
        }

        @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
        public void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
            this.njNibPNp.onSuccess(pBNetworkDataModel);
        }
    }

    public /* synthetic */ TDJqxgsH(Context context, Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, activity);
    }

    public static final void fk0tr(TDJqxgsH tDJqxgsH, DuP75 duP75, String str, String str2, boolean z10) {
        tDJqxgsH.uTIfLNK0(duP75, str, str2, z10);
    }

    @Override // com.paytmbank.walletnew.ITZxuzlB
    public void a(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        PBNetworkVolley.getRequestQueue(this.eszJ2B0a).cancelAll(tag);
        zPJpxWz = null;
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void mK94T(DuP75 callback, String tag) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(tag, "tag");
        try {
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM("check_user_balance_service");
            if (stringfromGTM != null && URLUtil.isValidUrl(stringfromGTM)) {
                String strAXYSYCVY = p497q7.Lx1jI.aXYSYCVY(this.eszJ2B0a, stringfromGTM);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("request", new JSONObject().put("isDetailInfo", "YES"));
                HashMap map = new HashMap();
                String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
                if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                    map.put("ssotoken", strRjljd6i);
                    map.put("Accept-Encoding", "gzip");
                    p497q7.Lx1jI.cSLNcU("PVN", "SSO Token :: " + p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
                    if (!p497q7.Lx1jI.eGN7m5(this.eLbhX59K)) {
                        PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                        pBNetworkCustomError.setmAlertTitle("No Internet");
                        pBNetworkCustomError.setAlertMessage("You are not connected to internet");
                        callback.onError(pBNetworkCustomError);
                        return;
                    }
                    PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new RFQ3AA8(callback)).setUrl(strAXYSYCVY).setContext(this.eszJ2B0a).setRequestHeaders(map).setRequestBody(jSONObject.toString()).setScreenName(AddMoneyConstants.BANK_WALLET + this.eszJ2B0a.getClass().getSimpleName()).setModel(new NTSBUX()).setVolleyCacheKey(AddMoneyConstants.CJRCASHWALLET_KEY).build();
                    Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
                    pBCommonNetworkCallBuild.performNetworkRequest();
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void q1ORKN(DuP75 callback, String tag, double d10, String destinationPhoneNumber, boolean z10) {
        String strRjljd6i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(destinationPhoneNumber, "destinationPhoneNumber");
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM("walletLimitV2");
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = companion.getAddMoneyListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("addMoneyDestination", AddMoneyConstants.ADD_MONEY_DESTINATION_GV);
            jSONObject2.put("amount", d10);
            if (z10) {
                jSONObject2.put("walletOperationType", "ADD_MONEY");
            } else {
                jSONObject2.put("walletOperationType", "GIFT_GV");
                jSONObject2.put("targetPhoneNo", destinationPhoneNumber);
            }
            jSONObject.put("request", jSONObject2);
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", AddMoneyConstants.OPERATION_TYPE);
            jSONObject.put("channel", "MP-ANDROID");
        } catch (JSONException e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
        new HashMap().put(B30G8P1C.eszJ2B0a.eszJ2B0a(), this.eLbhX59K.getClass().getSimpleName());
        if (p497q7.Lx1jI.eGN7m5(this.eLbhX59K)) {
            PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.aXYSYCVY().eszJ2B0a(new N1vNRFSd(callback)).setUrl(stringfromGTM).setRequestHeaders(map).setRequestBody(jSONObject.toString()).setScreenName(AddMoneyConstants.BANK_WALLET + this.eLbhX59K.getClass().getSimpleName()).setModel(new LvBO3W5A()).build();
            Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
            pBCommonNetworkCallBuild.performNetworkRequest();
        }
    }

    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void uTIfLNK0(DuP75 callback, String tag, String orderId, boolean z10) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        String str = p497q7.Lx1jI.ivfTYNl(this.eszJ2B0a, AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getStringfromGTM("orderdetail") + orderId) + p497q7.SFMiYa.ORDER_HISTORY_URL;
        com.paytmbank.walletnew.utilitycommon.LNd998w lNd998w = com.paytmbank.walletnew.utilitycommon.LNd998w.eszJ2B0a;
        String strEszJ2B0a = lNd998w.eszJ2B0a(lNd998w.aXYSYCVY(str));
        if (!p497q7.Lx1jI.eGN7m5(this.eLbhX59K)) {
            PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
            pBNetworkCustomError.setmAlertTitle("No Internet");
            pBNetworkCustomError.setAlertMessage("You are not connected to internet");
            callback.onError(pBNetworkCustomError);
            return;
        }
        PBCommonNetworkCall pBCommonNetworkCallBuild = XpQK7.eszJ2B0a.eszJ2B0a().eszJ2B0a(new AAnYcst(callback, this, z10, tag, orderId)).setUrl(strEszJ2B0a).setContext(this.eszJ2B0a).setScreenName(AddMoneyConstants.BANK_WALLET + this.eszJ2B0a.getClass().getSimpleName()).setModel(new PBOrderSummary()).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        this.oZ7qYn = this.oZ7qYn + 1;
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void wtGiK9b(PBNetworkDataModel pBNetworkDataModel, final boolean z10, final DuP75 duP75, final String str, final String str2) {
        if (!z10) {
            duP75.onSuccess(pBNetworkDataModel);
        } else if (this.oZ7qYn > this.ivfTYNl) {
            duP75.onSuccess(pBNetworkDataModel);
        } else {
            new Handler().postDelayed(new Runnable() { // from class: com.paytmbank.walletnew.AHV85OS
                @Override // java.lang.Runnable
                public final void run() {
                    TDJqxgsH.fk0tr(this.njNibPNp, duP75, str, str2, z10);
                }
            }, this.dUI84);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.paytmbank.walletnew.KFGW4MXH
    public void yxejkub(DuP75 callback, String phoneNo, String tag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(phoneNo, "phoneNo");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.zDWsfFRp = new RkdvoZ(this.eszJ2B0a);
        new HashMap().put(B30G8P1C.eszJ2B0a.eszJ2B0a(), this.eszJ2B0a.getClass().getSimpleName());
        if (!p497q7.Lx1jI.eGN7m5(this.eszJ2B0a)) {
            Context context = this.eszJ2B0a;
            p497q7.Lx1jI.iu8f9oI(context, context.getResources().getString(KOcix7AQ.no_connection), this.eszJ2B0a.getResources().getString(KOcix7AQ.no_internet));
            return;
        }
        PBCommonNetworkCallBuilder paytmBankCommonApiListener = XpQK7.eszJ2B0a.eszJ2B0a().setPaytmBankCommonApiListener(new LNd998w(callback));
        RkdvoZ rkdvoZ = this.zDWsfFRp;
        PBCommonNetworkCallBuilder screenName = paytmBankCommonApiListener.setUrl(rkdvoZ != null ? rkdvoZ.aXYSYCVY(phoneNo) : null).setContext(this.eszJ2B0a).setModel(new BgOcqi()).setScreenName(AddMoneyConstants.BANK_WALLET + this.eszJ2B0a.getClass().getSimpleName());
        RkdvoZ rkdvoZ2 = this.zDWsfFRp;
        PBCommonNetworkCall pBCommonNetworkCallBuild = screenName.setRequestHeaders(rkdvoZ2 != null ? rkdvoZ2.eszJ2B0a(phoneNo) : null).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public TDJqxgsH(Context context, Activity activity) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = TDJqxgsH.class.getSimpleName();
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        this.ivfTYNl = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.ADDMONEY_TOTAL_POLLING);
        int intfromGTM = companion.getAddMoneyListener().getIntfromGTM(AddMoneyGTMConstants.ADDMONEY_POLLING_GAP_IN_SECONDS);
        this.osx7Pl0E = intfromGTM;
        this.dUI84 = TimeUnit.SECONDS.toMillis(intfromGTM);
        this.eLbhX59K = activity;
        this.oZ7qYn = 0;
    }
}
