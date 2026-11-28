package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0005\u0010\f\"\u0004\b\u000f\u0010\u000eR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0015\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0011\u0010\u0016\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\fR$\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\f\"\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/HicDZW;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", "_isSameDevice", "isDeviceBinded", "isUpiUser", "isBankAccountAdded", "mPinSet", "upiProfileExist", "<init>", "(ZZZZZZ)V", "Z", "()Z", "setDeviceBinded", "(Z)V", "setUpiUser", "setBankAccountAdded", "getMPinSet", "setMPinSet", "getUpiProfileExist", "setUpiProfileExist", "isProfileDeactivated", "isFTUser", "value", "isSameDevice", "setSameDevice", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HicDZW extends SFMiYa {
    public static final int $stable = 8;

    @SerializedName("sameDevice")
    private boolean _isSameDevice;

    @SerializedName(SDKConstants.KEY_BANK_ACCOUNT_ADDED)
    private boolean isBankAccountAdded;

    @SerializedName("deviceBinded")
    private boolean isDeviceBinded;

    @SerializedName("upiUser")
    private boolean isUpiUser;

    @SerializedName("mpinSet")
    private boolean mPinSet;

    @SerializedName("upiProfileExist")
    private boolean upiProfileExist;

    public HicDZW(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this._isSameDevice = z10;
        this.isDeviceBinded = z11;
        this.isUpiUser = z12;
        this.isBankAccountAdded = z13;
        this.mPinSet = z14;
        this.upiProfileExist = z15;
    }

    public final boolean getMPinSet() {
        return this.mPinSet;
    }

    public final boolean getUpiProfileExist() {
        return this.upiProfileExist;
    }

    /* JADX INFO: renamed from: isBankAccountAdded, reason: from getter */
    public final boolean getIsBankAccountAdded() {
        return this.isBankAccountAdded;
    }

    /* JADX INFO: renamed from: isDeviceBinded, reason: from getter */
    public final boolean getIsDeviceBinded() {
        return this.isDeviceBinded;
    }

    public final boolean isFTUser() {
        return (this.isUpiUser || this.upiProfileExist) ? false : true;
    }

    public final boolean isProfileDeactivated() {
        return this.isUpiUser && !this.upiProfileExist;
    }

    public final boolean isSameDevice() {
        return this.isDeviceBinded;
    }

    /* JADX INFO: renamed from: isUpiUser, reason: from getter */
    public final boolean getIsUpiUser() {
        return this.isUpiUser;
    }

    public final void setBankAccountAdded(boolean z10) {
        this.isBankAccountAdded = z10;
    }

    public final void setDeviceBinded(boolean z10) {
        this.isDeviceBinded = z10;
    }

    public final void setMPinSet(boolean z10) {
        this.mPinSet = z10;
    }

    public final void setSameDevice(boolean z10) {
        this.isDeviceBinded = z10;
    }

    public final void setUpiProfileExist(boolean z10) {
        this.upiProfileExist = z10;
    }

    public final void setUpiUser(boolean z10) {
        this.isUpiUser = z10;
    }
}
