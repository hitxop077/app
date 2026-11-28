package com.paytm.taskpilot.impl;

import android.content.Context;
import androidx.lifecycle.ZKBAd;
import androidx.work.EY5bX;
import androidx.work.IMpOqqn;
import androidx.work.PGzD6265;
import androidx.work.QLaNltKD;
import androidx.work.Qq2TyU2J;
import androidx.work.YcaGN;
import com.paytm.taskpilot.helper.TaskPilotHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p191g7.TaskConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI extends com.paytm.taskpilot.JQAVH {
    public static Lx1jI ivfTYNl;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public Context aXYSYCVY;
    public final String eLbhX59K;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[QLaNltKD.RFQ3AA8.values().length];
            try {
                iArr[QLaNltKD.RFQ3AA8.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QLaNltKD.RFQ3AA8.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QLaNltKD.RFQ3AA8.BLOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Lx1jI eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Lx1jI lx1jI = null;
            if (Lx1jI.ivfTYNl != null) {
                Lx1jI lx1jI2 = Lx1jI.ivfTYNl;
                if (lx1jI2 != null) {
                    return lx1jI2;
                }
                Intrinsics.throwUninitializedPropertyAccessException("instance");
                return null;
            }
            synchronized (this) {
                try {
                    if (Lx1jI.ivfTYNl != null) {
                        Lx1jI lx1jI3 = Lx1jI.ivfTYNl;
                        if (lx1jI3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("instance");
                        } else {
                            lx1jI = lx1jI3;
                        }
                    } else {
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        lx1jI = new Lx1jI(applicationContext);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return lx1jI;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.rjljd6i(null, this);
        }
    }

    public Lx1jI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.aXYSYCVY = context;
        this.eLbhX59K = "TaskPilotManagerImpl";
    }

    public static final Pair eImdmIyv(Lx1jI lx1jI, p345l7.MY3jR mY3jR, p376m7.MY3jR mY3jR2) {
        boolean zCeTXybVl = lx1jI.ceTXybVl(mY3jR, mY3jR2);
        Boolean boolValueOf = Boolean.valueOf(zCeTXybVl);
        if (!zCeTXybVl) {
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        mY3jR2.getUniqueName();
        return new Pair("job_enqueue_time", Long.valueOf(jCurrentTimeMillis));
    }

    public static final Unit eTQUrp(Lx1jI lx1jI, String str) {
        TaskPilotHelper taskPilotHelper = TaskPilotHelper.eszJ2B0a;
        Context applicationContext = lx1jI.aXYSYCVY.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        taskPilotHelper.rtsRj(applicationContext, str);
        return Unit.INSTANCE;
    }

    public static final Unit egsKh(p376m7.MY3jR mY3jR, o7.AAnYcst.MY3jR mY3jR2, p345l7.AAnYcst aAnYcst) {
        p222h7.AAnYcst aAnYcstEszJ2B0a = p222h7.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            aAnYcstEszJ2B0a.eszJ2B0a("blacklist", mY3jR.getUniqueName(), mY3jR.getVerticalId().name(), TaskPilotHelper.eszJ2B0a.rjljd6i(mY3jR2.osx7Pl0E()), f7.MY3jR.AAnYcst.PERIODIC.getValue(), aAnYcst.toString());
        }
        return Unit.INSTANCE;
    }

    public static final Unit fk0tr(p345l7.AAnYcst aAnYcst, Lx1jI lx1jI, p376m7.MY3jR mY3jR) {
        if (aAnYcst == p345l7.AAnYcst.REPLACE) {
            String str = lx1jI.eLbhX59K;
            mY3jR.getUniqueName();
            TaskPilotHelper taskPilotHelper = TaskPilotHelper.eszJ2B0a;
            Context applicationContext = lx1jI.aXYSYCVY.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            taskPilotHelper.jAM6dcNA(applicationContext, mY3jR.getUniqueName());
        }
        return Unit.INSTANCE;
    }

    public static final Pair gA0EO(Lx1jI lx1jI, p345l7.AAnYcst aAnYcst, p376m7.MY3jR mY3jR) {
        boolean zD3penA = lx1jI.d3penA(aAnYcst, mY3jR);
        Boolean boolValueOf = Boolean.valueOf(zD3penA);
        if (!zD3penA) {
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        mY3jR.getUniqueName();
        return new Pair("job_enqueue_time", Long.valueOf(jCurrentTimeMillis));
    }

    public static final Unit jdF33N(p376m7.MY3jR mY3jR, p437o7.MY3jR.C2138MY3jR c2138MY3jR, p345l7.MY3jR mY3jR2) {
        p222h7.AAnYcst aAnYcstEszJ2B0a = p222h7.MY3jR.eszJ2B0a.eszJ2B0a();
        if (aAnYcstEszJ2B0a != null) {
            aAnYcstEszJ2B0a.eszJ2B0a("blacklist-enqueue", mY3jR.getUniqueName(), mY3jR.getVerticalId().name(), TaskPilotHelper.eszJ2B0a.rjljd6i(c2138MY3jR.osx7Pl0E()), f7.MY3jR.AAnYcst.ONETIME.getValue(), mY3jR2.toString());
        }
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(Lx1jI lx1jI) {
        TaskPilotHelper taskPilotHelper = TaskPilotHelper.eszJ2B0a;
        Context applicationContext = lx1jI.aXYSYCVY.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        taskPilotHelper.eLbhX59K(applicationContext);
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(p376m7.MY3jR mY3jR, Lx1jI lx1jI) {
        for (p376m7.MY3jR mY3jR2 : p376m7.MY3jR.values()) {
            if (Intrinsics.areEqual(mY3jR.getUniqueName(), mY3jR2.getUniqueName()) && mY3jR2.getWorkerType() == f7.MY3jR.AAnYcst.PERIODIC) {
                TaskPilotHelper taskPilotHelper = TaskPilotHelper.eszJ2B0a;
                Context applicationContext = lx1jI.aXYSYCVY.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                taskPilotHelper.jAM6dcNA(applicationContext, mY3jR.getUniqueName());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit wtGiK9b(p345l7.MY3jR mY3jR, Lx1jI lx1jI, p376m7.MY3jR mY3jR2, p437o7.MY3jR.C2138MY3jR c2138MY3jR) {
        if (mY3jR == p345l7.MY3jR.KEEP && lx1jI.f4bPf(mY3jR2)) {
            mY3jR2.getUniqueName();
        } else {
            p222h7.AAnYcst aAnYcstEszJ2B0a = p222h7.MY3jR.eszJ2B0a.eszJ2B0a();
            if (aAnYcstEszJ2B0a != null) {
                aAnYcstEszJ2B0a.eszJ2B0a("enqueue", mY3jR2.getUniqueName(), mY3jR2.getVerticalId().name(), TaskPilotHelper.eszJ2B0a.rjljd6i(c2138MY3jR.osx7Pl0E()), f7.MY3jR.AAnYcst.ONETIME.getValue(), mY3jR.toString());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit z3luKc(p345l7.AAnYcst aAnYcst, Lx1jI lx1jI, p376m7.MY3jR mY3jR, o7.AAnYcst.MY3jR mY3jR2) {
        if (aAnYcst == p345l7.AAnYcst.KEEP && lx1jI.f4bPf(mY3jR)) {
            mY3jR.getUniqueName();
        } else {
            p222h7.AAnYcst aAnYcstEszJ2B0a = p222h7.MY3jR.eszJ2B0a.eszJ2B0a();
            if (aAnYcstEszJ2B0a != null) {
                aAnYcstEszJ2B0a.eszJ2B0a("enqueue", mY3jR.getUniqueName(), mY3jR.getVerticalId().name(), TaskPilotHelper.eszJ2B0a.rjljd6i(mY3jR2.osx7Pl0E()), f7.MY3jR.AAnYcst.PERIODIC.getValue(), aAnYcst.toString());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.paytm.taskpilot.JQAVH
    public PGzD6265 aXYSYCVY() {
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.impl.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.mK94T(this.njNibPNp);
            }
        });
        return YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).ivfTYNl();
    }

    public final IMpOqqn.MY3jR c1pvtY(final p376m7.MY3jR mY3jR, final p345l7.MY3jR mY3jR2, p437o7.MY3jR.C2138MY3jR c2138MY3jR) {
        long jEszJ2B0a = p161f7.MY3jR.eszJ2B0a.eszJ2B0a();
        TaskConfig taskConfig = (TaskConfig) TaskPilotHelper.eszJ2B0a.uTIfLNK0().get(mY3jR);
        if ((taskConfig == null && c2138MY3jR.dUI84()) || (taskConfig != null && c2138MY3jR.dUI84() && !taskConfig.isExpedited())) {
            if (p222h7.MY3jR.eszJ2B0a.eLbhX59K()) {
                throw new RuntimeException("Expedited Request is not allowed for this Job, Please get your self added in Whitelist config!");
            }
            c2138MY3jR.yxejkub(false);
        }
        if ((mY3jR2 == p345l7.MY3jR.APPEND_OR_REPLACE || mY3jR2 == p345l7.MY3jR.PARALLEL || mY3jR2 == p345l7.MY3jR.APPEND) && ((taskConfig == null || !taskConfig.isTaskChainingOrParallelismAllowed()) && p222h7.MY3jR.eszJ2B0a.eLbhX59K())) {
            throw new RuntimeException("Chaining of task is not allowed for this Job, Please set isTaskChainingAllowed=true in Whitelist config!");
        }
        if (taskConfig != null) {
            jEszJ2B0a = taskConfig.getTimeoutInSeconds();
        }
        IMpOqqn.MY3jR mY3jR3 = (IMpOqqn.MY3jR) ((IMpOqqn.MY3jR) new IMpOqqn.MY3jR(c2138MY3jR.zPJpxWz()).zPJpxWz(c2138MY3jR.osx7Pl0E())).uYRSwDm(p406n7.AAnYcst.eszJ2B0a.zDWsfFRp(new androidx.work.XbU7b.MY3jR().aXYSYCVY("job_name", mY3jR.getUniqueName()).aXYSYCVY("vertical_name", mY3jR.getVerticalId().name()).aXYSYCVY("allowed_execution_time", Long.valueOf(jEszJ2B0a)), new Function0() { // from class: com.paytm.taskpilot.impl.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.eImdmIyv(this.njNibPNp, mY3jR2, mY3jR);
            }
        }).zDWsfFRp(c2138MY3jR.rjljd6i().ivfTYNl()).eszJ2B0a());
        if (c2138MY3jR.eLbhX59K()) {
            mY3jR3.rjljd6i(c2138MY3jR.ivfTYNl(), c2138MY3jR.zDWsfFRp(), TimeUnit.MILLISECONDS);
        }
        mY3jR3.uTIfLNK0(c2138MY3jR.oZ7qYn(), TimeUnit.MILLISECONDS);
        if (c2138MY3jR.dUI84()) {
            mY3jR3.qLLw0g(EY5bX.RUN_AS_NON_EXPEDITED_WORK_REQUEST);
        }
        Iterator it2 = c2138MY3jR.qLLw0g().iterator();
        while (it2.hasNext()) {
            mY3jR3.eszJ2B0a((String) it2.next());
        }
        return mY3jR3;
    }

    public final boolean ceTXybVl(p345l7.MY3jR existingWorkPolicy, p376m7.MY3jR uniqueWorkName) {
        boolean z10;
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        try {
            Object obj = YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).jAM6dcNA(uniqueWorkName.getUniqueName()).get(150L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Iterable iterable = (Iterable) obj;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                z10 = false;
            } else {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        QLaNltKD qLaNltKD = (QLaNltKD) it2.next();
                        UUID uuidEszJ2B0a = qLaNltKD.eszJ2B0a();
                        QLaNltKD.RFQ3AA8 rfq3aa8ELbhX59K = qLaNltKD.eLbhX59K();
                        Objects.toString(uuidEszJ2B0a);
                        Objects.toString(rfq3aa8ELbhX59K);
                        if (qLaNltKD.eLbhX59K() == QLaNltKD.RFQ3AA8.ENQUEUED || qLaNltKD.eLbhX59K() == QLaNltKD.RFQ3AA8.RUNNING) {
                            z10 = true;
                        }
                    } else {
                        z10 = false;
                    }
                }
            }
            Objects.toString(existingWorkPolicy);
            return !z10 || existingWorkPolicy == p345l7.MY3jR.REPLACE || existingWorkPolicy == p345l7.MY3jR.APPEND || existingWorkPolicy == p345l7.MY3jR.APPEND_OR_REPLACE || existingWorkPolicy == p345l7.MY3jR.PARALLEL;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean d3penA(p345l7.AAnYcst existingWorkPolicy, p376m7.MY3jR uniqueWorkName) {
        boolean z10;
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        try {
            Object obj = YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).jAM6dcNA(uniqueWorkName.getUniqueName()).get(150L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Iterable iterable = (Iterable) obj;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                z10 = false;
            } else {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        QLaNltKD qLaNltKD = (QLaNltKD) it2.next();
                        UUID uuidEszJ2B0a = qLaNltKD.eszJ2B0a();
                        QLaNltKD.RFQ3AA8 rfq3aa8ELbhX59K = qLaNltKD.eLbhX59K();
                        Objects.toString(uuidEszJ2B0a);
                        Objects.toString(rfq3aa8ELbhX59K);
                        if (qLaNltKD.eLbhX59K() == QLaNltKD.RFQ3AA8.ENQUEUED || qLaNltKD.eLbhX59K() == QLaNltKD.RFQ3AA8.RUNNING) {
                            z10 = true;
                        }
                    } else {
                        z10 = false;
                    }
                }
            }
            Objects.toString(existingWorkPolicy);
            Objects.toString(existingWorkPolicy);
            return !z10 || existingWorkPolicy == p345l7.AAnYcst.REPLACE;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.paytm.taskpilot.JQAVH
    public p191g7.AAnYcst dUI84(final p376m7.MY3jR uniqueWorkName, final p345l7.AAnYcst existingWorkPolicy, final o7.AAnYcst.MY3jR taskPilotRequest) {
        Qq2TyU2J.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(taskPilotRequest, "taskPilotRequest");
        YcaGN ycaGNEszJ2B0a = YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY);
        long jOZ7qYn = taskPilotRequest.oZ7qYn();
        long jEszJ2B0a = p161f7.MY3jR.eszJ2B0a.eszJ2B0a();
        TaskConfig taskConfig = (TaskConfig) TaskPilotHelper.eszJ2B0a.uTIfLNK0().get(uniqueWorkName);
        if ((taskConfig == null && taskPilotRequest.oZ7qYn() < 360) || (taskConfig != null && taskPilotRequest.oZ7qYn() < 360 && taskPilotRequest.oZ7qYn() < taskConfig.getFrequencyInMinutes())) {
            if (p222h7.MY3jR.eszJ2B0a.eLbhX59K()) {
                throw new RuntimeException("Frequency " + taskPilotRequest.oZ7qYn() + " is not allowed for this Job, Please get your self added in Whitelist config!");
            }
            jOZ7qYn = RangesKt.coerceAtLeast(360L, taskPilotRequest.oZ7qYn());
        }
        if (taskConfig != null) {
            jEszJ2B0a = taskConfig.getTimeoutInSeconds();
        }
        p406n7.AAnYcst aAnYcst = p406n7.AAnYcst.eszJ2B0a;
        androidx.work.XbU7b xbU7bEszJ2B0a = aAnYcst.zDWsfFRp(new androidx.work.XbU7b.MY3jR().aXYSYCVY("job_name", uniqueWorkName.getUniqueName()).aXYSYCVY("vertical_name", uniqueWorkName.getVerticalId().name()).aXYSYCVY("allowed_execution_time", Long.valueOf(jEszJ2B0a)), new Function0() { // from class: com.paytm.taskpilot.impl.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.gA0EO(this.njNibPNp, existingWorkPolicy, uniqueWorkName);
            }
        }).zDWsfFRp(taskPilotRequest.zPJpxWz().ivfTYNl()).eszJ2B0a();
        aAnYcst.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.impl.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.fk0tr(existingWorkPolicy, this, uniqueWorkName);
            }
        });
        if (taskPilotRequest.dUI84() != 0) {
            Class clsQLLw0g = taskPilotRequest.qLLw0g();
            TimeUnit timeUnit = TimeUnit.MINUTES;
            mY3jR = (Qq2TyU2J.MY3jR) ((Qq2TyU2J.MY3jR) new Qq2TyU2J.MY3jR(clsQLLw0g, jOZ7qYn, timeUnit, taskPilotRequest.dUI84(), timeUnit).zPJpxWz(taskPilotRequest.osx7Pl0E())).uYRSwDm(xbU7bEszJ2B0a);
        } else {
            mY3jR = (Qq2TyU2J.MY3jR) ((Qq2TyU2J.MY3jR) new Qq2TyU2J.MY3jR(taskPilotRequest.qLLw0g(), jOZ7qYn, TimeUnit.MINUTES).zPJpxWz(taskPilotRequest.osx7Pl0E())).uYRSwDm(xbU7bEszJ2B0a);
        }
        if (taskPilotRequest.eLbhX59K()) {
            mY3jR.rjljd6i(taskPilotRequest.ivfTYNl(), taskPilotRequest.zDWsfFRp(), TimeUnit.MILLISECONDS);
        }
        mY3jR.uTIfLNK0(taskPilotRequest.rjljd6i(), TimeUnit.MILLISECONDS);
        Iterator it2 = taskPilotRequest.q1ORKN().iterator();
        while (it2.hasNext()) {
            mY3jR.eszJ2B0a((String) it2.next());
        }
        if (!TaskPilotHelper.eszJ2B0a.zDWsfFRp().contains(uniqueWorkName.getUniqueName())) {
            p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.impl.RFQ3AA8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Lx1jI.z3luKc(existingWorkPolicy, this, uniqueWorkName, taskPilotRequest);
                }
            });
            uniqueWorkName.getUniqueName();
            Qq2TyU2J qq2TyU2J = (Qq2TyU2J) mY3jR.aXYSYCVY();
            return new p191g7.AAnYcst(p161f7.MY3jR.EnumC1366MY3jR.SUCCESS, qq2TyU2J.eszJ2B0a(), ycaGNEszJ2B0a.qLLw0g(uniqueWorkName.getUniqueName(), androidx.work.JQAVH.values()[existingWorkPolicy.ordinal()], qq2TyU2J));
        }
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.impl.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.egsKh(uniqueWorkName, taskPilotRequest, existingWorkPolicy);
            }
        });
        uniqueWorkName.getUniqueName();
        p161f7.MY3jR.EnumC1366MY3jR enumC1366MY3jR = p161f7.MY3jR.EnumC1366MY3jR.FAILED;
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        return new p191g7.AAnYcst(enumC1366MY3jR, uuidRandomUUID, null);
    }

    @Override // com.paytm.taskpilot.JQAVH
    public PGzD6265 eLbhX59K(final String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.impl.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.eTQUrp(this.njNibPNp, tag);
            }
        });
        return YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).osx7Pl0E(tag);
    }

    @Override // com.paytm.taskpilot.JQAVH
    public com.paytm.taskpilot.HicDZW eszJ2B0a(p376m7.MY3jR uniqueWorkName, p345l7.MY3jR existingWorkPolicy, p437o7.MY3jR.C2138MY3jR taskPilotRequest) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(taskPilotRequest, "taskPilotRequest");
        p253i7.AAnYcst aAnYcst = new p253i7.AAnYcst(uniqueWorkName, existingWorkPolicy);
        p253i7.MY3jR mY3jR = new p253i7.MY3jR(uniqueWorkName.getUniqueName(), uniqueWorkName.getVerticalId().name(), uniqueWorkName.getWorkerType().getValue(), existingWorkPolicy.name());
        IMpOqqn iMpOqqnZDWsfFRp = p406n7.N1vNRFSd.eLbhX59K.eszJ2B0a(this.aXYSYCVY).zDWsfFRp(taskPilotRequest, aAnYcst, mY3jR);
        if (existingWorkPolicy == p345l7.MY3jR.PARALLEL) {
            Context context = this.aXYSYCVY;
            return new com.paytm.taskpilot.HicDZW(context, YcaGN.eszJ2B0a.eszJ2B0a(context).eLbhX59K(iMpOqqnZDWsfFRp), aAnYcst, mY3jR);
        }
        Context context2 = this.aXYSYCVY;
        return new com.paytm.taskpilot.HicDZW(context2, YcaGN.eszJ2B0a.eszJ2B0a(context2).eszJ2B0a(uniqueWorkName.getUniqueName(), androidx.work.Lx1jI.values()[existingWorkPolicy.ordinal()], iMpOqqnZDWsfFRp), aAnYcst, mY3jR);
    }

    public final boolean f4bPf(p376m7.MY3jR uniqueWorkName) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        try {
            Object obj = YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).jAM6dcNA(uniqueWorkName.getUniqueName()).get(150L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Iterable<QLaNltKD> iterable = (Iterable) obj;
            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                return false;
            }
            for (QLaNltKD qLaNltKD : iterable) {
                uniqueWorkName.getUniqueName();
                UUID uuidEszJ2B0a = qLaNltKD.eszJ2B0a();
                QLaNltKD.RFQ3AA8 rfq3aa8ELbhX59K = qLaNltKD.eLbhX59K();
                Objects.toString(uuidEszJ2B0a);
                Objects.toString(rfq3aa8ELbhX59K);
                int i10 = AAnYcst.eszJ2B0a[qLaNltKD.eLbhX59K().ordinal()];
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return true;
                }
            }
            return false;
        } catch (TimeoutException unused) {
            uniqueWorkName.getUniqueName();
            return true;
        } catch (Exception unused2) {
            uniqueWorkName.getUniqueName();
            return false;
        }
    }

    @Override // com.paytm.taskpilot.JQAVH
    public PGzD6265 ivfTYNl(final p376m7.MY3jR uniqueWorkName) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.impl.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.nyeBEo(uniqueWorkName, this);
            }
        });
        return YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).dUI84(uniqueWorkName.getUniqueName());
    }

    @Override // com.paytm.taskpilot.JQAVH
    public p191g7.AAnYcst osx7Pl0E(final p376m7.MY3jR uniqueWorkName, final p345l7.MY3jR existingWorkPolicy, final p437o7.MY3jR.C2138MY3jR taskPilotRequest) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(taskPilotRequest, "taskPilotRequest");
        YcaGN ycaGNEszJ2B0a = YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY);
        IMpOqqn.MY3jR mY3jRC1pvtY = c1pvtY(uniqueWorkName, existingWorkPolicy, taskPilotRequest);
        List listZDWsfFRp = TaskPilotHelper.eszJ2B0a.zDWsfFRp();
        System.out.print((Object) ("Job Blacklist:" + listZDWsfFRp));
        if (!listZDWsfFRp.contains(uniqueWorkName.getUniqueName())) {
            p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.impl.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Lx1jI.wtGiK9b(existingWorkPolicy, this, uniqueWorkName, taskPilotRequest);
                }
            });
            uniqueWorkName.getUniqueName();
            IMpOqqn iMpOqqn = (IMpOqqn) mY3jRC1pvtY.aXYSYCVY();
            return existingWorkPolicy == p345l7.MY3jR.PARALLEL ? new p191g7.AAnYcst(p161f7.MY3jR.EnumC1366MY3jR.SUCCESS, iMpOqqn.eszJ2B0a(), ycaGNEszJ2B0a.rjljd6i(iMpOqqn)) : new p191g7.AAnYcst(p161f7.MY3jR.EnumC1366MY3jR.SUCCESS, iMpOqqn.eszJ2B0a(), ycaGNEszJ2B0a.q1ORKN(uniqueWorkName.getUniqueName(), androidx.work.Lx1jI.values()[existingWorkPolicy.ordinal()], iMpOqqn));
        }
        p406n7.AAnYcst.eszJ2B0a.aXYSYCVY(new Function0() { // from class: com.paytm.taskpilot.impl.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Lx1jI.jdF33N(uniqueWorkName, taskPilotRequest, existingWorkPolicy);
            }
        });
        uniqueWorkName.getUniqueName();
        p161f7.MY3jR.EnumC1366MY3jR enumC1366MY3jR = p161f7.MY3jR.EnumC1366MY3jR.FAILED;
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        return new p191g7.AAnYcst(enumC1366MY3jR, uuidRandomUUID, null);
    }

    @Override // com.paytm.taskpilot.JQAVH
    public ZKBAd q1ORKN(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).rJCQt16(tag);
    }

    @Override // com.paytm.taskpilot.JQAVH
    public kh5243.N1vNRFSd qLLw0g(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).mTWLV(tag);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.paytm.taskpilot.JQAVH
    public Object rjljd6i(String str, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objAXYSYCVY = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            kh5243.N1vNRFSd n1vNRFSdMTWLV = YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).mTWLV(str);
            rfq3aa8.label = 1;
            objAXYSYCVY = p226hb.MY3jR.aXYSYCVY(n1vNRFSdMTWLV, rfq3aa8);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAXYSYCVY);
        }
        QLaNltKD qLaNltKD = (QLaNltKD) CollectionsKt.firstOrNull((List) objAXYSYCVY);
        if (qLaNltKD != null) {
            return qLaNltKD.eszJ2B0a();
        }
        return null;
    }

    @Override // com.paytm.taskpilot.JQAVH
    public PGzD6265 zDWsfFRp(String uniqueWorkName) {
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        return YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).dUI84(uniqueWorkName);
    }

    @Override // com.paytm.taskpilot.JQAVH
    public ZKBAd zPJpxWz(UUID id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return YcaGN.eszJ2B0a.eszJ2B0a(this.aXYSYCVY).yxejkub(id2);
    }
}
