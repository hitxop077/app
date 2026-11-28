package V9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.S104V;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AjKBk {
    public final long aXYSYCVY;
    public final kotlinx.coroutines.flow.AliKj1I dUI84;
    public final kotlinx.coroutines.QLaNltKD eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public final long ivfTYNl;
    public kotlinx.coroutines.IDClkQ0 jAM6dcNA;
    public final LinkedHashMap mTWLV;
    public final kotlinx.coroutines.flow.Qq2TyU2J oZ7qYn;
    public final Function0 osx7Pl0E;
    public boolean q1ORKN;
    public long qLLw0g;
    public kotlinx.coroutines.IDClkQ0 rJCQt16;
    public final p349lb.MY3jR rjljd6i;
    public long uTIfLNK0;
    public long uYRSwDm;
    public Set yxejkub;
    public final Set zDWsfFRp;
    public final AtomicLong zPJpxWz;

    public AjKBk(RFQ3AA8 expectedRuleIdsProvider, long j10, Set nonBlockingRuleIds) {
        kotlinx.coroutines.QLaNltKD scope = kotlinx.coroutines.YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(kotlinx.coroutines.Q5YIo.eszJ2B0a()));
        VVpVRy uptimeClock = VVpVRy.ihueSqAL;
        Intrinsics.checkNotNullParameter(expectedRuleIdsProvider, "expectedRuleIdsProvider");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(nonBlockingRuleIds, "nonBlockingRuleIds");
        Intrinsics.checkNotNullParameter(uptimeClock, "uptimeClock");
        this.eszJ2B0a = expectedRuleIdsProvider;
        this.aXYSYCVY = j10;
        this.eLbhX59K = scope;
        this.zDWsfFRp = nonBlockingRuleIds;
        this.ivfTYNl = 1000L;
        this.osx7Pl0E = uptimeClock;
        kotlinx.coroutines.flow.AliKj1I aliKj1IEszJ2B0a = kotlinx.coroutines.flow.RNKsLmd.eszJ2B0a(0, 64, kotlinx.coroutines.channels.MY3jR.SUSPEND);
        this.dUI84 = aliKj1IEszJ2B0a;
        this.oZ7qYn = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IEszJ2B0a);
        this.rjljd6i = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.zPJpxWz = new AtomicLong(0L);
        this.yxejkub = SetsKt.emptySet();
        this.mTWLV = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:20:0x006e, B:22:0x0072, B:24:0x0080, B:26:0x0090, B:28:0x0096, B:33:0x009f, B:35:0x00c2, B:37:0x00cf, B:38:0x00d2, B:40:0x00d8, B:41:0x00db, B:42:0x00e1, B:45:0x00e6, B:47:0x00f8, B:50:0x0101, B:51:0x0118), top: B:62:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:20:0x006e, B:22:0x0072, B:24:0x0080, B:26:0x0090, B:28:0x0096, B:33:0x009f, B:35:0x00c2, B:37:0x00cf, B:38:0x00d2, B:40:0x00d8, B:41:0x00db, B:42:0x00e1, B:45:0x00e6, B:47:0x00f8, B:50:0x0101, B:51:0x0118), top: B:62:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:20:0x006e, B:22:0x0072, B:24:0x0080, B:26:0x0090, B:28:0x0096, B:33:0x009f, B:35:0x00c2, B:37:0x00cf, B:38:0x00d2, B:40:0x00d8, B:41:0x00db, B:42:0x00e1, B:45:0x00e6, B:47:0x00f8, B:50:0x0101, B:51:0x0118), top: B:62:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:20:0x006e, B:22:0x0072, B:24:0x0080, B:26:0x0090, B:28:0x0096, B:33:0x009f, B:35:0x00c2, B:37:0x00cf, B:38:0x00d2, B:40:0x00d8, B:41:0x00db, B:42:0x00e1, B:45:0x00e6, B:47:0x00f8, B:50:0x0101, B:51:0x0118), top: B:62:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:20:0x006e, B:22:0x0072, B:24:0x0080, B:26:0x0090, B:28:0x0096, B:33:0x009f, B:35:0x00c2, B:37:0x00cf, B:38:0x00d2, B:40:0x00d8, B:41:0x00db, B:42:0x00e1, B:45:0x00e6, B:47:0x00f8, B:50:0x0101, B:51:0x0118), top: B:62:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:20:0x006e, B:22:0x0072, B:24:0x0080, B:26:0x0090, B:28:0x0096, B:33:0x009f, B:35:0x00c2, B:37:0x00cf, B:38:0x00d2, B:40:0x00d8, B:41:0x00db, B:42:0x00e1, B:45:0x00e6, B:47:0x00f8, B:50:0x0101, B:51:0x0118), top: B:62:0x006e }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0128  */
    /* JADX WARN: Code duplicated, block: B:65:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:0: B:53:0x0122->B:67:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object aXYSYCVY(Bv3FS bv3FS, ContinuationImpl continuationImpl) {
        SFMiYa sFMiYa;
        ArrayList arrayList;
        p349lb.MY3jR mY3jR;
        Bv3FS bv3FS2;
        AjKBk ajKBk;
        Iterator it2;
        AjKBk ajKBk2;
        Set setMinus;
        kotlinx.coroutines.IDClkQ0 iDClkQ0;
        kotlinx.coroutines.IDClkQ0 iDClkQ1;
        MY3jR mY3jR2;
        kotlinx.coroutines.flow.AliKj1I aliKj1I;
        if (continuationImpl instanceof SFMiYa) {
            sFMiYa = (SFMiYa) continuationImpl;
            int i10 = sFMiYa.g7XfShe;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sFMiYa.g7XfShe = i10 - Integer.MIN_VALUE;
            } else {
                sFMiYa = new SFMiYa(this, continuationImpl);
            }
        } else {
            sFMiYa = new SFMiYa(this, continuationImpl);
        }
        Object obj = sFMiYa.xqdx76rP;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = sFMiYa.g7XfShe;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                mY3jR = this.rjljd6i;
                sFMiYa.ihueSqAL = this;
                bv3FS2 = bv3FS;
                sFMiYa.zhrt = bv3FS2;
                sFMiYa.yDLVZ = arrayList;
                sFMiYa.jy5Wq = mY3jR;
                sFMiYa.g7XfShe = 1;
                if (mY3jR.osx7Pl0E(null, sFMiYa) != coroutine_suspended) {
                    ajKBk = this;
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                mY3jR = sFMiYa.jy5Wq;
                arrayList = sFMiYa.yDLVZ;
                Bv3FS bv3FS3 = (Bv3FS) sFMiYa.zhrt;
                ajKBk = sFMiYa.ihueSqAL;
                ResultKt.throwOnFailure(obj);
                bv3FS2 = bv3FS3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) sFMiYa.zhrt;
                ajKBk2 = sFMiYa.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            while (it2.hasNext()) {
                mY3jR2 = (MY3jR) it2.next();
                aliKj1I = ajKBk2.dUI84;
                sFMiYa.ihueSqAL = ajKBk2;
                sFMiYa.zhrt = it2;
                sFMiYa.yDLVZ = null;
                sFMiYa.jy5Wq = null;
                sFMiYa.g7XfShe = 2;
                if (aliKj1I.emit(mY3jR2, sFMiYa) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
            if (ajKBk.q1ORKN && ajKBk.yxejkub.contains(Boxing.boxInt(bv3FS2.eszJ2B0a))) {
                Bv3FS bv3FS4 = (Bv3FS) ajKBk.mTWLV.get(Boxing.boxInt(bv3FS2.eszJ2B0a));
                if (bv3FS4 != null) {
                    LNd998w lNd998w = bv3FS4.aXYSYCVY;
                    LNd998w lNd998w2 = LNd998w.UNSAFE;
                    if (lNd998w != lNd998w2 && bv3FS2.aXYSYCVY == lNd998w2) {
                        ajKBk.mTWLV.put(Boxing.boxInt(bv3FS2.eszJ2B0a), bv3FS2);
                        arrayList.add(new XbU7b(ajKBk.qLLw0g, bv3FS2));
                        if (ajKBk.mTWLV.keySet().containsAll(ajKBk.yxejkub)) {
                            arrayList.add(ajKBk.eszJ2B0a(ajKBk.qLLw0g, true));
                            iDClkQ0 = ajKBk.rJCQt16;
                            if (iDClkQ0 != null) {
                                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                            }
                            ajKBk.rJCQt16 = null;
                            iDClkQ1 = ajKBk.jAM6dcNA;
                            if (iDClkQ1 != null) {
                                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
                            }
                            ajKBk.jAM6dcNA = null;
                            ajKBk.q1ORKN = false;
                        } else if (ajKBk.jAM6dcNA != null) {
                            setMinus = SetsKt.minus(ajKBk.yxejkub, (Iterable) ajKBk.mTWLV.keySet());
                            if (!setMinus.isEmpty() && ajKBk.zDWsfFRp.containsAll(setMinus)) {
                                ajKBk.jAM6dcNA = kotlinx.coroutines.Lx1jI.zDWsfFRp(ajKBk.eLbhX59K, null, null, new VaiTyLF(ajKBk, ajKBk.qLLw0g, null), 3, null);
                            }
                        }
                    }
                } else {
                    ajKBk.mTWLV.put(Boxing.boxInt(bv3FS2.eszJ2B0a), bv3FS2);
                    arrayList.add(new XbU7b(ajKBk.qLLw0g, bv3FS2));
                    if (ajKBk.mTWLV.keySet().containsAll(ajKBk.yxejkub)) {
                        arrayList.add(ajKBk.eszJ2B0a(ajKBk.qLLw0g, true));
                        iDClkQ0 = ajKBk.rJCQt16;
                        if (iDClkQ0 != null) {
                            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                        }
                        ajKBk.rJCQt16 = null;
                        iDClkQ1 = ajKBk.jAM6dcNA;
                        if (iDClkQ1 != null) {
                            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
                        }
                        ajKBk.jAM6dcNA = null;
                        ajKBk.q1ORKN = false;
                    } else if (ajKBk.jAM6dcNA != null) {
                        setMinus = SetsKt.minus(ajKBk.yxejkub, (Iterable) ajKBk.mTWLV.keySet());
                        if (!setMinus.isEmpty()) {
                            ajKBk.jAM6dcNA = kotlinx.coroutines.Lx1jI.zDWsfFRp(ajKBk.eLbhX59K, null, null, new VaiTyLF(ajKBk, ajKBk.qLLw0g, null), 3, null);
                        }
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            mY3jR.dUI84(null);
            it2 = arrayList.iterator();
            ajKBk2 = ajKBk;
            while (it2.hasNext()) {
                mY3jR2 = (MY3jR) it2.next();
                aliKj1I = ajKBk2.dUI84;
                sFMiYa.ihueSqAL = ajKBk2;
                sFMiYa.zhrt = it2;
                sFMiYa.yDLVZ = null;
                sFMiYa.jy5Wq = null;
                sFMiYa.g7XfShe = 2;
                if (aliKj1I.emit(mY3jR2, sFMiYa) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            mY3jR.dUI84(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x011e  */
    /* JADX WARN: Code duplicated, block: B:49:0x013d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:? A[LOOP:0: B:42:0x0118->B:59:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object eLbhX59K(ContinuationImpl continuationImpl) {
        OhhnIqrf ohhnIqrf;
        List arrayList;
        Ref.LongRef longRef;
        p349lb.MY3jR mY3jR;
        AjKBk ajKBk;
        Iterator it2;
        Ref.LongRef longRef2;
        List list;
        MY3jR mY3jR2;
        kotlinx.coroutines.flow.AliKj1I aliKj1I;
        if (continuationImpl instanceof OhhnIqrf) {
            ohhnIqrf = (OhhnIqrf) continuationImpl;
            int i10 = ohhnIqrf.g7XfShe;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ohhnIqrf.g7XfShe = i10 - Integer.MIN_VALUE;
            } else {
                ohhnIqrf = new OhhnIqrf(this, continuationImpl);
            }
        } else {
            ohhnIqrf = new OhhnIqrf(this, continuationImpl);
        }
        Object obj = ohhnIqrf.xqdx76rP;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = ohhnIqrf.g7XfShe;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                arrayList = new ArrayList();
                Ref.LongRef longRef3 = new Ref.LongRef();
                p349lb.MY3jR mY3jR3 = this.rjljd6i;
                ohhnIqrf.ihueSqAL = this;
                ohhnIqrf.zhrt = arrayList;
                ohhnIqrf.yDLVZ = longRef3;
                ohhnIqrf.jy5Wq = mY3jR3;
                ohhnIqrf.g7XfShe = 1;
                if (mY3jR3.osx7Pl0E(null, ohhnIqrf) != coroutine_suspended) {
                    longRef = longRef3;
                    mY3jR = mY3jR3;
                    ajKBk = this;
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                mY3jR = (p349lb.MY3jR) ohhnIqrf.jy5Wq;
                longRef = ohhnIqrf.yDLVZ;
                List list2 = ohhnIqrf.zhrt;
                AjKBk ajKBk2 = ohhnIqrf.ihueSqAL;
                ResultKt.throwOnFailure(obj);
                arrayList = list2;
                ajKBk = ajKBk2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) ohhnIqrf.jy5Wq;
                longRef2 = ohhnIqrf.yDLVZ;
                list = ohhnIqrf.zhrt;
                ajKBk = ohhnIqrf.ihueSqAL;
                ResultKt.throwOnFailure(obj);
            }
            while (it2.hasNext()) {
                mY3jR2 = (MY3jR) it2.next();
                aliKj1I = ajKBk.dUI84;
                ohhnIqrf.ihueSqAL = ajKBk;
                ohhnIqrf.zhrt = list;
                ohhnIqrf.yDLVZ = longRef2;
                ohhnIqrf.jy5Wq = it2;
                ohhnIqrf.g7XfShe = 2;
                if (aliKj1I.emit(mY3jR2, ohhnIqrf) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (list.isEmpty()) {
                ajKBk.rJCQt16 = kotlinx.coroutines.Lx1jI.zDWsfFRp(ajKBk.eLbhX59K, null, null, new ANa7XE(ajKBk, longRef2.element, null), 3, null);
            }
            return Boxing.boxLong(longRef2.element);
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = ajKBk.rJCQt16;
            if (iDClkQ0 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            }
            ajKBk.rJCQt16 = null;
            kotlinx.coroutines.IDClkQ0 iDClkQ1 = ajKBk.jAM6dcNA;
            if (iDClkQ1 != null) {
                kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
            }
            ajKBk.jAM6dcNA = null;
            ajKBk.mTWLV.clear();
            ajKBk.q1ORKN = false;
            long jIncrementAndGet = ajKBk.zPJpxWz.incrementAndGet();
            longRef.element = jIncrementAndGet;
            ajKBk.qLLw0g = jIncrementAndGet;
            ajKBk.uTIfLNK0 = System.currentTimeMillis();
            ajKBk.uYRSwDm = ((Number) ajKBk.osx7Pl0E.invoke()).longValue();
            ajKBk.eszJ2B0a.getClass();
            Set<Integer> set = ArraysKt.toSet(NativeInteractor.INSTANCE.expectedRuleIds());
            ajKBk.yxejkub = set;
            if (set.isEmpty()) {
                arrayList.add(ajKBk.eszJ2B0a(longRef.element, false));
            } else {
                ajKBk.q1ORKN = true;
                if (ajKBk.jAM6dcNA == null) {
                    Set setMinus = SetsKt.minus(ajKBk.yxejkub, (Iterable) ajKBk.mTWLV.keySet());
                    if (!setMinus.isEmpty() && ajKBk.zDWsfFRp.containsAll(setMinus)) {
                        ajKBk.jAM6dcNA = kotlinx.coroutines.Lx1jI.zDWsfFRp(ajKBk.eLbhX59K, null, null, new VaiTyLF(ajKBk, ajKBk.qLLw0g, null), 3, null);
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            mY3jR.dUI84(null);
            it2 = arrayList.iterator();
            longRef2 = longRef;
            list = arrayList;
            while (it2.hasNext()) {
                mY3jR2 = (MY3jR) it2.next();
                aliKj1I = ajKBk.dUI84;
                ohhnIqrf.ihueSqAL = ajKBk;
                ohhnIqrf.zhrt = list;
                ohhnIqrf.yDLVZ = longRef2;
                ohhnIqrf.jy5Wq = it2;
                ohhnIqrf.g7XfShe = 2;
                if (aliKj1I.emit(mY3jR2, ohhnIqrf) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (list.isEmpty()) {
                ajKBk.rJCQt16 = kotlinx.coroutines.Lx1jI.zDWsfFRp(ajKBk.eLbhX59K, null, null, new ANa7XE(ajKBk, longRef2.element, null), 3, null);
            }
            return Boxing.boxLong(longRef2.element);
        } catch (Throwable th2) {
            mY3jR.dUI84(null);
            throw th2;
        }
    }

    public final Ctz0A eszJ2B0a(long j10, boolean z10) {
        int i10;
        int i11;
        FtRxP0tp ftRxP0tp;
        Map map = MapsKt.toMap(this.mTWLV);
        Collection collectionValues = map.values();
        int i12 = 0;
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            i10 = 0;
        } else {
            Iterator it2 = collectionValues.iterator();
            int i13 = 0;
            while (it2.hasNext()) {
                if (((Bv3FS) it2.next()).aXYSYCVY == LNd998w.SAFE && (i13 = i13 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i10 = i13;
        }
        Collection collectionValues2 = map.values();
        if ((collectionValues2 instanceof Collection) && collectionValues2.isEmpty()) {
            i11 = 0;
        } else {
            Iterator it3 = collectionValues2.iterator();
            int i14 = 0;
            while (it3.hasNext()) {
                if (((Bv3FS) it3.next()).aXYSYCVY == LNd998w.UNSAFE && (i14 = i14 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i11 = i14;
        }
        Collection collectionValues3 = map.values();
        if (!(collectionValues3 instanceof Collection) || !collectionValues3.isEmpty()) {
            Iterator it4 = collectionValues3.iterator();
            while (it4.hasNext()) {
                if (((Bv3FS) it4.next()).aXYSYCVY == LNd998w.ERROR && (i12 = i12 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i15 = i12;
        if (i11 > 0) {
            ftRxP0tp = FtRxP0tp.UNSAFE;
        } else {
            ftRxP0tp = i10 == 0 ? FtRxP0tp.INCONCLUSIVE : FtRxP0tp.SAFE;
        }
        return new Ctz0A(j10, map, ftRxP0tp, i10, i11, i15, this.uTIfLNK0, this.uYRSwDm, ((Number) this.osx7Pl0E.invoke()).longValue(), z10);
    }
}
