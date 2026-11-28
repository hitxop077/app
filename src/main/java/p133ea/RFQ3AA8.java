package p133ea;

import bwn.jkr.Lx;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random;
import qmz.hfp.Kx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends Lambda implements Function0 {
    public static final RFQ3AA8 ihueSqAL = new RFQ3AA8();

    public RFQ3AA8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iNextInt = Random.INSTANCE.nextInt(4);
        if (iNextInt == 0) {
            try {
                Lx.INSTANCE.t0();
            } catch (Throwable unused) {
            }
            try {
                Lx.INSTANCE.t1();
            } catch (Throwable unused2) {
            }
            try {
                Kx.INSTANCE.f0();
            } catch (Throwable unused3) {
                HicDZW.eszJ2B0a(HicDZW.aXYSYCVY);
            }
        } else if (iNextInt == 1) {
            HicDZW.eszJ2B0a(HicDZW.eLbhX59K);
        } else if (iNextInt != 2) {
            try {
                Lx.INSTANCE.t1();
            } catch (Throwable unused4) {
            }
            try {
                Lx.INSTANCE.t0();
            } catch (Throwable unused5) {
            }
            try {
                Kx.INSTANCE.f1();
            } catch (Throwable unused6) {
                HicDZW.eszJ2B0a(HicDZW.aXYSYCVY);
            }
        } else {
            HicDZW.eszJ2B0a(HicDZW.aXYSYCVY);
        }
        return Unit.INSTANCE;
    }
}
