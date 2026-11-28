package p329km;

import Il.N1vNRFSd;
import android.text.TextUtils;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import org.json.JSONException;
import p298jm.AXWzg4r;
import p298jm.NUIvmoc;
import p298jm.O5Z56VT6;
import p481pm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 implements O5Z56VT6, NUIvmoc {
    public N1vNRFSd aXYSYCVY;
    public CJROrderSummary eLbhX59K;
    public AXWzg4r eszJ2B0a;

    public W7Cnq5(AXWzg4r aXWzg4r, N1vNRFSd n1vNRFSd, CJROrderSummary cJROrderSummary) {
        this.eszJ2B0a = aXWzg4r;
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = cJROrderSummary;
    }

    @Override // p298jm.O5Z56VT6
    public void aXYSYCVY(int i10, String str) {
        N1vNRFSd n1vNRFSd;
        N1vNRFSd n1vNRFSd2;
        N1vNRFSd n1vNRFSd3;
        if (i10 == 0) {
            zDWsfFRp("0");
            return;
        }
        if (i10 == 1) {
            if (TextUtils.isEmpty(str) || (n1vNRFSd = this.aXYSYCVY) == null) {
                return;
            }
            n1vNRFSd.ivfTYNl("1", this, str, AAnYcst.eszJ2B0a.rtsRj());
            return;
        }
        if (i10 == 2) {
            if (TextUtils.isEmpty(str) || (n1vNRFSd2 = this.aXYSYCVY) == null) {
                return;
            }
            n1vNRFSd2.qLLw0g("2", this, str, AAnYcst.eszJ2B0a.rtsRj());
            return;
        }
        if (i10 != 3 || TextUtils.isEmpty(str) || (n1vNRFSd3 = this.aXYSYCVY) == null) {
            return;
        }
        n1vNRFSd3.oZ7qYn("3", this, str, AAnYcst.eszJ2B0a.rtsRj());
    }

    @Override // p298jm.NUIvmoc
    public void eLbhX59K(String tag, IJRPaytmDataModel iJRPaytmDataModel, Integer num) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        AXWzg4r aXWzg4r = this.eszJ2B0a;
        if (aXWzg4r != null) {
            aXWzg4r.aXYSYCVY(iJRPaytmDataModel, num);
        }
    }

    @Override // p298jm.NUIvmoc
    public void eszJ2B0a(String tag, NetworkCustomError error, Integer num, Object obj) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(error, "error");
        AXWzg4r aXWzg4r = this.eszJ2B0a;
        if (aXWzg4r != null) {
            aXWzg4r.eszJ2B0a(error, num);
        }
    }

    public void zDWsfFRp(String tag) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        N1vNRFSd n1vNRFSd = this.aXYSYCVY;
        if (n1vNRFSd != null) {
            n1vNRFSd.osx7Pl0E(tag, this, this.eLbhX59K, AAnYcst.eszJ2B0a.rtsRj());
        }
    }
}
