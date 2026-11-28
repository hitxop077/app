package S8;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\t\u0010\u0007\"\u0004\b\u0012\u0010\u0013R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"LS8/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCIJRPaytmBankDataModel;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/util/List;", "c", "()Ljava/util/List;", "setKeys", "(Ljava/util/List;)V", CJRConstants.KEY_KEYS, "b", "Ljava/lang/String;", "setError", "(Ljava/lang/String;)V", AddMoneyConstants.THIRD_PARTY_ERROR, "setErrorDescription", "errorDescription", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RFQ3AA8 extends IJRPaytmDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CJRConstants.KEY_KEYS)
    @Expose
    private List<String> keys;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    @Expose
    private String error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("errorDescription")
    @Expose
    private String errorDescription;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorDescription() {
        return this.errorDescription;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getKeys() {
        return this.keys;
    }

    public String toString() {
        return "error==" + this.error + "desccc==" + this.errorDescription + "keyy==" + this.keys;
    }
}
