package androidx.compose.material;

import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ long $color;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ float $startIndent;
        final /* synthetic */ float $thickness;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.JQAVH jqavh, long j10, float f10, float f11, int i10, int i11) {
            super(2);
            this.$modifier = jqavh;
            this.$color = j10;
            this.$thickness = f10;
            this.$startIndent = f11;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            LksRT6.eszJ2B0a(this.$modifier, this.$color, this.$thickness, this.$startIndent, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7 A[PHI: r2 r4 r7 r9
  0x00a7: PHI (r2v5 androidx.compose.ui.JQAVH) = (r2v2 androidx.compose.ui.JQAVH), (r2v7 androidx.compose.ui.JQAVH) binds: [B:70:0x00da, B:60:0x00a6] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r4v28 int) = (r4v12 int), (r4v29 int) binds: [B:70:0x00da, B:60:0x00a6] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r7v6 long) = (r7v2 long), (r7v1 long) binds: [B:70:0x00da, B:60:0x00a6] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r9v6 float) = (r9v3 float), (r9v2 float) binds: [B:70:0x00da, B:60:0x00a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x0116  */
    /* JADX WARN: Code duplicated, block: B:82:0x0135  */
    /* JADX WARN: Code duplicated, block: B:85:0x0165  */
    /* JADX WARN: Code duplicated, block: B:89:0x0172  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, long j10, float f10, float f11, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        long jUTIfLNK0;
        float fQLLw0g;
        int i13;
        float f12;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        float fQLLw0g2;
        androidx.compose.ui.JQAVH jqavhUYRSwDm;
        float fQLLw0g3;
        float f13;
        float f14;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1249392198);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            jUTIfLNK0 = j10;
            i12 |= ((i11 & 2) == 0 && sFMiYaMK94T.bsO5Vo(jUTIfLNK0)) ? 32 : 16;
        } else {
            jUTIfLNK0 = j10;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & 384) == 0) {
                fQLLw0g = f10;
                i12 |= sFMiYaMK94T.oyaOvpOs(fQLLw0g) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    f12 = f11;
                    if (sFMiYaMK94T.oyaOvpOs(f12)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i15 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if ((i11 & 2) != 0) {
                            jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                            i12 &= -113;
                        }
                        if (i16 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                        }
                        if (i13 != 0) {
                            fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                        }
                        if (fQLLw0g2 == 0.0f) {
                            jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 0.0f, 0.0f, 14, null);
                        }
                        if (fxz8mb.GU39Hcg.uTIfLNK0(fQLLw0g, fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a())) {
                            sFMiYaMK94T.rJCQt16(-129374855);
                            fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(1.0f / ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity());
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-129316234);
                            sFMiYaMK94T.uYRSwDm();
                            fQLLw0g3 = fQLLw0g;
                        }
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3.ivfTYNl(jqavhUYRSwDm), 0.0f, 1, null), fQLLw0g3), jUTIfLNK0, null, 2, null), sFMiYaMK94T, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        f13 = fQLLw0g2;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        jqavh3 = jqavh2;
                    }
                    fQLLw0g2 = f12;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                    }
                    if (fQLLw0g2 == 0.0f) {
                        jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 0.0f, 0.0f, 14, null);
                    }
                    if (fxz8mb.GU39Hcg.uTIfLNK0(fQLLw0g, fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a())) {
                        sFMiYaMK94T.rJCQt16(-129374855);
                        fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(1.0f / ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity());
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-129316234);
                        sFMiYaMK94T.uYRSwDm();
                        fQLLw0g3 = fQLLw0g;
                    }
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3.ivfTYNl(jqavhUYRSwDm), 0.0f, 1, null), fQLLw0g3), jUTIfLNK0, null, 2, null), sFMiYaMK94T, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    f13 = fQLLw0g2;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh3 = jqavh2;
                    f13 = f12;
                }
                f14 = fQLLw0g;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new MY3jR(jqavh3, jUTIfLNK0, f14, f13, i10, i11));
                }
            }
            i12 |= 3072;
            f12 = f11;
            if ((i12 & 1171) == 1170) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g2 = f12;
                    }
                } else {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g2 = f12;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                }
                if (fQLLw0g2 == 0.0f) {
                    jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (fxz8mb.GU39Hcg.uTIfLNK0(fQLLw0g, fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a())) {
                    sFMiYaMK94T.rJCQt16(-129374855);
                    fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(1.0f / ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity());
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-129316234);
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g3 = fQLLw0g;
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3.ivfTYNl(jqavhUYRSwDm), 0.0f, 1, null), fQLLw0g3), jUTIfLNK0, null, 2, null), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f13 = fQLLw0g2;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g2 = f12;
                    }
                } else {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g2 = f12;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                }
                if (fQLLw0g2 == 0.0f) {
                    jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (fxz8mb.GU39Hcg.uTIfLNK0(fQLLw0g, fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a())) {
                    sFMiYaMK94T.rJCQt16(-129374855);
                    fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(1.0f / ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity());
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-129316234);
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g3 = fQLLw0g;
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3.ivfTYNl(jqavhUYRSwDm), 0.0f, 1, null), fQLLw0g3), jUTIfLNK0, null, 2, null), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f13 = fQLLw0g2;
            }
            f14 = fQLLw0g;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new MY3jR(jqavh3, jUTIfLNK0, f14, f13, i10, i11));
            }
        }
        i12 |= 384;
        fQLLw0g = f10;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                f12 = f11;
                if (sFMiYaMK94T.oyaOvpOs(f12)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) == 1170) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g2 = f12;
                    }
                } else {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g2 = f12;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                }
                if (fQLLw0g2 == 0.0f) {
                    jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (fxz8mb.GU39Hcg.uTIfLNK0(fQLLw0g, fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a())) {
                    sFMiYaMK94T.rJCQt16(-129374855);
                    fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(1.0f / ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity());
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-129316234);
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g3 = fQLLw0g;
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3.ivfTYNl(jqavhUYRSwDm), 0.0f, 1, null), fQLLw0g3), jUTIfLNK0, null, 2, null), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f13 = fQLLw0g2;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g2 = f12;
                    }
                } else {
                    if (i15 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 2) != 0) {
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                        i12 &= -113;
                    }
                    if (i16 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                    }
                    if (i13 != 0) {
                        fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                    } else {
                        fQLLw0g2 = f12;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:48)");
                }
                if (fQLLw0g2 == 0.0f) {
                    jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 0.0f, 0.0f, 14, null);
                }
                if (fxz8mb.GU39Hcg.uTIfLNK0(fQLLw0g, fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a())) {
                    sFMiYaMK94T.rJCQt16(-129374855);
                    fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(1.0f / ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity());
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-129316234);
                    sFMiYaMK94T.uYRSwDm();
                    fQLLw0g3 = fQLLw0g;
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3.ivfTYNl(jqavhUYRSwDm), 0.0f, 1, null), fQLLw0g3), jUTIfLNK0, null, 2, null), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f13 = fQLLw0g2;
            }
            f14 = fQLLw0g;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new MY3jR(jqavh3, jUTIfLNK0, f14, f13, i10, i11));
            }
        }
        i12 |= 3072;
        f12 = f11;
        if ((i12 & 1171) == 1170) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 2) != 0) {
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                }
                if (i13 != 0) {
                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g2 = f12;
                }
            } else {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 2) != 0) {
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                }
                if (i13 != 0) {
                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g2 = f12;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:48)");
            }
            if (fQLLw0g2 == 0.0f) {
                jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 0.0f, 0.0f, 14, null);
            }
            if (fxz8mb.GU39Hcg.uTIfLNK0(fQLLw0g, fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a())) {
                sFMiYaMK94T.rJCQt16(-129374855);
                fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(1.0f / ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity());
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-129316234);
                sFMiYaMK94T.uYRSwDm();
                fQLLw0g3 = fQLLw0g;
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3.ivfTYNl(jqavhUYRSwDm), 0.0f, 1, null), fQLLw0g3), jUTIfLNK0, null, 2, null), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f13 = fQLLw0g2;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 2) != 0) {
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                }
                if (i13 != 0) {
                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g2 = f12;
                }
            } else {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 2) != 0) {
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AL02fFI.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).rjljd6i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
                    i12 &= -113;
                }
                if (i16 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
                }
                if (i13 != 0) {
                    fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(0);
                } else {
                    fQLLw0g2 = f12;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1249392198, i12, -1, "androidx.compose.material.Divider (Divider.kt:48)");
            }
            if (fQLLw0g2 == 0.0f) {
                jqavhUYRSwDm = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fQLLw0g2, 0.0f, 0.0f, 0.0f, 14, null);
            }
            if (fxz8mb.GU39Hcg.uTIfLNK0(fQLLw0g, fxz8mb.GU39Hcg.vo5p9AUA.eszJ2B0a())) {
                sFMiYaMK94T.rJCQt16(-129374855);
                fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(1.0f / ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).getDensity());
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-129316234);
                sFMiYaMK94T.uYRSwDm();
                fQLLw0g3 = fQLLw0g;
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3.ivfTYNl(jqavhUYRSwDm), 0.0f, 1, null), fQLLw0g3), jUTIfLNK0, null, 2, null), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f13 = fQLLw0g2;
        }
        f14 = fQLLw0g;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(jqavh3, jUTIfLNK0, f14, f13, i10, i11));
        }
    }
}
