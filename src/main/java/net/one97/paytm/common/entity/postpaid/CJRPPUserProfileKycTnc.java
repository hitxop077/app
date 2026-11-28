package net.one97.paytm.common.entity.postpaid;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R(\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R \u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lnet/one97/paytm/common/entity/postpaid/CJRPPUserProfileKycTnc;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "isInvited", "", "()Ljava/lang/String;", "setInvited", "(Ljava/lang/String;)V", "accounts", "", "Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;", "getAccounts", "()[Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;", "setAccounts", "([Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;)V", "[Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;", "kycTnc", "Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "getKycTnc", "()[Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "setKycTnc", "([Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;)V", "[Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "kycTncData", "getKycTncData", "()Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "setKycTncData", "(Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;)V", "kycDetails", "Lnet/one97/paytm/common/entity/postpaid/CJRPPKycDetails;", "getKycDetails", "()Lnet/one97/paytm/common/entity/postpaid/CJRPPKycDetails;", "setKycDetails", "(Lnet/one97/paytm/common/entity/postpaid/CJRPPKycDetails;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRPPUserProfileKycTnc extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("accounts")
    private CJRPPAccount[] accounts;

    @SerializedName("isInvited")
    private String isInvited;

    @SerializedName("kycDetails")
    private CJRPPKycDetails kycDetails;

    @SerializedName("kycTnc")
    private CJRPPKycTnc[] kycTnc;

    @SerializedName("kycTncData")
    private CJRPPKycTnc kycTncData;

    public final CJRPPAccount[] getAccounts() {
        return this.accounts;
    }

    public final CJRPPKycDetails getKycDetails() {
        return this.kycDetails;
    }

    public final CJRPPKycTnc[] getKycTnc() {
        return this.kycTnc;
    }

    public final CJRPPKycTnc getKycTncData() {
        return this.kycTncData;
    }

    /* JADX INFO: renamed from: isInvited, reason: from getter */
    public final String getIsInvited() {
        return this.isInvited;
    }

    public final void setAccounts(CJRPPAccount[] cJRPPAccountArr) {
        this.accounts = cJRPPAccountArr;
    }

    public final void setInvited(String str) {
        this.isInvited = str;
    }

    public final void setKycDetails(CJRPPKycDetails cJRPPKycDetails) {
        this.kycDetails = cJRPPKycDetails;
    }

    public final void setKycTnc(CJRPPKycTnc[] cJRPPKycTncArr) {
        this.kycTnc = cJRPPKycTncArr;
    }

    public final void setKycTncData(CJRPPKycTnc cJRPPKycTnc) {
        this.kycTncData = cJRPPKycTnc;
    }
}
