package net.one97.paytm.phoenix.provider;

import android.os.Bundle;
import kotlin.Metadata;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaymentProvider;", "", "LNi/MY3jR;", "activityRequestResultHandler", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "", "openPayment", "(LNi/MY3jR;Landroid/os/Bundle;)Z", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PaymentProvider {
    boolean openPayment(Ni.MY3jR activityRequestResultHandler, Bundle bundle);
}
