package R5;

import C5.H8UuVVi;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.paytm.integrity.standard.StandardIntegrity;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends StandardIntegrity implements S5.AAnYcst {
    public static final MY3jR uYRSwDm = new MY3jR();
    public static volatile HicDZW yxejkub;
    public final Context aXYSYCVY;
    public Exception dUI84;
    public final Q5.AAnYcst eLbhX59K;
    public Function0 oZ7qYn;
    public int osx7Pl0E;
    public long q1ORKN;
    public Function0 rjljd6i;
    public S5.MY3jR uTIfLNK0;
    public com.google.android.play.core.integrity.RFQ3AA8.LNd998w zPJpxWz;
    public final String zDWsfFRp = "StandardIntegrity";
    public final Set ivfTYNl = SetsKt.setOf(-19);
    public final Lazy qLLw0g = LazyKt.lazy(new Function0() { // from class: R5.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HicDZW.zPJpxWz(this.njNibPNp);
        }
    });

    public HicDZW(Context context, Q5.AAnYcst aAnYcst) {
        this.aXYSYCVY = context;
        this.eLbhX59K = aAnYcst;
    }

    public static final void oyaOvpOs(Ref.BooleanRef booleanRef, HicDZW hicDZW, long j10, Function1 function1) {
        if (booleanRef.element) {
            return;
        }
        booleanRef.element = true;
        String str = hicDZW.zDWsfFRp;
        ((Q5.LNd998w) hicDZW.qLLw0g.getValue()).zDWsfFRp("Integrity Token Provider not initialized", hicDZW.osx7Pl0E);
        function1.invoke(new Pair("-1", hicDZW.dUI84));
    }

    public static final Unit q1ORKN(HicDZW hicDZW, String str, Function1 function1, Set set) {
        hicDZW.rJCQt16(str, function1, set);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(HicDZW hicDZW, E5.N1vNRFSd result) {
        Intrinsics.checkNotNullParameter(result, "result");
        com.google.android.play.core.integrity.RFQ3AA8.LNd998w lNd998w = result.eszJ2B0a;
        hicDZW.osx7Pl0E = lNd998w == null ? 3 : 2;
        hicDZW.dUI84 = result.aXYSYCVY;
        hicDZW.zPJpxWz = lNd998w;
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(HicDZW hicDZW, Function1 function1, Pair tokenResult) {
        Intrinsics.checkNotNullParameter(tokenResult, "tokenResult");
        Q5.AAnYcst aAnYcst = Q5.AAnYcst.eszJ2B0a;
        Exception exc = (Exception) tokenResult.getSecond();
        int iOZ7qYn = aAnYcst.oZ7qYn(exc != null ? exc.getMessage() : null);
        if (Intrinsics.areEqual(tokenResult.getFirst(), "-1")) {
            hicDZW.ivfTYNl.contains(Integer.valueOf(iOZ7qYn));
        }
        function1.invoke(tokenResult);
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(HicDZW hicDZW, boolean z10, String str, Function1 function1, int i10, Set set, long j10, Pair tokenResult) {
        Intrinsics.checkNotNullParameter(tokenResult, "tokenResult");
        Q5.AAnYcst aAnYcst = Q5.AAnYcst.eszJ2B0a;
        Exception exc = (Exception) tokenResult.getSecond();
        int iOZ7qYn = aAnYcst.oZ7qYn(exc != null ? exc.getMessage() : null);
        if (Intrinsics.areEqual(tokenResult.getFirst(), "-1") && hicDZW.ivfTYNl.contains(Integer.valueOf(iOZ7qYn)) && !z10) {
            ((Q5.LNd998w) hicDZW.qLLw0g.getValue()).zDWsfFRp("Error " + iOZ7qYn + ": Token generation failed, triggering re-warmup", hicDZW.osx7Pl0E);
            hicDZW.zPJpxWz = null;
            hicDZW.osx7Pl0E = 0;
            hicDZW.jAM6dcNA(str, function1, true, i10, set, j10);
        } else {
            function1.invoke(tokenResult);
        }
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(Ref.BooleanRef booleanRef, Handler handler, Runnable runnable, HicDZW hicDZW, String str, Function1 function1, Set set) {
        if (!booleanRef.element) {
            booleanRef.element = true;
            handler.removeCallbacks(runnable);
            hicDZW.rJCQt16(str, function1, set);
        }
        return Unit.INSTANCE;
    }

    public static final Q5.LNd998w zPJpxWz(HicDZW hicDZW) {
        return new Q5.LNd998w(hicDZW.uTIfLNK0);
    }

    @Override // com.paytm.integrity.standard.StandardIntegrity
    public final void aXYSYCVY(P5.MY3jR warmUpSource) {
        Intrinsics.checkNotNullParameter(warmUpSource, "warmUpSource");
        if (this.osx7Pl0E != 2) {
            Q5.AAnYcst aAnYcst = Q5.AAnYcst.eszJ2B0a;
            Context context = this.aXYSYCVY;
            P5.AAnYcst aAnYcstOsx7Pl0E = aAnYcst.osx7Pl0E(context, warmUpSource, aAnYcst.dUI84(context));
            if (aAnYcstOsx7Pl0E != P5.AAnYcst.UNSET) {
                aAnYcstOsx7Pl0E.name();
                if (this.osx7Pl0E != 1) {
                    this.osx7Pl0E = 1;
                    new Gyx10a().eLbhX59K(this.aXYSYCVY, (Q5.LNd998w) this.qLLw0g.getValue(), this.q1ORKN, aAnYcstOsx7Pl0E, this, new Function1() { // from class: R5.AAnYcst
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HicDZW.qLLw0g(this.njNibPNp, (E5.N1vNRFSd) obj);
                        }
                    });
                    if (aAnYcstOsx7Pl0E == P5.AAnYcst.REBOOT_LAUNCH || aAnYcstOsx7Pl0E == P5.AAnYcst.APP_LAUNCH) {
                        T4.AAnYcst.osx7Pl0E(T4.AAnYcst.eszJ2B0a, this.aXYSYCVY, this.uTIfLNK0, null, 4, null);
                    }
                }
            }
        }
    }

    @Override // com.paytm.integrity.standard.StandardIntegrity
    public final boolean dUI84(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Throwable cause = exception.getCause();
        return (cause instanceof com.google.android.play.core.integrity.AAnYcst) && ((com.google.android.play.core.integrity.AAnYcst) cause).isRemediable();
    }

    @Override // com.paytm.integrity.standard.StandardIntegrity
    public final void eLbhX59K(String requestHash, Set vedictOptOut, Function1 result, long j10) {
        Intrinsics.checkNotNullParameter(requestHash, "requestHash");
        Intrinsics.checkNotNullParameter(vedictOptOut, "vedictOptOut");
        Intrinsics.checkNotNullParameter(result, "result");
        jAM6dcNA(requestHash, result, false, 0, vedictOptOut, j10);
    }

    @Override // com.paytm.integrity.standard.StandardIntegrity
    public final void eszJ2B0a(Function0 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.osx7Pl0E == 1) {
            this.oZ7qYn = result;
        } else {
            result.invoke();
        }
    }

    public final void jAM6dcNA(final String str, final Function1 function1, final boolean z10, final int i10, final Set set, final long j10) {
        com.google.android.play.core.integrity.RFQ3AA8.LNd998w lNd998w = this.zPJpxWz;
        if (lNd998w != null) {
            new VVpVRy(this.osx7Pl0E).eLbhX59K(str, lNd998w, (Q5.LNd998w) this.qLLw0g.getValue(), new Function1() { // from class: R5.LNd998w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HicDZW.uYRSwDm(this.njNibPNp, z10, str, function1, i10, set, j10, (Pair) obj);
                }
            }, set);
            return;
        }
        if (this.osx7Pl0E != 1) {
            aXYSYCVY(P5.MY3jR.FORCE);
            rtsRj(new Function0() { // from class: R5.W7Cnq5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HicDZW.q1ORKN(this.njNibPNp, str, function1, set);
                }
            });
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: R5.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                HicDZW.oyaOvpOs(booleanRef, this, j10, function1);
            }
        };
        handler.postDelayed(runnable, j10);
        rtsRj(new Function0() { // from class: R5.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HicDZW.yxejkub(booleanRef, handler, runnable, this, str, function1, set);
            }
        });
    }

    public final void mTWLV() {
        Function0 function0 = this.oZ7qYn;
        if (function0 != null) {
            function0.invoke();
        }
        this.oZ7qYn = null;
        Function0 function1 = this.rjljd6i;
        if (function1 != null) {
            function1.invoke();
        }
        this.rjljd6i = null;
    }

    @Override // com.paytm.integrity.standard.StandardIntegrity
    public final boolean oZ7qYn() {
        boolean zCn2fu = p497q7.LNd998w.cn2fu(this.aXYSYCVY);
        this.eLbhX59K.qLLw0g(this.aXYSYCVY, zCn2fu);
        return zCn2fu;
    }

    @Override // com.paytm.integrity.standard.StandardIntegrity
    public final void osx7Pl0E(long j10, S5.MY3jR mY3jR) {
        this.q1ORKN = j10;
        this.uTIfLNK0 = mY3jR;
        this.eLbhX59K.aXYSYCVY(this.aXYSYCVY);
        C5.MY3jR mY3jR2 = C5.MY3jR.eszJ2B0a;
        Context context = this.aXYSYCVY;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C5.MY3jR.dUI84.getAndSet(true)) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new H8UuVVi(context, null), 3, null);
    }

    public final void rJCQt16(String str, final Function1 function1, Set set) {
        com.google.android.play.core.integrity.RFQ3AA8.LNd998w lNd998w = this.zPJpxWz;
        if (lNd998w != null) {
            new VVpVRy(this.osx7Pl0E).eLbhX59K(str, lNd998w, (Q5.LNd998w) this.qLLw0g.getValue(), new Function1() { // from class: R5.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HicDZW.uTIfLNK0(this.njNibPNp, function1, (Pair) obj);
                }
            }, set);
        } else {
            ((Q5.LNd998w) this.qLLw0g.getValue()).zDWsfFRp("Integrity Token Provider not initialized", this.osx7Pl0E);
            function1.invoke(new Pair("-1", this.dUI84));
        }
    }

    @Override // com.paytm.integrity.standard.StandardIntegrity
    public final Task rjljd6i(Activity activity, int i10, com.google.android.play.core.integrity.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Task taskAXYSYCVY = IntegrityManagerFactory.eszJ2B0a(this.aXYSYCVY).aXYSYCVY(com.google.android.play.core.integrity.RFQ3AA8.AAnYcst.aXYSYCVY().aXYSYCVY(activity).zDWsfFRp(i10).eLbhX59K(new com.google.android.play.core.integrity.RFQ3AA8.AAnYcst.AbstractC0861AAnYcst.MY3jR(aAnYcst)).eszJ2B0a());
        Intrinsics.checkNotNullExpressionValue(taskAXYSYCVY, "showDialog(...)");
        return taskAXYSYCVY;
    }

    public final void rtsRj(Function0 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.osx7Pl0E == 1) {
            this.rjljd6i = result;
        } else {
            result.invoke();
        }
    }
}
