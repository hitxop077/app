package Ml;

import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR implements PaytmCommonApiListener, HicDZW, JQAVH {
    public PaytmCommonApiListener gmzPK;
    public HicDZW njNibPNp;
    public JQAVH vo5p9AUA;
    public Object xINpNt2d;
    public String zYD7SXW6;

    public MY3jR(JQAVH jqavh, String str) {
        this.vo5p9AUA = jqavh;
        this.zYD7SXW6 = str;
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        pz7TsV(this.zYD7SXW6, i10, iJRPaytmDataModel, networkCustomError, this.xINpNt2d);
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        sisiEl(this.zYD7SXW6, iJRPaytmDataModel, this.xINpNt2d);
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String str, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
        JQAVH jqavh = this.vo5p9AUA;
        if (jqavh != null) {
            jqavh.pz7TsV(str, i10, iJRPaytmDataModel, networkCustomError, obj);
            return;
        }
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW != null) {
            hicDZW.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
            return;
        }
        PaytmCommonApiListener paytmCommonApiListener = this.gmzPK;
        if (paytmCommonApiListener != null) {
            paytmCommonApiListener.handleErrorCode(i10, iJRPaytmDataModel, networkCustomError);
        }
    }

    @Override // Ml.JQAVH
    public void sisiEl(String str, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
        JQAVH jqavh = this.vo5p9AUA;
        if (jqavh != null) {
            jqavh.sisiEl(str, iJRPaytmDataModel, obj);
            return;
        }
        HicDZW hicDZW = this.njNibPNp;
        if (hicDZW != null) {
            hicDZW.onApiSuccess(iJRPaytmDataModel);
            return;
        }
        PaytmCommonApiListener paytmCommonApiListener = this.gmzPK;
        if (paytmCommonApiListener != null) {
            paytmCommonApiListener.onApiSuccess(iJRPaytmDataModel);
        }
    }

    public MY3jR(JQAVH jqavh, String str, Object obj) {
        this.vo5p9AUA = jqavh;
        this.zYD7SXW6 = str;
        this.xINpNt2d = obj;
    }
}
