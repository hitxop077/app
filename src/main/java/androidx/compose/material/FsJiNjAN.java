package androidx.compose.material;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.WEiZIW;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FsJiNjAN {
    public static final androidx.compose.ui.JQAVH eszJ2B0a = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24));

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ String $contentDescription;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str) {
            super(1);
            this.$contentDescription = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.semantics.XR9Xco) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(xR9Xco, this.$contentDescription);
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(xR9Xco, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.zDWsfFRp());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ String $contentDescription;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ androidx.compose.ui.graphics.painter.LNd998w $painter;
        final /* synthetic */ long $tint;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.graphics.painter.LNd998w lNd998w, String str, androidx.compose.ui.JQAVH jqavh, long j10, int i10, int i11) {
            super(2);
            this.$painter = lNd998w;
            this.$contentDescription = str;
            this.$modifier = jqavh;
            this.$tint = j10;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            FsJiNjAN.eszJ2B0a(this.$painter, this.$contentDescription, this.$modifier, this.$tint, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    public static final void aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w lNd998w, String str, androidx.compose.ui.JQAVH jqavh, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        androidx.compose.ui.JQAVH jqavh2 = (i11 & 4) != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh;
        long jUTIfLNK0 = (i11 & 8) != 0 ? androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(((androidx.compose.ui.graphics.ANa7XE) sFMiYa.gA0EO(Gyx10a.eszJ2B0a())).sMxPLer(), ((Number) sFMiYa.gA0EO(VI3TfJlk.eszJ2B0a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null) : j10;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-800853103, i10, -1, "androidx.compose.material.Icon (Icon.kt:66)");
        }
        eszJ2B0a(androidx.compose.ui.graphics.vector.NUIvmoc.dUI84(lNd998w, sFMiYa, i10 & 14), str, jqavh2, jUTIfLNK0, sFMiYa, androidx.compose.ui.graphics.vector.Gyx10a.xnFvJEz | (i10 & 112) | (i10 & 896) | (i10 & 7168), 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.graphics.painter.LNd998w lNd998w) {
        return jqavh.ivfTYNl((fu36n3.VVpVRy.osx7Pl0E(lNd998w.oZ7qYn(), fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a()) || zDWsfFRp(lNd998w.oZ7qYn())) ? eszJ2B0a : androidx.compose.ui.JQAVH.eszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0196  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0105  */
    /* JADX WARN: Code duplicated, block: B:81:0x010d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0119  */
    /* JADX WARN: Code duplicated, block: B:84:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x012f  */
    /* JADX WARN: Code duplicated, block: B:90:0x013b  */
    /* JADX WARN: Code duplicated, block: B:91:0x013d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0144  */
    /* JADX WARN: Code duplicated, block: B:96:0x014c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0160  */
    public static final void eszJ2B0a(androidx.compose.ui.graphics.painter.LNd998w lNd998w, String str, androidx.compose.ui.JQAVH jqavh, long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        long j11;
        androidx.compose.ui.JQAVH jqavh3;
        long jUTIfLNK0;
        androidx.compose.ui.JQAVH jqavh4;
        boolean z10;
        Object objSgXstV;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp;
        androidx.compose.ui.JQAVH jqavh5;
        long j12;
        boolean z11;
        Object objSgXstV2;
        OTtpwH oTtpwHNyeBEo;
        int i13;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1142959010);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(lNd998w) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                j11 = j10;
                if ((i11 & 8) == 0 || !sFMiYaMK94T.bsO5Vo(j11)) {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                } else {
                    i13 = 2048;
                }
                i12 |= i13;
            } else {
                j11 = j10;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        jqavh4 = jqavh3;
                        jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(((androidx.compose.ui.graphics.ANa7XE) sFMiYaMK94T.gA0EO(Gyx10a.eszJ2B0a())).sMxPLer(), ((Number) sFMiYaMK94T.gA0EO(VI3TfJlk.eszJ2B0a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                    } else {
                        jUTIfLNK0 = j11;
                        jqavh4 = jqavh3;
                    }
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    jUTIfLNK0 = j11;
                    jqavh4 = jqavh2;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1142959010, i12, -1, "androidx.compose.material.Icon (Icon.kt:134)");
                }
                z10 = (((i12 & 7168) ^ 3072) <= 2048 && sFMiYaMK94T.bsO5Vo(jUTIfLNK0)) || (i12 & 3072) == 2048;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    if (androidx.compose.ui.graphics.ANa7XE.yxejkub(jUTIfLNK0, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E())) {
                        objSgXstV = null;
                    } else {
                        objSgXstV = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, jUTIfLNK0, 0, 2, null);
                    }
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.ui.graphics.CpUzy cpUzy = (androidx.compose.ui.graphics.CpUzy) objSgXstV;
                if (str != null) {
                    sFMiYaMK94T.rJCQt16(980462681);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if ((i12 & 112) == 32) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z11 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new AAnYcst(str);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR, false, (Function1) objSgXstV2, 1, null);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(980601995);
                    sFMiYaMK94T.uYRSwDm();
                    jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.draw.U080F.aXYSYCVY(eLbhX59K(WEiZIW.zDWsfFRp(jqavh4), lNd998w), lNd998w, false, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, cpUzy, 22, null).ivfTYNl(jqavhZDWsfFRp), sFMiYaMK94T, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh5 = jqavh4;
                j12 = jUTIfLNK0;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh5 = jqavh2;
                j12 = j11;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new MY3jR(lNd998w, str, jqavh5, j12, i10, i11));
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i10 & 3072) == 0) {
            j11 = j10;
            if ((i11 & 8) == 0) {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        } else {
            j11 = j10;
        }
        if ((i12 & 1171) == 1170) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    jqavh4 = jqavh3;
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(((androidx.compose.ui.graphics.ANa7XE) sFMiYaMK94T.gA0EO(Gyx10a.eszJ2B0a())).sMxPLer(), ((Number) sFMiYaMK94T.gA0EO(VI3TfJlk.eszJ2B0a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jUTIfLNK0 = j11;
                    jqavh4 = jqavh3;
                }
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    jqavh4 = jqavh3;
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(((androidx.compose.ui.graphics.ANa7XE) sFMiYaMK94T.gA0EO(Gyx10a.eszJ2B0a())).sMxPLer(), ((Number) sFMiYaMK94T.gA0EO(VI3TfJlk.eszJ2B0a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jUTIfLNK0 = j11;
                    jqavh4 = jqavh3;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1142959010, i12, -1, "androidx.compose.material.Icon (Icon.kt:134)");
            }
            if (((i12 & 7168) ^ 3072) <= 2048) {
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                if (androidx.compose.ui.graphics.ANa7XE.yxejkub(jUTIfLNK0, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E())) {
                    objSgXstV = null;
                } else {
                    objSgXstV = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, jUTIfLNK0, 0, 2, null);
                }
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                if (androidx.compose.ui.graphics.ANa7XE.yxejkub(jUTIfLNK0, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E())) {
                    objSgXstV = null;
                } else {
                    objSgXstV = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, jUTIfLNK0, 0, 2, null);
                }
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.graphics.CpUzy cpUzy2 = (androidx.compose.ui.graphics.CpUzy) objSgXstV;
            if (str != null) {
                sFMiYaMK94T.rJCQt16(980462681);
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV2 = new AAnYcst(str);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(str);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV2, 1, null);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(980601995);
                sFMiYaMK94T.uYRSwDm();
                jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.draw.U080F.aXYSYCVY(eLbhX59K(WEiZIW.zDWsfFRp(jqavh4), lNd998w), lNd998w, false, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, cpUzy2, 22, null).ivfTYNl(jqavhZDWsfFRp), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh5 = jqavh4;
            j12 = jUTIfLNK0;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    jqavh4 = jqavh3;
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(((androidx.compose.ui.graphics.ANa7XE) sFMiYaMK94T.gA0EO(Gyx10a.eszJ2B0a())).sMxPLer(), ((Number) sFMiYaMK94T.gA0EO(VI3TfJlk.eszJ2B0a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jUTIfLNK0 = j11;
                    jqavh4 = jqavh3;
                }
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    jqavh4 = jqavh3;
                    jUTIfLNK0 = androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(((androidx.compose.ui.graphics.ANa7XE) sFMiYaMK94T.gA0EO(Gyx10a.eszJ2B0a())).sMxPLer(), ((Number) sFMiYaMK94T.gA0EO(VI3TfJlk.eszJ2B0a())).floatValue(), 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    jUTIfLNK0 = j11;
                    jqavh4 = jqavh3;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1142959010, i12, -1, "androidx.compose.material.Icon (Icon.kt:134)");
            }
            if (((i12 & 7168) ^ 3072) <= 2048) {
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                if (androidx.compose.ui.graphics.ANa7XE.yxejkub(jUTIfLNK0, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E())) {
                    objSgXstV = null;
                } else {
                    objSgXstV = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, jUTIfLNK0, 0, 2, null);
                }
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                if (androidx.compose.ui.graphics.ANa7XE.yxejkub(jUTIfLNK0, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E())) {
                    objSgXstV = null;
                } else {
                    objSgXstV = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, jUTIfLNK0, 0, 2, null);
                }
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.ui.graphics.CpUzy cpUzy3 = (androidx.compose.ui.graphics.CpUzy) objSgXstV;
            if (str != null) {
                sFMiYaMK94T.rJCQt16(980462681);
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z11) {
                    objSgXstV2 = new AAnYcst(str);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new AAnYcst(str);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR3, false, (Function1) objSgXstV2, 1, null);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(980601995);
                sFMiYaMK94T.uYRSwDm();
                jqavhZDWsfFRp = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.draw.U080F.aXYSYCVY(eLbhX59K(WEiZIW.zDWsfFRp(jqavh4), lNd998w), lNd998w, false, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, cpUzy3, 22, null).ivfTYNl(jqavhZDWsfFRp), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh5 = jqavh4;
            j12 = jUTIfLNK0;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(lNd998w, str, jqavh5, j12, i10, i11));
        }
    }

    public static final boolean zDWsfFRp(long j10) {
        return Float.isInfinite(fu36n3.VVpVRy.rjljd6i(j10)) && Float.isInfinite(fu36n3.VVpVRy.dUI84(j10));
    }
}
