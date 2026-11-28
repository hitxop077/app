package com.paytm.android.chat.ui.components.chat;

import android.content.Context;
import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.Qq2TyU2J;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.ChatHeadView;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Bv3FS {
    public static final androidx.compose.runtime.snapshots.H8UuVVi eszJ2B0a = SvaBAkIt.oZ7qYn();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ ZTkvew3 fdmP9GD;
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ float xINpNt2d;
        public final /* synthetic */ androidx.compose.ui.JQAVH zYD7SXW6;

        public AAnYcst(boolean z10, String str, int i10, androidx.compose.ui.JQAVH jqavh, float f10, ZTkvew3 zTkvew3, String str2) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
            this.gmzPK = i10;
            this.zYD7SXW6 = jqavh;
            this.xINpNt2d = f10;
            this.fdmP9GD = zTkvew3;
            this.vskcqLTQ = str2;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-871516990, i10, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar.<anonymous>.<anonymous> (ChatProfileAvatar.kt:81)");
            }
            if (this.njNibPNp) {
                sFMiYa.rJCQt16(-285273530);
                Bv3FS.dUI84(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-284861943);
                O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(this.gmzPK, sFMiYa, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYa, 0), Wg91SLQ.jAM6dcNA(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(this.zYD7SXW6, r11p5ikb.GU39Hcg.oZ7qYn()), this.xINpNt2d), null, null, 0.0f, null, sFMiYa, 0, 120);
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ ZTkvew3 fdmP9GD;
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ float xINpNt2d;
        public final /* synthetic */ androidx.compose.ui.JQAVH zYD7SXW6;

        public MY3jR(boolean z10, String str, int i10, androidx.compose.ui.JQAVH jqavh, float f10, ZTkvew3 zTkvew3, String str2) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
            this.gmzPK = i10;
            this.zYD7SXW6 = jqavh;
            this.xINpNt2d = f10;
            this.fdmP9GD = zTkvew3;
            this.vskcqLTQ = str2;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI Bitmap, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Bitmap, "$this$Bitmap");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(165493411, i10, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar.<anonymous>.<anonymous> (ChatProfileAvatar.kt:62)");
            }
            if (this.njNibPNp) {
                sFMiYa.rJCQt16(-408177467);
                Bv3FS.dUI84(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-407765880);
                O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(this.gmzPK, sFMiYa, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYa, 0), Wg91SLQ.jAM6dcNA(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(this.zYD7SXW6, r11p5ikb.GU39Hcg.oZ7qYn()), this.xINpNt2d), null, null, 0.0f, null, sFMiYa, 0, 120);
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void dUI84(final String str, final int i10, final androidx.compose.ui.JQAVH jqavh, final float f10, final ZTkvew3 zTkvew3, final String str2, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(979543888);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(zTkvew3) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str2) ? 131072 : 65536;
        }
        if ((74899 & i12) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(979543888, i12, -1, "com.paytm.android.chat.ui.components.chat.ChatHeadWithInitials (ChatProfileAvatar.kt:126)");
            }
            if (!AppUtilKt.oFBLnx7(str2)) {
                sFMiYaMK94T.rJCQt16(1584392064);
                Qq2TyU2J.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_avatar_icon, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(jqavh, f10), r11p5ikb.GU39Hcg.oZ7qYn()), "chat-profile-default-avatar"), ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, 3072, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (com.paytm.android.chat.utils.HicDZW.aXYSYCVY(str) && AppUtilKt.fIz14cTt(str)) {
                sFMiYaMK94T.rJCQt16(1585210836);
                O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i10, sFMiYaMK94T, (i12 >> 3) & 14), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(jqavh, f10), r11p5ikb.GU39Hcg.oZ7qYn()), "chat-profile-default-placeholder"), null, null, 0.0f, null, sFMiYaMK94T, 0, 120);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1584839456);
                sFMiYaMK94T.sVizei(743860818, str);
                Pair pairRJCQt16 = rJCQt16(str2);
                com.paytm.android.chat.ui.components.chat.AAnYcst.aXYSYCVY(str, Wg91SLQ.jAM6dcNA(jqavh, f10), zTkvew3, ((ANa7XE) pairRJCQt16.getSecond()).sMxPLer(), ((ANa7XE) pairRJCQt16.getFirst()).sMxPLer(), sFMiYaMK94T, (i12 & 14) | ((i12 >> 6) & 896), 0);
                sFMiYaMK94T.gOqrBax();
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.GU39Hcg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Bv3FS.oZ7qYn(str, i10, jqavh, f10, zTkvew3, str2, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(String str, int i10, androidx.compose.ui.JQAVH jqavh, float f10, ZTkvew3 zTkvew3, String str2, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        dUI84(str, i10, jqavh, f10, zTkvew3, str2, sFMiYa, FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(String str, ChatHeadView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.setUI(str, null);
        return Unit.INSTANCE;
    }

    public static final ChatHeadView qLLw0g(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ChatHeadView chatHeadView = new ChatHeadView(context);
        chatHeadView.setUI(str, null);
        return chatHeadView;
    }

    public static final Pair rJCQt16(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        androidx.compose.runtime.snapshots.H8UuVVi h8UuVVi = eszJ2B0a;
        Pair pair = (Pair) h8UuVVi.get(key);
        if (pair != null) {
            return pair;
        }
        Pair pairZDWsfFRp = Yc.W7Cnq5.zDWsfFRp(key);
        Pair pair2 = new Pair(ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(((Number) pairZDWsfFRp.getFirst()).intValue())), ANa7XE.rjljd6i(IvVqPzQ.aXYSYCVY(((Number) pairZDWsfFRp.getSecond()).intValue())));
        h8UuVVi.put(key, pair2);
        return pair2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x0134  */
    /* JADX WARN: Code duplicated, block: B:106:0x013e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:116:0x022b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0239  */
    /* JADX WARN: Code duplicated, block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0105  */
    /* JADX WARN: Code duplicated, block: B:94:0x010d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    /* JADX WARN: Code duplicated, block: B:99:0x0124  */
    public static final void rjljd6i(final androidx.compose.ui.JQAVH modifier, final String name, final String initials, final String str, float f10, ZTkvew3 zTkvew3, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final float f11;
        final ZTkvew3 zTkvew3Fk0tr;
        int i13;
        boolean z11;
        int i14;
        float fQLLw0g;
        int i15;
        boolean z12;
        int i16;
        boolean z13;
        ZTkvew3 zTkvew4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final boolean z14;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(initials, "initials");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1475313683);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(name) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(initials) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i17 = i11 & 16;
        if (i17 == 0) {
            if ((i10 & 24576) == 0) {
                f11 = f10;
                i12 |= sFMiYaMK94T.oyaOvpOs(f11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((196608 & i10) == 0) {
                if ((i11 & 32) == 0) {
                    zTkvew3Fk0tr = zTkvew3;
                    int i18 = sFMiYaMK94T.mTWLV(zTkvew3Fk0tr) ? 131072 : 65536;
                    i12 |= i18;
                } else {
                    zTkvew3Fk0tr = zTkvew3;
                }
                i12 |= i18;
            } else {
                zTkvew3Fk0tr = zTkvew3;
            }
            i13 = i11 & 64;
            if (i13 != 0) {
                if ((1572864 & i10) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i12 |= i14;
                }
                if ((599187 & i12) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.fIz14cTt();
                    if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                        if (i17 != 0) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                        } else {
                            fQLLw0g = f11;
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                            zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                        }
                        if (i13 != 0) {
                            i15 = i12;
                            f11 = fQLLw0g;
                            z12 = false;
                        } else {
                            i15 = i12;
                            f11 = fQLLw0g;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1475313683, i15, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar (ChatProfileAvatar.kt:48)");
                        }
                        i16 = com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def;
                        if (str != null || StringsKt.isBlank(str)) {
                            z13 = z12;
                            float f12 = f11;
                            zTkvew4 = zTkvew3Fk0tr;
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.rJCQt16(-666574696);
                            int i19 = i15 >> 3;
                            dUI84(initials, i16, modifier, f12, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i19 & 7168) | (i19 & 57344) | ((i15 << 12) & 458752));
                            f11 = f12;
                            sFMiYa2.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-669136040);
                            sFMiYaMK94T.sVizei(-437226726, str);
                            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(modifier, r11p5ikb.GU39Hcg.oZ7qYn()), f11), "chat-profile-avatar");
                            androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0);
                            sFMiYaMK94T.rJCQt16(1849434622);
                            Object objSgXstV = sFMiYaMK94T.sgXstV();
                            boolean z15 = z12;
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.XbU7b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return Bv3FS.uYRSwDm((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            z13 = z15;
                            zTkvew4 = zTkvew3Fk0tr;
                            hicDZW.oZ7qYn(str, null, (Function1) objSgXstV, strAXYSYCVY, jqavhEszJ2B0a, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(165493411, true, new MY3jR(z15, initials, i16, modifier, f11, zTkvew3Fk0tr, name), sFMiYaMK94T, 54), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-871516990, true, new AAnYcst(z15, initials, i16, modifier, f11, zTkvew3Fk0tr, name), sFMiYaMK94T, 54), null, lx1jIEszJ2B0a, 0.0f, null, null, sFMiYaMK94T, ((i15 >> 9) & 14) | 102433152, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3714);
                            sFMiYa2 = sFMiYaMK94T;
                            sFMiYa2.gOqrBax();
                            sFMiYa2.uYRSwDm();
                            f11 = f11;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        sFMiYaMK94T = sFMiYa2;
                        zTkvew3Fk0tr = zTkvew4;
                        z14 = z13;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                        }
                        i15 = i12;
                    }
                    z12 = z11;
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1475313683, i15, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar (ChatProfileAvatar.kt:48)");
                    }
                    i16 = com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def;
                    if (str != null) {
                        z13 = z12;
                        float f13 = f11;
                        zTkvew4 = zTkvew3Fk0tr;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.rJCQt16(-666574696);
                        int i110 = i15 >> 3;
                        dUI84(initials, i16, modifier, f13, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i110 & 7168) | (i110 & 57344) | ((i15 << 12) & 458752));
                        f11 = f13;
                        sFMiYa2.uYRSwDm();
                    } else {
                        z13 = z12;
                        float f14 = f11;
                        zTkvew4 = zTkvew3Fk0tr;
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.rJCQt16(-666574696);
                        int i111 = i15 >> 3;
                        dUI84(initials, i16, modifier, f14, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i111 & 7168) | (i111 & 57344) | ((i15 << 12) & 458752));
                        f11 = f14;
                        sFMiYa2.uYRSwDm();
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    sFMiYaMK94T = sFMiYa2;
                    zTkvew3Fk0tr = zTkvew4;
                    z14 = z13;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    z14 = z11;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.W7Cnq5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Bv3FS.yxejkub(modifier, name, initials, str, f11, zTkvew3Fk0tr, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 1572864;
            z11 = z10;
            if ((599187 & i12) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = false;
                    } else {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = z11;
                    }
                } else {
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = false;
                    } else {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = z11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1475313683, i15, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar (ChatProfileAvatar.kt:48)");
                }
                i16 = com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def;
                if (str != null) {
                    z13 = z12;
                    float f15 = f11;
                    zTkvew4 = zTkvew3Fk0tr;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-666574696);
                    int i112 = i15 >> 3;
                    dUI84(initials, i16, modifier, f15, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i112 & 7168) | (i112 & 57344) | ((i15 << 12) & 458752));
                    f11 = f15;
                    sFMiYa2.uYRSwDm();
                } else {
                    z13 = z12;
                    float f16 = f11;
                    zTkvew4 = zTkvew3Fk0tr;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-666574696);
                    int i113 = i15 >> 3;
                    dUI84(initials, i16, modifier, f16, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i113 & 7168) | (i113 & 57344) | ((i15 << 12) & 458752));
                    f11 = f16;
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T = sFMiYa2;
                zTkvew3Fk0tr = zTkvew4;
                z14 = z13;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = false;
                    } else {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = z11;
                    }
                } else {
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = false;
                    } else {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = z11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1475313683, i15, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar (ChatProfileAvatar.kt:48)");
                }
                i16 = com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def;
                if (str != null) {
                    z13 = z12;
                    float f17 = f11;
                    zTkvew4 = zTkvew3Fk0tr;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-666574696);
                    int i114 = i15 >> 3;
                    dUI84(initials, i16, modifier, f17, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i114 & 7168) | (i114 & 57344) | ((i15 << 12) & 458752));
                    f11 = f17;
                    sFMiYa2.uYRSwDm();
                } else {
                    z13 = z12;
                    float f18 = f11;
                    zTkvew4 = zTkvew3Fk0tr;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-666574696);
                    int i115 = i15 >> 3;
                    dUI84(initials, i16, modifier, f18, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i115 & 7168) | (i115 & 57344) | ((i15 << 12) & 458752));
                    f11 = f18;
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T = sFMiYa2;
                zTkvew3Fk0tr = zTkvew4;
                z14 = z13;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Bv3FS.yxejkub(modifier, name, initials, str, f11, zTkvew3Fk0tr, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        f11 = f10;
        if ((196608 & i10) == 0) {
            if ((i11 & 32) == 0) {
                zTkvew3Fk0tr = zTkvew3;
                if (sFMiYaMK94T.mTWLV(zTkvew3Fk0tr)) {
                }
                i12 |= i18;
            } else {
                zTkvew3Fk0tr = zTkvew3;
            }
            i12 |= i18;
        } else {
            zTkvew3Fk0tr = zTkvew3;
        }
        i13 = i11 & 64;
        if (i13 != 0) {
            if ((1572864 & i10) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i12 |= i14;
            }
            if ((599187 & i12) == 599186) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = false;
                    } else {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = z11;
                    }
                } else {
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = false;
                    } else {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = z11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1475313683, i15, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar (ChatProfileAvatar.kt:48)");
                }
                i16 = com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def;
                if (str != null) {
                    z13 = z12;
                    float f19 = f11;
                    zTkvew4 = zTkvew3Fk0tr;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-666574696);
                    int i116 = i15 >> 3;
                    dUI84(initials, i16, modifier, f19, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i116 & 7168) | (i116 & 57344) | ((i15 << 12) & 458752));
                    f11 = f19;
                    sFMiYa2.uYRSwDm();
                } else {
                    z13 = z12;
                    float f110 = f11;
                    zTkvew4 = zTkvew3Fk0tr;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-666574696);
                    int i117 = i15 >> 3;
                    dUI84(initials, i16, modifier, f110, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i117 & 7168) | (i117 & 57344) | ((i15 << 12) & 458752));
                    f11 = f110;
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T = sFMiYa2;
                zTkvew3Fk0tr = zTkvew4;
                z14 = z13;
            } else {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0) {
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = false;
                    } else {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = z11;
                    }
                } else {
                    if (i17 != 0) {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                    } else {
                        fQLLw0g = f11;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                    }
                    if (i13 != 0) {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = false;
                    } else {
                        i15 = i12;
                        f11 = fQLLw0g;
                        z12 = z11;
                    }
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1475313683, i15, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar (ChatProfileAvatar.kt:48)");
                }
                i16 = com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def;
                if (str != null) {
                    z13 = z12;
                    float f111 = f11;
                    zTkvew4 = zTkvew3Fk0tr;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-666574696);
                    int i118 = i15 >> 3;
                    dUI84(initials, i16, modifier, f111, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i118 & 7168) | (i118 & 57344) | ((i15 << 12) & 458752));
                    f11 = f111;
                    sFMiYa2.uYRSwDm();
                } else {
                    z13 = z12;
                    float f112 = f11;
                    zTkvew4 = zTkvew3Fk0tr;
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.rJCQt16(-666574696);
                    int i119 = i15 >> 3;
                    dUI84(initials, i16, modifier, f112, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i119 & 7168) | (i119 & 57344) | ((i15 << 12) & 458752));
                    f11 = f112;
                    sFMiYa2.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                sFMiYaMK94T = sFMiYa2;
                zTkvew3Fk0tr = zTkvew4;
                z14 = z13;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.W7Cnq5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Bv3FS.yxejkub(modifier, name, initials, str, f11, zTkvew3Fk0tr, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 1572864;
        z11 = z10;
        if ((599187 & i12) == 599186) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i17 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                } else {
                    fQLLw0g = f11;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                    zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                }
                if (i13 != 0) {
                    i15 = i12;
                    f11 = fQLLw0g;
                    z12 = false;
                } else {
                    i15 = i12;
                    f11 = fQLLw0g;
                    z12 = z11;
                }
            } else {
                if (i17 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                } else {
                    fQLLw0g = f11;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                    zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                }
                if (i13 != 0) {
                    i15 = i12;
                    f11 = fQLLw0g;
                    z12 = false;
                } else {
                    i15 = i12;
                    f11 = fQLLw0g;
                    z12 = z11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1475313683, i15, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar (ChatProfileAvatar.kt:48)");
            }
            i16 = com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def;
            if (str != null) {
                z13 = z12;
                float f113 = f11;
                zTkvew4 = zTkvew3Fk0tr;
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.rJCQt16(-666574696);
                int i1110 = i15 >> 3;
                dUI84(initials, i16, modifier, f113, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i1110 & 7168) | (i1110 & 57344) | ((i15 << 12) & 458752));
                f11 = f113;
                sFMiYa2.uYRSwDm();
            } else {
                z13 = z12;
                float f114 = f11;
                zTkvew4 = zTkvew3Fk0tr;
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.rJCQt16(-666574696);
                int i1111 = i15 >> 3;
                dUI84(initials, i16, modifier, f114, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i1111 & 7168) | (i1111 & 57344) | ((i15 << 12) & 458752));
                f11 = f114;
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYaMK94T = sFMiYa2;
            zTkvew3Fk0tr = zTkvew4;
            z14 = z13;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i17 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                } else {
                    fQLLw0g = f11;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                    zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                }
                if (i13 != 0) {
                    i15 = i12;
                    f11 = fQLLw0g;
                    z12 = false;
                } else {
                    i15 = i12;
                    f11 = fQLLw0g;
                    z12 = z11;
                }
            } else {
                if (i17 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                } else {
                    fQLLw0g = f11;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                    zTkvew3Fk0tr = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr();
                }
                if (i13 != 0) {
                    i15 = i12;
                    f11 = fQLLw0g;
                    z12 = false;
                } else {
                    i15 = i12;
                    f11 = fQLLw0g;
                    z12 = z11;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1475313683, i15, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatar (ChatProfileAvatar.kt:48)");
            }
            i16 = com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def;
            if (str != null) {
                z13 = z12;
                float f115 = f11;
                zTkvew4 = zTkvew3Fk0tr;
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.rJCQt16(-666574696);
                int i1112 = i15 >> 3;
                dUI84(initials, i16, modifier, f115, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i1112 & 7168) | (i1112 & 57344) | ((i15 << 12) & 458752));
                f11 = f115;
                sFMiYa2.uYRSwDm();
            } else {
                z13 = z12;
                float f116 = f11;
                zTkvew4 = zTkvew3Fk0tr;
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.rJCQt16(-666574696);
                int i1113 = i15 >> 3;
                dUI84(initials, i16, modifier, f116, zTkvew4, name, sFMiYa2, ((i15 >> 6) & 14) | ((i15 << 6) & 896) | (i1113 & 7168) | (i1113 & 57344) | ((i15 << 12) & 458752));
                f11 = f116;
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYaMK94T = sFMiYa2;
            zTkvew3Fk0tr = zTkvew4;
            z14 = z13;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Bv3FS.yxejkub(modifier, name, initials, str, f11, zTkvew3Fk0tr, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit uTIfLNK0(androidx.compose.ui.JQAVH jqavh, String str, String str2, String str3, float f10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zPJpxWz(jqavh, str, str2, str3, f10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR uYRSwDm(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.e13FQ6(true).asrpyB(false);
    }

    public static final Unit yxejkub(androidx.compose.ui.JQAVH jqavh, String str, String str2, String str3, float f10, ZTkvew3 zTkvew3, boolean z10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        rjljd6i(jqavh, str, str2, str3, f10, zTkvew3, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:88:0x0140  */
    /* JADX WARN: Code duplicated, block: B:91:0x017d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0187  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void zPJpxWz(final androidx.compose.ui.JQAVH modifier, final String name, final String initials, final String str, float f10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        float f11;
        float fQLLw0g;
        float f12;
        final float f13;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(initials, "initials");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1084777757);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(name) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(initials) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i13 = i11 & 16;
        if (i13 == 0) {
            if ((i10 & 24576) == 0) {
                f11 = f10;
                i12 |= sFMiYaMK94T.oyaOvpOs(f11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
                } else {
                    fQLLw0g = f11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1084777757, i12, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatarAndroidView (ChatProfileAvatar.kt:167)");
                }
                if (str != null || StringsKt.isBlank(str)) {
                    sFMiYaMK94T.rJCQt16(1280868113);
                    f12 = fQLLw0g;
                    dUI84(initials, com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def, modifier, f12, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), name, sFMiYaMK94T, ((i12 >> 6) & 14) | ((i12 << 6) & 896) | ((i12 >> 3) & 7168) | ((i12 << 12) & 458752));
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1280430796);
                    sFMiYaMK94T.sVizei(-1205621466, str);
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(modifier, r11p5ikb.GU39Hcg.oZ7qYn()), fQLLw0g);
                    sFMiYaMK94T.rJCQt16(5004770);
                    int i14 = i12 & 7168;
                    boolean z10 = i14 == 2048;
                    Object objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.HicDZW
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Bv3FS.qLLw0g(str, (Context) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    Function1 function1 = (Function1) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(5004770);
                    boolean z11 = i14 == 2048;
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (z11 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.JQAVH
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Bv3FS.q1ORKN(str, (ChatHeadView) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavhJAM6dcNA, (Function1) objSgXstV2, sFMiYaMK94T, 0, 0);
                    sFMiYaMK94T.gOqrBax();
                    sFMiYaMK94T.uYRSwDm();
                    f12 = fQLLw0g;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f13 = f12;
            } else {
                sFMiYaMK94T.qLLw0g();
                f13 = f11;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.Lx1jI
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Bv3FS.uTIfLNK0(modifier, name, initials, str, f13, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        f11 = f10;
        if ((i12 & 9363) == 9362) {
            if (i13 != 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
            } else {
                fQLLw0g = f11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1084777757, i12, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatarAndroidView (ChatProfileAvatar.kt:167)");
            }
            if (str != null) {
                sFMiYaMK94T.rJCQt16(1280868113);
                f12 = fQLLw0g;
                dUI84(initials, com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def, modifier, f12, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), name, sFMiYaMK94T, ((i12 >> 6) & 14) | ((i12 << 6) & 896) | ((i12 >> 3) & 7168) | ((i12 << 12) & 458752));
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1280868113);
                f12 = fQLLw0g;
                dUI84(initials, com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def, modifier, f12, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), name, sFMiYaMK94T, ((i12 >> 6) & 14) | ((i12 << 6) & 896) | ((i12 >> 3) & 7168) | ((i12 << 12) & 458752));
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f13 = f12;
        } else {
            if (i13 != 0) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(40);
            } else {
                fQLLw0g = f11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1084777757, i12, -1, "com.paytm.android.chat.ui.components.chat.ChatProfileAvatarAndroidView (ChatProfileAvatar.kt:167)");
            }
            if (str != null) {
                sFMiYaMK94T.rJCQt16(1280868113);
                f12 = fQLLw0g;
                dUI84(initials, com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def, modifier, f12, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), name, sFMiYaMK94T, ((i12 >> 6) & 14) | ((i12 << 6) & 896) | ((i12 >> 3) & 7168) | ((i12 << 12) & 458752));
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1280868113);
                f12 = fQLLw0g;
                dUI84(initials, com.paytm.android.chat.AXWzg4r.chat_ic_head_pic_def, modifier, f12, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eTQUrp(), name, sFMiYaMK94T, ((i12 >> 6) & 14) | ((i12 << 6) & 896) | ((i12 >> 3) & 7168) | ((i12 << 12) & 458752));
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f13 = f12;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Bv3FS.uTIfLNK0(modifier, name, initials, str, f13, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
