package net.one97.paytm.common.entity.postpaid;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b#\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR \u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR \u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR \u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR \u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR \u0010\u001a\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR \u0010\u001d\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR \u0010 \u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR \u0010#\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\b\"\u0004\b%\u0010\nR \u0010&\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\n¨\u0006)"}, d2 = {"Lnet/one97/paytm/common/entity/postpaid/CJRPPKycDetails;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "permanentAddressState", "", "getPermanentAddressState", "()Ljava/lang/String;", "setPermanentAddressState", "(Ljava/lang/String;)V", SFMiYa.KEY_SIGN_UP_LAST_NAME, "getLastName", "setLastName", "aadhaarNumber", "getAadhaarNumber", "setAadhaarNumber", "permanentAddressLine1", "getPermanentAddressLine1", "setPermanentAddressLine1", "dob", "getDob", "setDob", "permanentAddressLine2", "getPermanentAddressLine2", "setPermanentAddressLine2", "gender", "getGender", "setGender", "permanentAddressPostalCode", "getPermanentAddressPostalCode", "setPermanentAddressPostalCode", SFMiYa.KEY_SIGN_UP_FIRST_NAME, "getFirstName", "setFirstName", "permanentAddressCity", "getPermanentAddressCity", "setPermanentAddressCity", "pan", "getPan", "setPan", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRPPKycDetails extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("aadhaarNumber")
    private String aadhaarNumber;

    @SerializedName("dob")
    private String dob;

    @SerializedName(SFMiYa.KEY_SIGN_UP_FIRST_NAME)
    private String firstName;

    @SerializedName("gender")
    private String gender;

    @SerializedName(SFMiYa.KEY_SIGN_UP_LAST_NAME)
    private String lastName;

    @SerializedName("pan")
    private String pan;

    @SerializedName("permanentAddressCity")
    private String permanentAddressCity;

    @SerializedName("permanentAddressLine1")
    private String permanentAddressLine1;

    @SerializedName("permanentAddressLine2")
    private String permanentAddressLine2;

    @SerializedName("permanentAddressPostalCode")
    private String permanentAddressPostalCode;

    @SerializedName("permanentAddressState")
    private String permanentAddressState;

    public final String getAadhaarNumber() {
        return this.aadhaarNumber;
    }

    public final String getDob() {
        return this.dob;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getPan() {
        return this.pan;
    }

    public final String getPermanentAddressCity() {
        return this.permanentAddressCity;
    }

    public final String getPermanentAddressLine1() {
        return this.permanentAddressLine1;
    }

    public final String getPermanentAddressLine2() {
        return this.permanentAddressLine2;
    }

    public final String getPermanentAddressPostalCode() {
        return this.permanentAddressPostalCode;
    }

    public final String getPermanentAddressState() {
        return this.permanentAddressState;
    }

    public final void setAadhaarNumber(String str) {
        this.aadhaarNumber = str;
    }

    public final void setDob(String str) {
        this.dob = str;
    }

    public final void setFirstName(String str) {
        this.firstName = str;
    }

    public final void setGender(String str) {
        this.gender = str;
    }

    public final void setLastName(String str) {
        this.lastName = str;
    }

    public final void setPan(String str) {
        this.pan = str;
    }

    public final void setPermanentAddressCity(String str) {
        this.permanentAddressCity = str;
    }

    public final void setPermanentAddressLine1(String str) {
        this.permanentAddressLine1 = str;
    }

    public final void setPermanentAddressLine2(String str) {
        this.permanentAddressLine2 = str;
    }

    public final void setPermanentAddressPostalCode(String str) {
        this.permanentAddressPostalCode = str;
    }

    public final void setPermanentAddressState(String str) {
        this.permanentAddressState = str;
    }
}
