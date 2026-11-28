package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class STpyeugG implements Qhv76 {
    public final JnqQe gmzPK;
    public final String njNibPNp;
    public final HKw5x78 vo5p9AUA;
    public final CJRAddMoneyHelper zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements DuP75 {
        public AAnYcst() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            PBNetworkCustomError.ErrorType errorType;
            STpyeugG.this.vo5p9AUA.showLoader(false);
            STpyeugG.this.vo5p9AUA.onWalletLimitFailure((pBNetworkCustomError == null || (errorType = pBNetworkCustomError.getErrorType()) == null) ? null : errorType.name(), pBNetworkCustomError != null ? pBNetworkCustomError.getAlertMessage() : null);
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.common.model.SendMoneyP2PLimitStatusModel");
            C1k2Sj3f c1k2Sj3fA = ((LvBO3W5A) pBNetworkDataModel).a();
            Intrinsics.checkNotNullExpressionValue(c1k2Sj3fA, "getResponse(...)");
            if (c1k2Sj3fA.c()) {
                STpyeugG.this.vo5p9AUA.showLoader(false);
                STpyeugG.this.vo5p9AUA.onWalletLimitFailure(null, c1k2Sj3fA.b());
            } else if (StringsKt.equals(AddMoneyConstants.ADD_MONEY_DESTINATION_GV, c1k2Sj3fA.a(), true)) {
                STpyeugG.this.vo5p9AUA.onWalletLimitSuccess();
            } else {
                STpyeugG.this.vo5p9AUA.showLoader(false);
                STpyeugG.this.vo5p9AUA.onWalletLimitFailure(null, c1k2Sj3fA.b());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements DuP75 {
        public MY3jR() {
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onError(PBNetworkCustomError pBNetworkCustomError) {
            byte[] data;
            STpyeugG.this.vo5p9AUA.showLoader(false);
            if (pBNetworkCustomError == null) {
                STpyeugG.this.vo5p9AUA.onPaymentCombinationError(null);
                return;
            }
            try {
                PBNetworkResponse pBNetworkResponse = pBNetworkCustomError.networkResponse;
                if (pBNetworkResponse != null && (data = pBNetworkResponse.data) != null) {
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    JsonElement jsonElement = new JsonParser().parse(new String(data, Charsets.UTF_8));
                    Intrinsics.checkNotNull(jsonElement, "null cannot be cast to non-null type com.google.gson.JsonObject");
                    JsonObject jsonObject = (JsonObject) jsonElement;
                    String asString = jsonObject.get("errorCode").getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                    pBNetworkCustomError.setmAlertTitle(asString);
                    String asString2 = jsonObject.get("message").getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                    pBNetworkCustomError.setAlertMessage(asString2);
                    if (StringsKt.equals("BT_INV_435", asString, true)) {
                        pBNetworkCustomError.setAlertMessage(null);
                    } else if (StringsKt.equals("BT_ISE_436", asString, true)) {
                        STpyeugG.this.vo5p9AUA.showSessionTimeOut();
                        return;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (StringsKt.equals("BT_INV_435", pBNetworkCustomError.getAlertTitle(), true)) {
                STpyeugG.this.vo5p9AUA.onPaymentCombinationError(pBNetworkCustomError.getAlertMessage());
            } else {
                STpyeugG.this.vo5p9AUA.onPaymentCombinationError(pBNetworkCustomError.getAlertMessage());
            }
        }

        @Override // com.paytmbank.walletnew.DuP75
        public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
            STpyeugG.this.vo5p9AUA.showLoader(false);
            if (!(pBNetworkDataModel instanceof BgOcqi)) {
                STpyeugG.this.vo5p9AUA.onPaymentCombinationError(null);
                return;
            }
            BgOcqi bgOcqi = (BgOcqi) pBNetworkDataModel;
            if (bgOcqi.a() == null || bgOcqi.a().size() <= 0) {
                STpyeugG.this.vo5p9AUA.onPaymentCombinationError(null);
                return;
            }
            for (BgOcqi.N1vNRFSd n1vNRFSd : bgOcqi.a()) {
                if (StringsKt.equals(n1vNRFSd.eszJ2B0a().aXYSYCVY(), "WALLET", true)) {
                    STpyeugG.this.vo5p9AUA.onPaymentCombinationSuccess(n1vNRFSd.eszJ2B0a().eszJ2B0a(), n1vNRFSd.eszJ2B0a().eLbhX59K());
                    return;
                }
            }
            STpyeugG.this.vo5p9AUA.onPaymentCombinationError(null);
        }
    }

    public STpyeugG(HKw5x78 view, JnqQe repository, CJRAddMoneyHelper addMoneyHelper) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(addMoneyHelper, "addMoneyHelper");
        this.njNibPNp = "AddMoneyToGVPresenter";
        this.vo5p9AUA = view;
        this.gmzPK = repository;
        this.zYD7SXW6 = addMoneyHelper;
        if (addMoneyHelper != null) {
            addMoneyHelper.setIsForGiftVoucher(true);
        }
    }

    @Override // com.paytmbank.walletnew.Qhv76
    public void a(boolean z10) {
        double amount = this.vo5p9AUA.getAmount();
        if (Double.compare(amount, 0.0d) == 0) {
            return;
        }
        String mobileNumber = this.vo5p9AUA.getMobileNumber();
        if (TextUtils.isEmpty(mobileNumber)) {
            return;
        }
        Intrinsics.checkNotNull(mobileNumber);
        if (mobileNumber.length() != 10) {
            return;
        }
        this.vo5p9AUA.showLoader(true);
        this.zYD7SXW6.addGV(amount, mobileNumber, this.vo5p9AUA.getGiftMessage(), this.vo5p9AUA.getReceiverName(), z10);
    }

    @Override // com.paytmbank.walletnew.Qhv76
    public void d(String str) {
        this.vo5p9AUA.showLoader(true);
        this.gmzPK.yxejkub(new MY3jR(), str, this.njNibPNp);
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void destroy() {
        this.gmzPK.a(this.njNibPNp);
    }

    @Override // com.paytmbank.walletnew.Qhv76
    public void ivfTYNl(double d10, String str, boolean z10) {
        this.vo5p9AUA.showLoader(true);
        this.gmzPK.q1ORKN(new AAnYcst(), this.njNibPNp, d10, str, z10);
    }
}
