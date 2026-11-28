package Ih;

import android.content.Context;
import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.foundation.lazy.LksRT6;
import androidx.compose.material3.AjKBk;
import androidx.compose.material3.BcXKTU;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.material3.PGzD6265;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.semantics.XR9Xco;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.beans.searchFilterV2.Entry;
import net.one97.paytm.passbook.beans.searchFilterV2.PassbookSettingsItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function4 {
        public final /* synthetic */ Function0 fdmP9GD;
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ List njNibPNp;
        public final /* synthetic */ androidx.compose.ui.JQAVH vo5p9AUA;
        public final /* synthetic */ Function1 vskcqLTQ;
        public final /* synthetic */ androidx.compose.ui.JQAVH xINpNt2d;
        public final /* synthetic */ BcXKTU zYD7SXW6;

        public MY3jR(List list, androidx.compose.ui.JQAVH jqavh, boolean z10, BcXKTU bcXKTU, androidx.compose.ui.JQAVH jqavh2, Function0 function0, Function1 function1) {
            this.njNibPNp = list;
            this.vo5p9AUA = jqavh;
            this.gmzPK = z10;
            this.zYD7SXW6 = bcXKTU;
            this.xINpNt2d = jqavh2;
            this.fdmP9GD = function0;
            this.vskcqLTQ = function1;
        }

        public final void eszJ2B0a(androidx.compose.foundation.lazy.RFQ3AA8 items, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i11 & 48) == 0) {
                i11 |= sFMiYa.n84TFkA9(i10) ? 32 : 16;
            }
            if ((i11 & 145) == 144 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(185897600, i11, -1, "net.one97.paytm.passbook.settings.SettingsSheetContentComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsBottomSheet.kt:115)");
            }
            PassbookSettingsItem passbookSettingsItem = (PassbookSettingsItem) this.njNibPNp.get(i10);
            List<Entry> entries = passbookSettingsItem.getEntries();
            if (entries != null && (!entries.isEmpty())) {
                String title = passbookSettingsItem.getTitle();
                if (title == null) {
                    title = "";
                }
                JmXmcSi.egsKh(title, sFMiYa, 0);
                JmXmcSi.jdF33N(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, passbookSettingsItem.getEntries(), this.fdmP9GD, this.vskcqLTQ, sFMiYa, 0);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            eszJ2B0a((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit bsO5Vo(androidx.compose.ui.JQAVH jqavh, Entry entry, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        rtsRj(jqavh, entry, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final boolean c1pvtY(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit ceTXybVl(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        egsKh(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void d3penA(final List passbookSettingsItem, final boolean z10, final float f10, final Function1 action, final Function0 onClose, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(passbookSettingsItem, "passbookSettingsItem");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1531723091);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(passbookSettingsItem) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(action) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onClose) ? 16384 : 8192;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1531723091, i11, -1, "net.one97.paytm.passbook.settings.SettingsSheetContentComposable (SettingsBottomSheet.kt:72)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            long jZDWsfFRp = net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface3, sFMiYaMK94T, 0);
            int i13 = Kc.LNd998w.dimen_12;
            final androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR2, jZDWsfFRp, r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)));
            AjKBk ajKBk = AjKBk.eszJ2B0a;
            int i14 = Kc.AAnYcst.backgroundUniversalLight;
            final BcXKTU bcXKTUAXYSYCVY = ajKBk.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i14, sFMiYaMK94T, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0), 0L, 0L, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i14, sFMiYaMK94T, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYaMK94T, 0, AjKBk.eLbhX59K << 18, 65484);
            final androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(Db8eU7XV.qLLw0g(mY3jR2, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_16dp, sFMiYaMK94T, 0)), 0.0f, 1, null);
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_settings_sheet, sFMiYaMK94T, 0);
            float f11 = 12;
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 12, null));
            sFMiYaMK94T.rJCQt16(1945523282);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: Ih.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.f4bPf(strAXYSYCVY, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhELbhX59K2, false, (Function1) objSgXstV, 1, null);
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(Wg91SLQ.qLLw0g(mY3jR2, 0.0f, f10, 1, null), 0.0f, 1, null), yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), 0.0f, 2, null);
            sFMiYaMK94T.rJCQt16(1943792807);
            boolean zANB31q = sFMiYaMK94T.aNB31q(passbookSettingsItem) | sFMiYaMK94T.mTWLV(jqavhOZ7qYn) | ((i11 & 112) == 32) | sFMiYaMK94T.mTWLV(bcXKTUAXYSYCVY) | sFMiYaMK94T.mTWLV(jqavhELbhX59K) | ((57344 & i11) == 16384) | ((i11 & 7168) == 2048);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                i12 = 6;
                mY3jR = mY3jR2;
                Function1 function1 = new Function1() { // from class: Ih.Bv3FS
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.myMyVU(passbookSettingsItem, jqavhOZ7qYn, z10, bcXKTUAXYSYCVY, jqavhELbhX59K, onClose, action, (LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(function1);
                objSgXstV2 = function1;
            } else {
                mY3jR = mY3jR2;
                i12 = 6;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhQ1ORKN, null, null, false, null, null, null, false, (Function1) objSgXstV2, sFMiYaMK94T, 0, 254);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(24)), sFMiYa2, i12);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ih.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.ydGaB1bU(passbookSettingsItem, z10, f10, action, onClose, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void eImdmIyv(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit eTQUrp(Function1 function1, FjjWA4N fjjWA4N) {
        eImdmIyv(fjjWA4N, !c1pvtY(fjjWA4N));
        function1.invoke(Boolean.valueOf(c1pvtY(fjjWA4N)));
        return Unit.INSTANCE;
    }

    public static final void egsKh(final String title, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(title, "title");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-236643684);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(title) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-236643684, i11, -1, "net.one97.paytm.passbook.settings.SectionTitle (SettingsBottomSheet.kt:191)");
            }
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY(title, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_18dp, sFMiYaMK94T, 0), 0.0f, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0), 5, null), "net.one97.paytm:id/menu_item_title"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b(), sFMiYa2, i11 & 14, 0, 65528);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ih.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.ceTXybVl(title, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f4bPf(String str, XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        androidx.compose.ui.semantics.AXWzg4r.zlPyDfl(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit fk0tr(Context context, Function1 function1, Function0 function0, Ih.MY3jR clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (clickType instanceof Ih.MY3jR.AAnYcst) {
            Ih.MY3jR.AAnYcst aAnYcst = (Ih.MY3jR.AAnYcst) clickType;
            net.one97.paytm.passbook.v2.util.JQAVH.eszJ2B0a(aAnYcst.eszJ2B0a(), context);
            String strAXYSYCVY = aAnYcst.aXYSYCVY();
            if (strAXYSYCVY == null) {
                strAXYSYCVY = "";
            }
            function1.invoke(new Ih.MY3jR.AAnYcst(null, strAXYSYCVY, 1, null));
            function0.invoke();
        } else if (clickType instanceof Ih.MY3jR.C0081MY3jR) {
            function0.invoke();
            function1.invoke(new Ih.MY3jR.C0081MY3jR(((Ih.MY3jR.C0081MY3jR) clickType).eszJ2B0a()));
        }
        return Unit.INSTANCE;
    }

    public static final Unit gA0EO(Function1 function1, boolean z10) {
        function1.invoke(new Ih.MY3jR.RFQ3AA8(z10));
        return Unit.INSTANCE;
    }

    public static final Unit jAM6dcNA(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        rJCQt16(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void jdF33N(final androidx.compose.ui.JQAVH itemModifier, final boolean z10, final BcXKTU bcXKTU, final androidx.compose.ui.JQAVH modifier, final List entries, final Function0 onClose, final Function1 action, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        boolean z11;
        char c10;
        char c11;
        BcXKTU color = bcXKTU;
        Intrinsics.checkNotNullParameter(itemModifier, "itemModifier");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(action, "action");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1756522543);
        int i11 = (i10 & 6) == 0 ? (sFMiYaMK94T.mTWLV(itemModifier) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            z11 = z10;
            i11 |= sFMiYaMK94T.rtsRj(z11) ? 32 : 16;
        } else {
            z11 = z10;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(color) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(modifier) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(entries) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onClose) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(action) ? 1048576 : 524288;
        }
        int i12 = i11;
        if ((599187 & i12) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1756522543, i12, -1, "net.one97.paytm.passbook.settings.ManageSectionItems (SettingsBottomSheet.kt:144)");
            }
            final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            boolean z12 = true;
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, modifier);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-471546938);
            int i13 = 0;
            for (Object obj : entries) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Entry entry = (Entry) obj;
                String deeplink = entry != null ? entry.getDeeplink() : null;
                if (deeplink == null || deeplink.length() == 0) {
                    c10 = CharCompanionObject.MIN_VALUE;
                    sFMiYaMK94T.rJCQt16(-1574446958);
                    if (StringsKt.equals(entry != null ? entry.getType() : null, "sound_effect", z12)) {
                        sFMiYaMK94T.rJCQt16(-466425615);
                        int i15 = i12 & 3670016;
                        c11 = CharCompanionObject.MIN_VALUE;
                        boolean z13 = i15 == 1048576;
                        Object objSgXstV = sFMiYaMK94T.sgXstV();
                        if (z13 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function1() { // from class: Ih.Gyx10a
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return JmXmcSi.gA0EO(action, ((Boolean) obj2).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sMxPLer(entry, z11, color, (Function1) objSgXstV, sFMiYaMK94T, i12 & 1008);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        context = context;
                        i12 = i12;
                        z12 = true;
                        sFMiYaMK94T.uYRSwDm();
                    }
                    color = bcXKTU;
                    i12 = i12;
                    i13 = i14;
                    context = context;
                    z11 = z10;
                } else {
                    sFMiYaMK94T.rJCQt16(-1575121766);
                    sFMiYaMK94T.rJCQt16(-466450128);
                    boolean zANB31q = sFMiYaMK94T.aNB31q(context) | ((i12 & 3670016) == 1048576 ? z12 : false) | ((458752 & i12) == 131072 ? z12 : false);
                    Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: Ih.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return JmXmcSi.fk0tr(context, action, onClose, (MY3jR) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rtsRj(itemModifier, entry, (Function1) objSgXstV2, sFMiYaMK94T, i12 & 14);
                    sFMiYaMK94T.uYRSwDm();
                    c10 = 0;
                    c11 = CharCompanionObject.MIN_VALUE;
                }
                sFMiYaMK94T.rJCQt16(-471509934);
                z12 = true;
                if (i13 < entries.size() - 1) {
                    PGzD6265.eszJ2B0a(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_48, sFMiYaMK94T, 0), 0.0f, 0.0f, 0.0f, 14, null), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_01, sFMiYaMK94T, 0), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                color = bcXKTU;
                i12 = i12;
                i13 = i14;
                context = context;
                z11 = z10;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ih.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return JmXmcSi.z3luKc(itemModifier, z10, bcXKTU, modifier, entries, onClose, action, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit mK94T(String str, String str2, String str3, FjjWA4N fjjWA4N, XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.osx7Pl0E());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        if (!c1pvtY(fjjWA4N)) {
            str2 = str3;
        }
        androidx.compose.ui.semantics.AXWzg4r.iQPti(semantics, str2);
        return Unit.INSTANCE;
    }

    public static final Unit myMyVU(final List list, androidx.compose.ui.JQAVH jqavh, boolean z10, BcXKTU bcXKTU, androidx.compose.ui.JQAVH jqavh2, Function0 function0, Function1 function1, LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LksRT6.ivfTYNl(LazyColumn, list.size(), new Function1() { // from class: Ih.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JmXmcSi.sgXstV(list, ((Integer) obj).intValue());
            }
        }, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(185897600, true, new MY3jR(list, jqavh, z10, bcXKTU, jqavh2, function0, function1)), 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(Function1 function1, Entry entry) {
        String deeplink = entry.getDeeplink();
        function1.invoke((deeplink == null || deeplink.length() == 0) ? new Ih.MY3jR.C0081MY3jR(String.valueOf(entry.getType())) : new Ih.MY3jR.AAnYcst(entry.getDeeplink(), entry.getEntryItemKey()));
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(Function1 function1, FjjWA4N fjjWA4N, boolean z10) {
        eImdmIyv(fjjWA4N, z10);
        function1.invoke(Boolean.valueOf(z10));
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(String str, XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final void rJCQt16(final String text, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(text, "text");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1046727984);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(text) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1046727984, i11, -1, "net.one97.paytm.passbook.settings.Badge (SettingsBottomSheet.kt:275)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.vivid04Strong, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_4dp, sFMiYaMK94T, 0)));
            int i12 = Kc.LNd998w.dimen_2dp;
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(jqavhELbhX59K, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0));
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            IvVqPzQ.aXYSYCVY(text, S9Hj6Bxi.eszJ2B0a(mY3jR, "net.one97.paytm:id/menu_item_badge"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), 0L, net.one97.paytm.passbook.v2.util.JQAVH.aXYSYCVY(Kc.LNd998w.dimen_08, sFMiYaMK94T, 0), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), sFMiYa2, (i11 & 14) | 48, 0, 65528);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ih.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.jAM6dcNA(text, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void rtsRj(final androidx.compose.ui.JQAVH modifier, final Entry entry, final Function1 onClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-773299877);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(entry) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onClick) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-773299877, i11, -1, "net.one97.paytm.passbook.settings.BottomSheetItem (SettingsBottomSheet.kt:206)");
            }
            sFMiYaMK94T.rJCQt16(876729743);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            final String title = entry.getTitle();
            if (title == null) {
                title = "";
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(modifier, "net.one97.paytm:id/menu_item_row");
            sFMiYaMK94T.rJCQt16(876736937);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(title);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: Ih.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.oyaOvpOs(title, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a, true, (Function1) objSgXstV2);
            sFMiYaMK94T.rJCQt16(876745871);
            boolean z10 = ((i11 & 896) == 256) | ((i11 & 112) == 32);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV3 == mY3jR2.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: Ih.AXWzg4r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JmXmcSi.n84TFkA9(onClick, entry);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K, vVpVRy, null, false, title, null, (Function0) objSgXstV3, 20, null);
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            int i12 = Kc.LNd998w.dimen_24dp;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oyaOvpOs(mY3jR4, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0)), "net.one97.paytm:id/menu_item_logo");
            String logo = entry.getLogo();
            if (logo == null) {
                logo = "";
            }
            androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
            CpUzy.MY3jR mY3jR5 = CpUzy.aXYSYCVY;
            hicDZW.oZ7qYn(logo, null, null, "", jqavhEszJ2B0a2, null, null, null, lx1jIIvfTYNl, 0.0f, CpUzy.MY3jR.aXYSYCVY(mY3jR5, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), 0, 2, null), null, sFMiYaMK94T, 100666368, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 2790);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR4, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(mY3jR4, "net.one97.paytm:id/menu_item_label");
            String title2 = entry.getTitle();
            String str = title2 != null ? title2 : "";
            ZTkvew3 zTkvew3Z3luKc = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
            int i13 = Kc.AAnYcst.textNeutralStrong;
            IvVqPzQ.aXYSYCVY(str, jqavhEszJ2B0a3, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i13, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3Z3luKc, sFMiYaMK94T, 48, 0, 65528);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(1399064947);
            String label = entry.getLabel();
            if (label == null || label.length() == 0) {
                mY3jR = mY3jR4;
            } else {
                mY3jR = mY3jR4;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_8dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                rJCQt16(entry.getLabel(), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = mY3jR;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(CPitRVD.ivfTYNl(bcXKTU, mY3jR6, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.chevron_right, sFMiYaMK94T, 0), "", S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR6, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0)), "net.one97.paytm:id/menu_item_row_arrow"), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(mY3jR5, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i13, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 48, 56);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ih.XbU7b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.bsO5Vo(modifier, entry, onClick, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void sMxPLer(final Entry entry, final boolean z10, final BcXKTU color, final Function1 onCheckedChange, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        boolean z11;
        int i12;
        String title;
        String logo;
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1203773514);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(entry) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z11 = z10;
            i11 |= sFMiYaMK94T.rtsRj(z11) ? 32 : 16;
        } else {
            z11 = z10;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(color) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onCheckedChange) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1203773514, i11, -1, "net.one97.paytm.passbook.settings.BottomSheetItemSwitch (SettingsBottomSheet.kt:304)");
            }
            sFMiYaMK94T.rJCQt16(-768513306);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z11), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-768511037);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            final String title2 = entry != null ? entry.getTitle() : null;
            if (title2 == null) {
                title2 = "";
            }
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_checked, sFMiYaMK94T, 0);
            final String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_unchecked, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/menu_item_row");
            int i13 = Kc.LNd998w.dimen_12;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(Db8eU7XV.qLLw0g(jqavhEszJ2B0a, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_06, sFMiYaMK94T, 0)), 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(-768491822);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(title2) | sFMiYaMK94T.mTWLV(strAXYSYCVY) | sFMiYaMK94T.mTWLV(strAXYSYCVY2);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: Ih.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.mK94T(title2, strAXYSYCVY, strAXYSYCVY2, fjjWA4N, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn, true, (Function1) objSgXstV3);
            sFMiYaMK94T.rJCQt16(-768480547);
            int i14 = i11 & 7168;
            boolean z12 = i14 == 2048;
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: Ih.GU39Hcg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JmXmcSi.eTQUrp(onCheckedChange, fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K, vVpVRy, null, false, title2, null, (Function0) objSgXstV4, 20, null);
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            int i15 = Kc.LNd998w.dimen_24dp;
            hicDZW.oZ7qYn((entry == null || (logo = entry.getLogo()) == null) ? "" : logo, null, null, "", S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oyaOvpOs(mY3jR2, yse280u.XbU7b.eszJ2B0a(i15, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i15, sFMiYaMK94T, 0)), "net.one97.paytm:id/menu_item_logo"), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), 0, 2, null), null, sFMiYaMK94T, 100666368, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 2790);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR2, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            IvVqPzQ.aXYSYCVY((entry == null || (title = entry.getTitle()) == null) ? "" : title, S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/menu_item_label"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), sFMiYaMK94T, 48, 0, 65528);
            sFMiYaMK94T.rJCQt16(1585567464);
            String label = entry != null ? entry.getLabel() : null;
            if (label == null || label.length() == 0) {
                i12 = 0;
            } else {
                i12 = 0;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR2, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_8dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                rJCQt16(entry.getLabel(), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), sFMiYaMK94T, i12);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/menu_item_sound_toggle");
            boolean zC1pvtY = c1pvtY(fjjWA4N);
            sFMiYaMK94T.rJCQt16(1585580269);
            int i16 = i14 == 2048 ? 1 : i12;
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (i16 != 0 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: Ih.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.nyeBEo(onCheckedChange, fjjWA4N, ((Boolean) obj).booleanValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.Wg91SLQ.eszJ2B0a(zC1pvtY, (Function1) objSgXstV5, jqavhEszJ2B0a2, null, false, color, null, sFMiYaMK94T, ((i11 << 9) & 458752) | 384, 88);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Ih.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.wtGiK9b(entry, z10, color, onCheckedChange, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Object sgXstV(List list, int i10) {
        String title = ((PassbookSettingsItem) list.get(i10)).getTitle();
        return title == null ? "" : title;
    }

    public static final Unit wtGiK9b(Entry entry, boolean z10, BcXKTU bcXKTU, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sMxPLer(entry, z10, bcXKTU, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ydGaB1bU(List list, boolean z10, float f10, Function1 function1, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        d3penA(list, z10, f10, function1, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit z3luKc(androidx.compose.ui.JQAVH jqavh, boolean z10, BcXKTU bcXKTU, androidx.compose.ui.JQAVH jqavh2, List list, Function0 function0, Function1 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        jdF33N(jqavh, z10, bcXKTU, jqavh2, list, function0, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
