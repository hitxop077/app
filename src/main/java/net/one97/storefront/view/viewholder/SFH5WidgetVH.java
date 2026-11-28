package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.LayoutSfH5WidgetBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.ui.theme.ThemeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010 \u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u001eH\u0003¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Lnet/one97/storefront/view/viewholder/SFH5WidgetVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/databinding/LayoutSfH5WidgetBinding;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/LayoutSfH5WidgetBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "isFullWidthImageClass", "", "applyContainerMargins", "(Z)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "a11yLabelFor", "(Lnet/one97/storefront/modal/sfcommon/Item;)Ljava/lang/String;", "", "ratio", "isCacheResponse", "ImageWithH5Overlay", "(FLnet/one97/storefront/modal/sfcommon/Item;ZLandroidx/compose/runtime/SFMiYa;I)V", "a11yLabel", "ImageContent", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;Landroidx/compose/runtime/SFMiYa;I)V", "Landroidx/compose/ui/JQAVH;", "modifier", "Lkotlin/Function0;", "onFailure", "SFH5FragmentHost", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroidx/compose/ui/JQAVH;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/SFMiYa;I)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "doBinding", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/databinding/LayoutSfH5WidgetBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFH5WidgetVH extends ClickableRVChildViewHolder {

    @Deprecated
    public static final long PLACEHOLDER_BG = 4294111986L;

    @Deprecated
    public static final String TAG = "SFH5WidgetVH";
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final LayoutSfH5WidgetBinding viewBinding;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFH5WidgetVH$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "PLACEHOLDER_BG", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFH5WidgetVH(LayoutSfH5WidgetBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
    }

    private final void ImageContent(final Item item, final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-263085413);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-263085413, i11, -1, "net.one97.storefront.view.viewholder.SFH5WidgetVH.ImageContent (SFH5WidgetVH.kt:192)");
            }
            final String str2 = item.getmImageUrl();
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() > 0) {
                sFMiYaMK94T.rJCQt16(-2073687065);
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(-2006553083);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.JnxaAci
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SFH5WidgetVH.ImageContent$lambda$10$lambda$9((Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2006548335);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(str2) | ((i11 & 112) == 32) | sFMiYaMK94T.aNB31q(item);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.viewholder.EzDLb
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SFH5WidgetVH.ImageContent$lambda$12$lambda$11(str, str2, item, (ImageView) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavhOsx7Pl0E, (Function1) objSgXstV2, sFMiYaMK94T, 54, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-2072968051);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY("sf-h5-widget · no image", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 6, 0, 131070);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.I8loLBkM
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SFH5WidgetVH.ImageContent$lambda$13(this.njNibPNp, item, str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView ImageContent$lambda$10$lambda$9(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        ImageView imageView = new ImageView(ctx);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageContent$lambda$12$lambda$11(String str, String str2, Item item, ImageView iv) {
        Intrinsics.checkNotNullParameter(iv, "iv");
        iv.setContentDescription(str);
        iv.setImportantForAccessibility(1);
        ImageUtility.getInstance().loadImageWithOutPlaceHolder(iv, str2, true, iv.getContext(), item.getVerticalName(), null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageContent$lambda$13(SFH5WidgetVH sFH5WidgetVH, Item item, String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFH5WidgetVH.ImageContent(item, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ImageWithH5Overlay(final float f10, final Item item, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1205086692);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(item) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1205086692, i11, -1, "net.one97.storefront.view.viewholder.SFH5WidgetVH.ImageWithH5Overlay (SFH5WidgetVH.kt:163)");
            }
            sFMiYaMK94T.rJCQt16(-2025518777);
            boolean zANB31q = sFMiYaMK94T.aNB31q(this) | sFMiYaMK94T.aNB31q(item);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.storefront.view.viewholder.ANdw3bYe
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SFH5WidgetVH.ImageWithH5Overlay$lambda$3$lambda$2(this.njNibPNp, item);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            final String strA11yLabelFor = a11yLabelFor(item);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-2025512836);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strA11yLabelFor);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.storefront.view.viewholder.SiyNFU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SFH5WidgetVH.ImageWithH5Overlay$lambda$5$lambda$4(strA11yLabelFor, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(mY3jR, true, (Function1) objSgXstV2), false, null, null, function0, 7, null);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.XbU7b.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), f10, false, 2, null), androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(PLACEHOLDER_BG), null, 2, null);
            if (!z10) {
                jqavhZDWsfFRp = mY3jR;
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhZDWsfFRp2.ivfTYNl(jqavhZDWsfFRp);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i12 = i11 >> 3;
            int i13 = i12 & 14;
            ImageContent(item, strA11yLabelFor, sFMiYaMK94T, i12 & 910);
            sFMiYaMK94T.rJCQt16(-1315269653);
            if (!z10) {
                SFH5FragmentHost(item, androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), ComposableSingletons$SFH5WidgetVHKt.INSTANCE.m2099getLambda2$storefront_release(), sFMiYaMK94T, (i11 & 7168) | i13 | 432);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.LV4CzgpJ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SFH5WidgetVH.ImageWithH5Overlay$lambda$7(this.njNibPNp, f10, item, z10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageWithH5Overlay$lambda$3$lambda$2(SFH5WidgetVH sFH5WidgetVH, Item item) {
        sFH5WidgetVH.handleDeepLink(item, 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageWithH5Overlay$lambda$5$lambda$4(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageWithH5Overlay$lambda$7(SFH5WidgetVH sFH5WidgetVH, float f10, Item item, boolean z10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFH5WidgetVH.ImageWithH5Overlay(f10, item, z10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final void SFH5FragmentHost(final Item item, final androidx.compose.ui.JQAVH jqavh, final Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.ui.JQAVH jqavh2;
        Item item2;
        Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1152867930);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(item) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            jqavh2 = jqavh;
            i11 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
        } else {
            jqavh2 = jqavh;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(this) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            item2 = item;
            function3 = function2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1152867930, i12, -1, "net.one97.storefront.view.viewholder.SFH5WidgetVH.SFH5FragmentHost (SFH5WidgetVH.kt:223)");
            }
            Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            LayoutSfH5WidgetBinding layoutSfH5WidgetBinding = this.viewBinding;
            CustomAction customAction = this.customAction;
            sFMiYaMK94T.rJCQt16(-1539211461);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(layoutSfH5WidgetBinding) | sFMiYaMK94T.mTWLV(customAction);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Activity hostActivity = CustomActionHelper.INSTANCE.getHostActivity(this.viewBinding.getRoot().getContext(), this.customAction);
                objSgXstV = hostActivity instanceof FragmentActivity ? (FragmentActivity) hostActivity : null;
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            FragmentActivity fragmentActivity = (FragmentActivity) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1539204742);
            if (fragmentActivity == null) {
                function2.invoke(sFMiYaMK94T, Integer.valueOf((i12 >> 6) & 14));
                sFMiYaMK94T.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final androidx.compose.ui.JQAVH jqavh3 = jqavh2;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.GAJbYy
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SFH5WidgetVH.SFH5FragmentHost$lambda$15(this.njNibPNp, item, jqavh3, function2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            item2 = item;
            function3 = function2;
            sFMiYaMK94T.uYRSwDm();
            final androidx.compose.runtime.QwG7ExJ qwG7ExJJAM6dcNA = androidx.compose.runtime.SvaBAkIt.jAM6dcNA(item2, sFMiYaMK94T, i12 & 14);
            final androidx.compose.runtime.QwG7ExJ qwG7ExJJAM6dcNA2 = androidx.compose.runtime.SvaBAkIt.jAM6dcNA(fragmentActivity, sFMiYaMK94T, 0);
            final androidx.compose.runtime.QwG7ExJ qwG7ExJJAM6dcNA3 = androidx.compose.runtime.SvaBAkIt.jAM6dcNA(context, sFMiYaMK94T, 0);
            String str = item2.getmId();
            sFMiYaMK94T.rJCQt16(-1539193182);
            boolean zMTWLV2 = sFMiYaMK94T.mTWLV(str);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            String str2 = item2.getmId();
            sFMiYaMK94T.rJCQt16(-1539190742);
            boolean zMTWLV3 = sFMiYaMK94T.mTWLV(str2);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = Integer.valueOf(View.generateViewId());
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            final int iIntValue = ((Number) objSgXstV3).intValue();
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1539188008);
            boolean zN84TFkA9 = sFMiYaMK94T.n84TFkA9(iIntValue);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zN84TFkA9 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV4 = new AtomicReference(null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            final AtomicReference atomicReference = (AtomicReference) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1539181962);
            boolean zN84TFkA10 = sFMiYaMK94T.n84TFkA9(iIntValue);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zN84TFkA10 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Runnable runnable = new Runnable() { // from class: net.one97.storefront.view.viewholder.PxxW8Q1
                    @Override // java.lang.Runnable
                    public final void run() {
                        SFH5WidgetVH.SFH5FragmentHost$lambda$20$lambda$19(qwG7ExJJAM6dcNA2, iIntValue, fjjWA4N, qwG7ExJJAM6dcNA3, qwG7ExJJAM6dcNA);
                    }
                };
                sFMiYaMK94T.z3luKc(runnable);
                objSgXstV5 = runnable;
            }
            final Runnable runnable2 = (Runnable) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1539090959);
            boolean zN84TFkA11 = sFMiYaMK94T.n84TFkA9(iIntValue);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zN84TFkA11 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV6 = new Function1() { // from class: net.one97.storefront.view.viewholder.KPH7ZX6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SFH5WidgetVH.SFH5FragmentHost$lambda$23$lambda$22(iIntValue, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            Function1 function1 = (Function1) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1539088062);
            boolean zANB31q = sFMiYaMK94T.aNB31q(atomicReference) | sFMiYaMK94T.aNB31q(runnable2);
            Object objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV7 = new Function1() { // from class: net.one97.storefront.view.viewholder.S9Hj6Bxi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SFH5WidgetVH.SFH5FragmentHost$lambda$25$lambda$24(atomicReference, runnable2, (FragmentContainerView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function1, jqavh, (Function1) objSgXstV7, sFMiYa2, i12 & 112, 0);
            sFMiYa2.rJCQt16(-1539081844);
            if (((Boolean) fjjWA4N.getValue()).booleanValue()) {
                function3.invoke(sFMiYa2, Integer.valueOf((i12 >> 6) & 14));
            }
            sFMiYa2.uYRSwDm();
            Integer numValueOf = Integer.valueOf(iIntValue);
            sFMiYa2.rJCQt16(-1539077151);
            boolean zANB31q2 = sFMiYa2.aNB31q(atomicReference) | sFMiYa2.aNB31q(runnable2) | sFMiYa2.mTWLV(qwG7ExJJAM6dcNA2) | sFMiYa2.n84TFkA9(iIntValue) | sFMiYa2.mTWLV(qwG7ExJJAM6dcNA);
            Object objSgXstV8 = sFMiYa2.sgXstV();
            if (zANB31q2 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Function1 function4 = new Function1() { // from class: net.one97.storefront.view.viewholder.KeEzd6Yp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SFH5WidgetVH.SFH5FragmentHost$lambda$29$lambda$28(atomicReference, runnable2, qwG7ExJJAM6dcNA2, iIntValue, qwG7ExJJAM6dcNA, (androidx.compose.runtime.O0DWnU) obj);
                    }
                };
                sFMiYa2.z3luKc(function4);
                objSgXstV8 = function4;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(numValueOf, (Function1) objSgXstV8, sFMiYa2, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo2 = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            final Item item3 = item2;
            final Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function5 = function3;
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.storefront.view.viewholder.SvaBAkIt
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SFH5WidgetVH.SFH5FragmentHost$lambda$30(this.njNibPNp, item3, jqavh, function5, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SFH5FragmentHost$lambda$15(SFH5WidgetVH sFH5WidgetVH, Item item, androidx.compose.ui.JQAVH jqavh, Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFH5WidgetVH.SFH5FragmentHost(item, jqavh, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SFH5FragmentHost$lambda$20$lambda$19(androidx.compose.runtime.QwG7ExJ qwG7ExJ, int i10, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.QwG7ExJ qwG7ExJ2, androidx.compose.runtime.QwG7ExJ qwG7ExJ3) {
        FragmentActivity fragmentActivity = (FragmentActivity) qwG7ExJ.getValue();
        if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.yRhi0ouT(i10) != null) {
            return;
        }
        SFArtifact sFArtifact = SFArtifact.getInstance();
        ISFCommunicationListener communicationListener = sFArtifact != null ? sFArtifact.getCommunicationListener() : null;
        if (communicationListener == null) {
            fjjWA4N.setValue(Boolean.TRUE);
            return;
        }
        Fragment h5Fragment = communicationListener.getH5Fragment((Context) qwG7ExJ2.getValue(), (Item) qwG7ExJ3.getValue());
        if (h5Fragment == null) {
            ((Item) qwG7ExJ3.getValue()).getmId();
            fjjWA4N.setValue(Boolean.TRUE);
            return;
        }
        if (h5Fragment.isAdded()) {
            if (h5Fragment.getId() == i10) {
                return;
            }
            h5Fragment.getId();
            fjjWA4N.setValue(Boolean.TRUE);
            return;
        }
        try {
            try {
                supportFragmentManager.rtsRj().oyaOvpOs(i10, h5Fragment).zPJpxWz();
                fjjWA4N.setValue(Boolean.FALSE);
                ((Item) qwG7ExJ3.getValue()).getmId();
            } catch (IllegalStateException unused) {
                supportFragmentManager.rtsRj().oyaOvpOs(i10, h5Fragment).qLLw0g();
                fjjWA4N.setValue(Boolean.FALSE);
                ((Item) qwG7ExJ3.getValue()).getmId();
            } catch (Exception unused2) {
                fjjWA4N.setValue(Boolean.TRUE);
            }
        } catch (Exception unused3) {
            fjjWA4N.setValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FragmentContainerView SFH5FragmentHost$lambda$23$lambda$22(int i10, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(ctx);
        fragmentContainerView.setId(i10);
        return fragmentContainerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SFH5FragmentHost$lambda$25$lambda$24(AtomicReference atomicReference, Runnable runnable, FragmentContainerView container) {
        Intrinsics.checkNotNullParameter(container, "container");
        atomicReference.set(container);
        container.removeCallbacks(runnable);
        container.post(runnable);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.UvR31Td SFH5FragmentHost$lambda$29$lambda$28(final AtomicReference atomicReference, final Runnable runnable, final androidx.compose.runtime.QwG7ExJ qwG7ExJ, final int i10, final androidx.compose.runtime.QwG7ExJ qwG7ExJ2, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new androidx.compose.runtime.UvR31Td() { // from class: net.one97.storefront.view.viewholder.SFH5WidgetVH$SFH5FragmentHost$lambda$29$lambda$28$$inlined$onDispose$1
            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                FragmentContainerView fragmentContainerView = (FragmentContainerView) atomicReference.getAndSet(null);
                if (fragmentContainerView != null) {
                    fragmentContainerView.removeCallbacks(runnable);
                }
                FragmentActivity fragmentActivity = (FragmentActivity) qwG7ExJ.getValue();
                if (fragmentActivity.isFinishing() || fragmentActivity.isDestroyed()) {
                    return;
                }
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                Fragment fragmentYRhi0ouT = supportFragmentManager.yRhi0ouT(i10);
                if (fragmentYRhi0ouT != null) {
                    try {
                        try {
                            supportFragmentManager.rtsRj().rtsRj(fragmentYRhi0ouT).zPJpxWz();
                            ((Item) qwG7ExJ2.getValue()).getmId();
                        } catch (IllegalStateException unused) {
                            supportFragmentManager.rtsRj().rtsRj(fragmentYRhi0ouT).qLLw0g();
                            ((Item) qwG7ExJ2.getValue()).getmId();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SFH5FragmentHost$lambda$30(SFH5WidgetVH sFH5WidgetVH, Item item, androidx.compose.ui.JQAVH jqavh, Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFH5WidgetVH.SFH5FragmentHost(item, jqavh, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    private final String a11yLabelFor(Item item) {
        String str = item.getmName();
        if (str == null) {
            str = "";
        }
        if (StringsKt.isBlank(str)) {
            String str2 = item.getmTitle();
            str = str2 != null ? str2 : "";
        }
        return StringsKt.isBlank(str) ? "sf-h5 widget" : str;
    }

    private final void applyContainerMargins(boolean isFullWidthImageClass) {
        ComposeView h5ComposeView = this.viewBinding.h5ComposeView;
        Intrinsics.checkNotNullExpressionValue(h5ComposeView, "h5ComposeView");
        ViewGroup.LayoutParams layoutParams = h5ComposeView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        if (isFullWidthImageClass) {
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            h5ComposeView.setOutlineProvider(ViewOutlineProvider.BOUNDS);
            h5ComposeView.setClipToOutline(false);
        } else {
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            marginLayoutParams.setMarginStart(homeRevampV3.getLEFT_RIGHT_MARGIN_V3());
            marginLayoutParams.setMarginEnd(homeRevampV3.getLEFT_RIGHT_MARGIN_V3());
            marginLayoutParams.topMargin = homeRevampV3.getTOP_BOTTOM_MARGIN_V3();
            marginLayoutParams.bottomMargin = homeRevampV3.getTOP_BOTTOM_MARGIN_V3();
            h5ComposeView.setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.storefront.view.viewholder.SFH5WidgetVH.applyContainerMargins.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View v10, Outline outline) {
                    Intrinsics.checkNotNullParameter(v10, "v");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, v10.getWidth(), v10.getHeight(), HomeRevampV3.getWIDGET_CORNER_RADIUS());
                }
            });
            h5ComposeView.setClipToOutline(true);
        }
        h5ComposeView.setLayoutParams(marginLayoutParams);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        List<Item> items = view.getItems();
        final Item item = items != null ? (Item) CollectionsKt.firstOrNull((List) items) : null;
        if (item == null) {
            view.getId();
            this.viewBinding.h5ComposeView.setContent(ComposableSingletons$SFH5WidgetVHKt.INSTANCE.m2098getLambda1$storefront_release());
            return;
        }
        MetaLayout metaLayout = view.getmMetaLayout();
        final float sfH5AspectRatio = SFH5WidgetVHKt.parseSfH5AspectRatio(metaLayout != null ? metaLayout.getAspectRatio() : null);
        final boolean zIsCacheResponse = view.isCacheResponse();
        applyContainerMargins(StringsKt.equals(ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE, view.getClassName(), true));
        view.getClassName();
        item.getItemType();
        item.getmImageUrl();
        item.getMUrl();
        this.viewBinding.h5ComposeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(2094666890, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SFH5WidgetVH.doBinding.1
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
                    androidx.compose.runtime.Gyx10a.rrOpSI(2094666890, i10, -1, "net.one97.storefront.view.viewholder.SFH5WidgetVH.doBinding.<anonymous> (SFH5WidgetVH.kt:146)");
                }
                final SFH5WidgetVH sFH5WidgetVH = SFH5WidgetVH.this;
                final float f10 = sfH5AspectRatio;
                final Item item2 = item;
                final boolean z10 = zIsCacheResponse;
                ThemeKt.AndroidmodulestorefrontTheme(false, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1706590421, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SFH5WidgetVH.doBinding.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                        invoke(sFMiYa2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa2, int i11) {
                        if ((i11 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                            sFMiYa2.qLLw0g();
                            return;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1706590421, i11, -1, "net.one97.storefront.view.viewholder.SFH5WidgetVH.doBinding.<anonymous>.<anonymous> (SFH5WidgetVH.kt:147)");
                        }
                        sFH5WidgetVH.ImageWithH5Overlay(f10, item2, z10, sFMiYa2, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYa, 54), sFMiYa, 384, 3);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }));
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }
}
