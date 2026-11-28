package net.one97.paytm.phoenix.provider;

import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&J&\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixChooseEmiProvider;", "", "fetchEmiTenuresCompleted", "", "cart", "Lorg/json/JSONObject;", AddMoneyConstants.THIRD_PARTY_ERROR, "validateEmiTenuresCompleted", "requestBody", "bankEMI", ScanNPayPaymentsConstants.BODY, "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixChooseEmiProvider {
    void bankEMI(JSONObject body, JSONObject error);

    void fetchEmiTenuresCompleted(JSONObject cart, JSONObject error);

    void validateEmiTenuresCompleted(JSONObject cart, JSONObject error, JSONObject requestBody);
}
