package Td;

import Rd.LNd998w;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.impsdatamodel.CJRAccountBodyResponse;
import net.one97.paytm.common.entity.impsdatamodel.CJRFetchRefundAccount;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 implements Rd.RFQ3AA8, Sd.MY3jR {
    public Sd.AAnYcst aXYSYCVY;
    public LNd998w eszJ2B0a;

    public RFQ3AA8(LNd998w lNd998w, Sd.AAnYcst aAnYcst) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = aAnYcst;
    }

    @Override // Rd.RFQ3AA8
    public void aXYSYCVY() {
        LNd998w lNd998w = this.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.rjljd6i(true);
        }
        Sd.AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.osx7Pl0E(this);
        }
    }

    @Override // Rd.RFQ3AA8
    public void destroy() {
        Sd.AAnYcst.dUI84.eszJ2B0a();
    }

    @Override // Sd.MY3jR
    public void eszJ2B0a(IJRPaytmDataModel iJRPaytmDataModel) {
        String str;
        String str2;
        HashMap<String, String> resultInfo;
        String str3;
        HashMap<String, String> resultInfo2;
        HashMap<String, String> resultInfo3;
        LNd998w lNd998w = this.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.rjljd6i(false);
        }
        if (iJRPaytmDataModel == null || !(iJRPaytmDataModel instanceof CJRFetchRefundAccount)) {
            return;
        }
        CJRFetchRefundAccount cJRFetchRefundAccount = (CJRFetchRefundAccount) iJRPaytmDataModel;
        CJRAccountBodyResponse body = cJRFetchRefundAccount.getBody();
        String str4 = "";
        if (body == null || (resultInfo3 = body.getResultInfo()) == null || (str = resultInfo3.get("resultStatus")) == null) {
            str = "";
        }
        if (!StringsKt.equals("S", str, true)) {
            CJRAccountBodyResponse body2 = cJRFetchRefundAccount.getBody();
            if (body2 == null || (resultInfo2 = body2.getResultInfo()) == null || (str2 = resultInfo2.get("resultStatus")) == null) {
                str2 = "";
            }
            if (!StringsKt.equals("F", str2, true)) {
                CJRAccountBodyResponse body3 = cJRFetchRefundAccount.getBody();
                if (body3 != null && (resultInfo = body3.getResultInfo()) != null && (str3 = resultInfo.get("resultMsg")) != null) {
                    str4 = str3;
                }
                LNd998w lNd998w2 = this.eszJ2B0a;
                if (lNd998w2 != null) {
                    lNd998w2.zDWsfFRp(str4);
                    return;
                }
                return;
            }
        }
        LNd998w lNd998w3 = this.eszJ2B0a;
        if (lNd998w3 != null) {
            lNd998w3.ceTXybVl(cJRFetchRefundAccount);
        }
    }

    @Override // Rd.RFQ3AA8
    public void start() {
        aXYSYCVY();
    }

    @Override // Sd.MY3jR
    public void wtGiK9b(NetworkCustomError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LNd998w lNd998w = this.eszJ2B0a;
        if (lNd998w != null) {
            lNd998w.rjljd6i(false);
        }
        LNd998w lNd998w2 = this.eszJ2B0a;
        if (lNd998w2 != null) {
            lNd998w2.wtGiK9b(error);
        }
    }
}
