package p445og;

import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import net.one97.paytm.oauth.utils.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class MY3jR implements PaytmCommonApiListener {
    public String njNibPNp;

    public MY3jR(String str) {
        this.njNibPNp = str;
    }

    public abstract void aXYSYCVY(String str, IJRPaytmDataModel iJRPaytmDataModel);

    public abstract void eszJ2B0a(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError);

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        eszJ2B0a(this.njNibPNp, i10, iJRPaytmDataModel, networkCustomError);
        UjGBKKw.zPJpxWz(i10, networkCustomError, null, 4, null);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        aXYSYCVY(this.njNibPNp, iJRPaytmDataModel);
    }
}
