package androidx.room.paging;

import androidx.paging.ECK8f;
import androidx.paging.ZTkvew3;
import androidx.room.CWlPQz9u;
import androidx.room.Qq2TyU2J;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 extends ECK8f {
    public final CWlPQz9u aXYSYCVY;
    public final Qq2TyU2J eLbhX59K;
    public final AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function3, SuspendFunction {
        public MY3jR(Object obj) {
            super(3, obj, RFQ3AA8.class, "convertRows", "convertRows(Landroidx/room/RoomRawQuery;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        public final Object invoke(CWlPQz9u cWlPQz9u, int i10, Continuation<? super List<Object>> continuation) {
            return ((RFQ3AA8) this.receiver).rjljd6i(cWlPQz9u, i10, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((CWlPQz9u) obj, ((Number) obj2).intValue(), (Continuation<? super List<Object>>) obj3);
        }
    }

    public RFQ3AA8(CWlPQz9u sourceQuery, Qq2TyU2J db2, String... tables) {
        Intrinsics.checkNotNullParameter(sourceQuery, "sourceQuery");
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(tables, "tables");
        this.aXYSYCVY = sourceQuery;
        this.eLbhX59K = db2;
        this.zDWsfFRp = new AAnYcst(tables, this, new MY3jR(this));
    }

    public static /* synthetic */ Object uTIfLNK0(RFQ3AA8 rfq3aa8, ECK8f.MY3jR mY3jR, Continuation continuation) {
        return rfq3aa8.zDWsfFRp.qLLw0g(mY3jR, continuation);
    }

    @Override // androidx.paging.ECK8f
    public boolean aXYSYCVY() {
        return true;
    }

    @Override // androidx.paging.ECK8f
    public Object osx7Pl0E(ECK8f.MY3jR mY3jR, Continuation continuation) {
        return uTIfLNK0(this, mY3jR, continuation);
    }

    public final CWlPQz9u q1ORKN() {
        return this.aXYSYCVY;
    }

    @Override // androidx.paging.ECK8f
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public Integer zDWsfFRp(ZTkvew3 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return androidx.room.paging.util.MY3jR.eszJ2B0a(state);
    }

    public abstract Object rjljd6i(CWlPQz9u cWlPQz9u, int i10, Continuation continuation);

    public final Qq2TyU2J zPJpxWz() {
        return this.eLbhX59K;
    }
}
