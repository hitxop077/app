package net.one97.paytm.oauth.sprint.login.layout;

import androidx.compose.runtime.OTtpwH;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class B7jyquGm {
    public static final B7jyquGm eszJ2B0a = new B7jyquGm();

    public static final Unit dUI84(B7jyquGm b7jyquGm, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        b7jyquGm.zDWsfFRp(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(B7jyquGm b7jyquGm, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        b7jyquGm.zDWsfFRp(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(B7jyquGm b7jyquGm, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        b7jyquGm.zDWsfFRp(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public final Function3 rjljd6i() {
        return JQAVH.eszJ2B0a.eszJ2B0a();
    }

    public final void zDWsfFRp(final CustomNodeParams customNodeParams, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Integer intOrNull;
        Integer intOrNull2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-923370529);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-923370529, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintTitleNode.Render (LoginSprintTitleNode.kt:28)");
            }
            String str = customNodeParams.getData().get("content");
            if (str == null) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.F2eIDhA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return B7jyquGm.ivfTYNl(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            String str2 = (String) sFMiYaMK94T.gA0EO(p565sg.AAnYcst.eLbhX59K());
            sFMiYaMK94T.rJCQt16(-649917426);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(str);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = customNodeParams.getBindsValue().resolveString(str);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            String str3 = (String) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            if (StringsKt.isBlank(str3)) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.CadWAic
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return B7jyquGm.osx7Pl0E(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            long jAXYSYCVY = p714xg.MY3jR.eszJ2B0a.aXYSYCVY(customNodeParams.getBindsValue(), "token:text.neutralStrong", 0L, sFMiYaMK94T, BindsValue.$stable | 3120, 4);
            String str4 = customNodeParams.getData().get("fontSize");
            int iIntValue = (str4 == null || (intOrNull2 = StringsKt.toIntOrNull(str4)) == null) ? 20 : intOrNull2.intValue();
            String str5 = customNodeParams.getData().get("lineHeight");
            int iIntValue2 = (str5 == null || (intOrNull = StringsKt.toIntOrNull(str5)) == null) ? 24 : intOrNull.intValue();
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = p714xg.XbU7b.eszJ2B0a.ivfTYNl();
            p714xg.RFQ3AA8 rfq3aa8 = p714xg.RFQ3AA8.eszJ2B0a;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str3, customNodeParams.getModifier(), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3IvfTYNl, jAXYSYCVY, rfq3aa8.aXYSYCVY(iIntValue, sFMiYaMK94T, 48), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, rfq3aa8.aXYSYCVY(iIntValue2, sFMiYaMK94T, 48), null, null, new androidx.compose.ui.text.style.GU39Hcg(androidx.compose.ui.text.style.GU39Hcg.MY3jR.eszJ2B0a.eszJ2B0a(), androidx.compose.ui.text.style.GU39Hcg.RFQ3AA8.eszJ2B0a.aXYSYCVY(), null), 0, 0, null, 15597564, null), sFMiYaMK94T, 0, 0, 65532);
            sFMiYaMK94T = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo3 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo3 != null) {
            oTtpwHNyeBEo3.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.MkXy0K3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return B7jyquGm.dUI84(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
