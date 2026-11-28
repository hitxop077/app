package Vi;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Vi.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001b\u0010\t\"\u0004\b\u001c\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u001a¨\u0006\u001f"}, d2 = {"LVi/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "ERROR", "STATUS", "MESSAGE", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LVi/RFQ3AA8;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getERROR", "setERROR", "(Ljava/lang/String;)V", "getSTATUS", "setSTATUS", "getMESSAGE", "setMESSAGE", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LanguageCodeModel extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("ERROR")
    private String ERROR;

    @SerializedName("MESSAGE")
    private String MESSAGE;

    @SerializedName("STATUS")
    private String STATUS;

    public LanguageCodeModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ LanguageCodeModel copy$default(LanguageCodeModel languageCodeModel, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = languageCodeModel.ERROR;
        }
        if ((i10 & 2) != 0) {
            str2 = languageCodeModel.STATUS;
        }
        if ((i10 & 4) != 0) {
            str3 = languageCodeModel.MESSAGE;
        }
        return languageCodeModel.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getERROR() {
        return this.ERROR;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSTATUS() {
        return this.STATUS;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMESSAGE() {
        return this.MESSAGE;
    }

    public final LanguageCodeModel copy(String ERROR, String STATUS, String MESSAGE) {
        return new LanguageCodeModel(ERROR, STATUS, MESSAGE);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanguageCodeModel)) {
            return false;
        }
        LanguageCodeModel languageCodeModel = (LanguageCodeModel) other;
        return Intrinsics.areEqual(this.ERROR, languageCodeModel.ERROR) && Intrinsics.areEqual(this.STATUS, languageCodeModel.STATUS) && Intrinsics.areEqual(this.MESSAGE, languageCodeModel.MESSAGE);
    }

    public final String getERROR() {
        return this.ERROR;
    }

    public final String getMESSAGE() {
        return this.MESSAGE;
    }

    public final String getSTATUS() {
        return this.STATUS;
    }

    public int hashCode() {
        String str = this.ERROR;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.STATUS;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.MESSAGE;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setERROR(String str) {
        this.ERROR = str;
    }

    public final void setMESSAGE(String str) {
        this.MESSAGE = str;
    }

    public final void setSTATUS(String str) {
        this.STATUS = str;
    }

    public String toString() {
        return "LanguageCodeModel(ERROR=" + this.ERROR + ", STATUS=" + this.STATUS + ", MESSAGE=" + this.MESSAGE + ")";
    }

    public /* synthetic */ LanguageCodeModel(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public LanguageCodeModel(String str, String str2, String str3) {
        this.ERROR = str;
        this.STATUS = str2;
        this.MESSAGE = str3;
    }
}
