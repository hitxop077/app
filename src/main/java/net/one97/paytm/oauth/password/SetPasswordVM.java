package net.one97.paytm.oauth.password;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import p261ig.JmXmcSi;
import p323kg.RFQ3AA8;
import p475pg.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SetPasswordVM extends Q5YIo {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ AfGFIA njNibPNp;

        public MY3jR(AfGFIA afGFIA) {
            this.njNibPNp = afGFIA;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            this.njNibPNp.setValue(JmXmcSi.eszJ2B0a(new U080F(i10, iJRPaytmDataModel), networkCustomError));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            this.njNibPNp.setValue(JmXmcSi.ivfTYNl(iJRPaytmDataModel));
        }
    }

    public ZKBAd hdY4U1I(Context context, String str) {
        AfGFIA afGFIA = new AfGFIA();
        RFQ3AA8.rjljd6i(context, new MY3jR(afGFIA), str);
        return afGFIA;
    }
}
