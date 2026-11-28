package net.one97.paytm.phoenix.provider;

import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\t\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u000b\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\r"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmChooseEmiPlanProvider;", "Lnet/one97/paytm/phoenix/provider/PhoenixChooseEmiProvider;", "<init>", "()V", "fetchEmiTenuresCompleted", "", "cart", "Lorg/json/JSONObject;", AddMoneyConstants.THIRD_PARTY_ERROR, "validateEmiTenuresCompleted", "requestBody", "bankEMI", ScanNPayPaymentsConstants.BODY, "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmChooseEmiPlanProvider implements PhoenixChooseEmiProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixChooseEmiProvider
    public void bankEMI(JSONObject body, JSONObject error) {
        net.one97.paytm.phoenix.util.JQAVH.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.bankEMI(body, error);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixChooseEmiProvider
    public void fetchEmiTenuresCompleted(JSONObject cart, JSONObject error) {
        net.one97.paytm.phoenix.util.JQAVH.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.eLbhX59K(cart, error);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixChooseEmiProvider
    public void validateEmiTenuresCompleted(JSONObject cart, JSONObject error, JSONObject requestBody) {
        net.one97.paytm.phoenix.util.JQAVH.MY3jR mY3jREszJ2B0a = net.one97.paytm.phoenix.util.JQAVH.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.aXYSYCVY(cart, error, requestBody);
        }
    }
}
