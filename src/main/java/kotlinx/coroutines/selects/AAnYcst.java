package kotlinx.coroutines.selects;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function3 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(3, AAnYcst.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((AAnYcst) obj, (Lx1jI) obj2, obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(AAnYcst aAnYcst, Lx1jI lx1jI, Object obj) {
            aAnYcst.zDWsfFRp(lx1jI, obj);
        }
    }

    public AAnYcst(long j10) {
        this.eszJ2B0a = j10;
    }

    public static final void ivfTYNl(Lx1jI lx1jI, AAnYcst aAnYcst) {
        lx1jI.osx7Pl0E(aAnYcst, Unit.INSTANCE);
    }

    public final N1vNRFSd eLbhX59K() {
        MY3jR mY3jR = MY3jR.INSTANCE;
        Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        return new XbU7b(this, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(mY3jR, 3), null, 4, null);
    }

    public final void zDWsfFRp(final Lx1jI lx1jI, Object obj) {
        if (this.eszJ2B0a <= 0) {
            lx1jI.eLbhX59K(Unit.INSTANCE);
            return;
        }
        Runnable runnable = new Runnable() { // from class: kotlinx.coroutines.selects.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AAnYcst.ivfTYNl(lx1jI, this);
            }
        };
        Intrinsics.checkNotNull(lx1jI, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        JQAVH jqavh = (JQAVH) lx1jI;
        CoroutineContext context = jqavh.getContext();
        jqavh.zDWsfFRp(VX4rr.eLbhX59K(context).rJCQt16(this.eszJ2B0a, runnable, context));
    }
}
