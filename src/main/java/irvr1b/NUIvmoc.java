package irvr1b;

import androidx.lifecycle.EY5bX;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NUIvmoc extends EY5bX {
    public final cep38wc.MY3jR aXYSYCVY;
    public ZKBAd eLbhX59K;
    public final Object eszJ2B0a;

    public NUIvmoc(Object obj, cep38wc.MY3jR mapFunction) {
        Intrinsics.checkNotNullParameter(mapFunction, "mapFunction");
        this.eszJ2B0a = obj;
        this.aXYSYCVY = mapFunction;
    }

    public static final void dUI84(final NUIvmoc nUIvmoc, ZKBAd zKBAd) {
        final Function1 function1 = new Function1() { // from class: irvr1b.VI3TfJlk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NUIvmoc.oZ7qYn(this.njNibPNp, obj);
            }
        };
        super.addSource(zKBAd, new RNKsLmd() { // from class: irvr1b.Gyx10a
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                NUIvmoc.rjljd6i(function1, obj);
            }
        });
    }

    public static final Unit oZ7qYn(NUIvmoc nUIvmoc, Object obj) {
        nUIvmoc.setValue(nUIvmoc.aXYSYCVY.apply(obj));
        return Unit.INSTANCE;
    }

    public static final void rjljd6i(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    @Override // androidx.lifecycle.EY5bX
    public void addSource(ZKBAd source, RNKsLmd onChanged) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        throw new UnsupportedOperationException();
    }

    @Override // androidx.lifecycle.ZKBAd
    public Object getValue() {
        ZKBAd zKBAd = this.eLbhX59K;
        return zKBAd == null ? this.eszJ2B0a : this.aXYSYCVY.apply(zKBAd.getValue());
    }

    public final void osx7Pl0E(final ZKBAd liveDataSource) {
        Intrinsics.checkNotNullParameter(liveDataSource, "liveDataSource");
        ZKBAd zKBAd = this.eLbhX59K;
        if (zKBAd != null) {
            Intrinsics.checkNotNull(zKBAd);
            super.removeSource(zKBAd);
        }
        this.eLbhX59K = liveDataSource;
        LksRT6.ivfTYNl(new Runnable() { // from class: irvr1b.U080F
            @Override // java.lang.Runnable
            public final void run() {
                NUIvmoc.dUI84(this.njNibPNp, liveDataSource);
            }
        });
    }
}
