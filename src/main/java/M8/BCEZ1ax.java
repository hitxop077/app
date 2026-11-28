package M8;

import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import kotlin.Result;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class BCEZ1ax implements PBNetworkCommonApiListener {
    public final /* synthetic */ AAnYcst gmzPK;
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public BCEZ1ax(kotlinx.coroutines.VI3TfJlk vI3TfJlk, String str, AAnYcst aAnYcst) {
        this.njNibPNp = vI3TfJlk;
        this.vo5p9AUA = str;
        this.gmzPK = aAnYcst;
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public final void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        if (pBNetworkCustomError != null) {
            pBNetworkCustomError.getStatusCode();
        }
        if (pBNetworkCustomError != null) {
            try {
                pBNetworkCustomError.printStackTrace();
            } catch (Exception e10) {
                e10.getMessage();
                return;
            }
        }
        if (this.njNibPNp.isActive()) {
            this.njNibPNp.resumeWith(Result.m429constructorimpl(null));
        }
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public final void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
        if (pBNetworkDataModel != null) {
            BankPPSFileDownloadUtils.INSTANCE.saveJsonFile(this.gmzPK.eszJ2B0a, this.vo5p9AUA, pBNetworkDataModel);
        }
        try {
            if (this.njNibPNp.isActive()) {
                this.njNibPNp.resumeWith(Result.m429constructorimpl(pBNetworkDataModel));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
