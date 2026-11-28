package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface DuP75 {
    void onError(PBNetworkCustomError pBNetworkCustomError);

    void onSuccess(PBNetworkDataModel pBNetworkDataModel);
}
