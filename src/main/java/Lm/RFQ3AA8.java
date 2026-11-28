package Lm;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.AfGFIA;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Stack;
import net.one97.paytm.scanner.models.singleapi.Resource;
import net.one97.paytm.scanner.models.singleapi.SingleAPIResponseV2;
import net.one97.paytm.scanner.utils.HicDZW;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 {
    public static RFQ3AA8 aXYSYCVY;
    public static AfGFIA eLbhX59K = new AfGFIA();
    public Stack eszJ2B0a = new Stack();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public MY3jR(boolean z10, String str, String str2, Context context) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = context;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            RFQ3AA8.eLbhX59K.postValue(Resource.INSTANCE.error(networkCustomError));
            RFQ3AA8.this.eszJ2B0a.clear();
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof SingleAPIResponseV2) {
                Resource.Companion companion = Resource.INSTANCE;
                SingleAPIResponseV2 singleAPIResponseV2 = (SingleAPIResponseV2) companion.success((SingleAPIResponseV2) iJRPaytmDataModel).getData();
                if (singleAPIResponseV2 == null || singleAPIResponseV2.getBody() == null) {
                    return;
                }
                if (RFQ3AA8.eLbhX59K == null) {
                    RFQ3AA8.eLbhX59K = new AfGFIA();
                }
                String str = "";
                if (singleAPIResponseV2.getBody().getQrInfo() != null && singleAPIResponseV2.getBody().getQrInfo().getResponse() != null) {
                    String strOptString = singleAPIResponseV2.getBody().getQrInfo().getResponse().optString("qrCodeId", "");
                    if (this.njNibPNp) {
                        String strOptString2 = singleAPIResponseV2.getBody().getQrInfo().getResponse().optString("service", "");
                        if (!TextUtils.isEmpty(this.vo5p9AUA)) {
                            str = this.vo5p9AUA;
                        } else if (!TextUtils.isEmpty(this.gmzPK)) {
                            str = this.gmzPK;
                        }
                        net.one97.paytm.scanner.QRHandler.AAnYcst.bsO5Vo(TextUtils.isEmpty(strOptString2) || !("UTS".equals(strOptString2) || "DEEPLINK".equals(strOptString2)), str, HicDZW.eszJ2B0a.eszJ2B0a(this.zYD7SXW6, Ec.MY3jR.eszJ2B0a().getIntegerFromGTM(ScanPayGtmKeys.KEY_NEW_PAYTM_QR_ROLLOUT_ENABLED, -1)));
                    }
                    str = strOptString;
                }
                if (RFQ3AA8.this.eszJ2B0a.empty() || RFQ3AA8.this.eszJ2B0a.size() == 1) {
                    RFQ3AA8.eLbhX59K.postValue(companion.success(iJRPaytmDataModel));
                    RFQ3AA8.this.eszJ2B0a.clear();
                } else {
                    if (TextUtils.isEmpty(str) || !str.equalsIgnoreCase((String) RFQ3AA8.this.eszJ2B0a.peek())) {
                        return;
                    }
                    RFQ3AA8.eLbhX59K.postValue(companion.success(iJRPaytmDataModel));
                    RFQ3AA8.this.eszJ2B0a.clear();
                }
            }
        }
    }

    public static RFQ3AA8 osx7Pl0E() {
        if (aXYSYCVY == null) {
            aXYSYCVY = new RFQ3AA8();
            eLbhX59K = new AfGFIA();
        }
        return aXYSYCVY;
    }

    public AfGFIA dUI84() {
        return eLbhX59K;
    }

    public void ivfTYNl(Context context, String str, String str2, boolean z10, int i10) {
        oZ7qYn(context, str, str2, null, i10, z10);
    }

    public final void oZ7qYn(Context context, String str, String str2, String str3, int i10, boolean z10) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        this.eszJ2B0a.add(str2);
        zDWsfFRp();
        new AAnYcst().aXYSYCVY(context.getApplicationContext(), str, str2, str3, i10, new MY3jR(z10, str3, str2, context));
    }

    public void zDWsfFRp() {
        eLbhX59K = new AfGFIA();
    }
}
