package p269io.ktor.util.pipeline;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final List osx7Pl0E = new ArrayList();
    public final JQAVH aXYSYCVY;
    public List eLbhX59K;
    public final HicDZW eszJ2B0a;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(HicDZW phase, JQAVH relation, List interceptors) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(relation, "relation");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.eszJ2B0a = phase;
        this.aXYSYCVY = relation;
        this.eLbhX59K = interceptors;
        this.zDWsfFRp = true;
    }

    public final void aXYSYCVY(List destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        List list = this.eLbhX59K;
        if (destination instanceof ArrayList) {
            ArrayList arrayList = (ArrayList) destination;
            arrayList.ensureCapacity(arrayList.size() + list.size());
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            destination.add(list.get(i10));
        }
    }

    public final int dUI84() {
        return this.eLbhX59K.size();
    }

    public final List eLbhX59K() {
        return CollectionsKt.toMutableList((Collection) this.eLbhX59K);
    }

    public final void eszJ2B0a(Function3 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (this.zDWsfFRp) {
            zDWsfFRp();
        }
        this.eLbhX59K.add(interceptor);
    }

    public final HicDZW ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean oZ7qYn() {
        return this.eLbhX59K.isEmpty();
    }

    public final JQAVH osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final List rjljd6i() {
        this.zDWsfFRp = true;
        return this.eLbhX59K;
    }

    public String toString() {
        return "Phase `" + this.eszJ2B0a.eszJ2B0a() + "`, " + dUI84() + " handlers";
    }

    public final void zDWsfFRp() {
        this.eLbhX59K = eLbhX59K();
        this.zDWsfFRp = false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RFQ3AA8(HicDZW phase, JQAVH relation) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(relation, "relation");
        List list = osx7Pl0E;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<@[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<io.ktor.util.pipeline.PipelineContext<TSubject of io.ktor.util.pipeline.PhaseContent, Call of io.ktor.util.pipeline.PhaseContent>, TSubject of io.ktor.util.pipeline.PhaseContent, kotlin.Unit>>");
        this(phase, relation, TypeIntrinsics.asMutableList(list));
        if (!list.isEmpty()) {
            throw new IllegalStateException("The shared empty array list has been modified");
        }
    }
}
