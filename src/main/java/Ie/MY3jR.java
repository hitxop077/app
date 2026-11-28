package Ie;

import He.AAnYcst;
import He.RFQ3AA8;
import Je.XbU7b;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import net.one97.paytm.moneytransfer.postpayment.model.CheckStatusRequestModel;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.CreateMandateModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR implements RFQ3AA8 {
    public static MY3jR aXYSYCVY;
    public Context eszJ2B0a;

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
    }

    public static synchronized MY3jR eszJ2B0a(Context context) {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new MY3jR(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    @Override // He.RFQ3AA8
    public boolean bsO5Vo() {
        return ZTkvew3.gOqrBax(this.eszJ2B0a);
    }

    @Override // He.RFQ3AA8
    public String ivfTYNl() {
        String strBsO5Vo = XbU7b.aXYSYCVY(this.eszJ2B0a.getApplicationContext()).bsO5Vo("upi_plugin_common_token", "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    @Override // He.RFQ3AA8
    public int jAM6dcNA() {
        return 0;
    }

    @Override // He.RFQ3AA8
    public void qLLw0g() {
        try {
            QLaNltKD.aXYSYCVY(this.eszJ2B0a.getApplicationContext()).oZ7qYn("user_account_info", false);
            net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a.yxejkub(this.eszJ2B0a);
        } catch (Exception unused) {
        }
    }

    @Override // He.RFQ3AA8
    public void n84TFkA9() {
    }

    @Override // He.RFQ3AA8
    public void onDestroy() {
    }

    @Override // He.RFQ3AA8
    public void uTIfLNK0() {
    }

    @Override // He.RFQ3AA8
    public void osx7Pl0E(RFQ3AA8.MY3jR mY3jR) {
    }

    @Override // He.RFQ3AA8
    public void dUI84(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
    }

    @Override // He.RFQ3AA8
    public void oZ7qYn(CheckStatusRequestModel checkStatusRequestModel, AAnYcst aAnYcst) {
    }

    @Override // He.RFQ3AA8
    public void q1ORKN(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
    }

    @Override // He.RFQ3AA8
    public void uYRSwDm(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
    }

    @Override // He.RFQ3AA8
    public void zPJpxWz(He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel) {
    }

    @Override // He.RFQ3AA8
    public void mTWLV(Context context, p230hf.AAnYcst aAnYcst, Df.RFQ3AA8 rfq3aa8, CJRCommonNetworkCall.VerticalId verticalId) {
    }

    @Override // He.RFQ3AA8
    public void oyaOvpOs(Context context, CommonPayDataModel commonPayDataModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
    }

    @Override // He.RFQ3AA8
    public void rJCQt16(Context context, String str, String str2, Df.MY3jR mY3jR) {
    }

    @Override // He.RFQ3AA8
    public void rjljd6i(Context context, CreateMandateModel createMandateModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
    }

    @Override // He.RFQ3AA8
    public void rtsRj(Context context, LitePayModel litePayModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
    }

    @Override // He.RFQ3AA8
    public void yxejkub(Context context, CommonPayDataModel commonPayDataModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
    }
}
