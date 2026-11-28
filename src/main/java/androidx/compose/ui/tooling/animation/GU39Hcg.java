package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.core.LksRT6;
import androidx.compose.animation.core.ROakya;
import androidx.compose.animation.core.VaiTyLF;
import androidx.compose.animation.tooling.ComposeAnimation;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg {
    public final boolean eLbhX59K;
    public final Function0 eszJ2B0a;
    public final String aXYSYCVY = "PreviewAnimationClock";
    public final Map zDWsfFRp = new LinkedHashMap();
    public final Map ivfTYNl = new LinkedHashMap();
    public final Map osx7Pl0E = new LinkedHashMap();
    public final Map dUI84 = new LinkedHashMap();
    public final Map oZ7qYn = new LinkedHashMap();
    public final LinkedHashSet rjljd6i = new LinkedHashSet();
    public final LinkedHashSet zPJpxWz = new LinkedHashSet();
    public final Object qLLw0g = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ ROakya $animation;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ROakya rOakya, GU39Hcg gU39Hcg) {
            super(1);
            this.$animation = rOakya;
            this.this$0 = gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m266invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m266invoke(Object obj) {
            androidx.compose.ui.tooling.animation.AAnYcst aAnYcstAXYSYCVY = androidx.compose.ui.tooling.animation.AAnYcst.ivfTYNl.aXYSYCVY(this.$animation);
            if (aAnYcstAXYSYCVY == null) {
                this.this$0.eLbhX59K(this.$animation.zPJpxWz());
                return;
            }
            GU39Hcg gU39Hcg = this.this$0;
            gU39Hcg.osx7Pl0E().put(aAnYcstAXYSYCVY, new ojezz.N1vNRFSd(aAnYcstAXYSYCVY));
            gU39Hcg.zPJpxWz(aAnYcstAXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.tooling.animation.N1vNRFSd.GU39Hcg $animation;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ GU39Hcg this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(GU39Hcg gU39Hcg) {
                super(0);
                this.this$0 = gU39Hcg;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Long invoke() {
                Long lValueOf;
                Iterator it2 = this.this$0.zDWsfFRp().iterator();
                Long lValueOf2 = null;
                if (it2.hasNext()) {
                    lValueOf = Long.valueOf(((ojezz.RFQ3AA8) it2.next()).eszJ2B0a());
                    while (it2.hasNext()) {
                        Long lValueOf3 = Long.valueOf(((ojezz.RFQ3AA8) it2.next()).eszJ2B0a());
                        if (lValueOf.compareTo(lValueOf3) < 0) {
                            lValueOf = lValueOf3;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                long jLongValue = lValueOf != null ? lValueOf.longValue() : 0L;
                Iterator it3 = this.this$0.oZ7qYn().values().iterator();
                if (it3.hasNext()) {
                    lValueOf2 = Long.valueOf(((ojezz.LNd998w) it3.next()).zDWsfFRp());
                    while (it3.hasNext()) {
                        Long lValueOf4 = Long.valueOf(((ojezz.LNd998w) it3.next()).zDWsfFRp());
                        if (lValueOf2.compareTo(lValueOf4) < 0) {
                            lValueOf2 = lValueOf4;
                        }
                    }
                }
                return Long.valueOf(Math.max(jLongValue, lValueOf2 != null ? lValueOf2.longValue() : 0L));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.ui.tooling.animation.N1vNRFSd.GU39Hcg gU39Hcg, GU39Hcg gU39Hcg2) {
            super(1);
            this.$animation = gU39Hcg;
            this.this$0 = gU39Hcg2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m267invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m267invoke(Object obj) {
            W7Cnq5 w7Cnq5AXYSYCVY = W7Cnq5.osx7Pl0E.aXYSYCVY(this.$animation);
            if (w7Cnq5AXYSYCVY != null) {
                GU39Hcg gU39Hcg = this.this$0;
                gU39Hcg.oZ7qYn().put(w7Cnq5AXYSYCVY, new ojezz.LNd998w(w7Cnq5AXYSYCVY, new MY3jR(gU39Hcg)));
                gU39Hcg.zPJpxWz(w7Cnq5AXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.tooling.animation.N1vNRFSd.RFQ3AA8 $animation;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.tooling.animation.N1vNRFSd.RFQ3AA8 rfq3aa8, GU39Hcg gU39Hcg) {
            super(1);
            this.$animation = rfq3aa8;
            this.this$0 = gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m268invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m268invoke(Object obj) {
            androidx.compose.ui.tooling.animation.MY3jR mY3jRAXYSYCVY = androidx.compose.ui.tooling.animation.MY3jR.dUI84.aXYSYCVY(this.$animation);
            if (mY3jRAXYSYCVY == null) {
                this.this$0.eLbhX59K(this.$animation.eszJ2B0a().qLLw0g());
                return;
            }
            GU39Hcg gU39Hcg = this.this$0;
            gU39Hcg.ivfTYNl().put(mY3jRAXYSYCVY, new ojezz.MY3jR(mY3jRAXYSYCVY));
            gU39Hcg.zPJpxWz(mY3jRAXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ ROakya $animation;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(ROakya rOakya, GU39Hcg gU39Hcg) {
            super(1);
            this.$animation = rOakya;
            this.this$0 = gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m269invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m269invoke(Object obj) {
            Lx1jI lx1jIEszJ2B0a = Bv3FS.eszJ2B0a(this.$animation);
            if (lx1jIEszJ2B0a == null) {
                this.this$0.eLbhX59K(this.$animation.zPJpxWz());
                return;
            }
            GU39Hcg gU39Hcg = this.this$0;
            gU39Hcg.rjljd6i().put(lx1jIEszJ2B0a, new ojezz.N1vNRFSd(lx1jIEszJ2B0a));
            gU39Hcg.zPJpxWz(lx1jIEszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ ROakya $animation;
        final /* synthetic */ Function0<Unit> $onSeek;
        final /* synthetic */ GU39Hcg this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(ROakya rOakya, Function0<Unit> function0, GU39Hcg gU39Hcg) {
            super(1);
            this.$animation = rOakya;
            this.$onSeek = function0;
            this.this$0 = gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m270invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m270invoke(Object obj) {
            Intrinsics.checkNotNull(this.$animation, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Boolean>");
            androidx.compose.ui.tooling.animation.RFQ3AA8 rfq3aa8EszJ2B0a = androidx.compose.ui.tooling.animation.LNd998w.eszJ2B0a(this.$animation);
            this.$onSeek.invoke();
            Map mapDUI84 = this.this$0.dUI84();
            ojezz.AAnYcst aAnYcst = new ojezz.AAnYcst(rfq3aa8EszJ2B0a);
            aAnYcst.zDWsfFRp(0L);
            mapDUI84.put(rfq3aa8EszJ2B0a, aAnYcst);
            this.this$0.zPJpxWz(rfq3aa8EszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        final /* synthetic */ String $label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str) {
            super(1);
            this.$label = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m271invoke(obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m271invoke(Object obj) {
            GU39Hcg.this.eLbhX59K(this.$label);
        }
    }

    public GU39Hcg(Function0 function0) {
        this.eszJ2B0a = function0;
    }

    public final Map dUI84() {
        return this.ivfTYNl;
    }

    public final void eLbhX59K(String str) {
        VVpVRy vVpVRyEszJ2B0a = VVpVRy.ivfTYNl.eszJ2B0a(str);
        if (vVpVRyEszJ2B0a != null) {
            this.rjljd6i.add(vVpVRyEszJ2B0a);
            zPJpxWz(vVpVRyEszJ2B0a);
        }
    }

    public final Map ivfTYNl() {
        return this.osx7Pl0E;
    }

    public final void jAM6dcNA(VaiTyLF vaiTyLF) {
        oyaOvpOs(vaiTyLF, "TargetBasedAnimation");
    }

    public final void mTWLV(LksRT6 lksRT6) {
        oyaOvpOs(lksRT6, "DecayAnimation");
    }

    public final Map oZ7qYn() {
        return this.dUI84;
    }

    public final Map osx7Pl0E() {
        return this.oZ7qYn;
    }

    public final void oyaOvpOs(Object obj, String str) {
        yxejkub(obj, new XbU7b(str));
    }

    public final void q1ORKN(androidx.compose.ui.tooling.animation.N1vNRFSd.RFQ3AA8 rfq3aa8) {
        yxejkub(rfq3aa8.eszJ2B0a(), new MY3jR(rfq3aa8, this));
    }

    public final void qLLw0g(Object obj) {
        oyaOvpOs(obj, "animateContentSize");
    }

    public final void rJCQt16(androidx.compose.ui.tooling.animation.N1vNRFSd.GU39Hcg gU39Hcg) {
        yxejkub(gU39Hcg.eszJ2B0a(), new LNd998w(gU39Hcg, this));
    }

    public final Map rjljd6i() {
        return this.zDWsfFRp;
    }

    public final void rtsRj(ROakya rOakya) {
        yxejkub(rOakya, new N1vNRFSd(rOakya, this));
    }

    public final void uTIfLNK0(ROakya rOakya) {
        yxejkub(rOakya, new AAnYcst(rOakya, this));
    }

    public final void uYRSwDm(ROakya rOakya, Function0 function0) {
        if (rOakya.oZ7qYn() instanceof Boolean) {
            yxejkub(rOakya, new RFQ3AA8(rOakya, function0, this));
        }
    }

    public final boolean yxejkub(Object obj, Function1 function1) {
        synchronized (this.qLLw0g) {
            if (this.zPJpxWz.contains(obj)) {
                if (this.eLbhX59K) {
                    Objects.toString(obj);
                }
                return false;
            }
            this.zPJpxWz.add(obj);
            function1.invoke(obj);
            if (!this.eLbhX59K) {
                return true;
            }
            Objects.toString(obj);
            return true;
        }
    }

    public final List zDWsfFRp() {
        return CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus(this.zDWsfFRp.values(), (Iterable) this.ivfTYNl.values()), (Iterable) this.osx7Pl0E.values()), (Iterable) this.oZ7qYn.values());
    }

    public void zPJpxWz(ComposeAnimation composeAnimation) {
    }
}
