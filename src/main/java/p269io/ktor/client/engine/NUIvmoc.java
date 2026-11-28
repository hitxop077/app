package p269io.ktor.client.engine;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p348la.LNd998w;
import p409na.JmXmcSi;
import p409na.U080F;
import p409na.VI3TfJlk;
import p409na.W7Cnq5;
import p469pa.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc {
    public static final Set aXYSYCVY;
    public static final String eszJ2B0a = "ktor-client";

    static {
        JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
        aXYSYCVY = SetsKt.setOf((Object[]) new String[]{jmXmcSi.rjljd6i(), jmXmcSi.zPJpxWz(), jmXmcSi.uYRSwDm(), jmXmcSi.q1ORKN(), jmXmcSi.uTIfLNK0()});
    }

    public static final boolean dUI84() {
        return !p499qa.JmXmcSi.eszJ2B0a.eszJ2B0a();
    }

    public static final Object eLbhX59K(Continuation continuation) {
        CoroutineContext.Element element = continuation.get$context().get(VVpVRy.vo5p9AUA);
        Intrinsics.checkNotNull(element);
        return ((VVpVRy) element).aXYSYCVY();
    }

    public static final Unit ivfTYNl(U080F u080f, RFQ3AA8 rfq3aa8, VI3TfJlk buildHeaders) {
        Intrinsics.checkNotNullParameter(buildHeaders, "$this$buildHeaders");
        buildHeaders.osx7Pl0E(u080f);
        buildHeaders.osx7Pl0E(rfq3aa8.eLbhX59K());
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(Function2 function2, String key, List values) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(values, "values");
        JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
        if (Intrinsics.areEqual(jmXmcSi.osx7Pl0E(), key)) {
            return Unit.INSTANCE;
        }
        if (Intrinsics.areEqual(jmXmcSi.dUI84(), key)) {
            return Unit.INSTANCE;
        }
        if (aXYSYCVY.contains(key)) {
            Iterator it2 = values.iterator();
            while (it2.hasNext()) {
                function2.invoke(key, (String) it2.next());
            }
        } else {
            function2.invoke(key, CollectionsKt.joinToString$default(values, Intrinsics.areEqual(jmXmcSi.oZ7qYn(), key) ? "; " : ",", null, null, 0, null, null, 62, null));
        }
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(final U080F requestHeaders, final RFQ3AA8 content, final Function2 block) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(block, "block");
        LNd998w.eszJ2B0a(new Function1() { // from class: io.ktor.client.engine.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.ivfTYNl(requestHeaders, content, (VI3TfJlk) obj);
            }
        }).eLbhX59K(new Function2() { // from class: io.ktor.client.engine.U080F
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return NUIvmoc.osx7Pl0E(block, (String) obj, (List) obj2);
            }
        });
        JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
        if (requestHeaders.get(jmXmcSi.jAM6dcNA()) == null && content.eLbhX59K().get(jmXmcSi.jAM6dcNA()) == null && dUI84()) {
            block.invoke(jmXmcSi.jAM6dcNA(), eszJ2B0a);
        }
        W7Cnq5 w7Cnq5AXYSYCVY = content.aXYSYCVY();
        if ((w7Cnq5AXYSYCVY == null || (string = w7Cnq5AXYSYCVY.toString()) == null) && (string = content.eLbhX59K().get(jmXmcSi.dUI84())) == null) {
            string = requestHeaders.get(jmXmcSi.dUI84());
        }
        Long lEszJ2B0a = content.eszJ2B0a();
        if ((lEszJ2B0a == null || (string2 = lEszJ2B0a.toString()) == null) && (string2 = content.eLbhX59K().get(jmXmcSi.osx7Pl0E())) == null) {
            string2 = requestHeaders.get(jmXmcSi.osx7Pl0E());
        }
        if (string != null) {
            block.invoke(jmXmcSi.dUI84(), string);
        }
        if (string2 != null) {
            block.invoke(jmXmcSi.osx7Pl0E(), string2);
        }
    }
}
