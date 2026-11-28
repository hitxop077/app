package net.one97.paytm;

import android.content.Context;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkResponse;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.CJRPGTokenList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Uax1Qkb {
    public static final Uax1Qkb eszJ2B0a = new Uax1Qkb();

    public final NetworkResponse aXYSYCVY(PBNetworkResponse pBNetworkResponse) {
        if (pBNetworkResponse != null) {
            return (NetworkResponse) net.one97.paytm.walletpassbook.MY3jR.aXYSYCVY(pBNetworkResponse, NetworkResponse.class);
        }
        return null;
    }

    public final NetworkCustomError dUI84(PBNetworkCustomError pBNetworkCustomError) {
        NetworkCustomError networkCustomError = new NetworkCustomError();
        networkCustomError.setNetworkResponse(eszJ2B0a.aXYSYCVY(pBNetworkCustomError != null ? pBNetworkCustomError.networkResponse : null));
        networkCustomError.setmAlertTitle(pBNetworkCustomError != null ? pBNetworkCustomError.getAlertTitle() : null);
        boolean z10 = false;
        networkCustomError.setStatusCode(pBNetworkCustomError != null ? pBNetworkCustomError.getStatusCode() : 0);
        networkCustomError.setAlertMessage(pBNetworkCustomError != null ? pBNetworkCustomError.getAlertMessage() : null);
        networkCustomError.setAkamaiError(pBNetworkCustomError != null && pBNetworkCustomError.isAkamaiError());
        networkCustomError.setRequestSent(pBNetworkCustomError != null && pBNetworkCustomError.isRequestSent());
        if (pBNetworkCustomError != null && pBNetworkCustomError.isRecoverable()) {
            z10 = true;
        }
        networkCustomError.setRecoverable(z10);
        networkCustomError.setUrl(pBNetworkCustomError != null ? pBNetworkCustomError.getUrl() : null);
        return networkCustomError;
    }

    public final PBNetworkResponse eLbhX59K(NetworkResponse networkResponse) {
        if (networkResponse != null) {
            return (PBNetworkResponse) net.one97.paytm.walletpassbook.MY3jR.aXYSYCVY(networkResponse, PBNetworkResponse.class);
        }
        return null;
    }

    public final PBPGTokenList eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
        if (!(iJRPaytmDataModel instanceof CJRPGTokenList)) {
            return null;
        }
        PBPGTokenList pBPGTokenList = new PBPGTokenList();
        CJRPGTokenList cJRPGTokenList = (CJRPGTokenList) iJRPaytmDataModel;
        pBPGTokenList.setPGTokenList(cJRPGTokenList.getPGTokenList());
        pBPGTokenList.setServerTime(cJRPGTokenList.getServerTime());
        pBPGTokenList.setUniqueRequestId(cJRPGTokenList.getUniqueRequestId());
        return pBPGTokenList;
    }

    public final PBNetworkDataModel ivfTYNl(IJRPaytmDataModel iJRPaytmDataModel) {
        PUGL0nwi pUGL0nwi = new PUGL0nwi();
        pUGL0nwi.setNetworkResponse(eszJ2B0a.eLbhX59K(iJRPaytmDataModel != null ? iJRPaytmDataModel.getNetworkResponse() : null));
        pUGL0nwi.setUniqueRequestId(iJRPaytmDataModel != null ? iJRPaytmDataModel.getUniqueRequestId() : null);
        return pUGL0nwi;
    }

    public final PBNetworkCustomError osx7Pl0E(NetworkCustomError networkCustomError) {
        PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
        pBNetworkCustomError.setNetworkResponse(eszJ2B0a.eLbhX59K(networkCustomError != null ? networkCustomError.networkResponse : null));
        pBNetworkCustomError.setmAlertTitle(networkCustomError != null ? networkCustomError.getAlertTitle() : null);
        boolean z10 = false;
        pBNetworkCustomError.setStatusCode(networkCustomError != null ? networkCustomError.getStatusCode() : 0);
        pBNetworkCustomError.setAlertMessage(networkCustomError != null ? networkCustomError.getAlertMessage() : null);
        pBNetworkCustomError.setAkamaiError(networkCustomError != null && networkCustomError.isAkamaiError());
        pBNetworkCustomError.setRequestSent(networkCustomError != null && networkCustomError.isRequestSent());
        if (networkCustomError != null && networkCustomError.isRecoverable()) {
            z10 = true;
        }
        pBNetworkCustomError.setRecoverable(z10);
        pBNetworkCustomError.setUrl(networkCustomError != null ? networkCustomError.getUrl() : null);
        return pBNetworkCustomError;
    }

    public final boolean zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p497q7.Lx1jI.roOlr(p497q7.Lx1jI.aNB31q(context), BankAppManager.INSTANCE.aXYSYCVY().getString(AddMoneyGTMConstants.AM_IS_P2P_SUPPORTED_VERSION, AddMoneyGTMConstants.AM_ENC_FETCH_USER_DEFAULT_VERSION));
    }
}
