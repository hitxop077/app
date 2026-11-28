package net.one97.storefront.view.viewholde;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.foundation.Kuh1mAB7;
import androidx.compose.foundation.interaction.VVpVRy;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.O5Z56VT6;
import androidx.compose.foundation.layout.Q5YIo;
import androidx.compose.foundation.layout.VI3TfJlk;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.foundation.lazy.LksRT6;
import androidx.compose.material.D4KLUvX;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.AL02fFI;
import androidx.compose.ui.layout.Jg4Z0Io9;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.semantics.XR9Xco;
import androidx.compose.ui.text.style.AXWzg4r;
import com.google.common.collect.UhFXwfhx;
import com.paytm.network.utils.RedirectTrail;
import fxz8mb.NUIvmoc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewholder.SFComposeFlexKt;
import net.one97.storefront.view.viewholder.ui.theme.TypeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jc\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u001e\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015JW\u0010\u001c\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u001e\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 ²\u0006\u000e\u0010\u001e\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001f\u001a\u00020\u00108\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnet/one97/storefront/view/viewholde/BillReminderComposeComponents;", "", "<init>", "()V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "", "animationProgress", "Lkotlin/Function3;", "", "", "onItemClick", "", "isFullWidth", "Lfxz8mb/GU39Hcg;", "parentWidth", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "BillItem-PfoAEA0", "(Lnet/one97/storefront/modal/sfcommon/Item;IFLkotlin/jvm/functions/Function3;ZFLnet/one97/storefront/widgets/callback/CustomAction;Landroidx/compose/runtime/SFMiYa;II)V", "BillItem", "Lcom/google/common/collect/UhFXwfhx;", "items", "Lnet/one97/storefront/modal/sfcommon/View;", "subView", "isCacheResponse", "BillReminderContent", "(Lcom/google/common/collect/UhFXwfhx;Lnet/one97/storefront/modal/sfcommon/View;ZLnet/one97/storefront/widgets/callback/CustomAction;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/SFMiYa;I)V", "isExpanded", "rowWidth", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BillReminderComposeComponents {
    public static final int $stable = 0;
    public static final BillReminderComposeComponents INSTANCE = new BillReminderComposeComponents();

    private BillReminderComposeComponents() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0161  */
    /* JADX WARN: Code duplicated, block: B:102:0x0168  */
    /* JADX WARN: Code duplicated, block: B:105:0x0170  */
    /* JADX WARN: Code duplicated, block: B:110:0x017d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0184  */
    /* JADX WARN: Code duplicated, block: B:114:0x0186  */
    /* JADX WARN: Code duplicated, block: B:117:0x018d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0190  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:133:0x0206  */
    /* JADX WARN: Code duplicated, block: B:136:0x0262  */
    /* JADX WARN: Code duplicated, block: B:137:0x0264  */
    /* JADX WARN: Code duplicated, block: B:140:0x0270  */
    /* JADX WARN: Code duplicated, block: B:141:0x0272  */
    /* JADX WARN: Code duplicated, block: B:144:0x027a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0280  */
    /* JADX WARN: Code duplicated, block: B:149:0x0299  */
    /* JADX WARN: Code duplicated, block: B:150:0x029b  */
    /* JADX WARN: Code duplicated, block: B:153:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:157:0x02af  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:162:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:170:0x0311  */
    /* JADX WARN: Code duplicated, block: B:173:0x0336  */
    /* JADX WARN: Code duplicated, block: B:174:0x0339  */
    /* JADX WARN: Code duplicated, block: B:177:0x036d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0373  */
    /* JADX WARN: Code duplicated, block: B:182:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:185:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:186:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:189:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:191:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:194:0x040f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0415  */
    /* JADX WARN: Code duplicated, block: B:199:0x043d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0491  */
    /* JADX WARN: Code duplicated, block: B:204:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:207:0x0504  */
    /* JADX WARN: Code duplicated, block: B:210:0x0510  */
    /* JADX WARN: Code duplicated, block: B:211:0x0514  */
    /* JADX WARN: Code duplicated, block: B:214:0x0533  */
    /* JADX WARN: Code duplicated, block: B:216:0x0541  */
    /* JADX WARN: Code duplicated, block: B:219:0x0595  */
    /* JADX WARN: Code duplicated, block: B:222:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:223:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:226:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:228:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:231:0x0610  */
    /* JADX WARN: Code duplicated, block: B:234:0x061c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0620  */
    /* JADX WARN: Code duplicated, block: B:238:0x063f  */
    /* JADX WARN: Code duplicated, block: B:240:0x064d  */
    /* JADX WARN: Code duplicated, block: B:243:0x0672  */
    /* JADX WARN: Code duplicated, block: B:246:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:248:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:250:0x0704  */
    /* JADX WARN: Code duplicated, block: B:254:0x0760  */
    /* JADX WARN: Code duplicated, block: B:290:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:292:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:295:0x0907  */
    /* JADX WARN: Code duplicated, block: B:299:0x0912  */
    /* JADX WARN: Code duplicated, block: B:301:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:90:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x013f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0143  */
    /* JADX WARN: Code duplicated, block: B:98:0x0147  */
    /* JADX INFO: renamed from: BillItem-PfoAEA0, reason: not valid java name */
    public final void m2088BillItemPfoAEA0(final Item item, final int i10, final float f10, final Function3<? super Item, ? super Integer, ? super String, Unit> function3, boolean z10, final float f11, final CustomAction customAction, SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        boolean z11;
        float f12;
        int i14;
        boolean zANB31q;
        int i15;
        Object objSgXstV;
        SFMiYa.MY3jR mY3jR;
        Item.LayoutData layoutData;
        String recoTitle;
        String reminderSubTitle;
        ItemCTA cta;
        String label;
        String str;
        String str2;
        final String strJoinToString$default;
        boolean z12;
        Context context;
        int i16;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        long jAXYSYCVY;
        float f13;
        int i17;
        boolean z13;
        int i18;
        boolean z14;
        boolean z15;
        Object objSgXstV2;
        boolean z16;
        boolean z17;
        boolean z18;
        Object objSgXstV3;
        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
        boolean z19;
        long jAXYSYCVY2;
        float fQLLw0g;
        boolean zMTWLV;
        Object objSgXstV4;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.foundation.layout.Bv3FS bv3FS;
        boolean zANB31q2;
        Object objSgXstV5;
        Object objSgXstV6;
        SFMiYa sFMiYa2;
        SFMiYa sFMiYa3;
        final boolean z20;
        Object objSgXstV7;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        String label2;
        long jAXYSYCVY3;
        OTtpwH oTtpwHNyeBEo;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1902828521);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= 384;
        } else if ((i11 & 384) == 0) {
            i13 |= sFMiYaMK94T.oyaOvpOs(f10) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function3) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i19 = i12 & 16;
        if (i19 == 0) {
            if ((i11 & 24576) == 0) {
                z11 = z10;
                i13 |= sFMiYaMK94T.rtsRj(z11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i12 & 32) != 0) {
                i13 |= 196608;
                f12 = f11;
            } else {
                f12 = f11;
                if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f12)) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i13 |= i14;
                }
            }
            if ((i12 & 64) != 0) {
                i13 |= 1572864;
            } else if ((i11 & 1572864) == 0) {
                if ((i11 & 2097152) == 0) {
                    zANB31q = sFMiYaMK94T.mTWLV(customAction);
                } else {
                    zANB31q = sFMiYaMK94T.aNB31q(customAction);
                }
                if (zANB31q) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i13 |= i15;
            }
            if ((i13 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i19 != 0) {
                    z11 = false;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(1902828521, i13, -1, "net.one97.storefront.view.viewholde.BillReminderComposeComponents.BillItem (BillReminderComposeComponents.kt:167)");
                }
                fxz8mb.GU39Hcg.yxejkub(f12);
                sFMiYaMK94T.rJCQt16(673820363);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                VVpVRy vVpVRy = (VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                item.getmName();
                if (!StringsKt.equals(item.getItemType(), SFConstants.RECCO_TYPE, true)) {
                    layoutData = item.mLayout;
                    if (layoutData != null) {
                        String str3 = layoutData.mLabel;
                    }
                } else if (!StringUtils.isEmpty(item.getmTitle())) {
                    item.getmTitle();
                }
                recoTitle = SFUtils.getRecoTitle(item.getmName(), item.getmTitle());
                String str4 = "";
                if (TextUtils.isEmpty(item.getReminderSubTitle())) {
                    reminderSubTitle = "";
                } else {
                    reminderSubTitle = item.getReminderSubTitle();
                }
                cta = item.getCta();
                if (cta != null || (label = cta.getLabel()) == null || TextUtils.isEmpty(label)) {
                    label = null;
                }
                if (TextUtils.isEmpty(recoTitle)) {
                    str = null;
                } else {
                    str = recoTitle;
                }
                if (TextUtils.isEmpty(reminderSubTitle)) {
                    str2 = null;
                } else {
                    str2 = reminderSubTitle;
                }
                strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str, str2, label}), ". ", null, null, 0, null, null, 62, null);
                if (f10 >= 0.5f) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                i16 = R.color.color_F5F5F5;
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (item.getLayout() != null || StringUtils.isEmpty(item.getLayout().getBgColor())) {
                    jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, i16, null, customAction), false, 4, null));
                } else {
                    SFPalette.BG bg2 = SFPalette.BG.ITEM_BG_COLOR;
                    Item.LayoutData layout = item.getLayout();
                    jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i16, layout != null ? layout.getBgColor() : null, customAction), false, 4, null));
                }
                f13 = 8;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR2, jAXYSYCVY, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13)));
                Kuh1mAB7 kuh1mAB7Osx7Pl0E = D4KLUvX.osx7Pl0E(true, 0.0f, IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_RIPPLE_COLOR, R.color.filter_gray_color, null, customAction), false, 4, null)), 2, null);
                sFMiYaMK94T.rJCQt16(673941820);
                i17 = i13 & 7168;
                if (i17 == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zANB31q3 = z13 | sFMiYaMK94T.aNB31q(item);
                i18 = i13 & 112;
                if (i18 == 32) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = zANB31q3 | z14;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z15 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.viewholde.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$17$lambda$16(function3, item, i10);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function0 function0 = (Function0) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(673938717);
                if (i17 == 2048) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zANB31q4 = z16 | sFMiYaMK94T.aNB31q(item);
                if (i18 == 32) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zANB31q4 | z17;
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (z18 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholde.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$19$lambda$18(function3, item, i10);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhEszJ2B0a, vVpVRy, kuh1mAB7Osx7Pl0E, false, null, null, null, function0, null, (Function0) objSgXstV3, 188, null);
                float f14 = 1;
                float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f14);
                if (item.getLayout() != null || StringUtils.isEmpty(item.getLayout().getBorderColor())) {
                    interfaceC0503RFQ3AA8 = null;
                    z19 = false;
                    jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, i16, null, customAction), false, 4, null));
                } else {
                    SFPalette.BORDER border = SFPalette.BORDER.ITEM_BORDER;
                    Item.LayoutData layout2 = item.getLayout();
                    interfaceC0503RFQ3AA8 = null;
                    jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(border, i16, layout2 != null ? layout2.getBorderColor() : null, customAction), false, 4, null));
                    z19 = false;
                }
                androidx.compose.ui.JQAVH jqavhETQUrp = Wg91SLQ.eTQUrp(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhOsx7Pl0E, fQLLw0g2, jAXYSYCVY2, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), interfaceC0503RFQ3AA8, z19, 3, interfaceC0503RFQ3AA8);
                if (z11 != 0) {
                    fQLLw0g = f11;
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(300);
                }
                float f15 = 6;
                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavhETQUrp, fQLLw0g), fxz8mb.GU39Hcg.qLLw0g(52)), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f15));
                sFMiYaMK94T.rJCQt16(674025148);
                zMTWLV = sFMiYaMK94T.mTWLV(strJoinToString$default);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholde.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$21$lambda$20(strJoinToString$default, (XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g, false, (Function1) objSgXstV4, 1, null);
                mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1730337492);
                zANB31q2 = sFMiYaMK94T.aNB31q(item);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zANB31q2 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholde.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$23$lambda$22(item, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                Function1 function1 = (Function1) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(32));
                sFMiYaMK94T.rJCQt16(1730349656);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: net.one97.storefront.view.viewholde.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$25$lambda$24((XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA, false, (Function1) objSgXstV6, 1, null), mY3jR3.oZ7qYn());
                ComposableSingletons$BillReminderComposeComponentsKt composableSingletons$BillReminderComposeComponentsKt = ComposableSingletons$BillReminderComposeComponentsKt.INSTANCE;
                hicDZW.mTWLV(function1, "", jqavhDUI84, composableSingletons$BillReminderComposeComponentsKt.m2090getLambda1$storefront_release(), composableSingletons$BillReminderComposeComponentsKt.m2091getLambda2$storefront_release(), null, null, 0.0f, null, null, sFMiYaMK94T, 27696, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 992);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.rJCQt16(1730468683);
                if (z12) {
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(bv3FS.dUI84(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(40), 0.0f, 0.0f, 0.0f, 14, null), mY3jR3.oZ7qYn()), (2 * f10) - 1.0f);
                    sFMiYa2.rJCQt16(1730471192);
                    objSgXstV7 = sFMiYa2.sgXstV();
                    if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                        objSgXstV7 = new Function1() { // from class: net.one97.storefront.view.viewholde.JQAVH
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$27$lambda$26((XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV7);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a2, false, (Function1) objSgXstV7, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR3.rjljd6i(), sFMiYa2, 54);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp2);
                    function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                    function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                    androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 11, null);
                    UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm);
                    function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                    function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                    androidx.compose.ui.JQAVH jqavhETQUrp2 = Wg91SLQ.eTQUrp(mY3jR2, null, false, 3, null);
                    UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(n1vNRFSd.aXYSYCVY(), mY3jR3.qLLw0g(), sFMiYa2, 6);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhETQUrp2);
                    function0EszJ2B0a4 = mY3jR4.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                    function2AXYSYCVY4 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E5, mY3jR4.osx7Pl0E());
                    O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                    sFMiYa2.rJCQt16(-123735400);
                    if (!TextUtils.isEmpty(recoTitle)) {
                        HTDmd.aXYSYCVY(recoTitle, Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.title_color_regular, null, customAction), false, 4, null)), SFComposeFlexKt.getNonScaledSp(12, sFMiYa2, 6), null, null, TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa2, 48, 3120, 120752);
                        sFMiYa2 = sFMiYa2;
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.rJCQt16(-123693815);
                    if (!TextUtils.isEmpty(reminderSubTitle)) {
                        androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16));
                        Intrinsics.checkNotNull(reminderSubTitle);
                        long nonScaledSp = SFComposeFlexKt.getNonScaledSp(12, sFMiYa2, 6);
                        if (item.getSubTitleColor() != null) {
                            jAXYSYCVY3 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.title_color_regular, item.getSubTitleColor(), customAction), false, 4, null));
                        } else {
                            jAXYSYCVY3 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.title_color_regular, item.getSubTitleColor(), customAction), false, 4, null));
                        }
                        SFMiYa sFMiYa4 = sFMiYa2;
                        HTDmd.aXYSYCVY(reminderSubTitle, jqavhRjljd6i, jAXYSYCVY3, nonScaledSp, null, null, TypeKt.getInterFont(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa4, 48, 3120, 120752);
                        sFMiYa2 = sFMiYa4;
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    sFMiYa2.rJCQt16(-1172831920);
                    if (item.getCta() != null || TextUtils.isEmpty(item.getCta().getLabel())) {
                        sFMiYa3 = sFMiYa2;
                    } else {
                        androidx.compose.ui.JQAVH jqavhRjljd6i2 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(60)), fxz8mb.GU39Hcg.qLLw0g(26));
                        SFPalette.BG bg3 = SFPalette.BG.CTA_BG_COLOR;
                        int i20 = R.color.white;
                        ItemCTA cta2 = item.getCta();
                        long jAXYSYCVY4 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg3, i20, cta2 != null ? cta2.getBgColor() : null, customAction), false, 4, null));
                        float f16 = 80;
                        androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhRjljd6i2, jAXYSYCVY4, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16)));
                        float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f14);
                        SFPalette.BORDER border2 = SFPalette.BORDER.CTA_BORDER_COLOR;
                        int i21 = R.color.color_00b9f5;
                        ItemCTA cta3 = item.getCta();
                        androidx.compose.ui.JQAVH jqavhQLLw0g2 = Db8eU7XV.qLLw0g(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhELbhX59K, fQLLw0g3, IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(border2, i21, cta3 != null ? cta3.getBorderColor() : null, customAction), false, 4, null)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16))), fxz8mb.GU39Hcg.qLLw0g(10), fxz8mb.GU39Hcg.qLLw0g(5));
                        UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.ivfTYNl(), false);
                        int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhQLLw0g2);
                        Function0 function0EszJ2B0a5 = mY3jR4.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a5);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        SFMiYa sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYa2);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn3, mY3jR4.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR4.dUI84());
                        Function2 function2AXYSYCVY5 = mY3jR4.aXYSYCVY();
                        if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                            sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                            sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E6, mY3jR4.osx7Pl0E());
                        sFMiYa2.rJCQt16(-1394945354);
                        Object objSgXstV8 = sFMiYa2.sgXstV();
                        if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                            objSgXstV8 = new Function1() { // from class: net.one97.storefront.view.viewholde.Lx1jI
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30((XR9Xco) obj);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV8);
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV8, 1, null);
                        ItemCTA cta4 = item.getCta();
                        if (cta4 != null && (label2 = cta4.getLabel()) != null) {
                            str4 = label2;
                        }
                        long nonScaledSp2 = SFComposeFlexKt.getNonScaledSp(10, sFMiYa2, 6);
                        SFPalette.TEXT text = SFPalette.TEXT.CTA_TEXT_COLOR;
                        int i22 = R.color.cta_color_regular;
                        ItemCTA cta5 = item.getCta();
                        sFMiYa3 = sFMiYa2;
                        HTDmd.aXYSYCVY(str4, jqavhZDWsfFRp3, IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(text, i22, cta5 != null ? cta5.getLabelTextColor() : null, customAction), false, 4, null)), nonScaledSp2, null, null, TypeKt.getInterFontMedium(), 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa3, 0, 3120, 120240);
                        sFMiYa3.dUI84();
                    }
                    sFMiYa3.uYRSwDm();
                    sFMiYa3.dUI84();
                } else {
                    sFMiYa3 = sFMiYa2;
                }
                sFMiYa3.uYRSwDm();
                sFMiYa3.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                z20 = z11;
            } else {
                sFMiYaMK94T.qLLw0g();
                z20 = z11;
                sFMiYa3 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholde.AAnYcst
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$35(this.njNibPNp, item, i10, f10, function3, z20, f11, customAction, i11, i12, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 24576;
        z11 = z10;
        if ((i12 & 32) != 0) {
            i13 |= 196608;
            f12 = f11;
        } else {
            f12 = f11;
            if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f12)) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i13 |= i14;
            }
        }
        if ((i12 & 64) != 0) {
            i13 |= 1572864;
        } else if ((i11 & 1572864) == 0) {
            if ((i11 & 2097152) == 0) {
                zANB31q = sFMiYaMK94T.mTWLV(customAction);
            } else {
                zANB31q = sFMiYaMK94T.aNB31q(customAction);
            }
            if (zANB31q) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i13 |= i15;
        }
        if ((i13 & 599187) == 599186) {
            if (i19 != 0) {
                z11 = false;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1902828521, i13, -1, "net.one97.storefront.view.viewholde.BillReminderComposeComponents.BillItem (BillReminderComposeComponents.kt:167)");
            }
            fxz8mb.GU39Hcg.yxejkub(f12);
            sFMiYaMK94T.rJCQt16(673820363);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            VVpVRy vVpVRy2 = (VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            item.getmName();
            if (!StringsKt.equals(item.getItemType(), SFConstants.RECCO_TYPE, true)) {
                layoutData = item.mLayout;
                if (layoutData != null) {
                    String str5 = layoutData.mLabel;
                }
            } else if (!StringUtils.isEmpty(item.getmTitle())) {
                item.getmTitle();
            }
            recoTitle = SFUtils.getRecoTitle(item.getmName(), item.getmTitle());
            String str6 = "";
            if (TextUtils.isEmpty(item.getReminderSubTitle())) {
                reminderSubTitle = item.getReminderSubTitle();
            } else {
                reminderSubTitle = "";
            }
            cta = item.getCta();
            if (cta != null) {
                label = null;
            } else {
                label = null;
            }
            if (TextUtils.isEmpty(recoTitle)) {
                str = recoTitle;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(reminderSubTitle)) {
                str2 = reminderSubTitle;
            } else {
                str2 = null;
            }
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str, str2, label}), ". ", null, null, 0, null, null, 62, null);
            if (f10 >= 0.5f) {
                z12 = true;
            } else {
                z12 = false;
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            i16 = R.color.color_F5F5F5;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            if (item.getLayout() != null) {
                jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, i16, null, customAction), false, 4, null));
            } else {
                jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, i16, null, customAction), false, 4, null));
            }
            f13 = 8;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR2, jAXYSYCVY, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13)));
            Kuh1mAB7 kuh1mAB7Osx7Pl0E2 = D4KLUvX.osx7Pl0E(true, 0.0f, IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_RIPPLE_COLOR, R.color.filter_gray_color, null, customAction), false, 4, null)), 2, null);
            sFMiYaMK94T.rJCQt16(673941820);
            i17 = i13 & 7168;
            if (i17 == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zANB31q5 = z13 | sFMiYaMK94T.aNB31q(item);
            i18 = i13 & 112;
            if (i18 == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zANB31q5 | z14;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z15) {
                objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.viewholde.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$17$lambda$16(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.viewholde.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$17$lambda$16(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function0 function2 = (Function0) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(673938717);
            if (i17 == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zANB31q6 = z16 | sFMiYaMK94T.aNB31q(item);
            if (i18 == 32) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = zANB31q6 | z17;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z18) {
                objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholde.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$19$lambda$18(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholde.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$19$lambda$18(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhEszJ2B0a3, vVpVRy2, kuh1mAB7Osx7Pl0E2, false, null, null, null, function2, null, (Function0) objSgXstV3, 188, null);
            float f17 = 1;
            float fQLLw0g4 = fxz8mb.GU39Hcg.qLLw0g(f17);
            if (item.getLayout() != null) {
                interfaceC0503RFQ3AA8 = null;
                z19 = false;
                jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, i16, null, customAction), false, 4, null));
            } else {
                interfaceC0503RFQ3AA8 = null;
                z19 = false;
                jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, i16, null, customAction), false, 4, null));
            }
            androidx.compose.ui.JQAVH jqavhETQUrp3 = Wg91SLQ.eTQUrp(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhOsx7Pl0E7, fQLLw0g4, jAXYSYCVY2, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), interfaceC0503RFQ3AA8, z19, 3, interfaceC0503RFQ3AA8);
            if (z11 != 0) {
                fQLLw0g = f11;
            } else {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(300);
            }
            float f18 = 6;
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = Db8eU7XV.qLLw0g(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavhETQUrp3, fQLLw0g), fxz8mb.GU39Hcg.qLLw0g(52)), fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(f18));
            sFMiYaMK94T.rJCQt16(674025148);
            zMTWLV = sFMiYaMK94T.mTWLV(strJoinToString$default);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholde.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$21$lambda$20(strJoinToString$default, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholde.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$21$lambda$20(strJoinToString$default, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g3, false, (Function1) objSgXstV4, 1, null);
            mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
            mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR4.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW2 = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1730337492);
            zANB31q2 = sFMiYaMK94T.aNB31q(item);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholde.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$23$lambda$22(item, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholde.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$23$lambda$22(item, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            Function1 function4 = (Function1) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(32));
            sFMiYaMK94T.rJCQt16(1730349656);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = new Function1() { // from class: net.one97.storefront.view.viewholde.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$25$lambda$24((XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhDUI85 = bv3FS.dUI84(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA2, false, (Function1) objSgXstV6, 1, null), mY3jR3.oZ7qYn());
            ComposableSingletons$BillReminderComposeComponentsKt composableSingletons$BillReminderComposeComponentsKt2 = ComposableSingletons$BillReminderComposeComponentsKt.INSTANCE;
            hicDZW2.mTWLV(function4, "", jqavhDUI85, composableSingletons$BillReminderComposeComponentsKt2.m2090getLambda1$storefront_release(), composableSingletons$BillReminderComposeComponentsKt2.m2091getLambda2$storefront_release(), null, null, 0.0f, null, null, sFMiYaMK94T, 27696, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 992);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.rJCQt16(1730468683);
            if (z12) {
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(bv3FS.dUI84(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(40), 0.0f, 0.0f, 0.0f, 14, null), mY3jR3.oZ7qYn()), (2 * f10) - 1.0f);
                sFMiYa2.rJCQt16(1730471192);
                objSgXstV7 = sFMiYa2.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = new Function1() { // from class: net.one97.storefront.view.viewholde.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$27$lambda$26((XR9Xco) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV7);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a4, false, (Function1) objSgXstV7, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd2.ivfTYNl(), mY3jR3.rjljd6i(), sFMiYa2, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp7 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp5);
                function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp7, mY3jR4.dUI84());
                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E9, mY3jR4.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 11, null);
                UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp8 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm2);
                function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn5, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp8, mY3jR4.dUI84());
                function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E10, mY3jR4.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhETQUrp4 = Wg91SLQ.eTQUrp(mY3jR2, null, false, 3, null);
                UvR31Td uvR31TdEszJ2B0a2 = VI3TfJlk.eszJ2B0a(n1vNRFSd2.aXYSYCVY(), mY3jR3.qLLw0g(), sFMiYa2, 6);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp9 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhETQUrp4);
                function0EszJ2B0a4 = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp9, mY3jR4.dUI84());
                function2AXYSYCVY4 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E11, mY3jR4.osx7Pl0E());
                O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
                sFMiYa2.rJCQt16(-123735400);
                if (!TextUtils.isEmpty(recoTitle)) {
                    HTDmd.aXYSYCVY(recoTitle, Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.title_color_regular, null, customAction), false, 4, null)), SFComposeFlexKt.getNonScaledSp(12, sFMiYa2, 6), null, null, TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa2, 48, 3120, 120752);
                    sFMiYa2 = sFMiYa2;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-123693815);
                if (!TextUtils.isEmpty(reminderSubTitle)) {
                    androidx.compose.ui.JQAVH jqavhRjljd6i3 = Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16));
                    Intrinsics.checkNotNull(reminderSubTitle);
                    long nonScaledSp3 = SFComposeFlexKt.getNonScaledSp(12, sFMiYa2, 6);
                    if (item.getSubTitleColor() != null) {
                        jAXYSYCVY3 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.title_color_regular, item.getSubTitleColor(), customAction), false, 4, null));
                    } else {
                        jAXYSYCVY3 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.title_color_regular, item.getSubTitleColor(), customAction), false, 4, null));
                    }
                    SFMiYa sFMiYa5 = sFMiYa2;
                    HTDmd.aXYSYCVY(reminderSubTitle, jqavhRjljd6i3, jAXYSYCVY3, nonScaledSp3, null, null, TypeKt.getInterFont(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa5, 48, 3120, 120752);
                    sFMiYa2 = sFMiYa5;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                sFMiYa2.rJCQt16(-1172831920);
                if (item.getCta() != null) {
                    sFMiYa3 = sFMiYa2;
                } else {
                    sFMiYa3 = sFMiYa2;
                }
                sFMiYa3.uYRSwDm();
                sFMiYa3.dUI84();
            } else {
                sFMiYa3 = sFMiYa2;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            z20 = z11;
        } else {
            if (i19 != 0) {
                z11 = false;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1902828521, i13, -1, "net.one97.storefront.view.viewholde.BillReminderComposeComponents.BillItem (BillReminderComposeComponents.kt:167)");
            }
            fxz8mb.GU39Hcg.yxejkub(f12);
            sFMiYaMK94T.rJCQt16(673820363);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            VVpVRy vVpVRy3 = (VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            item.getmName();
            if (!StringsKt.equals(item.getItemType(), SFConstants.RECCO_TYPE, true)) {
                layoutData = item.mLayout;
                if (layoutData != null) {
                    String str7 = layoutData.mLabel;
                }
            } else if (!StringUtils.isEmpty(item.getmTitle())) {
                item.getmTitle();
            }
            recoTitle = SFUtils.getRecoTitle(item.getmName(), item.getmTitle());
            String str8 = "";
            if (TextUtils.isEmpty(item.getReminderSubTitle())) {
                reminderSubTitle = item.getReminderSubTitle();
            } else {
                reminderSubTitle = "";
            }
            cta = item.getCta();
            if (cta != null) {
                label = null;
            } else {
                label = null;
            }
            if (TextUtils.isEmpty(recoTitle)) {
                str = recoTitle;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(reminderSubTitle)) {
                str2 = reminderSubTitle;
            } else {
                str2 = null;
            }
            strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{str, str2, label}), ". ", null, null, 0, null, null, 62, null);
            if (f10 >= 0.5f) {
                z12 = true;
            } else {
                z12 = false;
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            i16 = R.color.color_F5F5F5;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            if (item.getLayout() != null) {
                jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, i16, null, customAction), false, 4, null));
            } else {
                jAXYSYCVY = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, i16, null, customAction), false, 4, null));
            }
            f13 = 8;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR2, jAXYSYCVY, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13)));
            Kuh1mAB7 kuh1mAB7Osx7Pl0E3 = D4KLUvX.osx7Pl0E(true, 0.0f, IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_RIPPLE_COLOR, R.color.filter_gray_color, null, customAction), false, 4, null)), 2, null);
            sFMiYaMK94T.rJCQt16(673941820);
            i17 = i13 & 7168;
            if (i17 == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zANB31q7 = z13 | sFMiYaMK94T.aNB31q(item);
            i18 = i13 & 112;
            if (i18 == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = zANB31q7 | z14;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z15) {
                objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.viewholde.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$17$lambda$16(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function0() { // from class: net.one97.storefront.view.viewholde.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$17$lambda$16(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function0 function5 = (Function0) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(673938717);
            if (i17 == 2048) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zANB31q8 = z16 | sFMiYaMK94T.aNB31q(item);
            if (i18 == 32) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = zANB31q8 | z17;
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z18) {
                objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholde.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$19$lambda$18(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: net.one97.storefront.view.viewholde.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$19$lambda$18(function3, item, i10);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhEszJ2B0a5, vVpVRy3, kuh1mAB7Osx7Pl0E3, false, null, null, null, function5, null, (Function0) objSgXstV3, 188, null);
            float f19 = 1;
            float fQLLw0g5 = fxz8mb.GU39Hcg.qLLw0g(f19);
            if (item.getLayout() != null) {
                interfaceC0503RFQ3AA8 = null;
                z19 = false;
                jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, i16, null, customAction), false, 4, null));
            } else {
                interfaceC0503RFQ3AA8 = null;
                z19 = false;
                jAXYSYCVY2 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.ITEM_BORDER, i16, null, customAction), false, 4, null));
            }
            androidx.compose.ui.JQAVH jqavhETQUrp5 = Wg91SLQ.eTQUrp(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhOsx7Pl0E12, fQLLw0g5, jAXYSYCVY2, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), interfaceC0503RFQ3AA8, z19, 3, interfaceC0503RFQ3AA8);
            if (z11 != 0) {
                fQLLw0g = f11;
            } else {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(300);
            }
            float f110 = 6;
            androidx.compose.ui.JQAVH jqavhQLLw0g4 = Db8eU7XV.qLLw0g(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(jqavhETQUrp5, fQLLw0g), fxz8mb.GU39Hcg.qLLw0g(52)), fxz8mb.GU39Hcg.qLLw0g(f110), fxz8mb.GU39Hcg.qLLw0g(f110));
            sFMiYaMK94T.rJCQt16(674025148);
            zMTWLV = sFMiYaMK94T.mTWLV(strJoinToString$default);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholde.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$21$lambda$20(strJoinToString$default, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholde.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$21$lambda$20(strJoinToString$default, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQLLw0g4, false, (Function1) objSgXstV4, 1, null);
            mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
            mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR4.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW3 = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1730337492);
            zANB31q2 = sFMiYaMK94T.aNB31q(item);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zANB31q2) {
                objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholde.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$23$lambda$22(item, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: net.one97.storefront.view.viewholde.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$23$lambda$22(item, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            Function1 function6 = (Function1) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(32));
            sFMiYaMK94T.rJCQt16(1730349656);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = new Function1() { // from class: net.one97.storefront.view.viewholde.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$25$lambda$24((XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhDUI86 = bv3FS.dUI84(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhJAM6dcNA3, false, (Function1) objSgXstV6, 1, null), mY3jR3.oZ7qYn());
            ComposableSingletons$BillReminderComposeComponentsKt composableSingletons$BillReminderComposeComponentsKt3 = ComposableSingletons$BillReminderComposeComponentsKt.INSTANCE;
            hicDZW3.mTWLV(function6, "", jqavhDUI86, composableSingletons$BillReminderComposeComponentsKt3.m2090getLambda1$storefront_release(), composableSingletons$BillReminderComposeComponentsKt3.m2091getLambda2$storefront_release(), null, null, 0.0f, null, null, sFMiYaMK94T, 27696, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY, 992);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.rJCQt16(1730468683);
            if (z12) {
                androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(bv3FS.dUI84(Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(40), 0.0f, 0.0f, 0.0f, 14, null), mY3jR3.oZ7qYn()), (2 * f10) - 1.0f);
                sFMiYa2.rJCQt16(1730471192);
                objSgXstV7 = sFMiYa2.sgXstV();
                if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = new Function1() { // from class: net.one97.storefront.view.viewholde.JQAVH
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$34$lambda$27$lambda$26((XR9Xco) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV7);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a6, false, (Function1) objSgXstV7, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(n1vNRFSd3.ivfTYNl(), mY3jR3.rjljd6i(), sFMiYa2, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp11 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp7);
                function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR4.dUI84());
                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR4.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhUYRSwDm3 = Db8eU7XV.uYRSwDm(CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 11, null);
                UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp12 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm3);
                function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn7, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp12, mY3jR4.dUI84());
                function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR4.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhETQUrp6 = Wg91SLQ.eTQUrp(mY3jR2, null, false, 3, null);
                UvR31Td uvR31TdEszJ2B0a3 = VI3TfJlk.eszJ2B0a(n1vNRFSd3.aXYSYCVY(), mY3jR3.qLLw0g(), sFMiYa2, 6);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp13 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhETQUrp6);
                function0EszJ2B0a4 = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a3, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp13, mY3jR4.dUI84());
                function2AXYSYCVY4 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E16, mY3jR4.osx7Pl0E());
                O5Z56VT6 o5z56vt8 = O5Z56VT6.eszJ2B0a;
                sFMiYa2.rJCQt16(-123735400);
                if (!TextUtils.isEmpty(recoTitle)) {
                    HTDmd.aXYSYCVY(recoTitle, Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.title_color_regular, null, customAction), false, 4, null)), SFComposeFlexKt.getNonScaledSp(12, sFMiYa2, 6), null, null, TypeKt.getInterFontMedium(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa2, 48, 3120, 120752);
                    sFMiYa2 = sFMiYa2;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-123693815);
                if (!TextUtils.isEmpty(reminderSubTitle)) {
                    androidx.compose.ui.JQAVH jqavhRjljd6i4 = Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16));
                    Intrinsics.checkNotNull(reminderSubTitle);
                    long nonScaledSp4 = SFComposeFlexKt.getNonScaledSp(12, sFMiYa2, 6);
                    if (item.getSubTitleColor() != null) {
                        jAXYSYCVY3 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.title_color_regular, item.getSubTitleColor(), customAction), false, 4, null));
                    } else {
                        jAXYSYCVY3 = IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.title_color_regular, item.getSubTitleColor(), customAction), false, 4, null));
                    }
                    SFMiYa sFMiYa6 = sFMiYa2;
                    HTDmd.aXYSYCVY(reminderSubTitle, jqavhRjljd6i4, jAXYSYCVY3, nonScaledSp4, null, null, TypeKt.getInterFont(), 0L, null, null, 0L, AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa6, 48, 3120, 120752);
                    sFMiYa2 = sFMiYa6;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                sFMiYa2.rJCQt16(-1172831920);
                if (item.getCta() != null) {
                    sFMiYa3 = sFMiYa2;
                } else {
                    sFMiYa3 = sFMiYa2;
                }
                sFMiYa3.uYRSwDm();
                sFMiYa3.dUI84();
            } else {
                sFMiYa3 = sFMiYa2;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            z20 = z11;
        }
        oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholde.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BillReminderComposeComponents.BillItem_PfoAEA0$lambda$35(this.njNibPNp, item, i10, f10, function3, z20, f11, customAction, i11, i12, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillItem_PfoAEA0$lambda$17$lambda$16(Function3 function3, Item item, int i10) {
        function3.invoke(item, Integer.valueOf(i10), "long");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillItem_PfoAEA0$lambda$19$lambda$18(Function3 function3, Item item, int i10) {
        function3.invoke(item, Integer.valueOf(i10), SFConstants.CLICK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillItem_PfoAEA0$lambda$21$lambda$20(String str, XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR BillItem_PfoAEA0$lambda$34$lambda$23$lambda$22(Item item, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(it2);
        int i10 = R.dimen.dimen_32dp;
        return com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a.nZaGFW(i10, i10), item.getmImageUrl(), null, 2, null).pwNLHN6(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillItem_PfoAEA0$lambda$34$lambda$25$lambda$24(XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillItem_PfoAEA0$lambda$34$lambda$27$lambda$26(XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillItem_PfoAEA0$lambda$34$lambda$33$lambda$32$lambda$31$lambda$30(XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillItem_PfoAEA0$lambda$35(BillReminderComposeComponents billReminderComposeComponents, Item item, int i10, float f10, Function3 function3, boolean z10, float f11, CustomAction customAction, int i11, int i12, SFMiYa sFMiYa, int i13) {
        billReminderComposeComponents.m2088BillItemPfoAEA0(item, i10, f10, function3, z10, f11, customAction, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillReminderContent$lambda$10$lambda$9(final UhFXwfhx uhFXwfhx, final Function3 function3, final CustomAction customAction, final FjjWA4N fjjWA4N, LksRT6 LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LksRT6.ivfTYNl(LazyRow, uhFXwfhx.size(), null, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1338286687, true, new Function4<androidx.compose.foundation.lazy.RFQ3AA8, Integer, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholde.BillReminderComposeComponents$BillReminderContent$2$1$1
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, Integer num, SFMiYa sFMiYa, Integer num2) {
                invoke(rfq3aa8, num.intValue(), sFMiYa, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 items, final int i10, SFMiYa sFMiYa, int i11) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i11 & 48) == 0) {
                    i11 |= sFMiYa.n84TFkA9(i10) ? 32 : 16;
                }
                if ((i11 & 145) == 144 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1338286687, i11, -1, "net.one97.storefront.view.viewholde.BillReminderComposeComponents.BillReminderContent.<anonymous>.<anonymous>.<anonymous> (BillReminderComposeComponents.kt:134)");
                }
                Function3<Item, Integer, String, Unit> function4 = function3;
                Object obj = uhFXwfhx.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                function4.invoke((Item) obj, Integer.valueOf(i10), SFConstants.GA);
                androidx.compose.runtime.HTDmd hTDmdZDWsfFRp = D4KLUvX.zDWsfFRp().zDWsfFRp(SFComposeFlexKt.MyRippleConfiguration("v1", customAction, sFMiYa, (CustomAction.$stable << 3) | 6));
                final UhFXwfhx uhFXwfhx2 = uhFXwfhx;
                final Function3<Item, Integer, String, Unit> function5 = function3;
                final CustomAction customAction2 = customAction;
                final FjjWA4N fjjWA4N2 = fjjWA4N;
                androidx.compose.runtime.LksRT6.eszJ2B0a(hTDmdZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(920732257, true, new Function2<SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholde.BillReminderComposeComponents$BillReminderContent$2$1$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(SFMiYa sFMiYa2, Integer num) {
                        invoke(sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(SFMiYa sFMiYa2, int i12) {
                        if ((i12 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                            sFMiYa2.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(920732257, i12, -1, "net.one97.storefront.view.viewholde.BillReminderComposeComponents.BillReminderContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BillReminderComposeComponents.kt:143)");
                        }
                        BillReminderComposeComponents billReminderComposeComponents = BillReminderComposeComponents.INSTANCE;
                        Object obj2 = uhFXwfhx2.get(i10);
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        billReminderComposeComponents.m2088BillItemPfoAEA0((Item) obj2, i10, 1.0f, function5, uhFXwfhx2.size() == 1, fxz8mb.GU39Hcg.qLLw0g(BillReminderComposeComponents.BillReminderContent$lambda$4(fjjWA4N2) - fxz8mb.GU39Hcg.qLLw0g(32)), customAction2, sFMiYa2, (CustomAction.$stable << 18) | 12583296, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYa, 54), sFMiYa, androidx.compose.runtime.HTDmd.rjljd6i | 48);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
        }), 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillReminderContent$lambda$11(BillReminderComposeComponents billReminderComposeComponents, UhFXwfhx uhFXwfhx, View view, boolean z10, CustomAction customAction, Function3 function3, int i10, SFMiYa sFMiYa, int i11) {
        billReminderComposeComponents.BillReminderContent(uhFXwfhx, view, z10, customAction, function3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float BillReminderContent$lambda$4(FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    private static final void BillReminderContent$lambda$5(FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BillReminderContent$lambda$8$lambda$7(fxz8mb.LNd998w lNd998w, FjjWA4N fjjWA4N, Jg4Z0Io9 coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        BillReminderContent$lambda$5(fjjWA4N, lNd998w.n84TFkA9(NUIvmoc.dUI84(coordinates.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public final void BillReminderContent(final UhFXwfhx items, final View subView, final boolean z10, final CustomAction customAction, final Function3<? super Item, ? super Integer, ? super String, Unit> onItemClick, SFMiYa sFMiYa, final int i10) {
        int i11;
        SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(subView, "subView");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1930086602);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(items) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(subView) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? sFMiYaMK94T.mTWLV(customAction) : sFMiYaMK94T.aNB31q(customAction) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onItemClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1930086602, i11, -1, "net.one97.storefront.view.viewholde.BillReminderComposeComponents.BillReminderContent (BillReminderComposeComponents.kt:78)");
            }
            subView.getStateMap().containsKey(SFConstants.REMINDER_ANIMAITON_PLAYED);
            sFMiYaMK94T.rJCQt16(1374500216);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1374556311);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
            androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(100));
            sFMiYaMK94T.rJCQt16(1374562653);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.storefront.view.viewholde.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillReminderContent$lambda$8$lambda$7(lNd998w, fjjWA4N, (Jg4Z0Io9) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = AL02fFI.eszJ2B0a(jqavhRjljd6i, (Function1) objSgXstV3);
            float f10 = 8;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bYxejkub = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.yxejkub(fxz8mb.GU39Hcg.qLLw0g(f10));
            Q5YIo q5YIoIvfTYNl = Db8eU7XV.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null);
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
            sFMiYaMK94T.rJCQt16(1374575450);
            boolean zANB31q = ((i11 & 57344) == 16384) | sFMiYaMK94T.aNB31q(items) | ((i11 & 7168) == 2048 || ((i11 & 4096) != 0 && sFMiYaMK94T.aNB31q(customAction)));
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.storefront.view.viewholde.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BillReminderComposeComponents.BillReminderContent$lambda$10$lambda$9(items, onItemClick, customAction, fjjWA4N, (LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhEszJ2B0a, null, q5YIoIvfTYNl, false, xbU7bYxejkub, interfaceC0503RFQ3AA8Rjljd6i, null, false, (Function1) objSgXstV4, sFMiYa2, 221568, 202);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholde.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BillReminderComposeComponents.BillReminderContent$lambda$11(this.njNibPNp, items, subView, z10, customAction, onItemClick, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
