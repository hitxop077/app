package net.one97.paytm.pluginupi.checkbalance;

import Ej.CheckBalanceResponseDetails;
import Mj.UpiBankPspDetail;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiPspBindingDetails;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import Mj.UpiVpaDetails;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.checkbalance.UPICheckBalanceHelper;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.Gyx10a;
import net.one97.paytm.pluginupi.common.model.IMpOqqn;
import net.one97.paytm.pluginupi.common.model.ListKeyServiceData;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.UpiPluginListKeysResponse;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import org.json.JSONException;
import org.json.JSONObject;
import p363lp.GU39Hcg;
import p746yj.ItX6BnZf;
import p746yj.LksRT6;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class UPICheckBalanceHelper implements rk.W7Cnq5.XbU7b {
    public String bBHqyf;
    public String cOkM2;
    public String ca3iT;
    public Activity dNE3s;
    public String fdmP9GD;
    public UPICheckBalanceWrapper.UPICheckBalanceListener gmzPK;
    public Fragment i2VlO;
    public p539rk.W7Cnq5 njNibPNp;
    public int pz7TsV;
    public UpiSinglePspBankAccount sRtu3PUY;
    public Context vo5p9AUA;
    public String vskcqLTQ;
    public Dj.AAnYcst xINpNt2d;
    public String xnFvJEz;
    public net.one97.paytm.pluginupi.AAnYcst ytgMq;
    public net.one97.paytm.pluginupi.common.repository.N1vNRFSd zYD7SXW6;
    public RkdvoZ zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ UpiSinglePspBankAccount aXYSYCVY;

        public AAnYcst(UpiSinglePspBankAccount upiSinglePspBankAccount) {
            this.aXYSYCVY = upiSinglePspBankAccount;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            String serviceResponse;
            if (UPICheckBalanceHelper.this.jdF33N()) {
                if (!(sFMiYa instanceof UpiPluginListKeysResponse)) {
                    UPICheckBalanceHelper.this.z3luKc(new net.one97.paytm.pluginupi.common.network.N1vNRFSd());
                    return;
                }
                UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
                ListKeyServiceData respDetails = ((UpiPluginListKeysResponse) sFMiYa).getRespDetails();
                if (respDetails == null || (serviceResponse = respDetails.getServiceResponse()) == null) {
                    serviceResponse = "";
                }
                uPICheckBalanceHelper.c1pvtY(serviceResponse, this.aXYSYCVY);
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            if (UPICheckBalanceHelper.this.jdF33N()) {
                UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
                if (n1vNRFSd == null) {
                    n1vNRFSd = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                }
                uPICheckBalanceHelper.z3luKc(n1vNRFSd);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements JQAVH {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ UpiSinglePspBankAccount eLbhX59K;

        public LNd998w(String str, UpiSinglePspBankAccount upiSinglePspBankAccount) {
            this.aXYSYCVY = str;
            this.eLbhX59K = upiSinglePspBankAccount;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "fetchTokenForBalance success");
            if (!UPICheckBalanceHelper.this.jdF33N()) {
                UPICheckBalanceHelper.this.gmzPK.onRequestEnd();
                return;
            }
            if (!(sFMiYa instanceof IMpOqqn)) {
                UPICheckBalanceHelper.this.gmzPK.onRequestEnd();
                UPICheckBalanceHelper.this.gA0EO(null, "");
                return;
            }
            UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
            String str = this.aXYSYCVY;
            String upiToken = ((IMpOqqn) sFMiYa).getUpiToken();
            Intrinsics.checkNotNullExpressionValue(upiToken, "getUpiToken(...)");
            uPICheckBalanceHelper.eImdmIyv(str, upiToken, this.eLbhX59K);
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "fetchTokenForBalance onError");
            if (UPICheckBalanceHelper.this.jdF33N()) {
                UPICheckBalanceHelper.this.gmzPK.onRequestEnd();
                UPICheckBalanceHelper.this.gA0EO(n1vNRFSd, n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements JQAVH {
        public final /* synthetic */ String aXYSYCVY;

        public N1vNRFSd(String str) {
            this.aXYSYCVY = str;
        }

        public static final Unit eLbhX59K(UPICheckBalanceHelper uPICheckBalanceHelper, UpiSinglePspBankAccount upiSinglePspBankAccount) {
            O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "onDeviceBindedWithRefId");
            uPICheckBalanceHelper.bsO5Vo(upiSinglePspBankAccount);
            return Unit.INSTANCE;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            UpiProfileDetail upiProfileDetail;
            String pspName;
            if (!(sFMiYa instanceof UpiMultiPspProfileResponse)) {
                UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = UPICheckBalanceHelper.this.gmzPK;
                UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
                uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
                UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
                String string = uPICheckBalanceHelper.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                uPICheckBalanceHelper.myMyVU(uPICheckBalanceErrorEnum, string);
                return;
            }
            UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) sFMiYa).getUpiRespDetails();
            if (upiRespDetails == null || (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) == null) {
                UPICheckBalanceHelper uPICheckBalanceHelper2 = UPICheckBalanceHelper.this;
                UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener2 = uPICheckBalanceHelper2.gmzPK;
                UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum2 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
                uPICheckBalanceListener2.onError(uPICheckBalanceErrorEnum2);
                String string2 = uPICheckBalanceHelper2.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                uPICheckBalanceHelper2.myMyVU(uPICheckBalanceErrorEnum2, string2);
                return;
            }
            String str = this.aXYSYCVY;
            final UPICheckBalanceHelper uPICheckBalanceHelper3 = UPICheckBalanceHelper.this;
            O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "accRefId : " + str);
            final UpiSinglePspBankAccount singlePspInstrumentByAccRefId = upiProfileDetail.getSinglePspInstrumentByAccRefId(str);
            if (singlePspInstrumentByAccRefId == null) {
                UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener3 = uPICheckBalanceHelper3.gmzPK;
                UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum3 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
                uPICheckBalanceListener3.onError(uPICheckBalanceErrorEnum3);
                String string3 = uPICheckBalanceHelper3.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                uPICheckBalanceHelper3.myMyVU(uPICheckBalanceErrorEnum3, string3);
                return;
            }
            uPICheckBalanceHelper3.sRtu3PUY = singlePspInstrumentByAccRefId;
            uPICheckBalanceHelper3.ceTXybVl(singlePspInstrumentByAccRefId, upiProfileDetail, str);
            if (!Zj.MY3jR.eszJ2B0a.eszJ2B0a(Zj.MY3jR.EnumC0261MY3jR.SKIP_MPIN)) {
                UpiBankPspDetail pspLinkedAccount = singlePspInstrumentByAccRefId.getPspLinkedAccount();
                if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                    pspName = "";
                }
                uPICheckBalanceHelper3.fk0tr(pspName, singlePspInstrumentByAccRefId, new Function0() { // from class: Aj.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UPICheckBalanceHelper.N1vNRFSd.eLbhX59K(uPICheckBalanceHelper3, singlePspInstrumentByAccRefId);
                    }
                });
                return;
            }
            Gyx10a gyx10a = new Gyx10a();
            gyx10a.setType("credential");
            gyx10a.setSubtype(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN);
            Lj.W7Cnq5 w7Cnq5 = new Lj.W7Cnq5();
            w7Cnq5.setCode("123456");
            w7Cnq5.setKi("ABCDEF1234567890");
            w7Cnq5.setEncryptedBase64String("base64EncryptedValue");
            gyx10a.setData(w7Cnq5);
            uPICheckBalanceHelper3.sMxPLer(CollectionsKt.listOf(gyx10a), net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc(), singlePspInstrumentByAccRefId, ZTkvew3.sMxPLer(null));
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = UPICheckBalanceHelper.this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
            uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
            UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
            String string = uPICheckBalanceHelper.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            uPICheckBalanceHelper.myMyVU(uPICheckBalanceErrorEnum, string);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ UpiSinglePspBankAccount aXYSYCVY;

        public RFQ3AA8(UpiSinglePspBankAccount upiSinglePspBankAccount) {
            this.aXYSYCVY = upiSinglePspBankAccount;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            if (!(sFMiYa instanceof CheckBalanceResponseDetails)) {
                UPICheckBalanceHelper.this.gmzPK.onRequestEnd();
                UPICheckBalanceHelper.this.gA0EO(null, "");
                return;
            }
            UPICheckBalanceHelper.this.gmzPK.onRequestEnd();
            if (!UPICheckBalanceHelper.this.jdF33N()) {
                UPICheckBalanceHelper.this.gA0EO(null, "");
                return;
            }
            O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "checkBalance onSuccess");
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = UPICheckBalanceHelper.this.gmzPK;
            CheckBalanceResponseDetails checkBalanceResponseDetails = (CheckBalanceResponseDetails) sFMiYa;
            String totalBal = checkBalanceResponseDetails.getTotalBal();
            String availableBalance = checkBalanceResponseDetails.getAvailableBalance();
            String accountType = this.aXYSYCVY.getAccountType();
            uPICheckBalanceListener.onFetchBalanceSuccess(totalBal, availableBalance, accountType != null ? accountType : "");
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            UPICheckBalanceHelper.this.gmzPK.onRequestEnd();
            O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "checkBalance onError");
            UPICheckBalanceHelper.this.gA0EO(n1vNRFSd, n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Zj.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;

        public W7Cnq5(String str) {
            this.aXYSYCVY = str;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
            uPICheckBalanceHelper.d3penA(this.aXYSYCVY, uPICheckBalanceHelper.sRtu3PUY, "", debError, "Failure");
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = UPICheckBalanceHelper.this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
            uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
            UPICheckBalanceHelper uPICheckBalanceHelper2 = UPICheckBalanceHelper.this;
            String string = uPICheckBalanceHelper2.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            uPICheckBalanceHelper2.myMyVU(uPICheckBalanceErrorEnum, string);
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            String derivedAccRefId;
            UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
            UPICheckBalanceHelper.f4bPf(uPICheckBalanceHelper, this.aXYSYCVY, uPICheckBalanceHelper.sRtu3PUY, null, null, "Success", 12, null);
            UPICheckBalanceHelper uPICheckBalanceHelper2 = UPICheckBalanceHelper.this;
            UpiSinglePspBankAccount upiSinglePspBankAccount = uPICheckBalanceHelper2.sRtu3PUY;
            if (upiSinglePspBankAccount == null || (derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId()) == null) {
                derivedAccRefId = "";
            }
            uPICheckBalanceHelper2.nyeBEo(derivedAccRefId);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Zj.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ UpiSinglePspBankAccount eLbhX59K;
        public final /* synthetic */ Function0 zDWsfFRp;

        public XbU7b(String str, UpiSinglePspBankAccount upiSinglePspBankAccount, Function0 function0) {
            this.aXYSYCVY = str;
            this.eLbhX59K = upiSinglePspBankAccount;
            this.zDWsfFRp = function0;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = UPICheckBalanceHelper.this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
            uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
            UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
            String string = uPICheckBalanceHelper.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            uPICheckBalanceHelper.myMyVU(uPICheckBalanceErrorEnum, string);
            UPICheckBalanceHelper.this.d3penA(this.aXYSYCVY, this.eLbhX59K, "", debError, "Failure");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) {
            O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "onDeviceBinded: " + z10);
            if (z10) {
                UPICheckBalanceHelper.f4bPf(UPICheckBalanceHelper.this, this.aXYSYCVY, this.eLbhX59K, null, null, "Success", 12, null);
                this.zDWsfFRp.invoke();
                return;
            }
            UPICheckBalanceHelper.this.d3penA(this.aXYSYCVY, this.eLbhX59K, "", "NA", "Failure");
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = UPICheckBalanceHelper.this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
            uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
            UPICheckBalanceHelper uPICheckBalanceHelper = UPICheckBalanceHelper.this;
            String string = uPICheckBalanceHelper.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            uPICheckBalanceHelper.myMyVU(uPICheckBalanceErrorEnum, string);
        }
    }

    public /* synthetic */ UPICheckBalanceHelper(Context context, UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener, String str, String str2, int i10, Fragment fragment, Activity activity, RkdvoZ rkdvoZ, String str3, String str4, String str5, net.one97.paytm.pluginupi.AAnYcst aAnYcst, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, uPICheckBalanceListener, str, str2, i10, fragment, activity, rkdvoZ, str3, str4, str5, aAnYcst);
    }

    public static /* synthetic */ void f4bPf(UPICheckBalanceHelper uPICheckBalanceHelper, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        uPICheckBalanceHelper.d3penA(str, upiSinglePspBankAccount, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gA0EO(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, String str) {
        String string;
        String string2;
        String localClassName;
        String string3;
        String string4;
        if (jdF33N()) {
            if (TextUtils.isEmpty(str)) {
                if (n1vNRFSd == null) {
                    UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
                    UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
                    uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
                    String string5 = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    myMyVU(uPICheckBalanceErrorEnum, string5);
                    return;
                }
                String str2 = n1vNRFSd.getmErrorCode();
                if (net.one97.paytm.pluginupi.common.utils.Gyx10a.ydGaB1bU(str2)) {
                    UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener2 = this.gmzPK;
                    UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum2 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.SESSION_TIMEOUT;
                    uPICheckBalanceListener2.onError(uPICheckBalanceErrorEnum2);
                    String alertMessage = n1vNRFSd.getAlertMessage();
                    if (alertMessage == null) {
                        alertMessage = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_error);
                        Intrinsics.checkNotNullExpressionValue(alertMessage, "getString(...)");
                    }
                    myMyVU(uPICheckBalanceErrorEnum2, alertMessage);
                    return;
                }
                if (TextUtils.isEmpty(str2) || !Intrinsics.areEqual(p497q7.SFMiYa.NETWORK_ERROR_CODE, str2)) {
                    UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener3 = this.gmzPK;
                    UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum3 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
                    uPICheckBalanceListener3.onError(uPICheckBalanceErrorEnum3);
                    String string6 = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    myMyVU(uPICheckBalanceErrorEnum3, string6);
                    return;
                }
                UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener4 = this.gmzPK;
                UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum4 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.NO_NETWORK;
                uPICheckBalanceListener4.onError(uPICheckBalanceErrorEnum4);
                String string7 = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_network_error);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                myMyVU(uPICheckBalanceErrorEnum4, string7);
                return;
            }
            if (Intrinsics.areEqual("ZM", str)) {
                UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener5 = this.gmzPK;
                UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum5 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN;
                uPICheckBalanceListener5.onError(uPICheckBalanceErrorEnum5);
                if (n1vNRFSd == null || (string4 = n1vNRFSd.getAlertMessage()) == null) {
                    string4 = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_error);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                }
                myMyVU(uPICheckBalanceErrorEnum5, string4);
                return;
            }
            if (Intrinsics.areEqual("1006", str)) {
                net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd2 = this.zYD7SXW6;
                if (n1vNRFSd2 != null) {
                    n1vNRFSd2.q1ORKN(false);
                }
                aNB31q(n1vNRFSd);
                return;
            }
            if (Intrinsics.areEqual("Z6", str)) {
                UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener6 = this.gmzPK;
                UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum6 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES;
                uPICheckBalanceListener6.onError(uPICheckBalanceErrorEnum6);
                if (n1vNRFSd == null || (string3 = n1vNRFSd.getAlertMessage()) == null) {
                    string3 = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_error);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                }
                myMyVU(uPICheckBalanceErrorEnum6, string3);
                return;
            }
            if (net.one97.paytm.pluginupi.common.utils.Gyx10a.ydGaB1bU(str == null ? "" : str)) {
                Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
                if (rfq3aa8Osx7Pl0E != null) {
                    Activity activity = this.dNE3s;
                    net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd3 = new net.one97.paytm.pluginupi.common.network.N1vNRFSd();
                    Activity activity2 = this.dNE3s;
                    rfq3aa8Osx7Pl0E.mK94T(activity, n1vNRFSd3, (activity2 == null || (localClassName = activity2.getLocalClassName()) == null) ? "" : localClassName, null, "");
                    return;
                }
                return;
            }
            if (str == null || Intrinsics.areEqual(str, "93")) {
                UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener7 = this.gmzPK;
                UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum7 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.UNABLE_TO_CHECK_BALANCE;
                uPICheckBalanceListener7.onError(uPICheckBalanceErrorEnum7);
                if (n1vNRFSd == null || (string = n1vNRFSd.getAlertMessage()) == null) {
                    string = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_error);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                myMyVU(uPICheckBalanceErrorEnum7, string);
                return;
            }
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener8 = this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum8 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.UNABLE_TO_CHECK_BALANCE;
            uPICheckBalanceListener8.onError(uPICheckBalanceErrorEnum8);
            if (n1vNRFSd == null || (string2 = n1vNRFSd.getAlertMessage()) == null) {
                string2 = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_error);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
            myMyVU(uPICheckBalanceErrorEnum8, string2);
        }
    }

    private final String mK94T() {
        String str = this.cOkM2;
        return str.length() == 0 ? SDKConstants.GA_CHECK_BALANCE_ACTION : str;
    }

    public final void aNB31q(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        String pspName;
        UpiBankPspDetail pspLinkedAccount;
        String pspName2;
        UpiBankPspDetail pspLinkedAccount2;
        if (this.dNE3s == null && this.i2VlO == null) {
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
            uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
            String string = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            myMyVU(uPICheckBalanceErrorEnum, string);
            return;
        }
        UpiSinglePspBankAccount upiSinglePspBankAccount = this.sRtu3PUY;
        if (upiSinglePspBankAccount == null || (pspLinkedAccount2 = upiSinglePspBankAccount.getPspLinkedAccount()) == null || (pspName = pspLinkedAccount2.getPspName()) == null) {
            pspName = "";
        }
        Activity activity = this.dNE3s;
        PaytmActivity paytmActivity = activity instanceof PaytmActivity ? (PaytmActivity) activity : null;
        if (paytmActivity != null) {
            f4bPf(this, pspName, this.sRtu3PUY, null, null, "Invoked", 12, null);
            W7Cnq5 w7Cnq5 = new W7Cnq5(pspName);
            String strMK94T = mK94T();
            String strETQUrp = eTQUrp();
            UpiSinglePspBankAccount upiSinglePspBankAccount2 = this.sRtu3PUY;
            Zj.LNd998w.zDWsfFRp(paytmActivity, w7Cnq5, false, true, strMK94T, strETQUrp, "checkbalance", "checkbalance", (upiSinglePspBankAccount2 == null || (pspLinkedAccount = upiSinglePspBankAccount2.getPspLinkedAccount()) == null || (pspName2 = pspLinkedAccount.getPspName()) == null) ? "" : pspName2, null, null, 1536, null);
        }
    }

    public final void bsO5Vo(UpiSinglePspBankAccount upiSinglePspBankAccount) {
        String pspName;
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = this.zYD7SXW6;
        if (n1vNRFSd != null) {
            AAnYcst aAnYcst = new AAnYcst(upiSinglePspBankAccount);
            String str = this.fdmP9GD;
            String str2 = this.vskcqLTQ;
            UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
            if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                pspName = "";
            }
            n1vNRFSd.rjljd6i(aAnYcst, str, str2, pspName);
        }
    }

    public final void c1pvtY(String str, UpiSinglePspBankAccount upiSinglePspBankAccount) {
        String pspName;
        O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "fetchTokenForBalance");
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = this.zYD7SXW6;
        if (n1vNRFSd != null) {
            LNd998w lNd998w = new LNd998w(str, upiSinglePspBankAccount);
            String str2 = this.fdmP9GD;
            String str3 = this.vskcqLTQ;
            UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
            if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
                pspName = "";
            }
            n1vNRFSd.yxejkub(lNd998w, str2, str3, pspName);
        }
    }

    public final void ceTXybVl(UpiSinglePspBankAccount upiSinglePspBankAccount, UpiProfileDetail upiProfileDetail, String str) {
        String pspName;
        String pspName2;
        Integer numValueOf;
        Integer numValueOf2;
        int i10;
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        map.put("screenName", eTQUrp());
        map.put("event_category", "upi_check_balance");
        map.put("event_action", "account_details_check");
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        map.put("event_label", pspName);
        String accountType = upiSinglePspBankAccount.getAccountType();
        if (accountType == null) {
            accountType = "";
        }
        map.put("event_label2", accountType);
        String ifsc = upiSinglePspBankAccount.getIfsc();
        if (ifsc == null) {
            ifsc = "";
        }
        map.put("event_label3", ifsc);
        Zj.LNd998w lNd998w = Zj.LNd998w.eszJ2B0a;
        UpiBankPspDetail pspLinkedAccount2 = upiSinglePspBankAccount.getPspLinkedAccount();
        if (pspLinkedAccount2 == null || (pspName2 = pspLinkedAccount2.getPspName()) == null) {
            pspName2 = "";
        }
        Boolean boolIvfTYNl = lNd998w.ivfTYNl(pspName2, this.cOkM2, this.bBHqyf);
        int i11 = 0;
        map.put("event_label4", boolIvfTYNl != null ? boolIvfTYNl.booleanValue() : false ? "device_binding_true" : "device_binding_false");
        UpiBankPspDetail pspLinkedAccount3 = upiSinglePspBankAccount.getPspLinkedAccount();
        map.put("event_label5", (pspLinkedAccount3 == null || !pspLinkedAccount3.isMpinSet()) ? ItX6BnZf.eszJ2B0a.uTIfLNK0() : ItX6BnZf.eszJ2B0a.uYRSwDm());
        map.put("event_label6", "");
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, "");
        Iterator<T> it2 = upiProfileDetail.getUpiVpaDetails().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            UpiVpaDetails upiVpaDetails = (UpiVpaDetails) it2.next();
            String name = upiVpaDetails.getName();
            UpiBankPspDetail pspLinkedAccount4 = upiSinglePspBankAccount.getPspLinkedAccount();
            if (Intrinsics.areEqual(name, pspLinkedAccount4 != null ? pspLinkedAccount4.getVpa() : null)) {
                map.put("event_label6", String.valueOf(upiVpaDetails.isPrimary()));
                map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, String.valueOf(Intrinsics.areEqual(upiVpaDetails.getDefaultAccRefId(), str)));
            }
        }
        ArrayList<UpiPspBindingDetails> upiPspBindingDetails = upiProfileDetail.getUpiPspBindingDetails();
        if (upiPspBindingDetails != null) {
            if (upiPspBindingDetails.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it3 = upiPspBindingDetails.iterator();
                i10 = 0;
                while (it3.hasNext()) {
                    if (Intrinsics.areEqual(((UpiPspBindingDetails) it3.next()).getUserOnboarded(), Boolean.TRUE) && (i10 = i10 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            numValueOf = Integer.valueOf(i10);
        } else {
            numValueOf = null;
        }
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_2, String.valueOf(numValueOf));
        ArrayList<UpiPspBindingDetails> upiPspBindingDetails2 = upiProfileDetail.getUpiPspBindingDetails();
        if (upiPspBindingDetails2 != null) {
            if (!upiPspBindingDetails2.isEmpty()) {
                Iterator<T> it4 = upiPspBindingDetails2.iterator();
                while (it4.hasNext()) {
                    if (Intrinsics.areEqual(((UpiPspBindingDetails) it4.next()).isDeviceBinded(), Boolean.TRUE) && (i11 = i11 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            numValueOf2 = Integer.valueOf(i11);
        } else {
            numValueOf2 = null;
        }
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_3, String.valueOf(numValueOf2));
        for (UpiMultiPspBankAccount upiMultiPspBankAccount : upiProfileDetail.getUpiMultiPspBankAccounts()) {
            if (Intrinsics.areEqual(upiMultiPspBankAccount.getIfsc(), upiSinglePspBankAccount.getIfsc())) {
                Map<String, UpiBankPspDetail> pspWiseLinkedDetails = upiMultiPspBankAccount.getPspWiseLinkedDetails();
                map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_4, String.valueOf(pspWiseLinkedDetails != null ? Integer.valueOf(pspWiseLinkedDetails.size()) : null));
            }
        }
        Qq2TyU2J.eszJ2B0a.eLbhX59K(this.vo5p9AUA, map);
    }

    public final void d3penA(String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2, String str3, String str4) {
        String accountType;
        String ifsc;
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        map.put("screenName", eTQUrp());
        map.put("event_category", "upi_check_balance");
        map.put("event_action", "device_binding_status");
        map.put("event_label", str);
        String str5 = "";
        if (upiSinglePspBankAccount == null || (accountType = upiSinglePspBankAccount.getAccountType()) == null) {
            accountType = "";
        }
        map.put("event_label2", accountType);
        if (upiSinglePspBankAccount != null && (ifsc = upiSinglePspBankAccount.getIfsc()) != null) {
            str5 = ifsc;
        }
        map.put("event_label3", str5);
        map.put("event_label4", str4);
        if (str2 != null) {
            map.put("event_label5", str2);
        }
        if (str3 != null) {
            map.put("event_label6", str3);
        }
        Qq2TyU2J.eszJ2B0a.eLbhX59K(this.vo5p9AUA, map);
    }

    public final void eImdmIyv(String str, String str2, UpiSinglePspBankAccount upiSinglePspBankAccount) {
        String strZ3luKc = this.ca3iT;
        if (strZ3luKc.length() == 0) {
            strZ3luKc = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.z3luKc();
        }
        O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "getBalanceCredentials");
        p539rk.W7Cnq5 w7Cnq5 = this.njNibPNp;
        if (w7Cnq5 != null && w7Cnq5 != null && w7Cnq5.eTQUrp()) {
            sgXstV(upiSinglePspBankAccount, "Invoked", null);
            p539rk.W7Cnq5.rJCQt16(this.vo5p9AUA, new UPICheckBalanceHelper$getBalanceCredentials$1(this, upiSinglePspBankAccount, strZ3luKc, str2));
            return;
        }
        this.gmzPK.onRequestEnd();
        UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
        UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
        uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
        String string = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        myMyVU(uPICheckBalanceErrorEnum, string);
    }

    public final String eTQUrp() {
        return this.bBHqyf;
    }

    public final void egsKh(Bundle bundle, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2) {
        O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "parseResult for txnID: " + str);
        String string = bundle.getString(AddMoneyConstants.THIRD_PARTY_ERROR);
        if (string != null && string.length() != 0) {
            O0DWnU.eszJ2B0a(this.fdmP9GD, "UPICheckBalanceHelper#errorMsgStr = " + string);
            O0DWnU.eszJ2B0a("CL_LIB", "UPICheckBalanceHelper#errorMsgStr = " + string + " errorcode " + bundle.getString("errorCode"));
            if (Intrinsics.areEqual(string, SDKConstants.MPIN_BACK_PRESS_MESSAGE)) {
                sgXstV(upiSinglePspBankAccount, "cl_Exit", string);
            }
            try {
                this.gmzPK.onRequestEnd();
                UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
                UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_BACK_PRESSED;
                uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
                myMyVU(uPICheckBalanceErrorEnum, string);
                return;
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                return;
            }
        }
        sgXstV(upiSinglePspBankAccount, "pin_entered", null);
        Serializable serializable = bundle.getSerializable("credBlocks");
        HashMap map = serializable instanceof HashMap ? (HashMap) serializable : null;
        ArrayList arrayList = new ArrayList();
        O0DWnU.eszJ2B0a(this.fdmP9GD, "UPICheckBalanceHelper#credListHashMap = " + map);
        O0DWnU.eszJ2B0a(this.fdmP9GD, "UPICheckBalanceHelper#credentialsList = " + arrayList);
        if (map == null) {
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener2 = this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum2 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
            uPICheckBalanceListener2.onError(uPICheckBalanceErrorEnum2);
            String string2 = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            myMyVU(uPICheckBalanceErrorEnum2, string2);
            return;
        }
        for (Object obj : map.entrySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            String str3 = (String) key;
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
            try {
                try {
                    JSONObject jSONObject = new JSONObject((String) value);
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString(jSONObject.keys().next()));
                    jSONObject2.put("credType", jSONObject.keys().next());
                    map.put(str3, jSONObject2.toString());
                } catch (Exception e11) {
                    e11.getLocalizedMessage();
                }
            } catch (JSONException unused) {
                net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.vo5p9AUA, "Error while fetching mpin credential for check balance " + new Gson().toJson(map), "Check Balance", "credential_processing_error");
            }
        }
        for (Object obj2 : map.keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
            String str4 = (String) obj2;
            try {
                Gyx10a gyx10a = (Gyx10a) new Gson().fromJson((String) map.get(str4), Gyx10a.class);
                gyx10a.setSubtype(str4);
                arrayList.add(gyx10a);
            } catch (JsonSyntaxException e12) {
                ZKBAd.zDWsfFRp(e12);
                Unit unit = Unit.INSTANCE;
            }
        }
        sMxPLer(arrayList, str, upiSinglePspBankAccount, str2);
    }

    public final void fk0tr(String str, UpiSinglePspBankAccount upiSinglePspBankAccount, Function0 function0) {
        Boolean boolIvfTYNl = Zj.LNd998w.eszJ2B0a.ivfTYNl(str, this.cOkM2, this.bBHqyf);
        if (boolIvfTYNl != null ? boolIvfTYNl.booleanValue() : false) {
            function0.invoke();
            return;
        }
        O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "Device binding not exist on psp: " + str);
        Activity activity = this.dNE3s;
        if (!(activity instanceof PaytmActivity)) {
            O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, String.valueOf(activity));
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
            uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
            String string = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            myMyVU(uPICheckBalanceErrorEnum, string);
            return;
        }
        O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "Device binding initiated for " + str);
        f4bPf(this, str, upiSinglePspBankAccount, null, null, "Invoked", 12, null);
        Activity activity2 = this.dNE3s;
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
        Zj.LNd998w.zDWsfFRp((PaytmActivity) activity2, new XbU7b(str, upiSinglePspBankAccount, function0), false, false, mK94T(), eTQUrp(), "", "", str, null, this.xnFvJEz, ConstantsKt.MINIMUM_BLOCK_SIZE, null);
    }

    public final boolean jdF33N() {
        RkdvoZ rkdvoZ = this.zigsCJW;
        if (rkdvoZ == null) {
            return true;
        }
        Intrinsics.checkNotNull(rkdvoZ);
        return rkdvoZ.getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.CREATED);
    }

    public final void myMyVU(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum, String str) {
        UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
        if (uPICheckBalanceListener instanceof UPICheckBalanceWrapper.RFQ3AA8) {
            ((UPICheckBalanceWrapper.RFQ3AA8) uPICheckBalanceListener).w3z30k(new UPICheckBalanceWrapper.AAnYcst(uPICheckBalanceErrorEnum, str));
        }
    }

    public final void nyeBEo(String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        if (jdF33N()) {
            this.gmzPK.onRequestStart();
        }
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this.vo5p9AUA)) {
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
            UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.NO_NETWORK;
            uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
            String string = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_network_error);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            myMyVU(uPICheckBalanceErrorEnum, string);
            return;
        }
        p539rk.W7Cnq5 w7Cnq5 = this.njNibPNp;
        Boolean boolSVizei = w7Cnq5 != null ? w7Cnq5.sVizei() : null;
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().f4bPf(this.vo5p9AUA, "cl_lib", "mpin", "cl_device_supported", String.valueOf(boolSVizei), "TPAP_UPI", null);
        if (!Intrinsics.areEqual(boolSVizei, Boolean.FALSE) || !ECK8f.eszJ2B0a.zDWsfFRp(this.vo5p9AUA, "cl_device_check")) {
            Qq2TyU2J.aXYSYCVY(this.vo5p9AUA, "upi_check_balance", "Invoked", "", "", "", eTQUrp(), "TPAP_UPI");
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSd = this.zYD7SXW6;
            if (n1vNRFSd != null) {
                n1vNRFSd.oZ7qYn(new N1vNRFSd(accRefId), this.fdmP9GD, this.vskcqLTQ);
                return;
            }
            return;
        }
        UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener2 = this.gmzPK;
        UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum2 = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.CL_DEVICE_ERR0R;
        uPICheckBalanceListener2.onError(uPICheckBalanceErrorEnum2);
        String string2 = this.vo5p9AUA.getString(GU39Hcg.upi_cl_device_error);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        myMyVU(uPICheckBalanceErrorEnum2, string2);
    }

    public final void sMxPLer(List list, String str, UpiSinglePspBankAccount upiSinglePspBankAccount, String str2) {
        String bioAuthCred;
        Ej.N1vNRFSd n1vNRFSd = new Ej.N1vNRFSd();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Gyx10a gyx10a = (Gyx10a) it2.next();
            try {
                try {
                    if (StringsKt.equals(CJRPGTransactionRequestUtils.PAYER_UPI_MPIN, gyx10a.getSubtype(), true)) {
                        n1vNRFSd.setMpin(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String());
                        ydGaB1bU(LksRT6.eszJ2B0a.uTIfLNK0(), ItX6BnZf.eszJ2B0a.q1ORKN());
                    } else if (StringsKt.equals("DS", gyx10a.getSubtype(), true)) {
                        n1vNRFSd.setBioAuthCred(gyx10a.getData().getCode() + "," + gyx10a.getData().getKi() + "," + gyx10a.getData().getEncryptedBase64String() + "," + str2);
                        net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.yxejkub(this.vo5p9AUA);
                        ydGaB1bU(LksRT6.eszJ2B0a.uTIfLNK0(), ItX6BnZf.eszJ2B0a.rjljd6i());
                    }
                } catch (Exception unused) {
                    net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.vo5p9AUA, "Error while fetching mpin credential for check balance " + new Gson().toJson(gyx10a), "Check Balance", "credential_processing_error");
                }
            } catch (Exception e10) {
                e10.getLocalizedMessage();
            }
        }
        String mpin = n1vNRFSd.getMpin();
        if ((mpin != null && !StringsKt.isBlank(mpin)) || ((bioAuthCred = n1vNRFSd.getBioAuthCred()) != null && !StringsKt.isBlank(bioAuthCred))) {
            this.gmzPK.onRequestStart();
            Dj.AAnYcst aAnYcst = this.xINpNt2d;
            if (aAnYcst != null) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(upiSinglePspBankAccount);
                String str3 = this.vskcqLTQ;
                if (str3.length() == 0) {
                    str3 = "VERIFIER";
                }
                aAnYcst.eszJ2B0a(str, n1vNRFSd, upiSinglePspBankAccount, rfq3aa8, str3, this.bBHqyf);
                return;
            }
            return;
        }
        try {
            net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.eLbhX59K().sMxPLer(this.vo5p9AUA, "Error while fetching mpin credential for check balance " + new Gson().toJson(list), "Check Balance", "credential_processing_error");
        } catch (Exception e11) {
            e11.getLocalizedMessage();
        }
        UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
        UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
        uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
        String string = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        myMyVU(uPICheckBalanceErrorEnum, string);
    }

    public final void sgXstV(UpiSinglePspBankAccount upiSinglePspBankAccount, String str, String str2) {
        String pspName;
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        map.put("screenName", eTQUrp());
        map.put("event_category", "upi_check_balance");
        map.put("event_action", "cl_screen");
        UpiBankPspDetail pspLinkedAccount = upiSinglePspBankAccount.getPspLinkedAccount();
        if (pspLinkedAccount == null || (pspName = pspLinkedAccount.getPspName()) == null) {
            pspName = "";
        }
        map.put("event_label", pspName);
        String accountType = upiSinglePspBankAccount.getAccountType();
        if (accountType == null) {
            accountType = "";
        }
        map.put("event_label2", accountType);
        String ifsc = upiSinglePspBankAccount.getIfsc();
        if (ifsc == null) {
            ifsc = "";
        }
        map.put("event_label3", ifsc);
        map.put("event_label4", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("event_label5", str2);
        Qq2TyU2J.eszJ2B0a.eLbhX59K(this.vo5p9AUA, map);
    }

    public final boolean wtGiK9b(String str) {
        String strIvfTYNl = UpiGTMLoader.pv6OM().ivfTYNl();
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "bioAuthIfscDenylist(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) strIvfTYNl, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (str == null) {
            str = "";
        }
        if (!StringsKt.isBlank(str) && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (StringsKt.contains((CharSequence) str, (CharSequence) it2.next(), true)) {
                    O0DWnU.eszJ2B0a(CJRConstants.UPI_CHECK_BALANCE, "bioAuth skipped — bank IFSC " + str + " is in denylist");
                    return false;
                }
            }
        }
        return true;
    }

    public final void ydGaB1bU(String str, String str2) {
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        map.put("screenName", eTQUrp());
        map.put("event_category", "upi_check_balance");
        map.put("event_action", str);
        map.put("event_label", str2);
        Qq2TyU2J.eszJ2B0a.eLbhX59K(this.vo5p9AUA, map);
    }

    public final void z3luKc(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        this.gmzPK.onRequestEnd();
        if (n1vNRFSd.getmErrorCode() != null && StringsKt.equals("1006", n1vNRFSd.getmErrorCode(), true)) {
            aNB31q(n1vNRFSd);
            return;
        }
        UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.gmzPK;
        UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum = UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED;
        uPICheckBalanceListener.onError(uPICheckBalanceErrorEnum);
        String string = this.vo5p9AUA.getString(GU39Hcg.upi_check_balance_technical_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        myMyVU(uPICheckBalanceErrorEnum, string);
    }

    public UPICheckBalanceHelper(Context context, UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener, String str, String str2, int i10, Fragment fragment, Activity activity, RkdvoZ rkdvoZ, String str3, String str4, String str5, net.one97.paytm.pluginupi.AAnYcst aAnYcst) {
        String strZDWsfFRp;
        String strELbhX59K;
        String strEszJ2B0a;
        this.bBHqyf = "";
        this.xnFvJEz = "";
        this.cOkM2 = "";
        this.vo5p9AUA = context;
        this.gmzPK = uPICheckBalanceListener;
        this.fdmP9GD = CJRConstants.UPI_CHECK_BALANCE;
        this.vskcqLTQ = str2;
        this.pz7TsV = i10;
        this.zYD7SXW6 = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, context, null, 2, null);
        this.xINpNt2d = Dj.AAnYcst.aXYSYCVY.eszJ2B0a(this.vo5p9AUA);
        this.njNibPNp = p539rk.W7Cnq5.rJCQt16(this.vo5p9AUA.getApplicationContext(), null);
        this.i2VlO = fragment;
        this.dNE3s = activity;
        this.zigsCJW = rkdvoZ;
        this.ca3iT = str3;
        this.bBHqyf = str4;
        this.cOkM2 = str5;
        this.ytgMq = aAnYcst;
        if ((aAnYcst != null ? aAnYcst.eszJ2B0a() : null) != null && (strEszJ2B0a = aAnYcst.eszJ2B0a()) != null && strEszJ2B0a.length() > 0) {
            String strEszJ2B0a2 = aAnYcst.eszJ2B0a();
            Intrinsics.checkNotNull(strEszJ2B0a2);
            this.cOkM2 = strEszJ2B0a2;
        }
        if ((aAnYcst != null ? aAnYcst.eLbhX59K() : null) != null && (strELbhX59K = aAnYcst.eLbhX59K()) != null && strELbhX59K.length() > 0) {
            String strELbhX59K2 = aAnYcst.eLbhX59K();
            Intrinsics.checkNotNull(strELbhX59K2);
            this.xnFvJEz = strELbhX59K2;
        }
        if ((aAnYcst != null ? aAnYcst.zDWsfFRp() : null) == null || (strZDWsfFRp = aAnYcst.zDWsfFRp()) == null || strZDWsfFRp.length() <= 0) {
            return;
        }
        String strZDWsfFRp2 = aAnYcst.zDWsfFRp();
        Intrinsics.checkNotNull(strZDWsfFRp2);
        this.bBHqyf = strZDWsfFRp2;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public Context aXYSYCVY;
        public Integer dUI84;
        public Fragment eLbhX59K;
        public Activity eszJ2B0a;
        public String ivfTYNl;
        public RkdvoZ oZ7qYn;
        public String osx7Pl0E;
        public net.one97.paytm.pluginupi.AAnYcst q1ORKN;
        public String qLLw0g;
        public String rjljd6i;
        public UPICheckBalanceWrapper.UPICheckBalanceListener zDWsfFRp;
        public String zPJpxWz;

        public MY3jR(Context context, UPICheckBalanceWrapper.UPICheckBalanceListener listener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.ivfTYNl = MY3jR.class.getName();
            this.osx7Pl0E = MY3jR.class.getName();
            this.dUI84 = 10520;
            this.rjljd6i = "";
            this.zPJpxWz = "";
            this.qLLw0g = "";
            this.aXYSYCVY = context;
            this.zDWsfFRp = listener;
        }

        public final MY3jR aXYSYCVY(net.one97.paytm.pluginupi.AAnYcst aAnYcst) {
            this.q1ORKN = aAnYcst;
            return this;
        }

        public final MY3jR dUI84(String requestID) {
            Intrinsics.checkNotNullParameter(requestID, "requestID");
            this.rjljd6i = requestID;
            return this;
        }

        public final MY3jR eLbhX59K(Integer num) {
            if (num != null) {
                this.dUI84 = Integer.valueOf(num.intValue());
            }
            return this;
        }

        public final UPICheckBalanceHelper eszJ2B0a() {
            Context context = this.aXYSYCVY;
            UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener = this.zDWsfFRp;
            String str = this.ivfTYNl;
            Intrinsics.checkNotNull(str);
            String str2 = this.osx7Pl0E;
            Intrinsics.checkNotNull(str2);
            Integer num = this.dUI84;
            Intrinsics.checkNotNull(num);
            return new UPICheckBalanceHelper(context, uPICheckBalanceListener, str, str2, num.intValue(), this.eLbhX59K, this.eszJ2B0a, this.oZ7qYn, this.rjljd6i, this.zPJpxWz, this.qLLw0g, this.q1ORKN, null);
        }

        public final MY3jR ivfTYNl(Activity activity) {
            this.eszJ2B0a = activity;
            return this;
        }

        public final MY3jR oZ7qYn(String str) {
            if (str != null) {
                this.osx7Pl0E = str;
            }
            return this;
        }

        public final MY3jR osx7Pl0E(Fragment fragment) {
            this.eLbhX59K = fragment;
            return this;
        }

        public final MY3jR rjljd6i(String str) {
            if (str != null) {
                this.ivfTYNl = str;
            }
            return this;
        }

        public final MY3jR zDWsfFRp(RkdvoZ lifecycleOwner) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            this.oZ7qYn = lifecycleOwner;
            return this;
        }

        public /* synthetic */ MY3jR(Context context, UPICheckBalanceWrapper.UPICheckBalanceListener uPICheckBalanceListener, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, uPICheckBalanceListener, (i10 & 4) != 0 ? "" : str, (i10 & 8) != 0 ? SDKConstants.GA_CHECK_BALANCE_ACTION : str2);
        }

        public MY3jR(Context context, UPICheckBalanceWrapper.UPICheckBalanceListener listener, String sourceScreenName, String flowName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(listener, "listener");
            Intrinsics.checkNotNullParameter(sourceScreenName, "sourceScreenName");
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            this.ivfTYNl = MY3jR.class.getName();
            this.osx7Pl0E = MY3jR.class.getName();
            this.dUI84 = 10520;
            this.rjljd6i = "";
            this.aXYSYCVY = context;
            this.zDWsfFRp = listener;
            this.zPJpxWz = sourceScreenName;
            this.qLLw0g = flowName;
        }
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceConnected() {
    }

    @Override // rk.W7Cnq5.XbU7b
    public void onServiceDisconnected() {
    }
}
