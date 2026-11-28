package net.one97.paytm.oauth.h5;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Queue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.entity.CJRDeviceBindingInfoV2;
import net.one97.paytm.common.entity.PSPInfo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.asynctask.EncryptedTokenWorker;
import net.one97.paytm.oauth.asynctask.SilentDebPollingWorker;
import net.one97.paytm.oauth.utils.O0DWnU;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.oauth.utils.OAuthUtils;
import net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver;
import net.one97.paytm.oauth.utils.SmsOtpUtils;
import net.one97.paytm.oauth.utils.UjGBKKw;
import net.one97.paytm.oauth.utils.ZnYtB8l;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p475pg.PaytmTraceHelperBridgeParams;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class SFMiYa {
    public static boolean dUI84;
    public static net.one97.paytm.oauth.h5.AAnYcst eLbhX59K;
    public static CoroutineContext jAM6dcNA;
    public static long mTWLV;
    public static boolean oZ7qYn;
    public static OtpSmsRetrieveBroadcastReceiver osx7Pl0E;
    public static final int oyaOvpOs;
    public static boolean q1ORKN;
    public static long qLLw0g;
    public static boolean rJCQt16;
    public static Jg4Z0Io9 rjljd6i;
    public static CoroutineContext rtsRj;
    public static int uTIfLNK0;
    public static IDClkQ0 uYRSwDm;
    public static long yxejkub;
    public static WeakReference zDWsfFRp;
    public static boolean zPJpxWz;
    public static final SFMiYa eszJ2B0a = new SFMiYa();
    public static final String aXYSYCVY = "AuthH5Handler";
    public static Queue ivfTYNl = new LinkedList();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
        public final /* synthetic */ Jg4Z0Io9 njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(QChIE25g.MY3jR mY3jR, Jg4Z0Io9 jg4Z0Io9) {
            super(mY3jR);
            this.njNibPNp = jg4Z0Io9;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getLocalizedMessage();
            Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
            String localizedMessage = th2.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "";
            }
            AliKj1I.eImdmIyv(jg4Z0Io9, localizedMessage, 1006);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class GU39Hcg implements p445og.RFQ3AA8 {
        @Override // p445og.RFQ3AA8
        public void onContinueWithOtpClicked() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_continue_with_otp_clicked", true);
            Jg4Z0Io9 jg4Z0Io9 = SFMiYa.rjljd6i;
            if (jg4Z0Io9 != null) {
                jg4Z0Io9.eLbhX59K(bundle);
            }
            SFMiYa.rjljd6i = null;
        }

        @Override // p445og.RFQ3AA8
        public void onFailure(boolean z10, String previousScreen, p475pg.Lx1jI errorType, Bundle metaInfo) {
            Intrinsics.checkNotNullParameter(previousScreen, "previousScreen");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            Bundle bundle = new Bundle(metaInfo);
            bundle.putString(SprintAnalyticsParams.ERROR_TYPE, errorType.name());
            bundle.putBoolean("is_user_canceled", z10);
            bundle.putString("previous_screen", previousScreen);
            Jg4Z0Io9 jg4Z0Io9 = SFMiYa.rjljd6i;
            if (jg4Z0Io9 != null) {
                jg4Z0Io9.eLbhX59K(bundle);
            }
        }

        @Override // p445og.RFQ3AA8
        public void onSuccess(Bundle metaInfo) {
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            Jg4Z0Io9 jg4Z0Io9 = SFMiYa.rjljd6i;
            if (jg4Z0Io9 != null) {
                jg4Z0Io9.zDWsfFRp(metaInfo);
            }
            SFMiYa.rjljd6i = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class HicDZW implements p445og.LNd998w {
        public final /* synthetic */ long aXYSYCVY;
        public final /* synthetic */ Jg4Z0Io9 eLbhX59K;
        public final /* synthetic */ Ref.BooleanRef eszJ2B0a;
        public final /* synthetic */ Ref.IntRef ivfTYNl;
        public final /* synthetic */ Ref.IntRef zDWsfFRp;

        public HicDZW(Ref.BooleanRef booleanRef, long j10, Jg4Z0Io9 jg4Z0Io9, Ref.IntRef intRef, Ref.IntRef intRef2) {
            this.eszJ2B0a = booleanRef;
            this.aXYSYCVY = j10;
            this.eLbhX59K = jg4Z0Io9;
            this.zDWsfFRp = intRef;
            this.ivfTYNl = intRef2;
        }

        @Override // p445og.LNd998w
        public void ceTXybVl() {
            Ref.BooleanRef booleanRef = this.eszJ2B0a;
            if (booleanRef.element) {
                return;
            }
            booleanRef.element = true;
            Bundle bundle = new Bundle();
            bundle.putLong("last_sms_sent_timestamp", this.aXYSYCVY);
            this.eLbhX59K.zDWsfFRp(bundle);
        }

        @Override // p445og.LNd998w
        public void mTWLV(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Ref.IntRef intRef = this.zDWsfFRp;
            int i10 = intRef.element + 1;
            intRef.element = i10;
            if (!this.eszJ2B0a.element && i10 >= this.ivfTYNl.element) {
                AliKj1I.eImdmIyv(this.eLbhX59K, reason, 1010);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class LNd998w extends AbstractCoroutineContextElement implements QChIE25g {
        public final /* synthetic */ Jg4Z0Io9 njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(QChIE25g.MY3jR mY3jR, Jg4Z0Io9 jg4Z0Io9) {
            super(mY3jR);
            this.njNibPNp = jg4Z0Io9;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getLocalizedMessage();
            Jg4Z0Io9 jg4Z0Io9 = this.njNibPNp;
            String localizedMessage = th2.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "";
            }
            AliKj1I.eImdmIyv(jg4Z0Io9, localizedMessage, 1006);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class MY3jR implements OtpSmsRetrieveBroadcastReceiver.MY3jR {
        public final /* synthetic */ Jg4Z0Io9 gmzPK;
        public final /* synthetic */ Activity njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;

        public MY3jR(Activity activity, boolean z10, Jg4Z0Io9 jg4Z0Io9) {
            this.njNibPNp = activity;
            this.vo5p9AUA = z10;
            this.gmzPK = jg4Z0Io9;
        }

        @Override // net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver.MY3jR
        public void bYzRfh() throws JSONException {
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.oyaOvpOs(net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.kOOHmYh);
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.mTWLV();
            if (!SFMiYa.oZ7qYn) {
                ZnYtB8l.eszJ2B0a.q1ORKN(1012);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("failure", 1012);
            AliKj1I.mK94T("paytmOauthSmsAutoRetriever", jSONObject);
            SFMiYa.eszJ2B0a.oyaOvpOs(this.njNibPNp);
        }

        @Override // net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver.MY3jR
        public void baBvqf(String otp, SmsOtpUtils.MY3jR otpReadType, String otpMessage, String senderId, long j10) {
            Intrinsics.checkNotNullParameter(otp, "otp");
            Intrinsics.checkNotNullParameter(otpReadType, "otpReadType");
            Intrinsics.checkNotNullParameter(otpMessage, "otpMessage");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            if (SFMiYa.dUI84) {
                return;
            }
            SFMiYa.ivfTYNl.offer(otpReadType);
            SFMiYa.dUI84 = true;
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.mTWLV();
            SFMiYa.eszJ2B0a.jdF33N(otp, this.njNibPNp, otpMessage, senderId, this.vo5p9AUA, this.gmzPK, j10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $otp;
        final /* synthetic */ String $otpMessage;
        final /* synthetic */ SmsOtpUtils.MY3jR $otpReadType;
        final /* synthetic */ String $senderID;
        final /* synthetic */ long $timestamp;
        final /* synthetic */ boolean $verifySenderID;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(SmsOtpUtils.MY3jR mY3jR, boolean z10, String str, String str2, String str3, long j10, Activity activity, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$otpReadType = mY3jR;
            this.$verifySenderID = z10;
            this.$otp = str;
            this.$otpMessage = str2;
            this.$senderID = str3;
            this.$timestamp = j10;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$otpReadType, this.$verifySenderID, this.$otp, this.$otpMessage, this.$senderID, this.$timestamp, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SmsOtpUtils.MY3jR mY3jR = SmsOtpUtils.MY3jR.GOOGLE;
            String strZPJpxWz = this.$senderID;
            Activity activity = this.$activity;
            String str = this.$otpMessage;
            if (strZPJpxWz.length() == 0) {
                strZPJpxWz = SmsOtpUtils.zPJpxWz(SmsOtpUtils.eszJ2B0a, activity, str, null, 4, null);
            }
            if (SmsOtpUtils.eszJ2B0a.q1ORKN(strZPJpxWz) || this.$otpReadType == SmsOtpUtils.MY3jR.PERMISSION) {
                if (SFMiYa.oZ7qYn) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", true);
                    jSONObject.put("otp", this.$otp);
                    jSONObject.put("otp_message", this.$otpMessage);
                    jSONObject.put("sms_sender_id", strZPJpxWz);
                    jSONObject.put("sms_received_timestamp", this.$timestamp);
                    jSONObject.put("otp_read_type", this.$otpReadType == mY3jR ? "auto_read_google" : "auto_read_permission");
                    SmsOtpUtils.MY3jR mY3jR2 = SmsOtpUtils.MY3jR.GOOGLE;
                    AliKj1I.mK94T("paytmOauthSmsAutoRetriever", jSONObject);
                    SFMiYa.eszJ2B0a.oyaOvpOs(this.$activity);
                } else {
                    SmsOtpUtils.MY3jR mY3jR3 = SmsOtpUtils.MY3jR.GOOGLE;
                    ZnYtB8l znYtB8l = ZnYtB8l.eszJ2B0a;
                    znYtB8l.zPJpxWz(this.$otp);
                    znYtB8l.uTIfLNK0(this.$otpMessage);
                    znYtB8l.uYRSwDm(this.$senderID);
                    znYtB8l.yxejkub(this.$timestamp);
                    znYtB8l.qLLw0g(this.$otpReadType == mY3jR ? "auto_read_google" : "auto_read_permission");
                }
            } else if (SFMiYa.oZ7qYn) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", false);
                AliKj1I.mK94T("paytmOauthSmsAutoRetriever", jSONObject2);
                SFMiYa.eszJ2B0a.oyaOvpOs(this.$activity);
            } else {
                ZnYtB8l.eszJ2B0a.q1ORKN(Boxing.boxInt(1013));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Jg4Z0Io9 $h5BridgeRequest;
        final /* synthetic */ boolean $verifySenderID;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Activity $activity;
            final /* synthetic */ Jg4Z0Io9 $h5BridgeRequest;
            final /* synthetic */ String $otp;
            final /* synthetic */ String $otpMessage;
            final /* synthetic */ String $reason;
            final /* synthetic */ String $senderID;
            final /* synthetic */ long $timestamp;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String str, String str2, String str3, long j10, Activity activity, String str4, Jg4Z0Io9 jg4Z0Io9, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$otpMessage = str;
                this.$otp = str2;
                this.$senderID = str3;
                this.$timestamp = j10;
                this.$activity = activity;
                this.$reason = str4;
                this.$h5BridgeRequest = jg4Z0Io9;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$otpMessage, this.$otp, this.$senderID, this.$timestamp, this.$activity, this.$reason, this.$h5BridgeRequest, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws JSONException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$otpMessage.length() > 0) {
                    SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
                    SFMiYa.wtGiK9b(sFMiYa, "sms_polling_callback_received", "receive_sms", "SUCCESS", null, null, 24, null);
                    if (SFMiYa.dUI84) {
                        SFMiYa.wtGiK9b(sFMiYa, "sms_polling_callback_received", "receive_sms", "OTP validation process already in process", null, null, 24, null);
                    } else {
                        SFMiYa.wtGiK9b(sFMiYa, "sms_polling_callback_received", "receive_sms", "OTP validation process started", null, null, 24, null);
                        SFMiYa.dUI84 = true;
                        if (SFMiYa.oZ7qYn) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", true);
                            jSONObject.put("otp", this.$otp);
                            jSONObject.put("otp_message", this.$otpMessage);
                            jSONObject.put("sms_sender_id", this.$senderID);
                            jSONObject.put("sms_received_timestamp", this.$timestamp);
                            jSONObject.put("otp_read_type", "auto_read_sms_polling");
                            AliKj1I.mK94T("paytmOauthSmsAutoRetriever", jSONObject);
                            sFMiYa.oyaOvpOs(this.$activity);
                        } else {
                            ZnYtB8l znYtB8l = ZnYtB8l.eszJ2B0a;
                            znYtB8l.zPJpxWz(this.$otp);
                            znYtB8l.uTIfLNK0(this.$otpMessage);
                            znYtB8l.uYRSwDm(this.$senderID);
                            znYtB8l.yxejkub(this.$timestamp);
                            znYtB8l.qLLw0g("auto_read_sms_polling");
                        }
                    }
                } else {
                    SFMiYa sFMiYa2 = SFMiYa.eszJ2B0a;
                    SFMiYa.wtGiK9b(sFMiYa2, "sms_polling_callback_received", "receive_sms", gVZkz.eXbrRuDk, this.$reason, null, 16, null);
                    SFMiYa.mK94T(sFMiYa2, SFMiYa.qLLw0g, this.$activity, SFMiYa.uTIfLNK0, SFMiYa.yxejkub, SFMiYa.q1ORKN, false, this.$h5BridgeRequest, 32, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(boolean z10, Activity activity, Jg4Z0Io9 jg4Z0Io9, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$verifySenderID = z10;
            this.$activity = activity;
            this.$h5BridgeRequest = jg4Z0Io9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(Activity activity, Jg4Z0Io9 jg4Z0Io9, String str, String str2, String str3, String str4, long j10) {
            SFMiYa.zPJpxWz = false;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new MY3jR(str3, str, str4, j10, activity, str2, jg4Z0Io9, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$verifySenderID, this.$activity, this.$h5BridgeRequest, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = ((long) SFMiYa.uTIfLNK0) * ((long) 1000);
                this.label = 1;
                if (VX4rr.aXYSYCVY(j10, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!SFMiYa.eszJ2B0a.c1pvtY()) {
                return Unit.INSTANCE;
            }
            SFMiYa.zPJpxWz = true;
            SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
            long j11 = SFMiYa.qLLw0g;
            long j12 = SFMiYa.yxejkub;
            boolean z10 = this.$verifySenderID;
            final Activity activity = this.$activity;
            final Jg4Z0Io9 jg4Z0Io9 = this.$h5BridgeRequest;
            smsOtpUtils.ivfTYNl(j11, j12, z10, new Function5() { // from class: net.one97.paytm.oauth.h5.U080F
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    return SFMiYa.RFQ3AA8.invokeSuspend$lambda$0(activity, jg4Z0Io9, (String) obj2, (String) obj3, (String) obj4, (String) obj5, ((Long) obj6).longValue());
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class W7Cnq5 implements net.one97.paytm.oauth.h5.MY3jR {
        public final /* synthetic */ Jg4Z0Io9 eszJ2B0a;

        public W7Cnq5(Jg4Z0Io9 jg4Z0Io9) {
            this.eszJ2B0a = jg4Z0Io9;
        }

        @Override // net.one97.paytm.oauth.h5.MY3jR
        public void aXYSYCVY(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.eszJ2B0a.eLbhX59K(bundle);
        }

        @Override // net.one97.paytm.oauth.h5.MY3jR
        public void eszJ2B0a() {
            WeakReference weakReference = SFMiYa.zDWsfFRp;
            if (weakReference == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activityReference");
                weakReference = null;
            }
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a.qLLw0g(activity);
            }
        }
    }

    static {
        Integer AUTO_READ_POLLING_INTERVAL_DEFAULT_VALUE = net.one97.paytm.oauth.utils.QChIE25g.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(AUTO_READ_POLLING_INTERVAL_DEFAULT_VALUE, "AUTO_READ_POLLING_INTERVAL_DEFAULT_VALUE");
        uTIfLNK0 = AUTO_READ_POLLING_INTERVAL_DEFAULT_VALUE.intValue();
        Long OTP_VALIDITY_DURATION_DEFAULT_VALUE = net.one97.paytm.oauth.utils.QChIE25g.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(OTP_VALIDITY_DURATION_DEFAULT_VALUE, "OTP_VALIDITY_DURATION_DEFAULT_VALUE");
        yxejkub = OTP_VALIDITY_DURATION_DEFAULT_VALUE.longValue();
        jAM6dcNA = Q5YIo.aXYSYCVY();
        rtsRj = Q5YIo.eszJ2B0a();
        oyaOvpOs = 8;
    }

    public static final Unit d3penA(String str) {
        if (p261ig.LNd998w.bsO5Vo().r1Qlf().booleanValue()) {
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "deb_service", "native_bridge_validation_error", CollectionsKt.arrayListOf("", "", str, "Input data in bridge params invalid"), null, "", "oauth", null, 128, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit egsKh(Jg4Z0Io9 jg4Z0Io9, boolean z10, String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (z10) {
            Bundle bundle = new Bundle();
            bundle.putString("sms_data", result);
            jg4Z0Io9.zDWsfFRp(bundle);
        } else {
            Bundle bundle2 = new Bundle();
            bundle2.putString("sms_data", result);
            jg4Z0Io9.eLbhX59K(bundle2);
        }
        return Unit.INSTANCE;
    }

    public static final void fk0tr(Activity activity, boolean z10) {
        if (!OAuthUtils.gA0EO().booleanValue()) {
            OAuthUtils.fIz14cTt(activity, null, Boolean.valueOf(!z10));
        } else {
            OAuthUtils.sVizei(activity, null, true);
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), z10 ? "session_expiry" : "login_signup", "mobile_number_list_popup_loaded", new ArrayList(), null, z10 ? "/session_expiry" : "/login_signup", "OAUTH_H5", null, 128, null);
        }
    }

    public static /* synthetic */ void mK94T(SFMiYa sFMiYa, long j10, Activity activity, int i10, long j11, boolean z10, boolean z11, Jg4Z0Io9 jg4Z0Io9, int i11, Object obj) {
        sFMiYa.eImdmIyv(j10, activity, i10, j11, z10, (i11 & 32) != 0 ? true : z11, jg4Z0Io9);
    }

    public static /* synthetic */ void sgXstV(SFMiYa sFMiYa, NetworkCustomError networkCustomError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            networkCustomError = null;
        }
        sFMiYa.myMyVU(networkCustomError);
    }

    public static /* synthetic */ void wtGiK9b(SFMiYa sFMiYa, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str4 = "";
        }
        if ((i10 & 16) != 0) {
            str5 = "";
        }
        sFMiYa.nyeBEo(str, str2, str3, str4, str5);
    }

    public static final Unit z3luKc(Jg4Z0Io9 jg4Z0Io9, boolean z10, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Bundle bundle = new Bundle();
        bundle.putBoolean("success", z10);
        if (z10) {
            jg4Z0Io9.zDWsfFRp(bundle);
        } else {
            bundle.putString(SprintAnalyticsParams.ERROR_TYPE, reason);
            jg4Z0Io9.eLbhX59K(bundle);
        }
        return Unit.INSTANCE;
    }

    public final net.one97.paytm.oauth.h5.MY3jR bsO5Vo() {
        net.one97.paytm.oauth.h5.AAnYcst aAnYcst = eLbhX59K;
        if (aAnYcst != null) {
            return aAnYcst.eszJ2B0a();
        }
        return null;
    }

    public final boolean c1pvtY() {
        return rJCQt16;
    }

    public final void eImdmIyv(long j10, Activity activity, int i10, long j11, boolean z10, boolean z11, Jg4Z0Io9 h5BridgeRequest) {
        Intrinsics.checkNotNullParameter(h5BridgeRequest, "h5BridgeRequest");
        if (activity == null || zPJpxWz || !rJCQt16) {
            return;
        }
        qLLw0g = j10;
        uTIfLNK0 = i10;
        yxejkub = j11;
        q1ORKN = z10;
        wtGiK9b(this, "sms_polling_for_auto_read_otp_started", "receive_sms", "lastOtpTimeStamp : " + j10 + ", autoReadPollingInterval : " + i10, null, null, 24, null);
        uYRSwDm = kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(jAM6dcNA.plus(new AAnYcst(QChIE25g.mK94T, h5BridgeRequest))), null, null, new RFQ3AA8(z11, activity, h5BridgeRequest, null), 3, null);
    }

    public final void eTQUrp(String urlOrAssetPath, Bundle bundle, String deeplinkData, boolean z10, Context context) {
        Intrinsics.checkNotNullParameter(urlOrAssetPath, "urlOrAssetPath");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(deeplinkData, "deeplinkData");
        Intrinsics.checkNotNullParameter(context, "context");
        OauthModule.uTIfLNK0().loadUrl(urlOrAssetPath, bundle, deeplinkData, z10, context);
    }

    public final String f4bPf(Context context, SubscriptionInfo subscriptionInfo) {
        String number = subscriptionInfo.getNumber();
        if (number == null) {
            number = "";
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30 && fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_NUMBERS") == 0) {
            if (i10 >= 33) {
                Object systemService = context.getSystemService("telephony_subscription_service");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SubscriptionManager");
                String phoneNumber = ((SubscriptionManager) systemService).getPhoneNumber(subscriptionInfo.getSubscriptionId());
                Intrinsics.checkNotNullExpressionValue(phoneNumber, "getPhoneNumber(...)");
                if (!StringsKt.isBlank(phoneNumber)) {
                    return phoneNumber;
                }
            } else {
                Object systemService2 = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
                Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                String line1Number = ((TelephonyManager) systemService2).createForSubscriptionId(subscriptionInfo.getSubscriptionId()).getLine1Number();
                if (line1Number != null && !StringsKt.isBlank(line1Number)) {
                    return line1Number;
                }
            }
        }
        return number;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:647:0x0f1b  */
    /* JADX WARN: Code duplicated, block: B:650:0x0f27  */
    /* JADX WARN: Code duplicated, block: B:651:0x0f2e  */
    /* JADX WARN: Code duplicated, block: B:653:0x0f31  */
    /* JADX WARN: Code duplicated, block: B:654:0x0f33  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v84, types: [net.one97.paytm.oauth.h5.AliKj1I] */
    /* JADX WARN: Type inference failed for: r1v123, types: [net.one97.paytm.oauth.h5.JmXmcSi] */
    /* JADX WARN: Type inference failed for: r1v28, types: [net.one97.paytm.oauth.h5.JmXmcSi] */
    /* JADX WARN: Type inference failed for: r1v46, types: [net.one97.paytm.oauth.h5.JmXmcSi] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r1v9, types: [net.one97.paytm.oauth.h5.JmXmcSi] */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.Serializable, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v124 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.ref.Reference] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, net.one97.paytm.oauth.h5.Jg4Z0Io9] */
    /* JADX WARN: Type inference failed for: r3v4, types: [net.one97.paytm.oauth.h5.Jg4Z0Io9] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r52v0, types: [net.one97.paytm.oauth.h5.SFMiYa] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void gA0EO(final Activity activity, Jg4Z0Io9 jg4Z0Io9, Bundle bundle) throws JSONException {
        String str;
        String str2;
        WeakReference weakReference;
        ?? r10;
        Activity activity2;
        String string;
        String str3;
        WeakReference weakReference2;
        String str4;
        WeakReference weakReference3;
        String string2;
        String string3;
        String strValueOf;
        String strValueOf2;
        PSPInfo pSPInfoQLLw0g;
        boolean z10;
        String str5;
        Serializable serializable;
        ArrayList arrayList;
        String string4;
        List listSplit$default;
        Object serializable2;
        final ?? _h5BridgeRequest = jg4Z0Io9;
        Intrinsics.checkNotNullParameter(_h5BridgeRequest, "_h5BridgeRequest");
        zDWsfFRp = new WeakReference(activity);
        eLbhX59K = null;
        String strEszJ2B0a = _h5BridgeRequest.eszJ2B0a();
        String networkCountryIso = "";
        if (strEszJ2B0a != null) {
            switch (strEszJ2B0a.hashCode()) {
                case -2048794936:
                    str = "";
                    str2 = null;
                    if (strEszJ2B0a.equals("paytmOauthIsDeviceBindingExist")) {
                        if (bundle == null || !bundle.containsKey("vertical_name")) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                        } else {
                            String string5 = bundle.getString("vertical_name", str);
                            String string6 = bundle.getString("psp_ids", str);
                            Intrinsics.checkNotNull(string5);
                            if (string5.length() == 0) {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, "Vertical name can't be empty", 1007);
                            } else {
                                net.one97.paytm.oauth.utils.Gyx10a gyx10a = net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a;
                                Intrinsics.checkNotNull(string6);
                                p475pg.JQAVH jqavhOyaOvpOs = net.one97.paytm.oauth.utils.Gyx10a.oyaOvpOs(gyx10a, string5, string6, null, true, 4, null);
                                ?? bundle2 = new Bundle();
                                bundle2.putBoolean("success", jqavhOyaOvpOs.getSuccess());
                                List<p475pg.XR9Xco> pspIDsStatus = jqavhOyaOvpOs.getPspIDsStatus();
                                if (pspIDsStatus == null) {
                                    pspIDsStatus = CollectionsKt.emptyList();
                                }
                                bundle2.putSerializable("psp_info", pspIDsStatus.toArray(new p475pg.XR9Xco[0]));
                                if (jqavhOyaOvpOs.getSuccess()) {
                                    _h5BridgeRequest.zDWsfFRp(bundle2);
                                } else {
                                    p475pg.Lx1jI errorType = jqavhOyaOvpOs.getErrorType();
                                    String strName = errorType != null ? errorType.name() : null;
                                    bundle2.putString(SprintAnalyticsParams.ERROR_TYPE, strName == null ? str : strName);
                                    bundle2.putString("deb_fail_reason", jqavhOyaOvpOs.getDebFailReason());
                                    _h5BridgeRequest.eLbhX59K(bundle2);
                                }
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                    }
                    Bundle bundle3 = new Bundle();
                    weakReference = zDWsfFRp;
                    r10 = weakReference;
                    if (weakReference == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activityReference");
                        r10 = str2;
                    }
                    activity2 = (Activity) r10.get();
                    if (activity2 != null) {
                        string = activity2.getString(p261ig.NUIvmoc.error_action_not_supported);
                    } else {
                        string = str2;
                    }
                    if (string == null) {
                        str3 = str;
                    } else {
                        str3 = string;
                    }
                    bundle3.putString("reason", str3);
                    _h5BridgeRequest.eLbhX59K(bundle3);
                    Unit unit2 = Unit.INSTANCE;
                    break;
                case -1931651054:
                    str = "";
                    str2 = null;
                    if (strEszJ2B0a.equals("paytmOauthLaunchSimCardManagerSettings")) {
                        JmXmcSi.eszJ2B0a.uTIfLNK0(activity, _h5BridgeRequest, bundle);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    Bundle bundle4 = new Bundle();
                    weakReference = zDWsfFRp;
                    r10 = weakReference;
                    if (weakReference == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("activityReference");
                        r10 = str2;
                    }
                    activity2 = (Activity) r10.get();
                    if (activity2 != null) {
                        string = activity2.getString(p261ig.NUIvmoc.error_action_not_supported);
                    } else {
                        string = str2;
                    }
                    if (string == null) {
                        str3 = str;
                    } else {
                        str3 = string;
                    }
                    bundle4.putString("reason", str3);
                    _h5BridgeRequest.eLbhX59K(bundle4);
                    Unit unit4 = Unit.INSTANCE;
                    break;
                case -1925254874:
                    str = "";
                    if (strEszJ2B0a.equals("logoutAllDevices")) {
                        String str6 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.oZ7qYn;
                        String str7 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.XbU7b.dUI84;
                        String str8 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.eLbhX59K;
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.uYRSwDm(new D7.AAnYcst(str6, str7, str8, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.eImdmIyv));
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.yxejkub();
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.dUI84(new D7.AAnYcst(str6, str7, str8, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.egsKh), null, 2, null);
                        Bundle bundle5 = new Bundle();
                        bundle5.putString("logout_action", "logoutAllDevices");
                        WeakReference weakReference4 = zDWsfFRp;
                        if (weakReference4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("activityReference");
                            weakReference2 = null;
                        } else {
                            weakReference2 = weakReference4;
                        }
                        p323kg.RFQ3AA8.rJCQt16((Context) weakReference2.get(), new XbU7b(_h5BridgeRequest, bundle5));
                        Unit unit5 = Unit.INSTANCE;
                    }
                    break;
                case -1848795619:
                    if (strEszJ2B0a.equals("paytmOauthIsDeviceBoundForAnyPspId")) {
                        if (bundle == null || !bundle.containsKey("vertical_name")) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                        } else {
                            String string7 = bundle.getString("vertical_name", "");
                            Intrinsics.checkNotNull(string7);
                            if (string7.length() == 0) {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, "Vertical name can't be empty", 1007);
                                break;
                            } else if (net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a.n84TFkA9(string7, true)) {
                                _h5BridgeRequest.zDWsfFRp(new Bundle());
                            } else {
                                _h5BridgeRequest.eLbhX59K(new Bundle());
                            }
                        }
                        Unit unit6 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -1833631119:
                    if (!strEszJ2B0a.equals("paytmOauthCheckAndInitiateDeviceBinding")) {
                        str = "";
                    } else if (bundle == null) {
                        AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                    } else if (bundle.containsKey("vertical_name") && bundle.containsKey("flowName") && bundle.containsKey("screen_name")) {
                        String string8 = bundle.getString("vertical_name", "");
                        String string9 = bundle.getString("flowName", "");
                        String string10 = bundle.getString("psp_ids", "");
                        boolean z11 = bundle.getBoolean("auto_device_binding");
                        boolean z12 = bundle.getBoolean("show_continue_with_otp");
                        boolean z13 = bundle.getBoolean("is_custom_handling_for_continue_with_otp");
                        boolean z14 = bundle.getBoolean("is_force_device_binding");
                        boolean z15 = bundle.getBoolean("is_upi_plugin_sdk");
                        String string11 = bundle.getString("screen_name", "");
                        String string12 = bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER);
                        if (string12 == null) {
                            string12 = "";
                        }
                        String string13 = bundle.getString("deb_init_reason");
                        if (string13 == null) {
                            string13 = "";
                        }
                        String string14 = bundle.getString("deb_init_sub_reason");
                        if (string14 == null) {
                            string14 = "";
                            str4 = string14;
                        } else {
                            str4 = "";
                        }
                        String string15 = bundle.getString("utm_source");
                        if (string15 == null) {
                            string15 = str4;
                        }
                        String string16 = bundle.getString("utm_campaign");
                        if (string16 == null) {
                            string16 = str4;
                        }
                        String str9 = string14;
                        String string17 = bundle.getString("utm_medium");
                        if (string17 == null) {
                            string17 = str4;
                        }
                        String str10 = string13;
                        Bundle bundle6 = bundle.getBundle("meta_info");
                        if (bundle6 == null) {
                            bundle6 = new Bundle();
                        }
                        bundle6.putString("utm_source", string15);
                        bundle6.putString("utm_campaign", string16);
                        bundle6.putString("utm_medium", string17);
                        Intrinsics.checkNotNull(string8);
                        if (string8.length() != 0) {
                            Intrinsics.checkNotNull(string9);
                            if (string9.length() != 0) {
                                Intrinsics.checkNotNull(string11);
                                if (string11.length() != 0) {
                                    rjljd6i = _h5BridgeRequest;
                                    Intrinsics.checkNotNull(string10);
                                    net.one97.paytm.oauth.utils.SFMiYa sFMiYaAXYSYCVY = new net.one97.paytm.oauth.utils.SFMiYa.MY3jR(string9, string8, string11, string10).eszJ2B0a(z11).osx7Pl0E(z13).qLLw0g(z12).oZ7qYn(z15).dUI84(z14).zPJpxWz(string12).eLbhX59K(str10).zDWsfFRp(str9).rjljd6i(bundle6).aXYSYCVY();
                                    net.one97.paytm.oauth.utils.Gyx10a gyx10a2 = net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a;
                                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                                    gyx10a2.rjljd6i((AppCompatActivity) activity, sFMiYaAXYSYCVY, new GU39Hcg(), true);
                                    Unit unit7 = Unit.INSTANCE;
                                }
                            }
                        }
                        AliKj1I.eImdmIyv(_h5BridgeRequest, "Vertical name can't be empty", 1007);
                    } else {
                        AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                    }
                    break;
                case -1797909288:
                    if (strEszJ2B0a.equals("paytmOauthLaunchSettingsPanel")) {
                        JmXmcSi.eszJ2B0a.q1ORKN(activity, _h5BridgeRequest, bundle);
                        Unit unit8 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -1305722434:
                    if (strEszJ2B0a.equals("paytmOauthCheckMobileData")) {
                        final Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
                        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                        O5Z56VT6.zDWsfFRp(o5z56vt6, "deb_connectivity_mobile_data_check", "deb_connectivity_mobile_data_checked", CollectionsKt.listOf(o5z56vt6.eszJ2B0a()), null, 8, null);
                        if (fc6oya3h.RFQ3AA8.eszJ2B0a(applicationContext, "android.permission.READ_PHONE_STATE") == 0) {
                            NUIvmoc.eszJ2B0a.eLbhX59K(applicationContext, bundle != null ? bundle.getInt(SDKConstants.GA_SUBS_ID) : 0, new Function2() { // from class: net.one97.paytm.oauth.h5.VVpVRy
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return SFMiYa.ceTXybVl(applicationContext, _h5BridgeRequest, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue());
                                }
                            });
                        } else {
                            o5z56vt6.ivfTYNl("deb_connectivity_mobile_data_check", "deb_connectivity_mobile_data_checked", CollectionsKt.listOf((Object[]) new String[]{"is_mobile_data_on=false", "mobile_data_enabled_for_sub_id=false", "has_default_data_sub_id=false", p497q7.SFMiYa.WEEX_GPS_STATUS_CODE_PERMISSION_DENIED, o5z56vt6.eszJ2B0a()}), p497q7.SFMiYa.WEEX_GPS_STATUS_CODE_PERMISSION_DENIED, "1009");
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Read Phone State Permission Not Available", 1009);
                        }
                        Unit unit9 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -1003377710:
                    if (strEszJ2B0a.equals("authSV1Signature")) {
                        Bundle bundle7 = new Bundle();
                        if (bundle != null && bundle.containsKey("urlWithParams") && bundle.containsKey("httpMethod") && bundle.containsKey("headers") && bundle.containsKey("requestBody")) {
                            String string18 = bundle.getString("urlWithParams", "");
                            String string19 = bundle.getString("httpMethod", "");
                            String string20 = bundle.getString("api_name", "");
                            Serializable serializable3 = bundle.getSerializable("headers");
                            Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                            String string21 = bundle.getString("requestBody", "");
                            O0DWnU o0DWnU = O0DWnU.eszJ2B0a;
                            Intrinsics.checkNotNull(string18);
                            Intrinsics.checkNotNull(string19);
                            String strDUI84 = o0DWnU.dUI84(string18, string19, (HashMap) serializable3, string21);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("success", true);
                            jSONObject.put("CLIENT_SIGNATURE", strDUI84);
                            jSONObject.put("api_name", string20);
                            AliKj1I.mK94T("paytmOauthClientSignatureBackground", jSONObject);
                            bundle7.putString("CLIENT_SIGNATURE", strDUI84);
                            _h5BridgeRequest.zDWsfFRp(bundle7);
                        } else {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                        }
                        Unit unit10 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -824447062:
                    if (strEszJ2B0a.equals("paytmOauthFetchSimNetworkIso")) {
                        Object systemService = OauthModule.uTIfLNK0().getApplicationContext().getSystemService(p524r4.HicDZW.KEY_PHONE);
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                        TelephonyManager telephonyManager = (TelephonyManager) systemService;
                        int i10 = Build.VERSION.SDK_INT;
                        String networkCountryIso2 = i10 >= 30 ? telephonyManager.getNetworkCountryIso(0) : telephonyManager.getNetworkCountryIso();
                        if (i10 >= 30) {
                            try {
                                networkCountryIso = telephonyManager.getNetworkCountryIso(1);
                            } catch (IllegalArgumentException e10) {
                                e10.toString();
                            }
                        }
                        String simCountryIso = telephonyManager.getSimCountryIso();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("network_iso1", networkCountryIso2);
                        jSONObject2.put("network_iso2", networkCountryIso);
                        jSONObject2.put("sim_country_iso", simCountryIso);
                        Bundle bundle8 = new Bundle();
                        bundle8.putString("country_iso_details", jSONObject2.toString());
                        _h5BridgeRequest.zDWsfFRp(bundle8);
                        Unit unit11 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -800690161:
                    if (strEszJ2B0a.equals("paytmOauthIsIntentResolvable")) {
                        JmXmcSi.eszJ2B0a.zPJpxWz(activity, _h5BridgeRequest, bundle);
                        Unit unit12 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -720245686:
                    if (!strEszJ2B0a.equals("paytmOauthSaveDeviceBindingInfo")) {
                        str = "";
                    } else if (bundle == null || !bundle.containsKey("device_binding_info")) {
                        AliKj1I.eImdmIyv(_h5BridgeRequest, "device_binding_info json missing", 1002);
                    } else {
                        String string22 = bundle.getString("device_binding_info");
                        net.one97.paytm.oauth.utils.helper.AAnYcst.eszJ2B0a.zDWsfFRp((CJRDeviceBindingInfoV2) new Gson().fromJson(string22 != null ? string22 : "", CJRDeviceBindingInfoV2.class));
                        _h5BridgeRequest.zDWsfFRp(new Bundle());
                        Unit unit13 = Unit.INSTANCE;
                    }
                    break;
                case -680195544:
                    if (!strEszJ2B0a.equals("paytmOauthGetSmsMetaData")) {
                        str = "";
                    } else if (fc6oya3h.RFQ3AA8.eszJ2B0a(OauthModule.uTIfLNK0().getApplicationContext(), "android.permission.READ_SMS") != 0) {
                        AliKj1I.eImdmIyv(_h5BridgeRequest, "read_sms permission not available ", 1014);
                    } else {
                        if (bundle == null || !bundle.containsKey("filter_column_name")) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                        } else {
                            Serializable serializable4 = bundle.getSerializable("filter_column_name");
                            Intrinsics.checkNotNull(serializable4, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                            HashMap map = (HashMap) serializable4;
                            String string23 = bundle.getString("filter_table_name", "");
                            if (map.isEmpty()) {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, "Column name to filter can't be empty", 1014);
                            } else {
                                Intrinsics.checkNotNull(string23);
                                if (string23.length() == 0) {
                                    AliKj1I.eImdmIyv(_h5BridgeRequest, "Table name to filter can't be empty", 1015);
                                } else {
                                    SmsOtpUtils.eszJ2B0a.osx7Pl0E(map, string23, new Function2() { // from class: net.one97.paytm.oauth.h5.Bv3FS
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return SFMiYa.egsKh(_h5BridgeRequest, ((Boolean) obj).booleanValue(), (String) obj2);
                                        }
                                    });
                                }
                            }
                        }
                        Unit unit14 = Unit.INSTANCE;
                    }
                    break;
                case -357454252:
                    if (strEszJ2B0a.equals("softLogout")) {
                        String str11 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.dUI84;
                        String str12 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.XbU7b.oZ7qYn;
                        String str13 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.eLbhX59K;
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.uYRSwDm(new D7.AAnYcst(str11, str12, str13, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.eImdmIyv));
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.yxejkub();
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.dUI84(new D7.AAnYcst(str11, str12, str13, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.sgXstV), null, 2, null);
                        eLbhX59K = new net.one97.paytm.oauth.h5.AAnYcst.MY3jR(new W7Cnq5(_h5BridgeRequest)).eszJ2B0a();
                        net.one97.paytm.oauth.utils.HicDZW hicDZW = net.one97.paytm.oauth.utils.HicDZW.eszJ2B0a;
                        WeakReference weakReference5 = zDWsfFRp;
                        if (weakReference5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("activityReference");
                            weakReference3 = null;
                        } else {
                            weakReference3 = weakReference5;
                        }
                        hicDZW.uYRSwDm((Activity) weakReference3.get());
                        Unit unit15 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -270578068:
                    if (strEszJ2B0a.equals("paytmOauthShowMobileNumberPicker")) {
                        if (p261ig.LNd998w.bsO5Vo().iQJlO()) {
                            if (bundle != null && bundle.containsKey("h5_redirection_type")) {
                                final boolean zEquals = StringsKt.equals(bundle.getString("h5_redirection_type", ""), "session_login", true);
                                if (activity != null) {
                                    activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.oauth.h5.JQAVH
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            SFMiYa.fk0tr(activity, zEquals);
                                        }
                                    });
                                    Unit unit16 = Unit.INSTANCE;
                                }
                            }
                            if (bundle != null && bundle.containsKey("login_screen_loaded_timestamp")) {
                                mTWLV = bundle.getLong("login_screen_loaded_timestamp", 0L);
                            }
                            _h5BridgeRequest.zDWsfFRp(new Bundle());
                        } else {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "GTM Key disabled to show mobile prefill feature", 1004);
                        }
                        Unit unit17 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -54119087:
                    if (strEszJ2B0a.equals("normalLogout")) {
                        if (bundle == null || (string2 = bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER)) == null) {
                            string2 = "";
                        }
                        if (bundle != null && (string3 = bundle.getString("deep_link")) != null) {
                            networkCountryIso = string3;
                        }
                        String str14 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.osx7Pl0E;
                        String str15 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.XbU7b.osx7Pl0E;
                        String str16 = net.one97.paytm.oauth.utils.helper.N1vNRFSd.RFQ3AA8.eLbhX59K;
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.uYRSwDm(new D7.AAnYcst(str14, str15, str16, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.eImdmIyv));
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.yxejkub();
                        net.one97.paytm.oauth.utils.helper.N1vNRFSd.dUI84(new D7.AAnYcst(str14, str15, str16, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.egsKh), null, 2, null);
                        Bundle bundle9 = new Bundle();
                        bundle9.putString("logout_action", "normalLogout");
                        String sSOToken = OauthModule.uTIfLNK0().getSSOToken();
                        if (TextUtils.isEmpty(sSOToken)) {
                            sSOToken = OAuthPreferenceHelper.eszJ2B0a.rtsRj();
                        }
                        if (TextUtils.isEmpty(sSOToken)) {
                            sSOToken = null;
                        }
                        if (sSOToken != null) {
                            Bundle bundle10 = new Bundle();
                            if (string2.length() > 0) {
                                bundle10.putString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER, string2);
                            }
                            if (networkCountryIso.length() > 0) {
                                bundle10.putString("deep_link", networkCountryIso);
                            }
                            String str17 = sSOToken;
                            ?? r11 = AliKj1I.eszJ2B0a;
                            WeakReference weakReference6 = zDWsfFRp;
                            if (weakReference6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("activityReference");
                                weakReference6 = null;
                            }
                            r11.dUI84(str17, weakReference6, _h5BridgeRequest, bundle10, bundle9);
                        }
                        Unit unit18 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case -15203521:
                    if (strEszJ2B0a.equals("paytmOauthFetchSimCardDetails")) {
                        Context applicationContext2 = OauthModule.uTIfLNK0().getApplicationContext();
                        if (fc6oya3h.RFQ3AA8.eszJ2B0a(applicationContext2, "android.permission.READ_PHONE_STATE") == 0) {
                            List<SubscriptionInfo> listYxejkub = OAuthUtils.yxejkub();
                            JSONArray jSONArray = new JSONArray();
                            for (SubscriptionInfo subscriptionInfo : listYxejkub) {
                                JSONObject jSONObject3 = new JSONObject();
                                CharSequence displayName = subscriptionInfo.getDisplayName();
                                jSONObject3.put("display_name", displayName != null ? displayName.toString() : null);
                                CharSequence carrierName = subscriptionInfo.getCarrierName();
                                jSONObject3.put("carrier_name", carrierName != null ? carrierName.toString() : null);
                                jSONObject3.put("icc_id", subscriptionInfo.getIccId());
                                jSONObject3.put(SDKConstants.GA_SUBS_ID, subscriptionInfo.getSubscriptionId());
                                Intrinsics.checkNotNull(subscriptionInfo);
                                jSONObject3.put(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER, f4bPf(applicationContext2, subscriptionInfo));
                                jSONObject3.put("sim_slot_index", subscriptionInfo.getSimSlotIndex());
                                jSONObject3.put("country_iso_code", subscriptionInfo.getCountryIso());
                                int i11 = Build.VERSION.SDK_INT;
                                jSONObject3.put("carrier_id", i11 >= 29 ? subscriptionInfo.getCarrierId() : -1);
                                if (i11 >= 29) {
                                    strValueOf = subscriptionInfo.getMccString();
                                    if (strValueOf == null) {
                                        strValueOf = "";
                                    }
                                } else {
                                    strValueOf = String.valueOf(subscriptionInfo.getMcc());
                                }
                                if (i11 >= 29) {
                                    strValueOf2 = subscriptionInfo.getMncString();
                                    if (strValueOf2 == null) {
                                        strValueOf2 = "";
                                    }
                                } else {
                                    strValueOf2 = String.valueOf(subscriptionInfo.getMnc());
                                }
                                jSONObject3.put("mcc", strValueOf);
                                jSONObject3.put("mnc", strValueOf2);
                                if (i11 >= 28) {
                                    jSONObject3.put("is_esim", subscriptionInfo.isEmbedded());
                                }
                                jSONArray.put(jSONObject3);
                            }
                            Bundle bundle11 = new Bundle();
                            bundle11.putString("sim_card_details", jSONArray.toString());
                            _h5BridgeRequest.zDWsfFRp(bundle11);
                        } else {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Permission not granted for fetching sim card details", 1009);
                        }
                        Unit unit19 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 168290350:
                    if (strEszJ2B0a.equals("paytmOauthIsParentTraceAvailable")) {
                        if (net.one97.paytm.oauth.utils.helper.N1vNRFSd.zDWsfFRp() != null) {
                            _h5BridgeRequest.zDWsfFRp(new Bundle());
                        } else {
                            _h5BridgeRequest.eLbhX59K(new Bundle());
                        }
                        Unit unit20 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 175073686:
                    if (strEszJ2B0a.equals("paytmOauthGetPublicKey")) {
                        PublicKey publicKeyQLLw0g = O0DWnU.qLLw0g(O0DWnU.eszJ2B0a, null, 1, null);
                        if (publicKeyQLLw0g == null) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Please generate public key first", 1001);
                        } else {
                            Bundle bundle12 = new Bundle();
                            bundle12.putString("public_key", Base64.encodeToString(publicKeyQLLw0g.getEncoded(), 2));
                            _h5BridgeRequest.zDWsfFRp(bundle12);
                        }
                        Unit unit21 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 252047962:
                    if (!strEszJ2B0a.equals("paytmOauthManageBridgeEventsSubscription")) {
                        str = "";
                    } else if (bundle != null && bundle.containsKey("js_bridge_events_list") && bundle.containsKey("is_subscribing")) {
                        String string24 = bundle.getString("js_bridge_events_list");
                        networkCountryIso = string24 != null ? string24 : "";
                        boolean z16 = bundle.getBoolean("is_subscribing");
                        if (StringsKt.isBlank(networkCountryIso)) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Bridge Events missing in the data", 1002);
                        } else {
                            ArrayList arrayList2 = new ArrayList(StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) networkCountryIso).toString(), new String[]{","}, false, 0, 6, (Object) null));
                            if (z16) {
                                AliKj1I.wtGiK9b(arrayList2);
                            } else {
                                AliKj1I.jdF33N(arrayList2);
                            }
                            _h5BridgeRequest.zDWsfFRp(new Bundle());
                            Unit unit22 = Unit.INSTANCE;
                        }
                    } else {
                        AliKj1I.eImdmIyv(_h5BridgeRequest, "Data not available", 1002);
                    }
                    break;
                case 293327383:
                    if (strEszJ2B0a.equals("paytmOauthFetchPspInfo")) {
                        if (bundle == null || !bundle.containsKey("psp_id")) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "psp id not available", 1002);
                        } else {
                            String string25 = bundle.getString("psp_id", "");
                            Intrinsics.checkNotNull(string25);
                            if (string25.length() <= 0 || (pSPInfoQLLw0g = net.one97.paytm.oauth.utils.Gyx10a.eszJ2B0a.qLLw0g(string25)) == null) {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, "psp info not found", 1002);
                            } else {
                                Bundle bundle13 = new Bundle();
                                bundle13.putSerializable("psp_info", pSPInfoQLLw0g);
                                _h5BridgeRequest.zDWsfFRp(bundle13);
                            }
                        }
                        Unit unit23 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 428114411:
                    if (strEszJ2B0a.equals("paytmOauthGeneratePublicKey")) {
                        if (bundle == null || !bundle.containsKey(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER)) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                        } else {
                            String string26 = bundle.getString(p497q7.SFMiYa.COUNTLY_KEY_MOBILE_NUMBER);
                            if (string26 == null || string26.length() == 0) {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                            } else {
                                try {
                                    if (O0DWnU.ivfTYNl(O0DWnU.eszJ2B0a, string26, null, 2, null)) {
                                        _h5BridgeRequest.zDWsfFRp(new Bundle());
                                    } else {
                                        AliKj1I.eImdmIyv(_h5BridgeRequest, "Public key could not be generated", 1001);
                                    }
                                } catch (Exception e11) {
                                    e11.getLocalizedMessage();
                                    String localizedMessage = e11.getLocalizedMessage();
                                    AliKj1I.eImdmIyv(_h5BridgeRequest, localizedMessage != null ? localizedMessage : "", 1006);
                                }
                            }
                        }
                        Unit unit24 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 463127220:
                    if (strEszJ2B0a.equals("paytmOauthIsAirplaneModeOn")) {
                        Context applicationContext3 = OauthModule.uTIfLNK0().getApplicationContext();
                        Bundle bundle14 = new Bundle();
                        if (OAuthUtils.c1pvtY(applicationContext3)) {
                            bundle14.putBoolean("airplane_mode", true);
                        } else {
                            bundle14.putBoolean("airplane_mode", false);
                        }
                        _h5BridgeRequest.zDWsfFRp(bundle14);
                        Unit unit25 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 515702162:
                    if (strEszJ2B0a.equals("paytmOauthSendSmsToVmns")) {
                        Context applicationContext4 = OauthModule.uTIfLNK0().getApplicationContext();
                        if (fc6oya3h.RFQ3AA8.eszJ2B0a(applicationContext4, "android.permission.SEND_SMS") != 0) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Permission not granted for sending sms to users", 1011);
                        } else if (bundle != null) {
                            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                            Ref.IntRef intRef = new Ref.IntRef();
                            Ref.IntRef intRef2 = new Ref.IntRef();
                            intRef2.element = 2;
                            new ArrayList();
                            ArrayList<String> stringArrayList = bundle.getStringArrayList("vmn_list");
                            if (stringArrayList == null) {
                                stringArrayList = null;
                            }
                            String string27 = bundle.getString(SDKConstants.GA_SUBS_ID, "");
                            String string28 = bundle.getString("sms_text", "");
                            String string29 = bundle.getString("smsc_number", "");
                            String string30 = bundle.getString("sms_delay", "2");
                            boolean z17 = bundle.getBoolean("is_silent_deb", false);
                            String string31 = bundle.getString("state_token", "");
                            String string32 = bundle.getString("polling_frequency", "5,3,3");
                            ArrayList<String> arrayList3 = stringArrayList;
                            String string33 = bundle.getString("binding_timeout", "45");
                            final String string34 = bundle.getString("psp_id", "");
                            boolean z18 = bundle.getBoolean("otp_fallback_mandate", false);
                            ArrayList arrayList4 = new ArrayList();
                            if (bundle.containsKey("psp_ids_info")) {
                                net.one97.paytm.oauth.utils.XR9Xco xR9Xco = net.one97.paytm.oauth.utils.XR9Xco.eszJ2B0a;
                                z10 = z18;
                                str5 = "otp_fallback_mandate";
                                if (Build.VERSION.SDK_INT >= 33) {
                                    serializable = bundle.getSerializable("psp_ids_info", ArrayList.class);
                                } else {
                                    Serializable serializable5 = bundle.getSerializable("psp_ids_info");
                                    if (!(serializable5 instanceof ArrayList)) {
                                        serializable5 = null;
                                    }
                                    serializable = (ArrayList) serializable5;
                                }
                            } else {
                                z10 = z18;
                                str5 = "otp_fallback_mandate";
                                serializable = arrayList4;
                            }
                            if (arrayList3 != null && arrayList3.size() == 1) {
                                intRef2.element = 1;
                            }
                            String str18 = z17 ? "Silent Deb Input data is invalid or null or parameters missing" : "Input data is invalid or null or parameters missing";
                            Function0 function0 = new Function0() { // from class: net.one97.paytm.oauth.h5.HicDZW
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SFMiYa.d3penA(string34);
                                }
                            };
                            if (!z17) {
                                if (arrayList3 == null || arrayList3.isEmpty()) {
                                    AliKj1I.eImdmIyv(_h5BridgeRequest, str18, 1002);
                                } else if (string27 == null || string27.length() == 0) {
                                    AliKj1I.eImdmIyv(_h5BridgeRequest, str18, 1002);
                                } else if (string28 == null || string28.length() == 0) {
                                    AliKj1I.eImdmIyv(_h5BridgeRequest, str18, 1002);
                                }
                                break;
                            } else if (string34 == null || string34.length() == 0) {
                                Collection collection = (Collection) serializable;
                                if (collection == null || collection.isEmpty()) {
                                    AliKj1I.eImdmIyv(_h5BridgeRequest, str18, 1002);
                                    function0.invoke();
                                }
                                break;
                            } else if (string31 == null || string31.length() == 0) {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, str18, 1002);
                                function0.invoke();
                                break;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (z17) {
                                Intrinsics.checkNotNull(string33);
                                Integer intOrNull = StringsKt.toIntOrNull(string33);
                                int iIntValue = intOrNull != null ? intOrNull.intValue() : 45;
                                Collection collection2 = (Collection) serializable;
                                if (collection2 == null || collection2.isEmpty()) {
                                    Bundle bundle15 = new Bundle();
                                    int i12 = iIntValue;
                                    bundle15.putString("state_token", string31);
                                    bundle15.putString("polling_frequency", string32);
                                    bundle15.putLong("last_sms_sent_timestamp", jCurrentTimeMillis);
                                    bundle15.putStringArray("vmn_list", arrayList3 != null ? (String[]) arrayList3.toArray(new String[0]) : null);
                                    bundle15.putString("sms_text", string28);
                                    bundle15.putString("sms_delay", string30);
                                    bundle15.putString("smsc_number", string29);
                                    bundle15.putString(SDKConstants.GA_SUBS_ID, string27);
                                    bundle15.putBoolean(str5, z10);
                                    bundle15.putInt("binding_timeout", i12);
                                    bundle15.putString("psp_id", string34);
                                    net.one97.paytm.oauth.utils.Jg4Z0Io9.eszJ2B0a.mK94T(bundle15);
                                } else {
                                    Bundle bundle16 = new Bundle();
                                    bundle16.putString("polling_frequency", string32);
                                    bundle16.putLong("last_sms_sent_timestamp", jCurrentTimeMillis);
                                    bundle16.putString("sms_delay", string30);
                                    bundle16.putString("smsc_number", string29);
                                    bundle16.putString(SDKConstants.GA_SUBS_ID, string27);
                                    bundle16.putBoolean(str5, z10);
                                    bundle16.putInt("binding_timeout", iIntValue);
                                    bundle16.putSerializable("psp_ids_info", serializable);
                                    SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                                    net.one97.paytm.oauth.utils.Jg4Z0Io9.eszJ2B0a.eImdmIyv(bundle16);
                                }
                                Bundle bundle17 = new Bundle();
                                bundle17.putLong("last_sms_sent_timestamp", jCurrentTimeMillis);
                                jg4Z0Io9.zDWsfFRp(bundle17);
                            } else {
                                SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
                                Intrinsics.checkNotNull(string27);
                                Integer intOrNull2 = StringsKt.toIntOrNull(string27);
                                int iIntValue2 = intOrNull2 != null ? intOrNull2.intValue() : 0;
                                Intrinsics.checkNotNull(string28);
                                HicDZW hicDZW2 = new HicDZW(booleanRef, jCurrentTimeMillis, jg4Z0Io9, intRef, intRef2);
                                Intrinsics.checkNotNull(arrayList3);
                                Intrinsics.checkNotNull(string30);
                                smsOtpUtils.oyaOvpOs(applicationContext4, iIntValue2, string28, hicDZW2, arrayList3, Integer.parseInt(string30), string29);
                            }
                        }
                        Unit unit26 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 544263651:
                    if (strEszJ2B0a.equals("paytmOauthLaunchConnectivitySettings")) {
                        JmXmcSi.eszJ2B0a.qLLw0g(activity, _h5BridgeRequest, bundle);
                        Unit unit27 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 694910490:
                    if (strEszJ2B0a.equals("paytmOauthStartSmsAutoRetriever")) {
                        dUI84 = false;
                        oZ7qYn = true;
                        Bundle bundle18 = new Bundle();
                        boolean z19 = bundle != null && bundle.containsKey("is_otp_auto_read_mandatory") && bundle.getBoolean("is_otp_auto_read_mandatory");
                        if (bundle != null && bundle.containsKey("auto_read_polling_interval")) {
                            uTIfLNK0 = bundle.getInt("auto_read_polling_interval");
                        }
                        if (bundle != null && bundle.containsKey("auto_read_sms_inbox_check")) {
                            q1ORKN = bundle.getBoolean("auto_read_sms_inbox_check");
                        }
                        if (bundle != null && bundle.containsKey("last_otp_timestamp")) {
                            qLLw0g = bundle.getLong("last_otp_timestamp");
                        }
                        if (bundle != null && bundle.containsKey("otp_validity_duration")) {
                            yxejkub = bundle.getLong("otp_validity_duration");
                        }
                        ZnYtB8l znYtB8l = ZnYtB8l.eszJ2B0a;
                        if (bundle == null || (string4 = bundle.getString("sender_id_list")) == null || (listSplit$default = StringsKt.split$default((CharSequence) string4, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                            arrayList = null;
                        } else {
                            List list = listSplit$default;
                            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                String lowerCase = StringsKt.trim((CharSequence) it2.next()).toString().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                arrayList5.add(lowerCase);
                            }
                            ArrayList arrayList6 = new ArrayList();
                            for (Object obj : arrayList5) {
                                if (((String) obj).length() > 0) {
                                    arrayList6.add(obj);
                                }
                            }
                            if (arrayList6.isEmpty()) {
                                arrayList = null;
                            } else {
                                arrayList = arrayList6;
                            }
                        }
                        znYtB8l.oZ7qYn(arrayList);
                        ZnYtB8l znYtB8l2 = ZnYtB8l.eszJ2B0a;
                        if (znYtB8l2.eLbhX59K() != null) {
                            bundle18.putBoolean("success", false);
                            Integer numELbhX59K = znYtB8l2.eLbhX59K();
                            Intrinsics.checkNotNull(numELbhX59K);
                            bundle18.putInt("failure", numELbhX59K.intValue());
                            _h5BridgeRequest.eLbhX59K(bundle18);
                            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                            oyaOvpOs(activity);
                        } else if (znYtB8l2.zDWsfFRp() != null) {
                            bundle18.putBoolean("success", true);
                            bundle18.putString("otp", znYtB8l2.zDWsfFRp());
                            bundle18.putString("otp_message", znYtB8l2.osx7Pl0E());
                            bundle18.putString("sms_sender_id", znYtB8l2.dUI84());
                            String strIvfTYNl = znYtB8l2.ivfTYNl();
                            if (strIvfTYNl != null) {
                                bundle18.putString("otp_read_type", strIvfTYNl);
                                Unit unit28 = Unit.INSTANCE;
                            }
                            _h5BridgeRequest.zDWsfFRp(bundle18);
                            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                            oyaOvpOs(activity);
                        } else {
                            n84TFkA9(activity, z19, true, _h5BridgeRequest);
                            ?? r12 = _h5BridgeRequest;
                            if (q1ORKN) {
                                rJCQt16 = true;
                                long j10 = qLLw0g;
                                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                                eImdmIyv(j10, activity, uTIfLNK0, yxejkub, q1ORKN, true, jg4Z0Io9);
                                r12 = jg4Z0Io9;
                            }
                            r12.zDWsfFRp(bundle18);
                        }
                        Unit unit29 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 808711392:
                    if (strEszJ2B0a.equals("paytmOauthUnregisterSmsAutoRetriever")) {
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.app.Activity");
                        oyaOvpOs(activity);
                        _h5BridgeRequest.zDWsfFRp(new Bundle());
                        Unit unit30 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 1416774472:
                    if (strEszJ2B0a.equals("paytmOauthSaveAllTokens")) {
                        if (bundle != null && bundle.containsKey("token_data")) {
                            String string35 = bundle.getString("token_data");
                            p475pg.ZKBAd zKBAd = (p475pg.ZKBAd) new Gson().fromJson(string35 != null ? string35 : "", p475pg.ZKBAd.class);
                            Intrinsics.checkNotNull(zKBAd, "null cannot be cast to non-null type net.one97.paytm.oauth.models.TokenV3ResModel");
                            String strQ1ORKN = UjGBKKw.q1ORKN(zKBAd);
                            if (strQ1ORKN.length() > 0) {
                                OauthModule.uTIfLNK0().saveSSOToken(strQ1ORKN);
                                EncryptedTokenWorker.INSTANCE.eszJ2B0a();
                                _h5BridgeRequest.zDWsfFRp(new Bundle());
                            } else {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, "Received api response from H5 has empty sso token", 1005);
                            }
                        }
                        Unit unit31 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 1517789565:
                    if (strEszJ2B0a.equals("paytmOauthTraceHelper")) {
                        if (bundle != null) {
                            net.one97.paytm.oauth.utils.XR9Xco xR9Xco2 = net.one97.paytm.oauth.utils.XR9Xco.eszJ2B0a;
                            if (Build.VERSION.SDK_INT >= 33) {
                                serializable2 = bundle.getSerializable("paytm_trace_helper_bridge_params", PaytmTraceHelperBridgeParams.class);
                            } else {
                                Object serializable6 = bundle.getSerializable("paytm_trace_helper_bridge_params");
                                if (!(serializable6 instanceof PaytmTraceHelperBridgeParams)) {
                                    serializable6 = null;
                                }
                                serializable2 = (PaytmTraceHelperBridgeParams) serializable6;
                            }
                            PaytmTraceHelperBridgeParams paytmTraceHelperBridgeParams = (PaytmTraceHelperBridgeParams) serializable2;
                            String traceHelperMethodName = paytmTraceHelperBridgeParams != null ? paytmTraceHelperBridgeParams.getTraceHelperMethodName() : null;
                            if (traceHelperMethodName == null || traceHelperMethodName.length() == 0) {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, "Trace helper method name data not received", 1007);
                            } else {
                                Intrinsics.checkNotNull(paytmTraceHelperBridgeParams);
                                AliKj1I.qLLw0g(paytmTraceHelperBridgeParams);
                                _h5BridgeRequest.zDWsfFRp(new Bundle());
                            }
                        } else {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Trace helper data missing", 1007);
                        }
                        Unit unit32 = Unit.INSTANCE;
                    } else {
                        str = "";
                    }
                    break;
                case 2032621515:
                    if (!strEszJ2B0a.equals("paytmOauthVerifyLast6OutboxSms")) {
                        str = "";
                    } else if (bundle == null) {
                        AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                    } else if (bundle.containsKey("last_sms_sent_timestamp") && bundle.containsKey("vmn_numbers") && bundle.containsKey("sms_text")) {
                        long j11 = bundle.getLong("last_sms_sent_timestamp", 0L);
                        String string36 = bundle.getString("vmn_numbers", "");
                        Intrinsics.checkNotNullExpressionValue(string36, "getString(...)");
                        List listSplit$default2 = StringsKt.split$default((CharSequence) string36, new String[]{","}, false, 0, 6, (Object) null);
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj2 : listSplit$default2) {
                            if (!StringsKt.isBlank((String) obj2)) {
                                arrayList7.add(obj2);
                            }
                        }
                        String string37 = bundle.getString("sms_text", "");
                        if (j11 <= 0) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Invalid data values", 1007);
                        } else if (arrayList7.isEmpty()) {
                            AliKj1I.eImdmIyv(_h5BridgeRequest, "Invalid data values", 1007);
                        } else {
                            Intrinsics.checkNotNull(string37);
                            if (string37.length() == 0) {
                                AliKj1I.eImdmIyv(_h5BridgeRequest, "Invalid data values", 1007);
                            } else {
                                SmsOtpUtils.eszJ2B0a.z3luKc(j11, arrayList7, string37, new Function2() { // from class: net.one97.paytm.oauth.h5.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj3, Object obj4) {
                                        return SFMiYa.z3luKc(_h5BridgeRequest, ((Boolean) obj3).booleanValue(), (String) obj4);
                                    }
                                });
                                Unit unit33 = Unit.INSTANCE;
                            }
                        }
                    } else {
                        AliKj1I.eImdmIyv(_h5BridgeRequest, "Input data is invalid or null or parameters missing", 1002);
                    }
                    break;
                default:
                    str = "";
                    break;
            }
            return;
        }
        str = "";
        str2 = null;
        Bundle bundle19 = new Bundle();
        weakReference = zDWsfFRp;
        r10 = weakReference;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityReference");
            r10 = str2;
        }
        activity2 = (Activity) r10.get();
        if (activity2 != null) {
            string = activity2.getString(p261ig.NUIvmoc.error_action_not_supported);
        } else {
            string = str2;
        }
        if (string == null) {
            str3 = str;
        } else {
            str3 = string;
        }
        bundle19.putString("reason", str3);
        _h5BridgeRequest.eLbhX59K(bundle19);
        Unit unit34 = Unit.INSTANCE;
    }

    public final void jdF33N(String str, Activity activity, String str2, String str3, boolean z10, Jg4Z0Io9 jg4Z0Io9, long j10) {
        SmsOtpUtils.MY3jR mY3jR = (SmsOtpUtils.MY3jR) ivfTYNl.poll();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(rtsRj.plus(new LNd998w(QChIE25g.mK94T, jg4Z0Io9))), null, null, new N1vNRFSd(mY3jR, z10, str, str2, str3, j10, activity, null), 3, null);
    }

    public final void myMyVU(NetworkCustomError networkCustomError) {
        WeakReference weakReference = zDWsfFRp;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityReference");
            weakReference = null;
        }
        Activity activity = (Activity) weakReference.get();
        if (activity == null) {
            return;
        }
        O0DWnU.uYRSwDm(O0DWnU.eszJ2B0a, p497q7.Lx1jI.iQPti(activity), null, 2, null);
        OauthModule.uTIfLNK0().h5SignoutAndLogin(activity, new Bundle());
        if (networkCustomError != null) {
            NetworkCustomError.ErrorType errorType = networkCustomError.getErrorType();
            String strName = errorType != null ? errorType.name() : null;
            if (strName == null) {
                strName = "";
            }
            net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN("DELETE_ALL_TOKEN_SSO_API_ERROR", strName);
        }
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.rtsRj(null, null, null, null, null, 31, null);
    }

    public final void n84TFkA9(Activity activity, boolean z10, boolean z11, Jg4Z0Io9 h5BridgeRequest) {
        Intrinsics.checkNotNullParameter(h5BridgeRequest, "h5BridgeRequest");
        if (activity == null || osx7Pl0E != null) {
            return;
        }
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.dUI84(null, net.one97.paytm.oauth.utils.helper.N1vNRFSd.C1716N1vNRFSd.jNLC3lHE, 1, null);
        dUI84 = false;
        SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
        osx7Pl0E = SmsOtpUtils.rJCQt16(smsOtpUtils, activity, new MY3jR(activity, z11, h5BridgeRequest), z10, null, z11, 8, null);
        SmsOtpUtils.mK94T(smsOtpUtils, activity, null, 2, null);
    }

    public final void nyeBEo(String str, String str2, String str3, String str4, String str5) {
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a(str, str2, str3, str4, str5, 200, CJRCommonNetworkCall.VerticalId.AUTH + "_" + CJRCommonNetworkCall.VerticalId.f809H5));
    }

    public final void oyaOvpOs(Activity activity) {
        SmsOtpUtils.gA0EO(SmsOtpUtils.eszJ2B0a, activity, osx7Pl0E, null, 4, null);
        osx7Pl0E = null;
        IDClkQ0 iDClkQ0 = uYRSwDm;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        ZnYtB8l znYtB8l = ZnYtB8l.eszJ2B0a;
        znYtB8l.zPJpxWz(null);
        znYtB8l.qLLw0g(null);
        znYtB8l.q1ORKN(null);
        znYtB8l.uTIfLNK0(null);
        znYtB8l.uYRSwDm(null);
        znYtB8l.yxejkub(0L);
        oZ7qYn = false;
        dUI84 = false;
        zPJpxWz = false;
        rJCQt16 = false;
        qLLw0g = 0L;
        znYtB8l.oZ7qYn(null);
        ivfTYNl.clear();
    }

    public final long sMxPLer() {
        return mTWLV;
    }

    public static final Unit ceTXybVl(Context context, Jg4Z0Io9 jg4Z0Io9, boolean z10, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_mobile_data_on", z11);
        bundle.putBoolean("mobile_data_enabled_for_sub_id", z10);
        int iEszJ2B0a = NUIvmoc.eszJ2B0a.eszJ2B0a(context);
        bundle.putInt("default_data_subscription_id", iEszJ2B0a);
        boolean z12 = iEszJ2B0a != -1;
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        O5Z56VT6.osx7Pl0E(o5z56vt6, "deb_connectivity_mobile_data_check", pJAFbdR.UMSdJpXjRlaL, CollectionsKt.listOf((Object[]) new String[]{"is_mobile_data_on=" + z11, "mobile_data_enabled_for_sub_id=" + z10, "has_default_data_sub_id=" + z12, o5z56vt6.eszJ2B0a()}), z10 ? "success" : "failure", null, 16, null);
        if (z10) {
            jg4Z0Io9.zDWsfFRp(bundle);
        } else {
            jg4Z0Io9.eLbhX59K(bundle);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class XbU7b implements net.one97.paytm.oauth.utils.VX4rr {
        public final /* synthetic */ Jg4Z0Io9 njNibPNp;
        public final /* synthetic */ Bundle vo5p9AUA;

        public XbU7b(Jg4Z0Io9 jg4Z0Io9, Bundle bundle) {
            this.njNibPNp = jg4Z0Io9;
            this.vo5p9AUA = bundle;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            SFMiYa.eszJ2B0a.myMyVU(networkCustomError);
            this.njNibPNp.zDWsfFRp(this.vo5p9AUA);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            SFMiYa.sgXstV(SFMiYa.eszJ2B0a, null, 1, null);
            this.njNibPNp.zDWsfFRp(this.vo5p9AUA);
        }

        @Override // net.one97.paytm.oauth.utils.VX4rr
        public void ouycaSm() {
        }
    }
}
