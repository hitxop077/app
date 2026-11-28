package net.one97.paytm.postpaymentsdk.util;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class H8UuVVi {
    public final String aXYSYCVY;
    public boolean dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final Function1 ivfTYNl;
    public boolean oZ7qYn;
    public Long osx7Pl0E;
    public final Function0 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, SystemClock.class, "elapsedRealtime", "elapsedRealtime()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    public H8UuVVi(String txnId, String payMode, String riveFileName, Function0 clock, Function1 emit) {
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(payMode, "payMode");
        Intrinsics.checkNotNullParameter(riveFileName, "riveFileName");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(emit, "emit");
        this.eszJ2B0a = txnId;
        this.aXYSYCVY = payMode;
        this.eLbhX59K = riveFileName;
        this.zDWsfFRp = clock;
        this.ivfTYNl = emit;
    }

    public static /* synthetic */ XR9Xco.AAnYcst aXYSYCVY(H8UuVVi h8UuVVi, XR9Xco.MY3jR mY3jR, String str, String str2, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            num = null;
        }
        if ((i10 & 16) != 0) {
            num2 = null;
        }
        return h8UuVVi.eszJ2B0a(mY3jR, str, str2, num, num2);
    }

    public final synchronized void dUI84(String stateName) throws Throwable {
        try {
            try {
                Intrinsics.checkNotNullParameter(stateName, "stateName");
                if (this.dUI84) {
                    return;
                }
                this.ivfTYNl.invoke(aXYSYCVY(this, XR9Xco.MY3jR.STATE_CHANGED, stateName, null, null, Integer.valueOf(oZ7qYn()), 12, null));
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final synchronized void eLbhX59K() {
        if (!this.dUI84) {
            this.oZ7qYn = true;
        }
    }

    public final XR9Xco.AAnYcst eszJ2B0a(XR9Xco.MY3jR mY3jR, String str, String str2, Integer num, Integer num2) {
        return new XR9Xco.AAnYcst(mY3jR, this.eszJ2B0a, str, str2, this.aXYSYCVY, num, num2);
    }

    public final synchronized void ivfTYNl(String txnStatus, boolean z10) throws Throwable {
        try {
            try {
                Intrinsics.checkNotNullParameter(txnStatus, "txnStatus");
                if (this.dUI84) {
                    return;
                }
                int i10 = 1;
                this.dUI84 = true;
                if (this.osx7Pl0E == null) {
                    return;
                }
                int iOZ7qYn = oZ7qYn();
                Function1 function1 = this.ivfTYNl;
                XR9Xco.MY3jR mY3jR = XR9Xco.MY3jR.ENDED_PRIMARY_CARD_VISIBLE;
                String strValueOf = String.valueOf(iOZ7qYn);
                if (!this.oZ7qYn && !z10) {
                    i10 = 0;
                }
                function1.invoke(eszJ2B0a(mY3jR, txnStatus, strValueOf, Integer.valueOf(i10), Integer.valueOf(iOZ7qYn)));
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final int oZ7qYn() {
        Long l10 = this.osx7Pl0E;
        if (l10 == null) {
            return 0;
        }
        return (int) RangesKt.coerceIn(((Number) this.zDWsfFRp.invoke()).longValue() - l10.longValue(), 0L, 2147483647L);
    }

    public final synchronized void osx7Pl0E() throws Throwable {
        try {
            try {
                if (this.osx7Pl0E != null || this.dUI84) {
                    return;
                }
                this.osx7Pl0E = (Long) this.zDWsfFRp.invoke();
                this.ivfTYNl.invoke(aXYSYCVY(this, XR9Xco.MY3jR.STARTED, this.eLbhX59K, null, null, 0, 12, null));
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final synchronized void zDWsfFRp(long j10) throws Throwable {
        try {
            try {
                if (this.dUI84) {
                    return;
                }
                this.ivfTYNl.invoke(aXYSYCVY(this, XR9Xco.MY3jR.STATE_COMPLETED, PostPaymentConstants.RIVE_ANIM_FINAL_STATE, String.valueOf(RangesKt.coerceAtLeast(j10, 0L)), null, Integer.valueOf(oZ7qYn()), 8, null));
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public /* synthetic */ H8UuVVi(String str, String str2, String str3, Function0 function0, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? MY3jR.INSTANCE : function0, function1);
    }
}
