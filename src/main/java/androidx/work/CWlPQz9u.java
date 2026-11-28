package androidx.work;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class CWlPQz9u {
    public static final AAnYcst zDWsfFRp = new AAnYcst(null);
    public final weea2.JmXmcSi aXYSYCVY;
    public final Set eLbhX59K;
    public final UUID eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(String str) {
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
            String str2 = listSplit$default.size() == 1 ? (String) listSplit$default.get(0) : (String) CollectionsKt.last(listSplit$default);
            return str2.length() <= 127 ? str2 : StringsKt.take(str2, 127);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR {
        public boolean aXYSYCVY;
        public UUID eLbhX59K;
        public final Class eszJ2B0a;
        public final Set ivfTYNl;
        public weea2.JmXmcSi zDWsfFRp;

        public MY3jR(Class workerClass) {
            Intrinsics.checkNotNullParameter(workerClass, "workerClass");
            this.eszJ2B0a = workerClass;
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            this.eLbhX59K = uuidRandomUUID;
            String string = this.eLbhX59K.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            String name = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "workerClass.name");
            this.zDWsfFRp = new weea2.JmXmcSi(string, name);
            String name2 = workerClass.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "workerClass.name");
            this.ivfTYNl = SetsKt.mutableSetOf(name2);
        }

        public final CWlPQz9u aXYSYCVY() {
            CWlPQz9u cWlPQz9uELbhX59K = eLbhX59K();
            N1vNRFSd n1vNRFSd = this.zDWsfFRp.zPJpxWz;
            boolean z10 = n1vNRFSd.dUI84() || n1vNRFSd.oZ7qYn() || n1vNRFSd.rjljd6i() || n1vNRFSd.zPJpxWz();
            weea2.JmXmcSi jmXmcSi = this.zDWsfFRp;
            if (jmXmcSi.rJCQt16) {
                if (z10) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (jmXmcSi.dUI84 > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            if (jmXmcSi.qLLw0g() == null) {
                weea2.JmXmcSi jmXmcSi2 = this.zDWsfFRp;
                jmXmcSi2.oyaOvpOs(CWlPQz9u.zDWsfFRp.aXYSYCVY(jmXmcSi2.eLbhX59K));
            }
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
            q1ORKN(uuidRandomUUID);
            return cWlPQz9uELbhX59K;
        }

        public abstract MY3jR dUI84();

        public abstract CWlPQz9u eLbhX59K();

        public final MY3jR eszJ2B0a(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.ivfTYNl.add(tag);
            return dUI84();
        }

        public final UUID ivfTYNl() {
            return this.eLbhX59K;
        }

        public final weea2.JmXmcSi oZ7qYn() {
            return this.zDWsfFRp;
        }

        public final Set osx7Pl0E() {
            return this.ivfTYNl;
        }

        public final MY3jR q1ORKN(UUID id2) {
            Intrinsics.checkNotNullParameter(id2, "id");
            this.eLbhX59K = id2;
            String string = id2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
            this.zDWsfFRp = new weea2.JmXmcSi(string, this.zDWsfFRp);
            return dUI84();
        }

        public MY3jR qLLw0g(EY5bX policy) {
            Intrinsics.checkNotNullParameter(policy, "policy");
            weea2.JmXmcSi jmXmcSi = this.zDWsfFRp;
            jmXmcSi.rJCQt16 = true;
            jmXmcSi.jAM6dcNA = policy;
            return dUI84();
        }

        public final MY3jR rjljd6i(androidx.work.MY3jR backoffPolicy, long j10, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.aXYSYCVY = true;
            weea2.JmXmcSi jmXmcSi = this.zDWsfFRp;
            jmXmcSi.q1ORKN = backoffPolicy;
            jmXmcSi.yxejkub(timeUnit.toMillis(j10));
            return dUI84();
        }

        public MY3jR uTIfLNK0(long j10, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.zDWsfFRp.dUI84 = timeUnit.toMillis(j10);
            if (LongCompanionObject.MAX_VALUE - System.currentTimeMillis() > this.zDWsfFRp.dUI84) {
                return dUI84();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final MY3jR uYRSwDm(XbU7b inputData) {
            Intrinsics.checkNotNullParameter(inputData, "inputData");
            this.zDWsfFRp.ivfTYNl = inputData;
            return dUI84();
        }

        public final boolean zDWsfFRp() {
            return this.aXYSYCVY;
        }

        public final MY3jR zPJpxWz(N1vNRFSd constraints) {
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            this.zDWsfFRp.zPJpxWz = constraints;
            return dUI84();
        }
    }

    public CWlPQz9u(UUID id2, weea2.JmXmcSi workSpec, Set tags) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = workSpec;
        this.eLbhX59K = tags;
    }

    public final String aXYSYCVY() {
        String string = eszJ2B0a().toString();
        Intrinsics.checkNotNullExpressionValue(string, "id.toString()");
        return string;
    }

    public final Set eLbhX59K() {
        return this.eLbhX59K;
    }

    public UUID eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final weea2.JmXmcSi zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
