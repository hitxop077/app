package net.one97.paytm.local.notification;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/local/notification/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "dndStart", "I", "getDndStart", "()I", "setDndStart", "(I)V", "dndPeriod", "getDndPeriod", "setDndPeriod", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("dnd_period")
    private int dndPeriod;

    @SerializedName("dnd_start")
    private int dndStart;

    public final int getDndPeriod() {
        return this.dndPeriod;
    }

    public final int getDndStart() {
        return this.dndStart;
    }

    public final void setDndPeriod(int i10) {
        this.dndPeriod = i10;
    }

    public final void setDndStart(int i10) {
        this.dndStart = i10;
    }
}
