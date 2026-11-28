package p406n7;

import android.content.Context;
import androidx.work.EY5bX;
import androidx.work.IMpOqqn;
import androidx.work.QLaNltKD;
import androidx.work.XbU7b;
import androidx.work.YcaGN;
import com.paytm.taskpilot.helper.TaskPilotHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p191g7.TaskConfig;
import p253i7.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static N1vNRFSd zDWsfFRp;
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a(Context applicationContext) {
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            N1vNRFSd n1vNRFSd = null;
            byte b10 = 0;
            if (N1vNRFSd.zDWsfFRp != null) {
                N1vNRFSd n1vNRFSd2 = N1vNRFSd.zDWsfFRp;
                if (n1vNRFSd2 != null) {
                    return n1vNRFSd2;
                }
                Intrinsics.throwUninitializedPropertyAccessException("instance");
                return null;
            }
            synchronized (this) {
                try {
                    if (N1vNRFSd.zDWsfFRp != null) {
                        N1vNRFSd n1vNRFSd3 = N1vNRFSd.zDWsfFRp;
                        if (n1vNRFSd3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("instance");
                        } else {
                            n1vNRFSd = n1vNRFSd3;
                        }
                    } else {
                        n1vNRFSd = new N1vNRFSd(applicationContext, b10 == true ? 1 : 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return n1vNRFSd;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ N1vNRFSd(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final Pair zPJpxWz(N1vNRFSd n1vNRFSd, AAnYcst aAnYcst) {
        boolean zDUI84 = n1vNRFSd.dUI84(aAnYcst.eszJ2B0a(), aAnYcst.aXYSYCVY());
        Boolean boolValueOf = Boolean.valueOf(zDUI84);
        if (!zDUI84) {
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        aAnYcst.aXYSYCVY().getUniqueName();
        return new Pair("job_enqueue_time", Long.valueOf(jCurrentTimeMillis));
    }

    public final boolean dUI84(p345l7.MY3jR existingWorkPolicy, p376m7.MY3jR uniqueWorkName) {
        boolean z10;
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(uniqueWorkName, "uniqueWorkName");
        try {
            Object obj = YcaGN.eszJ2B0a.eszJ2B0a(this.eszJ2B0a).jAM6dcNA(uniqueWorkName.getUniqueName()).get(200L, TimeUnit.MILLISECONDS);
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

    public final void eLbhX59K(p437o7.MY3jR.C2138MY3jR taskPilotRequest, IMpOqqn.MY3jR finalRequest) {
        Intrinsics.checkNotNullParameter(taskPilotRequest, "taskPilotRequest");
        Intrinsics.checkNotNullParameter(finalRequest, "finalRequest");
        Iterator it2 = taskPilotRequest.qLLw0g().iterator();
        while (it2.hasNext()) {
            finalRequest.eszJ2B0a((String) it2.next());
        }
    }

    public final void ivfTYNl(TaskConfig taskConfig, p345l7.MY3jR existingWorkPolicy) {
        Intrinsics.checkNotNullParameter(existingWorkPolicy, "existingWorkPolicy");
        if (existingWorkPolicy == p345l7.MY3jR.APPEND_OR_REPLACE || existingWorkPolicy == p345l7.MY3jR.PARALLEL || existingWorkPolicy == p345l7.MY3jR.APPEND) {
            if ((taskConfig == null || !taskConfig.isTaskChainingOrParallelismAllowed()) && p222h7.MY3jR.eszJ2B0a.eLbhX59K()) {
                throw new RuntimeException("Chaining of task is not allowed for this Job, Please set isTaskChainingAllowed=true in Whitelist config!");
            }
        }
    }

    public final IMpOqqn.MY3jR oZ7qYn(p437o7.MY3jR.C2138MY3jR taskPilotRequest, XbU7b inputData) {
        Intrinsics.checkNotNullParameter(taskPilotRequest, "taskPilotRequest");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        IMpOqqn.MY3jR mY3jR = (IMpOqqn.MY3jR) ((IMpOqqn.MY3jR) new IMpOqqn.MY3jR(taskPilotRequest.zPJpxWz()).zPJpxWz(taskPilotRequest.osx7Pl0E())).uYRSwDm(inputData);
        if (taskPilotRequest.eLbhX59K()) {
            mY3jR.rjljd6i(taskPilotRequest.ivfTYNl(), taskPilotRequest.zDWsfFRp(), TimeUnit.MILLISECONDS);
        }
        mY3jR.uTIfLNK0(taskPilotRequest.oZ7qYn(), TimeUnit.MILLISECONDS);
        if (taskPilotRequest.dUI84()) {
            mY3jR.qLLw0g(EY5bX.RUN_AS_NON_EXPEDITED_WORK_REQUEST);
        }
        eLbhX59K(taskPilotRequest, mY3jR);
        return mY3jR;
    }

    public final void osx7Pl0E(TaskConfig taskConfig, p437o7.MY3jR.C2138MY3jR taskPilotRequest) {
        Intrinsics.checkNotNullParameter(taskPilotRequest, "taskPilotRequest");
        if (!(taskConfig == null && taskPilotRequest.dUI84()) && (taskConfig == null || !taskPilotRequest.dUI84() || taskConfig.isExpedited())) {
            return;
        }
        if (p222h7.MY3jR.eszJ2B0a.eLbhX59K()) {
            throw new RuntimeException("Expedited Request is not allowed for this Job, Please get your self added in Whitelist config!");
        }
        taskPilotRequest.yxejkub(false);
    }

    public final XbU7b rjljd6i(long j10, p437o7.MY3jR.C2138MY3jR taskPilotRequest, final AAnYcst enqueueSpec) {
        Intrinsics.checkNotNullParameter(taskPilotRequest, "taskPilotRequest");
        Intrinsics.checkNotNullParameter(enqueueSpec, "enqueueSpec");
        return AAnYcst.eszJ2B0a.zDWsfFRp(new XbU7b.MY3jR().aXYSYCVY("job_name", enqueueSpec.aXYSYCVY().getUniqueName()).aXYSYCVY("vertical_name", enqueueSpec.aXYSYCVY().getVerticalId().name()).aXYSYCVY("allowed_execution_time", Long.valueOf(j10)), new Function0() { // from class: n7.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.zPJpxWz(this.njNibPNp, enqueueSpec);
            }
        }).zDWsfFRp(taskPilotRequest.rjljd6i().ivfTYNl()).eszJ2B0a();
    }

    public final IMpOqqn zDWsfFRp(p437o7.MY3jR.C2138MY3jR workRequest, AAnYcst taskEnqueueSpec, p253i7.MY3jR taskEnqueueMetrics) {
        Intrinsics.checkNotNullParameter(workRequest, "workRequest");
        Intrinsics.checkNotNullParameter(taskEnqueueSpec, "taskEnqueueSpec");
        Intrinsics.checkNotNullParameter(taskEnqueueMetrics, "taskEnqueueMetrics");
        long jEszJ2B0a = p161f7.MY3jR.eszJ2B0a.eszJ2B0a();
        TaskPilotHelper taskPilotHelper = TaskPilotHelper.eszJ2B0a;
        TaskConfig taskConfig = (TaskConfig) taskPilotHelper.uTIfLNK0().get(taskEnqueueSpec.aXYSYCVY());
        osx7Pl0E(taskConfig, workRequest);
        ivfTYNl(taskConfig, taskEnqueueSpec.eszJ2B0a());
        if (taskConfig != null) {
            jEszJ2B0a = taskConfig.getTimeoutInSeconds();
        }
        IMpOqqn.MY3jR mY3jROZ7qYn = oZ7qYn(workRequest, rjljd6i(jEszJ2B0a, workRequest, taskEnqueueSpec));
        taskEnqueueMetrics.dUI84(taskPilotHelper.rjljd6i(workRequest.osx7Pl0E()));
        return (IMpOqqn) mY3jROZ7qYn.aXYSYCVY();
    }

    public N1vNRFSd(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = N1vNRFSd.class.getSimpleName();
    }
}
