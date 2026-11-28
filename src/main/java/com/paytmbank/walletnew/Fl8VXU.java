package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Fl8VXU implements VAi7Yi, DuP75 {
    public final String gmzPK;
    public final LWoSaCGL njNibPNp;
    public final MGkQJbs vo5p9AUA;

    public Fl8VXU(LWoSaCGL view, MGkQJbs addMoneyStatusRepository) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(addMoneyStatusRepository, "addMoneyStatusRepository");
        this.gmzPK = "AddMoneyStatusPresenter";
        this.njNibPNp = view;
        this.vo5p9AUA = addMoneyStatusRepository;
    }

    @Override // com.paytmbank.walletnew.VAi7Yi
    public void a() {
        this.vo5p9AUA.nyeBEo(this, this.gmzPK);
    }

    @Override // com.paytmbank.walletnew.ATpvim
    public void destroy() {
        this.vo5p9AUA.a(this.gmzPK);
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onError(PBNetworkCustomError pBNetworkCustomError) {
        this.njNibPNp.onSessionTimeoutError(pBNetworkCustomError);
    }

    @Override // com.paytmbank.walletnew.DuP75
    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
        if (pBNetworkDataModel instanceof NTSBUX) {
            this.njNibPNp.a(pBNetworkDataModel);
        }
    }
}
