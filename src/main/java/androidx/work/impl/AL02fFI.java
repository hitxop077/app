package androidx.work.impl;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AL02fFI {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function6 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(6, AL02fFI.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        @Override // kotlin.jvm.functions.Function6
        public final List<Jg4Z0Io9> invoke(Context p10, androidx.work.RFQ3AA8 p11, k5en3m.AAnYcst p12, WorkDatabase p13, v1rhqhyl.VVpVRy p14, AXWzg4r p15) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            Intrinsics.checkNotNullParameter(p12, "p2");
            Intrinsics.checkNotNullParameter(p13, "p3");
            Intrinsics.checkNotNullParameter(p14, "p4");
            Intrinsics.checkNotNullParameter(p15, "p5");
            return AL02fFI.aXYSYCVY(p10, p11, p12, p13, p14, p15);
        }
    }

    public static final List aXYSYCVY(Context context, androidx.work.RFQ3AA8 rfq3aa8, k5en3m.AAnYcst aAnYcst, WorkDatabase workDatabase, v1rhqhyl.VVpVRy vVpVRy, AXWzg4r aXWzg4r) {
        Jg4Z0Io9 jg4Z0Io9ELbhX59K = LksRT6.eLbhX59K(context, workDatabase, rfq3aa8);
        Intrinsics.checkNotNullExpressionValue(jg4Z0Io9ELbhX59K, "createBestAvailableBackg…kDatabase, configuration)");
        return CollectionsKt.listOf((Object[]) new Jg4Z0Io9[]{jg4Z0Io9ELbhX59K, new pjtlds.AAnYcst(context, rfq3aa8, vVpVRy, aXWzg4r, new ECK8f(aXWzg4r, aAnYcst), aAnYcst)});
    }

    public static final ZQB7k eLbhX59K(Context context, androidx.work.RFQ3AA8 configuration) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return ivfTYNl(context, configuration, null, null, null, null, null, 124, null);
    }

    public static /* synthetic */ ZQB7k ivfTYNl(Context context, androidx.work.RFQ3AA8 rfq3aa8, k5en3m.AAnYcst aAnYcst, WorkDatabase workDatabase, v1rhqhyl.VVpVRy vVpVRy, AXWzg4r aXWzg4r, Function6 function6, int i10, Object obj) {
        v1rhqhyl.VVpVRy vVpVRy2;
        if ((i10 & 4) != 0) {
            aAnYcst = new k5en3m.RFQ3AA8(rfq3aa8.uTIfLNK0());
        }
        k5en3m.AAnYcst aAnYcst2 = aAnYcst;
        if ((i10 & 8) != 0) {
            WorkDatabase.Companion companion = WorkDatabase.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            k5en3m.MY3jR mY3jRZDWsfFRp = aAnYcst2.zDWsfFRp();
            Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "workTaskExecutor.serialTaskExecutor");
            workDatabase = companion.aXYSYCVY(applicationContext, mY3jRZDWsfFRp, rfq3aa8.eszJ2B0a(), context.getResources().getBoolean(androidx.work.RNKsLmd.workmanager_test_configuration));
        }
        if ((i10 & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
            vVpVRy2 = new v1rhqhyl.VVpVRy(applicationContext2, aAnYcst2, null, null, null, null, 60, null);
        } else {
            vVpVRy2 = vVpVRy;
        }
        return zDWsfFRp(context, rfq3aa8, aAnYcst2, workDatabase, vVpVRy2, (i10 & 32) != 0 ? new AXWzg4r(context.getApplicationContext(), rfq3aa8, aAnYcst2, workDatabase) : aXWzg4r, (i10 & 64) != 0 ? MY3jR.INSTANCE : function6);
    }

    public static final kotlinx.coroutines.QLaNltKD osx7Pl0E(k5en3m.AAnYcst taskExecutor) {
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        kotlinx.coroutines.UjGBKKw ujGBKKwEszJ2B0a = taskExecutor.eszJ2B0a();
        Intrinsics.checkNotNullExpressionValue(ujGBKKwEszJ2B0a, "taskExecutor.taskCoroutineDispatcher");
        return kotlinx.coroutines.YcaGN.eszJ2B0a(ujGBKKwEszJ2B0a);
    }

    public static final ZQB7k zDWsfFRp(Context context, androidx.work.RFQ3AA8 configuration, k5en3m.AAnYcst workTaskExecutor, WorkDatabase workDatabase, v1rhqhyl.VVpVRy trackers, AXWzg4r processor, Function6 schedulersCreator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(schedulersCreator, "schedulersCreator");
        return new ZQB7k(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase, (List) schedulersCreator.invoke(context, configuration, workTaskExecutor, workDatabase, trackers, processor), processor, trackers);
    }
}
