package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.S104V;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Qq2TyU2J {
    public static final RFQ3AA8 Companion = new RFQ3AA8(null);
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private androidx.room.support.AAnYcst autoCloser;
    private IMpOqqn connectionManager;
    private kotlinx.coroutines.QLaNltKD coroutineScope;
    private Executor internalQueryExecutor;
    private NUIvmoc internalTracker;
    private Executor internalTransactionExecutor;
    protected List<? extends AAnYcst> mCallbacks;
    protected volatile pg42gf77.RFQ3AA8 mDatabase;
    private CoroutineContext transactionContext;
    private final rw06e.MY3jR closeBarrier = new rw06e.MY3jR(new W7Cnq5(this));
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();
    private final Map<KClass<?>, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static abstract class AAnYcst {
        public void onCreate(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public void onDestructiveMigration(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public void onOpen(pg42gf77.RFQ3AA8 db2) {
            Intrinsics.checkNotNullParameter(db2, "db");
        }

        public void onCreate(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof androidx.room.driver.MY3jR) {
                onCreate(((androidx.room.driver.MY3jR) connection).eszJ2B0a());
            }
        }

        public void onDestructiveMigration(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof androidx.room.driver.MY3jR) {
                onDestructiveMigration(((androidx.room.driver.MY3jR) connection).eszJ2B0a());
            }
        }

        public void onOpen(subv8.AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            if (connection instanceof androidx.room.driver.MY3jR) {
                onOpen(((androidx.room.driver.MY3jR) connection).eszJ2B0a());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $hasForeignKeys;
        final /* synthetic */ String[] $tableNames;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $hasForeignKeys;
            final /* synthetic */ String[] $tableNames;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ Qq2TyU2J this$0;

            /* JADX INFO: renamed from: androidx.room.Qq2TyU2J$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0693MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ boolean $hasForeignKeys;
                final /* synthetic */ String[] $tableNames;
                int I$0;
                int I$1;
                private /* synthetic */ Object L$0;
                Object L$1;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0693MY3jR(boolean z10, String[] strArr, Continuation<? super C0693MY3jR> continuation) {
                    super(2, continuation);
                    this.$hasForeignKeys = z10;
                    this.$tableNames = strArr;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0693MY3jR c0693MY3jR = new C0693MY3jR(this.$hasForeignKeys, this.$tableNames, continuation);
                    c0693MY3jR.L$0 = obj;
                    return c0693MY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(DrXCNOo9 drXCNOo9, Continuation<? super Unit> continuation) {
                    return ((C0693MY3jR) create(drXCNOo9, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:17:0x0051  */
                /* JADX WARN: Code duplicated, block: B:21:0x007c  */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
                
                    if (androidx.room.TPlO3.aXYSYCVY(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0077, code lost:
                
                    if (androidx.room.TPlO3.aXYSYCVY(r6, r10, r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Instruction removed from duplicated block: B:17:0x0051, please report this as an issue */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0077 -> B:20:0x007a). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                    /*
                        r9 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r9.label
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L2e
                        if (r1 == r3) goto L26
                        if (r1 != r2) goto L1e
                        int r1 = r9.I$1
                        int r4 = r9.I$0
                        java.lang.Object r5 = r9.L$1
                        java.lang.String[] r5 = (java.lang.String[]) r5
                        java.lang.Object r6 = r9.L$0
                        androidx.room.DrXCNOo9 r6 = (androidx.room.DrXCNOo9) r6
                        kotlin.ResultKt.throwOnFailure(r10)
                        goto L7a
                    L1e:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r0)
                        throw r10
                    L26:
                        java.lang.Object r1 = r9.L$0
                        androidx.room.DrXCNOo9 r1 = (androidx.room.DrXCNOo9) r1
                        kotlin.ResultKt.throwOnFailure(r10)
                        goto L47
                    L2e:
                        kotlin.ResultKt.throwOnFailure(r10)
                        java.lang.Object r10 = r9.L$0
                        r1 = r10
                        androidx.room.DrXCNOo9 r1 = (androidx.room.DrXCNOo9) r1
                        boolean r10 = r9.$hasForeignKeys
                        if (r10 == 0) goto L47
                        r9.L$0 = r1
                        r9.label = r3
                        java.lang.String r10 = "PRAGMA defer_foreign_keys = TRUE"
                        java.lang.Object r10 = androidx.room.TPlO3.aXYSYCVY(r1, r10, r9)
                        if (r10 != r0) goto L47
                        goto L79
                    L47:
                        java.lang.String[] r10 = r9.$tableNames
                        int r4 = r10.length
                        r5 = 0
                        r6 = r1
                        r1 = r4
                        r4 = r5
                        r5 = r10
                    L4f:
                        if (r4 >= r1) goto L7c
                        r10 = r5[r4]
                        java.lang.StringBuilder r7 = new java.lang.StringBuilder
                        r7.<init>()
                        java.lang.String r8 = "DELETE FROM `"
                        r7.append(r8)
                        r7.append(r10)
                        r10 = 96
                        r7.append(r10)
                        java.lang.String r10 = r7.toString()
                        r9.L$0 = r6
                        r9.L$1 = r5
                        r9.I$0 = r4
                        r9.I$1 = r1
                        r9.label = r2
                        java.lang.Object r10 = androidx.room.TPlO3.aXYSYCVY(r6, r10, r9)
                        if (r10 != r0) goto L7a
                    L79:
                        return r0
                    L7a:
                        int r4 = r4 + r3
                        goto L4f
                    L7c:
                        kotlin.Unit r10 = kotlin.Unit.INSTANCE
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.room.Qq2TyU2J.GU39Hcg.MY3jR.C0693MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Qq2TyU2J qq2TyU2J, boolean z10, String[] strArr, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = qq2TyU2J;
                this.$hasForeignKeys = z10;
                this.$tableNames = strArr;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, this.$hasForeignKeys, this.$tableNames, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(B7egvu b7egvu, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(b7egvu, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x005f  */
            /* JADX WARN: Code duplicated, block: B:21:0x0071 A[PHI: r1
  0x0071: PHI (r1v7 androidx.room.B7egvu) = (r1v4 androidx.room.B7egvu), (r1v4 androidx.room.B7egvu), (r1v9 androidx.room.B7egvu) binds: [B:17:0x005d, B:19:0x006e, B:10:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:24:0x0088 A[PHI: r1
  0x0088: PHI (r1v10 androidx.room.B7egvu) = (r1v7 androidx.room.B7egvu), (r1v12 androidx.room.B7egvu) binds: [B:22:0x0085, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:27:0x0094 A[PHI: r1 r8
  0x0094: PHI (r1v13 androidx.room.B7egvu) = (r1v10 androidx.room.B7egvu), (r1v15 androidx.room.B7egvu) binds: [B:25:0x0091, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r8v14 java.lang.Object) = (r8v13 java.lang.Object), (r8v0 java.lang.Object) binds: [B:25:0x0091, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:29:0x009c  */
            /* JADX WARN: Code duplicated, block: B:32:0x00aa A[PHI: r1
  0x00aa: PHI (r1v16 androidx.room.B7egvu) = (r1v13 androidx.room.B7egvu), (r1v18 androidx.room.B7egvu) binds: [B:30:0x00a7, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00b5, code lost:
            
                if (androidx.room.TPlO3.aXYSYCVY(r1, "VACUUM", r7) == r0) goto L34;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    Method dump skipped, instruction units count: 214
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.Qq2TyU2J.GU39Hcg.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(boolean z10, String[] strArr, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$hasForeignKeys = z10;
            this.$tableNames = strArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Qq2TyU2J.this.new GU39Hcg(this.$hasForeignKeys, this.$tableNames, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                IMpOqqn iMpOqqn = Qq2TyU2J.this.connectionManager;
                if (iMpOqqn == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
                    iMpOqqn = null;
                }
                MY3jR mY3jR = new MY3jR(Qq2TyU2J.this, this.$hasForeignKeys, this.$tableNames, null);
                this.label = 1;
                if (iMpOqqn.f4bPf(false, mY3jR, this) == coroutine_suspended) {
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
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public enum LNd998w {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LNd998w> getEntries() {
            return $ENTRIES;
        }

        public final LNd998w resolve$room_runtime_release(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class MY3jR {
        public final Context aXYSYCVY;
        public String bsO5Vo;
        public Callable c1pvtY;
        public Executor dUI84;
        public subv8.RFQ3AA8 eImdmIyv;
        public final String eLbhX59K;
        public boolean eTQUrp;
        public final KClass eszJ2B0a;
        public final List ivfTYNl;
        public final List jAM6dcNA;
        public CoroutineContext mK94T;
        public Set mTWLV;
        public boolean n84TFkA9;
        public Executor oZ7qYn;
        public final List osx7Pl0E;
        public boolean oyaOvpOs;
        public Intent q1ORKN;
        public LNd998w qLLw0g;
        public final Set rJCQt16;
        public pg42gf77.LNd998w.RFQ3AA8 rjljd6i;
        public boolean rtsRj;
        public File sMxPLer;
        public long uTIfLNK0;
        public TimeUnit uYRSwDm;
        public final N1vNRFSd yxejkub;
        public final Function0 zDWsfFRp;
        public boolean zPJpxWz;

        public MY3jR(Context context, Class klass, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(klass, "klass");
            this.ivfTYNl = new ArrayList();
            this.osx7Pl0E = new ArrayList();
            this.qLLw0g = LNd998w.AUTOMATIC;
            this.uTIfLNK0 = -1L;
            this.yxejkub = new N1vNRFSd();
            this.mTWLV = new LinkedHashSet();
            this.rJCQt16 = new LinkedHashSet();
            this.jAM6dcNA = new ArrayList();
            this.rtsRj = true;
            this.eTQUrp = true;
            this.eszJ2B0a = JvmClassMappingKt.getKotlinClass(klass);
            this.aXYSYCVY = context;
            this.eLbhX59K = str;
            this.zDWsfFRp = null;
        }

        public MY3jR aXYSYCVY(lf2n1xp.AAnYcst... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (lf2n1xp.AAnYcst aAnYcst : migrations) {
                this.rJCQt16.add(Integer.valueOf(aAnYcst.startVersion));
                this.rJCQt16.add(Integer.valueOf(aAnYcst.endVersion));
            }
            this.yxejkub.aXYSYCVY((lf2n1xp.AAnYcst[]) Arrays.copyOf(migrations, migrations.length));
            return this;
        }

        public MY3jR dUI84(pg42gf77.LNd998w.RFQ3AA8 rfq3aa8) {
            this.rjljd6i = rfq3aa8;
            return this;
        }

        public MY3jR eLbhX59K() {
            this.zPJpxWz = true;
            return this;
        }

        public MY3jR eszJ2B0a(AAnYcst callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.ivfTYNl.add(callback);
            return this;
        }

        public MY3jR ivfTYNl() {
            this.rtsRj = false;
            this.oyaOvpOs = true;
            return this;
        }

        public MY3jR oZ7qYn(Executor executor) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            if (this.mK94T != null) {
                throw new IllegalArgumentException("This builder has already been configured with a CoroutineContext. A RoomDatabasecan only be configured with either an Executor or a CoroutineContext.");
            }
            this.dUI84 = executor;
            return this;
        }

        public MY3jR osx7Pl0E() {
            this.rtsRj = true;
            this.oyaOvpOs = true;
            return this;
        }

        public Qq2TyU2J zDWsfFRp() {
            pg42gf77.LNd998w.RFQ3AA8 sFMiYa;
            pg42gf77.LNd998w.RFQ3AA8 rfq3aa8;
            Qq2TyU2J qq2TyU2J;
            Executor executor = this.dUI84;
            if (executor == null && this.oZ7qYn == null) {
                Executor executorIvfTYNl = tggxc6x.MY3jR.ivfTYNl();
                this.oZ7qYn = executorIvfTYNl;
                this.dUI84 = executorIvfTYNl;
            } else if (executor != null && this.oZ7qYn == null) {
                this.oZ7qYn = executor;
            } else if (executor == null) {
                this.dUI84 = this.oZ7qYn;
            }
            AfGFIA.eLbhX59K(this.rJCQt16, this.mTWLV);
            subv8.RFQ3AA8 rfq3aa9 = this.eImdmIyv;
            if (rfq3aa9 == null && this.rjljd6i == null) {
                sFMiYa = new vs2fq.JQAVH();
            } else if (rfq3aa9 == null) {
                sFMiYa = this.rjljd6i;
            } else {
                if (this.rjljd6i != null) {
                    throw new IllegalArgumentException("A RoomDatabase cannot be configured with both a SQLiteDriver and a SupportOpenHelper.Factory.");
                }
                sFMiYa = null;
            }
            boolean z10 = this.uTIfLNK0 > 0;
            boolean z11 = (this.bsO5Vo == null && this.sMxPLer == null && this.c1pvtY == null) ? false : true;
            if (sFMiYa != null) {
                if (z10) {
                    if (this.eLbhX59K == null) {
                        throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
                    }
                    long j10 = this.uTIfLNK0;
                    TimeUnit timeUnit = this.uYRSwDm;
                    if (timeUnit == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    sFMiYa = new androidx.room.support.Bv3FS(sFMiYa, new androidx.room.support.AAnYcst(j10, timeUnit, null, 4, null));
                }
                if (z11) {
                    if (this.eLbhX59K == null) {
                        throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
                    }
                    String str = this.bsO5Vo;
                    int i10 = str == null ? 0 : 1;
                    File file = this.sMxPLer;
                    int i11 = file == null ? 0 : 1;
                    Callable callable = this.c1pvtY;
                    if (i10 + i11 + (callable != null ? 1 : 0) != 1) {
                        throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
                    }
                    sFMiYa = new androidx.room.support.SFMiYa(str, file, callable, sFMiYa);
                }
                rfq3aa8 = sFMiYa;
            } else {
                rfq3aa8 = null;
            }
            if (rfq3aa8 == null) {
                if (z10) {
                    throw new IllegalArgumentException("Auto Closing Database is not supported when an SQLiteDriver is configured.");
                }
                if (z11) {
                    throw new IllegalArgumentException("Pre-Package Database is not supported when an SQLiteDriver is configured.");
                }
            }
            Context context = this.aXYSYCVY;
            String str2 = this.eLbhX59K;
            N1vNRFSd n1vNRFSd = this.yxejkub;
            List list = this.ivfTYNl;
            boolean z12 = this.zPJpxWz;
            LNd998w lNd998wResolve$room_runtime_release = this.qLLw0g.resolve$room_runtime_release(context);
            Executor executor2 = this.dUI84;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.oZ7qYn;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            androidx.room.XbU7b xbU7b = new androidx.room.XbU7b(context, str2, rfq3aa8, n1vNRFSd, list, z12, lNd998wResolve$room_runtime_release, executor2, executor3, this.q1ORKN, this.rtsRj, this.oyaOvpOs, this.mTWLV, this.bsO5Vo, this.sMxPLer, this.c1pvtY, null, this.osx7Pl0E, this.jAM6dcNA, this.n84TFkA9, this.eImdmIyv, this.mK94T);
            xbU7b.osx7Pl0E(this.eTQUrp);
            Function0 function0 = this.zDWsfFRp;
            if (function0 == null || (qq2TyU2J = (Qq2TyU2J) function0.invoke()) == null) {
                qq2TyU2J = (Qq2TyU2J) androidx.room.util.W7Cnq5.aXYSYCVY(JvmClassMappingKt.getJavaClass(this.eszJ2B0a), null, 2, null);
            }
            qq2TyU2J.init(xbU7b);
            return qq2TyU2J;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class N1vNRFSd {
        public final Map eszJ2B0a = new LinkedHashMap();

        public void aXYSYCVY(lf2n1xp.AAnYcst... migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            for (lf2n1xp.AAnYcst aAnYcst : migrations) {
                eszJ2B0a(aAnYcst);
            }
        }

        public final Pair dUI84(int i10) {
            TreeMap treeMap = (TreeMap) this.eszJ2B0a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return TuplesKt.to(treeMap, treeMap.keySet());
        }

        public final boolean eLbhX59K(int i10, int i11) {
            return androidx.room.util.GU39Hcg.eszJ2B0a(this, i10, i11);
        }

        public final void eszJ2B0a(lf2n1xp.AAnYcst migration) {
            Intrinsics.checkNotNullParameter(migration, "migration");
            int i10 = migration.startVersion;
            int i11 = migration.endVersion;
            Map map = this.eszJ2B0a;
            Integer numValueOf = Integer.valueOf(i10);
            Object treeMap = map.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                map.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i11)));
                migration.toString();
            }
            treeMap2.put(Integer.valueOf(i11), migration);
        }

        public Map ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final Pair osx7Pl0E(int i10) {
            TreeMap treeMap = (TreeMap) this.eszJ2B0a.get(Integer.valueOf(i10));
            if (treeMap == null) {
                return null;
            }
            return TuplesKt.to(treeMap, treeMap.descendingKeySet());
        }

        public List zDWsfFRp(int i10, int i11) {
            return androidx.room.util.GU39Hcg.aXYSYCVY(this, i10, i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class W7Cnq5 extends FunctionReferenceImpl implements Function0 {
        public W7Cnq5(Object obj) {
            super(0, obj, Qq2TyU2J.class, "onClosed", "onClosed()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m303invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m303invoke() {
            ((Qq2TyU2J) this.receiver).q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static abstract class XbU7b {
    }

    public static final Unit dUI84(Qq2TyU2J qq2TyU2J, pg42gf77.RFQ3AA8 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        qq2TyU2J.zPJpxWz();
        return Unit.INSTANCE;
    }

    public static final Object mTWLV(Function0 function0, subv8.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return function0.invoke();
    }

    public static final pg42gf77.LNd998w oZ7qYn(Qq2TyU2J qq2TyU2J, androidx.room.XbU7b config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return qq2TyU2J.createOpenHelper(config);
    }

    public static /* synthetic */ Cursor query$default(Qq2TyU2J qq2TyU2J, pg42gf77.XbU7b xbU7b, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return qq2TyU2J.query(xbU7b, cancellationSignal);
    }

    public static final Unit rjljd6i(Qq2TyU2J qq2TyU2J, pg42gf77.RFQ3AA8 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        qq2TyU2J.qLLw0g();
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(Runnable runnable) {
        runnable.run();
        return Unit.INSTANCE;
    }

    public static final Object yxejkub(Callable callable) {
        return callable.call();
    }

    public final void addTypeConverter$room_runtime_release(KClass<?> kclass, Object converter) {
        Intrinsics.checkNotNullParameter(kclass, "kclass");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.typeConverters.put(kclass, converter);
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime_release()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (inCompatibilityMode$room_runtime_release() && !inTransaction() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated(message = "beginTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void beginTransaction() {
        assertNotMainThread();
        androidx.room.support.AAnYcst aAnYcst = this.autoCloser;
        if (aAnYcst == null) {
            zPJpxWz();
        } else {
            aAnYcst.oZ7qYn(new Function1() { // from class: androidx.room.ZKBAd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qq2TyU2J.dUI84(this.njNibPNp, (pg42gf77.RFQ3AA8) obj);
                }
            });
        }
    }

    public abstract void clearAllTables();

    public void close() {
        this.closeBarrier.aXYSYCVY();
    }

    public pg42gf77.W7Cnq5 compileStatement(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().elpzZmY().m8rcW6(sql);
    }

    public List<lf2n1xp.AAnYcst> createAutoMigrations(Map<KClass<? extends lf2n1xp.MY3jR>, ? extends lf2n1xp.MY3jR> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(autoMigrationSpecs.size()));
        Iterator<T> it2 = autoMigrationSpecs.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap.put(JvmClassMappingKt.getJavaClass((KClass) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    public final IMpOqqn createConnectionManager$room_runtime_release(androidx.room.XbU7b configuration) {
        UvR31Td uvR31Td;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        try {
            O0DWnU o0DWnUCreateOpenDelegate = createOpenDelegate();
            Intrinsics.checkNotNull(o0DWnUCreateOpenDelegate, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            uvR31Td = (UvR31Td) o0DWnUCreateOpenDelegate;
        } catch (NotImplementedError unused) {
            uvR31Td = null;
        }
        return uvR31Td == null ? new IMpOqqn(configuration, new Function1() { // from class: androidx.room.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Qq2TyU2J.oZ7qYn(this.njNibPNp, (XbU7b) obj);
            }
        }) : new IMpOqqn(configuration, uvR31Td);
    }

    public abstract NUIvmoc createInvalidationTracker();

    public O0DWnU createOpenDelegate() {
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    @Deprecated(message = "No longer implemented by generated")
    public pg42gf77.LNd998w createOpenHelper(androidx.room.XbU7b config) {
        Intrinsics.checkNotNullParameter(config, "config");
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    @Deprecated(message = "endTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void endTransaction() {
        androidx.room.support.AAnYcst aAnYcst = this.autoCloser;
        if (aAnYcst == null) {
            qLLw0g();
        } else {
            aAnYcst.oZ7qYn(new Function1() { // from class: androidx.room.AliKj1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qq2TyU2J.rjljd6i(this.njNibPNp, (pg42gf77.RFQ3AA8) obj);
                }
            });
        }
    }

    @Deprecated(message = "No longer implemented by generated")
    public List<lf2n1xp.AAnYcst> getAutoMigrations(Map<Class<? extends lf2n1xp.MY3jR>, lf2n1xp.MY3jR> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return CollectionsKt.emptyList();
    }

    public final rw06e.MY3jR getCloseBarrier$room_runtime_release() {
        return this.closeBarrier;
    }

    public final kotlinx.coroutines.QLaNltKD getCoroutineScope() {
        kotlinx.coroutines.QLaNltKD qLaNltKD = this.coroutineScope;
        if (qLaNltKD != null) {
            return qLaNltKD;
        }
        Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
        return null;
    }

    public NUIvmoc getInvalidationTracker() {
        NUIvmoc nUIvmoc = this.internalTracker;
        if (nUIvmoc != null) {
            return nUIvmoc;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalTracker");
        return null;
    }

    public final CoroutineContext getQueryContext() {
        kotlinx.coroutines.QLaNltKD qLaNltKD = this.coroutineScope;
        if (qLaNltKD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            qLaNltKD = null;
        }
        return qLaNltKD.getCoroutineContext();
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
        return null;
    }

    public Set<KClass<? extends lf2n1xp.MY3jR>> getRequiredAutoMigrationSpecClasses() {
        Set<Class<? extends lf2n1xp.MY3jR>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(requiredAutoMigrationSpecs, 10));
        Iterator<T> it2 = requiredAutoMigrationSpecs.iterator();
        while (it2.hasNext()) {
            arrayList.add(JvmClassMappingKt.getKotlinClass((Class) it2.next()));
        }
        return CollectionsKt.toSet(arrayList);
    }

    @Deprecated(message = "No longer implemented by generated")
    public Set<Class<? extends lf2n1xp.MY3jR>> getRequiredAutoMigrationSpecs() {
        return SetsKt.emptySet();
    }

    public Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = getRequiredTypeConverters().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            KClass kotlinClass = JvmClassMappingKt.getKotlinClass(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList.add(JvmClassMappingKt.getKotlinClass((Class) it3.next()));
            }
            Pair pair = TuplesKt.to(kotlinClass, arrayList);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClassesMap$room_runtime_release() {
        return getRequiredTypeConverterClasses();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return MapsKt.emptyMap();
    }

    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    public final CoroutineContext getTransactionContext$room_runtime_release() {
        CoroutineContext coroutineContext = this.transactionContext;
        if (coroutineContext != null) {
            return coroutineContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transactionContext");
        return null;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("internalTransactionExecutor");
        return null;
    }

    @Deprecated(message = "No longer called by generated implementation")
    public <T> T getTypeConverter(Class<T> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        return (T) this.typeConverters.get(JvmClassMappingKt.getKotlinClass(klass));
    }

    public final boolean getUseTempTrackingTable$room_runtime_release() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode$room_runtime_release() {
        IMpOqqn iMpOqqn = this.connectionManager;
        if (iMpOqqn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            iMpOqqn = null;
        }
        return iMpOqqn.z3luKc() != null;
    }

    public boolean inTransaction() {
        return isOpenInternal() && getOpenHelper().elpzZmY().jG8vLKI();
    }

    public void init(androidx.room.XbU7b configuration) {
        CoroutineContext coroutineContext;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.useTempTrackingTable = configuration.zDWsfFRp();
        this.connectionManager = createConnectionManager$room_runtime_release(configuration);
        this.internalTracker = createInvalidationTracker();
        AfGFIA.aXYSYCVY(this, configuration);
        AfGFIA.zDWsfFRp(this, configuration);
        CoroutineContext coroutineContext2 = configuration.n84TFkA9;
        kotlinx.coroutines.QLaNltKD qLaNltKD = null;
        if (coroutineContext2 != null) {
            CoroutineContext.Element element = coroutineContext2.get(ContinuationInterceptor.INSTANCE);
            Intrinsics.checkNotNull(element, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
            kotlinx.coroutines.UjGBKKw ujGBKKw = (kotlinx.coroutines.UjGBKKw) element;
            Executor executorEszJ2B0a = Ctz0A.eszJ2B0a(ujGBKKw);
            this.internalQueryExecutor = executorEszJ2B0a;
            if (executorEszJ2B0a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executorEszJ2B0a = null;
            }
            this.internalTransactionExecutor = new ZnYtB8l(executorEszJ2B0a);
            this.coroutineScope = kotlinx.coroutines.YcaGN.eszJ2B0a(configuration.n84TFkA9.plus(S104V.eszJ2B0a((IDClkQ0) configuration.n84TFkA9.get(IDClkQ0.eTQUrp))));
            if (inCompatibilityMode$room_runtime_release()) {
                kotlinx.coroutines.QLaNltKD qLaNltKD2 = this.coroutineScope;
                if (qLaNltKD2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                    qLaNltKD2 = null;
                }
                coroutineContext = qLaNltKD2.getCoroutineContext().plus(ujGBKKw.gA0EO(1));
            } else {
                kotlinx.coroutines.QLaNltKD qLaNltKD3 = this.coroutineScope;
                if (qLaNltKD3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                    qLaNltKD3 = null;
                }
                coroutineContext = qLaNltKD3.getCoroutineContext();
            }
            this.transactionContext = coroutineContext;
        } else {
            this.internalQueryExecutor = configuration.oZ7qYn;
            this.internalTransactionExecutor = new ZnYtB8l(configuration.rjljd6i);
            Executor executor = this.internalQueryExecutor;
            if (executor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalQueryExecutor");
                executor = null;
            }
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(Ctz0A.aXYSYCVY(executor).plus(S104V.aXYSYCVY(null, 1, null)));
            this.coroutineScope = qLaNltKDEszJ2B0a;
            if (qLaNltKDEszJ2B0a == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
                qLaNltKDEszJ2B0a = null;
            }
            CoroutineContext coroutineContext3 = qLaNltKDEszJ2B0a.getCoroutineContext();
            Executor executor2 = this.internalTransactionExecutor;
            if (executor2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("internalTransactionExecutor");
                executor2 = null;
            }
            this.transactionContext = coroutineContext3.plus(Ctz0A.aXYSYCVY(executor2));
        }
        this.allowMainThreadQueries = configuration.osx7Pl0E;
        IMpOqqn iMpOqqn = this.connectionManager;
        if (iMpOqqn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            iMpOqqn = null;
        }
        pg42gf77.LNd998w lNd998wZ3luKc = iMpOqqn.z3luKc();
        if (lNd998wZ3luKc != null) {
            while (!(lNd998wZ3luKc instanceof androidx.room.support.VVpVRy)) {
                if (!(lNd998wZ3luKc instanceof androidx.room.W7Cnq5)) {
                    lNd998wZ3luKc = null;
                    break;
                }
                lNd998wZ3luKc = ((androidx.room.W7Cnq5) lNd998wZ3luKc).getDelegate();
            }
        } else {
            lNd998wZ3luKc = null;
            break;
        }
        androidx.room.support.VVpVRy vVpVRy = (androidx.room.support.VVpVRy) lNd998wZ3luKc;
        if (vVpVRy != null) {
            vVpVRy.osx7Pl0E(configuration);
        }
        IMpOqqn iMpOqqn2 = this.connectionManager;
        if (iMpOqqn2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            iMpOqqn2 = null;
        }
        pg42gf77.LNd998w lNd998wZ3luKc2 = iMpOqqn2.z3luKc();
        if (lNd998wZ3luKc2 != null) {
            while (!(lNd998wZ3luKc2 instanceof androidx.room.support.W7Cnq5)) {
                if (!(lNd998wZ3luKc2 instanceof androidx.room.W7Cnq5)) {
                    lNd998wZ3luKc2 = null;
                    break;
                }
                lNd998wZ3luKc2 = ((androidx.room.W7Cnq5) lNd998wZ3luKc2).getDelegate();
            }
        } else {
            lNd998wZ3luKc2 = null;
            break;
        }
        androidx.room.support.W7Cnq5 w7Cnq5 = (androidx.room.support.W7Cnq5) lNd998wZ3luKc2;
        if (w7Cnq5 != null) {
            this.autoCloser = w7Cnq5.eszJ2B0a();
            androidx.room.support.AAnYcst aAnYcstEszJ2B0a = w7Cnq5.eszJ2B0a();
            kotlinx.coroutines.QLaNltKD qLaNltKD4 = this.coroutineScope;
            if (qLaNltKD4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            } else {
                qLaNltKD = qLaNltKD4;
            }
            aAnYcstEszJ2B0a.qLLw0g(qLaNltKD);
            getInvalidationTracker().jdF33N(w7Cnq5.eszJ2B0a());
        }
        if (configuration.zPJpxWz != null) {
            if (configuration.aXYSYCVY == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            getInvalidationTracker().jAM6dcNA(configuration.eszJ2B0a, configuration.aXYSYCVY, configuration.zPJpxWz);
        }
    }

    @Deprecated(message = "No longer called by generated")
    public void internalInitInvalidationTracker(pg42gf77.RFQ3AA8 db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        internalInitInvalidationTracker(new androidx.room.driver.MY3jR(db2));
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        androidx.room.support.AAnYcst aAnYcst = this.autoCloser;
        if (aAnYcst != null) {
            return aAnYcst.uTIfLNK0();
        }
        IMpOqqn iMpOqqn = this.connectionManager;
        if (iMpOqqn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            iMpOqqn = null;
        }
        return iMpOqqn.d3penA();
    }

    public final boolean isOpenInternal() {
        IMpOqqn iMpOqqn = this.connectionManager;
        if (iMpOqqn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            iMpOqqn = null;
        }
        return iMpOqqn.d3penA();
    }

    public final void performClear(boolean z10, String... tableNames) {
        Intrinsics.checkNotNullParameter(tableNames, "tableNames");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        androidx.room.coroutines.SFMiYa.eszJ2B0a(new GU39Hcg(z10, tableNames, null));
    }

    public final void q1ORKN() {
        kotlinx.coroutines.QLaNltKD qLaNltKD = this.coroutineScope;
        IMpOqqn iMpOqqn = null;
        if (qLaNltKD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coroutineScope");
            qLaNltKD = null;
        }
        kotlinx.coroutines.YcaGN.osx7Pl0E(qLaNltKD, null, 1, null);
        getInvalidationTracker().gA0EO();
        IMpOqqn iMpOqqn2 = this.connectionManager;
        if (iMpOqqn2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
        } else {
            iMpOqqn = iMpOqqn2;
        }
        iMpOqqn.fk0tr();
    }

    public final void qLLw0g() {
        getOpenHelper().elpzZmY().pYrsb();
        if (inTransaction()) {
            return;
        }
        getInvalidationTracker().eTQUrp();
    }

    public final Cursor query(pg42gf77.XbU7b query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return query$default(this, query, null, 2, null);
    }

    public void runInTransaction(final Runnable body) {
        Intrinsics.checkNotNullParameter(body, "body");
        uTIfLNK0(new Function0() { // from class: androidx.room.PGzD6265
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Qq2TyU2J.uYRSwDm(body);
            }
        });
    }

    @Deprecated(message = "setTransactionSuccessful() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void setTransactionSuccessful() {
        getOpenHelper().elpzZmY().i8UtiT();
    }

    public final void setUseTempTrackingTable$room_runtime_release(boolean z10) {
        this.useTempTrackingTable = z10;
    }

    public final Object uTIfLNK0(final Function0 function0) {
        if (!inCompatibilityMode$room_runtime_release()) {
            return androidx.room.util.AAnYcst.zDWsfFRp(this, false, true, new Function1() { // from class: androidx.room.EY5bX
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qq2TyU2J.mTWLV(function0, (subv8.AAnYcst) obj);
                }
            });
        }
        beginTransaction();
        try {
            Object objInvoke = function0.invoke();
            setTransactionSuccessful();
            return objInvoke;
        } finally {
            endTransaction();
        }
    }

    public final <R> Object useConnection$room_runtime_release(boolean z10, Function2<? super B7egvu, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        IMpOqqn iMpOqqn = this.connectionManager;
        if (iMpOqqn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            iMpOqqn = null;
        }
        return iMpOqqn.f4bPf(z10, function2, continuation);
    }

    public final void zPJpxWz() {
        assertNotMainThread();
        pg42gf77.RFQ3AA8 rfq3aa8ElpzZmY = getOpenHelper().elpzZmY();
        if (!rfq3aa8ElpzZmY.jG8vLKI()) {
            getInvalidationTracker().z3luKc();
        }
        if (rfq3aa8ElpzZmY.roOlr()) {
            rfq3aa8ElpzZmY.dhljW();
        } else {
            rfq3aa8ElpzZmY.ydGaB1bU();
        }
    }

    public pg42gf77.LNd998w getOpenHelper() {
        IMpOqqn iMpOqqn = this.connectionManager;
        if (iMpOqqn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connectionManager");
            iMpOqqn = null;
        }
        pg42gf77.LNd998w lNd998wZ3luKc = iMpOqqn.z3luKc();
        if (lNd998wZ3luKc != null) {
            return lNd998wZ3luKc;
        }
        throw new IllegalStateException(gVZkz.Eym);
    }

    public final <T> T getTypeConverter(KClass<T> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        T t10 = (T) this.typeConverters.get(klass);
        Intrinsics.checkNotNull(t10, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return t10;
    }

    public final void internalInitInvalidationTracker(subv8.AAnYcst connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        getInvalidationTracker().rtsRj(connection);
    }

    public Cursor query(String query, Object[] objArr) {
        Intrinsics.checkNotNullParameter(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().elpzZmY().n40GqHTQ(new pg42gf77.MY3jR(query, objArr));
    }

    public <V> V runInTransaction(final Callable<V> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        return (V) uTIfLNK0(new Function0() { // from class: androidx.room.ItX6BnZf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Qq2TyU2J.yxejkub(body);
            }
        });
    }

    public Cursor query(pg42gf77.XbU7b query, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (cancellationSignal != null) {
            return getOpenHelper().elpzZmY().oFBLnx7(query, cancellationSignal);
        }
        return getOpenHelper().elpzZmY().n40GqHTQ(query);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This property is always null and will be removed in a future version.")
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "This property is always null and will be removed in a future version.")
    public static /* synthetic */ void getMDatabase$annotations() {
    }
}
