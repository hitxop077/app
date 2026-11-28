package He;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import net.one97.paytm.moneytransfer.postpayment.model.CheckStatusRequestModel;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginCommonPayRequestModelPlugin;
import net.one97.paytm.pluginupi.common.repository.GU39Hcg;
import net.one97.paytm.upi.ppsmapper.CommonPayDataModel;
import net.one97.paytm.upi.ppsmapper.CreateMandateModel;
import net.one97.paytm.upi.ppsmapper.LitePayModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(HashMap map);
    }

    boolean bsO5Vo();

    void dUI84(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin);

    String ivfTYNl();

    int jAM6dcNA();

    void mTWLV(Context context, p230hf.AAnYcst aAnYcst, Df.RFQ3AA8 rfq3aa8, CJRCommonNetworkCall.VerticalId verticalId);

    void n84TFkA9();

    void oZ7qYn(CheckStatusRequestModel checkStatusRequestModel, AAnYcst aAnYcst);

    void onDestroy();

    void osx7Pl0E(MY3jR mY3jR);

    void oyaOvpOs(Context context, CommonPayDataModel commonPayDataModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId);

    void q1ORKN(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin);

    void qLLw0g();

    void rJCQt16(Context context, String str, String str2, Df.MY3jR mY3jR);

    void rjljd6i(Context context, CreateMandateModel createMandateModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId);

    void rtsRj(Context context, LitePayModel litePayModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId);

    void uTIfLNK0();

    void uYRSwDm(GU39Hcg.MY3jR mY3jR, UpiPluginCommonPayRequestModelPlugin upiPluginCommonPayRequestModelPlugin);

    void yxejkub(Context context, CommonPayDataModel commonPayDataModel, Df.AAnYcst aAnYcst, CJRCommonNetworkCall.VerticalId verticalId);

    void zPJpxWz(He.MY3jR mY3jR, CheckStatusRequestModel checkStatusRequestModel);
}
