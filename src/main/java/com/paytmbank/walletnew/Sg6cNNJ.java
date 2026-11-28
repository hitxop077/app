package com.paytmbank.walletnew;

import android.text.TextUtils;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Sg6cNNJ implements S9Hj6Bxi, DuP75 {
    public final Vq0zTrP6 gmzPK;
    public final String njNibPNp = "SourceOtherBankPresenter";
    public final JyjRhy vo5p9AUA;
    public final int xINpNt2d;
    public final String zYD7SXW6;

    public Sg6cNNJ(JyjRhy jyjRhy, Vq0zTrP6 vq0zTrP6, int i10, String str) {
        this.vo5p9AUA = jyjRhy;
        this.gmzPK = vq0zTrP6;
        this.xINpNt2d = i10;
        this.zYD7SXW6 = str;
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void destroy() {
        this.gmzPK.a("SourceOtherBankPresenter");
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        JyjRhy jyjRhy = this.vo5p9AUA;
        if (jyjRhy == null) {
            return;
        }
        jyjRhy.showLoader(false);
        if (pBNetworkCustomError == null || TextUtils.isEmpty(pBNetworkCustomError.getMessage()) || !AddMoneyConstants.ADD_MONEY_SESSION_TIMEOUT_CODES.contains(pBNetworkCustomError.getMessage())) {
            return;
        }
        this.vo5p9AUA.onSessionTimeoutError(pBNetworkCustomError);
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        JyjRhy jyjRhy = this.vo5p9AUA;
        if (jyjRhy == null) {
            return;
        }
        if (pBNetworkDataModel instanceof V1NyTkH) {
            V1NyTkH v1NyTkH = (V1NyTkH) pBNetworkDataModel;
            jyjRhy.a(v1NyTkH.b(), v1NyTkH.d());
        } else if (pBNetworkDataModel instanceof FGC3qkj) {
            this.vo5p9AUA.eTQUrp(((FGC3qkj) pBNetworkDataModel).a());
        }
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void start() {
        this.gmzPK.sMxPLer(this, "SourceOtherBankPresenter");
    }
}
