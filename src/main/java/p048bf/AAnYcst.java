package p048bf;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas.model.Bv3FS;
import net.one97.paytm.moneytransfer.eas.model.NUIvmoc;
import net.one97.paytm.pluginupi.common.model.transaction.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final Bv3FS eszJ2B0a(ZKBAd extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        if (!StringsKt.equals(extraInfo.getDisplayCollectTxnSnackbar(), "Y", true)) {
            return new Bv3FS.MY3jR(Boolean.FALSE);
        }
        String collectTxnSnackbarMsg = extraInfo.getCollectTxnSnackbarMsg();
        Intrinsics.checkNotNullExpressionValue(collectTxnSnackbarMsg, "getCollectTxnSnackbarMsg(...)");
        String collectTxnSnackbarMsgHeader = extraInfo.getCollectTxnSnackbarMsgHeader();
        Intrinsics.checkNotNullExpressionValue(collectTxnSnackbarMsgHeader, "getCollectTxnSnackbarMsgHeader(...)");
        return new Bv3FS.AAnYcst(new NUIvmoc(true, collectTxnSnackbarMsg, collectTxnSnackbarMsgHeader));
    }
}
