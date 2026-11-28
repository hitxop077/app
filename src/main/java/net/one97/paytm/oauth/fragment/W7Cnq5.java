package net.one97.paytm.oauth.fragment;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver;
import net.one97.paytm.oauth.utils.SmsOtpUtils;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u00012\u00020\u0002:\u0001GB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0004¢\u0006\u0004\b\u0018\u0010\u0004J7\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004J\u0017\u0010!\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0004¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00104\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\tR\"\u0010;\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00190<8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020A\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\bE\u00100¨\u0006H"}, d2 = {"Lnet/one97/paytm/oauth/fragment/W7Cnq5;", "Lnet/one97/paytm/oauth/fragment/N1vNRFSd;", "Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver$MY3jR;", "<init>", "()V", "", "otp", "", "tGEOvI2", "(Ljava/lang/String;)V", "Lnet/one97/paytm/oauth/fragment/W7Cnq5$MY3jR;", "state", "", "millisUntilFinished", "zQo6G", "(Lnet/one97/paytm/oauth/fragment/W7Cnq5$MY3jR;J)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "onStart", "onStop", "onDestroyView", "onDestroy", "kizXFy", "Lnet/one97/paytm/oauth/utils/SmsOtpUtils$MY3jR;", "otpReadType", "otpMessage", "senderId", "timestamp", "baBvqf", "(Ljava/lang/String;Lnet/one97/paytm/oauth/utils/SmsOtpUtils$MY3jR;Ljava/lang/String;Ljava/lang/String;J)V", "bYzRfh", "oBgel", "(Ljava/lang/String;)Ljava/lang/String;", "wPmIc", "", "oXxpXY", "()Z", "Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver;", "vskcqLTQ", "Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver;", "smsReceiver", "Landroid/os/CountDownTimer;", "pz7TsV", "Landroid/os/CountDownTimer;", "timer", "dNE3s", "Ljava/lang/String;", "getOtpScreenName", "()Ljava/lang/String;", "setOtpScreenName", "otpScreenName", "i2VlO", "J", "dxmdhl6", "()J", "ncaY0ovd", "(J)V", "millisInFuture", "Ljava/util/Queue;", "zigsCJW", "Ljava/util/Queue;", "otpReadTypeQueue", "Ljava/lang/ref/WeakReference;", "Landroid/os/Handler;", "ca3iT", "Ljava/lang/ref/WeakReference;", "handler", "bBHqyf", Item.KEY_TAG, "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class W7Cnq5 extends N1vNRFSd implements OtpSmsRetrieveBroadcastReceiver.MY3jR {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public WeakReference handler;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public CountDownTimer timer;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public OtpSmsRetrieveBroadcastReceiver smsReceiver;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String otpScreenName = "";

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public long millisInFuture = p261ig.LNd998w.bsO5Vo().gbFHS2() * 1000;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Queue otpReadTypeQueue = new LinkedList();

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final String tag = "BaseOtpFragment";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CountDownTimer {
        public AAnYcst(long j10) {
            super(j10, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            W7Cnq5.yhZm6(W7Cnq5.this, MY3jR.FINISHED, 0L, 2, null);
            W7Cnq5.this.ncaY0ovd(0L);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            W7Cnq5.this.ncaY0ovd(j10);
            if (W7Cnq5.this.isAdded()) {
                W7Cnq5.this.zQo6G(MY3jR.UPDATED, j10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        STARTED,
        UPDATED,
        FINISHED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static /* synthetic */ void yhZm6(W7Cnq5 w7Cnq5, MY3jR mY3jR, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onTimerStateChanged");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        w7Cnq5.zQo6G(mY3jR, j10);
    }

    public static final void zECWbFJ(W7Cnq5 w7Cnq5, String str) {
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.mTWLV();
        OAuthUtils.bsO5Vo(w7Cnq5.getActivity());
        w7Cnq5.tGEOvI2(str);
    }

    @Override // net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver.MY3jR
    public void bYzRfh() {
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.oyaOvpOs(net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.kOOHmYh);
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.mTWLV();
    }

    @Override // net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver.MY3jR
    public void baBvqf(final String otp, SmsOtpUtils.MY3jR otpReadType, String otpMessage, String senderId, long timestamp) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        Intrinsics.checkNotNullParameter(otpReadType, "otpReadType");
        Intrinsics.checkNotNullParameter(otpMessage, "otpMessage");
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        this.otpReadTypeQueue.offer(otpReadType);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.oauth.fragment.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.zECWbFJ(this.njNibPNp, otp);
                }
            });
        }
    }

    /* JADX INFO: renamed from: dxmdhl6, reason: from getter */
    public final long getMillisInFuture() {
        return this.millisInFuture;
    }

    public final void kizXFy() {
        this.timer = new AAnYcst(this.millisInFuture).start();
        yhZm6(this, MY3jR.STARTED, 0L, 2, null);
    }

    public final void ncaY0ovd(long j10) {
        this.millisInFuture = j10;
    }

    public final String oBgel(String otp) {
        Intrinsics.checkNotNullParameter(otp, "otp");
        if (TextUtils.isEmpty(otp)) {
            String string = getString(p261ig.NUIvmoc.empty_otp);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (otp.length() == 6) {
            return "";
        }
        String string2 = getString(p261ig.NUIvmoc.invalid_otp);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final boolean oXxpXY() {
        return false;
    }

    @Override // net.one97.paytm.oauth.fragment.N1vNRFSd, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.millisInFuture = p261ig.LNd998w.bsO5Vo().gbFHS2() * 1000;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
        smsOtpUtils.jdF33N(activity, this.smsReceiver, this.otpScreenName);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Handler handler;
        super.onDestroyView();
        WeakReference weakReference = this.handler;
        if (weakReference != null && (handler = (Handler) weakReference.get()) != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.handler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        W7Cnq5 w7Cnq5;
        super.onStart();
        if (this.smsReceiver == null) {
            SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
            w7Cnq5 = this;
            w7Cnq5.smsReceiver = SmsOtpUtils.rJCQt16(smsOtpUtils, activity, w7Cnq5, oXxpXY(), null, false, 24, null);
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.dUI84(null, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.jNLC3lHE, 1, null);
        } else {
            w7Cnq5 = this;
        }
        SmsOtpUtils smsOtpUtils2 = SmsOtpUtils.eszJ2B0a;
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.app.Activity");
        smsOtpUtils2.eImdmIyv(activity2, w7Cnq5.otpScreenName);
    }

    @Override // net.one97.paytm.oauth.fragment.N1vNRFSd, androidx.fragment.app.Fragment
    public void onStop() {
        catQJwg();
        wPmIc();
        super.onStop();
    }

    public abstract void tGEOvI2(String otp);

    public final void wPmIc() {
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            if (countDownTimer == null) {
                try {
                    Intrinsics.throwUninitializedPropertyAccessException("timer");
                    countDownTimer = null;
                } catch (Exception e10) {
                    if (e10.getMessage() == null) {
                        e10.toString();
                        return;
                    }
                    return;
                }
            }
            countDownTimer.cancel();
        }
    }

    public abstract void zQo6G(MY3jR state, long millisUntilFinished);
}
