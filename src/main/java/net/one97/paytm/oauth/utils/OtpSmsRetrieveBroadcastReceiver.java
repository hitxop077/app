package net.one97.paytm.oauth.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import com.google.android.gms.common.api.Status;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\u00062\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R$\u0010*\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010&\u001a\u0004\b#\u0010'\"\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver$MY3jR;", "listener", "", "dUI84", "(Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver$MY3jR;)V", "", "value", "oZ7qYn", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "pdus", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "", "timestamp", "zDWsfFRp", "([Ljava/lang/Object;Landroid/os/Bundle;J)V", "", "aObject", "Landroid/telephony/SmsMessage;", "eLbhX59K", "(Ljava/lang/Object;Landroid/os/Bundle;)Landroid/telephony/SmsMessage;", "eszJ2B0a", "Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver$MY3jR;", "otpReceiveListener", "aXYSYCVY", "Ljava/lang/String;", "screenName", "Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver;", "()Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver;", "osx7Pl0E", "(Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver;)V", "companionPermissionReceiver", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OtpSmsRetrieveBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public OtpSmsRetrieveBroadcastReceiver companionPermissionReceiver;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public MY3jR otpReceiveListener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void bYzRfh();

        void baBvqf(String str, SmsOtpUtils.MY3jR mY3jR, String str2, String str3, long j10);
    }

    public static final void ivfTYNl(Object[] objArr, OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiver, Bundle bundle, long j10) {
        String value;
        String value2;
        try {
            for (Object obj : objArr) {
                if (obj != null) {
                    SmsMessage smsMessageELbhX59K = otpSmsRetrieveBroadcastReceiver.eLbhX59K(obj, bundle);
                    String originatingAddress = smsMessageELbhX59K.getOriginatingAddress();
                    String messageBody = smsMessageELbhX59K.getMessageBody();
                    OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("otp_sender_id_received", "receive_sms_" + otpSmsRetrieveBroadcastReceiver.screenName, "Sender id : " + originatingAddress, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                    if (otpSmsRetrieveBroadcastReceiver.otpReceiveListener != null) {
                        SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
                        if (smsOtpUtils.q1ORKN(originatingAddress)) {
                            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("otp_sender_id_valid", "receive_sms_" + otpSmsRetrieveBroadcastReceiver.screenName, "", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                            Regex regexDUI84 = smsOtpUtils.dUI84();
                            Intrinsics.checkNotNull(messageBody);
                            MatchResult matchResultFind$default = Regex.find$default(regexDUI84, messageBody, 0, 2, null);
                            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("otp_extracted", "receive_sms_" + otpSmsRetrieveBroadcastReceiver.screenName, (matchResultFind$default == null || (value2 = matchResultFind$default.getValue()) == null) ? "" : value2, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                            MY3jR mY3jR = otpSmsRetrieveBroadcastReceiver.otpReceiveListener;
                            if (mY3jR != null) {
                                if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null) {
                                    value = "";
                                }
                                mY3jR.baBvqf(value, SmsOtpUtils.MY3jR.PERMISSION, messageBody, originatingAddress == null ? "" : originatingAddress, j10);
                            }
                        }
                    }
                }
            }
        } catch (Exception e10) {
            e10.toString();
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("otp_extracted", "receive_sms_" + otpSmsRetrieveBroadcastReceiver.screenName, e10.toString(), (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
        }
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: from getter */
    public final OtpSmsRetrieveBroadcastReceiver getCompanionPermissionReceiver() {
        return this.companionPermissionReceiver;
    }

    public final void dUI84(MY3jR listener) {
        this.otpReceiveListener = listener;
    }

    public final SmsMessage eLbhX59K(Object aObject, Bundle bundle) {
        String string = bundle.getString("format");
        Intrinsics.checkNotNull(aObject, "null cannot be cast to non-null type kotlin.ByteArray");
        return SmsMessage.createFromPdu((byte[]) aObject, string);
    }

    public final void oZ7qYn(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.screenName = value;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.getAction();
        if (!Intrinsics.areEqual("com.google.android.gms.auth.api.phone.SMS_RETRIEVED", intent.getAction())) {
            if (Intrinsics.areEqual("android.provider.Telephony.SMS_RECEIVED", intent.getAction())) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Bundle extras = intent.getExtras();
                Object obj = extras != null ? extras.get("pdus") : null;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<*>");
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_received", "receive_sms_" + this.screenName, "", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                zDWsfFRp((Object[]) obj, extras, jCurrentTimeMillis);
                return;
            }
            return;
        }
        Bundle extras2 = intent.getExtras();
        Object obj2 = extras2 != null ? extras2.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS") : null;
        Status status = obj2 instanceof Status ? (Status) obj2 : null;
        Integer numValueOf = status != null ? Integer.valueOf(status.yxejkub()) : null;
        if (numValueOf == null || numValueOf.intValue() != 0) {
            if (numValueOf != null && numValueOf.intValue() == 15) {
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_retrieved", "receive_sms_" + this.screenName, "TIMEOUT", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                MY3jR mY3jR = this.otpReceiveListener;
                if (mY3jR != null) {
                    mY3jR.bYzRfh();
                    return;
                }
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_retrieved", "receive_sms_" + this.screenName, "SUCCESS", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
        String string = extras2.getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_ORIGINATING_ADDRESS", "");
        String string2 = extras2.getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE", "");
        Regex regexDUI84 = SmsOtpUtils.eszJ2B0a.dUI84();
        Intrinsics.checkNotNull(string2);
        MatchResult matchResultFind$default = Regex.find$default(regexDUI84, string2, 0, 2, null);
        if (matchResultFind$default != null) {
            matchResultFind$default.getValue();
        }
        MY3jR mY3jR2 = this.otpReceiveListener;
        if (mY3jR2 != null) {
            String str = (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null) ? "" : value;
            SmsOtpUtils.MY3jR mY3jR3 = SmsOtpUtils.MY3jR.GOOGLE;
            Intrinsics.checkNotNull(string);
            mY3jR2.baBvqf(str, mY3jR3, string2, string, jCurrentTimeMillis2);
        }
    }

    public final void osx7Pl0E(OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiver) {
        this.companionPermissionReceiver = otpSmsRetrieveBroadcastReceiver;
    }

    public final void zDWsfFRp(final Object[] pdus, final Bundle bundle, final long timestamp) {
        new Thread(new Runnable() { // from class: net.one97.paytm.oauth.utils.DrXCNOo9
            @Override // java.lang.Runnable
            public final void run() {
                OtpSmsRetrieveBroadcastReceiver.ivfTYNl(pdus, this, bundle, timestamp);
            }
        }).start();
    }
}
