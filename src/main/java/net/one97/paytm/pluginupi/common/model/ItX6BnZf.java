package net.one97.paytm.pluginupi.common.model;

import Mj.UpiSinglePspBankAccount;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001-B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012R\u001a\u0010\u001d\u001a\u00020\u000e8\u0006X\u0087D¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001e\u0010\u0012R\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf$MY3jR;", "builder", "<init>", "(Lnet/one97/paytm/pluginupi/common/model/ItX6BnZf$MY3jR;)V", "LMj/AXWzg4r;", "getSelectedBankAccount", "()LMj/AXWzg4r;", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "accountProvider", "Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "getAccountProvider", "()Lnet/one97/paytm/pluginupi/selectbank/data/models/MY3jR$MY3jR;", "", "vpa", "Ljava/lang/String;", "getVpa", "()Ljava/lang/String;", "setVpa", "(Ljava/lang/String;)V", "mProfileId", "", "bankAccountList", "Ljava/util/List;", "getBankAccountList", "()Ljava/util/List;", "customerCode", "getCustomerCode", "customerType", "getCustomerType", "", "isAutoCreateVPA", "Z", "()Z", "setAutoCreateVPA", "(Z)V", "", "selectedBankIdx", "I", "isFromMerchantSDK", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setFromMerchantSDK", "(Ljava/lang/Boolean;)V", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ItX6BnZf extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("mAccountProvider")
    private final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR accountProvider;

    @SerializedName("bankAccountList")
    private final List<UpiSinglePspBankAccount> bankAccountList;

    @SerializedName("customerCode")
    private final String customerCode;

    @SerializedName("customerType")
    private final String customerType;

    @SerializedName("autoCreateVPA")
    private boolean isAutoCreateVPA;
    private Boolean isFromMerchantSDK;

    @SerializedName("mProfileId")
    private final String mProfileId;

    @SerializedName("selectedBankIdx")
    public int selectedBankIdx;

    @SerializedName("mVpa")
    private String vpa;

    public /* synthetic */ ItX6BnZf(MY3jR mY3jR, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR);
    }

    public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR getAccountProvider() {
        return this.accountProvider;
    }

    public final List<UpiSinglePspBankAccount> getBankAccountList() {
        return this.bankAccountList;
    }

    public final String getCustomerCode() {
        return this.customerCode;
    }

    public final String getCustomerType() {
        return this.customerType;
    }

    public final UpiSinglePspBankAccount getSelectedBankAccount() {
        List<UpiSinglePspBankAccount> list = this.bankAccountList;
        if (list == null || list.isEmpty() || this.selectedBankIdx >= list.size()) {
            return null;
        }
        return list.get(this.selectedBankIdx);
    }

    public final String getVpa() {
        return this.vpa;
    }

    /* JADX INFO: renamed from: isAutoCreateVPA, reason: from getter */
    public final boolean getIsAutoCreateVPA() {
        return this.isAutoCreateVPA;
    }

    /* JADX INFO: renamed from: isFromMerchantSDK, reason: from getter */
    public final Boolean getIsFromMerchantSDK() {
        return this.isFromMerchantSDK;
    }

    public final void setAutoCreateVPA(boolean z10) {
        this.isAutoCreateVPA = z10;
    }

    public final void setFromMerchantSDK(Boolean bool) {
        this.isFromMerchantSDK = bool;
    }

    public final void setVpa(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vpa = str;
    }

    private ItX6BnZf(MY3jR mY3jR) {
        this.customerCode = "0000";
        this.customerType = p219h4.RFQ3AA8.TYPE_PERSON;
        this.isFromMerchantSDK = Boolean.FALSE;
        this.accountProvider = mY3jR.aXYSYCVY();
        this.vpa = mY3jR.ivfTYNl();
        this.bankAccountList = mY3jR.zDWsfFRp();
        this.selectedBankIdx = mY3jR.eLbhX59K();
        this.isFromMerchantSDK = mY3jR.osx7Pl0E();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public List aXYSYCVY;
        public String eLbhX59K;
        public net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR eszJ2B0a;
        public int ivfTYNl;
        public Boolean zDWsfFRp;

        public MY3jR(ItX6BnZf userUpiDetails) {
            Intrinsics.checkNotNullParameter(userUpiDetails, "userUpiDetails");
            this.zDWsfFRp = Boolean.FALSE;
            this.eszJ2B0a = userUpiDetails.getAccountProvider();
            this.eLbhX59K = userUpiDetails.getVpa();
            this.aXYSYCVY = userUpiDetails.getBankAccountList();
            this.ivfTYNl = userUpiDetails.selectedBankIdx;
            this.zDWsfFRp = userUpiDetails.getIsFromMerchantSDK();
        }

        public final net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final MY3jR dUI84(List list) {
            this.aXYSYCVY = list;
            return this;
        }

        public final int eLbhX59K() {
            return this.ivfTYNl;
        }

        public final ItX6BnZf eszJ2B0a() {
            return new ItX6BnZf(this, null);
        }

        public final String ivfTYNl() {
            return this.eLbhX59K;
        }

        public final MY3jR oZ7qYn(int i10) {
            this.ivfTYNl = i10;
            return this;
        }

        public final Boolean osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public final List zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public MY3jR(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String vpa) {
            Intrinsics.checkNotNullParameter(vpa, "vpa");
            this.zDWsfFRp = Boolean.FALSE;
            this.eszJ2B0a = c1889MY3jR;
            this.eLbhX59K = vpa;
        }

        public MY3jR(net.one97.paytm.pluginupi.selectbank.data.models.MY3jR.C1889MY3jR c1889MY3jR, String vpa, Boolean bool) {
            Intrinsics.checkNotNullParameter(vpa, "vpa");
            this.eszJ2B0a = c1889MY3jR;
            this.eLbhX59K = vpa;
            this.zDWsfFRp = bool;
        }
    }
}
