package androidx.work.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class B7egvu {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(weea2.JmXmcSi spec) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            return spec.uYRSwDm() ? "Periodic" : "OneTime";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ String $name;
        final /* synthetic */ ZQB7k $this_enqueueUniquelyNamedPeriodic;
        final /* synthetic */ androidx.work.CWlPQz9u $workRequest;

        /* JADX INFO: renamed from: androidx.work.impl.B7egvu$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0730MY3jR extends Lambda implements Function0 {
            final /* synthetic */ String $name;
            final /* synthetic */ ZQB7k $this_enqueueUniquelyNamedPeriodic;
            final /* synthetic */ androidx.work.CWlPQz9u $workRequest;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0730MY3jR(androidx.work.CWlPQz9u cWlPQz9u, ZQB7k zQB7k, String str) {
                super(0);
                this.$workRequest = cWlPQz9u;
                this.$this_enqueueUniquelyNamedPeriodic = zQB7k;
                this.$name = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m306invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m306invoke() {
                androidx.work.impl.utils.W7Cnq5.aXYSYCVY(new EY5bX(this.$this_enqueueUniquelyNamedPeriodic, this.$name, androidx.work.Lx1jI.KEEP, CollectionsKt.listOf(this.$workRequest)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ZQB7k zQB7k, String str, androidx.work.CWlPQz9u cWlPQz9u) {
            super(0);
            this.$this_enqueueUniquelyNamedPeriodic = zQB7k;
            this.$name = str;
            this.$workRequest = cWlPQz9u;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m305invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m305invoke() {
            C0730MY3jR c0730MY3jR = new C0730MY3jR(this.$workRequest, this.$this_enqueueUniquelyNamedPeriodic, this.$name);
            weea2.Jg4Z0Io9 jg4Z0Io9BsO5Vo = this.$this_enqueueUniquelyNamedPeriodic.jdF33N().bsO5Vo();
            List listMK94T = jg4Z0Io9BsO5Vo.mK94T(this.$name);
            if (listMK94T.size() > 1) {
                throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
            }
            weea2.JmXmcSi.AAnYcst aAnYcst = (weea2.JmXmcSi.AAnYcst) CollectionsKt.firstOrNull(listMK94T);
            if (aAnYcst == null) {
                c0730MY3jR.invoke();
                return;
            }
            weea2.JmXmcSi jmXmcSiSMxPLer = jg4Z0Io9BsO5Vo.sMxPLer(aAnYcst.eszJ2B0a);
            if (jmXmcSiSMxPLer == null) {
                throw new IllegalStateException("WorkSpec with " + aAnYcst.eszJ2B0a + ", that matches a name \"" + this.$name + "\", wasn't found");
            }
            if (!jmXmcSiSMxPLer.uYRSwDm()) {
                throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            }
            if (aAnYcst.aXYSYCVY == androidx.work.QLaNltKD.RFQ3AA8.CANCELLED) {
                jg4Z0Io9BsO5Vo.delete(aAnYcst.eszJ2B0a);
                c0730MY3jR.invoke();
                return;
            }
            weea2.JmXmcSi jmXmcSiIvfTYNl = weea2.JmXmcSi.ivfTYNl(this.$workRequest.zDWsfFRp(), aAnYcst.eszJ2B0a, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777214, null);
            AXWzg4r processor = this.$this_enqueueUniquelyNamedPeriodic.eTQUrp();
            Intrinsics.checkNotNullExpressionValue(processor, "processor");
            WorkDatabase workDatabase = this.$this_enqueueUniquelyNamedPeriodic.jdF33N();
            Intrinsics.checkNotNullExpressionValue(workDatabase, "workDatabase");
            androidx.work.RFQ3AA8 configuration = this.$this_enqueueUniquelyNamedPeriodic.sMxPLer();
            Intrinsics.checkNotNullExpressionValue(configuration, "configuration");
            List schedulers = this.$this_enqueueUniquelyNamedPeriodic.nyeBEo();
            Intrinsics.checkNotNullExpressionValue(schedulers, "schedulers");
            B7egvu.zDWsfFRp(processor, workDatabase, configuration, schedulers, jmXmcSiIvfTYNl, this.$workRequest.eLbhX59K());
        }
    }

    public static final androidx.work.PGzD6265 eLbhX59K(ZQB7k zQB7k, String name, androidx.work.CWlPQz9u workRequest) {
        Intrinsics.checkNotNullParameter(zQB7k, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(workRequest, "workRequest");
        androidx.work.QChIE25g qChIE25gUYRSwDm = zQB7k.sMxPLer().uYRSwDm();
        String str = "enqueueUniquePeriodic_" + name;
        k5en3m.MY3jR mY3jRZDWsfFRp = zQB7k.gA0EO().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "workTaskExecutor.serialTaskExecutor");
        return androidx.work.ZKBAd.eLbhX59K(qChIE25gUYRSwDm, str, mY3jRZDWsfFRp, new MY3jR(zQB7k, name, workRequest));
    }

    public static final void ivfTYNl(WorkDatabase workDatabase, weea2.JmXmcSi jmXmcSi, weea2.JmXmcSi jmXmcSi2, List list, String str, Set set, boolean z10) {
        weea2.Jg4Z0Io9 jg4Z0Io9BsO5Vo = workDatabase.bsO5Vo();
        weea2.PGzD6265 pGzD6265SMxPLer = workDatabase.sMxPLer();
        weea2.JmXmcSi jmXmcSiIvfTYNl = weea2.JmXmcSi.ivfTYNl(jmXmcSi2, null, jmXmcSi.aXYSYCVY, null, null, null, null, 0L, 0L, 0L, null, jmXmcSi.qLLw0g, null, 0L, jmXmcSi.uYRSwDm, 0L, 0L, false, null, jmXmcSi.rjljd6i(), jmXmcSi.osx7Pl0E() + 1, jmXmcSi.dUI84(), jmXmcSi.oZ7qYn(), 0, null, 12835837, null);
        if (jmXmcSi2.oZ7qYn() == 1) {
            jmXmcSiIvfTYNl.mTWLV(jmXmcSi2.dUI84());
            jmXmcSiIvfTYNl.rJCQt16(jmXmcSiIvfTYNl.oZ7qYn() + 1);
        }
        jg4Z0Io9BsO5Vo.aXYSYCVY(androidx.work.impl.utils.GU39Hcg.zDWsfFRp(list, jmXmcSiIvfTYNl));
        pGzD6265SMxPLer.eszJ2B0a(str);
        pGzD6265SMxPLer.aXYSYCVY(str, set);
        if (z10) {
            return;
        }
        jg4Z0Io9BsO5Vo.eImdmIyv(str, -1L);
        workDatabase.n84TFkA9().delete(str);
    }

    public static final androidx.work.YcaGN.AAnYcst zDWsfFRp(AXWzg4r aXWzg4r, final WorkDatabase workDatabase, androidx.work.RFQ3AA8 rfq3aa8, final List list, final weea2.JmXmcSi jmXmcSi, final Set set) {
        final String str = jmXmcSi.eszJ2B0a;
        final weea2.JmXmcSi jmXmcSiSMxPLer = workDatabase.bsO5Vo().sMxPLer(str);
        if (jmXmcSiSMxPLer == null) {
            throw new IllegalArgumentException("Worker with " + str + " doesn't exist");
        }
        if (jmXmcSiSMxPLer.aXYSYCVY.isFinished()) {
            return androidx.work.YcaGN.AAnYcst.NOT_APPLIED;
        }
        if (jmXmcSiSMxPLer.uYRSwDm() ^ jmXmcSi.uYRSwDm()) {
            AAnYcst aAnYcst = AAnYcst.INSTANCE;
            throw new UnsupportedOperationException("Can't update " + ((String) aAnYcst.invoke(jmXmcSiSMxPLer)) + " Worker to " + ((String) aAnYcst.invoke(jmXmcSi)) + " Worker. Update operation must preserve worker's type.");
        }
        final boolean zQLLw0g = aXWzg4r.qLLw0g(str);
        if (!zQLLw0g) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((Jg4Z0Io9) it2.next()).zDWsfFRp(str);
            }
        }
        workDatabase.runInTransaction(new Runnable() { // from class: androidx.work.impl.DrXCNOo9
            @Override // java.lang.Runnable
            public final void run() {
                B7egvu.ivfTYNl(workDatabase, jmXmcSiSMxPLer, jmXmcSi, list, str, set, zQLLw0g);
            }
        });
        if (!zQLLw0g) {
            LksRT6.osx7Pl0E(rfq3aa8, workDatabase, list);
        }
        return zQLLw0g ? androidx.work.YcaGN.AAnYcst.APPLIED_FOR_NEXT_RUN : androidx.work.YcaGN.AAnYcst.APPLIED_IMMEDIATELY;
    }
}
