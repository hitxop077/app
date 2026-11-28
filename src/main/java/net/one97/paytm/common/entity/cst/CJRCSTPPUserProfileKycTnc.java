package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.postpaid.CJRPPAccount;
import net.one97.paytm.common.entity.postpaid.CJRPPKycDetails;
import net.one97.paytm.common.entity.postpaid.CJRPPKycTnc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lnet/one97/paytm/common/entity/cst/CJRCSTPPUserProfileKycTnc;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "isInvited", "", "()Ljava/lang/String;", "setInvited", "(Ljava/lang/String;)V", "accounts", "", "Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;", "getAccounts", "()[Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;", "setAccounts", "([Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;)V", "[Lnet/one97/paytm/common/entity/postpaid/CJRPPAccount;", "kycTnc", "Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "getKycTnc", "()[Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "setKycTnc", "([Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;)V", "[Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "kycTncData", "getKycTncData", "()Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;", "setKycTncData", "(Lnet/one97/paytm/common/entity/postpaid/CJRPPKycTnc;)V", "kycDetails", "Lnet/one97/paytm/common/entity/postpaid/CJRPPKycDetails;", "getKycDetails", "()Lnet/one97/paytm/common/entity/postpaid/CJRPPKycDetails;", "setKycDetails", "(Lnet/one97/paytm/common/entity/postpaid/CJRPPKycDetails;)V", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRCSTPPUserProfileKycTnc extends IJRPaytmDataModel {

    @SerializedName("accounts")
    private CJRPPAccount[] accounts;

    @SerializedName("isInvited")
    private String isInvited;

    @SerializedName("kycDetails")
    private CJRPPKycDetails kycDetails;

    @SerializedName("kycTnc")
    private CJRPPKycTnc[] kycTnc;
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
