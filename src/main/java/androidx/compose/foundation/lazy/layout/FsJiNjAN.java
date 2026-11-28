package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.compose.ui.layout.AjKBk;
import androidx.compose.ui.node.ANa7XE;
import androidx.compose.ui.node.CpUzy;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FsJiNjAN {
    public final AjKBk aXYSYCVY;
    public final ZQB7k eLbhX59K;
    public final O5Z56VT6 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements Qq2TyU2J.AAnYcst, ECK8f {
        public final long aXYSYCVY;
        public boolean dUI84;
        public final Kuh1mAB7 eLbhX59K;
        public final int eszJ2B0a;
        public boolean ivfTYNl;
        public C0361MY3jR oZ7qYn;
        public boolean osx7Pl0E;
        public boolean rjljd6i;
        public AjKBk.MY3jR zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ Ref.ObjectRef<List<Qq2TyU2J>> $nestedStates;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Ref.ObjectRef<List<Qq2TyU2J>> objectRef) {
                super(1);
                this.$nestedStates = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public final ANa7XE invoke(CpUzy cpUzy) {
                T tMutableListOf;
                Intrinsics.checkNotNull(cpUzy, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
                Qq2TyU2J qq2TyU2JMbqfW = ((ZnYtB8l) cpUzy).mbqfW();
                Ref.ObjectRef<List<Qq2TyU2J>> objectRef = this.$nestedStates;
                List<Qq2TyU2J> list = objectRef.element;
                if (list != null) {
                    list.add(qq2TyU2JMbqfW);
                    tMutableListOf = list;
                } else {
                    tMutableListOf = CollectionsKt.mutableListOf(qq2TyU2JMbqfW);
                }
                objectRef.element = tMutableListOf;
                return ANa7XE.SkipSubtreeAndContinueTraversal;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.FsJiNjAN$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public final class C0361MY3jR {
            public final List[] aXYSYCVY;
            public int eLbhX59K;
            public final List eszJ2B0a;
            public int zDWsfFRp;

            public C0361MY3jR(List list) {
                this.eszJ2B0a = list;
                this.aXYSYCVY = new List[list.size()];
                if (list.isEmpty()) {
                    throw new IllegalArgumentException("NestedPrefetchController shouldn't be created with no states");
                }
            }

            public final boolean eszJ2B0a(ZTkvew3 zTkvew3) {
                if (this.eLbhX59K >= this.eszJ2B0a.size()) {
                    return false;
                }
                if (MY3jR.this.osx7Pl0E) {
                    throw new IllegalStateException("Should not execute nested prefetch on canceled request");
                }
                Trace.beginSection("compose:lazy:prefetch:nested");
                while (this.eLbhX59K < this.eszJ2B0a.size()) {
                    try {
                        if (this.aXYSYCVY[this.eLbhX59K] == null) {
                            if (zTkvew3.eszJ2B0a() <= 0) {
                                Trace.endSection();
                                return true;
                            }
                            List[] listArr = this.aXYSYCVY;
                            int i10 = this.eLbhX59K;
                            listArr[i10] = ((Qq2TyU2J) this.eszJ2B0a.get(i10)).aXYSYCVY();
                        }
                        List list = this.aXYSYCVY[this.eLbhX59K];
                        Intrinsics.checkNotNull(list);
                        while (this.zDWsfFRp < list.size()) {
                            if (((ECK8f) list.get(this.zDWsfFRp)).aXYSYCVY(zTkvew3)) {
                                Trace.endSection();
                                return true;
                            }
                            this.zDWsfFRp++;
                        }
                        this.zDWsfFRp = 0;
                        this.eLbhX59K++;
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
                return false;
            }
        }

        public /* synthetic */ MY3jR(FsJiNjAN fsJiNjAN, int i10, long j10, Kuh1mAB7 kuh1mAB7, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, j10, kuh1mAB7);
        }

        @Override // androidx.compose.foundation.lazy.layout.ECK8f
        public boolean aXYSYCVY(ZTkvew3 zTkvew3) {
            if (!ivfTYNl()) {
                return false;
            }
            Object contentType = ((JmXmcSi) FsJiNjAN.this.eszJ2B0a.zDWsfFRp().invoke()).getContentType(this.eszJ2B0a);
            if (!zDWsfFRp()) {
                if (!rjljd6i(zTkvew3, (contentType == null || !this.eLbhX59K.osx7Pl0E().eszJ2B0a(contentType)) ? this.eLbhX59K.ivfTYNl() : this.eLbhX59K.osx7Pl0E().eLbhX59K(contentType))) {
                    return true;
                }
                Kuh1mAB7 kuh1mAB7 = this.eLbhX59K;
                long jNanoTime = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:compose");
                try {
                    osx7Pl0E();
                    Unit unit = Unit.INSTANCE;
                    Trace.endSection();
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    if (contentType != null) {
                        kuh1mAB7.osx7Pl0E().mTWLV(contentType, kuh1mAB7.zDWsfFRp(jNanoTime2, kuh1mAB7.osx7Pl0E().ivfTYNl(contentType, 0L)));
                    }
                    kuh1mAB7.eLbhX59K = kuh1mAB7.zDWsfFRp(jNanoTime2, kuh1mAB7.ivfTYNl());
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            if (!this.rjljd6i) {
                if (!this.dUI84) {
                    if (zTkvew3.eszJ2B0a() <= 0) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        this.oZ7qYn = oZ7qYn();
                        this.dUI84 = true;
                        Unit unit2 = Unit.INSTANCE;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                C0361MY3jR c0361MY3jR = this.oZ7qYn;
                if (c0361MY3jR != null ? c0361MY3jR.eszJ2B0a(zTkvew3) : false) {
                    return true;
                }
            }
            if (!this.ivfTYNl && !fxz8mb.AAnYcst.mTWLV(this.aXYSYCVY)) {
                if (!rjljd6i(zTkvew3, (contentType == null || !this.eLbhX59K.oZ7qYn().eszJ2B0a(contentType)) ? this.eLbhX59K.dUI84() : this.eLbhX59K.oZ7qYn().eLbhX59K(contentType))) {
                    return true;
                }
                Kuh1mAB7 kuh1mAB8 = this.eLbhX59K;
                long jNanoTime3 = System.nanoTime();
                Trace.beginSection("compose:lazy:prefetch:measure");
                try {
                    dUI84(this.aXYSYCVY);
                    Unit unit3 = Unit.INSTANCE;
                    Trace.endSection();
                    long jNanoTime4 = System.nanoTime() - jNanoTime3;
                    if (contentType != null) {
                        kuh1mAB8.oZ7qYn().mTWLV(contentType, kuh1mAB8.zDWsfFRp(jNanoTime4, kuh1mAB8.oZ7qYn().ivfTYNl(contentType, 0L)));
                    }
                    kuh1mAB8.zDWsfFRp = kuh1mAB8.zDWsfFRp(jNanoTime4, kuh1mAB8.dUI84());
                } catch (Throwable th4) {
                    Trace.endSection();
                    throw th4;
                }
            }
            return false;
        }

        @Override // androidx.compose.foundation.lazy.layout.Qq2TyU2J.AAnYcst
        public void cancel() {
            if (this.osx7Pl0E) {
                return;
            }
            this.osx7Pl0E = true;
            AjKBk.MY3jR mY3jR = this.zDWsfFRp;
            if (mY3jR != null) {
                mY3jR.dispose();
            }
            this.zDWsfFRp = null;
        }

        public final void dUI84(long j10) {
            if (this.osx7Pl0E) {
                throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.ivfTYNl) {
                throw new IllegalArgumentException("Request was already measured!");
            }
            this.ivfTYNl = true;
            AjKBk.MY3jR mY3jR = this.zDWsfFRp;
            if (mY3jR == null) {
                throw new IllegalArgumentException("performComposition() must be called before performMeasure()");
            }
            int iELbhX59K = mY3jR.eLbhX59K();
            for (int i10 = 0; i10 < iELbhX59K; i10++) {
                mY3jR.aXYSYCVY(i10, j10);
            }
        }

        @Override // androidx.compose.foundation.lazy.layout.Qq2TyU2J.AAnYcst
        public void eszJ2B0a() {
            this.rjljd6i = true;
        }

        public final boolean ivfTYNl() {
            if (this.osx7Pl0E) {
                return false;
            }
            int itemCount = ((JmXmcSi) FsJiNjAN.this.eszJ2B0a.zDWsfFRp().invoke()).getItemCount();
            int i10 = this.eszJ2B0a;
            return i10 >= 0 && i10 < itemCount;
        }

        public final C0361MY3jR oZ7qYn() {
            AjKBk.MY3jR mY3jR = this.zDWsfFRp;
            if (mY3jR == null) {
                throw new IllegalArgumentException("Should precompose before resolving nested prefetch states");
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            mY3jR.eszJ2B0a("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", new AAnYcst(objectRef));
            List list = (List) objectRef.element;
            if (list != null) {
                return new C0361MY3jR(list);
            }
            return null;
        }

        public final void osx7Pl0E() {
            if (!ivfTYNl()) {
                throw new IllegalArgumentException("Callers should check whether the request is still valid before calling performComposition()");
            }
            if (this.zDWsfFRp != null) {
                throw new IllegalArgumentException("Request was already composed!");
            }
            JmXmcSi jmXmcSi = (JmXmcSi) FsJiNjAN.this.eszJ2B0a.zDWsfFRp().invoke();
            Object key = jmXmcSi.getKey(this.eszJ2B0a);
            this.zDWsfFRp = FsJiNjAN.this.aXYSYCVY.rjljd6i(key, FsJiNjAN.this.eszJ2B0a.aXYSYCVY(this.eszJ2B0a, key, jmXmcSi.getContentType(this.eszJ2B0a)));
        }

        public final boolean rjljd6i(ZTkvew3 zTkvew3, long j10) {
            long jEszJ2B0a = zTkvew3.eszJ2B0a();
            return (this.rjljd6i && jEszJ2B0a > 0) || j10 < jEszJ2B0a;
        }

        public String toString() {
            return "HandleAndRequestImpl { index = " + this.eszJ2B0a + ", constraints = " + ((Object) fxz8mb.AAnYcst.rJCQt16(this.aXYSYCVY)) + ", isComposed = " + zDWsfFRp() + ", isMeasured = " + this.ivfTYNl + ", isCanceled = " + this.osx7Pl0E + " }";
        }

        public final boolean zDWsfFRp() {
            return this.zDWsfFRp != null;
        }

        public MY3jR(int i10, long j10, Kuh1mAB7 kuh1mAB7) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = j10;
            this.eLbhX59K = kuh1mAB7;
        }
    }

    public FsJiNjAN(O5Z56VT6 o5z56vt6, AjKBk ajKBk, ZQB7k zQB7k) {
        this.eszJ2B0a = o5z56vt6;
        this.aXYSYCVY = ajKBk;
        this.eLbhX59K = zQB7k;
    }

    public final ECK8f eLbhX59K(int i10, long j10, Kuh1mAB7 kuh1mAB7) {
        return new MY3jR(this, i10, j10, kuh1mAB7, null);
    }

    public final Qq2TyU2J.AAnYcst zDWsfFRp(int i10, long j10, Kuh1mAB7 kuh1mAB7) {
        MY3jR mY3jR = new MY3jR(this, i10, j10, kuh1mAB7, null);
        this.eLbhX59K.eszJ2B0a(mY3jR);
        return mY3jR;
    }
}
