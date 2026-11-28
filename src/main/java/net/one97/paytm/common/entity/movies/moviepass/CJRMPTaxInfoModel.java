package net.one97.paytm.common.entity.movies.moviepass;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/common/entity/movies/moviepass/CJRMPTaxInfoModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "totalConvFee", "", "totalPgCharges", "totalCenterGstCharges", "totalStateGstCharges", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTotalConvFee", "()Ljava/lang/String;", "setTotalConvFee", "(Ljava/lang/String;)V", "getTotalPgCharges", "setTotalPgCharges", "getTotalCenterGstCharges", "setTotalCenterGstCharges", "getTotalStateGstCharges", "setTotalStateGstCharges", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRMPTaxInfoModel implements IJRDataModel {

    @SerializedName("totalCenterGstCharges")
    private String totalCenterGstCharges;

    @SerializedName("totalConvFee")
    private String totalConvFee;

    @SerializedName("totalPgCharges")
    private String totalPgCharges;

    @SerializedName("totalStateGstCharges")
    private String totalStateGstCharges;

    public CJRMPTaxInfoModel(String str, String str2, String str3, String str4) {
        this.totalConvFee = str;
        this.totalPgCharges = str2;
        this.totalCenterGstCharges = str3;
        this.totalStateGstCharges = str4;
    }

    public final String getTotalCenterGstCharges() {
        return this.totalCenterGstCharges;
    }

    public final String getTotalConvFee() {
        return this.totalConvFee;
    }

    public final String getTotalPgCharges() {
        return this.totalPgCharges;
    }

    public final String getTotalStateGstCharges() {
        return this.totalStateGstCharges;
    }

    public final void setTotalCenterGstCharges(String str) {
        this.totalCenterGstCharges = str;
    }

    public final void setTotalConvFee(String str) {
        this.totalConvFee = str;
    }

    public final void setTotalPgCharges(String str) {
        this.totalPgCharges = str;
    }

    public final void setTotalStateGstCharges(String str) {
        this.totalStateGstCharges = str;
    }
}
