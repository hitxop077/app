package He;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import net.one97.paytm.moneytransfer.postpayment.model.CheckStatusRequestModel;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.CreateMandateModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class LNd998w implements RFQ3AA8 {
    public static LNd998w eLbhX59K;
    public final RFQ3AA8 aXYSYCVY;
    public final RFQ3AA8 eszJ2B0a;

    public LNd998w(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        this.eszJ2B0a = rfq3aa8;
        this.aXYSYCVY = rfq3aa9;
    }

    public static LNd998w eszJ2B0a(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        if (eLbhX59K == null) {
            eLbhX59K = new LNd998w(rfq3aa8, rfq3aa9);
        }
        return eLbhX59K;
    }

    @Override // He.RFQ3AA8
    public boolean bsO5Vo() {
        return this.eszJ2B0a.bsO5Vo();
    }

    @Override // He.RFQ3AA8
    public void dUI84(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        this.aXYSYCVY.dUI84(mY3jR, upiPluginCommonPayRequestModelPlugin);
    }

    @Override // He.RFQ3AA8
    public String ivfTYNl() {
        return this.eszJ2B0a.ivfTYNl();
    }

    @Override // He.RFQ3AA8
    public int jAM6dcNA() {
        return this.aXYSYCVY.jAM6dcNA();
    }

    @Override // He.RFQ3AA8
    public void mTWLV(Context context, p230hf.AAnYcst aAnYcst, Df.RFQ3AA8 rfq3aa8, CJRCommonNetworkCall.VerticalId verticalId) {
        this.aXYSYCVY.mTWLV(context, aAnYcst, rfq3aa8, verticalId);
    }

    @Override // He.RFQ3AA8
    public void n84TFkA9() {
        this.aXYSYCVY.n84TFkA9();
    }

    @Override // He.RFQ3AA8
    public void oZ7qYn(CheckStatusRequestModel checkStatusRequestModel, AAnYcst aAnYcst) {
        this.aXYSYCVY.oZ7qYn(checkStatusRequestModel, aAnYcst);
    }

    @Override // He.RFQ3AA8
    public void onDestroy() {
        this.aXYSYCVY.onDestroy();
    }

    @Override // He.RFQ3AA8
    public void osx7Pl0E(RFQ3AA8.MY3jR mY3jR) {
        this.aXYSYCVY.osx7Pl0E(mY3jR);
    }

    @Override // He.RFQ3AA8
    public void oyaOvpOs(Context context, CommonPayDataModel commonPayDataModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
        this.aXYSYCVY.oyaOvpOs(context, commonPayDataModel, aAnYcst, verticalId);
    }

    @Override // He.RFQ3AA8
    public void q1ORKN(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        this.aXYSYCVY.q1ORKN(mY3jR, upiPluginCommonPayRequestModelPlugin);
    }

    @Override // He.RFQ3AA8
    public void qLLw0g() {
        this.eszJ2B0a.qLLw0g();
    }

    @Override // He.RFQ3AA8
    public void rJCQt16(Context context, String str, String str2, Df.MY3jR mY3jR) {
        this.aXYSYCVY.rJCQt16(context, str, str2, mY3jR);
    }

    @Override // He.RFQ3AA8
    public void rjljd6i(Context context, CreateMandateModel createMandateModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
        this.aXYSYCVY.rjljd6i(context, createMandateModel, aAnYcst, verticalId);
    }

    @Override // He.RFQ3AA8
    public void rtsRj(Context context, LitePayModel litePayModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
        this.aXYSYCVY.rtsRj(context, litePayModel, aAnYcst, verticalId);
    }

    @Override // He.RFQ3AA8
    public void uTIfLNK0() {
        this.aXYSYCVY.uTIfLNK0();
    }

    @Override // He.RFQ3AA8
    public void uYRSwDm(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin) {
        this.aXYSYCVY.uYRSwDm(mY3jR, upiPluginCommonPayRequestModelPlugin);
    }

    @Override // He.RFQ3AA8
    public void yxejkub(Context context, CommonPayDataModel commonPayDataModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId) {
        this.aXYSYCVY.yxejkub(context, commonPayDataModel, aAnYcst, verticalId);
    }

    @Override // He.RFQ3AA8
    public void zPJpxWz(MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel) {
        this.aXYSYCVY.zPJpxWz(mY3jR, checkStatusRequestModel);
    }
}
