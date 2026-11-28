package androidx.compose.runtime.snapshots;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends androidx.compose.runtime.snapshots.RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Function1<Object, Unit> $readObserver;
        final /* synthetic */ Function1<Object, Unit> $writeObserver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Function1<Object, Unit> function1, Function1<Object, Unit> function2) {
            super(1);
            this.$readObserver = function1;
            this.$writeObserver = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.snapshots.RFQ3AA8 invoke(SFMiYa sFMiYa) {
            int i10;
            synchronized (VI3TfJlk.ceTXybVl()) {
                i10 = VI3TfJlk.ivfTYNl;
                VI3TfJlk.ivfTYNl = i10 + 1;
            }
            return new androidx.compose.runtime.snapshots.RFQ3AA8(i10, sFMiYa, this.$readObserver, this.$writeObserver);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0501MY3jR extends Lambda implements Function1 {
        final /* synthetic */ List<Function1<Object, Unit>> $it;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0501MY3jR(List<? extends Function1<Object, Unit>> list) {
            super(1);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m184invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m184invoke(Object obj) {
            List<Function1<Object, Unit>> list = this.$it;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                list.get(i10).invoke(obj);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Function1<Object, Unit> $readObserver;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Function1<Object, Unit> function1) {
            super(1);
            this.$readObserver = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public final GU39Hcg invoke(SFMiYa sFMiYa) {
            int i10;
            synchronized (VI3TfJlk.ceTXybVl()) {
                i10 = VI3TfJlk.ivfTYNl;
                VI3TfJlk.ivfTYNl = i10 + 1;
            }
            return new GU39Hcg(i10, sFMiYa, this.$readObserver);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MY3jR(int i10, SFMiYa sFMiYa) {
        Function1 c0501MY3jR;
        synchronized (VI3TfJlk.ceTXybVl()) {
            List list = VI3TfJlk.rjljd6i;
            c0501MY3jR = (Function1) CollectionsKt.singleOrNull(list);
            c0501MY3jR = c0501MY3jR == null ? new C0501MY3jR(list) : c0501MY3jR;
        }
        super(i10, sFMiYa, null, c0501MY3jR);
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8, androidx.compose.runtime.snapshots.Lx1jI
    public Lx1jI c1pvtY(Function1 function1) {
        return VI3TfJlk.oqgjooY(new RFQ3AA8(function1));
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8, androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: hOK23P5, reason: merged with bridge method [inline-methods] */
    public Void uTIfLNK0(Lx1jI lx1jI) {
        LksRT6.aXYSYCVY();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8
    public androidx.compose.runtime.snapshots.RFQ3AA8 sVizei(Function1 function1, Function1 function2) {
        return (androidx.compose.runtime.snapshots.RFQ3AA8) VI3TfJlk.oqgjooY(new AAnYcst(function1, function2));
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8
    public Bv3FS wtGiK9b() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8, androidx.compose.runtime.snapshots.Lx1jI
    /* JADX INFO: renamed from: yiLiUsMh, reason: merged with bridge method [inline-methods] */
    public Void uYRSwDm(Lx1jI lx1jI) {
        LksRT6.aXYSYCVY();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8, androidx.compose.runtime.snapshots.Lx1jI
    public void yxejkub() {
        VI3TfJlk.nyeBEo();
    }

    @Override // androidx.compose.runtime.snapshots.RFQ3AA8, androidx.compose.runtime.snapshots.Lx1jI
    public void zDWsfFRp() {
        synchronized (VI3TfJlk.ceTXybVl()) {
            rJCQt16();
            Unit unit = Unit.INSTANCE;
        }
    }
}
