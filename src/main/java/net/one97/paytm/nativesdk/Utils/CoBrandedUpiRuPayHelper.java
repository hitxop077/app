package net.one97.paytm.nativesdk.Utils;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/CoBrandedUpiRuPayHelper;", "", "<init>", "()V", "normalizeBin6", "", "bin", "isPaytmCoBrandedUpiRuPayCc", "", "vpa", "Lnet/one97/paytm/nativesdk/instruments/upipush/model/VpaBankAccountDetail;", "bin6ForPaymentIntent", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CoBrandedUpiRuPayHelper {
    public static final int $stable = 0;
    public static final CoBrandedUpiRuPayHelper INSTANCE = new CoBrandedUpiRuPayHelper();

    private CoBrandedUpiRuPayHelper() {
    }

    @JvmStatic
    public static final String bin6ForPaymentIntent(VpaBankAccountDetail vpa) {
        return normalizeBin6(vpa != null ? vpa.getBin() : null);
    }

    @JvmStatic
    public static final boolean isPaytmCoBrandedUpiRuPayCc(VpaBankAccountDetail vpa) {
        String bin;
        return (vpa == null || !UpiUtils.isCCUpi(vpa) || (bin = vpa.getBin()) == null || bin.length() == 0) ? false : true;
    }

    @JvmStatic
    public static final String normalizeBin6(String bin) throws IOException {
        String string;
        String string2;
        if (bin == null || (string2 = StringsKt.trim((CharSequence) bin).toString()) == null) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            int length = string2.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = string2.charAt(i10);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            string = sb2.toString();
        }
        if (string == null) {
            string = "";
        }
        if (string.length() >= 6) {
            return StringsKt.take(string, 6);
        }
        return null;
    }
}
