package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class EY5bX {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ String $tag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str) {
            super(1);
            this.$tag = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public final List<androidx.work.QLaNltKD> invoke(WorkDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Object objApply = weea2.JmXmcSi.eTQUrp.apply(db2.bsO5Vo().gA0EO(this.$tag));
            Intrinsics.checkNotNullExpressionValue(objApply, "WORK_INFO_MAPPER.apply(d…orkStatusPojoForTag(tag))");
            return (List) objApply;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        final /* synthetic */ Function1<WorkDatabase, Object> $block;
        final /* synthetic */ WorkDatabase $this_loadStatusFuture;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function1<? super WorkDatabase, Object> function1, WorkDatabase workDatabase) {
            super(0);
            this.$block = function1;
            this.$this_loadStatusFuture = workDatabase;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.$block.invoke(this.$this_loadStatusFuture);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ List<String> $ids;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(List<String> list) {
            super(1);
            this.$ids = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public final List<androidx.work.QLaNltKD> invoke(WorkDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Object objApply = weea2.JmXmcSi.eTQUrp.apply(db2.bsO5Vo().z3luKc(this.$ids));
            Intrinsics.checkNotNullExpressionValue(objApply, "WORK_INFO_MAPPER.apply(d…orkStatusPojoForIds(ids))");
            return (List) objApply;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ String $name;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str) {
            super(1);
            this.$name = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public final List<androidx.work.QLaNltKD> invoke(WorkDatabase db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
            Object objApply = weea2.JmXmcSi.eTQUrp.apply(db2.bsO5Vo().rjljd6i(this.$name));
            Intrinsics.checkNotNullExpressionValue(objApply, "WORK_INFO_MAPPER.apply(d…kStatusPojoForName(name))");
            return (List) objApply;
        }
    }

    public static final kh5243.N1vNRFSd aXYSYCVY(WorkDatabase workDatabase, k5en3m.AAnYcst executor, String tag) {
        Intrinsics.checkNotNullParameter(workDatabase, "<this>");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return zDWsfFRp(workDatabase, executor, new AAnYcst(tag));
    }

    public static final kh5243.N1vNRFSd eLbhX59K(WorkDatabase workDatabase, k5en3m.AAnYcst executor, String name) {
        Intrinsics.checkNotNullParameter(workDatabase, "<this>");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(name, "name");
        return zDWsfFRp(workDatabase, executor, new RFQ3AA8(name));
    }

    public static final kh5243.N1vNRFSd eszJ2B0a(WorkDatabase workDatabase, k5en3m.AAnYcst executor, List ids) {
        Intrinsics.checkNotNullParameter(workDatabase, "<this>");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(ids, "ids");
        return zDWsfFRp(workDatabase, executor, new MY3jR(ids));
    }

    public static final kh5243.N1vNRFSd zDWsfFRp(WorkDatabase workDatabase, k5en3m.AAnYcst aAnYcst, Function1 function1) {
        k5en3m.MY3jR mY3jRZDWsfFRp = aAnYcst.zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "executor.serialTaskExecutor");
        return androidx.work.Jg4Z0Io9.osx7Pl0E(mY3jRZDWsfFRp, "loadStatusFuture", new LNd998w(function1, workDatabase));
    }
}
