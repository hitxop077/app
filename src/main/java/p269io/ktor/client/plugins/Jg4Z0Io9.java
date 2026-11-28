package p269io.ktor.client.plugins;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.text.Charsets;
import p269io.ktor.client.plugins.api.HicDZW;
import p269io.ktor.client.plugins.api.LNd998w;
import p269io.ktor.client.plugins.api.VVpVRy;
import p269io.ktor.utils.io.XbU7b;
import p409na.GU39Hcg;
import p409na.JmXmcSi;
import p409na.LksRT6;
import p409na.VI3TfJlk;
import p409na.W7Cnq5;
import p591tb.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Jg4Z0Io9 {
    public static final ku.RFQ3AA8 eszJ2B0a = p621ua.MY3jR.eszJ2B0a("io.ktor.client.plugins.HttpPlainText");
    public static final p269io.ktor.client.plugins.api.AAnYcst aXYSYCVY = HicDZW.aXYSYCVY("HttpPlainText", MY3jR.INSTANCE, new Function1() { // from class: io.ktor.client.plugins.JmXmcSi
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Jg4Z0Io9.aXYSYCVY((LNd998w) obj);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ String $acceptCharsetHeader;
        final /* synthetic */ Charset $requestCharset;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Charset charset, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$acceptCharsetHeader = str;
            this.$requestCharset = charset;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p317ka.LNd998w lNd998w = (p317ka.LNd998w) this.L$0;
            Object obj2 = this.L$1;
            Jg4Z0Io9.eLbhX59K(this.$acceptCharsetHeader, lNd998w);
            if (!(obj2 instanceof String)) {
                return null;
            }
            W7Cnq5 w7Cnq5ZDWsfFRp = LksRT6.zDWsfFRp(lNd998w);
            if (w7Cnq5ZDWsfFRp == null || Intrinsics.areEqual(w7Cnq5ZDWsfFRp.ivfTYNl(), W7Cnq5.LNd998w.eszJ2B0a.eszJ2B0a().ivfTYNl())) {
                return Jg4Z0Io9.ivfTYNl(this.$requestCharset, lNd998w, (String) obj2, w7Cnq5ZDWsfFRp);
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(p317ka.LNd998w lNd998w, Object obj, Continuation<? super p469pa.RFQ3AA8> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$acceptCharsetHeader, this.$requestCharset, continuation);
            aAnYcst.L$0 = lNd998w;
            aAnYcst.L$1 = obj;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(p680wa.MY3jR.dUI84((Charset) obj), p680wa.MY3jR.dUI84((Charset) obj2));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, AXWzg4r.class, "<init>", "<init>()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final AXWzg4r invoke() {
            return new AXWzg4r();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues((Float) ((Pair) obj2).getSecond(), (Float) ((Pair) obj).getSecond());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function5 {
        final /* synthetic */ Charset $responseCharsetFallback;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Charset charset, Continuation<? super RFQ3AA8> continuation) {
            super(5, continuation);
            this.$responseCharsetFallback = charset;
        }

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(VVpVRy vVpVRy, p269io.ktor.client.statement.RFQ3AA8 rfq3aa8, p269io.ktor.utils.io.LNd998w lNd998w, p651va.MY3jR mY3jR, Continuation<Object> continuation) {
            RFQ3AA8 rfq3aa9 = new RFQ3AA8(this.$responseCharsetFallback, continuation);
            rfq3aa9.L$0 = rfq3aa8;
            rfq3aa9.L$1 = lNd998w;
            rfq3aa9.L$2 = mY3jR;
            return rfq3aa9.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p269io.ktor.client.statement.RFQ3AA8 rfq3aa8;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p269io.ktor.client.statement.RFQ3AA8 rfq3aa9 = (p269io.ktor.client.statement.RFQ3AA8) this.L$0;
                p269io.ktor.utils.io.LNd998w lNd998w = (p269io.ktor.utils.io.LNd998w) this.L$1;
                if (!Intrinsics.areEqual(((p651va.MY3jR) this.L$2).eszJ2B0a(), Reflection.getOrCreateKotlinClass(String.class))) {
                    return null;
                }
                this.L$0 = rfq3aa9;
                this.L$1 = null;
                this.label = 1;
                Object objZPJpxWz = XbU7b.zPJpxWz(lNd998w, this);
                if (objZPJpxWz == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rfq3aa8 = rfq3aa9;
                obj = objZPJpxWz;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rfq3aa8 = (p269io.ktor.client.statement.RFQ3AA8) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            return Jg4Z0Io9.zDWsfFRp(this.$responseCharsetFallback, rfq3aa8.d2pAT(), (Gyx10a) obj);
        }
    }

    public static final Unit aXYSYCVY(p269io.ktor.client.plugins.api.LNd998w createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        List<Pair> listSortedWith = CollectionsKt.sortedWith(MapsKt.toList(((AXWzg4r) createClientPlugin.ivfTYNl()).eszJ2B0a()), new N1vNRFSd());
        Charset charsetELbhX59K = ((AXWzg4r) createClientPlugin.ivfTYNl()).eLbhX59K();
        Set setAXYSYCVY = ((AXWzg4r) createClientPlugin.ivfTYNl()).aXYSYCVY();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setAXYSYCVY) {
            if (!((AXWzg4r) createClientPlugin.ivfTYNl()).eszJ2B0a().containsKey((Charset) obj)) {
                arrayList.add(obj);
            }
        }
        List<Charset> listSortedWith2 = CollectionsKt.sortedWith(arrayList, new LNd998w());
        StringBuilder sb2 = new StringBuilder();
        for (Charset charset : listSortedWith2) {
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            sb2.append(p680wa.MY3jR.dUI84(charset));
        }
        for (Pair pair : listSortedWith) {
            Charset charset2 = (Charset) pair.component1();
            float fFloatValue = ((Number) pair.component2()).floatValue();
            if (sb2.length() > 0) {
                sb2.append(",");
            }
            double d10 = fFloatValue;
            if (0.0d > d10 || d10 > 1.0d) {
                throw new IllegalStateException("Check failed.");
            }
            sb2.append(p680wa.MY3jR.dUI84(charset2) + ";q=" + (((double) MathKt.roundToInt(100 * fFloatValue)) / 100.0d));
        }
        if (sb2.length() == 0) {
            sb2.append(p680wa.MY3jR.dUI84(charsetELbhX59K));
        }
        String string = sb2.toString();
        Charset charsetZDWsfFRp = ((AXWzg4r) createClientPlugin.ivfTYNl()).zDWsfFRp();
        if (charsetZDWsfFRp == null && (charsetZDWsfFRp = (Charset) CollectionsKt.firstOrNull(listSortedWith2)) == null) {
            Pair pair2 = (Pair) CollectionsKt.firstOrNull(listSortedWith);
            charsetZDWsfFRp = pair2 != null ? (Charset) pair2.getFirst() : null;
            if (charsetZDWsfFRp == null) {
                charsetZDWsfFRp = Charsets.UTF_8;
            }
        }
        createClientPlugin.osx7Pl0E(QChIE25g.eszJ2B0a, new AAnYcst(string, charsetZDWsfFRp, null));
        createClientPlugin.oZ7qYn(new RFQ3AA8(charsetELbhX59K, null));
        return Unit.INSTANCE;
    }

    public static final void eLbhX59K(String str, p317ka.LNd998w lNd998w) {
        VI3TfJlk vI3TfJlkEszJ2B0a = lNd998w.eszJ2B0a();
        JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
        if (vI3TfJlkEszJ2B0a.rjljd6i(jmXmcSi.zDWsfFRp()) != null) {
            return;
        }
        eszJ2B0a.trace("Adding Accept-Charset=" + str + " to " + lNd998w.zPJpxWz());
        lNd998w.eszJ2B0a().q1ORKN(jmXmcSi.zDWsfFRp(), str);
    }

    public static final p469pa.RFQ3AA8 ivfTYNl(Charset charset, p317ka.LNd998w lNd998w, String str, W7Cnq5 w7Cnq5) {
        Charset charsetEszJ2B0a;
        W7Cnq5 w7Cnq5EszJ2B0a = w7Cnq5 == null ? W7Cnq5.LNd998w.eszJ2B0a.eszJ2B0a() : w7Cnq5;
        if (w7Cnq5 != null && (charsetEszJ2B0a = GU39Hcg.eszJ2B0a(w7Cnq5)) != null) {
            charset = charsetEszJ2B0a;
        }
        eszJ2B0a.trace("Sending request body to " + lNd998w.zPJpxWz() + " as text/plain with charset " + charset);
        return new p469pa.N1vNRFSd(str, GU39Hcg.aXYSYCVY(w7Cnq5EszJ2B0a, charset), null, 4, null);
    }

    public static final p269io.ktor.client.plugins.api.AAnYcst rjljd6i() {
        return aXYSYCVY;
    }

    public static final String zDWsfFRp(Charset charset, p269io.ktor.client.call.AAnYcst aAnYcst, Gyx10a gyx10a) {
        Charset charsetEszJ2B0a = LksRT6.eszJ2B0a(aAnYcst.ivfTYNl());
        if (charsetEszJ2B0a != null) {
            charset = charsetEszJ2B0a;
        }
        eszJ2B0a.trace("Reading response body for " + aAnYcst.zDWsfFRp().getUrl() + " as String with charset " + charset);
        return p709xa.XbU7b.aXYSYCVY(gyx10a, charset, 0, 2, null);
    }
}
