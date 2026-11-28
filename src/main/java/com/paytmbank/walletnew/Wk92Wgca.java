package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Wk92Wgca implements KvB4f, DuP75 {
    public final Lz95qjo gmzPK;
    public final VvCWING njNibPNp;
    public final String vo5p9AUA;
    public final int zYD7SXW6;

    public Wk92Wgca(VvCWING vvCWING, Lz95qjo repository, int i10) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.njNibPNp = vvCWING;
        this.vo5p9AUA = "SourceWalletPresenter";
        this.gmzPK = repository;
        this.zYD7SXW6 = i10;
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void destroy() {
        this.gmzPK.a(this.vo5p9AUA);
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        VvCWING vvCWING = this.njNibPNp;
        if (vvCWING == null) {
            return;
        }
        vvCWING.showLoader(false);
        if (pBNetworkCustomError == null || TextUtils.isEmpty(pBNetworkCustomError.getMessage())) {
            return;
        }
        String message = pBNetworkCustomError.getMessage();
        String string = message != null ? message.toString() : null;
        Intrinsics.checkNotNull(string);
        if (StringsKt.contains$default((CharSequence) AddMoneyConstants.ADD_MONEY_SESSION_TIMEOUT_CODES, (CharSequence) string, false, 2, (Object) null)) {
            this.njNibPNp.onSessionTimeoutError(pBNetworkCustomError);
        }
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        VvCWING vvCWING = this.njNibPNp;
        if (vvCWING == null) {
            return;
        }
        vvCWING.showLoader(false);
        if (!(pBNetworkDataModel instanceof PxxW8Q1)) {
            this.njNibPNp.i();
            return;
        }
        PxxW8Q1 pxxW8Q1 = (PxxW8Q1) pBNetworkDataModel;
        if (pxxW8Q1.a() != null && pxxW8Q1.a().c() != null) {
            Intrinsics.checkNotNullExpressionValue(pxxW8Q1.a().c(), "getStatusTxnWiseResponse(...)");
            this.njNibPNp.oyaOvpOs(pxxW8Q1);
            return;
        }
        if (pxxW8Q1.b() != null) {
            Boolean boolValueOf = null;
            if ((StringsKt.equals$default(pxxW8Q1.b(), AddMoneyConstants.ERROR_CODE_FOR_TXN_VALIDATION_LIMIT_BREACH, false, 2, null) || pxxW8Q1.b().equals(AddMoneyConstants.ERROR_CODE_FOR_TXN_VALIDATION_NON_KYC_USERS)) && pxxW8Q1.c() != null) {
                String strC = pxxW8Q1.c();
                if (strC != null) {
                    boolValueOf = Boolean.valueOf(strC.length() == 0);
                }
                Intrinsics.checkNotNull(boolValueOf);
                if (!boolValueOf.booleanValue()) {
                    this.njNibPNp.showErrorDialog(pxxW8Q1.c());
                    return;
                }
            }
        }
        this.njNibPNp.i();
    }

    @Override // com.paytmbank.walletnew.KvB4f
    public void osx7Pl0E(String str, String str2, String str3) {
        VvCWING vvCWING = this.njNibPNp;
        Intrinsics.checkNotNull(vvCWING);
        vvCWING.showLoader(true);
        this.gmzPK.oyaOvpOs(str, str2, str3, this.vo5p9AUA, this);
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void start() {
        VvCWING vvCWING = this.njNibPNp;
        Intrinsics.checkNotNull(vvCWING);
        vvCWING.g();
    }
}
