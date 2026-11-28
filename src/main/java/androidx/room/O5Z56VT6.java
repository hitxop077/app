package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 {
    public final NUIvmoc aXYSYCVY;
    public VVpVRy dUI84;
    public final Context eLbhX59K;
    public final String eszJ2B0a;
    public final AtomicBoolean ivfTYNl;
    public final kotlinx.coroutines.flow.AliKj1I oZ7qYn;
    public int osx7Pl0E;
    public final ServiceConnection qLLw0g;
    public final RFQ3AA8 rjljd6i;
    public final kotlinx.coroutines.QLaNltKD zDWsfFRp;
    public final Bv3FS zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Bv3FS.MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ String[] $tables;
            Object L$0;
            int label;
            final /* synthetic */ O5Z56VT6 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String[] strArr, O5Z56VT6 o5z56vt6, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$tables = strArr;
                this.this$0 = o5z56vt6;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$tables, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Set set;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String[] strArr = this.$tables;
                    Set of2 = SetsKt.setOf(Arrays.copyOf(strArr, strArr.length));
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0.oZ7qYn;
                    this.L$0 = of2;
                    this.label = 1;
                    if (aliKj1I.emit(of2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    set = of2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    set = (Set) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.rjljd6i().n84TFkA9(set);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AAnYcst() {
        }

        @Override // androidx.room.Bv3FS
        public void eTQUrp(String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            kotlinx.coroutines.Lx1jI.zDWsfFRp(O5Z56VT6.this.zDWsfFRp, null, null, new MY3jR(tables, O5Z56VT6.this, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ServiceConnection {
        public LNd998w() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            O5Z56VT6.this.dUI84 = VVpVRy.MY3jR.m8rcW6(service);
            O5Z56VT6.this.zPJpxWz();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            O5Z56VT6.this.dUI84 = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ String[] vo5p9AUA;

        /* JADX INFO: renamed from: androidx.room.O5Z56VT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0691MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ String[] vo5p9AUA;

            /* JADX INFO: renamed from: androidx.room.O5Z56VT6$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0692MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C0692MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0691MY3jR.this.emit(null, this);
                }
            }

            public C0691MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, String[] strArr) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = strArr;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C0692MY3jR c0692MY3jR;
                if (continuation instanceof C0692MY3jR) {
                    c0692MY3jR = (C0692MY3jR) continuation;
                    int i10 = c0692MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0692MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0692MY3jR = new C0692MY3jR(continuation);
                    }
                } else {
                    c0692MY3jR = new C0692MY3jR(continuation);
                }
                Object obj2 = c0692MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0692MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Set set = (Set) obj;
                    Set setCreateSetBuilder = SetsKt.createSetBuilder();
                    for (String str : this.vo5p9AUA) {
                        Iterator it2 = set.iterator();
                        while (it2.hasNext()) {
                            if (StringsKt.equals(str, (String) it2.next(), true)) {
                                setCreateSetBuilder.add(str);
                            }
                        }
                    }
                    Set setBuild = SetsKt.build(setCreateSetBuilder);
                    if (setBuild.isEmpty()) {
                        setBuild = null;
                    }
                    if (setBuild != null) {
                        c0692MY3jR.label = 1;
                        if (jqavh.emit(setBuild, c0692MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW, String[] strArr) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = strArr;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C0691MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends NUIvmoc.AAnYcst {
        public RFQ3AA8(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.NUIvmoc.AAnYcst
        public boolean aXYSYCVY() {
            return true;
        }

        @Override // androidx.room.NUIvmoc.AAnYcst
        public void eLbhX59K(Set tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            if (O5Z56VT6.this.ivfTYNl.get()) {
                return;
            }
            try {
                VVpVRy vVpVRy = O5Z56VT6.this.dUI84;
                if (vVpVRy != null) {
                    vVpVRy.tLvuDX9(O5Z56VT6.this.osx7Pl0E, (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException unused) {
            }
        }
    }

    public O5Z56VT6(Context context, String name, NUIvmoc invalidationTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(invalidationTracker, "invalidationTracker");
        this.eszJ2B0a = name;
        this.aXYSYCVY = invalidationTracker;
        this.eLbhX59K = context.getApplicationContext();
        this.zDWsfFRp = invalidationTracker.mTWLV().getCoroutineScope();
        this.ivfTYNl = new AtomicBoolean(true);
        this.oZ7qYn = kotlinx.coroutines.flow.RNKsLmd.eszJ2B0a(0, 0, kotlinx.coroutines.channels.MY3jR.SUSPEND);
        this.rjljd6i = new RFQ3AA8(invalidationTracker.rJCQt16());
        this.zPJpxWz = new AAnYcst();
        this.qLLw0g = new LNd998w();
    }

    public final kotlinx.coroutines.flow.HicDZW oZ7qYn(String[] resolvedTableNames) {
        Intrinsics.checkNotNullParameter(resolvedTableNames, "resolvedTableNames");
        return new MY3jR(this.oZ7qYn, resolvedTableNames);
    }

    public final void q1ORKN() {
        if (this.ivfTYNl.compareAndSet(false, true)) {
            this.aXYSYCVY.nyeBEo(this.rjljd6i);
            try {
                VVpVRy vVpVRy = this.dUI84;
                if (vVpVRy != null) {
                    vVpVRy.o8XBpFs(this.zPJpxWz, this.osx7Pl0E);
                }
            } catch (RemoteException unused) {
            }
            this.eLbhX59K.unbindService(this.qLLw0g);
        }
    }

    public final void qLLw0g(Intent serviceIntent) {
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        if (this.ivfTYNl.compareAndSet(true, false)) {
            this.eLbhX59K.bindService(serviceIntent, this.qLLw0g, 1);
            this.aXYSYCVY.zPJpxWz(this.rjljd6i);
        }
    }

    public final NUIvmoc rjljd6i() {
        return this.aXYSYCVY;
    }

    public final void zPJpxWz() {
        try {
            VVpVRy vVpVRy = this.dUI84;
            if (vVpVRy != null) {
                this.osx7Pl0E = vVpVRy.p5ixf7A(this.zPJpxWz, this.eszJ2B0a);
            }
        } catch (RemoteException unused) {
        }
    }
}
