package androidx.compose.runtime.saveable;

import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.O0DWnU;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.UvR31Td;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements androidx.compose.runtime.saveable.LNd998w {
    public final Map aXYSYCVY;
    public W7Cnq5 eLbhX59K;
    public final Map eszJ2B0a;
    public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(null);
    public static final JQAVH ivfTYNl = Lx1jI.eszJ2B0a(MY3jR.INSTANCE, AAnYcst.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final N1vNRFSd invoke(Map<Object, Map<String, List<Object>>> map) {
            return new N1vNRFSd(map);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w {
        public boolean aXYSYCVY = true;
        public final W7Cnq5 eLbhX59K;
        public final Object eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(N1vNRFSd n1vNRFSd) {
                super(1);
                this.this$0 = n1vNRFSd;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj) {
                W7Cnq5 w7Cnq5DUI84 = this.this$0.dUI84();
                return Boolean.valueOf(w7Cnq5DUI84 != null ? w7Cnq5DUI84.eszJ2B0a(obj) : true);
            }
        }

        public LNd998w(Object obj) {
            this.eszJ2B0a = obj;
            this.eLbhX59K = HicDZW.eszJ2B0a((Map) N1vNRFSd.this.eszJ2B0a.get(obj), new MY3jR(N1vNRFSd.this));
        }

        public final void aXYSYCVY(Map map) {
            if (this.aXYSYCVY) {
                Map mapELbhX59K = this.eLbhX59K.eLbhX59K();
                if (mapELbhX59K.isEmpty()) {
                    map.remove(this.eszJ2B0a);
                } else {
                    map.put(this.eszJ2B0a, mapELbhX59K);
                }
            }
        }

        public final void eLbhX59K(boolean z10) {
            this.aXYSYCVY = z10;
        }

        public final W7Cnq5 eszJ2B0a() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Map<Object, Map<String, List<Object>>> invoke(Bv3FS bv3FS, N1vNRFSd n1vNRFSd) {
            return n1vNRFSd.oZ7qYn();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.saveable.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0500N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ Object $key;
        final /* synthetic */ LNd998w $registryHolder;

        /* JADX INFO: renamed from: androidx.compose.runtime.saveable.N1vNRFSd$N1vNRFSd$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements UvR31Td {
            public final /* synthetic */ N1vNRFSd aXYSYCVY;
            public final /* synthetic */ Object eLbhX59K;
            public final /* synthetic */ LNd998w eszJ2B0a;

            public MY3jR(LNd998w lNd998w, N1vNRFSd n1vNRFSd, Object obj) {
                this.eszJ2B0a = lNd998w;
                this.aXYSYCVY = n1vNRFSd;
                this.eLbhX59K = obj;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.aXYSYCVY(this.aXYSYCVY.eszJ2B0a);
                this.aXYSYCVY.aXYSYCVY.remove(this.eLbhX59K);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0500N1vNRFSd(Object obj, LNd998w lNd998w) {
            super(1);
            this.$key = obj;
            this.$registryHolder = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function1
        public final UvR31Td invoke(O0DWnU o0DWnU) {
            boolean zContainsKey = N1vNRFSd.this.aXYSYCVY.containsKey(this.$key);
            Object obj = this.$key;
            if (!zContainsKey) {
                N1vNRFSd.this.eszJ2B0a.remove(this.$key);
                N1vNRFSd.this.aXYSYCVY.put(this.$key, this.$registryHolder);
                return new MY3jR(this.$registryHolder, N1vNRFSd.this, this.$key);
            }
            throw new IllegalArgumentException(("Key " + obj + " was used multiple times ").toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JQAVH eszJ2B0a() {
            return N1vNRFSd.ivfTYNl;
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<SFMiYa, Integer, Unit> $content;
        final /* synthetic */ Object $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Object obj, Function2<? super SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$key = obj;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            N1vNRFSd.this.ivfTYNl(this.$key, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public N1vNRFSd(Map map) {
        this.eszJ2B0a = map;
        this.aXYSYCVY = new LinkedHashMap();
    }

    public final W7Cnq5 dUI84() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.runtime.saveable.LNd998w
    public void ivfTYNl(Object obj, Function2 function2, SFMiYa sFMiYa, int i10) {
        int i11;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1198538093);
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
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1198538093, i11, -1, "androidx.compose.runtime.saveable.SaveableStateHolderImpl.SaveableStateProvider (SaveableStateHolder.kt:75)");
            }
            sFMiYaMK94T.zPJpxWz(207, obj);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                W7Cnq5 w7Cnq5 = this.eLbhX59K;
                if (!(w7Cnq5 != null ? w7Cnq5.eszJ2B0a(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                objSgXstV = new LNd998w(obj);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            LNd998w lNd998w = (LNd998w) objSgXstV;
            LksRT6.eszJ2B0a(HicDZW.zDWsfFRp().zDWsfFRp(lNd998w.eszJ2B0a()), function2, sFMiYaMK94T, (i11 & 112) | HTDmd.rjljd6i);
            Unit unit = Unit.INSTANCE;
            boolean zANB31q = sFMiYaMK94T.aNB31q(this) | sFMiYaMK94T.aNB31q(obj) | sFMiYaMK94T.aNB31q(lNd998w);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new C0500N1vNRFSd(obj, lNd998w);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            CWlPQz9u.eLbhX59K(unit, (Function1) objSgXstV2, sFMiYaMK94T, 6);
            sFMiYaMK94T.f4bPf();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new XbU7b(obj, function2, i10));
        }
    }

    public final Map oZ7qYn() {
        Map mutableMap = MapsKt.toMutableMap(this.eszJ2B0a);
        Iterator it2 = this.aXYSYCVY.values().iterator();
        while (it2.hasNext()) {
            ((LNd998w) it2.next()).aXYSYCVY(mutableMap);
        }
        if (mutableMap.isEmpty()) {
            return null;
        }
        return mutableMap;
    }

    public final void rjljd6i(W7Cnq5 w7Cnq5) {
        this.eLbhX59K = w7Cnq5;
    }

    @Override // androidx.compose.runtime.saveable.LNd998w
    public void zDWsfFRp(Object obj) {
        LNd998w lNd998w = (LNd998w) this.aXYSYCVY.get(obj);
        if (lNd998w != null) {
            lNd998w.eLbhX59K(false);
        } else {
            this.eszJ2B0a.remove(obj);
        }
    }

    public /* synthetic */ N1vNRFSd(Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map);
    }
}
