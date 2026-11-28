package p269io.ktor.client;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.engine.JQAVH;
import p269io.ktor.client.plugins.NUIvmoc;
import p269io.ktor.client.plugins.O5Z56VT6;
import p499qa.AAnYcst;
import p499qa.JmXmcSi;
import p499qa.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW {
    public boolean dUI84;
    public final Map eszJ2B0a = new LinkedHashMap();
    public final Map aXYSYCVY = new LinkedHashMap();
    public final Map eLbhX59K = new LinkedHashMap();
    public Function1 zDWsfFRp = new Function1() { // from class: io.ktor.client.GU39Hcg
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return HicDZW.osx7Pl0E((JQAVH) obj);
        }
    };
    public boolean ivfTYNl = true;
    public boolean osx7Pl0E = true;
    public boolean oZ7qYn = JmXmcSi.eszJ2B0a.aXYSYCVY();

    public static final AAnYcst jAM6dcNA() {
        return LNd998w.eszJ2B0a(true);
    }

    public static final Unit mTWLV(Function1 function1, Function1 function2, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (function1 != null) {
            function1.invoke(obj);
        }
        function2.invoke(obj);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<this>");
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(NUIvmoc nUIvmoc, RFQ3AA8 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        AAnYcst aAnYcst = (AAnYcst) scope.xh7Miikf().dUI84(O5Z56VT6.eszJ2B0a(), new Function0() { // from class: io.ktor.client.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.jAM6dcNA();
            }
        });
        Object obj = scope.oZ7qYn().aXYSYCVY.get(nUIvmoc.getKey());
        Intrinsics.checkNotNull(obj);
        Object objEszJ2B0a = nUIvmoc.eszJ2B0a((Function1) obj);
        nUIvmoc.aXYSYCVY(objEszJ2B0a, scope);
        aAnYcst.eLbhX59K(nUIvmoc.getKey(), objEszJ2B0a);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void uYRSwDm(HicDZW hicDZW, NUIvmoc nUIvmoc, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: io.ktor.client.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return HicDZW.yxejkub(obj2);
                }
            };
        }
        hicDZW.q1ORKN(nUIvmoc, function1);
    }

    public static final Unit yxejkub(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return Unit.INSTANCE;
    }

    public final Function1 dUI84() {
        return this.zDWsfFRp;
    }

    public final boolean oZ7qYn() {
        return this.dUI84;
    }

    public final void q1ORKN(final NUIvmoc plugin, final Function1 configure) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        Intrinsics.checkNotNullParameter(configure, "configure");
        final Function1 function1 = (Function1) this.aXYSYCVY.get(plugin.getKey());
        this.aXYSYCVY.put(plugin.getKey(), new Function1() { // from class: io.ktor.client.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.mTWLV(function1, configure, obj);
            }
        });
        if (this.eszJ2B0a.containsKey(plugin.getKey())) {
            return;
        }
        this.eszJ2B0a.put(plugin.getKey(), new Function1() { // from class: io.ktor.client.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.rJCQt16(plugin, (RFQ3AA8) obj);
            }
        });
    }

    public final void qLLw0g(RFQ3AA8 client) {
        Intrinsics.checkNotNullParameter(client, "client");
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(client);
        }
        Iterator it3 = this.eLbhX59K.values().iterator();
        while (it3.hasNext()) {
            ((Function1) it3.next()).invoke(client);
        }
    }

    public final boolean rjljd6i() {
        return this.ivfTYNl;
    }

    public final void rtsRj(HicDZW other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.ivfTYNl = other.ivfTYNl;
        this.osx7Pl0E = other.osx7Pl0E;
        this.dUI84 = other.dUI84;
        this.eszJ2B0a.putAll(other.eszJ2B0a);
        this.aXYSYCVY.putAll(other.aXYSYCVY);
        this.eLbhX59K.putAll(other.eLbhX59K);
    }

    public final void uTIfLNK0(String key, Function1 block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        this.eLbhX59K.put(key, block);
    }

    public final boolean zPJpxWz() {
        return this.osx7Pl0E;
    }
}
