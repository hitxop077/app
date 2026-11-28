package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\b\u0018\u00010\tR\u00020\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/VVpVRy;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "<init>", "()V", "", SDKConstants.KEY_PER_TXN_LIMIT, "Ljava/lang/String;", "getPerTxnLimit", "()Ljava/lang/String;", "Lnet/one97/paytm/pluginupi/common/model/VVpVRy$MY3jR;", "bankHealth", "Lnet/one97/paytm/pluginupi/common/model/VVpVRy$MY3jR;", "getBankHealth", "()Lnet/one97/paytm/pluginupi/common/model/VVpVRy$MY3jR;", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VVpVRy extends SFMiYa {
    public static final int $stable = 0;

    @SerializedName("bankHealth")
    private final MY3jR bankHealth;

    @SerializedName(SDKConstants.KEY_PER_TXN_LIMIT)
    private final String perTxnLimit;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/VVpVRy$MY3jR;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "<init>", "(Lnet/one97/paytm/pluginupi/common/model/VVpVRy;)V", "", "category", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "txnAction", "getTxnAction", "displayMsg", "getDisplayMsg", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class MY3jR extends SFMiYa {

        @SerializedName("category")
        private final String category;

        @SerializedName("displayMsg")
        private final String displayMsg;

        @SerializedName("txnAction")
        private final String txnAction;

        public MY3jR() {
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getDisplayMsg() {
            return this.displayMsg;
        }

        public final String getTxnAction() {
            return this.txnAction;
        }
    }

    public final MY3jR getBankHealth() {
        return this.bankHealth;
    }

    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }
}
