package net.one97.paytm.oauth.asynctask;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.ErrorUtility;
import com.paytm.taskpilot.Task;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.VX4rr;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.IJQvNt;
import net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver;
import net.one97.paytm.oauth.utils.SmsOtpUtils;
import net.one97.paytm.oauth.utils.XR9Xco;
import p475pg.AliKj1I;
import p475pg.Bv3FS;
import p475pg.Gyx10a;
import p475pg.JQAVH;
import p475pg.PGzD6265;
import p475pg.VVpVRy;
import p497q7.SFMiYa;
import p497q7.ZQB7k;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J8\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010 \u001a\u00020\u00142\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u001eH\u0002¢\u0006\u0004\b \u0010!J+\u0010\"\u001a\u00020\u00142\u001a\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J;\u0010)\u001a\u00020\u00102\u0006\u0010&\u001a\u00020#2\u0018\b\u0002\u0010'\u001a\u0012\u0012\u0004\u0012\u00020#0\u001dj\b\u0012\u0004\u0012\u00020#`\u001e2\b\b\u0002\u0010(\u001a\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010*J;\u00102\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020+2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001000H\u0002¢\u0006\u0004\b2\u00103J;\u00104\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020+2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001000H\u0002¢\u0006\u0004\b4\u00103JC\u00109\u001a\u00020\u00102\u0006\u00105\u001a\u00020#2\u0006\u00106\u001a\u00020#2\u0006\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020#2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001000H\u0002¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0010H\u0016¢\u0006\u0004\b=\u0010>R\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020-0?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR*\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\n\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010S\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010HR\u0016\u0010U\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010HR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010HR\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010KR\u0016\u0010/\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010NR\u0016\u0010c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010H¨\u0006f"}, d2 = {"Lnet/one97/paytm/oauth/asynctask/SilentDebPollingWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XbU7b;", "inputData", "Lpg/PGzD6265;", "wZvYQ", "(Landroidx/work/XbU7b;)Lpg/PGzD6265;", "Lnet/one97/paytm/oauth/utils/IJQvNt;", "Landroidx/work/XR9Xco$MY3jR;", "continuationResult", "", "baBvqf", "(Landroidx/work/XbU7b;Lnet/one97/paytm/oauth/utils/IJQvNt;)V", "pspData", "", "isLastIndex", "isMultiPSP", "kOOHmYh", "(Lpg/PGzD6265;Lnet/one97/paytm/oauth/utils/IJQvNt;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "oFBLnx7", "(ZLnet/one97/paytm/oauth/utils/IJQvNt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "htsFy", "()Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "pspRequestData", "dhljW", "(Ljava/util/ArrayList;)Z", "pXVfQS", "", "akPTh9t", "()Ljava/lang/String;", "action", "labels", "ignoreKey", "supclA", "(Ljava/lang/String;Ljava/util/ArrayList;Z)V", "", "lastOtpTimestamp", "", "autoReadPollingInterval", "otpValidityDuration", "Lkotlin/Function1;", "callback", "bzHsCEa", "(JIJLkotlin/jvm/functions/Function1;)V", "oqgjooY", "otp", "stateToken", "mobileNumber", "pspID", "jNLC3lHE", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onTimeout", "()V", "", "eszJ2B0a", "Ljava/util/List;", "pollingFrequencyList", "Lkotlinx/coroutines/QLaNltKD;", "aXYSYCVY", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "eLbhX59K", "Z", "isEventFluxTriggered", "zDWsfFRp", "I", "silentDebRemainingTime", "ivfTYNl", "J", "workerStartTime", "osx7Pl0E", "Ljava/util/ArrayList;", "dUI84", SDKConstants.POLLING_STARTED, "oZ7qYn", "isOtpAutoRead", "Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver;", "rjljd6i", "Lnet/one97/paytm/oauth/utils/OtpSmsRetrieveBroadcastReceiver;", "smsReceiver", "Lkotlinx/coroutines/IDClkQ0;", "zPJpxWz", "Lkotlinx/coroutines/IDClkQ0;", "coroutineJob", "qLLw0g", "isOtpFallbackMandatory", "q1ORKN", "uTIfLNK0", "uYRSwDm", "isResumedSafely", "yxejkub", "MY3jR", "oauth_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SilentDebPollingWorker extends Task {

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public QLaNltKD coroutineScope;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public boolean pollingStarted;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public boolean isEventFluxTriggered;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public List pollingFrequencyList;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public long workerStartTime;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public boolean isOtpAutoRead;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public ArrayList pspRequestData;

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    public int autoReadPollingInterval;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public boolean isOtpFallbackMandatory;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public OtpSmsRetrieveBroadcastReceiver smsReceiver;

    /* JADX INFO: renamed from: uTIfLNK0, reason: from kotlin metadata */
    public long otpValidityDuration;

    /* JADX INFO: renamed from: uYRSwDm, reason: from kotlin metadata */
    public boolean isResumedSafely;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public int silentDebRemainingTime;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public IDClkQ0 coroutineJob;

    /* JADX INFO: renamed from: yxejkub, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int mTWLV = 8;
    public static final String rJCQt16 = SilentDebPollingWorker.class.getSimpleName();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements OtpSmsRetrieveBroadcastReceiver.MY3jR {
        public final /* synthetic */ Function1 vo5p9AUA;

        public AAnYcst(Function1 function1) {
            this.vo5p9AUA = function1;
        }

        @Override // net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver.MY3jR
        public void bYzRfh() {
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            if (!SilentDebPollingWorker.this.htsFy() || SilentDebPollingWorker.this.isOtpAutoRead) {
                return;
            }
            this.vo5p9AUA.invoke("");
        }

        @Override // net.one97.paytm.oauth.utils.OtpSmsRetrieveBroadcastReceiver.MY3jR
        public void baBvqf(String otp, SmsOtpUtils.MY3jR otpReadType, String otpMessage, String senderId, long j10) {
            Intrinsics.checkNotNullParameter(otp, "otp");
            Intrinsics.checkNotNullParameter(otpReadType, "otpReadType");
            Intrinsics.checkNotNullParameter(otpMessage, "otpMessage");
            Intrinsics.checkNotNullParameter(senderId, "senderId");
            if (SilentDebPollingWorker.this.isOtpAutoRead) {
                return;
            }
            SilentDebPollingWorker.this.isOtpAutoRead = true;
            this.vo5p9AUA.invoke(otp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ int $autoReadPollingInterval;
        final /* synthetic */ Function1<String, Unit> $callback;
        final /* synthetic */ long $lastOtpTimestamp;
        final /* synthetic */ long $otpValidityDuration;
        int label;
        final /* synthetic */ SilentDebPollingWorker this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ int $autoReadPollingInterval;
            final /* synthetic */ Function1<String, Unit> $callback;
            final /* synthetic */ long $lastOtpTimestamp;
            final /* synthetic */ String $otp;
            final /* synthetic */ long $otpValidityDuration;
            final /* synthetic */ String $reason;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(String str, SilentDebPollingWorker silentDebPollingWorker, Function1<? super String, Unit> function1, String str2, long j10, int i10, long j11, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$otp = str;
                this.this$0 = silentDebPollingWorker;
                this.$callback = function1;
                this.$reason = str2;
                this.$lastOtpTimestamp = j10;
                this.$autoReadPollingInterval = i10;
                this.$otpValidityDuration = j11;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$otp, this.this$0, this.$callback, this.$reason, this.$lastOtpTimestamp, this.$autoReadPollingInterval, this.$otpValidityDuration, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                String str = this.$otp;
                if (str == null || str.length() <= 0) {
                    SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                    this.this$0.oqgjooY(this.$lastOtpTimestamp, this.$autoReadPollingInterval, this.$otpValidityDuration, this.$callback);
                } else if (!this.this$0.isOtpAutoRead) {
                    this.this$0.isOtpAutoRead = true;
                    this.$callback.invoke(this.$otp);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GU39Hcg(int i10, long j10, long j11, SilentDebPollingWorker silentDebPollingWorker, Function1<? super String, Unit> function1, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$autoReadPollingInterval = i10;
            this.$lastOtpTimestamp = j10;
            this.$otpValidityDuration = j11;
            this.this$0 = silentDebPollingWorker;
            this.$callback = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SilentDebPollingWorker silentDebPollingWorker, Function1 function1, long j10, int i10, long j11, String str, String str2, String str3, String str4, long j12) {
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new MY3jR(str, silentDebPollingWorker, function1, str2, j10, i10, j11, null), 3, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$autoReadPollingInterval, this.$lastOtpTimestamp, this.$otpValidityDuration, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long j10 = ((long) this.$autoReadPollingInterval) * ((long) 1000);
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
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
            final long j11 = this.$lastOtpTimestamp;
            final long j12 = this.$otpValidityDuration;
            final SilentDebPollingWorker silentDebPollingWorker = this.this$0;
            final Function1<String, Unit> function1 = this.$callback;
            final int i11 = this.$autoReadPollingInterval;
            smsOtpUtils.ivfTYNl(j11, j12, true, new Function5() { // from class: net.one97.paytm.oauth.asynctask.N1vNRFSd
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    return SilentDebPollingWorker.GU39Hcg.invokeSuspend$lambda$0(silentDebPollingWorker, function1, j11, i11, j12, (String) obj2, (String) obj3, (String) obj4, (String) obj5, ((Long) obj6).longValue());
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ IJQvNt $continuationResult;
        final /* synthetic */ int $index;
        final /* synthetic */ ArrayList<PGzD6265> $multiPSPData;
        final /* synthetic */ PGzD6265 $pspData;
        int label;
        final /* synthetic */ SilentDebPollingWorker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(PGzD6265 pGzD6265, SilentDebPollingWorker silentDebPollingWorker, IJQvNt iJQvNt, int i10, ArrayList<PGzD6265> arrayList, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$pspData = pGzD6265;
            this.this$0 = silentDebPollingWorker;
            this.$continuationResult = iJQvNt;
            this.$index = i10;
            this.$multiPSPData = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$pspData, this.this$0, this.$continuationResult, this.$index, this.$multiPSPData, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x006c A[EDGE_INSN: B:23:0x006c->B:24:0x006e BREAK  A[LOOP:0: B:18:0x0058->B:38:?]] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v18 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                if (this.$pspData.getStatusAPIResponseReceived() == 0) {
                    SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                    PGzD6265 pGzD6265 = this.$pspData;
                    IJQvNt iJQvNt = this.$continuationResult;
                    boolean z10 = false;
                    if (this.$index == this.$multiPSPData.size() - 1) {
                        z10 = true;
                        break;
                    }
                    List listEszJ2B0a = XR9Xco.eszJ2B0a.eszJ2B0a(this.$multiPSPData, this.$index);
                    if (!(listEszJ2B0a instanceof Collection) || !listEszJ2B0a.isEmpty()) {
                        Iterator it2 = listEszJ2B0a.iterator();
                        do {
                            if (!it2.hasNext()) {
                                z10 = true;
                                break;
                            }
                        } while (((PGzD6265) it2.next()).getStatusAPIResponseReceived() != 0);
                    } else {
                        z10 = true;
                        break;
                    }
                    ArrayList arrayList = this.this$0.pspRequestData;
                    boolean z11 = (arrayList != null ? arrayList.size() : z10) == 1;
                    this.label = 1;
                    if (silentDebPollingWorker.kOOHmYh(pGzD6265, iJQvNt, z10, z11, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SilentDebPollingWorker.this.oFBLnx7(false, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SilentDebPollingWorker.this.kOOHmYh(null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.oauth.asynctask.SilentDebPollingWorker$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY() {
            com.paytm.taskpilot.JQAVH jqavhEszJ2B0a = com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(OauthModule.uTIfLNK0().getApplicationContext());
            String strEszJ2B0a = eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "<get-tag>(...)");
            List list = (List) jqavhEszJ2B0a.qLLw0g(strEszJ2B0a).get();
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                Iterator it2 = list.iterator();
                if (it2.hasNext()) {
                    androidx.work.QLaNltKD.RFQ3AA8 rfq3aa8ELbhX59K = ((androidx.work.QLaNltKD) it2.next()).eLbhX59K();
                    return rfq3aa8ELbhX59K == androidx.work.QLaNltKD.RFQ3AA8.RUNNING || rfq3aa8ELbhX59K == androidx.work.QLaNltKD.RFQ3AA8.ENQUEUED;
                }
            }
            return false;
        }

        public final void eLbhX59K(androidx.work.XbU7b inputData) {
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            p437o7.MY3jR.C2138MY3jR c2138MY3jR = new p437o7.MY3jR.C2138MY3jR(SilentDebPollingWorker.class);
            String strEszJ2B0a = eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "<get-tag>(...)");
            com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(OauthModule.uTIfLNK0().getApplicationContext()).osx7Pl0E(p376m7.MY3jR.SILENT_DEB_WORKER_AUTH, p345l7.MY3jR.KEEP, c2138MY3jR.eszJ2B0a(strEszJ2B0a).rJCQt16(inputData).aXYSYCVY());
        }

        public final String eszJ2B0a() {
            return SilentDebPollingWorker.rJCQt16;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements PaytmCommonApiListener {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ PGzD6265 njNibPNp;
        public final /* synthetic */ SilentDebPollingWorker vo5p9AUA;
        public final /* synthetic */ IJQvNt zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends AbstractCoroutineContextElement implements QChIE25g {
            public AAnYcst(QChIE25g.MY3jR mY3jR) {
                super(mY3jR);
            }

            @Override // kotlinx.coroutines.QChIE25g
            public void handleException(CoroutineContext coroutineContext, Throwable th2) {
                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                th2.getLocalizedMessage();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class GU39Hcg extends SuspendLambda implements Function2 {
            final /* synthetic */ IJQvNt $continuationResult;
            final /* synthetic */ boolean $isLastIndex;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GU39Hcg(SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, Continuation<? super GU39Hcg> continuation) {
                super(2, continuation);
                this.this$0 = silentDebPollingWorker;
                this.$isLastIndex = z10;
                this.$continuationResult = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new GU39Hcg(this.this$0, this.$isLastIndex, this.$continuationResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                    boolean z10 = this.$isLastIndex;
                    IJQvNt iJQvNt = this.$continuationResult;
                    this.label = 1;
                    obj = silentDebPollingWorker.oFBLnx7(z10, iJQvNt, this);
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
                    return Unit.INSTANCE;
                }
                if (this.$isLastIndex) {
                    SilentDebPollingWorker silentDebPollingWorker2 = this.this$0;
                    androidx.work.XbU7b inputData = silentDebPollingWorker2.getInputData();
                    Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                    silentDebPollingWorker2.baBvqf(inputData, this.$continuationResult);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class HicDZW extends SuspendLambda implements Function2 {
            final /* synthetic */ IJQvNt $continuationResult;
            final /* synthetic */ boolean $isLastIndex;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public HicDZW(SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, Continuation<? super HicDZW> continuation) {
                super(2, continuation);
                this.this$0 = silentDebPollingWorker;
                this.$isLastIndex = z10;
                this.$continuationResult = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new HicDZW(this.this$0, this.$isLastIndex, this.$continuationResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                    boolean z10 = this.$isLastIndex;
                    IJQvNt iJQvNt = this.$continuationResult;
                    this.label = 1;
                    obj = silentDebPollingWorker.oFBLnx7(z10, iJQvNt, this);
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
                    return Unit.INSTANCE;
                }
                if (this.$isLastIndex) {
                    SilentDebPollingWorker silentDebPollingWorker2 = this.this$0;
                    androidx.work.XbU7b inputData = silentDebPollingWorker2.getInputData();
                    Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                    silentDebPollingWorker2.baBvqf(inputData, this.$continuationResult);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            final /* synthetic */ IJQvNt $continuationResult;
            final /* synthetic */ boolean $isLastIndex;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, Continuation<? super LNd998w> continuation) {
                super(2, continuation);
                this.this$0 = silentDebPollingWorker;
                this.$isLastIndex = z10;
                this.$continuationResult = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new LNd998w(this.this$0, this.$isLastIndex, this.$continuationResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                    boolean z10 = this.$isLastIndex;
                    IJQvNt iJQvNt = this.$continuationResult;
                    this.label = 1;
                    obj = silentDebPollingWorker.oFBLnx7(z10, iJQvNt, this);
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
                    return Unit.INSTANCE;
                }
                SilentDebPollingWorker silentDebPollingWorker2 = this.this$0;
                androidx.work.XbU7b inputData = silentDebPollingWorker2.getInputData();
                Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                silentDebPollingWorker2.baBvqf(inputData, this.$continuationResult);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ IJQvNt $continuationResult;
            final /* synthetic */ boolean $isLastIndex;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = silentDebPollingWorker;
                this.$isLastIndex = z10;
                this.$continuationResult = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$isLastIndex, this.$continuationResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                    boolean z10 = this.$isLastIndex;
                    IJQvNt iJQvNt = this.$continuationResult;
                    this.label = 1;
                    obj = silentDebPollingWorker.oFBLnx7(z10, iJQvNt, this);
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
                    return Unit.INSTANCE;
                }
                if (this.$isLastIndex) {
                    SilentDebPollingWorker silentDebPollingWorker2 = this.this$0;
                    androidx.work.XbU7b inputData = silentDebPollingWorker2.getInputData();
                    Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                    silentDebPollingWorker2.baBvqf(inputData, this.$continuationResult);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.oauth.asynctask.SilentDebPollingWorker$N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1699N1vNRFSd extends SuspendLambda implements Function2 {
            final /* synthetic */ IJQvNt $continuationResult;
            final /* synthetic */ boolean $isLastIndex;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1699N1vNRFSd(SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, Continuation<? super C1699N1vNRFSd> continuation) {
                super(2, continuation);
                this.this$0 = silentDebPollingWorker;
                this.$isLastIndex = z10;
                this.$continuationResult = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1699N1vNRFSd(this.this$0, this.$isLastIndex, this.$continuationResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                    boolean z10 = this.$isLastIndex;
                    IJQvNt iJQvNt = this.$continuationResult;
                    this.label = 1;
                    obj = silentDebPollingWorker.oFBLnx7(z10, iJQvNt, this);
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
                    return Unit.INSTANCE;
                }
                if (this.$isLastIndex) {
                    SilentDebPollingWorker silentDebPollingWorker2 = this.this$0;
                    androidx.work.XbU7b inputData = silentDebPollingWorker2.getInputData();
                    Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                    silentDebPollingWorker2.baBvqf(inputData, this.$continuationResult);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1699N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ IJQvNt $continuationResult;
            final /* synthetic */ boolean $isLastIndex;
            final /* synthetic */ IJRPaytmDataModel $p0;
            final /* synthetic */ PGzD6265 $pspData;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ IJQvNt $continuationResult;
                final /* synthetic */ boolean $isLastIndex;
                int label;
                final /* synthetic */ SilentDebPollingWorker this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = silentDebPollingWorker;
                    this.$isLastIndex = z10;
                    this.$continuationResult = iJQvNt;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new MY3jR(this.this$0, this.$isLastIndex, this.$continuationResult, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                        boolean z10 = this.$isLastIndex;
                        IJQvNt iJQvNt = this.$continuationResult;
                        this.label = 1;
                        if (silentDebPollingWorker.oFBLnx7(z10, iJQvNt, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(IJRPaytmDataModel iJRPaytmDataModel, SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, PGzD6265 pGzD6265, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$p0 = iJRPaytmDataModel;
                this.this$0 = silentDebPollingWorker;
                this.$isLastIndex = z10;
                this.$continuationResult = iJQvNt;
                this.$pspData = pGzD6265;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1(final IJQvNt iJQvNt, final SilentDebPollingWorker silentDebPollingWorker, final IJRPaytmDataModel iJRPaytmDataModel, final PGzD6265 pGzD6265, final boolean z10, String str) {
                Companion companion = SilentDebPollingWorker.INSTANCE;
                companion.eszJ2B0a();
                if (str.length() != 0) {
                    companion.eszJ2B0a();
                    String sessionId = ((Bv3FS) iJRPaytmDataModel).getData().getSessionId();
                    if (sessionId == null) {
                        sessionId = "";
                    }
                    String strOZ7qYn = silentDebPollingWorker.getInputData().oZ7qYn(SFMiYa.COUNTLY_KEY_MOBILE_NUMBER);
                    if (strOZ7qYn == null) {
                        strOZ7qYn = p497q7.Lx1jI.iQPti(OauthModule.uTIfLNK0().getApplicationContext());
                    }
                    Intrinsics.checkNotNull(strOZ7qYn);
                    silentDebPollingWorker.jNLC3lHE(str, sessionId, strOZ7qYn, pGzD6265.getPspID(), new Function1() { // from class: net.one97.paytm.oauth.asynctask.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SilentDebPollingWorker.N1vNRFSd.RFQ3AA8.invokeSuspend$lambda$1$lambda$0(pGzD6265, iJRPaytmDataModel, silentDebPollingWorker, iJQvNt, z10, ((Boolean) obj).booleanValue());
                        }
                    });
                } else if (iJQvNt != null) {
                    androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
                    Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                    iJQvNt.eszJ2B0a(mY3jREszJ2B0a);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1$lambda$0(PGzD6265 pGzD6265, IJRPaytmDataModel iJRPaytmDataModel, SilentDebPollingWorker silentDebPollingWorker, IJQvNt iJQvNt, boolean z10, boolean z11) {
                if (!z11) {
                    if (iJQvNt != null) {
                        androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
                        Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                        iJQvNt.eszJ2B0a(mY3jREszJ2B0a);
                    }
                    return Unit.INSTANCE;
                }
                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                pGzD6265.setStatusAPIResponseReceived(1);
                pGzD6265.setStatusAPIDetailResponse(((Bv3FS) iJRPaytmDataModel).getData().getDeviceBindingStatus());
                ArrayList arrayList = silentDebPollingWorker.pspRequestData;
                if (arrayList != null) {
                    ArrayList arrayList2 = silentDebPollingWorker.pspRequestData;
                }
                QLaNltKD qLaNltKD = silentDebPollingWorker.coroutineScope;
                if (qLaNltKD != null) {
                    Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(silentDebPollingWorker, z10, iJQvNt, null), 3, null);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.$p0, this.this$0, this.$isLastIndex, this.$continuationResult, this.$pspData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objOFBLnx7;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (Intrinsics.areEqual(((Bv3FS) this.$p0).getData().getDebAutoReadOtpTriggered(), Boxing.boxBoolean(true))) {
                        SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i11 = this.this$0.autoReadPollingInterval;
                        long j10 = this.this$0.otpValidityDuration;
                        final IJQvNt iJQvNt = this.$continuationResult;
                        final SilentDebPollingWorker silentDebPollingWorker2 = this.this$0;
                        final IJRPaytmDataModel iJRPaytmDataModel = this.$p0;
                        final PGzD6265 pGzD6265 = this.$pspData;
                        final boolean z10 = this.$isLastIndex;
                        silentDebPollingWorker.bzHsCEa(jCurrentTimeMillis, i11, j10, new Function1() { // from class: net.one97.paytm.oauth.asynctask.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return SilentDebPollingWorker.N1vNRFSd.RFQ3AA8.invokeSuspend$lambda$1(iJQvNt, silentDebPollingWorker2, iJRPaytmDataModel, pGzD6265, z10, (String) obj2);
                            }
                        });
                    } else {
                        SilentDebPollingWorker silentDebPollingWorker3 = this.this$0;
                        boolean z11 = this.$isLastIndex;
                        IJQvNt iJQvNt2 = this.$continuationResult;
                        this.label = 1;
                        objOFBLnx7 = silentDebPollingWorker3.oFBLnx7(z11, iJQvNt2, this);
                        if (objOFBLnx7 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objOFBLnx7 = obj;
                if (((Boolean) objOFBLnx7).booleanValue()) {
                    return Unit.INSTANCE;
                }
                SilentDebPollingWorker silentDebPollingWorker4 = this.this$0;
                androidx.work.XbU7b inputData = silentDebPollingWorker4.getInputData();
                Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                silentDebPollingWorker4.baBvqf(inputData, this.$continuationResult);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class W7Cnq5 extends SuspendLambda implements Function2 {
            final /* synthetic */ IJQvNt $continuationResult;
            final /* synthetic */ boolean $isLastIndex;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public W7Cnq5(SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, Continuation<? super W7Cnq5> continuation) {
                super(2, continuation);
                this.this$0 = silentDebPollingWorker;
                this.$isLastIndex = z10;
                this.$continuationResult = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new W7Cnq5(this.this$0, this.$isLastIndex, this.$continuationResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                    boolean z10 = this.$isLastIndex;
                    IJQvNt iJQvNt = this.$continuationResult;
                    this.label = 1;
                    obj = silentDebPollingWorker.oFBLnx7(z10, iJQvNt, this);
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
                    return Unit.INSTANCE;
                }
                if (this.$isLastIndex) {
                    SilentDebPollingWorker silentDebPollingWorker2 = this.this$0;
                    androidx.work.XbU7b inputData = silentDebPollingWorker2.getInputData();
                    Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                    silentDebPollingWorker2.baBvqf(inputData, this.$continuationResult);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends SuspendLambda implements Function2 {
            final /* synthetic */ IJQvNt $continuationResult;
            final /* synthetic */ boolean $isLastIndex;
            int label;
            final /* synthetic */ SilentDebPollingWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt, Continuation<? super XbU7b> continuation) {
                super(2, continuation);
                this.this$0 = silentDebPollingWorker;
                this.$isLastIndex = z10;
                this.$continuationResult = iJQvNt;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new XbU7b(this.this$0, this.$isLastIndex, this.$continuationResult, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SilentDebPollingWorker silentDebPollingWorker = this.this$0;
                    boolean z10 = this.$isLastIndex;
                    IJQvNt iJQvNt = this.$continuationResult;
                    this.label = 1;
                    obj = silentDebPollingWorker.oFBLnx7(z10, iJQvNt, this);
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
                    return Unit.INSTANCE;
                }
                if (this.$isLastIndex) {
                    SilentDebPollingWorker silentDebPollingWorker2 = this.this$0;
                    androidx.work.XbU7b inputData = silentDebPollingWorker2.getInputData();
                    Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                    silentDebPollingWorker2.baBvqf(inputData, this.$continuationResult);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd(PGzD6265 pGzD6265, SilentDebPollingWorker silentDebPollingWorker, boolean z10, IJQvNt iJQvNt) {
            this.njNibPNp = pGzD6265;
            this.vo5p9AUA = silentDebPollingWorker;
            this.gmzPK = z10;
            this.zYD7SXW6 = iJQvNt;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            this.njNibPNp.setStatusAPIResponseReceived(2);
            this.njNibPNp.setStatusAPIDetailResponse(String.valueOf(i10));
            ArrayList arrayList = this.vo5p9AUA.pspRequestData;
            if (arrayList != null) {
                ArrayList arrayList2 = this.vo5p9AUA.pspRequestData;
            }
            QLaNltKD qLaNltKD = this.vo5p9AUA.coroutineScope;
            if (qLaNltKD != null) {
                Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, null), 3, null);
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            String deviceBindingStatus;
            String deviceBindingStatus2;
            if (iJRPaytmDataModel instanceof Bv3FS) {
                Bv3FS bv3FS = (Bv3FS) iJRPaytmDataModel;
                String str = "Empty status";
                if (!Intrinsics.areEqual(bv3FS.getResponseCode(), "BE1400001")) {
                    if (Intrinsics.areEqual(bv3FS.getResponseCode(), "BE1426019")) {
                        SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                        this.njNibPNp.setStatusAPIResponseReceived(2);
                        this.njNibPNp.setStatusAPIDetailResponse(bv3FS.getResponseCode());
                        ArrayList arrayList = this.vo5p9AUA.pspRequestData;
                        if (arrayList != null) {
                            ArrayList arrayList2 = this.vo5p9AUA.pspRequestData;
                        }
                        QLaNltKD qLaNltKD = this.vo5p9AUA.coroutineScope;
                        if (qLaNltKD != null) {
                            Lx1jI.zDWsfFRp(qLaNltKD, null, null, new GU39Hcg(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, null), 3, null);
                            return;
                        }
                        return;
                    }
                    this.njNibPNp.setStatusAPIResponseReceived(2);
                    PGzD6265 pGzD6265 = this.njNibPNp;
                    VVpVRy data = bv3FS.getData();
                    if (data != null && (deviceBindingStatus = data.getDeviceBindingStatus()) != null) {
                        str = deviceBindingStatus;
                    }
                    pGzD6265.setStatusAPIDetailResponse(str);
                    ArrayList arrayList3 = this.vo5p9AUA.pspRequestData;
                    if (arrayList3 != null) {
                        ArrayList arrayList4 = this.vo5p9AUA.pspRequestData;
                    }
                    SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                    QLaNltKD qLaNltKD2 = this.vo5p9AUA.coroutineScope;
                    if (qLaNltKD2 != null) {
                        Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new HicDZW(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, null), 3, null);
                        return;
                    }
                    return;
                }
                VVpVRy data2 = bv3FS.getData();
                String deviceBindingStatus3 = data2 != null ? data2.getDeviceBindingStatus() : null;
                if (deviceBindingStatus3 != null) {
                    switch (deviceBindingStatus3.hashCode()) {
                        case -1809526922:
                            if (deviceBindingStatus3.equals("CLAIMABLE")) {
                                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                                this.njNibPNp.setStatusAPIResponseReceived(2);
                                this.njNibPNp.setStatusAPIDetailResponse(bv3FS.getData().getDeviceBindingStatus());
                                ArrayList arrayList5 = this.vo5p9AUA.pspRequestData;
                                if (arrayList5 != null) {
                                    ArrayList arrayList6 = this.vo5p9AUA.pspRequestData;
                                }
                                QLaNltKD qLaNltKD3 = this.vo5p9AUA.coroutineScope;
                                if (qLaNltKD3 != null) {
                                    Lx1jI.zDWsfFRp(qLaNltKD3, null, null, new C1699N1vNRFSd(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, null), 3, null);
                                    return;
                                }
                                return;
                            }
                            break;
                        case -1031784143:
                            if (deviceBindingStatus3.equals("CANCELLED")) {
                                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                                this.njNibPNp.setStatusAPIResponseReceived(2);
                                this.njNibPNp.setStatusAPIDetailResponse(bv3FS.getData().getDeviceBindingStatus());
                                QLaNltKD qLaNltKD4 = this.vo5p9AUA.coroutineScope;
                                if (qLaNltKD4 != null) {
                                    Lx1jI.zDWsfFRp(qLaNltKD4, null, null, new XbU7b(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, null), 3, null);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 35394935:
                            if (deviceBindingStatus3.equals("PENDING")) {
                                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                                AAnYcst aAnYcst = new AAnYcst(QChIE25g.mK94T);
                                QLaNltKD qLaNltKD5 = this.vo5p9AUA.coroutineScope;
                                if (qLaNltKD5 != null) {
                                    Lx1jI.zDWsfFRp(qLaNltKD5, aAnYcst, null, new RFQ3AA8(iJRPaytmDataModel, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.njNibPNp, null), 2, null);
                                    return;
                                }
                                return;
                            }
                            break;
                        case 1982485311:
                            if (deviceBindingStatus3.equals("CONFIRMED")) {
                                this.njNibPNp.setStatusAPIResponseReceived(1);
                                this.njNibPNp.setStatusAPIDetailResponse(bv3FS.getData().getDeviceBindingStatus());
                                ArrayList arrayList7 = this.vo5p9AUA.pspRequestData;
                                if (arrayList7 != null) {
                                    ArrayList arrayList8 = this.vo5p9AUA.pspRequestData;
                                }
                                QLaNltKD qLaNltKD6 = this.vo5p9AUA.coroutineScope;
                                if (qLaNltKD6 != null) {
                                    Lx1jI.zDWsfFRp(qLaNltKD6, null, null, new LNd998w(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, null), 3, null);
                                    return;
                                }
                                return;
                            }
                            break;
                    }
                }
                this.njNibPNp.setStatusAPIResponseReceived(2);
                PGzD6265 pGzD6266 = this.njNibPNp;
                VVpVRy data3 = bv3FS.getData();
                if (data3 != null && (deviceBindingStatus2 = data3.getDeviceBindingStatus()) != null) {
                    str = deviceBindingStatus2;
                }
                pGzD6266.setStatusAPIDetailResponse(str);
                ArrayList arrayList9 = this.vo5p9AUA.pspRequestData;
                if (arrayList9 != null) {
                    ArrayList arrayList10 = this.vo5p9AUA.pspRequestData;
                }
                QLaNltKD qLaNltKD7 = this.vo5p9AUA.coroutineScope;
                if (qLaNltKD7 != null) {
                    Lx1jI.zDWsfFRp(qLaNltKD7, null, null, new W7Cnq5(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, null), 3, null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ SilentDebPollingWorker zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Function1 njNibPNp;

            public MY3jR(Function1 function1) {
                this.njNibPNp = function1;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                this.njNibPNp.invoke(Boolean.FALSE);
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                this.njNibPNp.invoke(Boolean.TRUE);
            }
        }

        public RFQ3AA8(Function1 function1, String str, String str2, SilentDebPollingWorker silentDebPollingWorker) {
            this.njNibPNp = function1;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = silentDebPollingWorker;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            this.njNibPNp.invoke(Boolean.FALSE);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            if (iJRPaytmDataModel instanceof AliKj1I) {
                if (Intrinsics.areEqual("BE1400001", ((AliKj1I) iJRPaytmDataModel).getResponseCode())) {
                    p323kg.RFQ3AA8.zDWsfFRp(new MY3jR(this.njNibPNp), this.vo5p9AUA, p261ig.LNd998w.bsO5Vo().nZaGFW(), false, false, this.gmzPK, Boolean.valueOf(this.zYD7SXW6.isOtpFallbackMandatory));
                } else {
                    this.njNibPNp.invoke(Boolean.FALSE);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AbstractCoroutineContextElement implements QChIE25g {
        public final /* synthetic */ SilentDebPollingWorker njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(QChIE25g.MY3jR mY3jR, SilentDebPollingWorker silentDebPollingWorker, Function1 function1) {
            super(mY3jR);
            this.njNibPNp = silentDebPollingWorker;
            this.vo5p9AUA = function1;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            String unused = SilentDebPollingWorker.rJCQt16;
            th2.getLocalizedMessage();
            String localizedMessage = th2.getLocalizedMessage();
            OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("silent_deb_failure", "silent_deb_service", "silent_deb_failure", "Error : " + localizedMessage + " ", "silent_deb_service", 0, (String) null, 96, (DefaultConstructorMarker) null));
            SilentDebPollingWorker silentDebPollingWorker = this.njNibPNp;
            if (localizedMessage == null) {
                localizedMessage = "Coroutine Exception";
            }
            silentDebPollingWorker.supclA("verification_successful", CollectionsKt.arrayListOf("", "", "0", "DeviceBindingTimeLapsed", localizedMessage, "silent"), true);
            SilentDebPollingWorker silentDebPollingWorker2 = this.njNibPNp;
            String strOZ7qYn = silentDebPollingWorker2.getInputData().oZ7qYn("psp_id");
            if (strOZ7qYn == null) {
                strOZ7qYn = "";
            }
            SilentDebPollingWorker.cn2fu(silentDebPollingWorker2, "silent_deb_otp_coroutine_exception", CollectionsKt.arrayListOf("", "", strOZ7qYn), false, 4, null);
            if (!this.njNibPNp.isOtpAutoRead) {
                this.vo5p9AUA.invoke("");
            }
            IDClkQ0 iDClkQ0 = this.njNibPNp.coroutineJob;
            if (iDClkQ0 != null) {
                IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            this.njNibPNp.smsReceiver = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SilentDebPollingWorker.this.doTask(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SilentDebPollingWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.pollingFrequencyList = new ArrayList();
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY());
        this.pspRequestData = new ArrayList();
        Integer AUTO_READ_POLLING_INTERVAL_DEFAULT_VALUE = net.one97.paytm.oauth.utils.QChIE25g.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(AUTO_READ_POLLING_INTERVAL_DEFAULT_VALUE, "AUTO_READ_POLLING_INTERVAL_DEFAULT_VALUE");
        this.autoReadPollingInterval = AUTO_READ_POLLING_INTERVAL_DEFAULT_VALUE.intValue();
        Long OTP_VALIDITY_DURATION_DEFAULT_VALUE = net.one97.paytm.oauth.utils.QChIE25g.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(OTP_VALIDITY_DURATION_DEFAULT_VALUE, "OTP_VALIDITY_DURATION_DEFAULT_VALUE");
        this.otpValidityDuration = OTP_VALIDITY_DURATION_DEFAULT_VALUE.longValue();
    }

    public static /* synthetic */ void cn2fu(SilentDebPollingWorker silentDebPollingWorker, String str, ArrayList arrayList, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            arrayList = new ArrayList();
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        silentDebPollingWorker.supclA(str, arrayList, z10);
    }

    public static final Unit gbFHS2(SilentDebPollingWorker silentDebPollingWorker, IJQvNt iJQvNt, p475pg.JQAVH it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!silentDebPollingWorker.isResumedSafely) {
            silentDebPollingWorker.isResumedSafely = true;
            if (iJQvNt != null) {
                androidx.work.XR9Xco.MY3jR mY3jRELbhX59K = androidx.work.XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                iJQvNt.eszJ2B0a(mY3jRELbhX59K);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit zlPyDfl(PGzD6265 pGzD6265, SilentDebPollingWorker silentDebPollingWorker, int i10, IJQvNt iJQvNt, ArrayList arrayList, boolean z10, String Reason) {
        Intrinsics.checkNotNullParameter(Reason, "Reason");
        pGzD6265.setVerifyTop6SentCheck(z10);
        if (!silentDebPollingWorker.isEventFluxTriggered && (pGzD6265.isSmsSent() || z10)) {
            silentDebPollingWorker.isEventFluxTriggered = true;
            OauthModule.uTIfLNK0().publishEventFluxEvent(EventType.OAUTH_SILENT_DEVICE_BINDING, true);
        }
        if (!silentDebPollingWorker.pollingStarted) {
            silentDebPollingWorker.pollingStarted = true;
            OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("silent_deb_service", "silent_deb_service", "isSmsSentCheck : " + pGzD6265.isSmsSent() + " , isOutboxCheck : " + pGzD6265.getVerifyTop6SentCheck(), Reason, "silent_deb_service", 0, (String) null, 96, (DefaultConstructorMarker) null));
            silentDebPollingWorker.supclA("sms_db_or_os_check_status", CollectionsKt.arrayListOf("", "", "Outbox fail Reason: " + Reason, "isOutboxCheck : " + pGzD6265.getVerifyTop6SentCheck(), "isSmsSentCheck : " + pGzD6265.isSmsSent(), "silent"), true);
            cn2fu(silentDebPollingWorker, "silent_deb_polling_initiated", CollectionsKt.arrayListOf("", "", pGzD6265.getPspID()), false, 4, null);
        }
        ArrayList arrayList2 = silentDebPollingWorker.pspRequestData;
        if (arrayList2 != null) {
        }
        QLaNltKD qLaNltKD = silentDebPollingWorker.coroutineScope;
        if (qLaNltKD != null) {
            Lx1jI.zDWsfFRp(qLaNltKD, null, null, new HicDZW(pGzD6265, silentDebPollingWorker, iJQvNt, i10, arrayList, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public final String akPTh9t() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = this.pspRequestData;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                PGzD6265 pGzD6265 = (PGzD6265) next;
                sb2.append(pGzD6265.getPspID() + SFMiYa.COLON + pGzD6265.getStatusAPIDetailResponse() + ", ");
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void baBvqf(androidx.work.XbU7b inputData, IJQvNt continuationResult) {
        SilentDebPollingWorker silentDebPollingWorker = this;
        IJQvNt iJQvNt = continuationResult;
        if (silentDebPollingWorker.htsFy()) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("silent_deb_failure", "silent_deb_service", "silent_deb_failure", "Error : DeviceBindingTimeLapsed", "silent_deb_service", 0, (String) null, 96, (DefaultConstructorMarker) null));
            silentDebPollingWorker.supclA("verification_successful", CollectionsKt.arrayListOf("", "", "0", "DeviceBindingTimeLapsed", "DeviceBindingTimeLapsed", "silent"), true);
            String strOZ7qYn = inputData.oZ7qYn("psp_id");
            if (strOZ7qYn == null) {
                strOZ7qYn = "";
            }
            cn2fu(silentDebPollingWorker, "silent_deb_polling_time_lapsed", CollectionsKt.arrayListOf("", "", strOZ7qYn), false, 4, null);
            if (silentDebPollingWorker.isResumedSafely) {
                return;
            }
            silentDebPollingWorker.isResumedSafely = true;
            if (iJQvNt != null) {
                androidx.work.XR9Xco.MY3jR mY3jREszJ2B0a = androidx.work.XR9Xco.MY3jR.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(mY3jREszJ2B0a, "failure(...)");
                iJQvNt.eszJ2B0a(mY3jREszJ2B0a);
                return;
            }
            return;
        }
        long jOsx7Pl0E = inputData.osx7Pl0E("last_sms_sent_timestamp", 0L);
        final ArrayList<PGzD6265> arrayList = silentDebPollingWorker.pspRequestData;
        if (arrayList != null) {
            final int i10 = 0;
            for (final PGzD6265 pGzD6265 : arrayList) {
                int i11 = i10 + 1;
                SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
                List list = CollectionsKt.toList(pGzD6265.getVmnList());
                String smsText = pGzD6265.getSmsText();
                String str = smsText == null ? "" : smsText;
                final SilentDebPollingWorker silentDebPollingWorker2 = silentDebPollingWorker;
                final IJQvNt iJQvNt2 = iJQvNt;
                smsOtpUtils.z3luKc(jOsx7Pl0E, list, str, new Function2() { // from class: net.one97.paytm.oauth.asynctask.MY3jR
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SilentDebPollingWorker.zlPyDfl(pGzD6265, silentDebPollingWorker2, i10, iJQvNt2, arrayList, ((Boolean) obj).booleanValue(), (String) obj2);
                    }
                });
                silentDebPollingWorker = this;
                iJQvNt = continuationResult;
                i10 = i11;
            }
        }
    }

    public final void bzHsCEa(long lastOtpTimestamp, int autoReadPollingInterval, long otpValidityDuration, Function1 callback) {
        SmsOtpUtils smsOtpUtils = SmsOtpUtils.eszJ2B0a;
        this.smsReceiver = SmsOtpUtils.rJCQt16(smsOtpUtils, OauthModule.uTIfLNK0().getApplicationContext(), new AAnYcst(callback), true, null, true, 8, null);
        SmsOtpUtils.mK94T(smsOtpUtils, OauthModule.uTIfLNK0().getApplicationContext(), null, 2, null);
        oqgjooY(lastOtpTimestamp, autoReadPollingInterval, otpValidityDuration, callback);
    }

    public final boolean dhljW(ArrayList pspRequestData) {
        if (pspRequestData == null) {
            return false;
        }
        if (pspRequestData.isEmpty()) {
            return true;
        }
        Iterator it2 = pspRequestData.iterator();
        while (it2.hasNext()) {
            if (((PGzD6265) it2.next()).getStatusAPIResponseReceived() == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) throws Throwable {
        XbU7b xbU7b;
        SilentDebPollingWorker silentDebPollingWorker;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object objSMxPLer = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objSMxPLer);
            String strOZ7qYn = getInputData().oZ7qYn("polling_frequency");
            if (strOZ7qYn == null) {
                strOZ7qYn = "5,3,3";
            }
            List listSplit$default = StringsKt.split$default((CharSequence) strOZ7qYn, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(Boxing.boxInt(Integer.parseInt((String) it2.next())));
            }
            this.pollingFrequencyList = CollectionsKt.toMutableList((Collection) arrayList);
            this.silentDebRemainingTime = getInputData().zDWsfFRp("silent_deb_remaining_time", 0);
            this.isOtpFallbackMandatory = getInputData().eLbhX59K("otp_fallback_mandate", false);
            if (getInputData().zPJpxWz("psp_ids_info", String.class)) {
                this.pspRequestData = (ArrayList) new Gson().fromJson(getInputData().oZ7qYn("psp_ids_info"), TypeToken.getParameterized(ArrayList.class, PGzD6265.class).getType());
            }
            Objects.toString(this.pollingFrequencyList);
            this.workerStartTime = ZQB7k.eszJ2B0a.ivfTYNl();
            xbU7b.L$0 = this;
            xbU7b.label = 1;
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(xbU7b), 1);
            vI3TfJlk.z3luKc();
            IJQvNt iJQvNt = new IJQvNt(vI3TfJlk);
            ArrayList arrayList2 = this.pspRequestData;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                this.pspRequestData = new ArrayList();
                ArrayList arrayList3 = this.pspRequestData;
                if (arrayList3 != null) {
                    androidx.work.XbU7b inputData = getInputData();
                    Intrinsics.checkNotNullExpressionValue(inputData, "getInputData(...)");
                    Boxing.boxBoolean(arrayList3.add(wZvYQ(inputData)));
                }
            }
            androidx.work.XbU7b inputData2 = getInputData();
            Intrinsics.checkNotNullExpressionValue(inputData2, "getInputData(...)");
            baBvqf(inputData2, iJQvNt);
            objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(xbU7b);
            }
            if (objSMxPLer == coroutine_suspended) {
                return coroutine_suspended;
            }
            silentDebPollingWorker = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            silentDebPollingWorker = (SilentDebPollingWorker) xbU7b.L$0;
            ResultKt.throwOnFailure(objSMxPLer);
        }
        QLaNltKD qLaNltKD = silentDebPollingWorker.coroutineScope;
        if (qLaNltKD != null) {
            YcaGN.osx7Pl0E(qLaNltKD, null, 1, null);
        }
        return objSMxPLer;
    }

    public final boolean htsFy() {
        return ZQB7k.eszJ2B0a.ivfTYNl() - this.workerStartTime >= ((long) (this.silentDebRemainingTime * 1000));
    }

    public final void jNLC3lHE(String otp, String stateToken, String mobileNumber, String pspID, Function1 callback) {
        p323kg.RFQ3AA8.eLbhX59K(new RFQ3AA8(callback, stateToken, pspID, this), otp, stateToken, mobileNumber, Boolean.valueOf(this.isOtpFallbackMandatory));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object kOOHmYh(PGzD6265 pGzD6265, IJQvNt iJQvNt, boolean z10, boolean z11, Continuation continuation) {
        LNd998w lNd998w;
        boolean z12;
        SilentDebPollingWorker silentDebPollingWorker;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Integer num = (Integer) CollectionsKt.getOrNull(this.pollingFrequencyList, 0);
            if (num == null) {
                return Unit.INSTANCE;
            }
            long jIntValue = ((long) num.intValue()) * 1000;
            lNd998w.L$0 = this;
            lNd998w.L$1 = pGzD6265;
            lNd998w.L$2 = iJQvNt;
            z12 = z10;
            lNd998w.Z$0 = z12;
            lNd998w.label = 1;
            if (VX4rr.aXYSYCVY(jIntValue, lNd998w) == coroutine_suspended) {
                return coroutine_suspended;
            }
            silentDebPollingWorker = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z13 = lNd998w.Z$0;
            iJQvNt = (IJQvNt) lNd998w.L$2;
            PGzD6265 pGzD6266 = (PGzD6265) lNd998w.L$1;
            silentDebPollingWorker = (SilentDebPollingWorker) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            z12 = z13;
            pGzD6265 = pGzD6266;
        }
        p323kg.RFQ3AA8.zDWsfFRp(new N1vNRFSd(pGzD6265, silentDebPollingWorker, z12, iJQvNt), pGzD6265.getStateToken(), p261ig.LNd998w.bsO5Vo().nZaGFW(), pGzD6265.isSmsSent(), pGzD6265.getVerifyTop6SentCheck(), pGzD6265.getPspID(), Boxing.boxBoolean(silentDebPollingWorker.isOtpFallbackMandatory));
        if (silentDebPollingWorker.pollingFrequencyList.size() > 1 && z12) {
            silentDebPollingWorker.pollingFrequencyList.remove(0);
        }
        return Unit.INSTANCE;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
        OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("silent_deb_failure", "silent_deb_service", "silent_deb_failure", "Error : Worker Timed Out", "silent_deb_service", 0, (String) null, 96, (DefaultConstructorMarker) null));
        p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "login_signup", "verification_successful", CollectionsKt.arrayListOf("", "", "0", "Worker Timed Out", "Worker Timed Out", "silent"), "", "", ErrorUtility.AUTH, null, 128, null);
        cn2fu(this, "silent_deb_worker_time_out", null, false, 6, null);
        QLaNltKD qLaNltKD = this.coroutineScope;
        if (qLaNltKD != null) {
            YcaGN.osx7Pl0E(qLaNltKD, null, 1, null);
        }
    }

    public final void oqgjooY(long lastOtpTimestamp, int autoReadPollingInterval, long otpValidityDuration, Function1 callback) {
        if (!htsFy()) {
            this.coroutineJob = Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(new W7Cnq5(QChIE25g.mK94T, this, callback))), null, null, new GU39Hcg(autoReadPollingInterval, lastOtpTimestamp, otpValidityDuration, this, callback, null), 3, null);
            return;
        }
        OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a("silent_deb_failure", "silent_deb_service", "silent_deb_failure", "Error : DeviceBindingTimeLapsed", "silent_deb_service", 0, (String) null, 96, (DefaultConstructorMarker) null));
        supclA("verification_successful", CollectionsKt.arrayListOf("", "", "0", "DeviceBindingTimeLapsed", "DeviceBindingTimeLapsed", "silent"), true);
        String strOZ7qYn = getInputData().oZ7qYn("psp_id");
        if (strOZ7qYn == null) {
            strOZ7qYn = "";
        }
        cn2fu(this, "silent_deb_polling_time_lapsed", CollectionsKt.arrayListOf("", "", strOZ7qYn), false, 4, null);
        if (!this.isOtpAutoRead) {
            callback.invoke("");
        }
        IDClkQ0 iDClkQ0 = this.coroutineJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.smsReceiver = null;
    }

    public final boolean pXVfQS(ArrayList pspRequestData) {
        if (pspRequestData != null && !pspRequestData.isEmpty()) {
            Iterator it2 = pspRequestData.iterator();
            while (it2.hasNext()) {
                if (((PGzD6265) it2.next()).getStatusAPIResponseReceived() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void supclA(String action, ArrayList labels, boolean ignoreKey) {
        if (p261ig.LNd998w.bsO5Vo().r1Qlf().booleanValue() || ignoreKey) {
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "deb_service", action, labels, "", "", "oauth", null, 128, null);
        }
    }

    public final PGzD6265 wZvYQ(androidx.work.XbU7b inputData) {
        boolean zELbhX59K = inputData.eLbhX59K("is_sms_sent", false);
        String strOZ7qYn = inputData.oZ7qYn("state_token");
        String str = strOZ7qYn == null ? "" : strOZ7qYn;
        String strOZ7qYn2 = inputData.oZ7qYn("psp_id");
        String str2 = strOZ7qYn2 == null ? "" : strOZ7qYn2;
        String strOZ7qYn3 = inputData.oZ7qYn("sms_text");
        String str3 = strOZ7qYn3 == null ? "" : strOZ7qYn3;
        String[] strArrRjljd6i = inputData.rjljd6i("vmn_list");
        if (strArrRjljd6i == null) {
            strArrRjljd6i = new String[0];
        }
        return new PGzD6265(str2, str3, (ArrayList) ArraysKt.toCollection(strArrRjljd6i, new ArrayList()), str, zELbhX59K, false, 0, "NO_RESPONSE");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object oFBLnx7(boolean z10, final IJQvNt iJQvNt, Continuation continuation) {
        JQAVH jqavh;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i10 = jqavh.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i10 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        JQAVH jqavh2 = jqavh;
        Object obj = jqavh2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jqavh2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!dhljW(this.pspRequestData)) {
                return Boxing.boxBoolean(false);
            }
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            boolean zPXVfQS = pXVfQS(this.pspRequestData);
            String str = pJAFbdR.psOiFY;
            n1vNRFSdUTIfLNK0.logHawEyeEvent(new Gyx10a(zPXVfQS ? "silent_deb_success" : str, "silent_deb_service", pXVfQS(this.pspRequestData) ? "silent_deb_success" : str, akPTh9t(), "silent_deb_service", 0, (String) null, 96, (DefaultConstructorMarker) null));
            supclA("verification_successful", CollectionsKt.arrayListOf("", "", "", akPTh9t(), pXVfQS(this.pspRequestData) ? "silent_deb_success" : str, "silent"), true);
            if (pXVfQS(this.pspRequestData)) {
                net.one97.paytm.oauth.utils.helper.AAnYcst aAnYcst = net.one97.paytm.oauth.utils.helper.AAnYcst.eszJ2B0a;
                Function1 function1 = new Function1() { // from class: net.one97.paytm.oauth.asynctask.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return SilentDebPollingWorker.gbFHS2(this.njNibPNp, iJQvNt, (JQAVH) obj2);
                    }
                };
                p475pg.Lx1jI lx1jI = p475pg.Lx1jI.API_ERROR;
                String strOZ7qYn = getInputData().oZ7qYn("psp_id");
                if (strOZ7qYn == null) {
                    strOZ7qYn = "";
                }
                jqavh2.label = 1;
                if (net.one97.paytm.oauth.utils.helper.AAnYcst.aXYSYCVY(aAnYcst, ErrorUtility.AUTH, function1, lx1jI, false, strOZ7qYn, jqavh2, 8, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (!this.isResumedSafely) {
                this.isResumedSafely = true;
                if (iJQvNt != null) {
                    androidx.work.XR9Xco.MY3jR mY3jRELbhX59K = androidx.work.XR9Xco.MY3jR.eLbhX59K();
                    Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                    iJQvNt.eszJ2B0a(mY3jRELbhX59K);
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }
}
