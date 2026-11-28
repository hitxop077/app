package net.one97.paytm.local.notification;

import Ac.HicDZW;
import android.content.Context;
import android.os.Bundle;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.notification.fcm.PaytmNotificationService;
import com.paytm.notification.models.PushMessage;
import com.paytm.taskpilot.JQAVH;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.referral.utility.GU39Hcg;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.CPitRVD;
import net.one97.storefront.utils.SFGsonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static boolean uTIfLNK0;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final String aXYSYCVY = "inapp_config_url";
    public static final String eLbhX59K = "InAppNotificationManager";
    public static final String zDWsfFRp = "in_app_notification_model";
    public static final String ivfTYNl = "in_app_notification_model_qabuild";
    public static final String osx7Pl0E = "notification";
    public static final String dUI84 = "self";
    public static final String oZ7qYn = "inapp_enabled";
    public static final String rjljd6i = "inapp_model_ttl";
    public static final String zPJpxWz = "inapp_repeat_interval";
    public static final String qLLw0g = "inapp_sync_allowed";
    public static final String q1ORKN = "inapp_debug_use_seconds";
    public static final int uYRSwDm = 8;

    /* JADX INFO: renamed from: net.one97.paytm.local.notification.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1646AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1646AAnYcst(Context context, Continuation<? super C1646AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1646AAnYcst(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.local.notification.RFQ3AA8 rfq3aa8Q1ORKN = AAnYcst.eszJ2B0a.q1ORKN(this.$context);
            if (rfq3aa8Q1ORKN != null) {
                Context context = this.$context;
                C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(context);
                for (String str : rfq3aa8Q1ORKN.getMap().keySet()) {
                    aAnYcstEszJ2B0a.oZ7qYn("inapp_" + str + "count", false);
                    aAnYcstEszJ2B0a.oZ7qYn("inapp_exit" + str + "counter", false);
                }
                AAnYcst.eszJ2B0a.oZ7qYn(context, rfq3aa8Q1ORKN);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1646AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation njNibPNp;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public LNd998w(Continuation continuation, Ref.ObjectRef objectRef) {
            this.njNibPNp = continuation;
            this.vo5p9AUA = objectRef;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Continuation continuation = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(this.vo5p9AUA.element));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof net.one97.paytm.local.notification.RFQ3AA8) {
                ((net.one97.paytm.local.notification.RFQ3AA8) iJRPaytmDataModel).setLastDownloadedTs(System.currentTimeMillis());
                this.vo5p9AUA.element = iJRPaytmDataModel;
                this.njNibPNp.resumeWith(Result.m429constructorimpl(iJRPaytmDataModel));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextElement implements QChIE25g {
        public MY3jR(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            AAnYcst.eszJ2B0a.ivfTYNl();
            th2.getLocalizedMessage();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AbstractCoroutineContextElement implements QChIE25g {
        public N1vNRFSd(QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            th2.getMessage();
            HicDZW.zDWsfFRp(new Exception("InAppWorker: ", th2));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
                AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                boolean zMK94T = gTMLoaderPGHyP.mK94T(aAnYcst.eLbhX59K(), false);
                Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = GTMLoader.pGHyP().r5PETn(aAnYcst.zDWsfFRp(), 1296000L);
                aAnYcst.ivfTYNl();
                aAnYcst.rjljd6i();
                if (aAnYcst.rjljd6i() || !zMK94T) {
                    aAnYcst.ivfTYNl();
                    return Unit.INSTANCE;
                }
                aAnYcst.oyaOvpOs(true);
                net.one97.paytm.local.notification.RFQ3AA8 rfq3aa8Q1ORKN = aAnYcst.q1ORKN(this.$context);
                if (rfq3aa8Q1ORKN != null && System.currentTimeMillis() - rfq3aa8Q1ORKN.getLastDownloadedTs() < longRef.element * ((long) 1000)) {
                    aAnYcst.ivfTYNl();
                    return Unit.INSTANCE;
                }
                Context context = this.$context;
                this.label = 1;
                obj = aAnYcst.zPJpxWz(context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AAnYcst.eszJ2B0a.oZ7qYn(this.$context, (net.one97.paytm.local.notification.RFQ3AA8) obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements PaytmNotificationService.AAnYcst {
        @Override // com.paytm.notification.fcm.PaytmNotificationService.AAnYcst
        public boolean eszJ2B0a(PushMessage pushMessage, int i10) {
            Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ long $initialDelay;
        final /* synthetic */ long $lastInvokedTs;
        final /* synthetic */ net.one97.paytm.local.notification.LNd998w $payload;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(long j10, net.one97.paytm.local.notification.LNd998w lNd998w, long j11, Context context, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$lastInvokedTs = j10;
            this.$payload = lNd998w;
            this.$initialDelay = j11;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XbU7b(this.$lastInvokedTs, this.$payload, this.$initialDelay, this.$context, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:25:0x010a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            JQAVH jqavhEszJ2B0a;
            p437o7.MY3jR.C2138MY3jR c2138MY3jR;
            p437o7.MY3jR.C2138MY3jR c2138MY3jR2;
            JQAVH jqavh;
            p437o7.MY3jR.C2138MY3jR c2138MY3jR3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.work.XbU7b.MY3jR mY3jR = new androidx.work.XbU7b.MY3jR();
                InAppWorker.Companion mY3jR2 = InAppWorker.INSTANCE;
                p437o7.MY3jR.C2138MY3jR c2138MY3jRAXYSYCVY = new p437o7.MY3jR.C2138MY3jR(InAppWorker.class).rJCQt16(mY3jR.rjljd6i(mY3jR2.zDWsfFRp(), mY3jR2.eLbhX59K()).zPJpxWz(mY3jR2.eszJ2B0a(), this.$lastInvokedTs).q1ORKN(mY3jR2.aXYSYCVY(), new Gson().toJson(this.$payload)).eszJ2B0a()).mTWLV(this.$initialDelay, AAnYcst.eszJ2B0a.osx7Pl0E()).eszJ2B0a("InAppNotification_Event").eszJ2B0a(this.$payload.getMId()).aXYSYCVY();
                jqavhEszJ2B0a = JQAVH.eszJ2B0a.eszJ2B0a(this.$context);
                kh5243.N1vNRFSd result = jqavhEszJ2B0a.zDWsfFRp(this.$payload.getMId()).getResult();
                Intrinsics.checkNotNullExpressionValue(result, "result");
                this.L$0 = c2138MY3jRAXYSYCVY;
                this.L$1 = jqavhEszJ2B0a;
                this.label = 1;
                Object objEszJ2B0a = androidx.concurrent.futures.N1vNRFSd.eszJ2B0a(result, this);
                if (objEszJ2B0a != coroutine_suspended) {
                    c2138MY3jR = c2138MY3jRAXYSYCVY;
                    obj = objEszJ2B0a;
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                jqavhEszJ2B0a = (JQAVH) this.L$1;
                c2138MY3jR = (p437o7.MY3jR.C2138MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 == 2) {
                    jqavhEszJ2B0a = (JQAVH) this.L$1;
                    c2138MY3jR2 = (p437o7.MY3jR.C2138MY3jR) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (((UUID) obj) != null) {
                        kh5243.N1vNRFSd result2 = jqavhEszJ2B0a.eLbhX59K(this.$payload.getMId()).getResult();
                        Intrinsics.checkNotNullExpressionValue(result2, "result");
                        this.L$0 = c2138MY3jR2;
                        this.L$1 = jqavhEszJ2B0a;
                        this.label = 3;
                        obj = androidx.concurrent.futures.N1vNRFSd.eszJ2B0a(result2, this);
                        if (obj != coroutine_suspended) {
                            jqavh = jqavhEszJ2B0a;
                            c2138MY3jR3 = c2138MY3jR2;
                        }
                        return coroutine_suspended;
                    }
                    jqavhEszJ2B0a.osx7Pl0E(p376m7.MY3jR.INAPP_CONFIG_EVENT, p345l7.MY3jR.PARALLEL, c2138MY3jR2);
                    return Unit.INSTANCE;
                }
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jqavh = (JQAVH) this.L$1;
                c2138MY3jR3 = (p437o7.MY3jR.C2138MY3jR) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Intrinsics.checkNotNullExpressionValue(obj, "result.await()");
            c2138MY3jR2 = c2138MY3jR3;
            jqavhEszJ2B0a = jqavh;
            jqavhEszJ2B0a.osx7Pl0E(p376m7.MY3jR.INAPP_CONFIG_EVENT, p345l7.MY3jR.PARALLEL, c2138MY3jR2);
            return Unit.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(obj, "result.await()");
            String mId = this.$payload.getMId();
            this.L$0 = c2138MY3jR;
            this.L$1 = jqavhEszJ2B0a;
            this.label = 2;
            obj = jqavhEszJ2B0a.rjljd6i(mId, this);
            if (obj != coroutine_suspended) {
                c2138MY3jR2 = c2138MY3jR;
                if (((UUID) obj) != null) {
                    kh5243.N1vNRFSd result3 = jqavhEszJ2B0a.eLbhX59K(this.$payload.getMId()).getResult();
                    Intrinsics.checkNotNullExpressionValue(result3, "result");
                    this.L$0 = c2138MY3jR2;
                    this.L$1 = jqavhEszJ2B0a;
                    this.label = 3;
                    obj = androidx.concurrent.futures.N1vNRFSd.eszJ2B0a(result3, this);
                    if (obj != coroutine_suspended) {
                        jqavh = jqavhEszJ2B0a;
                        c2138MY3jR3 = c2138MY3jR2;
                        Intrinsics.checkNotNullExpressionValue(obj, "result.await()");
                        c2138MY3jR2 = c2138MY3jR3;
                        jqavhEszJ2B0a = jqavh;
                    }
                }
                jqavhEszJ2B0a.osx7Pl0E(p376m7.MY3jR.INAPP_CONFIG_EVENT, p345l7.MY3jR.PARALLEL, c2138MY3jR2);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Pair aXYSYCVY(Context context, String str, net.one97.paytm.local.notification.LNd998w lNd998w, String str2) {
        String title;
        String subtitle;
        Pair pair = new Pair(Boolean.FALSE, null);
        try {
            if (Intrinsics.areEqual(str, dUI84)) {
                if (!lNd998w.getShowForLoggedin() && p497q7.LNd998w.iQPti(context)) {
                    return pair;
                }
                if (!lNd998w.getShowForNonLoggedIn() && !p497q7.LNd998w.iQPti(context)) {
                    return pair;
                }
                CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
                long jRtsRj = mY3jR.eszJ2B0a(context).rtsRj("last_login_ts", 0L, true);
                lNd998w.getDontShowAfterSingleLogin();
                if (lNd998w.getDontShowAfterSingleLogin() && jRtsRj != 0 && !p497q7.LNd998w.iQPti(context)) {
                    return pair;
                }
                C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(context);
                String str3 = "inapp_" + str2 + "count";
                int iJAM6dcNA = C6.AAnYcst.jAM6dcNA(aAnYcstEszJ2B0a, str3, 0, false, 4, null);
                String str4 = "inapp_exit" + str2 + "counter";
                int iJAM6dcNA2 = C6.AAnYcst.jAM6dcNA(aAnYcstEszJ2B0a, str4, 0, false, 4, null);
                int size = iJAM6dcNA2 >= lNd998w.getMessages().size() ? lNd998w.getMessages().size() - 1 : iJAM6dcNA2;
                net.one97.paytm.local.notification.N1vNRFSd n1vNRFSd = new net.one97.paytm.local.notification.N1vNRFSd();
                n1vNRFSd.setMId(lNd998w.getMId());
                net.one97.paytm.local.notification.XbU7b xbU7b = (net.one97.paytm.local.notification.XbU7b) CollectionsKt.getOrNull(lNd998w.getMessages(), size);
                String str5 = "";
                if (xbU7b == null || (title = xbU7b.getTitle()) == null) {
                    title = "";
                }
                n1vNRFSd.setMTitle(title);
                net.one97.paytm.local.notification.XbU7b xbU7b2 = (net.one97.paytm.local.notification.XbU7b) CollectionsKt.getOrNull(lNd998w.getMessages(), size);
                if (xbU7b2 != null && (subtitle = xbU7b2.getSubtitle()) != null) {
                    str5 = subtitle;
                }
                n1vNRFSd.setMDescription(str5);
                n1vNRFSd.setMUrl(lNd998w.getMUrl());
                n1vNRFSd.setMScreenName(lNd998w.getMScreenName());
                if (iJAM6dcNA >= lNd998w.getRemindAfterMin().size() - 1) {
                    aAnYcstEszJ2B0a.eTQUrp(str3, lNd998w.getRemindAfterMin().size() - 1, false);
                } else {
                    aAnYcstEszJ2B0a.eTQUrp(str3, iJAM6dcNA + 1, false);
                }
                aAnYcstEszJ2B0a.eTQUrp(str4, iJAM6dcNA2 + 1, false);
                return new Pair(Boolean.TRUE, n1vNRFSd);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return pair;
    }

    public final synchronized void bsO5Vo(Context context, net.one97.paytm.local.notification.RFQ3AA8 model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(zDWsfFRp, 0);
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                try {
                    objectOutputStream.writeObject(model);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(objectOutputStream, null);
                    CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(objectOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, th4);
                    throw th5;
                }
            }
        } catch (Exception unused) {
        } catch (NoClassDefFoundError e10) {
            if (!StringsKt.equals("release", "qabuild", true)) {
                throw e10;
            }
            sMxPLer(context, model);
        }
    }

    public final void dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(context, null), 3, null);
    }

    public final String eLbhX59K() {
        return oZ7qYn;
    }

    public final void eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (p497q7.LNd998w.iQPti(context)) {
            return;
        }
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(new MY3jR(QChIE25g.mK94T))), null, null, new C1646AAnYcst(context, null), 3, null);
    }

    public final String ivfTYNl() {
        return eLbhX59K;
    }

    public final void jAM6dcNA(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HashMap map = new HashMap();
        map.put("event_category", "local_notification");
        map.put("screenName", bundle.getString("screen_name", "local_notification"));
        map.put("event_action", "local_notification_opened");
        map.put("event_label", bundle.getString("payload_id", ""));
        map.put("event_label2", p497q7.Lx1jI.dhljW(context));
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, context);
    }

    public final void mTWLV(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HashMap map = new HashMap();
        map.put("event_category", "local_notification");
        map.put("screenName", bundle.getString("screen_name", "local_notification"));
        map.put("event_action", "local_notification_cancelled");
        map.put("event_label", bundle.getString("payload_id", ""));
        map.put("event_label2", p497q7.Lx1jI.dhljW(context));
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, context);
    }

    public final void n84TFkA9(Context context, net.one97.paytm.local.notification.N1vNRFSd n1vNRFSd) throws JSONException {
        Bundle bundle = new Bundle();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("url", n1vNRFSd.getMUrl());
        jSONObject5.put("is_local_push", true);
        jSONObject2.put("push_id", System.currentTimeMillis());
        jSONObject.put("context", jSONObject2);
        jSONObject3.put("type", "push");
        jSONObject3.put("title", n1vNRFSd.getMTitle());
        jSONObject3.put(ScanNPayPaymentsConstants.BODY, n1vNRFSd.getMDescription());
        jSONObject4.put("content", jSONObject3);
        jSONObject4.put("extra", jSONObject5);
        jSONObject.put("notification", jSONObject4);
        bundle.putString("provider", "paytm");
        bundle.putString("payload", jSONObject.toString());
        PaytmNotificationService.INSTANCE.eszJ2B0a(context, new RemoteMessage(bundle), new W7Cnq5());
        n1vNRFSd.getMId();
    }

    public final void oZ7qYn(Context context, net.one97.paytm.local.notification.RFQ3AA8 rfq3aa8) {
        Map<String, net.one97.paytm.local.notification.LNd998w> map;
        Context context2;
        Long l10;
        Long l11;
        Intrinsics.checkNotNullParameter(context, "context");
        if (rfq3aa8 != null) {
            bsO5Vo(context, rfq3aa8);
            if (rfq3aa8.getMap() != null && (map = rfq3aa8.getMap()) != null) {
                Iterator<Map.Entry<String, net.one97.paytm.local.notification.LNd998w>> it2 = map.entrySet().iterator();
                while (it2.hasNext()) {
                    net.one97.paytm.local.notification.LNd998w value = it2.next().getValue();
                    if (value != null) {
                        value.getMId();
                        if (!GU39Hcg.eszJ2B0a(context, value.getMMinimumAppVersion())) {
                            value.getMMinimumAppVersion();
                        } else if (!value.getRemindAfterMin().isEmpty()) {
                            AAnYcst aAnYcst = eszJ2B0a;
                            ArrayList<Long> remindAfterMin = value.getRemindAfterMin();
                            long jLongValue = 15;
                            long jLongValue2 = (remindAfterMin == null || (l11 = (Long) CollectionsKt.getOrNull(remindAfterMin, 0)) == null) ? 15L : l11.longValue();
                            ArrayList<Long> remindAfterMin2 = value.getRemindAfterMin();
                            if (remindAfterMin2 != null && (l10 = (Long) CollectionsKt.getOrNull(remindAfterMin2, 0)) != null) {
                                jLongValue = l10.longValue();
                            }
                            context2 = context;
                            aAnYcst.uYRSwDm(value, jLongValue2, jLongValue, context2);
                            Bundle bundle = new Bundle();
                            bundle.putString("payload_id", value.getMId());
                            bundle.putString("screen_name", value.getMScreenName());
                            aAnYcst.rtsRj(context2, bundle, true);
                        }
                        context2 = context;
                    } else {
                        context2 = context;
                    }
                    context = context2;
                }
            }
        }
        yxejkub(context);
    }

    public final TimeUnit osx7Pl0E() {
        return GTMLoader.pGHyP().mK94T(q1ORKN, false) ? TimeUnit.SECONDS : TimeUnit.MINUTES;
    }

    public final void oyaOvpOs(boolean z10) {
        uTIfLNK0 = z10;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0054  */
    /* JADX WARN: Code duplicated, block: B:38:0x0055 A[Catch: all -> 0x0028, TryCatch #6 {, blocks: (B:3:0x0001, B:5:0x0008, B:10:0x0024, B:41:0x0059, B:43:0x0065, B:35:0x0048, B:38:0x0055, B:31:0x0041, B:32:0x0044), top: B:57:0x0001 }] */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x002c: MOVE (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:45), block:B:16:0x002c */
    public final synchronized net.one97.paytm.local.notification.RFQ3AA8 q1ORKN(Context context) {
        net.one97.paytm.local.notification.RFQ3AA8 rfq3aa8;
        net.one97.paytm.local.notification.RFQ3AA8 rfq3aa8UTIfLNK0;
        Throwable th2;
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.local.notification.RFQ3AA8 rfq3aa9 = null;
        try {
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput(zDWsfFRp);
                try {
                    try {
                        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                        try {
                            Object object = objectInputStream.readObject();
                            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type net.one97.paytm.local.notification.InAppNotificationModel");
                            rfq3aa8UTIfLNK0 = (net.one97.paytm.local.notification.RFQ3AA8) object;
                            try {
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(objectInputStream, null);
                                CloseableKt.closeFinally(fileInputStreamOpenFileInput, null);
                                if (rfq3aa8UTIfLNK0 == null && StringsKt.equals("release", "qabuild", true)) {
                                    rfq3aa8UTIfLNK0 = uTIfLNK0(context);
                                    Objects.toString(rfq3aa8UTIfLNK0);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(objectInputStream, th2);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            throw th;
                        } catch (Throwable th7) {
                            CloseableKt.closeFinally(fileInputStreamOpenFileInput, th);
                            throw th7;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    throw th;
                }
            } catch (Exception unused) {
                rfq3aa9 = rfq3aa8;
                rfq3aa8UTIfLNK0 = rfq3aa9;
            } catch (NoClassDefFoundError e10) {
                e = e10;
                if (StringsKt.equals("release", "qabuild", true)) {
                    throw e;
                }
            }
        } catch (Exception unused2) {
            rfq3aa8UTIfLNK0 = rfq3aa9;
        } catch (NoClassDefFoundError e11) {
            rfq3aa8UTIfLNK0 = null;
            e = e11;
            if (StringsKt.equals("release", "qabuild", true)) {
                throw e;
            }
        }
        return rfq3aa8UTIfLNK0;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x006e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0179  */
    public final void qLLw0g(Context context, net.one97.paytm.local.notification.LNd998w lNd998w, long j10, String key) {
        long j11;
        long jLongValue;
        Long l10;
        long jLongValue2;
        Long l11;
        net.one97.paytm.local.notification.LNd998w payloadMeta = lNd998w;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(payloadMeta, "payloadMeta");
        Intrinsics.checkNotNullParameter(key, "key");
        payloadMeta.getMId();
        try {
            String str = "inapp_exit" + key + "counter";
            CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
            int iJAM6dcNA = C6.AAnYcst.jAM6dcNA(mY3jR.eszJ2B0a(context), str, 0, false, 4, null);
            long j12 = iJAM6dcNA;
            Long expireAfterTimes = payloadMeta.getExpireAfterTimes();
            if (j12 < (expireAfterTimes != null ? expireAfterTimes.longValue() : 0L)) {
                if (iJAM6dcNA <= 0) {
                    ArrayList<Long> remindAfterMin = payloadMeta.getRemindAfterMin();
                    if (remindAfterMin == null || (l11 = (Long) CollectionsKt.getOrNull(remindAfterMin, 0)) == null) {
                        jLongValue2 = 15;
                    } else {
                        jLongValue2 = l11.longValue();
                    }
                } else {
                    int iJAM6dcNA2 = C6.AAnYcst.jAM6dcNA(mY3jR.eszJ2B0a(context), "inapp_" + key + "count", 0, false, 4, null);
                    ArrayList<Long> remindAfterMin2 = payloadMeta.getRemindAfterMin();
                    if (remindAfterMin2 == null || (l10 = (Long) CollectionsKt.getOrNull(remindAfterMin2, iJAM6dcNA2)) == null) {
                        jLongValue2 = 15;
                    } else {
                        jLongValue2 = l10.longValue();
                    }
                }
                j11 = j10 + jLongValue2;
            } else {
                j11 = j10;
            }
            Long expireAfterTimes2 = payloadMeta.getExpireAfterTimes();
            if (j12 >= (expireAfterTimes2 != null ? expireAfterTimes2.longValue() : 0L)) {
                C6.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(context);
                aAnYcstEszJ2B0a.oZ7qYn("inapp_" + key + "count", false);
                aAnYcstEszJ2B0a.oZ7qYn(str, false);
                return;
            }
            List<String> mProviderVerticalList = payloadMeta.getMProviderVerticalList();
            if (mProviderVerticalList != null) {
                for (String str2 : mProviderVerticalList) {
                    AAnYcst aAnYcst = eszJ2B0a;
                    Pair pairAXYSYCVY = aAnYcst.aXYSYCVY(context, str2, payloadMeta, key);
                    boolean zBooleanValue = ((Boolean) pairAXYSYCVY.getFirst()).booleanValue();
                    net.one97.paytm.local.notification.N1vNRFSd n1vNRFSd = (net.one97.paytm.local.notification.N1vNRFSd) pairAXYSYCVY.getSecond();
                    if (n1vNRFSd == null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("payload_id", payloadMeta.getMId());
                        bundle.putString("screen_name", payloadMeta.getMScreenName());
                        aAnYcst.mTWLV(context, bundle);
                    } else {
                        String mEventType = payloadMeta.getMEventType();
                        if (mEventType == null || mEventType.length() == 0 || StringsKt.equals$default(payloadMeta.getMEventType(), osx7Pl0E, false, 2, null)) {
                            aAnYcst.n84TFkA9(context, n1vNRFSd);
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("payload_id", lNd998w.getMId());
                            bundle2.putString("screen_name", lNd998w.getMScreenName());
                            aAnYcst.rJCQt16(context, bundle2);
                        }
                    }
                    if (zBooleanValue) {
                        ArrayList<Long> remindAfterMin3 = lNd998w.getRemindAfterMin();
                        if (remindAfterMin3 != null) {
                            Long l12 = (Long) CollectionsKt.getOrNull(remindAfterMin3, C6.AAnYcst.jAM6dcNA(CPitRVD.eszJ2B0a.eszJ2B0a(context), "inapp_" + key + "count", 0, false, 4, null));
                            if (l12 != null) {
                                jLongValue = l12.longValue();
                            } else {
                                jLongValue = 15;
                            }
                        } else {
                            jLongValue = 15;
                        }
                        aAnYcst.uYRSwDm(lNd998w, j11, jLongValue, context);
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("payload_id", lNd998w.getMId());
                        bundle3.putString("screen_name", lNd998w.getMScreenName());
                        aAnYcst.rtsRj(context, bundle3, false);
                    } else {
                        j11 = j11;
                        C6.AAnYcst aAnYcstEszJ2B0a2 = CPitRVD.eszJ2B0a.eszJ2B0a(context);
                        aAnYcstEszJ2B0a2.oZ7qYn("inapp_" + key + "count", false);
                        aAnYcstEszJ2B0a2.oZ7qYn(str, false);
                    }
                    payloadMeta = lNd998w;
                    j11 = j11;
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        }
    }

    public final void rJCQt16(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HashMap map = new HashMap();
        map.put("event_category", "local_notification");
        map.put("screenName", bundle.getString("screen_name", "local_notification"));
        map.put("event_action", "local_notification_delivered");
        map.put("event_label", bundle.getString("payload_id", ""));
        map.put("event_label2", p497q7.Lx1jI.dhljW(context));
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, context);
    }

    public final boolean rjljd6i() {
        return uTIfLNK0;
    }

    public final void rtsRj(Context context, Bundle bundle, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        HashMap map = new HashMap();
        map.put("event_category", "local_notification");
        map.put("screenName", bundle.getString("screen_name", "local_notification"));
        map.put("event_action", "local_notification_set");
        map.put("event_label", bundle.getString("payload_id", ""));
        map.put("event_label2", p497q7.Lx1jI.dhljW(context));
        map.put("event_label3", String.valueOf(z10));
        net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, context);
    }

    public final void sMxPLer(Context context, net.one97.paytm.local.notification.RFQ3AA8 rfq3aa8) {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(ivfTYNl, 0);
            try {
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
                try {
                    objectOutputStream.writeObject(SFGsonUtils.INSTANCE.getMGson().toJson(rfq3aa8));
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(objectOutputStream, null);
                    CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(objectOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(fileOutputStreamOpenFileOutput, th4);
                    throw th5;
                }
            }
        } catch (Exception unused) {
        }
    }

    public final net.one97.paytm.local.notification.RFQ3AA8 uTIfLNK0(Context context) {
        Object objFromJson;
        Throwable th2;
        Object obj = null;
        try {
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput(ivfTYNl);
                try {
                    try {
                        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStreamOpenFileInput);
                        try {
                            Object object = objectInputStream.readObject();
                            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
                            objFromJson = SFGsonUtils.INSTANCE.getMGson().fromJson((String) object, (Class<Object>) net.one97.paytm.local.notification.RFQ3AA8.class);
                            try {
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(objectInputStream, null);
                                CloseableKt.closeFinally(fileInputStreamOpenFileInput, null);
                                return (net.one97.paytm.local.notification.RFQ3AA8) objFromJson;
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    CloseableKt.closeFinally(objectInputStream, th2);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            objFromJson = null;
                            th2 = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            throw th;
                        } catch (Throwable th7) {
                            CloseableKt.closeFinally(fileInputStreamOpenFileInput, th);
                            throw th7;
                        }
                    }
                } catch (Throwable th8) {
                    objFromJson = null;
                    th = th8;
                    throw th;
                }
            } catch (Exception unused) {
                objFromJson = obj;
            }
        } catch (Exception unused2) {
            obj = objFromJson;
            objFromJson = obj;
            return (net.one97.paytm.local.notification.RFQ3AA8) objFromJson;
        }
    }

    public final void uYRSwDm(net.one97.paytm.local.notification.LNd998w payload, long j10, long j11, Context context) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(context, "context");
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY().plus(new N1vNRFSd(QChIE25g.mK94T))), null, null, new XbU7b(j10, payload, j11, context, null), 3, null);
    }

    public final void yxejkub(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jR5PETn = GTMLoader.pGHyP().r5PETn(zPJpxWz, 604800L);
        if (GTMLoader.pGHyP().mK94T(qLLw0g, true)) {
            androidx.work.XbU7b.MY3jR mY3jR = new androidx.work.XbU7b.MY3jR();
            InAppWorker.Companion mY3jR2 = InAppWorker.INSTANCE;
            JQAVH.eszJ2B0a.eszJ2B0a(context).osx7Pl0E(p376m7.MY3jR.INAPP_CONFIG_REFRESH, p345l7.MY3jR.REPLACE, new p437o7.MY3jR.C2138MY3jR(InAppWorker.class).rJCQt16(mY3jR.rjljd6i(mY3jR2.zDWsfFRp(), mY3jR2.ivfTYNl()).eszJ2B0a()).mTWLV(jR5PETn, TimeUnit.SECONDS).eszJ2B0a("InAppNotification_Sync").aXYSYCVY());
        }
    }

    public final String zDWsfFRp() {
        return rjljd6i;
    }

    public final Object zPJpxWz(Context context, Continuation continuation) {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(aXYSYCVY, "https://paytm.com/growth/res/v1/notification.json");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        CJRCommonNetworkCall cJRCommonNetworkCallBuild = new CJRCommonNetworkCallBuilder().setContext(context).setUrl(strKHUok5hr).setType(CJRCommonNetworkCall.MethodType.GET).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setDefaultParamsNeeded(false).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setScreenName("SignInLocalNotification").setModel(new net.one97.paytm.local.notification.RFQ3AA8()).setPaytmCommonApiListener(new LNd998w(safeContinuation, objectRef)).build();
        Intrinsics.checkNotNullExpressionValue(cJRCommonNetworkCallBuild, "build(...)");
        cJRCommonNetworkCallBuild.performNetworkRequest();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
