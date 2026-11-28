package G8;

import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class HTDmd extends net.one97.paytm.phoenix.core.AAnYcst {
    public String njNibPNp;

    public HTDmd() {
        super("bankRSAencrypt");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        return rJCQt16(event, bridgeContext);
    }

    public final String jAM6dcNA(String str) {
        return PasscodeEncryption.INSTANCE.getEncryptedString(str);
    }

    public final String mTWLV(String str) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String strAXYSYCVY = R7.MY3jR.aXYSYCVY(ZIAa4n.uTIfLNK0().aXYSYCVY(), str);
        Intrinsics.checkNotNullExpressionValue(strAXYSYCVY, "encrypt(...)");
        return strAXYSYCVY;
    }

    public final boolean rJCQt16(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        int iIntValue = 0;
        if (!isValidEvent(event, bridgeContext)) {
            return false;
        }
        JSONObject params = event.getParams();
        String string = params != null ? params.getString("payLoad") : null;
        JSONObject params2 = event.getParams();
        Boolean boolValueOf = params2 != null ? Boolean.valueOf(params2.has("type")) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            JSONObject params3 = event.getParams();
            if ((params3 != null ? Integer.valueOf(params3.getInt("type")) : null) != null) {
                JSONObject params4 = event.getParams();
                Integer numValueOf = params4 != null ? Integer.valueOf(params4.getInt("type")) : null;
                Intrinsics.checkNotNull(numValueOf);
                iIntValue = numValueOf.intValue();
            }
        }
        rtsRj(iIntValue == 1 ? jAM6dcNA(string) : mTWLV(string));
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, yxejkub(), false, 4, null);
        return true;
    }

    public final void rtsRj(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.njNibPNp = str;
    }

    public final String yxejkub() {
        String str = this.njNibPNp;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("encryptedPin");
        return null;
    }
}
