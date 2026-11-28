package easypay.actions;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import easypay.utils.AssistLogs;
import easypay.utils.d;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class N1vNRFSd {
    public static N1vNRFSd osx7Pl0E;
    public BroadcastReceiver eszJ2B0a;
    public int aXYSYCVY = 0;
    public boolean eLbhX59K = false;
    public boolean zDWsfFRp = false;
    public long ivfTYNl = 0;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements OnCompleteListener {
        public AAnYcst() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task task) {
            AssistLogs.printLog("Consent API :onComplete ", this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements OnFailureListener {
        public LNd998w() {
        }

        @Override // com.google.android.gms.tasks.OnFailureListener
        public void onFailure(Exception exc) {
            AssistLogs.printLog("Consent API :Failure" + exc.getMessage(), this);
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SMS_PERMISSION_GOOGLE_RETRIVER, "Failure");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BroadcastReceiver {
        public MY3jR() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                AssistLogs.printLog("Otp message received", this);
                if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.provider.Telephony.SMS_RECEIVED")) {
                    return;
                }
                String str = "";
                for (SmsMessage smsMessage : Telephony.Sms.Intents.getMessagesFromIntent(intent)) {
                    String displayOriginatingAddress = smsMessage.getDisplayOriginatingAddress();
                    str = str + smsMessage.getMessageBody();
                    AssistLogs.printLog("Calling checkSms from broadcast receiver", this);
                    if (AssistMerchantDetails.getInstance().isForMiniApps()) {
                        AssistLogs.printLog("going to miniapps", this);
                        N1vNRFSd.this.osx7Pl0E(AssistMerchantDetails.getInstance().getSenderIdList(), displayOriginatingAddress, str);
                    } else {
                        N1vNRFSd.this.ivfTYNl(str, displayOriginatingAddress, true);
                    }
                }
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
            }
        }
    }

    /* JADX INFO: renamed from: easypay.actions.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1344N1vNRFSd implements OnSuccessListener {
        public C1344N1vNRFSd() {
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            AssistLogs.printLog("Consent API Success" + r10, this);
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SMS_PERMISSION_GOOGLE_RETRIVER, "Success");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements a4dh7ol.N1vNRFSd {
        public RFQ3AA8() {
        }

        @Override // a4dh7ol.N1vNRFSd
        public void aXYSYCVY() {
            AssistLogs.printLog("Consent API :cancelled ", this);
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SMS_PERMISSION_GOOGLE_RETRIVER, SFMiYa.CST_MINIWIDGET_CANCELED);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends BroadcastReceiver {
        public XbU7b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Status status;
            easypay.actions.AAnYcst aAnYcst;
            if (intent == null || !"com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
                return;
            }
            Bundle extras = intent.getExtras();
            AssistLogs.printLog("Received message intent (NO SMS Permission)", this);
            if (extras == null || (status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")) == null || status.yxejkub() != 0) {
                return;
            }
            AssistLogs.printLog("Show consent sheet to user", this);
            Intent intent2 = (Intent) extras.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_CONSENT_INTENT");
            try {
                if (AssistMerchantDetails.getInstance().isEasyPayEnabled() && AssistMerchantDetails.getInstance().getFragment() != null) {
                    AssistMerchantDetails.getInstance().getFragment().startActivityForResult(intent2, 121);
                } else if ((AssistMerchantDetails.getInstance().isNativeOtpEnabled() || AssistMerchantDetails.getInstance().isForMiniApps()) && (aAnYcst = (easypay.actions.AAnYcst) AssistMerchantDetails.getInstance().getActivity().getSupportFragmentManager().iQPti("NativeHeadLessFragment")) != null) {
                    aAnYcst.startActivityForResult(intent2, 121);
                }
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    public static void eszJ2B0a() {
        osx7Pl0E = null;
    }

    public static synchronized N1vNRFSd oZ7qYn() {
        try {
            if (osx7Pl0E == null) {
                N1vNRFSd n1vNRFSd = new N1vNRFSd();
                osx7Pl0E = n1vNRFSd;
                n1vNRFSd.rjljd6i(false);
                osx7Pl0E.dUI84(false);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return osx7Pl0E;
    }

    public final void aXYSYCVY(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (broadcastReceiver == null || AssistMerchantDetails.getInstance().getActivity() == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            AssistMerchantDetails.getInstance().getActivity().registerReceiver(broadcastReceiver, intentFilter, 2);
        } else {
            AssistMerchantDetails.getInstance().getActivity().registerReceiver(broadcastReceiver, intentFilter);
        }
        dUI84(true);
    }

    public void dUI84(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public void eLbhX59K(Context context) {
        Cursor cursorQuery;
        if (context == null || !d.uTIfLNK0(context)) {
            AssistLogs.printLog("Context is null or No Read SMS permission", this);
            return;
        }
        try {
            AssistLogs.printLog("Reading existing messages.", this);
            ContentResolver contentResolver = context.getContentResolver();
            AssistLogs.printLog("Fetching cursor", this);
            try {
                cursorQuery = contentResolver.query(Uri.parse("content://sms/inbox"), null, "date>=?", new String[]{this.ivfTYNl + ""}, null);
            } catch (Exception e10) {
                AssistLogs.printError("EXCEPTION", this, e10);
                cursorQuery = null;
            }
            if (cursorQuery == null) {
                AssistLogs.printLog("cursor is null", this);
                return;
            }
            AssistLogs.printLog("Cursor non null and traversing it, OTP detected = " + this.eLbhX59K, this);
            while (cursorQuery.moveToNext() && !this.eLbhX59K) {
                int columnIndex = cursorQuery.getColumnIndex(ScanNPayPaymentsConstants.BODY);
                int columnIndex2 = cursorQuery.getColumnIndex("address");
                String string = cursorQuery.getString(columnIndex);
                String string2 = cursorQuery.getString(columnIndex2);
                if (AssistMerchantDetails.getInstance().isForMiniApps()) {
                    zDWsfFRp(string, string2);
                } else {
                    ivfTYNl(string, string2, true);
                }
            }
            cursorQuery.close();
        } catch (NullPointerException e11) {
            AssistLogs.printError("EXCEPTION", this, e11);
        }
    }

    public void ivfTYNl(String str, String str2, boolean z10) {
        this.aXYSYCVY++;
        AssistLogs.printLog("Check sms called: " + this.aXYSYCVY + " time From:" + str2, this);
        Matcher matcher = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)").matcher(str);
        if (!matcher.find()) {
            this.eLbhX59K = false;
            AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SMS_READ, SDKConstants.FALSE);
            AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_SMS_READ, SDKConstants.FALSE);
            return;
        }
        String strGroup = matcher.group(0);
        AssistLogs.printLog("OTP found: " + strGroup, this);
        this.eLbhX59K = true;
        if (AssistMerchantDetails.getInstance().getVSCPEnabled() && this.eLbhX59K) {
            AssistMerchantDetails.getInstance().isOtpDetectedforVSCP(true);
            uYRSwDm();
            AssistLogs.printLog("Unregistering receiver for vscp flow", this);
        }
        if (AssistMerchantDetails.getInstance().getListener() != null) {
            AssistMerchantDetails.getInstance().getListener().smsReceivedCallback(strGroup, true);
        }
        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_SMS_DETECTED, "true");
        AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_SMS_DETECTED, "true");
        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EVENTS_IS_SMS_READ, "true");
        AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EVENTS_IS_SMS_READ, "true");
        easypay.utils.MY3jR.eLbhX59K().aXYSYCVY(AssistMerchantDetails.getInstance(), Constants.EVENTS_IS_SMS_READ);
        AssistMerchantDetails.getInstance().setEventInEventMap(Constants.EXTRA_SENDER_INFO, str2);
        AssistMerchantDetails.getInstance().setRiskExtendedInfoParam(Constants.EXTRA_SENDER_INFO, str2);
        if (z10) {
            return;
        }
        uYRSwDm();
        qLLw0g();
    }

    public void osx7Pl0E(ArrayList arrayList, String str, String str2) {
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (!str.toLowerCase().contains(((String) arrayList.get(i10)).toLowerCase())) {
                }
            }
            AssistLogs.printLog("Sender Id is not matched", this);
            if (AssistMerchantDetails.getInstance().getListener() != null) {
                AssistMerchantDetails.getInstance().getListener().onApiError("Sender Id is not matched");
                return;
            }
            return;
        }
        zDWsfFRp(str2, str);
    }

    public final void q1ORKN() {
        AssistLogs.printLog("Normal OTP read flow started", this);
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new MY3jR();
        }
        if (this.zDWsfFRp) {
            return;
        }
        AssistLogs.printLog("SMS Broadcast Receiver registered", this);
        IntentFilter intentFilter = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
        intentFilter.setPriority(999);
        aXYSYCVY(this.eszJ2B0a, intentFilter);
    }

    public void rjljd6i(boolean z10) {
        this.eLbhX59K = z10;
    }

    public void uTIfLNK0() {
        AssistLogs.printLog("OTP read flow started", this);
        this.ivfTYNl = System.currentTimeMillis();
        if (AssistMerchantDetails.getInstance().isForMiniApps()) {
            eLbhX59K(AssistMerchantDetails.getInstance().getContext());
        }
        if (!d.osx7Pl0E()) {
            qLLw0g();
            return;
        }
        AssistLogs.printLog("SMS permission is given by user", this);
        d.ivfTYNl(AssistMerchantDetails.getInstance().getActivity());
        q1ORKN();
    }

    public void uYRSwDm() {
        if (this.eszJ2B0a == null || !this.zDWsfFRp || AssistMerchantDetails.getInstance().getActivity() == null) {
            return;
        }
        try {
            AssistMerchantDetails.getInstance().getActivity().unregisterReceiver(this.eszJ2B0a);
            this.eszJ2B0a = null;
            dUI84(false);
        } catch (Exception e10) {
            AssistLogs.printError("unregisterReceiver failed", this, e10);
        }
    }

    public void zDWsfFRp(String str, String str2) {
        if (!str.contains(SFMiYa.KEY_VAL_OTP) && !str.contains("otp") && !str.contains("One Time Password") && !str.contains("one time password") && !str.contains("Otp")) {
            AssistLogs.printLog("wrong message received", this);
            if (AssistMerchantDetails.getInstance().getListener() != null) {
                AssistMerchantDetails.getInstance().getListener().smsNotDetected("Wrong Message Received");
                return;
            }
            return;
        }
        AssistMerchantDetails.getInstance().isOtpDetectedforMiniApps(true);
        AssistLogs.printLog(str + str2, this);
        if (AssistMerchantDetails.getInstance().getListener() != null) {
            AssistMerchantDetails.getInstance().getListener().onSmsReceived(str, str2);
        }
    }

    public boolean zPJpxWz() {
        return this.eLbhX59K;
    }

    public final void qLLw0g() {
        AssistLogs.printLog("NO SMS permission, starting SMS Consent if block : isBroadcastRegistered:" + this.zDWsfFRp, this);
        if (AssistMerchantDetails.getInstance().isUseSmsConsent()) {
            AssistLogs.printLog(lLImZ.nZIutbLUj, this);
            IntentFilter intentFilter = new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
            intentFilter.setPriority(999);
            AssistLogs.printLog("starting SMS Consent:Activity Instance" + AssistMerchantDetails.getInstance().getActivity().toString(), this);
            oflgh.AAnYcst.eszJ2B0a(AssistMerchantDetails.getInstance().getActivity()).egsKh(null).oZ7qYn(new C1344N1vNRFSd()).ivfTYNl(new LNd998w()).eszJ2B0a(new RFQ3AA8()).addOnCompleteListener(new AAnYcst());
            if (this.eszJ2B0a == null) {
                this.eszJ2B0a = new XbU7b();
            }
            AssistLogs.printLog("Registering SMS Consent User API receiver", this);
            aXYSYCVY(this.eszJ2B0a, intentFilter);
        }
    }
}
