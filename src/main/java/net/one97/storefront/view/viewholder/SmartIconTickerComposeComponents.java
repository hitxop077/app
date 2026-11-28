package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJI\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u001e\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019JI\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u001e\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b\u001a\u0010\u0019JQ\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u001e\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0016H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJG\u0010 \u001a\u00020\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u001e\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u0016H\u0007¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082T¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartIconTickerComposeComponents;", "", "<init>", "()V", "", "name", "title", "Landroidx/compose/ui/graphics/ANa7XE;", "nameColor", "titleColor", "Landroidx/compose/ui/JQAVH;", "modifier", "", "SmartIconTickerNameTitleRow-t6yy7ic", "(Ljava/lang/String;Ljava/lang/String;JJLandroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "SmartIconTickerNameTitleRow", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lkotlin/Function3;", "onItemClick", "SmartIconTickerRow", "(Lnet/one97/storefront/modal/sfcommon/Item;ILnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;I)V", "TickerCtaButton", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "TickerCtaImagePill", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;ILnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;I)V", "Lcom/google/common/collect/UhFXwfhx;", "items", "SmartIconTickerContent", "(Lcom/google/common/collect/UhFXwfhx;Lnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;I)V", "", "CTA_MAX_WIDTH_PX", "F", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconTickerComposeComponents {
    public static final int $stable = 0;
    private static final float CTA_MAX_WIDTH_PX = 100.0f;
    public static final SmartIconTickerComposeComponents INSTANCE = new SmartIconTickerComposeComponents();

    private SmartIconTickerComposeComponents() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerContent$lambda$0(SmartIconTickerComposeComponents smartIconTickerComposeComponents, com.google.common.collect.UhFXwfhx uhFXwfhx, CustomAction customAction, Function3 function3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        smartIconTickerComposeComponents.SmartIconTickerContent(uhFXwfhx, customAction, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerContent$lambda$1(SmartIconTickerComposeComponents smartIconTickerComposeComponents, com.google.common.collect.UhFXwfhx uhFXwfhx, CustomAction customAction, Function3 function3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        smartIconTickerComposeComponents.SmartIconTickerContent(uhFXwfhx, customAction, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0168  */
    /* JADX WARN: Code duplicated, block: B:105:0x0173  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x0114  */
    /* JADX WARN: Code duplicated, block: B:80:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:0x011c  */
    /* JADX WARN: Code duplicated, block: B:84:0x011e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0126  */
    /* JADX WARN: Code duplicated, block: B:88:0x0128  */
    /* JADX WARN: Code duplicated, block: B:92:0x0131  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139  */
    /* JADX WARN: Code duplicated, block: B:97:0x0141  */
    /* JADX INFO: renamed from: SmartIconTickerNameTitleRow-t6yy7ic, reason: not valid java name */
    private final void m2113SmartIconTickerNameTitleRowt6yy7ic(final String str, final String str2, final long j10, final long j11, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        final String str3;
        int i12;
        String str4;
        long j12;
        long j13;
        androidx.compose.ui.JQAVH jqavh2;
        final androidx.compose.ui.JQAVH jqavh3;
        boolean zIsEmpty;
        final boolean z10;
        final boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        Object objSgXstV;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(746478163);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            str3 = str;
        } else if ((i10 & 6) == 0) {
            str3 = str;
            i12 = (sFMiYaMK94T.mTWLV(str3) ? 4 : 2) | i10;
        } else {
            str3 = str;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            str4 = str2;
        } else {
            str4 = str2;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str4) ? 32 : 16;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
            j12 = j10;
        } else {
            j12 = j10;
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j12) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            j13 = j11;
        } else {
            j13 = j11;
            if ((i10 & 3072) == 0) {
                i12 |= sFMiYaMK94T.bsO5Vo(j13) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
        }
        int i13 = i11 & 16;
        if (i13 == 0) {
            if ((i10 & 24576) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(746478163, i12, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow (SmartIconTickerComposeComponents.kt:100)");
                }
                zIsEmpty = StringUtils.isEmpty(StringsKt.trim((CharSequence) str3).toString());
                z10 = !zIsEmpty;
                boolean zIsEmpty2 = StringUtils.isEmpty(StringsKt.trim((CharSequence) str4).toString());
                z11 = !zIsEmpty2;
                if (!zIsEmpty && zIsEmpty2) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        final long j14 = j12;
                        final String str5 = str4;
                        final long j15 = j13;
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.Htm2j0A
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$2(this.njNibPNp, str3, str5, j14, j15, jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                jqavh2 = jqavh3;
                sFMiYaMK94T.rJCQt16(-2075980026);
                boolean zRtsRj = sFMiYaMK94T.rtsRj(z10) | sFMiYaMK94T.rtsRj(z11);
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z16 = zRtsRj | z12;
                if ((i12 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z17 = z16 | z13;
                if ((i12 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = z17 | z14 | ((i12 & 112) == 32);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z15 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    Function2 function2 = new Function2() { // from class: net.one97.storefront.view.viewholder.ER8B1J
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6(z10, z11, str, j10, j11, str2, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(function2);
                    objSgXstV = function2;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.layout.BcXKTU.eszJ2B0a(jqavh2, (Function2) objSgXstV, sFMiYaMK94T, (i12 >> 12) & 14, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.EIrKRl7y
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$8(this.njNibPNp, str, str2, j10, j11, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        jqavh2 = jqavh;
        if ((i12 & 9363) == 9362) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(746478163, i12, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow (SmartIconTickerComposeComponents.kt:100)");
            }
            zIsEmpty = StringUtils.isEmpty(StringsKt.trim((CharSequence) str3).toString());
            z10 = !zIsEmpty;
            boolean zIsEmpty3 = StringUtils.isEmpty(StringsKt.trim((CharSequence) str4).toString());
            z11 = !zIsEmpty3;
            if (!zIsEmpty) {
            }
            jqavh2 = jqavh3;
            sFMiYaMK94T.rJCQt16(-2075980026);
            boolean zRtsRj2 = sFMiYaMK94T.rtsRj(z10) | sFMiYaMK94T.rtsRj(z11);
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z18 = zRtsRj2 | z12;
            if ((i12 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z19 = z18 | z13;
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z19 | z14 | ((i12 & 112) == 32);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z15) {
                Function2 function3 = new Function2() { // from class: net.one97.storefront.view.viewholder.ER8B1J
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6(z10, z11, str, j10, j11, str2, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(function3);
                objSgXstV = function3;
            } else {
                Function2 function4 = new Function2() { // from class: net.one97.storefront.view.viewholder.ER8B1J
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6(z10, z11, str, j10, j11, str2, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(function4);
                objSgXstV = function4;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.layout.BcXKTU.eszJ2B0a(jqavh2, (Function2) objSgXstV, sFMiYaMK94T, (i12 >> 12) & 14, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(746478163, i12, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow (SmartIconTickerComposeComponents.kt:100)");
            }
            zIsEmpty = StringUtils.isEmpty(StringsKt.trim((CharSequence) str3).toString());
            z10 = !zIsEmpty;
            boolean zIsEmpty4 = StringUtils.isEmpty(StringsKt.trim((CharSequence) str4).toString());
            z11 = !zIsEmpty4;
            if (!zIsEmpty) {
            }
            jqavh2 = jqavh3;
            sFMiYaMK94T.rJCQt16(-2075980026);
            boolean zRtsRj3 = sFMiYaMK94T.rtsRj(z10) | sFMiYaMK94T.rtsRj(z11);
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z110 = zRtsRj3 | z12;
            if ((i12 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z111 = z110 | z13;
            if ((i12 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = z111 | z14 | ((i12 & 112) == 32);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z15) {
                Function2 function5 = new Function2() { // from class: net.one97.storefront.view.viewholder.ER8B1J
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6(z10, z11, str, j10, j11, str2, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(function5);
                objSgXstV = function5;
            } else {
                Function2 function6 = new Function2() { // from class: net.one97.storefront.view.viewholder.ER8B1J
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6(z10, z11, str, j10, j11, str2, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(function6);
                objSgXstV = function6;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.layout.BcXKTU.eszJ2B0a(jqavh2, (Function2) objSgXstV, sFMiYaMK94T, (i12 >> 12) & 14, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        jqavh4 = jqavh2;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.EIrKRl7y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$8(this.njNibPNp, str, str2, j10, j11, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerNameTitleRow_t6yy7ic$lambda$2(SmartIconTickerComposeComponents smartIconTickerComposeComponents, String str, String str2, long j10, long j11, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        smartIconTickerComposeComponents.m2113SmartIconTickerNameTitleRowt6yy7ic(str, str2, j10, j11, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.O0DWnU SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6(boolean z10, boolean z11, final String str, final long j10, final long j11, final String str2, androidx.compose.ui.layout.Wg91SLQ SubcomposeLayout, fxz8mb.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
        int iQ1ORKN = fxz8mb.AAnYcst.q1ORKN(aAnYcst.jAM6dcNA());
        long jZDWsfFRp = fxz8mb.AAnYcst.zDWsfFRp(aAnYcst.jAM6dcNA(), 0, 0, 0, 0, 10, null);
        if (!z10 || !z11) {
            if (z10) {
                final androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = ((androidx.compose.ui.layout.QChIE25g) CollectionsKt.first(SubcomposeLayout.tV9jQB5("nameOnly", androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1195849848, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents$SmartIconTickerNameTitleRow$2$1$p$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                        invoke(sFMiYa, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                            sFMiYa.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1195849848, i10, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow.<anonymous>.<anonymous>.<anonymous> (SmartIconTickerComposeComponents.kt:177)");
                        }
                        androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(j10, SFComposeFlexKt.getNonScaledSp(12, sFMiYa, 6), null, null, null, TypeKt.getInterFontMedium(), null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E(), 0, 0L, null, null, null, 0, 0, null, 16744412, null);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew3, sFMiYa, 0, 3504, 51198);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                })))).pIeOLUO0(jZDWsfFRp);
                return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(SubcomposeLayout, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new Function1() { // from class: net.one97.storefront.view.viewholder.QFe8e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6$lambda$4(cuakH3s9PIeOLUO0, (androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                    }
                }, 4, null);
            }
            final androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO1 = ((androidx.compose.ui.layout.QChIE25g) CollectionsKt.first(SubcomposeLayout.tV9jQB5("titleOnly", androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(539013912, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents$SmartIconTickerNameTitleRow$2$1$p$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                    invoke(sFMiYa, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(539013912, i10, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow.<anonymous>.<anonymous>.<anonymous> (SmartIconTickerComposeComponents.kt:196)");
                    }
                    androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(j11, SFComposeFlexKt.getNonScaledSp(12, sFMiYa, 6), null, null, null, TypeKt.getInterFontSemiBold(), null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E(), 0, 0L, null, null, null, 0, 0, null, 16744412, null);
                    androidx.compose.material.HTDmd.aXYSYCVY(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew3, sFMiYa, 0, 3504, 51198);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            })))).pIeOLUO0(jZDWsfFRp);
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(SubcomposeLayout, cuakH3s9PIeOLUO1.yeAakhkZ(), cuakH3s9PIeOLUO1.sxIF4R1(), null, new Function1() { // from class: net.one97.storefront.view.viewholder.Z0E0Z
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6$lambda$5(cuakH3s9PIeOLUO1, (androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                }
            }, 4, null);
        }
        int iMin = Math.min(((androidx.compose.ui.layout.QChIE25g) CollectionsKt.first(SubcomposeLayout.tV9jQB5("nameIntrinsic", androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-594405607, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents$SmartIconTickerNameTitleRow$2$1$nameIntrinsic$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                invoke(sFMiYa, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-594405607, i10, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow.<anonymous>.<anonymous>.<anonymous> (SmartIconTickerComposeComponents.kt:111)");
                }
                androidx.compose.material.HTDmd.aXYSYCVY(str + " ", null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, SFComposeFlexKt.getNonScaledSp(12, sFMiYa, 6), null, null, null, TypeKt.getInterFontMedium(), null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E(), 0, 0L, null, null, null, 0, 0, null, 16744412, null), sFMiYa, 0, 3504, 51198);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        })))).pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a(0, IntCompanionObject.MAX_VALUE, 0, fxz8mb.AAnYcst.qLLw0g(aAnYcst.jAM6dcNA()))).yeAakhkZ(), iQ1ORKN);
        final androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO2 = ((androidx.compose.ui.layout.QChIE25g) CollectionsKt.first(SubcomposeLayout.tV9jQB5("name", androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(906204661, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents$SmartIconTickerNameTitleRow$2$1$namePlaceable$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                invoke(sFMiYa, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(906204661, i10, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow.<anonymous>.<anonymous>.<anonymous> (SmartIconTickerComposeComponents.kt:133)");
                }
                androidx.compose.material.HTDmd.aXYSYCVY(str + " ", null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(j10, SFComposeFlexKt.getNonScaledSp(12, sFMiYa, 6), null, null, null, TypeKt.getInterFontMedium(), null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E(), 0, 0L, null, null, null, 0, 0, null, 16744412, null), sFMiYa, 0, 3504, 51198);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        })))).pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a(0, iMin, 0, fxz8mb.AAnYcst.qLLw0g(aAnYcst.jAM6dcNA())));
        final androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO3 = ((androidx.compose.ui.layout.QChIE25g) CollectionsKt.first(SubcomposeLayout.tV9jQB5("title", androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-598450356, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents$SmartIconTickerNameTitleRow$2$1$titlePlaceable$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                invoke(sFMiYa, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-598450356, i10, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow.<anonymous>.<anonymous>.<anonymous> (SmartIconTickerComposeComponents.kt:155)");
                }
                androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(j11, SFComposeFlexKt.getNonScaledSp(12, sFMiYa, 6), null, null, null, TypeKt.getInterFontSemiBold(), null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E(), 0, 0L, null, null, null, 0, 0, null, 16744412, null);
                androidx.compose.material.HTDmd.aXYSYCVY(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew3, sFMiYa, 0, 3504, 51198);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        })))).pIeOLUO0(fxz8mb.AAnYcst.zDWsfFRp(jZDWsfFRp, 0, RangesKt.coerceAtLeast(iQ1ORKN - iMin, 0), 0, 0, 13, null));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(SubcomposeLayout, cuakH3s9PIeOLUO2.yeAakhkZ() + cuakH3s9PIeOLUO3.yeAakhkZ(), Math.max(cuakH3s9PIeOLUO2.sxIF4R1(), cuakH3s9PIeOLUO3.sxIF4R1()), null, new Function1() { // from class: net.one97.storefront.view.viewholder.CzMj7lJ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SmartIconTickerComposeComponents.SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6$lambda$3(cuakH3s9PIeOLUO2, cuakH3s9PIeOLUO3, (androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6$lambda$3(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.CuakH3s9 cuakH3s10, androidx.compose.ui.layout.CuakH3s9.MY3jR layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(layout, cuakH3s9, 0, 0, 0.0f, 4, null);
        androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(layout, cuakH3s10, cuakH3s9.yeAakhkZ(), 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6$lambda$4(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.CuakH3s9.MY3jR layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(layout, cuakH3s9, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerNameTitleRow_t6yy7ic$lambda$7$lambda$6$lambda$5(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.CuakH3s9.MY3jR layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(layout, cuakH3s9, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerNameTitleRow_t6yy7ic$lambda$8(SmartIconTickerComposeComponents smartIconTickerComposeComponents, String str, String str2, long j10, long j11, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        smartIconTickerComposeComponents.m2113SmartIconTickerNameTitleRowt6yy7ic(str, str2, j10, j11, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:114:0x03b0  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2, types: [boolean, int] */
    public final void SmartIconTickerRow(final Item item, final int i10, final CustomAction customAction, final Function3<? super Item, ? super Integer, ? super String, Unit> function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i13;
        float f10;
        String str;
        int i14;
        ?? r10;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        String imageUrl;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1918161235);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa3 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1918161235, i12, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerRow (SmartIconTickerComposeComponents.kt:224)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(979085672);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            String str2 = item.getmName();
            String str3 = str2 == null ? "" : str2;
            String str4 = item.getmTitle();
            String str5 = str4 == null ? "" : str4;
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{StringsKt.trim((CharSequence) str3).toString(), StringsKt.trim((CharSequence) str5).toString()});
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listListOf.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((String) next).length() > 0) {
                    arrayList.add(next);
                }
            }
            final String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, null, 62, null);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f11 = 1;
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 2, null), fxz8mb.GU39Hcg.qLLw0g(40));
            SFPalette.BG bg2 = SFPalette.BG.PAGE_BG_COLOR;
            int i15 = R.color.color_F5F5F5;
            Item.LayoutData layout = item.getLayout();
            long jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i15, layout != null ? layout.getBgColor() : null, customAction), false, 4, null));
            float f12 = 0;
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f12);
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f12);
            float f13 = 18;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhRjljd6i, jAXYSYCVY, r11p5ikb.GU39Hcg.osx7Pl0E(fQLLw0g, fQLLw0g2, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13))), r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13)));
            androidx.compose.foundation.Kuh1mAB7 kuh1mAB7Osx7Pl0E = androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_RIPPLE_COLOR, R.color.filter_gray_color, null, customAction), false, 4, null)), 2, null);
            sFMiYaMK94T.rJCQt16(979148228);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.viewholder.HhNhs
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function0 function0 = (Function0) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(979145306);
            int i16 = i12 & 7168;
            int i17 = i12 & 112;
            boolean zANB31q = (i17 == 32) | (i16 == 2048) | sFMiYaMK94T.aNB31q(item);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV3 == mY3jR3.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholder.NZ3tK
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmartIconTickerComposeComponents.SmartIconTickerRow$lambda$14$lambda$13(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            float f14 = 8;
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhEszJ2B0a, vVpVRy, kuh1mAB7Osx7Pl0E, false, null, null, null, function0, null, (Function0) objSgXstV3, 188, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f14));
            sFMiYaMK94T.rJCQt16(979151078);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strJoinToString$default);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV4 == mY3jR3.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.FUFQHvXg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartIconTickerComposeComponents.SmartIconTickerRow$lambda$16$lambda$15(strJoinToString$default, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g, false, (Function1) objSgXstV4, 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR4.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1893843552);
            if (item.getmImageUrl() != null) {
                String str6 = item.getmImageUrl();
                Intrinsics.checkNotNullExpressionValue(str6, "getmImageUrl(...)");
                if (TextUtils.isEmpty(StringsKt.trim((CharSequence) str6).toString())) {
                    sFMiYa2 = sFMiYaMK94T;
                    mY3jR = mY3jR2;
                    i13 = i16;
                    f10 = f14;
                    str = null;
                    i14 = 4;
                    r10 = 0;
                } else {
                    com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(1893847045);
                    boolean zANB31q2 = sFMiYaMK94T.aNB31q(item);
                    Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (zANB31q2 || objSgXstV5 == mY3jR3.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholder.AZpXlk8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SmartIconTickerComposeComponents.SmartIconTickerRow$lambda$24$lambda$18$lambda$17(item, (Context) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    Function1 function1 = (Function1) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(20));
                    sFMiYaMK94T.rJCQt16(1893860245);
                    Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == mY3jR3.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: net.one97.storefront.view.viewholder.Vaeqw
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SmartIconTickerComposeComponents.SmartIconTickerRow$lambda$24$lambda$20$lambda$19((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    i13 = i16;
                    mY3jR = mY3jR2;
                    str = null;
                    r10 = 0;
                    f10 = f14;
                    i14 = 4;
                    hicDZW.mTWLV(function1, "", androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA, false, (Function1) objSgXstV6, 1, null), ComposableSingletons$SmartIconTickerComposeComponentsKt.INSTANCE.m2101getLambda1$storefront_release(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2089711213, true, new SmartIconTickerComposeComponents$SmartIconTickerRow$4$3(context, customAction), sFMiYaMK94T, 54), null, null, 0.0f, null, null, sFMiYaMK94T, 27696, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 992);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
                }
            } else {
                sFMiYa2 = sFMiYaMK94T;
                mY3jR = mY3jR2;
                i13 = i16;
                f10 = f14;
                str = null;
                i14 = 4;
                r10 = 0;
            }
            sFMiYa2.uYRSwDm();
            SFPalette.TEXT text = SFPalette.TEXT.ITEM_TITLE_COLOR;
            int i18 = R.color.color_414244;
            Item.LayoutData layout2 = item.getLayout();
            long jAXYSYCVY2 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text, i18, layout2 != null ? layout2.getNameTextColor() : str, customAction), r10, i14, str));
            Item.LayoutData layout3 = item.getLayout();
            long jAXYSYCVY3 = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text, i18, layout3 != null ? layout3.getTitleTextColor() : str, customAction), r10, i14, str));
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = mY3jR;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR6, 1.0f, false, 2, null), 0.0f, 1, str), fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 2, str), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 11, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.oZ7qYn(), r10);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, r10);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            SmartIconTickerComposeComponents smartIconTickerComposeComponents = INSTANCE;
            androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR6, mY3jR4.qLLw0g(), false, 2, null);
            sFMiYa2.rJCQt16(1119126932);
            Object objSgXstV7 = sFMiYa2.sgXstV();
            if (objSgXstV7 == mY3jR3.eszJ2B0a()) {
                objSgXstV7 = new Function1() { // from class: net.one97.storefront.view.viewholder.WywG0aI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartIconTickerComposeComponents.SmartIconTickerRow$lambda$24$lambda$23$lambda$22$lambda$21((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV7);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
            smartIconTickerComposeComponents.m2113SmartIconTickerNameTitleRowt6yy7ic(str3, str5, jAXYSYCVY2, jAXYSYCVY3, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhGA0EO, false, (Function1) objSgXstV7, 1, null), sFMiYa4, 196608, 0);
            sFMiYa3 = sFMiYa4;
            sFMiYa3.dUI84();
            SmartIconTickerCtaRules smartIconTickerCtaRules = SmartIconTickerCtaRules.INSTANCE;
            if (smartIconTickerCtaRules.hasTextCta(item.getCta())) {
                sFMiYa3.rJCQt16(-1417062661);
                smartIconTickerComposeComponents.TickerCtaButton(item, i10, customAction, function3, sFMiYa3, (i12 & 14) | 24576 | i17 | (CustomAction.$stable << 6) | (i12 & 896) | i13);
                sFMiYa3.uYRSwDm();
            } else if (smartIconTickerCtaRules.hasImageOnlyCta(item.getCta())) {
                sFMiYa3.rJCQt16(-1416729969);
                ItemCTA cta = item.getCta();
                String string = (cta == null || (imageUrl = cta.getImageUrl()) == null) ? null : StringsKt.trim((CharSequence) imageUrl).toString();
                int i19 = i12 << 3;
                smartIconTickerComposeComponents.TickerCtaImagePill(item, string == null ? "" : string, i10, customAction, function3, sFMiYa3, 196608 | (i12 & 14) | (i19 & 896) | (CustomAction.$stable << 9) | (i19 & 7168) | (i19 & 57344));
                sFMiYa3.uYRSwDm();
            } else {
                sFMiYa3.rJCQt16(-1416390302);
                sFMiYa3.uYRSwDm();
            }
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.GSI43m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartIconTickerComposeComponents.SmartIconTickerRow$lambda$25(this.njNibPNp, item, i10, customAction, function3, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerRow$lambda$14$lambda$13(Function3 function3, Item item, int i10) {
        function3.invoke(item, Integer.valueOf(i10), SFConstants.CLICK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerRow$lambda$16$lambda$15(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR SmartIconTickerRow$lambda$24$lambda$18$lambda$17(Item item, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(it2);
        int i10 = R.dimen.dimen_20dp;
        return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a.nZaGFW(i10, i10), item.getmImageUrl(), null, 2, null).pwNLHN6(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerRow$lambda$24$lambda$20$lambda$19(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerRow$lambda$24$lambda$23$lambda$22$lambda$21(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SmartIconTickerRow$lambda$25(SmartIconTickerComposeComponents smartIconTickerComposeComponents, Item item, int i10, CustomAction customAction, Function3 function3, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        smartIconTickerComposeComponents.SmartIconTickerRow(item, i10, customAction, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    private final void TickerCtaButton(final Item item, final int i10, final CustomAction customAction, final Function3<? super Item, ? super Integer, ? super String, Unit> function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-606159525);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-606159525, i12, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.TickerCtaButton (SmartIconTickerComposeComponents.kt:390)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(439222380);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(CTA_MAX_WIDTH_PX);
            ItemCTA cta = item.getCta();
            String label = cta != null ? cta.getLabel() : null;
            if (label == null) {
                label = "";
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(mY3jR2, 0.0f, fQLLw0g, 1, null), null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(24));
            SFPalette.BG bg2 = SFPalette.BG.CTA_2_BG_COLOR;
            int i13 = R.color.color_ECF2F8;
            ItemCTA cta2 = item.getCta();
            long jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i13, cta2 != null ? cta2.getBgColor() : null, customAction), false, 4, null));
            float f10 = 40;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhRjljd6i, jAXYSYCVY, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(1);
            SFPalette.BORDER border = SFPalette.BORDER.CTA_2_BORDER_COLOR;
            int i14 = R.color.color_D8E7F7;
            ItemCTA cta3 = item.getCta();
            final String str = label;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhELbhX59K, fQLLw0g2, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(border, i14, cta3 != null ? cta3.getBorderColor() : null, customAction), false, 4, null)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
            androidx.compose.foundation.Kuh1mAB7 kuh1mAB7Osx7Pl0E = androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, 0L, 6, null);
            sFMiYaMK94T.rJCQt16(439277502);
            boolean zANB31q = ((i12 & 7168) == 2048) | sFMiYaMK94T.aNB31q(item) | ((i12 & 112) == 32);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.viewholder.U7YhE89I
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmartIconTickerComposeComponents.TickerCtaButton$lambda$28$lambda$27(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhEszJ2B0a, vVpVRy, kuh1mAB7Osx7Pl0E, false, null, null, (Function0) objSgXstV2, 28, null);
            sFMiYaMK94T.rJCQt16(439280810);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(str);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.OeX8efFe
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartIconTickerComposeComponents.TickerCtaButton$lambda$30$lambda$29(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, false, (Function1) objSgXstV3, 1, null), fxz8mb.GU39Hcg.qLLw0g(8), fxz8mb.GU39Hcg.qLLw0g(4));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEImdmIyv = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(mY3jR2, 0.0f, fQLLw0g, 1, null);
            sFMiYaMK94T.rJCQt16(1846379449);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.VsPVe
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartIconTickerComposeComponents.TickerCtaButton$lambda$33$lambda$32$lambda$31((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEImdmIyv, false, (Function1) objSgXstV4, 1, null);
            long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYaMK94T, 6);
            SFPalette.TEXT text = SFPalette.TEXT.HEADER_CTA_TEXT_COLOR;
            int i15 = R.color.color_1576DB;
            ItemCTA cta4 = item.getCta();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str, jqavhZDWsfFRp, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text, i15, cta4 != null ? cta4.getLabelTextColor() : null, customAction), false, 4, null)), nonScaledSp, null, null, TypeKt.getInterFontMedium(), 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa2, 0, 3504, 116144);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.TtSjNo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartIconTickerComposeComponents.TickerCtaButton$lambda$34(this.njNibPNp, item, i10, customAction, function3, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCtaButton$lambda$28$lambda$27(Function3 function3, Item item, int i10) {
        function3.invoke(item, Integer.valueOf(i10), SFConstants.CLICK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCtaButton$lambda$30$lambda$29(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCtaButton$lambda$33$lambda$32$lambda$31(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCtaButton$lambda$34(SmartIconTickerComposeComponents smartIconTickerComposeComponents, Item item, int i10, CustomAction customAction, Function3 function3, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        smartIconTickerComposeComponents.TickerCtaButton(item, i10, customAction, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x01e6  */
    private final void TickerCtaImagePill(final Item item, final String str, final int i10, final CustomAction customAction, final Function3<? super Item, ? super Integer, ? super String, Unit> function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        String label;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1043478386);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= (i11 & 4096) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1043478386, i12, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.TickerCtaImagePill (SmartIconTickerComposeComponents.kt:476)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(-540907992);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 24;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), r11p5ikb.GU39Hcg.eszJ2B0a(100));
            androidx.compose.foundation.Kuh1mAB7 kuh1mAB7Osx7Pl0E = androidx.compose.material.D4KLUvX.osx7Pl0E(true, 0.0f, 0L, 6, null);
            sFMiYaMK94T.rJCQt16(-540897254);
            boolean zANB31q = ((57344 & i12) == 16384) | sFMiYaMK94T.aNB31q(item) | ((i12 & 896) == 256);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.viewholder.UyXz6Ev
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SmartIconTickerComposeComponents.TickerCtaImagePill$lambda$37$lambda$36(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhEszJ2B0a, vVpVRy, kuh1mAB7Osx7Pl0E, false, null, null, (Function0) objSgXstV2, 28, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i13 = i12;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-100146554);
            boolean z10 = (i13 & 112) == 32;
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholder.DztMZac
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartIconTickerComposeComponents.TickerCtaImagePill$lambda$43$lambda$39$lambda$38(str, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function1 function1 = (Function1) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            ItemCTA cta = item.getCta();
            if (cta == null || (label = cta.getLabel()) == null) {
                label = "CTA";
            } else {
                if (StringsKt.isBlank(label)) {
                    label = null;
                }
                if (label == null) {
                    label = "CTA";
                }
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), r11p5ikb.GU39Hcg.eszJ2B0a(100));
            Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> function3M2102getLambda2$storefront_release = ComposableSingletons$SmartIconTickerComposeComponentsKt.INSTANCE.m2102getLambda2$storefront_release();
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-646533137, true, new SmartIconTickerComposeComponents$TickerCtaImagePill$2$3(context, customAction), sFMiYaMK94T, 54);
            sFMiYaMK94T.rJCQt16(-100099134);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholder.D04vrp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SmartIconTickerComposeComponents.TickerCtaImagePill$lambda$43$lambda$42$lambda$41((com.paytm.utility.imagelib.compose.core.RFQ3AA8) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            hicDZW.mTWLV(function1, label, jqavhEszJ2B0a2, function3M2102getLambda2$storefront_release, mY3jRIvfTYNl, null, null, 0.0f, null, (Function1) objSgXstV4, sFMiYa2, 805334016, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 480);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.SbVH8J
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartIconTickerComposeComponents.TickerCtaImagePill$lambda$44(this.njNibPNp, item, str, i10, customAction, function3, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCtaImagePill$lambda$37$lambda$36(Function3 function3, Item item, int i10) {
        function3.invoke(item, Integer.valueOf(i10), SFConstants.CLICK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR TickerCtaImagePill$lambda$43$lambda$39$lambda$38(String str, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(it2);
        int i10 = R.dimen.dimen_24dp;
        return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a.nZaGFW(i10, i10), str, null, 2, null).pwNLHN6(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCtaImagePill$lambda$43$lambda$42$lambda$41(com.paytm.utility.imagelib.compose.core.RFQ3AA8 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TickerCtaImagePill$lambda$44(SmartIconTickerComposeComponents smartIconTickerComposeComponents, Item item, String str, int i10, CustomAction customAction, Function3 function3, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        smartIconTickerComposeComponents.TickerCtaImagePill(item, str, i10, customAction, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public final void SmartIconTickerContent(final com.google.common.collect.UhFXwfhx items, final CustomAction customAction, final Function3<? super Item, ? super Integer, ? super String, Unit> onItemClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        com.google.common.collect.UhFXwfhx uhFXwfhx;
        final CustomAction customAction2;
        final Function3<? super Item, ? super Integer, ? super String, Unit> function3;
        int i12;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-360853316);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(items) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onItemClick) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            uhFXwfhx = items;
            customAction2 = customAction;
            function3 = onItemClick;
            i12 = i10;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-360853316, i11, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerContent (SmartIconTickerComposeComponents.kt:70)");
            }
            if (items.isEmpty()) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.TjMcvU
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SmartIconTickerComposeComponents.SmartIconTickerContent$lambda$0(this.njNibPNp, items, customAction, onItemClick, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            uhFXwfhx = items;
            customAction2 = customAction;
            function3 = onItemClick;
            i12 = i10;
            final Item item = (Item) uhFXwfhx.get(0);
            Intrinsics.checkNotNull(item);
            function3.invoke(item, 0, SFConstants.GA);
            androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.material.D4KLUvX.zDWsfFRp().zDWsfFRp(SFComposeFlexKt.MyRippleConfiguration("v1", customAction2, sFMiYaMK94T, (CustomAction.$stable << 3) | 6 | (i11 & 112))), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(698377596, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerContent.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                    invoke(sFMiYa2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa2, int i13) {
                    if ((i13 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                        sFMiYa2.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(698377596, i13, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.SmartIconTickerContent.<anonymous> (SmartIconTickerComposeComponents.kt:80)");
                    }
                    SmartIconTickerComposeComponents smartIconTickerComposeComponents = SmartIconTickerComposeComponents.INSTANCE;
                    Item item2 = item;
                    Intrinsics.checkNotNull(item2);
                    smartIconTickerComposeComponents.SmartIconTickerRow(item2, 0, customAction2, function3, sFMiYa2, (CustomAction.$stable << 6) | 24624);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            final int i13 = i12;
            final Function3<? super Item, ? super Integer, ? super String, Unit> function4 = function3;
            final CustomAction customAction3 = customAction2;
            final com.google.common.collect.UhFXwfhx uhFXwfhx2 = uhFXwfhx;
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.QLQNwrw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SmartIconTickerComposeComponents.SmartIconTickerContent$lambda$1(this.njNibPNp, uhFXwfhx2, customAction3, function4, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
