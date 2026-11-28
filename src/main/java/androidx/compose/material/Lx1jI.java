package androidx.compose.material;

import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final androidx.compose.runtime.HUx1xD eszJ2B0a = androidx.compose.runtime.LksRT6.osx7Pl0E(MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final JQAVH invoke() {
            return Lx1jI.ivfTYNl(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 4095, null);
        }
    }

    public static final long aXYSYCVY(long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(441849991, i10, -1, "androidx.compose.material.contentColorFor (Colors.kt:296)");
        }
        sFMiYa.rJCQt16(-702395103);
        long jEszJ2B0a = eszJ2B0a(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYa, 6), j10);
        if (jEszJ2B0a == 16) {
            jEszJ2B0a = ((androidx.compose.ui.graphics.ANa7XE) sFMiYa.gA0EO(Gyx10a.eszJ2B0a())).sMxPLer();
        }
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return jEszJ2B0a;
    }

    public static final androidx.compose.runtime.HUx1xD eLbhX59K() {
        return eszJ2B0a;
    }

    public static final long eszJ2B0a(JQAVH jqavh, long j10) {
        if (androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, jqavh.zPJpxWz())) {
            return jqavh.dUI84();
        }
        if (androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, jqavh.qLLw0g())) {
            return jqavh.dUI84();
        }
        if (androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, jqavh.q1ORKN())) {
            return jqavh.oZ7qYn();
        }
        if (androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, jqavh.uTIfLNK0())) {
            return jqavh.oZ7qYn();
        }
        if (androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, jqavh.eLbhX59K())) {
            return jqavh.ivfTYNl();
        }
        if (androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, jqavh.uYRSwDm())) {
            return jqavh.rjljd6i();
        }
        return androidx.compose.ui.graphics.ANa7XE.yxejkub(j10, jqavh.zDWsfFRp()) ? jqavh.osx7Pl0E() : androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E();
    }

    public static /* synthetic */ JQAVH ivfTYNl(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, int i10, Object obj) {
        long jZDWsfFRp = (i10 & 1) != 0 ? androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4284612846L) : j10;
        long jZDWsfFRp2 = (i10 & 2) != 0 ? androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4281794739L) : j11;
        long jZDWsfFRp3 = (i10 & 4) != 0 ? androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4278442694L) : j12;
        long jZDWsfFRp4 = (i10 & 8) != 0 ? androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4278290310L) : j13;
        long jDUI84 = (i10 & 16) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84() : j14;
        long jDUI85 = (i10 & 32) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84() : j15;
        long jZDWsfFRp5 = (i10 & 64) != 0 ? androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4289724448L) : j16;
        long jDUI86 = (i10 & 128) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84() : j17;
        long j22 = jZDWsfFRp;
        long jEszJ2B0a = (i10 & 256) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a() : j18;
        long jEszJ2B0a2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a() : j19;
        long jEszJ2B0a3 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.eszJ2B0a() : j20;
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            j21 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84();
        }
        return zDWsfFRp(j22, jZDWsfFRp2, jZDWsfFRp3, jZDWsfFRp4, jDUI84, jDUI85, jZDWsfFRp5, jDUI86, jEszJ2B0a, jEszJ2B0a2, jEszJ2B0a3, j21);
    }

    public static final void osx7Pl0E(JQAVH jqavh, JQAVH jqavh2) {
        jqavh.c1pvtY(jqavh2.zPJpxWz());
        jqavh.eImdmIyv(jqavh2.qLLw0g());
        jqavh.mK94T(jqavh2.q1ORKN());
        jqavh.eTQUrp(jqavh2.uTIfLNK0());
        jqavh.mTWLV(jqavh2.eLbhX59K());
        jqavh.nyeBEo(jqavh2.uYRSwDm());
        jqavh.rJCQt16(jqavh2.zDWsfFRp());
        jqavh.n84TFkA9(jqavh2.dUI84());
        jqavh.bsO5Vo(jqavh2.oZ7qYn());
        jqavh.rtsRj(jqavh2.ivfTYNl());
        jqavh.sMxPLer(jqavh2.rjljd6i());
        jqavh.oyaOvpOs(jqavh2.osx7Pl0E());
        jqavh.jAM6dcNA(jqavh2.yxejkub());
    }

    public static final JQAVH zDWsfFRp(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        return new JQAVH(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, true, null);
    }
}
