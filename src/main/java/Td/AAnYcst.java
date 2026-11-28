package Td;

import Rd.N1vNRFSd;
import Rd.XbU7b;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.impsdatamodel.CJRAccountBodyResponse;
import net.one97.paytm.common.entity.impsdatamodel.CJRAddRefundAmount;
import net.one97.paytm.common.entity.impsdatamodel.CJRFetchRefundAccount;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst implements N1vNRFSd, Sd.MY3jR {
    public Sd.AAnYcst aXYSYCVY;
    public XbU7b eszJ2B0a;

    public AAnYcst(XbU7b xbU7b, Sd.AAnYcst aAnYcst) {
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = aAnYcst;
    }

    @Override // Rd.N1vNRFSd
    public void aXYSYCVY(String assetId) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b != null) {
            xbU7b.rjljd6i(true);
        }
        Sd.AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.dUI84(this, assetId);
        }
    }

    @Override // Rd.N1vNRFSd
    public void eLbhX59K(String str, String str2, String str3, String str4, String str5) {
        XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b != null) {
            xbU7b.rjljd6i(true);
        }
        Sd.AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.ivfTYNl(this, str, str2, str3, str4, str5);
        }
    }

    @Override // Sd.MY3jR
    public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
        String str;
        HashMap<String, String> resultInfo;
        String str2;
        HashMap<String, String> resultInfo2;
        String str3;
        HashMap<String, String> resultInfo3;
        String str4;
        HashMap<String, String> resultInfo4;
        XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b != null) {
            xbU7b.rjljd6i(false);
        }
        String str5 = "";
        if (iJRPaytmDataModel != null && (iJRPaytmDataModel instanceof CJRFetchRefundAccount)) {
            CJRFetchRefundAccount cJRFetchRefundAccount = (CJRFetchRefundAccount) iJRPaytmDataModel;
            CJRAccountBodyResponse body = cJRFetchRefundAccount.getBody();
            if (body == null || (resultInfo4 = body.getResultInfo()) == null || (str3 = resultInfo4.get("resultStatus")) == null) {
                str3 = "";
            }
            if (StringsKt.equals("S", str3, true)) {
                XbU7b xbU7b2 = this.eszJ2B0a;
                if (xbU7b2 != null) {
                    xbU7b2.n84TFkA9();
                    return;
                }
                return;
            }
            CJRAccountBodyResponse body2 = cJRFetchRefundAccount.getBody();
            if (body2 != null && (resultInfo3 = body2.getResultInfo()) != null && (str4 = resultInfo3.get("resultMsg")) != null) {
                str5 = str4;
            }
            XbU7b xbU7b3 = this.eszJ2B0a;
            if (xbU7b3 != null) {
                xbU7b3.zDWsfFRp(str5);
                return;
            }
            return;
        }
        if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJRAddRefundAmount)) {
            return;
        }
        CJRAddRefundAmount cJRAddRefundAmount = (CJRAddRefundAmount) iJRPaytmDataModel;
        CJRAccountBodyResponse body3 = cJRAddRefundAmount.getBody();
        if (body3 == null || (resultInfo2 = body3.getResultInfo()) == null || (str = resultInfo2.get("resultStatus")) == null) {
            str = "";
        }
        if (StringsKt.equals("S", str, true)) {
            XbU7b xbU7b4 = this.eszJ2B0a;
            if (xbU7b4 != null) {
                xbU7b4.rJCQt16(cJRAddRefundAmount);
                return;
            }
            return;
        }
        CJRAccountBodyResponse body4 = cJRAddRefundAmount.getBody();
        if (body4 != null && (resultInfo = body4.getResultInfo()) != null && (str2 = resultInfo.get("resultMsg")) != null) {
            str5 = str2;
        }
        XbU7b xbU7b5 = this.eszJ2B0a;
        if (xbU7b5 != null) {
            xbU7b5.zDWsfFRp(str5);
        }
    }

    @Override // Sd.MY3jR
    public void wtGiK9b(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        XbU7b xbU7b = this.eszJ2B0a;
        if (xbU7b != null) {
            xbU7b.rjljd6i(false);
        }
        XbU7b xbU7b2 = this.eszJ2B0a;
        if (xbU7b2 != null) {
            xbU7b2.hOK23P5(error);
        }
    }
}
