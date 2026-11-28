package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import p411nc.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0087\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/common/entity/vipcashback/CashBackTxnOrderStatus;", "Lnc/AAnYcst;", "<init>", "()V", "", "value", "", "setUniqueIdentifier", "(Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/vipcashback/Data;", "data", "Lnet/one97/paytm/common/entity/vipcashback/Data;", "getData", "()Lnet/one97/paytm/common/entity/vipcashback/Data;", "setData", "(Lnet/one97/paytm/common/entity/vipcashback/Data;)V", "uniqueIdentifier", "Ljava/lang/String;", "getUniqueIdentifier", "()Ljava/lang/String;", "", "currentCardPosition", "I", "getCurrentCardPosition", "()I", "setCurrentCardPosition", "(I)V", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CashBackTxnOrderStatus extends AAnYcst {
    public static final int $stable = 8;
    private int currentCardPosition = -1;

    @SerializedName("data")
    private Data data;

    @Expose(deserialize = false, serialize = false)
    private transient String uniqueIdentifier;

    public final int getCurrentCardPosition() {
        return this.currentCardPosition;
    }

    public final Data getData() {
        return this.data;
    }

    public final String getUniqueIdentifier() {
        return this.uniqueIdentifier;
    }

    public final void setCurrentCardPosition(int i10) {
        this.currentCardPosition = i10;
    }

    public final void setData(Data data) {
        this.data = data;
    }

    public final void setUniqueIdentifier(String value) {
        if (this.uniqueIdentifier == null) {
            this.uniqueIdentifier = value;
        }
    }
}
