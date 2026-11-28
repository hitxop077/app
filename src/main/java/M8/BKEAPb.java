package M8;

import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import kotlin.Result;
import kotlin.coroutines.SafeContinuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class BKEAPb implements PBNetworkCommonApiListener {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ SafeContinuation njNibPNp;
    public final /* synthetic */ AAnYcst vo5p9AUA;

    public BKEAPb(SafeContinuation safeContinuation, AAnYcst aAnYcst, String str) {
        this.njNibPNp = safeContinuation;
        this.vo5p9AUA = aAnYcst;
        this.gmzPK = str;
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public final void handleErrorCode(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
        if (pBNetworkCustomError != null) {
            pBNetworkCustomError.printStackTrace();
        }
        this.njNibPNp.resumeWith(Result.m429constructorimpl(null));
    }

    @Override // com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener
    public final void onApiSuccess(PBNetworkDataModel pBNetworkDataModel) {
        if (pBNetworkDataModel != null) {
            AAnYcst aAnYcst = this.vo5p9AUA;
            BankPPSFileDownloadUtils.INSTANCE.saveAudioFile(aAnYcst.eszJ2B0a, this.gmzPK, pBNetworkDataModel);
        }
        this.njNibPNp.resumeWith(Result.m429constructorimpl(pBNetworkDataModel));
    }
}
