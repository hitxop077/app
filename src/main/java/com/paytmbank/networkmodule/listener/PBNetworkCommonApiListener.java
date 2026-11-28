package com.paytmbank.networkmodule.listener;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface PBNetworkCommonApiListener {
    void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError);

    void onApiSuccess(PBNetworkDataModel pBNetworkDataModel);
}
