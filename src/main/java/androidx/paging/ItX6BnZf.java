package androidx.paging;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf {
    public final kotlinx.coroutines.flow.ItX6BnZf aXYSYCVY;
    public final kotlinx.coroutines.flow.CWlPQz9u eLbhX59K;
    public final CopyOnWriteArrayList eszJ2B0a = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ boolean $remote;
        final /* synthetic */ H8UuVVi $state;
        final /* synthetic */ RkdvoZ $type;
        final /* synthetic */ ItX6BnZf this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(boolean z10, RkdvoZ rkdvoZ, H8UuVVi h8UuVVi, ItX6BnZf itX6BnZf) {
            super(1);
            this.$remote = z10;
            this.$type = rkdvoZ;
            this.$state = h8UuVVi;
            this.this$0 = itX6BnZf;
        }

        @Override // kotlin.jvm.functions.Function1
        public final JQAVH invoke(JQAVH jqavh) {
            LksRT6 lksRT6EszJ2B0a;
            LksRT6 lksRT6EszJ2B0a2;
            if (jqavh == null || (lksRT6EszJ2B0a = jqavh.ivfTYNl()) == null) {
                lksRT6EszJ2B0a = LksRT6.zDWsfFRp.eszJ2B0a();
            }
            if (jqavh == null || (lksRT6EszJ2B0a2 = jqavh.aXYSYCVY()) == null) {
                lksRT6EszJ2B0a2 = LksRT6.zDWsfFRp.eszJ2B0a();
            }
            if (this.$remote) {
                lksRT6EszJ2B0a2 = lksRT6EszJ2B0a2.dUI84(this.$type, this.$state);
            } else {
                lksRT6EszJ2B0a = lksRT6EszJ2B0a.dUI84(this.$type, this.$state);
            }
            return this.this$0.zDWsfFRp(jqavh, lksRT6EszJ2B0a, lksRT6EszJ2B0a2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ LksRT6 $remoteLoadStates;
        final /* synthetic */ LksRT6 $sourceLoadStates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(LksRT6 lksRT6, LksRT6 lksRT7) {
            super(1);
            this.$sourceLoadStates = lksRT6;
            this.$remoteLoadStates = lksRT7;
        }

        @Override // kotlin.jvm.functions.Function1
        public final JQAVH invoke(JQAVH jqavh) {
            return ItX6BnZf.this.zDWsfFRp(jqavh, this.$sourceLoadStates, this.$remoteLoadStates);
        }
    }

    public ItX6BnZf() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(null);
        this.aXYSYCVY = itX6BnZfEszJ2B0a;
        this.eLbhX59K = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public final void aXYSYCVY(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a.add(listener);
        JQAVH jqavh = (JQAVH) this.aXYSYCVY.getValue();
        if (jqavh != null) {
            listener.invoke(jqavh);
        }
    }

    public final void dUI84(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a.remove(listener);
    }

    public final H8UuVVi eLbhX59K(H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2, H8UuVVi h8UuVVi3, H8UuVVi h8UuVVi4) {
        if (h8UuVVi4 == null) {
            return h8UuVVi3;
        }
        if (h8UuVVi instanceof H8UuVVi.AAnYcst) {
            return (((h8UuVVi2 instanceof H8UuVVi.RFQ3AA8) && (h8UuVVi4 instanceof H8UuVVi.RFQ3AA8)) || (h8UuVVi4 instanceof H8UuVVi.MY3jR)) ? h8UuVVi4 : h8UuVVi;
        }
        return h8UuVVi4;
    }

    public final void ivfTYNl(Function1 function1) {
        Object value;
        JQAVH jqavh;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.aXYSYCVY;
        do {
            value = itX6BnZf.getValue();
            JQAVH jqavh2 = (JQAVH) value;
            jqavh = (JQAVH) function1.invoke(jqavh2);
            if (Intrinsics.areEqual(jqavh2, jqavh)) {
                return;
            }
        } while (!itX6BnZf.compareAndSet(value, jqavh));
        if (jqavh != null) {
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((Function1) it2.next()).invoke(jqavh);
            }
        }
    }

    public final void oZ7qYn(LksRT6 sourceLoadStates, LksRT6 lksRT6) {
        Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
        ivfTYNl(new MY3jR(sourceLoadStates, lksRT6));
    }

    public final kotlinx.coroutines.flow.CWlPQz9u osx7Pl0E() {
        return this.eLbhX59K;
    }

    public final void rjljd6i(RkdvoZ type, boolean z10, H8UuVVi state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        ivfTYNl(new AAnYcst(z10, type, state, this));
    }

    public final JQAVH zDWsfFRp(JQAVH jqavh, LksRT6 lksRT6, LksRT6 lksRT7) {
        H8UuVVi h8UuVViAXYSYCVY;
        H8UuVVi h8UuVViAXYSYCVY2;
        H8UuVVi h8UuVViAXYSYCVY3;
        if (jqavh == null || (h8UuVViAXYSYCVY = jqavh.zDWsfFRp()) == null) {
            h8UuVViAXYSYCVY = H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY();
        }
        H8UuVVi h8UuVViELbhX59K = eLbhX59K(h8UuVViAXYSYCVY, lksRT6.osx7Pl0E(), lksRT6.osx7Pl0E(), lksRT7 != null ? lksRT7.osx7Pl0E() : null);
        if (jqavh == null || (h8UuVViAXYSYCVY2 = jqavh.eLbhX59K()) == null) {
            h8UuVViAXYSYCVY2 = H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY();
        }
        H8UuVVi h8UuVViELbhX59K2 = eLbhX59K(h8UuVViAXYSYCVY2, lksRT6.osx7Pl0E(), lksRT6.ivfTYNl(), lksRT7 != null ? lksRT7.ivfTYNl() : null);
        if (jqavh == null || (h8UuVViAXYSYCVY3 = jqavh.eszJ2B0a()) == null) {
            h8UuVViAXYSYCVY3 = H8UuVVi.RFQ3AA8.aXYSYCVY.aXYSYCVY();
        }
        return new JQAVH(h8UuVViELbhX59K, h8UuVViELbhX59K2, eLbhX59K(h8UuVViAXYSYCVY3, lksRT6.osx7Pl0E(), lksRT6.zDWsfFRp(), lksRT7 != null ? lksRT7.zDWsfFRp() : null), lksRT6, lksRT7);
    }
}
