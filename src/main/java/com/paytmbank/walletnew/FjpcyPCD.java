package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.beans.CJRP2BStatus;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.passbook.utility.PassbookType;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FjpcyPCD extends AL02fFI {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final Activity aXYSYCVY;
    public String eLbhX59K;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements SKLHgO6 {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (i10 == 401) {
                IMjdbpj iMjdbpj = FjpcyPCD.this.eszJ2B0a;
                Intrinsics.checkNotNull(iMjdbpj);
                ((BcXKTU) iMjdbpj).onSSOTokenError(pBNetworkCustomError);
            }
            IMjdbpj iMjdbpj2 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((BcXKTU) iMjdbpj2).hideLoader();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements SKLHgO6 {
        public GU39Hcg() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (i10 == 401) {
                IMjdbpj iMjdbpj = FjpcyPCD.this.eszJ2B0a;
                Intrinsics.checkNotNull(iMjdbpj);
                ((BcXKTU) iMjdbpj).onSSOTokenError(pBNetworkCustomError);
            }
            IMjdbpj iMjdbpj2 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((BcXKTU) iMjdbpj2).hideLoader();
            IMjdbpj iMjdbpj3 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj3);
            ((BcXKTU) iMjdbpj3).onPostPaidResponseEroor(pBNetworkCustomError);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements HQRREN {
        public LNd998w() {
        }

        @Override // com.paytmbank.walletnew.HQRREN
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResponse(PBNetworkDataModel pBNetworkDataModel) {
            IMjdbpj iMjdbpj = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj);
            ((BcXKTU) iMjdbpj).hideSendMoneyLoader();
            if (pBNetworkDataModel instanceof CJRP2BStatus) {
                IMjdbpj iMjdbpj2 = FjpcyPCD.this.eszJ2B0a;
                Intrinsics.checkNotNull(iMjdbpj2);
                ((BcXKTU) iMjdbpj2).onP2BStatusREsponse(pBNetworkDataModel);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JWMyM aXYSYCVY(Context context, String str, HQRREN hqrren, SKLHgO6 sKLHgO6, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str2) {
            HashMap map = new HashMap();
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = "Authorization".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map.put(lowerCase, p497q7.VVpVRy.zDWsfFRp(context));
            map.put("Content-Type", "application/json");
            map.put("channel", "B2C_ANDROID");
            return new JWMyM(NaInibRC.rjljd6i().jAM6dcNA(), hqrren, sKLHgO6, new NKFpu(), map, verticalId, userFacing, str2);
        }

        public final JWMyM eszJ2B0a(Context context, HQRREN hqrren, SKLHgO6 sKLHgO6, PBCommonNetworkCall.VerticalId verticalId, PBCommonNetworkCall.UserFacing userFacing, String str) {
            Intrinsics.checkNotNullParameter(userFacing, "userFacing");
            HashMap map = new HashMap();
            map.put("User-Token", p497q7.VVpVRy.zDWsfFRp(context));
            map.put("Content-Type", "application/json");
            map.put("channel", "B2C_ANDROID");
            return new JWMyM(p497q7.Lx1jI.aXYSYCVY(context, NaInibRC.rjljd6i().yxejkub()), hqrren, sKLHgO6, new TEyEX(), map, verticalId, userFacing, str);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements SKLHgO6 {
        public N1vNRFSd() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            IMjdbpj iMjdbpj = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj);
            ((BcXKTU) iMjdbpj).hideSendMoneyLoader();
            IMjdbpj iMjdbpj2 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((BcXKTU) iMjdbpj2).onP2BStatusResponseError(pBNetworkCustomError);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements SKLHgO6 {
        public RFQ3AA8() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (i10 == 401 || i10 == 403 || i10 == 410) {
                IMjdbpj iMjdbpj = FjpcyPCD.this.eszJ2B0a;
                Intrinsics.checkNotNull(iMjdbpj);
                ((BcXKTU) iMjdbpj).onSSOTokenError(pBNetworkCustomError);
            }
            IMjdbpj iMjdbpj2 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((BcXKTU) iMjdbpj2).hideLoader();
            IMjdbpj iMjdbpj3 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj3);
            ((BcXKTU) iMjdbpj3).onRedeemGvResponseEroor(pBNetworkCustomError);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements SKLHgO6 {
        public W7Cnq5() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (i10 == 401) {
                IMjdbpj iMjdbpj = FjpcyPCD.this.eszJ2B0a;
                Intrinsics.checkNotNull(iMjdbpj);
                ((BcXKTU) iMjdbpj).onSSOTokenError(pBNetworkCustomError);
            }
            IMjdbpj iMjdbpj2 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((BcXKTU) iMjdbpj2).hideLoader();
            IMjdbpj iMjdbpj3 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj3);
            ((BcXKTU) iMjdbpj3).onCashApiResponseEroor(pBNetworkCustomError);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements SKLHgO6 {
        public XbU7b() {
        }

        @Override // com.paytmbank.walletnew.SKLHgO6
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (i10 == 401) {
                IMjdbpj iMjdbpj = FjpcyPCD.this.eszJ2B0a;
                Intrinsics.checkNotNull(iMjdbpj);
                ((BcXKTU) iMjdbpj).onSSOTokenError(pBNetworkCustomError);
            }
            IMjdbpj iMjdbpj2 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((BcXKTU) iMjdbpj2).hideLoader();
            IMjdbpj iMjdbpj3 = FjpcyPCD.this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj3);
            ((BcXKTU) iMjdbpj3).onBankSummryResponseEroor(pBNetworkCustomError);
        }
    }

    public FjpcyPCD(BcXKTU bcXKTU, Activity activity) {
        super(bcXKTU);
        this.aXYSYCVY = activity;
    }

    public static final void ivfTYNl(FjpcyPCD fjpcyPCD, QnMESw qnMESw, PBNetworkDataModel pBNetworkDataModel) {
        Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.passbook.beans.CustProductList");
        TEyEX tEyEX = (TEyEX) pBNetworkDataModel;
        if (!TextUtils.isEmpty(tEyEX.b())) {
            IMjdbpj iMjdbpj = fjpcyPCD.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj);
            ((BcXKTU) iMjdbpj).hideLoader();
            p497q7.Lx1jI.iu8f9oI(fjpcyPCD.aXYSYCVY, qnMESw.a().getString(KOcix7AQ.wallet_passbook_error), tEyEX.b());
            return;
        }
        if (!Intrinsics.areEqual("ISSUED", tEyEX.e())) {
            IMjdbpj iMjdbpj2 = fjpcyPCD.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj2);
            ((BcXKTU) iMjdbpj2).onSavingAccountNotIssued();
            return;
        }
        IMjdbpj iMjdbpj3 = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj3);
        ((BcXKTU) iMjdbpj3).hideLoader();
        String strC = tEyEX.c();
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        IMjdbpj iMjdbpj4 = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj4);
        ((BcXKTU) iMjdbpj4).onSetBalanceCheck(strC);
        if (TEyEX.a(tEyEX)) {
            IMjdbpj iMjdbpj5 = fjpcyPCD.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj5);
            ((BcXKTU) iMjdbpj5).updateSavingAccBlockView(tEyEX.a());
        }
    }

    public static final void oZ7qYn(FjpcyPCD fjpcyPCD, PBNetworkDataModel pBNetworkDataModel) {
        IMjdbpj iMjdbpj = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((BcXKTU) iMjdbpj).hideLoader();
        IMjdbpj iMjdbpj2 = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj2);
        ((BcXKTU) iMjdbpj2).onBankSummryApiResponse(pBNetworkDataModel);
    }

    public static final void q1ORKN(FjpcyPCD fjpcyPCD, PBNetworkDataModel pBNetworkDataModel) {
        IMjdbpj iMjdbpj = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((BcXKTU) iMjdbpj).hideLoader();
        IMjdbpj iMjdbpj2 = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj2);
        ((BcXKTU) iMjdbpj2).onPostPaidApiResponse(pBNetworkDataModel);
    }

    public static final void zDWsfFRp(FjpcyPCD fjpcyPCD, PBNetworkDataModel pBNetworkDataModel) {
        IMjdbpj iMjdbpj = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((BcXKTU) iMjdbpj).onRedeemGvResponse(pBNetworkDataModel);
    }

    public static final void zPJpxWz(FjpcyPCD fjpcyPCD, PBNetworkDataModel pBNetworkDataModel) {
        IMjdbpj iMjdbpj = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((BcXKTU) iMjdbpj).hideLoader();
        IMjdbpj iMjdbpj2 = fjpcyPCD.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj2);
        ((BcXKTU) iMjdbpj2).onCashWalletApiResponse(pBNetworkDataModel);
    }

    public void aXYSYCVY() {
        Activity activity = this.aXYSYCVY;
        if (activity == null || !(activity instanceof PassbookSubwalletActivity)) {
            return;
        }
        final QnMESw qnMESw = new QnMESw(activity);
        if (qnMESw.b()) {
            IMjdbpj iMjdbpj = this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj);
            ((BcXKTU) iMjdbpj).showLoader();
            HTkVBZ3.eszJ2B0a(this.aXYSYCVY).aXYSYCVY(ivfTYNl.eszJ2B0a(this.aXYSYCVY, new HQRREN() { // from class: com.paytmbank.walletnew.Mxizm49z
                @Override // com.paytmbank.walletnew.HQRREN
                public final void onResponse(Object obj) {
                    FjpcyPCD.ivfTYNl(this.njNibPNp, qnMESw, (PBNetworkDataModel) obj);
                }
            }, new AAnYcst(), PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, FjpcyPCD.class.getSimpleName()));
        }
    }

    public void dUI84() {
        String strRjljd6i;
        String strDUI84 = NaInibRC.rjljd6i().dUI84();
        HashMap map = new HashMap();
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        if (bankSSOToken == null || (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) == null) {
            return;
        }
        map.put("ssotoken", strRjljd6i);
        map.put("Content-Type", "application/json");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("ppiType", AddMoneyConstants.ADD_MONEY_DESTINATION_GV);
            jSONObject2.put("ppiStatus", "UNCLAIMED");
            jSONObject.put("request", jSONObject2);
            jSONObject.put("metadata", "Testing");
            jSONObject.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            jSONObject.put("platformName", "PayTM");
            jSONObject.put("operationType", "SALES_TO_USER_CREDIT");
        } catch (JSONException unused) {
        }
        MwFCYRl mwFCYRl = new MwFCYRl(strDUI84, new HQRREN() { // from class: com.paytmbank.walletnew.PEHS84h
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                FjpcyPCD.zDWsfFRp(this.njNibPNp, (PBNetworkDataModel) obj);
            }
        }, new RFQ3AA8(), new ZTg5voY(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, PassbookSubwalletActivity.class.getName());
        if (p497q7.Lx1jI.eGN7m5(this.aXYSYCVY)) {
            HTkVBZ3.zDWsfFRp(mwFCYRl);
        }
    }

    public final void eLbhX59K(int i10) {
        if (i10 == PassbookType.SAVINGS_ACCOUNT.getValue()) {
            p497q7.Lx1jI.uYRSwDm(this.aXYSYCVY);
        }
    }

    public void osx7Pl0E(String str) {
        Activity activity = this.aXYSYCVY;
        if (activity != null && (activity instanceof PassbookSubwalletActivity) && p497q7.Lx1jI.eGN7m5(activity)) {
            IMjdbpj iMjdbpj = this.eszJ2B0a;
            Intrinsics.checkNotNull(iMjdbpj);
            ((BcXKTU) iMjdbpj).showLoader();
            HTkVBZ3.eszJ2B0a(((PassbookSubwalletActivity) this.aXYSYCVY).getApplicationContext()).aXYSYCVY(ivfTYNl.aXYSYCVY(this.aXYSYCVY, str, new HQRREN() { // from class: com.paytmbank.walletnew.AM305
                @Override // com.paytmbank.walletnew.HQRREN
                public final void onResponse(Object obj) {
                    FjpcyPCD.oZ7qYn(this.njNibPNp, (PBNetworkDataModel) obj);
                }
            }, new XbU7b(), PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, FjpcyPCD.class.getSimpleName()));
        }
    }

    public void qLLw0g() {
        IMjdbpj iMjdbpj = this.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((BcXKTU) iMjdbpj).loadWalletFragment();
    }

    public Unit rjljd6i() {
        IMjdbpj iMjdbpj = this.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((BcXKTU) iMjdbpj).showSendMoneyLoader();
        U8IuGi0.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, new LNd998w(), new N1vNRFSd());
        return Unit.INSTANCE;
    }

    public void uTIfLNK0() {
        String strRjljd6i;
        Activity activity = this.aXYSYCVY;
        if (activity == null || !(activity instanceof PassbookSubwalletActivity)) {
            return;
        }
        try {
            String strZDWsfFRp = NaInibRC.rjljd6i().zDWsfFRp();
            this.eLbhX59K = strZDWsfFRp;
            if (strZDWsfFRp != null && URLUtil.isValidUrl(strZDWsfFRp)) {
                this.eLbhX59K = p497q7.Lx1jI.aXYSYCVY(this.aXYSYCVY, this.eLbhX59K);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("request", new JSONObject().put("isDetailInfo", "YES"));
                HashMap map = new HashMap();
                String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
                if (bankSSOToken != null && (strRjljd6i = com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken)) != null) {
                    map.put("ssotoken", strRjljd6i);
                    map.put("Accept-Encoding", "gzip");
                    p497q7.Lx1jI.cSLNcU("PVN", "SSO Token :: " + p497q7.VVpVRy.zDWsfFRp(this.aXYSYCVY));
                    if (p497q7.Lx1jI.eGN7m5(this.aXYSYCVY)) {
                        IMjdbpj iMjdbpj = this.eszJ2B0a;
                        Intrinsics.checkNotNull(iMjdbpj);
                        ((BcXKTU) iMjdbpj).showLoader();
                        HTkVBZ3.eszJ2B0a(this.aXYSYCVY).aXYSYCVY(new MwFCYRl(this.eLbhX59K, new HQRREN() { // from class: com.paytmbank.walletnew.Jgaqro
                            @Override // com.paytmbank.walletnew.HQRREN
                            public final void onResponse(Object obj) {
                                FjpcyPCD.zPJpxWz(this.njNibPNp, (PBNetworkDataModel) obj);
                            }
                        }, new W7Cnq5(), new FgkUs1(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, Nk7OP.class.getName()));
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public void uYRSwDm() {
        Activity activity = this.aXYSYCVY;
        if (activity == null || !(activity instanceof PassbookSubwalletActivity)) {
            return;
        }
        String strRtsRj = NaInibRC.rjljd6i().rtsRj();
        if (TextUtils.isEmpty(strRtsRj) || !URLUtil.isValidUrl(strRtsRj)) {
            return;
        }
        this.zDWsfFRp = Uri.parse(strRtsRj).buildUpon().appendQueryParameter("fetch_type", "ACCOUNTS").appendQueryParameter("channel", SDKConstants.OS_TYPE).appendQueryParameter("version", "2").appendQueryParameter("site_id", "1").appendQueryParameter("child_site_id", "1").build().toString();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("sso_token", p497q7.VVpVRy.zDWsfFRp(this.aXYSYCVY));
        HTkVBZ3.eszJ2B0a(this.aXYSYCVY).aXYSYCVY(new JWMyM(this.zDWsfFRp, new HQRREN() { // from class: com.paytmbank.walletnew.OKFkKs
            @Override // com.paytmbank.walletnew.HQRREN
            public final void onResponse(Object obj) {
                FjpcyPCD.q1ORKN(this.njNibPNp, (PBNetworkDataModel) obj);
            }
        }, new GU39Hcg(), new WhHljYR(), map, null, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.USER_FACING, FjpcyPCD.class.getName()));
    }

    public void yxejkub() {
        IMjdbpj iMjdbpj = this.eszJ2B0a;
        Intrinsics.checkNotNull(iMjdbpj);
        ((BcXKTU) iMjdbpj).onSetToolbar();
    }

    public void mTWLV() {
    }

    public void rJCQt16() {
    }
}
