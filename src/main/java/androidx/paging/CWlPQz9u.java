package androidx.paging;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CWlPQz9u {
    public final PNhZ1c aXYSYCVY;
    public final JmXmcSi eLbhX59K;
    public final kotlinx.coroutines.flow.HicDZW eszJ2B0a;
    public final Function0 zDWsfFRp;
    public static final LNd998w ivfTYNl = new LNd998w(null);
    public static final PNhZ1c osx7Pl0E = new RFQ3AA8();
    public static final JmXmcSi dUI84 = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements JmXmcSi {
        @Override // androidx.paging.JmXmcSi
        public void eszJ2B0a(ROakya viewportHint) {
            Intrinsics.checkNotNullParameter(viewportHint, "viewportHint");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ List<Object> $data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(List<Object> list) {
                super(0);
                this.$data = list;
            }

            @Override // kotlin.jvm.functions.Function0
            public final RNKsLmd.AAnYcst invoke() {
                return RNKsLmd.AAnYcst.dUI84.eLbhX59K(CollectionsKt.listOf(new FtRxP0tp(0, this.$data)), 0, 0, LksRT6.zDWsfFRp.eszJ2B0a(), null);
            }
        }

        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CWlPQz9u aXYSYCVY(List data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new CWlPQz9u(kotlinx.coroutines.flow.Lx1jI.f4bPf(new RNKsLmd.LNd998w(data, null, null)), zDWsfFRp(), eLbhX59K(), new MY3jR(data));
        }

        public final JmXmcSi eLbhX59K() {
            return CWlPQz9u.dUI84;
        }

        public final CWlPQz9u eszJ2B0a() {
            return new CWlPQz9u(kotlinx.coroutines.flow.Lx1jI.f4bPf(new RNKsLmd.LNd998w(CollectionsKt.emptyList(), null, null)), zDWsfFRp(), eLbhX59K(), null, 8, null);
        }

        public final PNhZ1c zDWsfFRp() {
            return CWlPQz9u.osx7Pl0E;
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements PNhZ1c {
    }

    public CWlPQz9u(kotlinx.coroutines.flow.HicDZW flow, PNhZ1c uiReceiver, JmXmcSi hintReceiver, Function0 cachedPageEvent) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(uiReceiver, "uiReceiver");
        Intrinsics.checkNotNullParameter(hintReceiver, "hintReceiver");
        Intrinsics.checkNotNullParameter(cachedPageEvent, "cachedPageEvent");
        this.eszJ2B0a = flow;
        this.aXYSYCVY = uiReceiver;
        this.eLbhX59K = hintReceiver;
        this.zDWsfFRp = cachedPageEvent;
    }

    public final RNKsLmd.AAnYcst eLbhX59K() {
        return (RNKsLmd.AAnYcst) this.zDWsfFRp.invoke();
    }

    public final JmXmcSi ivfTYNl() {
        return this.eLbhX59K;
    }

    public final PNhZ1c osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public final kotlinx.coroutines.flow.HicDZW zDWsfFRp() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ CWlPQz9u(kotlinx.coroutines.flow.HicDZW hicDZW, PNhZ1c pNhZ1c, JmXmcSi jmXmcSi, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(hicDZW, pNhZ1c, jmXmcSi, (i10 & 8) != 0 ? MY3jR.INSTANCE : function0);
    }
}
