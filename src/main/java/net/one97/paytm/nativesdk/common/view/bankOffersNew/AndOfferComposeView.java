package net.one97.paytm.nativesdk.common.view.bankOffersNew;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.foundation.layout.ANa7XE;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.IvVqPzQ;
import androidx.compose.foundation.layout.Q5YIo;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.foundation.lazy.AliKj1I;
import androidx.compose.foundation.lazy.LksRT6;
import androidx.compose.foundation.lazy.PGzD6265;
import androidx.compose.material.FsJiNjAN;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.FtzTzIH2;
import androidx.compose.ui.text.font.ZKBAd;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.model.PaymentOffer;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.bankOffersNew.model.BankOffersListChildItem;
import net.one97.paytm.nativesdk.common.view.bankOffersNew.model.OfferDetails;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J=\u0010\u0015\u001a\u00020\f*\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\nH\u0003¢\u0006\u0004\b!\u0010 J\u001f\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\nH\u0003¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b(\u0010)JK\u0010*\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0007¢\u0006\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010.¨\u00061²\u0006\u000e\u00100\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/AndOfferComposeView;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/BankOffersListChildItem;", "bankOffersList", "Lkotlin/Function0;", "", "isSheetExpanded", "", "onExpandSheet", "onDismiss", "Landroid/view/View;", "createBankOffersView", "(Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Landroid/view/View;", "Header", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "Landroidx/compose/foundation/layout/NUIvmoc;", "BankOffersList", "(Landroidx/compose/foundation/layout/NUIvmoc;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;I)V", "section", "SectionCard", "(Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/BankOffersListChildItem;Landroidx/compose/runtime/SFMiYa;I)V", "Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/OfferDetails;", SDKConstants.KEY_OFFER_DETAILS, "OfferList", "(Ljava/util/List;Landroidx/compose/runtime/SFMiYa;I)V", "isLast", "OfferItem", "(Lnet/one97/paytm/nativesdk/common/view/bankOffersNew/model/OfferDetails;ZLandroidx/compose/runtime/SFMiYa;I)V", "EmiOfferItem", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;", "paymentOffer", "IndividualEmiOfferItem", "(Lnet/one97/paytm/nativesdk/common/model/PaymentOffer;ZLandroidx/compose/runtime/SFMiYa;I)V", "", "url", "BankLogoImage", "(Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "BankOffersScreen", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/SFMiYa;II)V", "Lfxz8mb/GU39Hcg;", "BankLogoOuterSize", "F", "BankLogoInnerSize", "isExpanded", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndOfferComposeView {
    public static final int $stable = 0;
    public static final AndOfferComposeView INSTANCE = new AndOfferComposeView();
    private static final float BankLogoOuterSize = fxz8mb.GU39Hcg.qLLw0g(36);
    private static final float BankLogoInnerSize = fxz8mb.GU39Hcg.qLLw0g(30);

    private AndOfferComposeView() {
    }

    private final void BankLogoImage(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-661151405);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-661151405, i11, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankLogoImage (AndOfferComposeView.kt:434)");
            }
            final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            SafeColors safeColors = SafeColors.INSTANCE;
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.borderNeutralMedium, R.color.pg_border_neutral_medium, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR, BankLogoOuterSize), r11p5ikb.GU39Hcg.oZ7qYn()), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(1), jM1963colorwmQWz5c, r11p5ikb.GU39Hcg.oZ7qYn());
            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-959756594);
            if (str != null && !StringsKt.isBlank(str)) {
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR, BankLogoInnerSize);
                sFMiYaMK94T.rJCQt16(-959754200);
                boolean zANB31q = sFMiYaMK94T.aNB31q(context);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.MY3jR
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AndOfferComposeView.BankLogoImage$lambda$52$lambda$49$lambda$48(context, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-959747732);
                boolean zANB31q2 = sFMiYaMK94T.aNB31q(context) | ((i11 & 14) == 4);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.Bv3FS
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AndOfferComposeView.BankLogoImage$lambda$52$lambda$51$lambda$50(context, str, (ImageView) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavhJAM6dcNA, (Function1) objSgXstV2, sFMiYaMK94T, 48, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.VI3TfJlk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AndOfferComposeView.BankLogoImage$lambda$53(this.njNibPNp, str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView BankLogoImage$lambda$52$lambda$49$lambda$48(Context context, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankLogoImage$lambda$52$lambda$51$lambda$50(Context context, String str, ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context), str, null, 2, null), imageView, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankLogoImage$lambda$53(AndOfferComposeView andOfferComposeView, String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.BankLogoImage(str, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void BankOffersList(final androidx.compose.foundation.layout.NUIvmoc nUIvmoc, final List<BankOffersListChildItem> list, final Function0<Boolean> function0, final Function0<Unit> function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.foundation.layout.NUIvmoc nUIvmoc2;
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1660334153);
        if ((i10 & 6) == 0) {
            nUIvmoc2 = nUIvmoc;
            i11 = (sFMiYaMK94T.mTWLV(nUIvmoc2) ? 4 : 2) | i10;
        } else {
            nUIvmoc2 = nUIvmoc;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(list) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1660334153, i11, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankOffersList (AndOfferComposeView.kt:152)");
            }
            final PGzD6265 pGzD6265ELbhX59K = AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            androidx.compose.ui.input.nestedscroll.MY3jR mY3jROZ7qYn = FtzTzIH2.oZ7qYn(null, sFMiYaMK94T, 0, 1);
            sFMiYaMK94T.rJCQt16(-433158833);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.compose.ui.input.nestedscroll.MY3jR() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView$BankOffersList$customConnection$1$1
                    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
                    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
                    public /* bridge */ /* synthetic */ Object mo76onPostFlingRZ2iAVY(long j10, long j11, Continuation continuation) {
                        return super.mo76onPostFlingRZ2iAVY(j10, j11, continuation);
                    }

                    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
                    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
                    public /* bridge */ /* synthetic */ long mo77onPostScrollDzOQY0M(long j10, long j11, int i12) {
                        return super.mo77onPostScrollDzOQY0M(j10, j11, i12);
                    }

                    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
                    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
                    public /* bridge */ /* synthetic */ Object mo164onPreFlingQWom1Mo(long j10, Continuation continuation) {
                        return super.mo164onPreFlingQWom1Mo(j10, continuation);
                    }

                    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
                    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
                    public long mo96onPreScrollOzD1aCk(long available, int source) {
                        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(available);
                        if (fUYRSwDm >= 0.0f || function0.invoke().booleanValue()) {
                            return (fUYRSwDm <= 0.0f || pGzD6265ELbhX59K.ivfTYNl()) ? fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K() : fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
                        }
                        function1.invoke();
                        return available;
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.ui.input.nestedscroll.RFQ3AA8.aXYSYCVY(androidx.compose.ui.input.nestedscroll.RFQ3AA8.aXYSYCVY(androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(nUIvmoc2, Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 1.0f, false, 2, null), (AndOfferComposeView$BankOffersList$customConnection$1$1) objSgXstV, null, 2, null), mY3jROZ7qYn, null, 2, null);
            int i12 = R.dimen.dimen_16dp;
            float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0);
            int i13 = R.dimen.dimen_10dp;
            Q5YIo q5YIoZDWsfFRp = Db8eU7XV.zDWsfFRp(fEszJ2B0a, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0) + IvVqPzQ.ivfTYNl(androidx.compose.foundation.layout.FtzTzIH2.eLbhX59K(ANa7XE.eszJ2B0a, sFMiYaMK94T, 6), sFMiYaMK94T, 0).aXYSYCVY()));
            sFMiYaMK94T.rJCQt16(-433116859);
            boolean zANB31q = sFMiYaMK94T.aNB31q(list);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.XR9Xco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AndOfferComposeView.BankOffersList$lambda$17$lambda$16(list, (LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhAXYSYCVY, pGzD6265ELbhX59K, q5YIoZDWsfFRp, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa2, 0, 248);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AndOfferComposeView.BankOffersList$lambda$18(this.njNibPNp, nUIvmoc, list, function0, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOffersList$lambda$17$lambda$16(final List list, LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function2 function2 = new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.Gyx10a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AndOfferComposeView.BankOffersList$lambda$17$lambda$16$lambda$14(((Integer) obj).intValue(), (BankOffersListChildItem) obj2);
            }
        };
        LazyColumn.rjljd6i(list.size(), new Function1<Integer, Object>() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView$BankOffersList$lambda$17$lambda$16$$inlined$itemsIndexed$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i10) {
                return function2.invoke(Integer.valueOf(i10), list.get(i10));
            }
        }, new Function1<Integer, Object>() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView$BankOffersList$lambda$17$lambda$16$$inlined$itemsIndexed$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i10) {
                list.get(i10);
                return null;
            }
        }, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new Function4<androidx.compose.foundation.lazy.RFQ3AA8, Integer, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView$BankOffersList$lambda$17$lambda$16$$inlined$itemsIndexed$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, Integer num, androidx.compose.runtime.SFMiYa sFMiYa, Integer num2) {
                invoke(rfq3aa8, num.intValue(), sFMiYa, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
                int i12;
                if ((i11 & 6) == 0) {
                    i12 = (sFMiYa.mTWLV(rfq3aa8) ? 4 : 2) | i11;
                } else {
                    i12 = i11;
                }
                if ((i11 & 48) == 0) {
                    i12 |= sFMiYa.n84TFkA9(i10) ? 32 : 16;
                }
                if ((i12 & 147) == 146 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                BankOffersListChildItem bankOffersListChildItem = (BankOffersListChildItem) list.get(i10);
                sFMiYa.rJCQt16(1995819906);
                AndOfferComposeView.INSTANCE.SectionCard(bankOffersListChildItem, sFMiYa, 48);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_20dp, sFMiYa, 0)), sFMiYa, 0);
                sFMiYa.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object BankOffersList$lambda$17$lambda$16$lambda$14(int i10, BankOffersListChildItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getPaymodeTitle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOffersList$lambda$18(AndOfferComposeView andOfferComposeView, androidx.compose.foundation.layout.NUIvmoc nUIvmoc, List list, Function0 function0, Function0 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.BankOffersList(nUIvmoc, list, function0, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean BankOffersScreen$lambda$4$lambda$3() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankOffersScreen$lambda$8(AndOfferComposeView andOfferComposeView, List list, Function0 function0, Function0 function1, Function0 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        andOfferComposeView.BankOffersScreen(list, function0, function1, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    private final void EmiOfferItem(final OfferDetails offerDetails, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1608009848);
        int i11 = (i10 & 6) == 0 ? (sFMiYaMK94T.aNB31q(offerDetails) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1608009848, i11, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.EmiOfferItem (AndOfferComposeView.kt:307)");
            }
            List<PaymentOffer> additionalBankOffers = offerDetails.getAdditionalBankOffers();
            if (additionalBankOffers == null) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AndOfferComposeView.EmiOfferItem$lambda$31(this.njNibPNp, offerDetails, z10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            sFMiYaMK94T.rJCQt16(756878502);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            float f10 = EmiOfferItem$lambda$33(fjjWA4N) ? 180.0f : 0.0f;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            int i12 = R.dimen.dimen_16dp;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(jqavhOZ7qYn, 0.0f, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(-1908033441);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AndOfferComposeView.EmiOfferItem$lambda$41$lambda$36$lambda$35(fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhOZ7qYn2, false, null, null, (Function0) objSgXstV2, 7, null);
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR3.q1ORKN(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            INSTANCE.BankLogoImage(offerDetails.getBankLogo(), sFMiYaMK94T, 48);
            int i13 = R.dimen.dimen_12dp;
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR2, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null);
            UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            String benefitText = offerDetails.getBenefitText();
            if (benefitText == null) {
                benefitText = "";
            }
            SafeColors safeColors = SafeColors.INSTANCE;
            HTDmd.aXYSYCVY(benefitText, null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(14), null, ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131026);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(R.string.pg_multi_offer_offer_count, new Object[]{String.valueOf(additionalBankOffers.size())}, sFMiYaMK94T, 0), null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_keyboard_arrow_down_28, sFMiYaMK94T, 0), null, androidx.compose.ui.draw.Gyx10a.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR2, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_20dp, sFMiYaMK94T, 0)), f10), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.iconNeutralMedium, R.color.pg_icon_neutral_medium, sFMiYaMK94T, 384), sFMiYaMK94T, 48, 0);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(-1907981168);
            if (EmiOfferItem$lambda$33(fjjWA4N)) {
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(8))), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), 0.0f, 2, null);
                UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
                int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                Function0 function0EszJ2B0a4 = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a3, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                Function2 function2AXYSYCVY4 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                sFMiYaMK94T.rJCQt16(-65917749);
                int i14 = 0;
                for (Object obj : additionalBankOffers) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    INSTANCE.IndividualEmiOfferItem((PaymentOffer) obj, i14 == CollectionsKt.getLastIndex(additionalBankOffers), sFMiYaMK94T, 384);
                    i14 = i15;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1907957988);
            if (!z10 && !EmiOfferItem$lambda$33(fjjWA4N)) {
                androidx.compose.material.LksRT6.eszJ2B0a(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(BankLogoOuterSize + yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYaMK94T, 0)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_8dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 12, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.borderNeutralWeak, R.color.pg_border_neutral_weak, sFMiYaMK94T, 384), fxz8mb.GU39Hcg.qLLw0g(1), 0.0f, sFMiYaMK94T, 384, 8);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AndOfferComposeView.EmiOfferItem$lambda$42(this.njNibPNp, offerDetails, z10, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmiOfferItem$lambda$31(AndOfferComposeView andOfferComposeView, OfferDetails offerDetails, boolean z10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.EmiOfferItem(offerDetails, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private static final boolean EmiOfferItem$lambda$33(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    private static final void EmiOfferItem$lambda$34(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmiOfferItem$lambda$41$lambda$36$lambda$35(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        EmiOfferItem$lambda$34(fjjWA4N, !EmiOfferItem$lambda$33(fjjWA4N));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmiOfferItem$lambda$42(AndOfferComposeView andOfferComposeView, OfferDetails offerDetails, boolean z10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.EmiOfferItem(offerDetails, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void Header(final Function0<Unit> function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1519519035);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1519519035, i11, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.Header (AndOfferComposeView.kt:116)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_8dp, sFMiYaMK94T, 0);
            int i12 = R.dimen.dimen_10dp;
            androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(jqavhOZ7qYn, fEszJ2B0a, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0));
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(R.string.pg_native_bank_offers, sFMiYaMK94T, 0);
            SafeColors safeColors = SafeColors.INSTANCE;
            boolean z10 = true;
            int i13 = i11;
            HTDmd.aXYSYCVY(strAXYSYCVY, Db8eU7XV.uYRSwDm(CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), 0.0f, 0.0f, 0.0f, 14, null), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(21), null, ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131024);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_dismiss, sFMiYaMK94T, 0);
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(R.string.pg_close_screen, sFMiYaMK94T, 0);
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.iconNeutralMedium, R.color.pg_icon_neutral_medium, sFMiYaMK94T, 384);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_52dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-208300847);
            if ((i13 & 14) != 4) {
                z10 = false;
            }
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.NUIvmoc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AndOfferComposeView.Header$lambda$11$lambda$10$lambda$9(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            FsJiNjAN.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY2, Db8eU7XV.zPJpxWz(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA, false, null, null, (Function0) objSgXstV, 7, null), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0)), jM1963colorwmQWz5c, sFMiYaMK94T, 0, 0);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AndOfferComposeView.Header$lambda$12(this.njNibPNp, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$11$lambda$10$lambda$9(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Header$lambda$12(AndOfferComposeView andOfferComposeView, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.Header(function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void IndividualEmiOfferItem(PaymentOffer paymentOffer, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        String titleRegional;
        String offerDescription;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i12;
        final PaymentOffer paymentOffer2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2106948993);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.aNB31q(paymentOffer) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            paymentOffer2 = paymentOffer;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2106948993, i11, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.IndividualEmiOfferItem (AndOfferComposeView.kt:384)");
            }
            final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            int i13 = R.dimen.dimen_5dp;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(jqavhOZ7qYn, 0.0f, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            PaymentOffer.Offer offer = paymentOffer.getOffer();
            if (offer == null || (titleRegional = offer.getTitleRegional()) == null) {
                titleRegional = "";
            }
            SafeColors safeColors = SafeColors.INSTANCE;
            HTDmd.aXYSYCVY(titleRegional, null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(15), null, ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131026);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            PaymentOffer.Offer offer2 = paymentOffer.getOffer();
            if (offer2 == null || (offerDescription = offer2.getOfferDescription()) == null) {
                offerDescription = "";
            }
            HTDmd.aXYSYCVY(offerDescription, null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
            androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
            sFMiYa3.rJCQt16(-386999603);
            String termsUrl = paymentOffer.getTermsUrl();
            if (termsUrl == null || termsUrl.length() == 0) {
                mY3jR = mY3jR2;
                i12 = 384;
                paymentOffer2 = paymentOffer;
            } else {
                String termTitle = paymentOffer.getTermTitle();
                sFMiYa3.rJCQt16(-386997217);
                if (termTitle == null) {
                    termTitle = yse280u.JQAVH.aXYSYCVY(R.string.pg_native_offer_tnc, sFMiYa3, 0);
                }
                sFMiYa3.uYRSwDm();
                long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium, sFMiYa3, 384);
                long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(14);
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, yse280u.XbU7b.eszJ2B0a(i13, sFMiYa3, 0), 0.0f, 0.0f, 13, null);
                mY3jR = mY3jR2;
                sFMiYa3.rJCQt16(-386984259);
                paymentOffer2 = paymentOffer;
                boolean zANB31q = sFMiYa3.aNB31q(paymentOffer2) | sFMiYa3.aNB31q(context);
                Object objSgXstV = sFMiYa3.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.GU39Hcg
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AndOfferComposeView.IndividualEmiOfferItem$lambda$45$lambda$44$lambda$43(paymentOffer2, context);
                        }
                    };
                    sFMiYa3.z3luKc(objSgXstV);
                }
                sFMiYa3.uYRSwDm();
                i12 = 384;
                HTDmd.aXYSYCVY(termTitle, androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhUYRSwDm2, false, null, null, (Function0) objSgXstV, 7, null), jM1963colorwmQWz5c, jRjljd6i, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa3, 3072, 0, 131056);
                sFMiYa3 = sFMiYa3;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.rJCQt16(-386975532);
            if (!z10) {
                androidx.compose.material.LksRT6.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR, 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_12dp, sFMiYa3, 0), 0.0f, 0.0f, 13, null), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.borderNeutralWeak, R.color.pg_border_neutral_weak, sFMiYa3, i12), fxz8mb.GU39Hcg.qLLw0g(1), 0.0f, sFMiYa3, 384, 8);
            }
            sFMiYa2 = sFMiYa3;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AndOfferComposeView.IndividualEmiOfferItem$lambda$46(this.njNibPNp, paymentOffer2, z10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndividualEmiOfferItem$lambda$45$lambda$44$lambda$43(PaymentOffer paymentOffer, Context context) {
        SDKUtility.openTermsAndConditionBottomSheet(paymentOffer.getTermsUrl(), context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IndividualEmiOfferItem$lambda$46(AndOfferComposeView andOfferComposeView, PaymentOffer paymentOffer, boolean z10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.IndividualEmiOfferItem(paymentOffer, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void OfferItem(final OfferDetails offerDetails, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        int i13;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1942942051);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.aNB31q(offerDetails) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1942942051, i11, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.OfferItem (AndOfferComposeView.kt:243)");
            }
            final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_10dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null);
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR4.q1ORKN(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            INSTANCE.BankLogoImage(offerDetails.getBankLogo(), sFMiYaMK94T, 48);
            int i14 = R.dimen.dimen_12dp;
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR3, yse280u.XbU7b.eszJ2B0a(i14, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 1.0f, false, 2, null);
            UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(-734457329);
            String benefitText = offerDetails.getBenefitText();
            if (benefitText == null || benefitText.length() == 0) {
                i12 = 0;
                mY3jR = mY3jR3;
            } else {
                String benefitText2 = offerDetails.getBenefitText();
                if (benefitText2 == null) {
                    benefitText2 = "";
                }
                mY3jR = mY3jR3;
                i12 = 0;
                HTDmd.aXYSYCVY(benefitText2, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(14), null, ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131026);
                sFMiYaMK94T = sFMiYaMK94T;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-734443515);
            String offerDescription = offerDetails.getOfferDescription();
            if (offerDescription != null && offerDescription.length() != 0) {
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, i12)), sFMiYaMK94T, i12);
                String offerDescription2 = offerDetails.getOfferDescription();
                if (offerDescription2 == null) {
                    offerDescription2 = "";
                }
                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(offerDescription2, null, SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralMedium, R.color.pg_text_neutral_medium, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa3, 3072, 0, 131058);
                sFMiYaMK94T = sFMiYa3;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-734427595);
            String offerTncUrl = offerDetails.getOfferTncUrl();
            if (offerTncUrl == null || offerTncUrl.length() == 0) {
                mY3jR2 = mY3jR;
                i13 = 384;
            } else {
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, i12)), sFMiYaMK94T, i12);
                String offerTncTitle = offerDetails.getOfferTncTitle();
                sFMiYaMK94T.rJCQt16(-734421467);
                if (offerTncTitle == null) {
                    offerTncTitle = yse280u.JQAVH.aXYSYCVY(R.string.pg_native_offer_tnc, sFMiYaMK94T, i12);
                }
                sFMiYaMK94T.uYRSwDm();
                long jM1963colorwmQWz5c = SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryMedium, R.color.pg_text_primary_medium, sFMiYaMK94T, 384);
                long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(12);
                sFMiYaMK94T.rJCQt16(-734409694);
                boolean zANB31q = sFMiYaMK94T.aNB31q(offerDetails) | sFMiYaMK94T.aNB31q(context);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.XbU7b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AndOfferComposeView.OfferItem$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(offerDetails, context);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                Function0 function0 = (Function0) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH.MY3jR mY3jR6 = mY3jR;
                mY3jR2 = mY3jR6;
                androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
                i13 = 384;
                HTDmd.aXYSYCVY(offerTncTitle, androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR6, false, null, null, function0, 7, null), jM1963colorwmQWz5c, jRjljd6i, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa4, 3072, 0, 131056);
                sFMiYaMK94T = sFMiYa4;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(853361826);
            if (!z10) {
                androidx.compose.material.LksRT6.eszJ2B0a(Db8eU7XV.uYRSwDm(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(BankLogoOuterSize + yse280u.XbU7b.eszJ2B0a(i14, sFMiYaMK94T, i12)), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_8dp, sFMiYaMK94T, i12), 0.0f, 0.0f, 12, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.borderNeutralWeak, R.color.pg_border_neutral_weak, sFMiYaMK94T, i13), fxz8mb.GU39Hcg.qLLw0g(1), 0.0f, sFMiYaMK94T, 384, 8);
            }
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AndOfferComposeView.OfferItem$lambda$30(this.njNibPNp, offerDetails, z10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferItem$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(OfferDetails offerDetails, Context context) {
        SDKUtility.openTermsAndConditionBottomSheet(offerDetails.getOfferTncUrl(), context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferItem$lambda$30(AndOfferComposeView andOfferComposeView, OfferDetails offerDetails, boolean z10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.OfferItem(offerDetails, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void OfferList(final List<OfferDetails> list, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-931673172);
        int i11 = (i10 & 6) == 0 ? (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i10 : i10;
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-931673172, i11, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.OfferList (AndOfferComposeView.kt:229)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-734070180);
            int i12 = 0;
            for (Object obj : list) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OfferDetails offerDetails = (OfferDetails) obj;
                List<PaymentOffer> additionalBankOffers = offerDetails.getAdditionalBankOffers();
                if ((additionalBankOffers != null ? additionalBankOffers.size() : 0) > 0) {
                    sFMiYaMK94T.rJCQt16(-812448756);
                    INSTANCE.EmiOfferItem(offerDetails, i12 == CollectionsKt.getLastIndex(list), sFMiYaMK94T, 384);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-812327825);
                    INSTANCE.OfferItem(offerDetails, i12 == CollectionsKt.getLastIndex(list), sFMiYaMK94T, 384);
                    sFMiYaMK94T.uYRSwDm();
                }
                i12 = i13;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AndOfferComposeView.OfferList$lambda$24(this.njNibPNp, list, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OfferList$lambda$24(AndOfferComposeView andOfferComposeView, List list, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.OfferList(list, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void SectionCard(final BankOffersListChildItem bankOffersListChildItem, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1854669815);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(bankOffersListChildItem) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1854669815, i11, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.SectionCard (AndOfferComposeView.kt:201)");
            }
            List<OfferDetails> offerDetails = bankOffersListChildItem.getOfferDetails();
            List<OfferDetails> list = offerDetails;
            if (list == null || list.isEmpty()) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AndOfferComposeView.SectionCard$lambda$19(this.njNibPNp, bankOffersListChildItem, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
            SafeColors safeColors = SafeColors.INSTANCE;
            float f10 = 8;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhOZ7qYn, fQLLw0g, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.borderNeutralWeak, R.color.pg_border_neutral_weak, sFMiYaMK94T, 384), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null), yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_14dp, sFMiYaMK94T, 0));
            UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            HTDmd.aXYSYCVY(bankOffersListChildItem.getPaymodeTitle(), null, safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384), fxz8mb.XR9Xco.rjljd6i(16), null, ZKBAd.vo5p9AUA.aXYSYCVY(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 199680, 0, 131026);
            sFMiYaMK94T = sFMiYaMK94T;
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(R.dimen.dimen_10dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            INSTANCE.OfferList(offerDetails, sFMiYaMK94T, 48);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AndOfferComposeView.SectionCard$lambda$21(this.njNibPNp, bankOffersListChildItem, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionCard$lambda$19(AndOfferComposeView andOfferComposeView, BankOffersListChildItem bankOffersListChildItem, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.SectionCard(bankOffersListChildItem, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionCard$lambda$21(AndOfferComposeView andOfferComposeView, BankOffersListChildItem bankOffersListChildItem, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        andOfferComposeView.SectionCard(bankOffersListChildItem, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final View createBankOffersView(Context context, final List<BankOffersListChildItem> bankOffersList, final Function0<Boolean> isSheetExpanded, final Function0<Unit> onExpandSheet, final Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bankOffersList, "bankOffersList");
        Intrinsics.checkNotNullParameter(isSheetExpanded, "isSheetExpanded");
        Intrinsics.checkNotNullParameter(onExpandSheet, "onExpandSheet");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        composeView.setNestedScrollingEnabled(true);
        composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1789448788, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView$createBankOffersView$3$1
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1789448788, i10, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.createBankOffersView.<anonymous>.<anonymous> (AndOfferComposeView.kt:83)");
                }
                AndOfferComposeView.INSTANCE.BankOffersScreen(bankOffersList, isSheetExpanded, onExpandSheet, onDismiss, sFMiYa, 24576, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }));
        return composeView;
    }

    public static /* synthetic */ View createBankOffersView$default(Context context, List list, Function0 function0, Function0 function1, Function0 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function0 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.JQAVH
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(AndOfferComposeView.createBankOffersView$lambda$0());
                }
            };
        }
        if ((i10 & 8) != 0) {
            function1 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        return createBankOffersView(context, list, function0, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean createBankOffersView$lambda$0() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0060  */
    /* JADX WARN: Code duplicated, block: B:33:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0139  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:75:0x015c  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public final void BankOffersScreen(final List<BankOffersListChildItem> bankOffersList, Function0<Boolean> function0, Function0<Unit> function1, final Function0<Unit> onDismiss, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function0<Boolean> function2;
        int i13;
        Function0<Unit> function3;
        int i14;
        int i15;
        final Function0<Boolean> function4;
        final Function0<Unit> function5;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Object objSgXstV;
        Object objSgXstV2;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(bankOffersList, "bankOffersList");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-61956855);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(bankOffersList) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 == 0) {
            if ((i10 & 48) == 0) {
                function2 = function0;
                i12 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    function3 = function1;
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i11 & 8) != 0) {
                    i12 |= 3072;
                } else if ((i10 & 3072) == 0) {
                    if (sFMiYaMK94T.aNB31q(onDismiss)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i15;
                }
                if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(-1607578403);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AXWzg4r
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Boolean.valueOf(AndOfferComposeView.BankOffersScreen$lambda$4$lambda$3());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        function4 = (Function0) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(-1607576937);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.JmXmcSi
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        function5 = (Function0) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function5 = function3;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-61956855, i12, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankOffersScreen (AndOfferComposeView.kt:99)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, 1, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
                    UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    int i17 = i12;
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    AndOfferComposeView andOfferComposeView = INSTANCE;
                    andOfferComposeView.Header(onDismiss, sFMiYaMK94T, ((i17 >> 9) & 14) | 48);
                    int i18 = i17 << 3;
                    andOfferComposeView.BankOffersList(o5z56vt6, bankOffersList, function4, function5, sFMiYaMK94T, (i18 & 7168) | (i18 & 112) | 24582 | (i18 & 896));
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.qLLw0g();
                    function4 = function2;
                    function5 = function3;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.Jg4Z0Io9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AndOfferComposeView.BankOffersScreen$lambda$8(this.njNibPNp, bankOffersList, function4, function5, onDismiss, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            function3 = function1;
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onDismiss)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            }
            if ((i12 & 1171) == 1170) {
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(-1607578403);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AXWzg4r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(AndOfferComposeView.BankOffersScreen$lambda$4$lambda$3());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function4 = (Function0) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-1607576937);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.JmXmcSi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function5 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-61956855, i12, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankOffersScreen (AndOfferComposeView.kt:99)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, 1, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                int i19 = i12;
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                AndOfferComposeView andOfferComposeView2 = INSTANCE;
                andOfferComposeView2.Header(onDismiss, sFMiYaMK94T, ((i19 >> 9) & 14) | 48);
                int i110 = i19 << 3;
                andOfferComposeView2.BankOffersList(o5z56vt7, bankOffersList, function4, function5, sFMiYaMK94T, (i110 & 7168) | (i110 & 112) | 24582 | (i110 & 896));
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(-1607578403);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AXWzg4r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(AndOfferComposeView.BankOffersScreen$lambda$4$lambda$3());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function4 = (Function0) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-1607576937);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.JmXmcSi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function5 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-61956855, i12, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankOffersScreen (AndOfferComposeView.kt:99)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, 1, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                int i111 = i12;
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                AndOfferComposeView andOfferComposeView3 = INSTANCE;
                andOfferComposeView3.Header(onDismiss, sFMiYaMK94T, ((i111 >> 9) & 14) | 48);
                int i112 = i111 << 3;
                andOfferComposeView3.BankOffersList(o5z56vt8, bankOffersList, function4, function5, sFMiYaMK94T, (i112 & 7168) | (i112 & 112) | 24582 | (i112 & 896));
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AndOfferComposeView.BankOffersScreen$lambda$8(this.njNibPNp, bankOffersList, function4, function5, onDismiss, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        function2 = function0;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                function3 = function1;
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onDismiss)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            }
            if ((i12 & 1171) == 1170) {
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(-1607578403);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AXWzg4r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(AndOfferComposeView.BankOffersScreen$lambda$4$lambda$3());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function4 = (Function0) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-1607576937);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.JmXmcSi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function5 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-61956855, i12, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankOffersScreen (AndOfferComposeView.kt:99)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, 1, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                int i113 = i12;
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                AndOfferComposeView andOfferComposeView4 = INSTANCE;
                andOfferComposeView4.Header(onDismiss, sFMiYaMK94T, ((i113 >> 9) & 14) | 48);
                int i114 = i113 << 3;
                andOfferComposeView4.BankOffersList(o5z56vt9, bankOffersList, function4, function5, sFMiYaMK94T, (i114 & 7168) | (i114 & 112) | 24582 | (i114 & 896));
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(-1607578403);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AXWzg4r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(AndOfferComposeView.BankOffersScreen$lambda$4$lambda$3());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    function4 = (Function0) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(-1607576937);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.JmXmcSi
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    function5 = (Function0) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function5 = function3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-61956855, i12, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankOffersScreen (AndOfferComposeView.kt:99)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, 1, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                int i115 = i12;
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                AndOfferComposeView andOfferComposeView5 = INSTANCE;
                andOfferComposeView5.Header(onDismiss, sFMiYaMK94T, ((i115 >> 9) & 14) | 48);
                int i116 = i115 << 3;
                andOfferComposeView5.BankOffersList(o5z56vt10, bankOffersList, function4, function5, sFMiYaMK94T, (i116 & 7168) | (i116 & 112) | 24582 | (i116 & 896));
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AndOfferComposeView.BankOffersScreen$lambda$8(this.njNibPNp, bankOffersList, function4, function5, onDismiss, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        function3 = function1;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onDismiss)) {
                i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i15 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i15;
        }
        if ((i12 & 1171) == 1170) {
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(-1607578403);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AXWzg4r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndOfferComposeView.BankOffersScreen$lambda$4$lambda$3());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                function4 = (Function0) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function4 = function2;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(-1607576937);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.JmXmcSi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function5 = (Function0) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function5 = function3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-61956855, i12, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankOffersScreen (AndOfferComposeView.kt:99)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, 1, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
            UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR6.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR6.osx7Pl0E());
            int i117 = i12;
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            AndOfferComposeView andOfferComposeView6 = INSTANCE;
            andOfferComposeView6.Header(onDismiss, sFMiYaMK94T, ((i117 >> 9) & 14) | 48);
            int i118 = i117 << 3;
            andOfferComposeView6.BankOffersList(o5z56vt11, bankOffersList, function4, function5, sFMiYaMK94T, (i118 & 7168) | (i118 & 112) | 24582 | (i118 & 896));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(-1607578403);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.AXWzg4r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndOfferComposeView.BankOffersScreen$lambda$4$lambda$3());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                function4 = (Function0) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function4 = function2;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(-1607576937);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.JmXmcSi
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                function5 = (Function0) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function5 = function3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-61956855, i12, -1, "net.one97.paytm.nativesdk.common.view.bankOffersNew.AndOfferComposeView.BankOffersScreen (AndOfferComposeView.kt:99)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.zDWsfFRp(Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, 1, null), SafeColors.INSTANCE.m1963colorwmQWz5c(Kc.AAnYcst.surface1, R.color.pg_surface_1, sFMiYaMK94T, 384), null, 2, null);
            UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR7.osx7Pl0E());
            int i119 = i12;
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            AndOfferComposeView andOfferComposeView7 = INSTANCE;
            andOfferComposeView7.Header(onDismiss, sFMiYaMK94T, ((i119 >> 9) & 14) | 48);
            int i1110 = i119 << 3;
            andOfferComposeView7.BankOffersList(o5z56vt12, bankOffersList, function4, function5, sFMiYaMK94T, (i1110 & 7168) | (i1110 & 112) | 24582 | (i1110 & 896));
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.common.view.bankOffersNew.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AndOfferComposeView.BankOffersScreen$lambda$8(this.njNibPNp, bankOffersList, function4, function5, onDismiss, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
