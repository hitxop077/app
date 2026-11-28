package net.one97.paytm.moneytransfer.postpayment.util;

import Kf.RFQ3AA8;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JM\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0016\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/moneytransfer/postpayment/util/UserPresentBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "", "payMode", "sourceCategory", SDKConstants.CUI_KEY_PAYMENT_STATUS, "flowType", "errorCode", "pspName", "screenName", "", "eszJ2B0a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Ljava/lang/String;", "aXYSYCVY", "eLbhX59K", "zDWsfFRp", "ivfTYNl", "osx7Pl0E", "dUI84", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserPresentBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public String sourceCategory;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public String screenName;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public String paymentStatus;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public String payMode;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public String errorCode;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public String pspName;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public String flowType;

    public final void eszJ2B0a(String payMode, String sourceCategory, String paymentStatus, String flowType, String errorCode, String pspName, String screenName) {
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(sourceCategory, "sourceCategory");
        Intrinsics.checkNotNullParameter(paymentStatus, "paymentStatus");
        this.payMode = payMode;
        this.sourceCategory = sourceCategory;
        this.paymentStatus = paymentStatus;
        if (flowType == null) {
            flowType = "";
        }
        this.flowType = flowType;
        if (errorCode == null) {
            errorCode = "";
        }
        this.errorCode = errorCode;
        if (pspName == null) {
            pspName = "";
        }
        this.pspName = pspName;
        if (screenName == null) {
            screenName = "mt_post_txn_screen_sdk";
        }
        this.screenName = screenName;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (StringsKt.equals$default(intent != null ? intent.getAction() : null, zkhTrzmEWKTQ.TsK, false, 2, null)) {
            O0DWnU.eszJ2B0a(BankMTPpsConstants.BANK_PPS_TAG, "UserPresentBroadcastReceiver device unlocked");
            if (context != null) {
                String str8 = this.payMode;
                if (str8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("payMode");
                    str = null;
                } else {
                    str = str8;
                }
                String str9 = this.sourceCategory;
                if (str9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sourceCategory");
                    str2 = null;
                } else {
                    str2 = str9;
                }
                String str10 = this.paymentStatus;
                if (str10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(SDKConstants.CUI_KEY_PAYMENT_STATUS);
                    str3 = null;
                } else {
                    str3 = str10;
                }
                String str11 = this.flowType;
                if (str11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flowType");
                    str4 = null;
                } else {
                    str4 = str11;
                }
                String str12 = this.errorCode;
                if (str12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("errorCode");
                    str5 = null;
                } else {
                    str5 = str12;
                }
                String str13 = this.pspName;
                if (str13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(vCeOCsg.FVjbgaFeyUfmg);
                    str6 = null;
                } else {
                    str6 = str13;
                }
                String str14 = this.screenName;
                if (str14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenName");
                    str7 = null;
                } else {
                    str7 = str14;
                }
                RFQ3AA8.eszJ2B0a(context, str, str2, str3, str4, str5, str6, str7);
            }
        }
    }
}
