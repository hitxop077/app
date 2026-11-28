package net.one97.paytm.common.entity.postpaid;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER, "", "getLender", "()Ljava/lang/String;", "setLender", "(Ljava/lang/String;)V", "text", "getText", "setText", "code", "", "getCode", "()Ljava/lang/Object;", "setCode", "(Ljava/lang/Object;)V", "version", "getVersion", "setVersion", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRPPKycTnc extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("code")
    private Object code;

    @SerializedName(SFMiYa.INTENT_EXTRA_DIGITAL_CREDIT_LENDER)
    private String lender;

    @SerializedName("text")
    private String text;

    @SerializedName("version")
    private String version;

    public final Object getCode() {
        return this.code;
    }

    public final String getLender() {
        return this.lender;
    }

    public final String getText() {
        return this.text;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setCode(Object obj) {
        this.code = obj;
    }

    public final void setLender(String str) {
        this.lender = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }
}
