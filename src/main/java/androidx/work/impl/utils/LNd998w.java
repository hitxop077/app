package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.ZQB7k;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ UUID $id;
        final /* synthetic */ ZQB7k $workManagerImpl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ZQB7k zQB7k, UUID uuid) {
            super(0);
            this.$workManagerImpl = zQB7k;
            this.$id = uuid;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(ZQB7k zQB7k, UUID uuid) {
            String string = uuid.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            LNd998w.zDWsfFRp(zQB7k, string);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m311invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m311invoke() {
            WorkDatabase workDatabaseJdF33N = this.$workManagerImpl.jdF33N();
            Intrinsics.checkNotNullExpressionValue(workDatabaseJdF33N, "workManagerImpl.workDatabase");
            final ZQB7k zQB7k = this.$workManagerImpl;
            final UUID uuid = this.$id;
            workDatabaseJdF33N.runInTransaction(new Runnable() { // from class: androidx.work.impl.utils.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.AAnYcst.invoke$lambda$0(zQB7k, uuid);
                }
            });
            LNd998w.q1ORKN(this.$workManagerImpl);
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0742LNd998w extends Lambda implements Function0 {
        final /* synthetic */ String $tag;
        final /* synthetic */ ZQB7k $workManagerImpl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0742LNd998w(ZQB7k zQB7k, String str) {
            super(0);
            this.$workManagerImpl = zQB7k;
            this.$tag = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(WorkDatabase workDatabase, String str, ZQB7k zQB7k) {
            Iterator it2 = workDatabase.bsO5Vo().dUI84(str).iterator();
            while (it2.hasNext()) {
                LNd998w.zDWsfFRp(zQB7k, (String) it2.next());
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m312invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m312invoke() {
            final WorkDatabase workDatabaseJdF33N = this.$workManagerImpl.jdF33N();
            Intrinsics.checkNotNullExpressionValue(workDatabaseJdF33N, "workManagerImpl.workDatabase");
            final String str = this.$tag;
            final ZQB7k zQB7k = this.$workManagerImpl;
            workDatabaseJdF33N.runInTransaction(new Runnable() { // from class: androidx.work.impl.utils.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.C0742LNd998w.invoke$lambda$0(workDatabaseJdF33N, str, zQB7k);
                }
            });
            LNd998w.q1ORKN(this.$workManagerImpl);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ ZQB7k $workManagerImpl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ZQB7k zQB7k) {
            super(0);
            this.$workManagerImpl = zQB7k;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(WorkDatabase workDatabase, ZQB7k zQB7k) {
            Iterator it2 = workDatabase.bsO5Vo().uYRSwDm().iterator();
            while (it2.hasNext()) {
                LNd998w.zDWsfFRp(zQB7k, (String) it2.next());
            }
            new ItX6BnZf(workDatabase).zDWsfFRp(zQB7k.sMxPLer().eszJ2B0a().currentTimeMillis());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m313invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m313invoke() {
            final WorkDatabase workDatabaseJdF33N = this.$workManagerImpl.jdF33N();
            Intrinsics.checkNotNullExpressionValue(workDatabaseJdF33N, "workManagerImpl.workDatabase");
            final ZQB7k zQB7k = this.$workManagerImpl;
            workDatabaseJdF33N.runInTransaction(new Runnable() { // from class: androidx.work.impl.utils.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.MY3jR.invoke$lambda$0(workDatabaseJdF33N, zQB7k);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        final /* synthetic */ String $name;
        final /* synthetic */ ZQB7k $workManagerImpl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, ZQB7k zQB7k) {
            super(0);
            this.$name = str;
            this.$workManagerImpl = zQB7k;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m314invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m314invoke() {
            LNd998w.oZ7qYn(this.$name, this.$workManagerImpl);
            LNd998w.q1ORKN(this.$workManagerImpl);
        }
    }

    public static final androidx.work.PGzD6265 dUI84(String name, ZQB7k workManagerImpl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        androidx.work.QChIE25g qChIE25gUYRSwDm = workManagerImpl.sMxPLer().uYRSwDm();
        String str = "CancelWorkByName_" + name;
        k5en3m.MY3jR mY3jRZDWsfFRp = workManagerImpl.gA0EO().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return androidx.work.ZKBAd.eLbhX59K(qChIE25gUYRSwDm, str, mY3jRZDWsfFRp, new RFQ3AA8(name, workManagerImpl));
    }

    public static final androidx.work.PGzD6265 ivfTYNl(ZQB7k workManagerImpl) {
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        androidx.work.QChIE25g qChIE25gUYRSwDm = workManagerImpl.sMxPLer().uYRSwDm();
        k5en3m.MY3jR mY3jRZDWsfFRp = workManagerImpl.gA0EO().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return androidx.work.ZKBAd.eLbhX59K(qChIE25gUYRSwDm, "CancelAllWork", mY3jRZDWsfFRp, new MY3jR(workManagerImpl));
    }

    public static final void oZ7qYn(final String name, final ZQB7k workManagerImpl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        final WorkDatabase workDatabaseJdF33N = workManagerImpl.jdF33N();
        Intrinsics.checkNotNullExpressionValue(workDatabaseJdF33N, "workManagerImpl.workDatabase");
        workDatabaseJdF33N.runInTransaction(new Runnable() { // from class: androidx.work.impl.utils.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                LNd998w.rjljd6i(workDatabaseJdF33N, name, workManagerImpl);
            }
        });
    }

    public static final androidx.work.PGzD6265 osx7Pl0E(UUID id2, ZQB7k workManagerImpl) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        androidx.work.QChIE25g qChIE25gUYRSwDm = workManagerImpl.sMxPLer().uYRSwDm();
        k5en3m.MY3jR mY3jRZDWsfFRp = workManagerImpl.gA0EO().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return androidx.work.ZKBAd.eLbhX59K(qChIE25gUYRSwDm, "CancelWorkById", mY3jRZDWsfFRp, new AAnYcst(workManagerImpl, id2));
    }

    public static final void q1ORKN(ZQB7k zQB7k) {
        androidx.work.impl.LksRT6.osx7Pl0E(zQB7k.sMxPLer(), zQB7k.jdF33N(), zQB7k.nyeBEo());
    }

    public static final void qLLw0g(WorkDatabase workDatabase, String str) {
        weea2.Jg4Z0Io9 jg4Z0Io9BsO5Vo = workDatabase.bsO5Vo();
        weea2.AAnYcst aAnYcstRJCQt16 = workDatabase.rJCQt16();
        List listMutableListOf = CollectionsKt.mutableListOf(str);
        while (!listMutableListOf.isEmpty()) {
            String str2 = (String) CollectionsKt.removeLast(listMutableListOf);
            androidx.work.QLaNltKD.RFQ3AA8 rfq3aa8IvfTYNl = jg4Z0Io9BsO5Vo.ivfTYNl(str2);
            if (rfq3aa8IvfTYNl != androidx.work.QLaNltKD.RFQ3AA8.SUCCEEDED && rfq3aa8IvfTYNl != androidx.work.QLaNltKD.RFQ3AA8.FAILED) {
                jg4Z0Io9BsO5Vo.osx7Pl0E(str2);
            }
            listMutableListOf.addAll(aAnYcstRJCQt16.eszJ2B0a(str2));
        }
    }

    public static final void rjljd6i(WorkDatabase workDatabase, String str, ZQB7k zQB7k) {
        Iterator it2 = workDatabase.bsO5Vo().zDWsfFRp(str).iterator();
        while (it2.hasNext()) {
            zDWsfFRp(zQB7k, (String) it2.next());
        }
    }

    public static final void zDWsfFRp(ZQB7k zQB7k, String str) {
        WorkDatabase workDatabaseJdF33N = zQB7k.jdF33N();
        Intrinsics.checkNotNullExpressionValue(workDatabaseJdF33N, "workManagerImpl.workDatabase");
        qLLw0g(workDatabaseJdF33N, str);
        androidx.work.impl.AXWzg4r aXWzg4rETQUrp = zQB7k.eTQUrp();
        Intrinsics.checkNotNullExpressionValue(aXWzg4rETQUrp, "workManagerImpl.processor");
        aXWzg4rETQUrp.rJCQt16(str, 1);
        Iterator it2 = zQB7k.nyeBEo().iterator();
        while (it2.hasNext()) {
            ((androidx.work.impl.Jg4Z0Io9) it2.next()).zDWsfFRp(str);
        }
    }

    public static final androidx.work.PGzD6265 zPJpxWz(String tag, ZQB7k workManagerImpl) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(workManagerImpl, "workManagerImpl");
        androidx.work.QChIE25g qChIE25gUYRSwDm = workManagerImpl.sMxPLer().uYRSwDm();
        String str = "CancelWorkByTag_" + tag;
        k5en3m.MY3jR mY3jRZDWsfFRp = workManagerImpl.gA0EO().zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(mY3jRZDWsfFRp, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return androidx.work.ZKBAd.eLbhX59K(qChIE25gUYRSwDm, str, mY3jRZDWsfFRp, new C0742LNd998w(workManagerImpl, tag));
    }
}
