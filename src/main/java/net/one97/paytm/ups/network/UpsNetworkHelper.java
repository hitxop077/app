package net.one97.paytm.ups.network;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fH&J0\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010\n\u001a\u00020\tH&¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/ups/network/UpsNetworkHelper;", "", "putConsentNetworkCall", "Lcom/paytm/network/CJRCommonNetworkCall;", "context", "Landroid/content/Context;", "responseHandler", "Lcom/paytm/network/listener/PaytmCommonApiListener;", ScanNPayPaymentsConstants.BODY, "", "requestId", "multiPut", "", "forceReceiveOnUiThread", "getConsentNetworkCall", "consentKeys", "", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UpsNetworkHelper {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ CJRCommonNetworkCall putConsentNetworkCall$default(UpsNetworkHelper upsNetworkHelper, Context context, PaytmCommonApiListener paytmCommonApiListener, String str, String str2, boolean z10, boolean z11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putConsentNetworkCall");
            }
            if ((i10 & 32) != 0) {
                z11 = false;
            }
            return upsNetworkHelper.putConsentNetworkCall(context, paytmCommonApiListener, str, str2, z10, z11);
        }
    }

    CJRCommonNetworkCall getConsentNetworkCall(Context context, PaytmCommonApiListener responseHandler, List<String> consentKeys, String requestId);

    CJRCommonNetworkCall putConsentNetworkCall(Context context, PaytmCommonApiListener responseHandler, String body, String requestId, boolean multiPut, boolean forceReceiveOnUiThread);
}
