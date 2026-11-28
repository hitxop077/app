package p217h2;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class QLaNltKD implements IJRDataModel {

    @SerializedName("isForward")
    public boolean isForward;

    @SerializedName("isSelect")
    private boolean isSelect;

    @SerializedName("sendContactBean")
    private BgOcqi sendContactBean;

    public QLaNltKD(BgOcqi bgOcqi, boolean z10) {
        this.sendContactBean = bgOcqi;
        this.isSelect = z10;
    }

    public BgOcqi getSendContactBean() {
        return this.sendContactBean;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z10) {
        this.isSelect = z10;
    }
}
