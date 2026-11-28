package p072c8;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.HicDZW;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class GAJbYy implements ANdw3bYe {
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public final JQAVH aXYSYCVY;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List eszJ2B0a() {
            return CollectionsKt.emptyList();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_recent_payee_details` (`row_id`,`payeeName`,`payeeContactNumber`,`imageResource`,`amount`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w statement, ArqY6z entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.sMxPLer(1, entity.b());
            String strE = entity.e();
            if (strE == null) {
                statement.eImdmIyv(2);
            } else {
                statement.mdZSo(2, strE);
            }
            String strD = entity.d();
            if (strD == null) {
                statement.eImdmIyv(3);
            } else {
                statement.mdZSo(3, strD);
            }
            String strC = entity.c();
            if (strC == null) {
                statement.eImdmIyv(4);
            } else {
                statement.mdZSo(4, strC);
            }
            String strA = entity.a();
            if (strA == null) {
                statement.eImdmIyv(5);
            } else {
                statement.mdZSo(5, strA);
            }
            String strF = entity.f();
            if (strF == null) {
                statement.eImdmIyv(6);
            } else {
                statement.mdZSo(6, strF);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f640a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f642c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(List list, Continuation continuation) {
            super(1, continuation);
            this.f642c = list;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation continuation) {
            return ((RFQ3AA8) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return GAJbYy.this.new RFQ3AA8(this.f642c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f640a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GAJbYy gAJbYy = GAJbYy.this;
                List list = this.f642c;
                this.f640a = 1;
                if (ANdw3bYe.MY3jR.eszJ2B0a(gAJbYy, list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public GAJbYy(Qq2TyU2J __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.eszJ2B0a = __db;
        this.aXYSYCVY = new MY3jR();
    }

    public static final Unit ivfTYNl(String str, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final List osx7Pl0E(String str, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "row_id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeName");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeContactNumber");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "imageResource");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "amount");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "timestamp");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new ArqY6z(lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final Unit zDWsfFRp(GAJbYy gAJbYy, List list, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        gAJbYy.aXYSYCVY.insert(_connection, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    @Override // p072c8.ANdw3bYe
    public HicDZW a() {
        final String str = "SELECT * FROM pb_recent_payee_details";
        return androidx.room.coroutines.JQAVH.eszJ2B0a(this.eszJ2B0a, false, new String[]{"pb_recent_payee_details"}, new Function1() { // from class: c8.I8loLBkM
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GAJbYy.osx7Pl0E(str, (AAnYcst) obj);
            }
        });
    }

    @Override // p072c8.ANdw3bYe
    public Object aXYSYCVY(List list, Continuation continuation) {
        Object objIvfTYNl = androidx.room.util.AAnYcst.ivfTYNl(this.eszJ2B0a, new RFQ3AA8(list, null), continuation);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    @Override // p072c8.ANdw3bYe
    public Object eLbhX59K(Continuation continuation) {
        final String str = "DELETE from pb_recent_payee_details";
        Object objOsx7Pl0E = androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: c8.LV4CzgpJ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GAJbYy.ivfTYNl(str, (AAnYcst) obj);
            }
        }, continuation);
        return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : Unit.INSTANCE;
    }

    @Override // p072c8.ANdw3bYe
    public Object eszJ2B0a(final List list, Continuation continuation) {
        Object objOsx7Pl0E = androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: c8.SiyNFU
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GAJbYy.zDWsfFRp(this.njNibPNp, list, (AAnYcst) obj);
            }
        }, continuation);
        return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : Unit.INSTANCE;
    }
}
