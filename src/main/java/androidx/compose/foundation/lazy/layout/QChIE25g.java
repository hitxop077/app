package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g implements androidx.compose.runtime.saveable.W7Cnq5, androidx.compose.runtime.saveable.LNd998w {
    public static final AAnYcst zDWsfFRp = new AAnYcst(null);
    public final FjjWA4N aXYSYCVY;
    public final Set eLbhX59K;
    public final androidx.compose.runtime.saveable.W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.QChIE25g$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0368AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.runtime.saveable.W7Cnq5 $parentRegistry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0368AAnYcst(androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5) {
                super(1);
                this.$parentRegistry = w7Cnq5;
            }

            @Override // kotlin.jvm.functions.Function1
            public final QChIE25g invoke(Map<String, ? extends List<? extends Object>> map) {
                return new QChIE25g(this.$parentRegistry, map);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function2 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Map<String, List<Object>> invoke(androidx.compose.runtime.saveable.Bv3FS bv3FS, QChIE25g qChIE25g) {
                Map<String, List<Object>> mapELbhX59K = qChIE25g.eLbhX59K();
                if (mapELbhX59K.isEmpty()) {
                    return null;
                }
                return mapELbhX59K;
            }
        }

        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.compose.runtime.saveable.JQAVH eszJ2B0a(androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5) {
            return androidx.compose.runtime.saveable.Lx1jI.eszJ2B0a(MY3jR.INSTANCE, new C0368AAnYcst(w7Cnq5));
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ Object $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Object obj, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$key = obj;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            QChIE25g.this.ivfTYNl(this.$key, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.runtime.saveable.W7Cnq5 $parentRegistry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5) {
            super(1);
            this.$parentRegistry = w7Cnq5;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5 = this.$parentRegistry;
            return Boolean.valueOf(w7Cnq5 != null ? w7Cnq5.eszJ2B0a(obj) : true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Object $key;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ Object aXYSYCVY;
            public final /* synthetic */ QChIE25g eszJ2B0a;

            public MY3jR(QChIE25g qChIE25g, Object obj) {
                this.eszJ2B0a = qChIE25g;
                this.aXYSYCVY = obj;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.eLbhX59K.add(this.aXYSYCVY);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Object obj) {
            super(1);
            this.$key = obj;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            QChIE25g.this.eLbhX59K.remove(this.$key);
            return new MY3jR(QChIE25g.this, this.$key);
        }
    }

    public QChIE25g(androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
        this.aXYSYCVY = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.eLbhX59K = new LinkedHashSet();
    }

    @Override // androidx.compose.runtime.saveable.W7Cnq5
    public androidx.compose.runtime.saveable.W7Cnq5.MY3jR aXYSYCVY(String str, Function0 function0) {
        return this.eszJ2B0a.aXYSYCVY(str, function0);
    }

    @Override // androidx.compose.runtime.saveable.W7Cnq5
    public Map eLbhX59K() {
        androidx.compose.runtime.saveable.LNd998w lNd998wOZ7qYn = oZ7qYn();
        if (lNd998wOZ7qYn != null) {
            Iterator it2 = this.eLbhX59K.iterator();
            while (it2.hasNext()) {
                lNd998wOZ7qYn.zDWsfFRp(it2.next());
            }
        }
        return this.eszJ2B0a.eLbhX59K();
    }

    @Override // androidx.compose.runtime.saveable.W7Cnq5
    public boolean eszJ2B0a(Object obj) {
        return this.eszJ2B0a.eszJ2B0a(obj);
    }

    @Override // androidx.compose.runtime.saveable.LNd998w
    public void ivfTYNl(Object obj, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-697180401);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-697180401, i11, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolder.SaveableStateProvider (LazySaveableStateHolder.kt:82)");
            }
            androidx.compose.runtime.saveable.LNd998w lNd998wOZ7qYn = oZ7qYn();
            if (lNd998wOZ7qYn == null) {
                throw new IllegalArgumentException("null wrappedHolder");
            }
            int i12 = i11 & 14;
            lNd998wOZ7qYn.ivfTYNl(obj, function2, sFMiYaMK94T, i11 & 126);
            boolean zANB31q = sFMiYaMK94T.aNB31q(this) | sFMiYaMK94T.aNB31q(obj);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new RFQ3AA8(obj);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(obj, (Function1) objSgXstV, sFMiYaMK94T, i12);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new LNd998w(obj, function2, i10));
        }
    }

    public final androidx.compose.runtime.saveable.LNd998w oZ7qYn() {
        return (androidx.compose.runtime.saveable.LNd998w) this.aXYSYCVY.getValue();
    }

    @Override // androidx.compose.runtime.saveable.W7Cnq5
    public Object osx7Pl0E(String str) {
        return this.eszJ2B0a.osx7Pl0E(str);
    }

    public final void rjljd6i(androidx.compose.runtime.saveable.LNd998w lNd998w) {
        this.aXYSYCVY.setValue(lNd998w);
    }

    @Override // androidx.compose.runtime.saveable.LNd998w
    public void zDWsfFRp(Object obj) {
        androidx.compose.runtime.saveable.LNd998w lNd998wOZ7qYn = oZ7qYn();
        if (lNd998wOZ7qYn == null) {
            throw new IllegalArgumentException("null wrappedHolder");
        }
        lNd998wOZ7qYn.zDWsfFRp(obj);
    }

    public QChIE25g(androidx.compose.runtime.saveable.W7Cnq5 w7Cnq5, Map map) {
        this(androidx.compose.runtime.saveable.HicDZW.eszJ2B0a(map, new MY3jR(w7Cnq5)));
    }
}
