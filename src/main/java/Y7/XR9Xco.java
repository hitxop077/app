package Y7;

import com.paytmbank.commontools.V;
import com.paytmbank.commontools.utils.BankModulesInitChecksResponse;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class XR9Xco implements BankModulesInitChecksResponse {
    public final /* synthetic */ V eszJ2B0a;

    public XR9Xco(V v10) {
        this.eszJ2B0a = v10;
    }

    @Override // com.paytmbank.commontools.utils.BankModulesInitChecksResponse
    public final void onError(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        PBLogs.INSTANCE.d("BankModulesManager", "initBankModules onError: " + errorMsg);
        QChIE25g.eszJ2B0a("BankModuleManager Init Failed", null, errorMsg, null, null, 58);
        this.eszJ2B0a.njNibPNp.postValue(Gyx10a.eszJ2B0a);
    }

    @Override // com.paytmbank.commontools.utils.BankModulesInitChecksResponse
    public final void onSuccess() {
        PBLogs.INSTANCE.d("BankModulesManager", "initBankModules onSuccess");
        this.eszJ2B0a.njNibPNp.postValue(Gyx10a.eszJ2B0a);
    }
}
