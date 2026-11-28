package net.one97.paytm.local.notification;

import Ac.HicDZW;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.XR9Xco;
import com.google.gson.Gson;
import com.paytm.taskpilot.Task;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/local/notification/InAppWorker;", "Lcom/paytm/taskpilot/Task;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/XR9Xco$MY3jR;", "doTask", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onTimeout", "()V", "Lnet/one97/paytm/local/notification/LNd998w;", "payloadMeta", "", "fk0tr", "(Lnet/one97/paytm/local/notification/LNd998w;)Z", "eszJ2B0a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "aXYSYCVY", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InAppWorker extends Task {
    public static final int ivfTYNl = 0;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int eLbhX59K = 8;
    public static final String zDWsfFRp = "key_inapp_notification_type";
    public static final int osx7Pl0E = 1;
    public static final String dUI84 = "key_inapp_notification_payload";
    public static final String oZ7qYn = "key_inapp_last_ts_payload";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InAppWorker.this.doTask(this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.local.notification.InAppWorker$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return InAppWorker.dUI84;
        }

        public final int eLbhX59K() {
            return InAppWorker.osx7Pl0E;
        }

        public final String eszJ2B0a() {
            return InAppWorker.oZ7qYn;
        }

        public final int ivfTYNl() {
            return InAppWorker.ivfTYNl;
        }

        public final String zDWsfFRp() {
            return InAppWorker.zDWsfFRp;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppWorker(Context context, WorkerParameters workerParams) {
        super(context, workerParams);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        this.context = context;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, net.one97.paytm.local.notification.RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.Object] */
    @Override // com.paytm.taskpilot.Task
    public Object doTask(Continuation continuation) {
        AAnYcst aAnYcst;
        InAppWorker inAppWorker;
        Map<String, LNd998w> map;
        Map<String, LNd998w> map2;
        Map<String, LNd998w> map3;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object objZPJpxWz = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objZPJpxWz);
                net.one97.paytm.local.notification.AAnYcst aAnYcst2 = net.one97.paytm.local.notification.AAnYcst.eszJ2B0a;
                aAnYcst2.ivfTYNl();
                Objects.toString(Thread.currentThread());
                boolean zMK94T = GTMLoader.pGHyP().mK94T("inapp_enabled", false);
                aAnYcst2.ivfTYNl();
                if (!zMK94T) {
                    Reflection.getOrCreateKotlinClass(InAppWorker.class).getSimpleName();
                    XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
                    Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
                    return mY3jRELbhX59K;
                }
                if (getInputData().zDWsfFRp(zDWsfFRp, ivfTYNl) == osx7Pl0E) {
                    aAnYcst2.ivfTYNl();
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? Q1ORKN = aAnYcst2.q1ORKN(this.context);
                    objectRef.element = Q1ORKN;
                    if (Q1ORKN == 0) {
                        XR9Xco.MY3jR mY3jRELbhX59K2 = XR9Xco.MY3jR.eLbhX59K();
                        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K2, "success(...)");
                        return mY3jRELbhX59K2;
                    }
                    Map mapIvfTYNl = getInputData().ivfTYNl();
                    Object orDefault = mapIvfTYNl != null ? mapIvfTYNl.getOrDefault(dUI84, "") : null;
                    Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type kotlin.String");
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = new Gson().fromJson((String) orDefault, LNd998w.class);
                    Ref.LongRef longRef = new Ref.LongRef();
                    Map mapIvfTYNl2 = getInputData().ivfTYNl();
                    Object orDefault2 = mapIvfTYNl2 != null ? mapIvfTYNl2.getOrDefault(oZ7qYn, Boxing.boxInt(0)) : null;
                    Intrinsics.checkNotNull(orDefault2, "null cannot be cast to non-null type kotlin.Long");
                    longRef.element = ((Long) orDefault2).longValue();
                    aAnYcst2.ivfTYNl();
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) objectRef.element;
                    if (rfq3aa8 != null && (map = rfq3aa8.getMap()) != null) {
                        for (Map.Entry<String, LNd998w> entry : map.entrySet()) {
                            net.one97.paytm.local.notification.AAnYcst aAnYcst3 = net.one97.paytm.local.notification.AAnYcst.eszJ2B0a;
                            aAnYcst3.ivfTYNl();
                            String key = entry.getKey();
                            RFQ3AA8 rfq3aa9 = (RFQ3AA8) objectRef.element;
                            if (rfq3aa9 != null && (map2 = rfq3aa9.getMap()) != null) {
                                Boxing.boxInt(map2.size());
                            }
                            Objects.toString(key);
                            LNd998w value = entry.getValue();
                            if (value != null && value.getMId().equals(((LNd998w) objectRef2.element).getMId())) {
                                if (fk0tr(value)) {
                                    aAnYcst3.ivfTYNl();
                                    XR9Xco.MY3jR mY3jRELbhX59K3 = XR9Xco.MY3jR.eLbhX59K();
                                    Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K3, "success(...)");
                                    return mY3jRELbhX59K3;
                                }
                                Context context = this.context;
                                T element = objectRef2.element;
                                Intrinsics.checkNotNullExpressionValue(element, "element");
                                aAnYcst3.qLLw0g(context, (LNd998w) element, longRef.element, entry.getKey());
                            }
                        }
                    }
                    net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.ivfTYNl();
                } else {
                    Context context2 = this.context;
                    aAnYcst.L$0 = this;
                    aAnYcst.label = 1;
                    objZPJpxWz = aAnYcst2.zPJpxWz(context2, aAnYcst);
                    if (objZPJpxWz == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    inAppWorker = this;
                }
                XR9Xco.MY3jR mY3jRELbhX59K4 = XR9Xco.MY3jR.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K4, "success(...)");
                return mY3jRELbhX59K4;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            inAppWorker = (InAppWorker) aAnYcst.L$0;
            ResultKt.throwOnFailure(objZPJpxWz);
            RFQ3AA8 rfq3aa10 = (RFQ3AA8) objZPJpxWz;
            if (rfq3aa10 != null && (map3 = rfq3aa10.getMap()) != null) {
                for (Map.Entry<String, LNd998w> entry2 : map3.entrySet()) {
                    C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(inAppWorker.context);
                    aAnYcstEszJ2B0a.oZ7qYn("inapp_" + ((Object) entry2.getKey()) + "count", false);
                    aAnYcstEszJ2B0a.oZ7qYn("inapp_exit" + ((Object) entry2.getKey()) + "counter", false);
                }
            }
            net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.oZ7qYn(inAppWorker.context, rfq3aa10);
        } catch (Exception e10) {
            net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.ivfTYNl();
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
            e10.getMessage();
        }
        XR9Xco.MY3jR mY3jRELbhX59K5 = XR9Xco.MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K5, "success(...)");
        return mY3jRELbhX59K5;
    }

    public final boolean fk0tr(LNd998w payloadMeta) {
        MY3jR doNotDisturb = payloadMeta.getDoNotDisturb();
        boolean z10 = false;
        if (doNotDisturb != null) {
            Date time = Calendar.getInstance().getTime();
            Calendar calendar = Calendar.getInstance();
            calendar.set(11, doNotDisturb.getDndStart());
            calendar.set(12, 0);
            calendar.set(13, 0);
            Date time2 = calendar.getTime();
            boolean zMK94T = GTMLoader.pGHyP().mK94T("inapp_debug_use_seconds", false);
            if (zMK94T) {
                calendar.add(13, doNotDisturb.getDndPeriod());
            } else {
                calendar.add(10, doNotDisturb.getDndPeriod());
            }
            Date time3 = calendar.getTime();
            net.one97.paytm.local.notification.AAnYcst aAnYcst = net.one97.paytm.local.notification.AAnYcst.eszJ2B0a;
            aAnYcst.ivfTYNl();
            Objects.toString(time);
            aAnYcst.ivfTYNl();
            Objects.toString(time2);
            aAnYcst.ivfTYNl();
            Objects.toString(time3);
            if (time.after(time2) && time.before(time3)) {
                Map mapIvfTYNl = getInputData().ivfTYNl();
                Object orDefault = mapIvfTYNl != null ? mapIvfTYNl.getOrDefault(oZ7qYn, 0) : null;
                Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) orDefault).longValue();
                long time4 = (time3.getTime() - time.getTime()) / ((long) 1000);
                if (!zMK94T) {
                    time4 /= (long) 3600;
                }
                long j10 = time4;
                aAnYcst.ivfTYNl();
                if (j10 > 0) {
                    aAnYcst.uYRSwDm(payloadMeta, jLongValue, j10, this.context);
                    z10 = true;
                }
            }
        }
        net.one97.paytm.local.notification.AAnYcst.eszJ2B0a.ivfTYNl();
        return z10;
    }

    @Override // com.paytm.taskpilot.BaseTask
    public void onTimeout() {
    }
}
