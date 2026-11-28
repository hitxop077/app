package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.walletlanding.model.WalletCommonErrorRes;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Foexg {
    public static final WalletCommonErrorRes eszJ2B0a(PBNetworkCustomError pBNetworkCustomError) {
        PBNetworkResponse pBNetworkResponse;
        Integer numValueOf = null;
        String message = pBNetworkCustomError != null ? pBNetworkCustomError.getMessage() : null;
        String url = pBNetworkCustomError != null ? pBNetworkCustomError.getUrl() : null;
        if (pBNetworkCustomError != null && (pBNetworkResponse = pBNetworkCustomError.networkResponse) != null) {
            numValueOf = Integer.valueOf(pBNetworkResponse.statusCode);
        }
        return new WalletCommonErrorRes(message, numValueOf, url);
    }
}
