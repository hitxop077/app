package com.paytmbank.bankmt;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u001a\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R6\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\u0016R\u001a\u0010!\u001a\u00020\u001c8\u0006X\u0087D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010%\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0007\"\u0004\b$\u0010\u0016R$\u0010)\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0013\u001a\u0004\b'\u0010\u0007\"\u0004\b(\u0010\u0016R$\u0010-\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0013\u001a\u0004\b+\u0010\u0007\"\u0004\b,\u0010\u0016R$\u00101\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0013\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\u0016R$\u00105\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010\u0013\u001a\u0004\b3\u0010\u0007\"\u0004\b4\u0010\u0016¨\u00066"}, d2 = {"Lcom/paytmbank/bankmt/Kb9URZ;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/util/ArrayList;", "getButtons", "()Ljava/util/ArrayList;", "setButtons", "(Ljava/util/ArrayList;)V", "buttons", "b", "Ljava/lang/String;", "getMerchantLogo", "setMerchantLogo", "(Ljava/lang/String;)V", "merchantLogo", "c", "getFailureType", "setFailureType", "failureType", "", "d", "Z", "getPopupEnable", "()Z", "popupEnable", "e", "getBlockerMessage", "setBlockerMessage", "blockerMessage", "f", "getFailureLogo", "setFailureLogo", "failureLogo", "g", "getFailureMessage", "setFailureMessage", "failureMessage", "h", "getFailureHeader", "setFailureHeader", "failureHeader", "i", "getMerchantName", "setMerchantName", "merchantName", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Kb9URZ implements IJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("buttons")
    private ArrayList<Object> buttons;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @SerializedName("merchantLogo")
    private String merchantLogo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("failureType")
    private String failureType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("popupEnable")
    private final boolean popupEnable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("blockerMessage")
    private String blockerMessage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("failureLogo")
    private String failureLogo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("failureMessage")
    private String failureMessage;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("failureHeader")
    private String failureHeader;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("merchantName")
    private String merchantName;

    public String toString() {
        return "ClassPojo [buttons = " + this.buttons + ", merchantLogo = " + this.merchantLogo + ", failureType = " + this.failureType + ", popupEnable = " + this.popupEnable + ", blockerMessage = " + this.blockerMessage + ", failureLogo = " + this.failureLogo + ", failureMessage = " + this.failureMessage + ", failureHeader = " + this.failureHeader + ", merchantName = " + this.merchantName + "]";
    }
}
