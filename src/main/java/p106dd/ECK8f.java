package p106dd;

import Kc.Lx1jI;
import Kc.N1vNRFSd;
import Yc.XbU7b;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import g13xi.W7Cnq5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmTextView;
import net.one97.paytm.design.element.SUkpKn2;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 22\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0015R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010(¨\u00064"}, d2 = {"Ldd/ECK8f;", "Lnet/one97/paytm/design/element/SUkpKn2;", "<init>", "()V", "", "yhZm6", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Ldd/CWlPQz9u;", "config", "zQo6G", "(Ldd/CWlPQz9u;)V", "oBgel", "()Landroid/view/View;", "oXxpXY", "Landroidx/constraintlayout/widget/ConstraintLayout;", "njNibPNp", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rootView", "Lnet/one97/paytm/design/element/PaytmTextView;", "vo5p9AUA", "Lnet/one97/paytm/design/element/PaytmTextView;", "titleText", "gmzPK", "descriptionText", "Landroid/widget/ImageView;", "zYD7SXW6", "Landroid/widget/ImageView;", "closeButton", "xINpNt2d", "Landroid/view/View;", "dragHandle", "Ldd/YcaGN;", "fdmP9GD", "Ldd/YcaGN;", "buttons", "vskcqLTQ", "Ldd/CWlPQz9u;", "pz7TsV", "customContent", "dNE3s", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ECK8f extends SUkpKn2 {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i2VlO = 8;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public YcaGN buttons;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public PaytmTextView descriptionText;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public ConstraintLayout rootView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public View customContent;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public PaytmTextView titleText;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public CWlPQz9u config;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public View dragHandle;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ImageView closeButton;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends BottomSheetBehavior.W7Cnq5 {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: renamed from: dd.ECK8f$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ECK8f eszJ2B0a(CWlPQz9u config) {
            Intrinsics.checkNotNullParameter(config, "config");
            ECK8f eCK8f = new ECK8f();
            eCK8f.zQo6G(config);
            return eCK8f;
        }

        public Companion() {
        }
    }

    public static final void ncaY0ovd(ECK8f eCK8f, View view) {
        eCK8f.dismiss();
    }

    public static final void tGEOvI2(View view, ECK8f eCK8f) {
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(view);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
        CWlPQz9u cWlPQz9u = eCK8f.config;
        boolean z10 = false;
        if (cWlPQz9u != null && cWlPQz9u.yxejkub()) {
            z10 = true;
        }
        bottomSheetBehaviorFrom.setDraggable(z10);
        bottomSheetBehaviorFrom.setSkipCollapsed(true);
        int i10 = (int) (((double) eCK8f.getResources().getDisplayMetrics().heightPixels) * 0.88d);
        bottomSheetBehaviorFrom.setMaxHeight(i10);
        bottomSheetBehaviorFrom.setPeekHeight(i10);
        bottomSheetBehaviorFrom.addBottomSheetCallback(new AAnYcst());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void yhZm6() {
        PaytmTextView paytmTextView;
        View view;
        View viewOsx7Pl0E;
        Context context = getContext();
        if (context != null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setId(View.generateViewId());
            linearLayout.setOrientation(1);
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams.rjljd6i = 0;
            layoutParams.oyaOvpOs = 0;
            layoutParams.bsO5Vo = 0;
            linearLayout.setLayoutParams(layoutParams);
            ViewGroup viewGroup = this.rootView;
            ViewGroup viewGroup2 = viewGroup;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup2 = null;
            }
            viewGroup2.addView(linearLayout);
            View view2 = new View(context);
            view2.setId(View.generateViewId());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ZTkvew3.aXYSYCVY(32), ZTkvew3.aXYSYCVY(4));
            layoutParams2.gravity = 1;
            layoutParams2.bottomMargin = ZTkvew3.aXYSYCVY(6);
            view2.setLayoutParams(layoutParams2);
            view2.setBackgroundResource(N1vNRFSd.bg_drag_handle_v3);
            view2.setVisibility(8);
            this.dragHandle = view2;
            linearLayout.addView(view2);
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            nestedScrollView.setNestedScrollingEnabled(true);
            nestedScrollView.setFillViewport(true);
            nestedScrollView.setId(View.generateViewId());
            linearLayout.addView(nestedScrollView);
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(1);
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            nestedScrollView.addView(linearLayout2);
            ConstraintLayout constraintLayout = new ConstraintLayout(context);
            constraintLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout2.addView(constraintLayout);
            ImageView imageView = new ImageView(context);
            imageView.setId(View.generateViewId());
            ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(ZTkvew3.aXYSYCVY(24), ZTkvew3.aXYSYCVY(24));
            layoutParams3.setMarginEnd(ZTkvew3.aXYSYCVY(16));
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = ZTkvew3.aXYSYCVY(4);
            layoutParams3.rjljd6i = 0;
            layoutParams3.bsO5Vo = 0;
            imageView.setLayoutParams(layoutParams3);
            imageView.setImageResource(N1vNRFSd.paytm_v3_close_button);
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            imageView.setImageTintList(ColorStateList.valueOf(xbU7b.eLbhX59K(imageView, Kc.AAnYcst.iconNeutralMedium)));
            imageView.setOnClickListener(new View.OnClickListener() { // from class: dd.FsJiNjAN
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ECK8f.ncaY0ovd(this.njNibPNp, view3);
                }
            });
            this.closeButton = imageView;
            constraintLayout.addView(imageView);
            PaytmTextView paytmTextView2 = new PaytmTextView(context, null, 0, 0, 14, null);
            paytmTextView2.setId(View.generateViewId());
            ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(0, -2);
            layoutParams4.setMarginStart(ZTkvew3.aXYSYCVY(16));
            layoutParams4.setMarginEnd(ZTkvew3.aXYSYCVY(16));
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = ZTkvew3.aXYSYCVY(4);
            ZTkvew3.aXYSYCVY(8);
            layoutParams4.rjljd6i = 0;
            layoutParams4.q1ORKN = 0;
            layoutParams4.oyaOvpOs = 0;
            ImageView imageView2 = this.closeButton;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeButton");
                imageView2 = null;
            }
            layoutParams4.n84TFkA9 = imageView2.getId();
            paytmTextView2.setLayoutParams(layoutParams4);
            paytmTextView2.setTextAppearance(Lx1jI.Title2_Bold_V3);
            int i10 = Kc.AAnYcst.textNeutralStrong;
            paytmTextView2.setTextColor(xbU7b.eLbhX59K(paytmTextView2, i10));
            this.titleText = paytmTextView2;
            constraintLayout.addView(paytmTextView2);
            Context context2 = getContext();
            if (context2 != null) {
                paytmTextView = new PaytmTextView(context2, null, 0, 0, 14, null);
                paytmTextView.setId(View.generateViewId());
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams5.topMargin = ZTkvew3.aXYSYCVY(8);
                layoutParams5.setMarginStart(ZTkvew3.aXYSYCVY(16));
                layoutParams5.setMarginEnd(ZTkvew3.aXYSYCVY(16));
                paytmTextView.setLayoutParams(layoutParams5);
                paytmTextView.setTextAppearance(Lx1jI.Body_Regular);
                paytmTextView.setTextColor(xbU7b.eLbhX59K(paytmTextView, i10));
                paytmTextView.setVisibility(8);
            } else {
                paytmTextView = null;
            }
            this.descriptionText = paytmTextView;
            linearLayout2.addView(paytmTextView);
            Context context3 = getContext();
            YcaGN ycaGN = context3 != null ? new YcaGN(context3) : null;
            this.buttons = ycaGN;
            if (ycaGN == null || (viewOsx7Pl0E = ycaGN.osx7Pl0E()) == null) {
                view = null;
            } else {
                LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams6.topMargin = ZTkvew3.aXYSYCVY(16);
                layoutParams6.bottomMargin = ZTkvew3.aXYSYCVY(16);
                layoutParams6.setMarginStart(ZTkvew3.aXYSYCVY(16));
                layoutParams6.setMarginEnd(ZTkvew3.aXYSYCVY(16));
                viewOsx7Pl0E.setLayoutParams(layoutParams6);
                viewOsx7Pl0E.setBackgroundColor(xbU7b.eLbhX59K(viewOsx7Pl0E, Kc.AAnYcst.surface2));
                view = viewOsx7Pl0E;
            }
            linearLayout.addView(view);
        }
    }

    public final View oBgel() {
        ConstraintLayout constraintLayout = new ConstraintLayout(requireContext());
        constraintLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        constraintLayout.setBackgroundResource(N1vNRFSd.bg_bottom_sheet_v3);
        constraintLayout.setId(View.generateViewId());
        this.rootView = constraintLayout;
        yhZm6();
        CWlPQz9u cWlPQz9u = this.config;
        if (cWlPQz9u != null) {
            oXxpXY(cWlPQz9u);
        }
        ConstraintLayout constraintLayout2 = this.rootView;
        if (constraintLayout2 != null) {
            return constraintLayout2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public final void oXxpXY(CWlPQz9u config) {
        PaytmTextView paytmTextView;
        PaytmTextView paytmTextView2 = this.titleText;
        if (paytmTextView2 != null) {
            paytmTextView2.setText(config.mTWLV());
        }
        if (config.rJCQt16()) {
            PaytmTextView paytmTextView3 = this.descriptionText;
            if (paytmTextView3 != null) {
                paytmTextView3.setVisibility(8);
            }
        } else {
            PaytmTextView paytmTextView4 = this.descriptionText;
            if (paytmTextView4 != null) {
                paytmTextView4.setVisibility(8);
            }
            String strIvfTYNl = config.ivfTYNl();
            if (strIvfTYNl != null && (paytmTextView = this.descriptionText) != null) {
                paytmTextView.setText(strIvfTYNl);
                paytmTextView.setVisibility(0);
            }
        }
        View view = this.dragHandle;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragHandle");
            view = null;
        }
        view.setVisibility(config.yxejkub() ? 0 : 8);
        ImageView imageView = this.closeButton;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeButton");
            imageView = null;
        }
        imageView.setVisibility(config.uYRSwDm() ? 0 : 8);
        View view2 = this.customContent;
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(view2);
            }
        }
        ConstraintLayout constraintLayout = this.rootView;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            constraintLayout = null;
        }
        View childAt = constraintLayout.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
        View childAt2 = ((LinearLayout) childAt).getChildAt(1);
        Intrinsics.checkNotNull(childAt2, "null cannot be cast to non-null type androidx.core.widget.NestedScrollView");
        View childAt3 = ((NestedScrollView) childAt2).getChildAt(0);
        Intrinsics.checkNotNull(childAt3, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) childAt3;
        if (!config.rJCQt16() || config.eszJ2B0a() == null) {
            View view3 = this.customContent;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMarginStart(ZTkvew3.aXYSYCVY(16));
                layoutParams.setMarginEnd(ZTkvew3.aXYSYCVY(16));
                view3.setLayoutParams(layoutParams);
                linearLayout.addView(view3);
            }
        } else {
            LinearLayout linearLayout2 = new LinearLayout(requireContext());
            linearLayout2.setOrientation(1);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = ZTkvew3.aXYSYCVY(16);
            layoutParams2.setMarginStart(ZTkvew3.aXYSYCVY(16));
            layoutParams2.setMarginEnd(ZTkvew3.aXYSYCVY(16));
            linearLayout2.setLayoutParams(layoutParams2);
            linearLayout2.setGravity(config.aXYSYCVY());
            View viewEszJ2B0a = config.eszJ2B0a();
            if (viewEszJ2B0a != null) {
                viewEszJ2B0a.setLayoutParams(new LinearLayout.LayoutParams(config.zDWsfFRp(), config.eLbhX59K()));
            }
            linearLayout2.addView(config.eszJ2B0a());
            linearLayout.addView(linearLayout2);
        }
        YcaGN ycaGN = this.buttons;
        if (ycaGN != null) {
            ycaGN.zPJpxWz(config.rjljd6i(), config.uTIfLNK0());
        }
        YcaGN ycaGN2 = this.buttons;
        if (ycaGN2 != null) {
            UvR31Td uvR31TdOsx7Pl0E = config.osx7Pl0E();
            UvR31Td uvR31TdAXYSYCVY = uvR31TdOsx7Pl0E != null ? UvR31Td.aXYSYCVY(uvR31TdOsx7Pl0E, null, null, false, null, config.oZ7qYn(), 0, config.dUI84(), null, 175, null) : null;
            UvR31Td uvR31TdZPJpxWz = config.zPJpxWz();
            ycaGN2.dUI84(uvR31TdAXYSYCVY, uvR31TdZPJpxWz != null ? UvR31Td.aXYSYCVY(uvR31TdZPJpxWz, null, null, false, null, 0, config.q1ORKN(), null, config.qLLw0g(), 95, null) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return oBgel();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: dd.BgOcqi
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ECK8f.zECWbFJ(this.eszJ2B0a, dialogInterface);
                }
            });
        }
    }

    public final void zQo6G(CWlPQz9u config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        if (this.rootView != null) {
            oXxpXY(config);
        }
    }

    public static final void zECWbFJ(final ECK8f eCK8f, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, lqJkkIVotwJU.Evym);
        final View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            viewFindViewById.post(new Runnable() { // from class: dd.Kuh1mAB7
                @Override // java.lang.Runnable
                public final void run() {
                    ECK8f.tGEOvI2(viewFindViewById, eCK8f);
                }
            });
        }
    }
}
