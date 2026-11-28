package net.one97.paytm.nativesdk.walletOtp.viewmodel;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.I1KGSb0S;
import androidx.lifecycle.VI3TfJlk;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\b\u0004*\u0001,\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0015\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001b\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J\u000f\u0010\u001c\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u000eR\u0016\u0010\u001d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00070\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lnet/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/text/TextWatcher;", "Landroid/app/Application;", "context", "<init>", "(Landroid/app/Application;)V", "", "smsBody", "smsSender", "", "checkSms", "(Ljava/lang/String;Ljava/lang/String;)V", "registerOtpBroadCast", "()V", "", "p0", "", "p1", "p2", "p3", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "Landroid/text/Editable;", "editable", "afterTextChanged", "(Landroid/text/Editable;)V", "onTextChanged", "unRegisterOtpDetect", "mcontext", "Landroid/app/Application;", "Landroidx/lifecycle/AfGFIA;", "", "isValidated", "Landroidx/lifecycle/AfGFIA;", "()Landroidx/lifecycle/AfGFIA;", "setValidated", "(Landroidx/lifecycle/AfGFIA;)V", "otpText", "getOtpText", "setOtpText", "mOtpTextChanged", "getMOtpTextChanged", "setMOtpTextChanged", "net/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpViewModel$myReceiver$1", "myReceiver", "Lnet/one97/paytm/nativesdk/walletOtp/viewmodel/WalletOtpViewModel$myReceiver$1;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletOtpViewModel extends AndroidViewModel implements TextWatcher {
    public static final int $stable = 8;
    private AfGFIA isValidated;
    private AfGFIA mOtpTextChanged;
    private Application mcontext;
    private final WalletOtpViewModel$myReceiver$1 myReceiver;
    private AfGFIA otpText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v4, types: [net.one97.paytm.nativesdk.walletOtp.viewmodel.WalletOtpViewModel$myReceiver$1] */
    public WalletOtpViewModel(Application context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mcontext = context;
        this.isValidated = new AfGFIA();
        this.otpText = new AfGFIA();
        this.mOtpTextChanged = new AfGFIA();
        this.myReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.nativesdk.walletOtp.viewmodel.WalletOtpViewModel$myReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                if (intent != null) {
                    try {
                        if (intent.getAction() == null || !Intrinsics.areEqual(intent.getAction(), "android.provider.Telephony.SMS_RECEIVED")) {
                            return;
                        }
                        String str = "";
                        Iterator it2 = ArrayIteratorKt.iterator(Telephony.Sms.Intents.getMessagesFromIntent(intent));
                        while (it2.hasNext()) {
                            SmsMessage smsMessage = (SmsMessage) it2.next();
                            String displayOriginatingAddress = smsMessage.getDisplayOriginatingAddress();
                            str = str + smsMessage.getMessageBody();
                            this.this$0.checkSms(str, displayOriginatingAddress);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkSms(String smsBody, String smsSender) {
        Matcher matcher = Pattern.compile("\\d{6}").matcher(smsBody);
        if (matcher.find()) {
            Matcher matcher2 = Pattern.compile("\\d{6}").matcher(matcher.group(0));
            if (matcher2.find()) {
                this.otpText.postValue(matcher2.group(0));
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        this.mOtpTextChanged.postValue(String.valueOf(editable));
    }

    public final AfGFIA getMOtpTextChanged() {
        return this.mOtpTextChanged;
    }

    public final AfGFIA getOtpText() {
        return this.otpText;
    }

    /* JADX INFO: renamed from: isValidated, reason: from getter */
    public final AfGFIA getIsValidated() {
        return this.isValidated;
    }

    public final void registerOtpBroadCast() {
        IntentFilter intentFilter = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
        if (Build.VERSION.SDK_INT >= 26) {
            this.mcontext.registerReceiver(this.myReceiver, intentFilter, SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null, 4);
        } else {
            this.mcontext.registerReceiver(this.myReceiver, intentFilter, SDKConstants.PERMISSION_STRING_COMMON_NATIVE_RECEIVER, null);
        }
    }

    public final void setMOtpTextChanged(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.mOtpTextChanged = afGFIA;
    }

    public final void setOtpText(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.otpText = afGFIA;
    }

    public final void setValidated(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.isValidated = afGFIA;
    }

    @I1KGSb0S(VI3TfJlk.MY3jR.ON_STOP)
    public final void unRegisterOtpDetect() {
        this.mcontext.unregisterReceiver(this.myReceiver);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence p10, int p11, int p12, int p13) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence p10, int p11, int p12, int p13) {
    }
}
