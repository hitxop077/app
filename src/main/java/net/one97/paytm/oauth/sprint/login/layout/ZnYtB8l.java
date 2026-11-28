package net.one97.paytm.oauth.sprint.login.layout;

import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import com.paytm.sprint.sdk.sdui.actions.DefaultStateProvider;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import com.paytm.sprint.sdk.sdui.theme.FontDefaults;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class ZnYtB8l {
    public static final ZnYtB8l eszJ2B0a = new ZnYtB8l();

    public static final Map jAM6dcNA(QwG7ExJ qwG7ExJ) {
        return (Map) qwG7ExJ.getValue();
    }

    public static final Unit mTWLV(ZnYtB8l znYtB8l, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        znYtB8l.uTIfLNK0(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(ZnYtB8l znYtB8l, CustomNodeParams customNodeParams, Map map, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        znYtB8l.oyaOvpOs(customNodeParams, map, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(ZnYtB8l znYtB8l, boolean z10, String str, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        znYtB8l.zPJpxWz(z10, str, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(ZnYtB8l znYtB8l, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        znYtB8l.uTIfLNK0(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(DefaultStateProvider defaultStateProvider, String str, boolean z10) {
        eszJ2B0a.eTQUrp(defaultStateProvider, str, z10);
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(ZnYtB8l znYtB8l, CustomNodeParams customNodeParams, Map map, Map map2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        znYtB8l.bsO5Vo(customNodeParams, map, map2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(ZnYtB8l znYtB8l, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        znYtB8l.uTIfLNK0(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(ZnYtB8l znYtB8l, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        znYtB8l.uTIfLNK0(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    public final void bsO5Vo(final CustomNodeParams customNodeParams, final Map map, final Map map2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-490630070);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(map) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(map2) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-490630070, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintConsentRowNode.UpsCopyColumn (LoginSprintConsentRowNode.kt:129)");
            }
            String str = (String) map.get("expandedKey");
            if (str == null) {
                str = "upsConsentExpanded";
            } else {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str == null) {
                    str = "upsConsentExpanded";
                }
            }
            Object obj = map2.get(str);
            boolean zAreEqual = Intrinsics.areEqual(obj != null ? obj.toString() : null, "true");
            String str2 = (String) sFMiYaMK94T.gA0EO(p565sg.AAnYcst.eLbhX59K());
            sFMiYaMK94T.rJCQt16(971734868);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(map) | sFMiYaMK94T.rtsRj(zAreEqual);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = !zAreEqual ? eszJ2B0a.mK94T(map, (String) map.get("shortContent"), (String) map.get("shortA11y"), "ups_short") : eszJ2B0a.mK94T(map, (String) map.get("expandedContent"), (String) map.get("expandedA11y"), "ups_expanded");
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            YcaGN.eszJ2B0a.jAM6dcNA(customNodeParams, (Map) objSgXstV, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), sFMiYaMK94T, CustomNodeParams.$stable | 384 | (i11 & 14), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.VX4rr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ZnYtB8l.sMxPLer(this.njNibPNp, customNodeParams, map, map2, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final Function3 eImdmIyv() {
        return LNd998w.eszJ2B0a.eszJ2B0a();
    }

    public final void eTQUrp(DefaultStateProvider defaultStateProvider, String str, boolean z10) {
        if (defaultStateProvider != null) {
            defaultStateProvider.setValue(str, z10 ? SDKConstants.FALSE : "true");
        }
    }

    public final Map mK94T(Map map, String str, String str2, String str3) {
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        MNBnd mNBnd = MNBnd.eszJ2B0a;
        if (str != null) {
        }
        if (str2 != null) {
        }
        mapCreateMapBuilder.put("profile", str3);
        mapCreateMapBuilder.put("markup", "html");
        mapCreateMapBuilder.put("textAlign", "start");
        String str4 = (String) map.get("copyBaseColor");
        if (str4 == null) {
            str4 = "token:text.neutralModerate";
        }
        mapCreateMapBuilder.put("baseColor", str4);
        String str5 = (String) map.get("copyFontFamily");
        if (str5 == null) {
            str5 = "roboto";
        }
        mapCreateMapBuilder.put("baseFontFamily", str5);
        String str6 = (String) map.get("copyFontSize");
        if (str6 == null) {
            str6 = "10";
        }
        mapCreateMapBuilder.put("baseFontSize", str6);
        String str7 = (String) map.get("copyLineHeight");
        if (str7 == null) {
            str7 = "15";
        }
        mapCreateMapBuilder.put("lineHeight", str7);
        String str8 = (String) map.get("copyFontWeight");
        String str9 = FontDefaults.DEFAULT_FONT_WEIGHT;
        if (str8 == null) {
            str8 = FontDefaults.DEFAULT_FONT_WEIGHT;
        }
        mapCreateMapBuilder.put("baseFontWeight", str8);
        String str10 = (String) map.get("copyLinkFontWeight");
        if (str10 != null) {
            str9 = str10;
        }
        mapCreateMapBuilder.put("linkFontWeight", str9);
        String str11 = (String) map.get("copyLinkColor");
        if (str11 == null) {
            str11 = "token:text.primaryStrong";
        }
        mapCreateMapBuilder.put("linkColor", str11);
        return MapsKt.build(mapCreateMapBuilder);
    }

    public final void oyaOvpOs(CustomNodeParams customNodeParams, final Map map, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final CustomNodeParams customNodeParams2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-719146559);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(map) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            customNodeParams2 = customNodeParams;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-719146559, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintConsentRowNode.CreditCopy (LoginSprintConsentRowNode.kt:158)");
            }
            String str = (String) sFMiYaMK94T.gA0EO(p565sg.AAnYcst.eLbhX59K());
            sFMiYaMK94T.rJCQt16(-1639454391);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(str) | sFMiYaMK94T.mTWLV(map);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = eszJ2B0a.mK94T(map, (String) map.get("content"), (String) map.get("contentA11y"), Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_CREDIT);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            customNodeParams2 = customNodeParams;
            YcaGN.eszJ2B0a.jAM6dcNA(customNodeParams2, (Map) objSgXstV, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), sFMiYaMK94T, CustomNodeParams.$stable | 384 | (i11 & 14), 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.AL02fFI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZnYtB8l.n84TFkA9(this.njNibPNp, customNodeParams2, map, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void uTIfLNK0(CustomNodeParams customNodeParams, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        String strResolveString;
        final CustomNodeParams customNodeParams2 = customNodeParams;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(893734563);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams2) : sFMiYaMK94T.aNB31q(customNodeParams2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) != 2 || !sFMiYaMK94T.aXYSYCVY()) {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(893734563, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintConsentRowNode.ConsentRow (LoginSprintConsentRowNode.kt:50)");
            }
            Map<String, String> data = customNodeParams2.getComponent().getData();
            String str = data.get(p497q7.SFMiYa.INSURANCE_VARIENT);
            if (str != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null) {
                    String str2 = data.get("checkedKey");
                    if (str2 != null) {
                        final String str3 = !StringsKt.isBlank(str2) ? str2 : null;
                        if (str3 != null) {
                            final DefaultStateProvider defaultStateProvider = (DefaultStateProvider) sFMiYaMK94T.gA0EO(CuakH3s9.eLbhX59K());
                            if (defaultStateProvider == null) {
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                                if (oTtpwHNyeBEo != null) {
                                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.FsJiNjAN
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return ZnYtB8l.rJCQt16(this.njNibPNp, customNodeParams2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            QwG7ExJ qwG7ExJEszJ2B0a = SvaBAkIt.eszJ2B0a(defaultStateProvider.getStateFlow(), MapsKt.emptyMap(), null, sFMiYaMK94T, 48, 2);
                            Object obj = jAM6dcNA(qwG7ExJEszJ2B0a).get(str3);
                            final boolean zAreEqual = Intrinsics.areEqual(obj != null ? obj.toString() : null, "true");
                            String str4 = data.get("checkboxA11y");
                            String str5 = (str4 == null || (strResolveString = customNodeParams2.getBindsValue().resolveString(str4)) == null || StringsKt.isBlank(strResolveString)) ? null : strResolveString;
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = Intrinsics.areEqual(lowerCase, "ups") ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i() : androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN();
                            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(customNodeParams2.getModifier(), 0.0f, 1, null);
                            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(8)), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 6);
                            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            ZnYtB8l znYtB8l = eszJ2B0a;
                            sFMiYaMK94T.rJCQt16(-2013410366);
                            boolean zANB31q = sFMiYaMK94T.aNB31q(defaultStateProvider) | sFMiYaMK94T.mTWLV(str3) | sFMiYaMK94T.rtsRj(zAreEqual);
                            Object objSgXstV = sFMiYaMK94T.sgXstV();
                            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.oauth.sprint.login.layout.Kuh1mAB7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ZnYtB8l.rtsRj(defaultStateProvider, str3, zAreEqual);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            znYtB8l.zPJpxWz(zAreEqual, str5, (Function0) objSgXstV, sFMiYaMK94T, 3072);
                            sFMiYa2 = sFMiYaMK94T;
                            if (Intrinsics.areEqual(lowerCase, "ups")) {
                                sFMiYa2.rJCQt16(-2013404105);
                                customNodeParams2 = customNodeParams;
                                znYtB8l.bsO5Vo(customNodeParams2, data, jAM6dcNA(qwG7ExJEszJ2B0a), sFMiYa2, CustomNodeParams.$stable | 3072 | (i11 & 14));
                                sFMiYa2.uYRSwDm();
                            } else {
                                customNodeParams2 = customNodeParams;
                                if (Intrinsics.areEqual(lowerCase, Ac.RFQ3AA8.GTM_EVENT_LABEL_PAYMENT_OPTION_CREDIT)) {
                                    sFMiYa2.rJCQt16(-2013399510);
                                    znYtB8l.oyaOvpOs(customNodeParams2, data, sFMiYa2, CustomNodeParams.$stable | 384 | (i11 & 14));
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-2013397962);
                                    sFMiYa2.uYRSwDm();
                                }
                            }
                            sFMiYa2.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.BgOcqi
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return ZnYtB8l.mTWLV(this.njNibPNp, customNodeParams2, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            OTtpwH oTtpwHNyeBEo3 = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo3 != null) {
                oTtpwHNyeBEo3.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ZnYtB8l.uYRSwDm(this.njNibPNp, customNodeParams2, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
                return;
            }
            return;
        }
        sFMiYaMK94T.qLLw0g();
        sFMiYa2 = sFMiYaMK94T;
        OTtpwH oTtpwHNyeBEo4 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo4 != null) {
            oTtpwHNyeBEo4.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.ECK8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ZnYtB8l.yxejkub(this.njNibPNp, customNodeParams2, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public final void zPJpxWz(final boolean z10, final String str, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Function0 function1;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1516840740);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            function1 = function0;
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1516840740, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintConsentRowNode.ConsentCheckbox (LoginSprintConsentRowNode.kt:93)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 24;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), false, null, null, function1, 7, null);
            sFMiYaMK94T.rJCQt16(-2098773110);
            if (str != null) {
                sFMiYaMK94T.rJCQt16(-2098770993);
                boolean z11 = (i11 & 112) == 32;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.ZTkvew3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZnYtB8l.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR, false, (Function1) objSgXstV, 1, null);
            } else {
                jqavhZDWsfFRp = mY3jR;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhZDWsfFRp2.ivfTYNl(jqavhZDWsfFRp);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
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
            if (z10) {
                sFMiYaMK94T.rJCQt16(2128278093);
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p261ig.U080F.oauth_login_consent_checkbox_on, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 25008, 104);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(2128581676);
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p261ig.U080F.oauth_login_consent_checkbox_off, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 25008, 104);
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.ZQB7k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZnYtB8l.q1ORKN(this.njNibPNp, z10, str, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
