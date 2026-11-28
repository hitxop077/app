package Td;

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
public final class MY3jR implements Rd.MY3jR, Sd.MY3jR {
    public Sd.AAnYcst aXYSYCVY;
    public Rd.AAnYcst eszJ2B0a;

    public MY3jR(Rd.AAnYcst aAnYcst, Sd.AAnYcst aAnYcst2) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = aAnYcst2;
    }

    @Override // Rd.MY3jR
    public void aXYSYCVY(String assetId) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Rd.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            aAnYcst.rjljd6i(true);
        }
        Sd.AAnYcst aAnYcst2 = this.aXYSYCVY;
        if (aAnYcst2 != null) {
            aAnYcst2.dUI84(this, assetId);
        }
    }

    @Override // Rd.MY3jR
    public void destroy() {
        Sd.AAnYcst.dUI84.eszJ2B0a();
    }

    @Override // Rd.MY3jR
    public void eLbhX59K(String str, String str2, String str3, String str4) {
        Rd.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            aAnYcst.rjljd6i(true);
        }
        Sd.AAnYcst aAnYcst2 = this.aXYSYCVY;
        if (aAnYcst2 != null) {
            aAnYcst2.ivfTYNl(this, str, str2, str3, str4, null);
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
        Rd.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            aAnYcst.rjljd6i(false);
        }
        if (iJRPaytmDataModel != null) {
            String str5 = "";
            if (iJRPaytmDataModel instanceof CJRAddRefundAmount) {
                CJRAddRefundAmount cJRAddRefundAmount = (CJRAddRefundAmount) iJRPaytmDataModel;
                CJRAccountBodyResponse body = cJRAddRefundAmount.getBody();
                if (body == null || (resultInfo4 = body.getResultInfo()) == null || (str3 = resultInfo4.get("resultStatus")) == null) {
                    str3 = "";
                }
                if (StringsKt.equals("S", str3, true)) {
                    Rd.AAnYcst aAnYcst2 = this.eszJ2B0a;
                    if (aAnYcst2 != null) {
                        aAnYcst2.rJCQt16(cJRAddRefundAmount);
                        return;
                    }
                    return;
                }
                CJRAccountBodyResponse body2 = cJRAddRefundAmount.getBody();
                if (body2 != null && (resultInfo3 = body2.getResultInfo()) != null && (str4 = resultInfo3.get("resultMsg")) != null) {
                    str5 = str4;
                }
                Rd.AAnYcst aAnYcst3 = this.eszJ2B0a;
                if (aAnYcst3 != null) {
                    aAnYcst3.zDWsfFRp(str5);
                    return;
                }
                return;
            }
            if (iJRPaytmDataModel instanceof CJRFetchRefundAccount) {
                CJRFetchRefundAccount cJRFetchRefundAccount = (CJRFetchRefundAccount) iJRPaytmDataModel;
                CJRAccountBodyResponse body3 = cJRFetchRefundAccount.getBody();
                if (body3 == null || (resultInfo2 = body3.getResultInfo()) == null || (str = resultInfo2.get("resultStatus")) == null) {
                    str = "";
                }
                if (StringsKt.equals("S", str, true)) {
                    Rd.AAnYcst aAnYcst4 = this.eszJ2B0a;
                    if (aAnYcst4 != null) {
                        aAnYcst4.n84TFkA9();
                        return;
                    }
                    return;
                }
                Rd.AAnYcst aAnYcst5 = this.eszJ2B0a;
                if (aAnYcst5 != null) {
                    aAnYcst5.rjljd6i(false);
                }
                CJRAccountBodyResponse body4 = cJRFetchRefundAccount.getBody();
                if (body4 != null && (resultInfo = body4.getResultInfo()) != null && (str2 = resultInfo.get("resultMsg")) != null) {
                    str5 = str2;
                }
                Rd.AAnYcst aAnYcst6 = this.eszJ2B0a;
                if (aAnYcst6 != null) {
                    aAnYcst6.zDWsfFRp(str5);
                }
            }
        }
    }

    @Override // Sd.MY3jR
    public void wtGiK9b(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Rd.AAnYcst aAnYcst = this.eszJ2B0a;
        if (aAnYcst != null) {
            aAnYcst.rjljd6i(false);
        }
        Rd.AAnYcst aAnYcst2 = this.eszJ2B0a;
        if (aAnYcst2 != null) {
            aAnYcst2.hOK23P5(error);
        }
    }
}
