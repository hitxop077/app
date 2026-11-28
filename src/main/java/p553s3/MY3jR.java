package p553s3;

import com.google.gson.annotations.SerializedName;
import easypay.manager.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0013\b\u0007\u0018\u0000 42\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u000eR\"\u0010\u001a\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u000eR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0015R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015R$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\t\"\u0004\b\"\u0010\u000eR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010,\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0015\u001a\u0004\b-\u0010\t\"\u0004\b.\u0010\u000eR\u0016\u0010/\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b/\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010\u0015R$\u00101\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0015\u001a\u0004\b2\u0010\t\"\u0004\b3\u0010\u000e¨\u00066"}, d2 = {"Ls3/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "isSearchByIfscCase", "()Z", "", "resolvedFullIfscCode", "()Ljava/lang/String;", "getId", "id", "", "setId", "(Ljava/lang/String;)V", "", "get_id", "()Ljava/lang/Integer;", "_id", "set_id", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "Ljava/lang/Integer;", "regMobFormat", "getRegMobFormat", "setRegMobFormat", "iin", "getIin", "setIin", "accountProvider", "ifsc", "bankLogoUrl", "defaultIfsc", "getDefaultIfsc", "setDefaultIfsc", "", "searchKeywords", "Ljava/util/List;", "getSearchKeywords", "()Ljava/util/List;", "setSearchKeywords", "(Ljava/util/List;)V", "isTopBank", "Z", "pspMandated", "getPspMandated", "setPspMandated", "isFromSMSIfscMatched", "branch", "branchAddress", "getBranchAddress", "setBranchAddress", "Companion", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR implements IJRDataModel {
    private static final int BANK_IFSC_PREFIX_LEN = 4;
    private static final int FULL_IFSC_LEN = 11;

    @SerializedName("_id")
    private Integer _id;

    @SerializedName("account-provider")
    public String accountProvider;

    @SerializedName("logo-url")
    public String bankLogoUrl;

    @SerializedName("branch")
    public String branch;

    @SerializedName("branchAddress")
    private String branchAddress;

    @SerializedName("defaultIfsc")
    private String defaultIfsc;
    private String id;

    @SerializedName("ifsc")
    public String ifsc;

    @SerializedName("iin")
    private String iin = "";
    public boolean isFromSMSIfscMatched;

    @SerializedName("isTopBank")
    public boolean isTopBank;

    @SerializedName("pspMandated")
    private String pspMandated;

    @SerializedName("reg-mob-format")
    private String regMobFormat;

    @SerializedName("search_keywords")
    private List<String> searchKeywords;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: s3.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR aXYSYCVY(String str) {
            Object objM429constructorimpl;
            String strTake;
            if (str == null || StringsKt.isBlank(str)) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONObject jSONObject = new JSONObject(StringsKt.trim((CharSequence) str).toString());
                Object objOpt = jSONObject.opt("data");
                if (objOpt instanceof JSONObject) {
                    jSONObject = (JSONObject) objOpt;
                } else if ((objOpt instanceof String) && !StringsKt.isBlank((CharSequence) objOpt)) {
                    jSONObject = new JSONObject((String) objOpt);
                }
                String strEszJ2B0a = eszJ2B0a(jSONObject, "account-provider", "accountProvider", Constants.EVENTS_BANK_NAME, "name");
                if (strEszJ2B0a == null) {
                    return null;
                }
                MY3jR mY3jR = new MY3jR();
                mY3jR.accountProvider = strEszJ2B0a;
                mY3jR.bankLogoUrl = eszJ2B0a(jSONObject, "logo-url", "logoUrl");
                String strEszJ2B0a2 = eszJ2B0a(jSONObject, "ifsc", "ifscCode", "ifsc_code");
                String strEszJ2B0a3 = eszJ2B0a(jSONObject, "defaultIfsc", "default_ifsc");
                mY3jR.branch = eszJ2B0a(jSONObject, "branch", "branchName");
                mY3jR.setBranchAddress(eszJ2B0a(jSONObject, "branchAddress", "branch_address"));
                String str2 = mY3jR.branch;
                if (str2 == null || StringsKt.isBlank(str2)) {
                    if (strEszJ2B0a3 != null) {
                        mY3jR.setDefaultIfsc(strEszJ2B0a3);
                        if (strEszJ2B0a2 == null || (strTake = StringsKt.take(strEszJ2B0a2, 4)) == null) {
                            strTake = StringsKt.take(strEszJ2B0a3, 4);
                            if (!(strTake.length() == 4)) {
                                strTake = null;
                            }
                        }
                        mY3jR.ifsc = strTake;
                    } else if (strEszJ2B0a2 == null || strEszJ2B0a2.length() != 11) {
                        mY3jR.ifsc = strEszJ2B0a2;
                        mY3jR.setDefaultIfsc(null);
                    } else {
                        mY3jR.setDefaultIfsc(strEszJ2B0a2);
                        mY3jR.ifsc = StringsKt.take(strEszJ2B0a2, 4);
                    }
                } else if ((strEszJ2B0a2 == null || strEszJ2B0a2.length() != 11) && strEszJ2B0a3 != null && strEszJ2B0a3.length() == 11) {
                    mY3jR.ifsc = strEszJ2B0a3;
                    mY3jR.setDefaultIfsc(null);
                } else {
                    mY3jR.ifsc = strEszJ2B0a2;
                    mY3jR.setDefaultIfsc(null);
                }
                mY3jR.setRegMobFormat(eszJ2B0a(jSONObject, "reg-mob-format", "regMobFormat"));
                String strOptString = jSONObject.optString("iin");
                if (strOptString == null) {
                    strOptString = "";
                }
                mY3jR.setIin(strOptString);
                mY3jR.setPspMandated(eszJ2B0a(jSONObject, "pspMandated"));
                String strEszJ2B0a4 = eszJ2B0a(jSONObject, "id");
                if (strEszJ2B0a4 != null) {
                    mY3jR.setId(strEszJ2B0a4);
                }
                objM429constructorimpl = Result.m429constructorimpl(mY3jR);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return (MY3jR) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        }

        public final String eszJ2B0a(JSONObject jSONObject, String... strArr) {
            for (String str : strArr) {
                if (jSONObject.has(str) && !jSONObject.isNull(str)) {
                    String strOptString = jSONObject.optString(str);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    String string = StringsKt.trim((CharSequence) strOptString).toString();
                    if (string.length() > 0) {
                        return string;
                    }
                }
            }
            return null;
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final MY3jR fromH5BankSelection(String str) {
        return INSTANCE.aXYSYCVY(str);
    }

    public final String getBranchAddress() {
        return this.branchAddress;
    }

    public final String getDefaultIfsc() {
        return this.defaultIfsc;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIin() {
        return this.iin;
    }

    public final String getPspMandated() {
        return this.pspMandated;
    }

    public final String getRegMobFormat() {
        return this.regMobFormat;
    }

    public final List<String> getSearchKeywords() {
        return this.searchKeywords;
    }

    public final Integer get_id() {
        return this._id;
    }

    public final boolean isSearchByIfscCase() {
        String str = this.branch;
        return !(str == null || StringsKt.isBlank(str));
    }

    public final String resolvedFullIfscCode() {
        if (isSearchByIfscCase()) {
            String str = this.ifsc;
            if (str != null) {
                if (str.length() != 11) {
                    str = null;
                }
                if (str != null) {
                    return str;
                }
            }
            String str2 = this.defaultIfsc;
            if (str2 == null || str2.length() != 11) {
                return null;
            }
            return str2;
        }
        String str3 = this.defaultIfsc;
        if (str3 == null || str3.length() != 11) {
            str3 = null;
        }
        if (str3 != null) {
            return str3;
        }
        String str4 = this.ifsc;
        if (str4 == null || str4.length() != 11) {
            return null;
        }
        return str4;
    }

    public final void setBranchAddress(String str) {
        this.branchAddress = str;
    }

    public final void setDefaultIfsc(String str) {
        this.defaultIfsc = str;
    }

    public final void setId(String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.id = id2;
    }

    public final void setIin(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.iin = str;
    }

    public final void setPspMandated(String str) {
        this.pspMandated = str;
    }

    public final void setRegMobFormat(String str) {
        this.regMobFormat = str;
    }

    public final void setSearchKeywords(List<String> list) {
        this.searchKeywords = list;
    }

    public final void set_id(Integer _id) {
        this._id = _id;
    }
}
