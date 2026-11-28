package M8;

import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class YcaGN implements kotlinx.coroutines.flow.JQAVH {
    public final /* synthetic */ VxC6IxVA njNibPNp;

    public YcaGN(VxC6IxVA vxC6IxVA) {
        this.njNibPNp = vxC6IxVA;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public final Object emit(Object obj, Continuation continuation) {
        if (BankMTPpsUtils.INSTANCE.isUrlOrDeeplink((String) obj)) {
            this.njNibPNp.getActivity();
        }
        return Unit.INSTANCE;
    }
}
