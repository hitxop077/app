package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.RFQ3AA8;
import java.util.concurrent.CancellationException;
import kh5243.N1vNRFSd;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ RFQ3AA8.MY3jR $completer;
        final /* synthetic */ ZTkvew3 $this_asListenableFuture;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8.MY3jR mY3jR, ZTkvew3 zTkvew3) {
            super(1);
            this.$completer = mY3jR;
            this.$this_asListenableFuture = zTkvew3;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            if (th2 == null) {
                this.$completer.eLbhX59K(this.$this_asListenableFuture.oZ7qYn());
            } else if (th2 instanceof CancellationException) {
                this.$completer.zDWsfFRp();
            } else {
                this.$completer.osx7Pl0E(th2);
            }
        }
    }

    public static final N1vNRFSd aXYSYCVY(final ZTkvew3 zTkvew3, final Object obj) {
        Intrinsics.checkNotNullParameter(zTkvew3, "<this>");
        N1vNRFSd n1vNRFSdEszJ2B0a = RFQ3AA8.eszJ2B0a(new RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.privacysandbox.ads.adservices.java.internal.MY3jR
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(RFQ3AA8.MY3jR mY3jR) {
                return AAnYcst.zDWsfFRp(zTkvew3, obj, mY3jR);
            }
        });
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "getFuture { completer ->…        }\n    }\n    tag\n}");
        return n1vNRFSdEszJ2B0a;
    }

    public static /* synthetic */ N1vNRFSd eLbhX59K(ZTkvew3 zTkvew3, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return aXYSYCVY(zTkvew3, obj);
    }

    public static final Object zDWsfFRp(ZTkvew3 this_asListenableFuture, Object obj, RFQ3AA8.MY3jR completer) {
        Intrinsics.checkNotNullParameter(this_asListenableFuture, "$this_asListenableFuture");
        Intrinsics.checkNotNullParameter(completer, "completer");
        this_asListenableFuture.q1ORKN(new MY3jR(completer, this_asListenableFuture));
        return obj;
    }
}
