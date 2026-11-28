package androidx.compose.foundation.lazy.layout;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 {
    public final Function0 aXYSYCVY;
    public final Map eLbhX59K = new LinkedHashMap();
    public final androidx.compose.runtime.saveable.LNd998w eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR {
        public final Object aXYSYCVY;
        public int eLbhX59K;
        public final Object eszJ2B0a;
        public Function2 zDWsfFRp;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.O5Z56VT6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0365MY3jR extends Lambda implements Function2 {
            final /* synthetic */ O5Z56VT6 this$0;
            final /* synthetic */ MY3jR this$1;

            /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.O5Z56VT6$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0366MY3jR extends Lambda implements Function1 {
                final /* synthetic */ MY3jR this$0;

                /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.O5Z56VT6$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0367MY3jR implements androidx.compose.runtime.UvR31Td {
                    public final /* synthetic */ MY3jR eszJ2B0a;

                    public C0367MY3jR(MY3jR mY3jR) {
                        this.eszJ2B0a = mY3jR;
                    }

                    @Override // androidx.compose.runtime.UvR31Td
                    public void dispose() {
                        this.eszJ2B0a.zDWsfFRp = null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0366MY3jR(MY3jR mY3jR) {
                    super(1);
                    this.this$0 = mY3jR;
                }

                @Override // kotlin.jvm.functions.Function1
                public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
                    return new C0367MY3jR(this.this$0);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0365MY3jR(O5Z56VT6 o5z56vt6, MY3jR mY3jR) {
                super(2);
                this.this$0 = o5z56vt6;
                this.this$1 = mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                androidx.compose.runtime.SFMiYa sFMiYa2;
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1403994769, i10, -1, "androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory.CachedItemContent.createContentLambda.<anonymous> (LazyLayoutItemContentFactory.kt:91)");
                }
                JmXmcSi jmXmcSi = (JmXmcSi) this.this$0.zDWsfFRp().invoke();
                int iOsx7Pl0E = this.this$1.osx7Pl0E();
                if ((iOsx7Pl0E >= jmXmcSi.getItemCount() || !Intrinsics.areEqual(jmXmcSi.getKey(iOsx7Pl0E), this.this$1.dUI84())) && (iOsx7Pl0E = jmXmcSi.getIndex(this.this$1.dUI84())) != -1) {
                    this.this$1.eLbhX59K = iOsx7Pl0E;
                }
                int i11 = iOsx7Pl0E;
                if (i11 != -1) {
                    sFMiYa.rJCQt16(-660479623);
                    sFMiYa2 = sFMiYa;
                    AXWzg4r.eszJ2B0a(jmXmcSi, VX4rr.eszJ2B0a(this.this$0.eszJ2B0a), i11, VX4rr.eszJ2B0a(this.this$1.dUI84()), sFMiYa2, 0);
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2 = sFMiYa;
                    sFMiYa2.rJCQt16(-660272047);
                    sFMiYa2.uYRSwDm();
                }
                Object objDUI84 = this.this$1.dUI84();
                boolean zANB31q = sFMiYa2.aNB31q(this.this$1);
                MY3jR mY3jR = this.this$1;
                Object objSgXstV = sFMiYa2.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new C0366MY3jR(mY3jR);
                    sFMiYa2.z3luKc(objSgXstV);
                }
                androidx.compose.runtime.CWlPQz9u.eLbhX59K(objDUI84, (Function1) objSgXstV, sFMiYa2, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public MY3jR(int i10, Object obj, Object obj2) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = obj2;
            this.eLbhX59K = i10;
        }

        public final Object dUI84() {
            return this.eszJ2B0a;
        }

        public final Function2 eLbhX59K() {
            return androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1403994769, true, new C0365MY3jR(O5Z56VT6.this, this));
        }

        public final Object ivfTYNl() {
            return this.aXYSYCVY;
        }

        public final int osx7Pl0E() {
            return this.eLbhX59K;
        }

        public final Function2 zDWsfFRp() {
            Function2 function2 = this.zDWsfFRp;
            if (function2 != null) {
                return function2;
            }
            Function2 function2ELbhX59K = eLbhX59K();
            this.zDWsfFRp = function2ELbhX59K;
            return function2ELbhX59K;
        }
    }

    public O5Z56VT6(androidx.compose.runtime.saveable.LNd998w lNd998w, Function0 function0) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = function0;
    }

    public final Function2 aXYSYCVY(int i10, Object obj, Object obj2) {
        MY3jR mY3jR = (MY3jR) this.eLbhX59K.get(obj);
        if (mY3jR != null && mY3jR.osx7Pl0E() == i10 && Intrinsics.areEqual(mY3jR.ivfTYNl(), obj2)) {
            return mY3jR.zDWsfFRp();
        }
        MY3jR mY3jR2 = new MY3jR(i10, obj, obj2);
        this.eLbhX59K.put(obj, mY3jR2);
        return mY3jR2.zDWsfFRp();
    }

    public final Object eLbhX59K(Object obj) {
        if (obj == null) {
            return null;
        }
        MY3jR mY3jR = (MY3jR) this.eLbhX59K.get(obj);
        if (mY3jR != null) {
            return mY3jR.ivfTYNl();
        }
        JmXmcSi jmXmcSi = (JmXmcSi) this.aXYSYCVY.invoke();
        int index = jmXmcSi.getIndex(obj);
        if (index != -1) {
            return jmXmcSi.getContentType(index);
        }
        return null;
    }

    public final Function0 zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
