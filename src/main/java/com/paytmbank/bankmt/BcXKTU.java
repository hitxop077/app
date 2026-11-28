package com.paytmbank.bankmt;

import android.content.Context;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.WalletEncryptedResult;
import com.paytmbank.walletnew.utilitycommon.WalletNetworkDataEncryption;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import com.paytmbank.walletnew.walletforMT.WalletAPIConstant;
import com.paytmbank.walletnew.walletforMT.WalletAPIManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class BcXKTU {
    public static final BcXKTU eszJ2B0a = new BcXKTU();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements PBNetworkCommonApiListener {
        public final /* synthetic */ Uax1Qkb njNibPNp;

        public MY3jR(Uax1Qkb uax1Qkb) {
            this.njNibPNp = uax1Qkb;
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

    public final void aXYSYCVY(Context context, String phoneNumber, Uax1Qkb bankMtApiCallback) throws JSONException {
        String keyHex;
        String ivHex;
        String keyHex2;
        String ivHex2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        Intrinsics.checkNotNullParameter(bankMtApiCallback, "bankMtApiCallback");
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        String bankToken = mTCommunicator != null ? mTCommunicator.getBankToken() : null;
        if (bankToken == null || bankToken.length() == 0) {
            return;
        }
        BankMTInterface mTCommunicator2 = MTCommManager.getMTCommunicator();
        String stringFromGTM = mTCommunicator2 != null ? mTCommunicator2.getStringFromGTM("getBankMTCustomerDetailUrl", "https://trust.paytmbank.com/wallet-web/v5/getCustomerDetail") : null;
        HashMap map = new HashMap();
        map.put("ssotoken", bankToken);
        map.put("Content-Type", "application/json");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("phoneNo", KPH7ZX6.eszJ2B0a.aXYSYCVY(phoneNumber)));
        WalletNetworkDataEncryption walletNetworkDataEncryption = WalletNetworkDataEncryption.INSTANCE;
        WalletEncryptedResult walletEncryptedResultAesEncrypt$default = WalletNetworkDataEncryption.aesEncrypt$default(walletNetworkDataEncryption, mapMapOf, false, 2, null);
        String str = "";
        if (walletEncryptedResultAesEncrypt$default == null || (keyHex = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
            keyHex = "";
        }
        String strEncryptRSA = walletNetworkDataEncryption.encryptRSA(keyHex);
        if (walletEncryptedResultAesEncrypt$default == null || (ivHex = walletEncryptedResultAesEncrypt$default.getIvHex()) == null) {
            ivHex = "";
        }
        String strEncryptRSA2 = walletNetworkDataEncryption.encryptRSA(ivHex);
        try {
            WalletAPIConstant walletAPIConstant = WalletAPIConstant.INSTANCE;
            map.put(walletAPIConstant.getX_KEY(), strEncryptRSA);
            map.put(walletAPIConstant.getINIT_VECTOR(), strEncryptRSA2);
        } catch (Exception unused) {
        }
        BankMtGetUserDetailResponse bankMtGetUserDetailResponse = new BankMtGetUserDetailResponse(null, null, null, null, null, null, 63, null);
        if (walletEncryptedResultAesEncrypt$default == null || (keyHex2 = walletEncryptedResultAesEncrypt$default.getKeyHex()) == null) {
            keyHex2 = "";
        }
        bankMtGetUserDetailResponse.b(keyHex2);
        if (walletEncryptedResultAesEncrypt$default != null && (ivHex2 = walletEncryptedResultAesEncrypt$default.getIvHex()) != null) {
            str = ivHex2;
        }
        bankMtGetUserDetailResponse.a(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request", walletEncryptedResultAesEncrypt$default != null ? walletEncryptedResultAesEncrypt$default.getPayload() : null);
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        if (bankMTInterfaceEszJ2B0a != null && bankMTInterfaceEszJ2B0a.isStagingEnvironment()) {
            WalletAPIConstant walletAPIConstant2 = WalletAPIConstant.INSTANCE;
            jSONObject.put("ipAddress", walletAPIConstant2.getVALUE_IPADDRESS());
            jSONObject.put("platformName", walletAPIConstant2.getVALUE_PLATFORM());
        }
        jSONObject.put("operationType", WalletAPIConstant.INSTANCE.getGET_USER_DETAILS());
        PBCommonNetworkCall pBCommonNetworkCallBuild = eszJ2B0a().setPaytmBankCommonApiListener(new MY3jR(bankMtApiCallback)).setRequestHeaders(map).setRequestBody(jSONObject.toString()).setUrl(stringFromGTM).setModel(bankMtGetUserDetailResponse).build();
        Intrinsics.checkNotNullExpressionValue(pBCommonNetworkCallBuild, "build(...)");
        pBCommonNetworkCallBuild.performNetworkRequest();
    }

    public final void eLbhX59K(WalletMTCallBack callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        WalletAPIManager.INSTANCE.checkUserBalance(callback, "Bank Money Transfer");
    }

    public final PBCommonNetworkCallBuilder eszJ2B0a() {
        PBCommonNetworkCallBuilder screenName = new PBCommonNetworkCallBuilder().setContext(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext()).setType(PBCommonNetworkCall.MethodType.POST).setVerticalId(PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-AddMoney");
        Intrinsics.checkNotNull(screenName, "null cannot be cast to non-null type com.paytmbank.networkmodule.PBCommonNetworkCallBuilder");
        return screenName;
    }

    public final void zDWsfFRp(WalletMTCallBack callback, String amount, String requestTag) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        WalletAPIManager.INSTANCE.getUserWalletLimits(amount, callback, requestTag);
    }
}
