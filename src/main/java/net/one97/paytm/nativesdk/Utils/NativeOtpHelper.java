package net.one97.paytm.nativesdk.Utils;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.listeners.OtpListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\rJ\u001a\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/NativeOtpHelper;", "", "mActivity", "Landroid/app/Activity;", "mOtpListener", "Lnet/one97/paytm/nativesdk/common/listeners/OtpListener;", "<init>", "(Landroid/app/Activity;Lnet/one97/paytm/nativesdk/common/listeners/OtpListener;)V", "smsTrackingTime", "", "smsReceiver", "Landroid/content/BroadcastReceiver;", "onStartOtpHelper", "", "requestReadSmsPermission", "onStopOtpHelper", "hasReadSmsPermission", "", "hasOnlyReceiveSmsPermission", "hasSmsPermission", "requestReceiveSmsPermission", "checkSms", "msg", "msgFrom", "getDataFromSmsBundle", SDKConstants.PUSH_FROM_INTENT, "Landroid/content/Intent;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeOtpHelper {
    private static final String TAG = "NativeOtpHelper";
    private final Activity mActivity;
    private final OtpListener mOtpListener;
    private final BroadcastReceiver smsReceiver;
    private String smsTrackingTime;
    public static final int $stable = 8;

    public NativeOtpHelper(Activity mActivity, OtpListener otpListener) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.mActivity = mActivity;
        this.mOtpListener = otpListener;
        this.smsTrackingTime = "0";
        this.smsReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.Utils.NativeOtpHelper$smsReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                try {
                    if (Intrinsics.areEqual(intent.getAction(), "android.provider.Telephony.SMS_RECEIVED")) {
                        String str = "";
                        Iterator it2 = ArrayIteratorKt.iterator(Telephony.Sms.Intents.getMessagesFromIntent(intent));
                        while (it2.hasNext()) {
                            SmsMessage smsMessage = (SmsMessage) it2.next();
                            String displayOriginatingAddress = smsMessage.getDisplayOriginatingAddress();
                            str = str + smsMessage.getMessageBody();
                            this.this$0.checkSms(str, displayOriginatingAddress);
                        }
                    }
                } catch (Exception e10) {
                    LogUtility.printStackTrace("NativeOtpHelper", e10);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkSms(String msg, String msgFrom) {
        Matcher matcher = Pattern.compile("\\d{6}").matcher(msg);
        if (matcher.find()) {
            Matcher matcher2 = Pattern.compile("\\d{6}").matcher(matcher.group(0));
            if (matcher2.find()) {
                String strGroup = matcher2.group(0);
                OtpListener otpListener = this.mOtpListener;
                if (otpListener != null) {
                    Intrinsics.checkNotNull(strGroup);
                    otpListener.onOtpReceived(strGroup);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getDataFromSmsBundle(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            try {
                Object obj = extras.get("pdus");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<*>");
                Object[] objArr = (Object[]) obj;
                int length = objArr.length;
                SmsMessage[] smsMessageArr = new SmsMessage[length];
                for (int i10 = 0; i10 < length; i10++) {
                    Object obj2 = objArr[i10];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                    SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) obj2);
                    smsMessageArr[i10] = smsMessageCreateFromPdu;
                    Intrinsics.checkNotNull(smsMessageCreateFromPdu);
                    String originatingAddress = smsMessageCreateFromPdu.getOriginatingAddress();
                    SmsMessage smsMessage = smsMessageArr[i10];
                    Intrinsics.checkNotNull(smsMessage);
                    String messageBody = smsMessage.getMessageBody();
                    Intrinsics.checkNotNull(messageBody);
                    checkSms(messageBody, originatingAddress);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final boolean hasOnlyReceiveSmsPermission() {
        try {
            return com.paytm.utility.permission.VVpVRy.eLbhX59K(this.mActivity, "android.permission.RECEIVE_SMS");
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean hasReadSmsPermission() {
        return com.paytm.utility.permission.VVpVRy.eLbhX59K(this.mActivity, "android.permission.READ_SMS");
    }

    public final boolean hasSmsPermission() {
        try {
            return com.paytm.utility.permission.VVpVRy.eLbhX59K(this.mActivity, "android.permission.READ_SMS") && com.paytm.utility.permission.VVpVRy.eLbhX59K(this.mActivity, "android.permission.RECEIVE_SMS");
        } catch (Exception unused) {
            return false;
        }
    }

    public final void onStartOtpHelper() {
        try {
            if (hasSmsPermission()) {
                IntentFilter intentFilter = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
                requestReadSmsPermission();
                if (Build.VERSION.SDK_INT >= 26) {
                    this.mActivity.registerReceiver(this.smsReceiver, intentFilter, SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null, 4);
                } else {
                    this.mActivity.registerReceiver(this.smsReceiver, intentFilter, SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null);
                }
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public final void onStopOtpHelper() {
        try {
            if (hasSmsPermission()) {
                this.mActivity.unregisterReceiver(this.smsReceiver);
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public final void requestReadSmsPermission() {
        try {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(this.mActivity, "android.permission.READ_SMS", com.paytm.utility.permission.VVpVRy.MY3jR.SMS, "payment_gateway", "otp", "otp", new com.paytm.utility.permission.JQAVH() { // from class: net.one97.paytm.nativesdk.Utils.NativeOtpHelper.requestReadSmsPermission.1
                @Override // com.paytm.utility.permission.JQAVH
                public void onGranted(Context context, ArrayList<String> grantedPermissions) {
                }
            });
        } catch (Exception unused) {
        }
    }

    public final void requestReceiveSmsPermission() {
        try {
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(this.mActivity, "android.permission.RECEIVE_SMS", com.paytm.utility.permission.VVpVRy.MY3jR.SMS, "payment_gateway", "otp", "otp", new com.paytm.utility.permission.JQAVH() { // from class: net.one97.paytm.nativesdk.Utils.NativeOtpHelper.requestReceiveSmsPermission.1
                @Override // com.paytm.utility.permission.JQAVH
                public void onGranted(Context context, ArrayList<String> grantedPermissions) {
                }
            });
        } catch (Exception unused) {
        }
    }
}
