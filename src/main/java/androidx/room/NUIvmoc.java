package androidx.room;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NUIvmoc {
    public static final MY3jR yxejkub = new MY3jR(null);
    public final Map aXYSYCVY;
    public final ReentrantLock dUI84;
    public final Map eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;
    public final IJQvNt ivfTYNl;
    public androidx.room.support.AAnYcst oZ7qYn;
    public final Map osx7Pl0E;
    public Intent q1ORKN;
    public final SFMiYa qLLw0g;
    public final Function0 rjljd6i;
    public O5Z56VT6 uTIfLNK0;
    public final Object uYRSwDm;
    public final String[] zDWsfFRp;
    public final Function0 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class AAnYcst {
        public final String[] eszJ2B0a;

        public AAnYcst(String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            this.eszJ2B0a = tables;
        }

        public boolean aXYSYCVY() {
            return false;
        }

        public abstract void eLbhX59K(Set set);

        public final String[] eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w extends FunctionReferenceImpl implements Function1 {
        public LNd998w(Object obj) {
            super(1, obj, NUIvmoc.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Set<Integer>) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Set<Integer> p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((NUIvmoc) this.receiver).oyaOvpOs(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IJQvNt iJQvNt = NUIvmoc.this.ivfTYNl;
                this.label = 1;
                if (iJQvNt.eImdmIyv(this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IJQvNt iJQvNt = NUIvmoc.this.ivfTYNl;
                this.label = 1;
                if (iJQvNt.eImdmIyv(this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NUIvmoc.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                NUIvmoc nUIvmoc = NUIvmoc.this;
                this.label = 1;
                if (nUIvmoc.fk0tr(this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function0 {
        public XbU7b(Object obj) {
            super(0, obj, NUIvmoc.class, "onAutoCloseCallback", "onAutoCloseCallback()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m302invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m302invoke() {
            ((NUIvmoc) this.receiver).bsO5Vo();
        }
    }

    public NUIvmoc(Qq2TyU2J database, Map shadowTablesMap, Map viewTables, String... tableNames) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(shadowTablesMap, "shadowTablesMap");
        Intrinsics.checkNotNullParameter(viewTables, "viewTables");
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        this.eszJ2B0a = database;
        this.aXYSYCVY = shadowTablesMap;
        this.eLbhX59K = viewTables;
        this.zDWsfFRp = tableNames;
        IJQvNt iJQvNt = new IJQvNt(database, shadowTablesMap, viewTables, tableNames, database.getUseTempTrackingTable$room_runtime_release(), new LNd998w(this));
        this.ivfTYNl = iJQvNt;
        this.osx7Pl0E = new LinkedHashMap();
        this.dUI84 = new ReentrantLock();
        this.rjljd6i = new Function0() { // from class: androidx.room.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.c1pvtY(this.njNibPNp);
            }
        };
        this.zPJpxWz = new Function0() { // from class: androidx.room.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.sMxPLer(this.njNibPNp);
            }
        };
        this.qLLw0g = new SFMiYa(database);
        this.uYRSwDm = new Object();
        iJQvNt.bsO5Vo(new Function0() { // from class: androidx.room.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(NUIvmoc.zDWsfFRp(this.njNibPNp));
            }
        });
    }

    public static final Unit c1pvtY(NUIvmoc nUIvmoc) {
        androidx.room.support.AAnYcst aAnYcst = nUIvmoc.oZ7qYn;
        if (aAnYcst != null) {
            aAnYcst.zPJpxWz();
        }
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(NUIvmoc nUIvmoc) {
        androidx.room.support.AAnYcst aAnYcst = nUIvmoc.oZ7qYn;
        if (aAnYcst != null) {
            aAnYcst.dUI84();
        }
        return Unit.INSTANCE;
    }

    public static final boolean zDWsfFRp(NUIvmoc nUIvmoc) {
        return !nUIvmoc.eszJ2B0a.inCompatibilityMode$room_runtime_release() || nUIvmoc.eszJ2B0a.isOpenInternal();
    }

    public final void bsO5Vo() {
        synchronized (this.uYRSwDm) {
            try {
                O5Z56VT6 o5z56vt6 = this.uTIfLNK0;
                if (o5z56vt6 != null) {
                    List listYxejkub = yxejkub();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listYxejkub) {
                        if (!((AAnYcst) obj).aXYSYCVY()) {
                            arrayList.add(obj);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        o5z56vt6.q1ORKN();
                    }
                }
                this.ivfTYNl.oyaOvpOs();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Object eImdmIyv(String[] strArr, Continuation continuation) {
        return this.ivfTYNl.jAM6dcNA(strArr, this.rjljd6i, this.zPJpxWz, continuation);
    }

    public void eTQUrp() {
        this.ivfTYNl.rtsRj(this.rjljd6i, this.zPJpxWz);
    }

    public final Object fk0tr(Continuation continuation) {
        if (this.eszJ2B0a.inCompatibilityMode$room_runtime_release() && !this.eszJ2B0a.isOpenInternal()) {
            return Unit.INSTANCE;
        }
        Object objEImdmIyv = this.ivfTYNl.eImdmIyv(continuation);
        return objEImdmIyv == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEImdmIyv : Unit.INSTANCE;
    }

    public final void gA0EO() {
        O5Z56VT6 o5z56vt6 = this.uTIfLNK0;
        if (o5z56vt6 != null) {
            o5z56vt6.q1ORKN();
        }
    }

    public final void jAM6dcNA(Context context, String name, Intent serviceIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        this.q1ORKN = serviceIntent;
        this.uTIfLNK0 = new O5Z56VT6(context, name, this);
    }

    public final void jdF33N(androidx.room.support.AAnYcst autoCloser) {
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.oZ7qYn = autoCloser;
        autoCloser.uYRSwDm(new XbU7b(this));
    }

    public final void mK94T() {
        this.ivfTYNl.rtsRj(this.rjljd6i, this.zPJpxWz);
    }

    public final Qq2TyU2J mTWLV() {
        return this.eszJ2B0a;
    }

    public final void n84TFkA9(Set tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        ReentrantLock reentrantLock = this.dUI84;
        reentrantLock.lock();
        try {
            List<Jg4Z0Io9> list = CollectionsKt.toList(this.osx7Pl0E.values());
            reentrantLock.unlock();
            for (Jg4Z0Io9 jg4Z0Io9 : list) {
                if (!jg4Z0Io9.eszJ2B0a().aXYSYCVY()) {
                    jg4Z0Io9.zDWsfFRp(tables);
                }
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public void nyeBEo(AAnYcst observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (wtGiK9b(observer)) {
            androidx.room.coroutines.SFMiYa.eszJ2B0a(new N1vNRFSd(null));
        }
    }

    public void oZ7qYn(AAnYcst observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (rjljd6i(observer)) {
            androidx.room.coroutines.SFMiYa.eszJ2B0a(new RFQ3AA8(null));
        }
    }

    public final void oyaOvpOs(Set set) {
        ReentrantLock reentrantLock = this.dUI84;
        reentrantLock.lock();
        try {
            List list = CollectionsKt.toList(this.osx7Pl0E.values());
            reentrantLock.unlock();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((Jg4Z0Io9) it2.next()).eLbhX59K(set);
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final kotlinx.coroutines.flow.HicDZW q1ORKN(String[] tables, boolean z10) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        Pair pairMK94T = this.ivfTYNl.mK94T(tables);
        String[] strArr = (String[]) pairMK94T.component1();
        kotlinx.coroutines.flow.HicDZW hicDZWUTIfLNK0 = this.ivfTYNl.uTIfLNK0(strArr, (int[]) pairMK94T.component2(), z10);
        O5Z56VT6 o5z56vt6 = this.uTIfLNK0;
        kotlinx.coroutines.flow.HicDZW hicDZWOZ7qYn = o5z56vt6 != null ? o5z56vt6.oZ7qYn(strArr) : null;
        return hicDZWOZ7qYn != null ? kotlinx.coroutines.flow.Lx1jI.sVizei(hicDZWUTIfLNK0, hicDZWOZ7qYn) : hicDZWUTIfLNK0;
    }

    public void qLLw0g(AAnYcst observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        oZ7qYn(new D4KLUvX(this, observer));
    }

    public final String[] rJCQt16() {
        return this.zDWsfFRp;
    }

    public final boolean rjljd6i(AAnYcst aAnYcst) {
        Pair pairMK94T = this.ivfTYNl.mK94T(aAnYcst.eszJ2B0a());
        String[] strArr = (String[]) pairMK94T.component1();
        int[] iArr = (int[]) pairMK94T.component2();
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(aAnYcst, iArr, strArr);
        ReentrantLock reentrantLock = this.dUI84;
        reentrantLock.lock();
        try {
            Jg4Z0Io9 jg4Z0Io10 = this.osx7Pl0E.containsKey(aAnYcst) ? (Jg4Z0Io9) MapsKt.getValue(this.osx7Pl0E, aAnYcst) : (Jg4Z0Io9) this.osx7Pl0E.put(aAnYcst, jg4Z0Io9);
            reentrantLock.unlock();
            return jg4Z0Io10 == null && this.ivfTYNl.mTWLV(iArr);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void rtsRj(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.ivfTYNl.q1ORKN(connection);
        synchronized (this.uYRSwDm) {
            try {
                O5Z56VT6 o5z56vt6 = this.uTIfLNK0;
                if (o5z56vt6 != null) {
                    Intent intent = this.q1ORKN;
                    if (intent == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    o5z56vt6.qLLw0g(intent);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public androidx.lifecycle.ZKBAd uTIfLNK0(String[] tableNames, boolean z10, Callable computeFunction) {
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(computeFunction, "computeFunction");
        this.ivfTYNl.mK94T(tableNames);
        return this.qLLw0g.eszJ2B0a(tableNames, z10, computeFunction);
    }

    public final androidx.lifecycle.ZKBAd uYRSwDm(String[] tableNames, boolean z10, Function1 computeFunction) {
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        Intrinsics.checkNotNullParameter(computeFunction, "computeFunction");
        this.ivfTYNl.mK94T(tableNames);
        return this.qLLw0g.aXYSYCVY(tableNames, z10, computeFunction);
    }

    public final boolean wtGiK9b(AAnYcst aAnYcst) {
        ReentrantLock reentrantLock = this.dUI84;
        reentrantLock.lock();
        try {
            Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) this.osx7Pl0E.remove(aAnYcst);
            reentrantLock.unlock();
            return jg4Z0Io9 != null && this.ivfTYNl.rJCQt16(jg4Z0Io9.aXYSYCVY());
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final List yxejkub() {
        ReentrantLock reentrantLock = this.dUI84;
        reentrantLock.lock();
        try {
            return CollectionsKt.toList(this.osx7Pl0E.keySet());
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void z3luKc() {
        androidx.room.coroutines.SFMiYa.eszJ2B0a(new W7Cnq5(null));
    }

    public final void zPJpxWz(AAnYcst observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!observer.aXYSYCVY()) {
            throw new IllegalStateException("isRemote was false of observer argument");
        }
        rjljd6i(observer);
    }
}
