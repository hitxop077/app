package net.one97.paytm.smssdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.notification.fcm.PaytmNotificationService;
import com.paytm.notification.models.PushMessage;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.ups.listener.ConsentFetchListener;
import net.one97.paytm.ups.listener.UpdateMultiConsentListener;
import net.one97.paytm.ups.listener.UpdateSingleConsentListener;
import net.one97.paytm.ups.network.model.consent.ConsentStatus;
import net.one97.paytm.ups.network.model.consent.ConsentUpdateResponse;
import net.one97.paytm.ups.network.model.consent.MultiPutConsentResponse;
import net.one97.paytm.ups.network.model.consent.StatusInfo;
import net.one97.paytm.ups.repository.UpsConsentRepository;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.PNhZ1c;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.constant.SFCacheOperation;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p086cn.TaskSummaryEventModel;
import p452on.FraudSmsNotification;
import p452on.FraudSmsWidget;
import p482pn.SmsNotificationData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 l2\u00020\u0001:\u0001lB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010%\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010\u001d2\b\u0010#\u001a\u0004\u0018\u00010\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u0011\u0010'\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001dH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b1\u0010/J\u001f\u00103\u001a\u0002022\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010-\u001a\u000202H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001dH\u0016¢\u0006\u0004\b5\u0010(J\u0017\u0010%\u001a\u00020\b2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b%\u00108J\u001f\u0010:\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u001dH\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u0010AJ\u000f\u0010C\u001a\u000202H\u0016¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\bE\u0010(J\u0017\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010H\u001a\u00020\b2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bH\u0010LJ\u001f\u0010N\u001a\u00020M2\u0006\u0010)\u001a\u00020\u001d2\u0006\u00100\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u001f\u0010P\u001a\u00020M2\u0006\u0010)\u001a\u00020\u001d2\u0006\u00100\u001a\u00020MH\u0016¢\u0006\u0004\bP\u0010OJ\u001f\u0010Q\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020MH\u0016¢\u0006\u0004\bQ\u0010RJ!\u0010T\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u001dH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\bH\u0016¢\u0006\u0004\bX\u0010\u0003JA\u0010`\u001a\u00020\b2\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00040Y2\u0006\u0010[\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\\2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0^H\u0016¢\u0006\u0004\b`\u0010aJ=\u0010`\u001a\u00020\b2\u0006\u0010b\u001a\u00020\u001d2\u0006\u0010c\u001a\u00020\u00042\u0006\u0010[\u001a\u00020\u00042\u0006\u0010]\u001a\u00020d2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0^H\u0016¢\u0006\u0004\b`\u0010eJ\u001e\u0010i\u001a\u00020h2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u001d0fH\u0096@¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\u001dH\u0016¢\u0006\u0004\bk\u0010(¨\u0006m"}, d2 = {"Lnet/one97/paytm/smssdk/SmsSdkProviderImpl;", "Lbn/MY3jR;", "<init>", "()V", "", "isSuccess", "Lon/RFQ3AA8;", "fraudSmsWidget", "", "pushFraudHwEvent", "(ZLon/RFQ3AA8;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Landroid/content/ContextWrapper;", "getBaseContext", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "Lbn/N1vNRFSd;", "provideSmsSdkConfig", "()Lbn/N1vNRFSd;", "Lpn/JmXmcSi;", "smsSdkModel", "pushEvent", "(Lpn/JmXmcSi;)V", "Lcn/XbU7b;", "taskSummaryModel", "pushTaskSummaryEvent", "(Lcn/XbU7b;)V", "", "category", "action", "Ljava/util/ArrayList;", "labels", "value", "screenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "sendPulseEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSSOToken", "()Ljava/lang/String;", "key", "defVal", "getStringFromGTM", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "defValue", "getBooleanFromLaunchPref", "", "getIntFromGTM", "(Ljava/lang/String;I)I", "getUserId", "Lsn/MY3jR;", GAUtil.EVENT, "(Lsn/MY3jR;)V", "url", "handleDeeplink", "(Landroid/content/Context;Ljava/lang/String;)V", "Lbn/LNd998w;", "tokenListener", "handleSessionExpired", "(Lbn/LNd998w;)V", "isMLDynamicModuleAvailable", "()Z", "isMLParserEnabled", "getSubscriberId", "()I", "getPhoneNo", "Lpn/U080F;", "notificationData", "showNotification", "(Lpn/U080F;)V", "Lon/AAnYcst;", "fraudSmsNotification", "(Lon/AAnYcst;)V", "", "getLongFromGTM", "(Ljava/lang/String;J)J", "getLongFromLaunchPref", "putLongFromLaunchPref", "(Ljava/lang/String;J)V", "number", "getContactName", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "upsertFraudReminderWidget", "(Lon/RFQ3AA8;)V", "deleteFraudReminderWidget", "", "consentMap", "immediateSync", "Lnet/one97/paytm/smssdk/consent/N1vNRFSd;", "listener", "Lkotlin/Function0;", "onConsentUpdate", "updateConsentInUps", "(Ljava/util/Map;ZLnet/one97/paytm/smssdk/consent/N1vNRFSd;Lkotlin/jvm/functions/Function0;)V", "consentKey", "isConsentOn", "Lnet/one97/paytm/smssdk/consent/LNd998w;", "(Ljava/lang/String;ZZLnet/one97/paytm/smssdk/consent/LNd998w;Lkotlin/jvm/functions/Function0;)V", "", "consentKeys", "Lhn/MY3jR;", "getConsentFromUps", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMerchantId", "Companion", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmsSdkProviderImpl implements p056bn.MY3jR {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "SmsSdkProviderImpl";
    private static final Lazy<Gson> gson$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SmsSdkProviderImpl.gson_delegate$lambda$46();
        }
    });
    private static SmsSdkProviderImpl instance;
    private static BroadcastReceiver loginReceiver;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst implements ConsentFetchListener {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        public AAnYcst(kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // net.one97.paytm.ups.listener.ConsentFetchListener
        public void onConsentFetchFailure(int i10) {
            String unused = SmsSdkProviderImpl.TAG;
            kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(new p238hn.MY3jR(i10, null, 2, null)));
        }

        @Override // net.one97.paytm.ups.listener.ConsentFetchListener
        public void onConsentFetchSuccess(ConsentStatus consentStatus) {
            Intrinsics.checkNotNullParameter(consentStatus, "consentStatus");
            String unused = SmsSdkProviderImpl.TAG;
            Objects.toString(consentStatus);
            Gson gson = new Gson();
            p482pn.ConsentStatus consentStatus2 = (p482pn.ConsentStatus) gson.fromJson(gson.toJson(consentStatus), p482pn.ConsentStatus.class);
            kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(new p238hn.MY3jR(200, consentStatus2)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gson aXYSYCVY() {
            return (Gson) SmsSdkProviderImpl.gson$delegate.getValue();
        }

        public final void eLbhX59K() {
            if (SmsSdkProviderImpl.instance == null) {
                SmsSdkProviderImpl.instance = new SmsSdkProviderImpl();
                String unused = SmsSdkProviderImpl.TAG;
            }
            zDWsfFRp(CJRJarvisApplication.INSTANCE.aXYSYCVY());
            JQAVH jqavh = JQAVH.eszJ2B0a;
            SmsSdkProviderImpl smsSdkProviderImpl = SmsSdkProviderImpl.instance;
            Intrinsics.checkNotNull(smsSdkProviderImpl);
            jqavh.jdF33N(smsSdkProviderImpl);
        }

        public final void zDWsfFRp(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (SmsSdkProviderImpl.loginReceiver == null) {
                BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.smssdk.SmsSdkProviderImpl$Companion$registerBroadcast$1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        String unused = SmsSdkProviderImpl.TAG;
                        boolean zYwA25jds = p497q7.Lx1jI.ywA25jds(context2);
                        String unused2 = SmsSdkProviderImpl.TAG;
                        String.valueOf(zYwA25jds);
                        if (zYwA25jds) {
                            JQAVH jqavh = JQAVH.eszJ2B0a;
                            SmsSdkProviderImpl smsSdkProviderImpl = SmsSdkProviderImpl.instance;
                            Intrinsics.checkNotNull(smsSdkProviderImpl);
                            jqavh.jdF33N(smsSdkProviderImpl);
                        }
                    }
                };
                aedbszp.MY3jR.aXYSYCVY(context).eLbhX59K(broadcastReceiver, new IntentFilter("action_update_login_status"));
                SmsSdkProviderImpl.loginReceiver = broadcastReceiver;
                String unused = SmsSdkProviderImpl.TAG;
            }
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ FraudSmsWidget $fraudSmsWidget;
        final /* synthetic */ SFCacheItem $sfCacheItem;
        int label;
        final /* synthetic */ SmsSdkProviderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(SFCacheItem sFCacheItem, SmsSdkProviderImpl smsSdkProviderImpl, FraudSmsWidget fraudSmsWidget, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$sfCacheItem = sFCacheItem;
            this.this$0 = smsSdkProviderImpl;
            this.$fraudSmsWidget = fraudSmsWidget;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$sfCacheItem, this.this$0, this.$fraudSmsWidget, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                SFCacheOperation sFCacheOperation = SFCacheOperation.UPDATE;
                SFCacheItem sFCacheItem = this.$sfCacheItem;
                this.label = 1;
                obj = companion.update(sFCacheOperation, sFCacheItem, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.this$0.sendPulseEvent("paytm-protect", "sms-fraud-reco-widget-inserted", null, null, null, CJRCommonNetworkCall.VerticalId.SMS.toString());
            } else {
                this.this$0.pushFraudHwEvent(false, this.$fraudSmsWidget);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class LNd998w implements PaytmNotificationService.AAnYcst {
        @Override // com.paytm.notification.fcm.PaytmNotificationService.AAnYcst
        public boolean eszJ2B0a(PushMessage pushMessage, int i10) {
            Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ SFCacheItem $sfCacheItem;
        int label;
        final /* synthetic */ SmsSdkProviderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(SFCacheItem sFCacheItem, SmsSdkProviderImpl smsSdkProviderImpl, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$sfCacheItem = sFCacheItem;
            this.this$0 = smsSdkProviderImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$sfCacheItem, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SFCacheUtils.Companion companion = SFCacheUtils.INSTANCE;
                SFCacheOperation sFCacheOperation = SFCacheOperation.DELETE;
                SFCacheItem sFCacheItem = this.$sfCacheItem;
                this.label = 1;
                obj = companion.update(sFCacheOperation, sFCacheItem, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                this.this$0.sendPulseEvent("paytm-protect", "sms-fraud-reco-widget-deleted", null, null, null, CJRCommonNetworkCall.VerticalId.SMS.toString());
            } else {
                SmsSdkProviderImpl.pushFraudHwEvent$default(this.this$0, false, null, 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class N1vNRFSd implements PaytmNotificationService.AAnYcst {
        @Override // com.paytm.notification.fcm.PaytmNotificationService.AAnYcst
        public boolean eszJ2B0a(PushMessage pushMessage, int i10) {
            Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RFQ3AA8 implements p497q7.XbU7b {
        public final /* synthetic */ p056bn.LNd998w eszJ2B0a;

        public RFQ3AA8(p056bn.LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w;
        }

        @Override // p497q7.XbU7b
        public void onFailure(p497q7.N1vNRFSd data) {
            Intrinsics.checkNotNullParameter(data, "data");
            String unused = SmsSdkProviderImpl.TAG;
            this.eszJ2B0a.eszJ2B0a();
        }

        @Override // p497q7.XbU7b
        public void onSuccess(boolean z10) {
            String unused = SmsSdkProviderImpl.TAG;
            this.eszJ2B0a.onSuccess();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class W7Cnq5 implements UpdateSingleConsentListener {
        public final /* synthetic */ Function0 aXYSYCVY;
        public final /* synthetic */ net.one97.paytm.smssdk.consent.LNd998w eszJ2B0a;

        public W7Cnq5(net.one97.paytm.smssdk.consent.LNd998w lNd998w, Function0 function0) {
            this.eszJ2B0a = lNd998w;
            this.aXYSYCVY = function0;
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void onConsentUpdateFailure(boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
            String unused = SmsSdkProviderImpl.TAG;
            Objects.toString(networkResponse);
            Objects.toString(networkCustomError);
            this.eszJ2B0a.aXYSYCVY(false, num != null ? num.intValue() : 0, null, null, null);
        }

        @Override // net.one97.paytm.ups.listener.UpdateSingleConsentListener
        public void onConsentUpdateSuccess(boolean z10, ConsentUpdateResponse consentUpdateResponse) {
            StatusInfo statusInfo;
            StatusInfo statusInfo2;
            StatusInfo statusInfo3;
            NetworkResponse networkResponse;
            String unused = SmsSdkProviderImpl.TAG;
            Objects.toString(consentUpdateResponse);
            net.one97.paytm.smssdk.consent.LNd998w lNd998w = this.eszJ2B0a;
            int i10 = (consentUpdateResponse == null || (networkResponse = consentUpdateResponse.getNetworkResponse()) == null) ? 200 : networkResponse.statusCode;
            String statusMessage = null;
            String status = (consentUpdateResponse == null || (statusInfo3 = consentUpdateResponse.getStatusInfo()) == null) ? null : statusInfo3.getStatus();
            String statusCode = (consentUpdateResponse == null || (statusInfo2 = consentUpdateResponse.getStatusInfo()) == null) ? null : statusInfo2.getStatusCode();
            if (consentUpdateResponse != null && (statusInfo = consentUpdateResponse.getStatusInfo()) != null) {
                statusMessage = statusInfo.getStatusMessage();
            }
            lNd998w.aXYSYCVY(true, i10, status, statusCode, statusMessage);
            this.aXYSYCVY.invoke();
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void syncNotRequired() {
            UpdateSingleConsentListener.DefaultImpls.syncNotRequired(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class XbU7b implements UpdateMultiConsentListener {
        public final /* synthetic */ Map aXYSYCVY;
        public final /* synthetic */ Function0 eLbhX59K;
        public final /* synthetic */ net.one97.paytm.smssdk.consent.N1vNRFSd eszJ2B0a;

        public XbU7b(net.one97.paytm.smssdk.consent.N1vNRFSd n1vNRFSd, Map map, Function0 function0) {
            this.eszJ2B0a = n1vNRFSd;
            this.aXYSYCVY = map;
            this.eLbhX59K = function0;
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void onConsentUpdateFailure(boolean z10, NetworkResponse networkResponse, NetworkCustomError networkCustomError, Integer num) {
            String unused = SmsSdkProviderImpl.TAG;
            Objects.toString(networkResponse);
            Objects.toString(networkCustomError);
            this.eszJ2B0a.aXYSYCVY(false, num != null ? num.intValue() : 0, null, null, null);
        }

        @Override // net.one97.paytm.ups.listener.UpdateMultiConsentListener
        public void onConsentUpdateSuccess(boolean z10, MultiPutConsentResponse multiPutConsentResponse) {
            StatusInfo statusInfo;
            StatusInfo statusInfo2;
            StatusInfo statusInfo3;
            NetworkResponse networkResponse;
            String unused = SmsSdkProviderImpl.TAG;
            Objects.toString(multiPutConsentResponse);
            net.one97.paytm.smssdk.consent.N1vNRFSd n1vNRFSd = this.eszJ2B0a;
            Map map = this.aXYSYCVY;
            int i10 = (multiPutConsentResponse == null || (networkResponse = multiPutConsentResponse.getNetworkResponse()) == null) ? 200 : networkResponse.statusCode;
            String statusMessage = null;
            String status = (multiPutConsentResponse == null || (statusInfo3 = multiPutConsentResponse.getStatusInfo()) == null) ? null : statusInfo3.getStatus();
            String statusCode = (multiPutConsentResponse == null || (statusInfo2 = multiPutConsentResponse.getStatusInfo()) == null) ? null : statusInfo2.getStatusCode();
            if (multiPutConsentResponse != null && (statusInfo = multiPutConsentResponse.getStatusInfo()) != null) {
                statusMessage = statusInfo.getStatusMessage();
            }
            n1vNRFSd.eLbhX59K(true, map, i10, status, statusCode, statusMessage);
            this.eLbhX59K.invoke();
        }

        @Override // net.one97.paytm.ups.listener.ConsentListener
        public void syncNotRequired() {
            UpdateMultiConsentListener.DefaultImpls.syncNotRequired(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson gson_delegate$lambda$46() {
        return new Gson();
    }

    @JvmStatic
    public static final void initSmsSdk() {
        INSTANCE.eLbhX59K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pushEvent$lambda$9(p482pn.JmXmcSi jmXmcSi) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.pIeOLUO0(String.valueOf(jmXmcSi.getLastSyncTime()));
        n1vNRFSd.cNOKsX(String.valueOf(jmXmcSi.getFromLaunch()));
        n1vNRFSd.aB0u11(jmXmcSi.getSmsCount());
        n1vNRFSd.sgCXktTD(jmXmcSi.getConflictSmsSize());
        n1vNRFSd.tV9jQB5(jmXmcSi.getFlowName());
        n1vNRFSd.vBYu1("SMS");
        Integer smsBatchLimit = jmXmcSi.getSmsBatchLimit();
        if (smsBatchLimit != null) {
            n1vNRFSd.wzitIAJ8(smsBatchLimit.intValue());
        }
        Integer payloadSize = jmXmcSi.getPayloadSize();
        if (payloadSize != null) {
            n1vNRFSd.yRR2N(payloadSize.intValue());
        }
        Integer apiStatusCode = jmXmcSi.getApiStatusCode();
        if (apiStatusCode != null) {
            n1vNRFSd.iqeJCB(apiStatusCode.intValue());
        }
        String apiErrorMessage = jmXmcSi.getApiErrorMessage();
        if (apiErrorMessage != null) {
            n1vNRFSd.pfHToxF(apiErrorMessage);
        }
        Long diffFromOldestSms = jmXmcSi.getDiffFromOldestSms();
        if (diffFromOldestSms != null) {
            n1vNRFSd.ixFdeR(diffFromOldestSms.longValue());
        }
        Long diffFromNewestSms = jmXmcSi.getDiffFromNewestSms();
        if (diffFromNewestSms != null) {
            n1vNRFSd.nCkWf(diffFromNewestSms.longValue());
        }
        Long timeSinceLastWmWakeup = jmXmcSi.getTimeSinceLastWmWakeup();
        if (timeSinceLastWmWakeup != null) {
            n1vNRFSd.g6RGH0(timeSinceLastWmWakeup.longValue());
        }
        Long uploadFrequency = jmXmcSi.getUploadFrequency();
        if (uploadFrequency != null) {
            n1vNRFSd.yeAakhkZ(uploadFrequency.longValue());
        }
        String customMessage2 = jmXmcSi.getCustomMessage2();
        if (customMessage2 != null) {
            n1vNRFSd.u4hrVG5i(customMessage2);
        }
        jmXmcSi.getLastSyncTime();
        jmXmcSi.getFromLaunch();
        jmXmcSi.getSmsCount();
        jmXmcSi.getConflictSmsSize();
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushFraudHwEvent(final boolean isSuccess, final FraudSmsWidget fraudSmsWidget) {
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.smssdk.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                SmsSdkProviderImpl.pushFraudHwEvent$lambda$44(isSuccess, fraudSmsWidget);
            }
        });
    }

    public static /* synthetic */ void pushFraudHwEvent$default(SmsSdkProviderImpl smsSdkProviderImpl, boolean z10, FraudSmsWidget fraudSmsWidget, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            fraudSmsWidget = null;
        }
        smsSdkProviderImpl.pushFraudHwEvent(z10, fraudSmsWidget);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pushFraudHwEvent$lambda$44(boolean z10, FraudSmsWidget fraudSmsWidget) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.aB0u11(z10 ? 1 : 0);
        if (fraudSmsWidget != null) {
            n1vNRFSd.tV9jQB5("upsertFraudReminderWidget");
            n1vNRFSd.pIeOLUO0(fraudSmsWidget.getCtaDeeplinkUrl());
            n1vNRFSd.cNOKsX(fraudSmsWidget.getTitle());
            n1vNRFSd.u4hrVG5i(fraudSmsWidget.getDescription());
        } else {
            n1vNRFSd.tV9jQB5("deleteFraudReminderWidget");
        }
        INSTANCE.aXYSYCVY().toJson(n1vNRFSd);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pushTaskSummaryEvent$lambda$25(TaskSummaryEventModel taskSummaryEventModel) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5(taskSummaryEventModel.getFlowName());
        n1vNRFSd.vBYu1("SMS");
        n1vNRFSd.pIeOLUO0(taskSummaryEventModel.getCustomMessage());
        n1vNRFSd.cNOKsX(taskSummaryEventModel.getInvocationSource());
        n1vNRFSd.u4hrVG5i(taskSummaryEventModel.getRegexVersion());
        Integer totalSmsCount = taskSummaryEventModel.getTotalSmsCount();
        if (totalSmsCount != null) {
            n1vNRFSd.sgCXktTD(totalSmsCount.intValue());
        }
        n1vNRFSd.e0iijGfH(taskSummaryEventModel.getDbScanTime());
        n1vNRFSd.pv6OM = taskSummaryEventModel.getDbReadTime();
        Long avgTaskFilterProcessTime = taskSummaryEventModel.getAvgTaskFilterProcessTime();
        if (avgTaskFilterProcessTime != null) {
            n1vNRFSd.ixFdeR(avgTaskFilterProcessTime.longValue());
        }
        Long onResultProcessTime = taskSummaryEventModel.getOnResultProcessTime();
        if (onResultProcessTime != null) {
            n1vNRFSd.yeAakhkZ(onResultProcessTime.longValue());
        }
        Long avgBodyNegProcessTime = taskSummaryEventModel.getAvgBodyNegProcessTime();
        if (avgBodyNegProcessTime != null) {
            n1vNRFSd.nCkWf(avgBodyNegProcessTime.longValue());
        }
        Long avgBodyPosProcessTime = taskSummaryEventModel.getAvgBodyPosProcessTime();
        if (avgBodyPosProcessTime != null) {
            n1vNRFSd.g6RGH0(avgBodyPosProcessTime.longValue());
        }
        Long avgSenderPosProcessTime = taskSummaryEventModel.getAvgSenderPosProcessTime();
        if (avgSenderPosProcessTime != null) {
            n1vNRFSd.pjLCAo(avgSenderPosProcessTime.longValue());
        }
        Long avgSenderNegProcessTime = taskSummaryEventModel.getAvgSenderNegProcessTime();
        if (avgSenderNegProcessTime != null) {
            n1vNRFSd.wzitIAJ8(avgSenderNegProcessTime.longValue());
        }
        Long lastSyncTime = taskSummaryEventModel.getLastSyncTime();
        if (lastSyncTime != null) {
            n1vNRFSd.nZaGFW(lastSyncTime.longValue());
        }
        Long timeSinceLastWmWakeup = taskSummaryEventModel.getTimeSinceLastWmWakeup();
        if (timeSinceLastWmWakeup != null) {
            n1vNRFSd.tF6en9aP(timeSinceLastWmWakeup.longValue());
        }
        Integer smsBatchLimit = taskSummaryEventModel.getSmsBatchLimit();
        if (smsBatchLimit != null) {
            n1vNRFSd.yRR2N(smsBatchLimit.intValue());
        }
        Long uploadFrequency = taskSummaryEventModel.getUploadFrequency();
        if (uploadFrequency != null) {
            n1vNRFSd.iqeJCB((int) uploadFrequency.longValue());
        }
        n1vNRFSd.aB0u11(taskSummaryEventModel.getSmsCount());
        Integer uploadSmsDbSize = taskSummaryEventModel.getUploadSmsDbSize();
        if (uploadSmsDbSize != null) {
            n1vNRFSd.oZuW0 = uploadSmsDbSize.intValue();
        }
        Integer taskFilterRejectCount = taskSummaryEventModel.getTaskFilterRejectCount();
        if (taskFilterRejectCount != null) {
            n1vNRFSd.xtDvlagA(taskFilterRejectCount.intValue());
        }
        Long lastDeletedSmsTime = taskSummaryEventModel.getLastDeletedSmsTime();
        if (lastDeletedSmsTime != null) {
            n1vNRFSd.pv6OM(lastDeletedSmsTime.longValue());
        }
        taskSummaryEventModel.getFlowName();
        taskSummaryEventModel.getInvocationSource();
        taskSummaryEventModel.getRegexVersion();
        taskSummaryEventModel.getTotalSmsCount();
        taskSummaryEventModel.getDbScanTime();
        taskSummaryEventModel.getDbReadTime();
        taskSummaryEventModel.getAvgTaskFilterProcessTime();
        taskSummaryEventModel.getOnResultProcessTime();
        taskSummaryEventModel.getAvgBodyNegProcessTime();
        taskSummaryEventModel.getAvgBodyPosProcessTime();
        taskSummaryEventModel.getAvgSenderPosProcessTime();
        taskSummaryEventModel.getAvgSenderNegProcessTime();
        taskSummaryEventModel.getLastSyncTime();
        taskSummaryEventModel.getTimeSinceLastWmWakeup();
        taskSummaryEventModel.getSmsBatchLimit();
        taskSummaryEventModel.getUploadFrequency();
        taskSummaryEventModel.getSmsCount();
        taskSummaryEventModel.getUploadSmsDbSize();
        taskSummaryEventModel.getTaskFilterRejectCount();
        taskSummaryEventModel.getLastDeletedSmsTime();
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // p056bn.MY3jR
    public void deleteFraudReminderWidget() {
        Item item = new Item();
        item.setUniqueId("64352879");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new MY3jR(new SFCacheItem(item, UpiGTMLoader.pv6OM().vBYu1(), 1), this, null), 3, null);
    }

    @Override // p056bn.MY3jR
    public ContextWrapper getBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // p056bn.MY3jR
    public boolean getBooleanFromGTM(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, defaultValue);
    }

    @Override // p056bn.MY3jR
    public boolean getBooleanFromLaunchPref(String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C6.AAnYcst.q1ORKN(CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY()), key, defValue, false, 4, null);
    }

    @Override // p056bn.MY3jR
    public Object getConsentFromUps(List<String> list, Continuation<? super p238hn.MY3jR> continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        UpsConsentRepository.INSTANCE.getConsent(list, new AAnYcst(vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    @Override // p056bn.MY3jR
    public String getContactName(Context context, String number) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(number, "number");
        return p395mq.MY3jR.aXYSYCVY(context, number);
    }

    @Override // p056bn.MY3jR
    public Context getContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // p056bn.MY3jR
    public int getIntFromGTM(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().pIeOLUO0(key, defaultValue);
    }

    @Override // p056bn.MY3jR
    public long getLongFromGTM(String key, long defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().r5PETn(key, defValue);
    }

    @Override // p056bn.MY3jR
    public long getLongFromLaunchPref(String key, long defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C6.AAnYcst.oyaOvpOs(CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY()), key, defValue, false, 4, null);
    }

    @Override // p056bn.MY3jR
    public String getMerchantId() {
        return "";
    }

    @Override // p056bn.MY3jR
    public String getPhoneNo() {
        return p497q7.Lx1jI.iQPti(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // p056bn.MY3jR
    public String getSSOToken() {
        return p497q7.LNd998w.d3penA(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // p056bn.MY3jR
    public String getStringFromGTM(String key, String defVal) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defVal, "defVal");
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(key, defVal);
        Intrinsics.checkNotNull(strKHUok5hr);
        return strKHUok5hr;
    }

    @Override // p056bn.MY3jR
    public int getSubscriberId() {
        return OAuthPreferenceHelper.eszJ2B0a.wtGiK9b();
    }

    @Override // p056bn.MY3jR
    public String getUserId() {
        String strMdZSo = p497q7.Lx1jI.mdZSo(CJRJarvisApplication.INSTANCE.aXYSYCVY());
        return strMdZSo == null ? "" : strMdZSo;
    }

    @Override // p056bn.MY3jR
    public void handleDeeplink(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, url, null, null, 8, null);
    }

    @Override // p056bn.MY3jR
    public void handleSessionExpired(p056bn.LNd998w tokenListener) {
        Intrinsics.checkNotNullParameter(tokenListener, "tokenListener");
        OauthModule.rJCQt16(new RFQ3AA8(tokenListener), "SMS");
    }

    @Override // p056bn.MY3jR
    public boolean isMLDynamicModuleAvailable() {
        return p026an.LNd998w.eszJ2B0a.zPJpxWz(getContext());
    }

    @Override // p056bn.MY3jR
    public boolean isMLParserEnabled() {
        return p026an.LNd998w.eszJ2B0a.oZ7qYn();
    }

    @Override // p056bn.MY3jR
    public p056bn.N1vNRFSd provideSmsSdkConfig() {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.KEY_UPS_URL, "https://ups.paytm.com/ups/v1/user-preferences");
        String strKHUok5hr2 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.SMS_UPS_URL_V2_KEY, p497q7.SFMiYa.SMS_UPS_URL_V2);
        String strKHUok5hr3 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.KEY_INGEST_URL, p497q7.SFMiYa.SMS_INGEST_URL);
        String strKHUok5hr4 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.KEY_REGEX, p497q7.SFMiYa.SMS_REGEX);
        int iPIeOLUO0 = GTMLoader.pGHyP().pIeOLUO0(p497q7.SFMiYa.KEY_UPLOAD_FREQUENCY, p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY);
        String strKHUok5hr5 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.KEY_REGEX_BODY, p497q7.SFMiYa.SMS_BODY_REGEX);
        int iPIeOLUO1 = GTMLoader.pGHyP().pIeOLUO0(p497q7.SFMiYa.KEY_SMS_SDK_THROTTLE, p497q7.SFMiYa.SMS_SDK_THROTTLE_LIMIT);
        boolean zMK94T = GTMLoader.pGHyP().mK94T(p497q7.SFMiYa.KEY_IS_SMS_SDK_ON, true);
        String strKHUok5hr6 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.KEY_CONSENT_LIST, p497q7.SFMiYa.SMS_CONSENT_LIST);
        String strKHUok5hr7 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.KEY_CONSENT_LIST_V2, p497q7.SFMiYa.SMS_CONSENT_LIST_V2);
        String strKHUok5hr8 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.KEY_APP_LIST, p497q7.SFMiYa.SMS_APP_LIST);
        String strKHUok5hr9 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.KEY_SMS_BATCH_REGEX_CONFIG, p497q7.SFMiYa.SMS_BATCH_REGEX_CONFIG_DEFAULT);
        int iPIeOLUO2 = GTMLoader.pGHyP().pIeOLUO0(p497q7.SFMiYa.KEY_SMS_SDK_GLOBAL_CONSENT_FREQ, 168);
        int iPIeOLUO3 = GTMLoader.pGHyP().pIeOLUO0(p497q7.SFMiYa.KEY_SMS_UPLOAD_BATCH_SIZE, 50);
        boolean zMK94T2 = GTMLoader.pGHyP().mK94T(p497q7.SFMiYa.SMS_IS_COMBINED_CONSENT_KEY, true);
        String strKHUok5hr10 = GTMLoader.pGHyP().kHUok5hr(p497q7.SFMiYa.SMS_CONSENT_PREF_ARRAY_KEY, p497q7.SFMiYa.SMS_CONSENT_PREF_ARRAY);
        String strKHUok5hr11 = GTMLoader.pGHyP().kHUok5hr("sms_sdk_sender_id_regex", "^(?![+]|91|0)(?![6-9]\\d{9}$).*");
        Companion companion = INSTANCE;
        String[] strArr = (String[]) companion.aXYSYCVY().fromJson(strKHUok5hr6, String[].class);
        String[] strArr2 = (String[]) companion.aXYSYCVY().fromJson(strKHUok5hr7, String[].class);
        String[] strArr3 = (String[]) companion.aXYSYCVY().fromJson(strKHUok5hr8, String[].class);
        Objects.toString(ArraysKt.toList(strArr));
        Objects.toString(ArraysKt.toList(strArr2));
        Objects.toString(ArraysKt.toList(strArr3));
        bn.N1vNRFSd.AAnYcst aAnYcst = new bn.N1vNRFSd.AAnYcst();
        Intrinsics.checkNotNull(strKHUok5hr);
        bn.N1vNRFSd.AAnYcst aAnYcstSVizei = aAnYcst.sVizei(strKHUok5hr);
        Intrinsics.checkNotNull(strKHUok5hr2);
        bn.N1vNRFSd.AAnYcst aAnYcstM7KrVcu = aAnYcstSVizei.m7KrVcu(strKHUok5hr2);
        Intrinsics.checkNotNull(strKHUok5hr3);
        bn.N1vNRFSd.AAnYcst aAnYcstC1pvtY = aAnYcstM7KrVcu.c1pvtY(strKHUok5hr3);
        Intrinsics.checkNotNull(strKHUok5hr4);
        bn.N1vNRFSd.AAnYcst aAnYcstANB31q = aAnYcstC1pvtY.gA0EO(strKHUok5hr4).fIz14cTt(iPIeOLUO0).aNB31q(iPIeOLUO1);
        Intrinsics.checkNotNull(strKHUok5hr5);
        bn.N1vNRFSd.AAnYcst aAnYcstFk0tr = aAnYcstANB31q.z3luKc(strKHUok5hr5).eTQUrp(zMK94T).eLbhX59K(ArraysKt.toList(strArr)).zDWsfFRp(ArraysKt.toList(strArr2)).eszJ2B0a(ArraysKt.toList(strArr3)).fk0tr(p497q7.SFMiYa.SMS_REGEX_ASSET_PATH);
        Intrinsics.checkNotNull(strKHUok5hr9);
        bn.N1vNRFSd.AAnYcst aAnYcstYdGaB1bU = aAnYcstFk0tr.sgXstV(strKHUok5hr9).sMxPLer(iPIeOLUO2).eImdmIyv(zMK94T2).ivfTYNl(U080F.eszJ2B0a.eszJ2B0a(strKHUok5hr10)).ydGaB1bU(iPIeOLUO3);
        Intrinsics.checkNotNull(strKHUok5hr11);
        return aAnYcstYdGaB1bU.egsKh(strKHUok5hr11).rrOpSI(CollectionsKt.listOf("ocl.permission.universal.whatsapp_consent")).wtGiK9b(p480pl.MY3jR.mTWLV()).aXYSYCVY();
    }

    @Override // p056bn.MY3jR
    public void pushEvent(final p482pn.JmXmcSi smsSdkModel) {
        Intrinsics.checkNotNullParameter(smsSdkModel, "smsSdkModel");
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.smssdk.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                SmsSdkProviderImpl.pushEvent$lambda$9(smsSdkModel);
            }
        });
    }

    @Override // p056bn.MY3jR
    public void pushTaskSummaryEvent(final TaskSummaryEventModel taskSummaryModel) {
        Intrinsics.checkNotNullParameter(taskSummaryModel, "taskSummaryModel");
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.smssdk.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                SmsSdkProviderImpl.pushTaskSummaryEvent$lambda$25(taskSummaryModel);
            }
        });
    }

    @Override // p056bn.MY3jR
    public void putLongFromLaunchPref(String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY()).nyeBEo(key, value, false);
    }

    @Override // p056bn.MY3jR
    public void sendPulseEvent(String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId) {
        net.one97.paytm.gtm.LNd998w.iH2Sq1o7(CJRJarvisApplication.INSTANCE.aXYSYCVY(), category, action, labels, value, screenName, verticalId);
    }

    @Override // p056bn.MY3jR
    public void showNotification(SmsNotificationData notificationData) throws JSONException {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        Uri.Builder builderBuildUpon = Uri.parse(notificationData.getDeeplink()).buildUpon();
        builderBuildUpon.appendQueryParameter("source_name", "push-notification");
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", string);
        jSONObject.put("allowDuplicate", true);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("push_id", notificationData.getUniqueId());
        if (CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsAppInForegroundState()) {
            jSONObject2.put("display_importance", PushMessage.INSTANCE.getIMPORTANCE_HIGH());
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", "push");
        jSONObject3.put("title", notificationData.getTitle());
        jSONObject3.put(ScanNPayPaymentsConstants.BODY, notificationData.getDescription());
        jSONObject3.put("large_icon", notificationData.getLargeIcon());
        jSONObject3.put("received", System.currentTimeMillis());
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("content", jSONObject3);
        jSONObject4.put("extra", jSONObject);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("context", jSONObject2);
        jSONObject5.put("notification", jSONObject4);
        Bundle bundle = new Bundle();
        bundle.putString("provider", "paytm");
        bundle.putString("payload", jSONObject5.toString());
        bundle.toString();
        PaytmNotificationService.INSTANCE.eszJ2B0a(getContext(), new RemoteMessage(bundle), new LNd998w());
    }

    @Override // p056bn.MY3jR
    public void updateConsentInUps(Map<String, Boolean> consentMap, boolean immediateSync, net.one97.paytm.smssdk.consent.N1vNRFSd listener, Function0<Unit> onConsentUpdate) {
        Intrinsics.checkNotNullParameter(consentMap, "consentMap");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(onConsentUpdate, "onConsentUpdate");
        UpsConsentRepository.INSTANCE.updateConsent(new HashMap<>(consentMap), immediateSync, new XbU7b(listener, consentMap, onConsentUpdate));
    }

    @Override // p056bn.MY3jR
    public void upsertFraudReminderWidget(FraudSmsWidget fraudSmsWidget) {
        Intrinsics.checkNotNullParameter(fraudSmsWidget, "fraudSmsWidget");
        Uri.Builder builderBuildUpon = Uri.parse(fraudSmsWidget.getCtaDeeplinkUrl()).buildUpon();
        builderBuildUpon.appendQueryParameter("source_name", "reminder-widget");
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Item item = new Item();
        item.setUrl(string);
        item.setUniqueId(String.valueOf(fraudSmsWidget.getUniqueId()));
        item.setmName(fraudSmsWidget.getTitle());
        item.setLongSubtitle(fraudSmsWidget.getDescription());
        item.setItemType(SFConstants.RECCO_TYPE);
        item.setmId(String.valueOf(SFUtils.INSTANCE.getAsciiItemId(fraudSmsWidget.getTitle(), fraudSmsWidget.getDescription(), null, string, null)));
        Calendar calendar = Calendar.getInstance();
        calendar.add(12, fraudSmsWidget.getExpiryInMinutes());
        item.setmExpiryDate(p497q7.Lx1jI.rtsRj(TimeUtils.itemDateFormat, String.valueOf(calendar.getTime().getTime())));
        item.setmImageUrl(fraudSmsWidget.getIcon());
        item.setCta(new ItemCTA(fraudSmsWidget.getCtaText(), string, null, null, null, null, null));
        SFCacheItem sFCacheItem = new SFCacheItem(item, UpiGTMLoader.pv6OM().vBYu1(), 1);
        INSTANCE.aXYSYCVY().toJson(sFCacheItem);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new GU39Hcg(sFCacheItem, this, fraudSmsWidget, null), 3, null);
    }

    @Override // p056bn.MY3jR
    public void sendPulseEvent(p572sn.MY3jR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        net.one97.paytm.gtm.LNd998w.lRish(event);
    }

    @Override // p056bn.MY3jR
    public void updateConsentInUps(String consentKey, boolean isConsentOn, boolean immediateSync, net.one97.paytm.smssdk.consent.LNd998w listener, Function0<Unit> onConsentUpdate) {
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(onConsentUpdate, "onConsentUpdate");
        UpsConsentRepository.INSTANCE.updateConsent(consentKey, isConsentOn, immediateSync, new W7Cnq5(listener, onConsentUpdate));
    }

    @Override // p056bn.MY3jR
    public void showNotification(FraudSmsNotification fraudSmsNotification) throws JSONException {
        Intrinsics.checkNotNullParameter(fraudSmsNotification, "fraudSmsNotification");
        Uri.Builder builderBuildUpon = Uri.parse(fraudSmsNotification.getDeeplink()).buildUpon();
        builderBuildUpon.appendQueryParameter("source_name", "push-notification");
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", string);
        jSONObject.put("allowDuplicate", true);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("push_id", fraudSmsNotification.getUniqueId());
        if (CJRJarvisApplication.INSTANCE.aXYSYCVY().getIsAppInForegroundState()) {
            jSONObject2.put("display_importance", PushMessage.INSTANCE.getIMPORTANCE_HIGH());
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", "push");
        jSONObject3.put("title", fraudSmsNotification.getTitle());
        jSONObject3.put(ScanNPayPaymentsConstants.BODY, fraudSmsNotification.getDescription());
        jSONObject3.put("large_icon", fraudSmsNotification.getLargeIcon());
        jSONObject3.put("received", System.currentTimeMillis());
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("content", jSONObject3);
        jSONObject4.put("extra", jSONObject);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("context", jSONObject2);
        jSONObject5.put("notification", jSONObject4);
        Bundle bundle = new Bundle();
        bundle.putString("provider", "paytm");
        bundle.putString("payload", jSONObject5.toString());
        bundle.toString();
        PaytmNotificationService.INSTANCE.eszJ2B0a(getContext(), new RemoteMessage(bundle), new N1vNRFSd());
    }
}
