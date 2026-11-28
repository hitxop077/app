package Yn;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.databinding.Jg4Z0Io9;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.AOTPBottomSheetDetails;
import net.one97.paytm.upi.onboarding.profile.adhaar.utils.ButtonDetails;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010#\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"LYn/VVpVRy;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initView", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroidx/fragment/app/FragmentManager;", "manager", "", Item.KEY_TAG, "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/databinding/Jg4Z0Io9;", "njNibPNp", "Lnet/one97/paytm/upi/databinding/Jg4Z0Io9;", "zQo6G", "()Lnet/one97/paytm/upi/databinding/Jg4Z0Io9;", "sxFvHXY", "(Lnet/one97/paytm/upi/databinding/Jg4Z0Io9;)V", "binding", "", "vo5p9AUA", "Z", "isBackClicked", "()Z", "setBackClicked", "(Z)V", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/AOTPBottomSheetDetails;", "gmzPK", "Lnet/one97/paytm/upi/onboarding/profile/adhaar/utils/AOTPBottomSheetDetails;", "bottomSheetDetails", "zYD7SXW6", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VVpVRy extends p562sd.W7Cnq5 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public AOTPBottomSheetDetails bottomSheetDetails;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Jg4Z0Io9 binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isBackClicked;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String xINpNt2d = "AOTP_DETAILS_KEY";

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[XbU7b.values().length];
            try {
                iArr[XbU7b.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XbU7b.PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XbU7b.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[N1vNRFSd.values().length];
            try {
                iArr2[N1vNRFSd.WITHOUT_BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[N1vNRFSd.WITH_BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[N1vNRFSd.WITH_BORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: renamed from: Yn.VVpVRy$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String eszJ2B0a() {
            return VVpVRy.xINpNt2d;
        }

        public Companion() {
        }
    }

    public static final void awwDYus(BottomSheetDialog bottomSheetDialog, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog2 = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
        View viewFindViewById = bottomSheetDialog2 != null ? bottomSheetDialog2.findViewById(net.one97.paytm.upi.Bv3FS.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(bottomSheetDialog.getContext(), net.one97.paytm.upi.HicDZW.transparent));
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(200);
            bottomSheetBehaviorFrom.setDraggable(false);
        }
    }

    public static final void eKMa02P(ButtonDetails buttonDetails, View view) {
        buttonDetails.getButtonClick().invoke();
    }

    private final void initView() {
        TextView textView = zQo6G().zYD7SXW6;
        AOTPBottomSheetDetails aOTPBottomSheetDetails = this.bottomSheetDetails;
        AOTPBottomSheetDetails aOTPBottomSheetDetails2 = null;
        if (aOTPBottomSheetDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails = null;
        }
        textView.setText(aOTPBottomSheetDetails.getHeading());
        TextView textView2 = zQo6G().dNE3s;
        AOTPBottomSheetDetails aOTPBottomSheetDetails3 = this.bottomSheetDetails;
        if (aOTPBottomSheetDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails3 = null;
        }
        textView2.setText(wavr5b6k.AAnYcst.eszJ2B0a(aOTPBottomSheetDetails3.getSubHeading(), 0));
        zQo6G().dNE3s.setMovementMethod(LinkMovementMethod.getInstance());
        TextView subHeading = zQo6G().dNE3s;
        Intrinsics.checkNotNullExpressionValue(subHeading, "subHeading");
        ExtensionsKt.uTIfLNK0(subHeading);
        ImageView imageView = zQo6G().vo5p9AUA;
        AOTPBottomSheetDetails aOTPBottomSheetDetails4 = this.bottomSheetDetails;
        if (aOTPBottomSheetDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails4 = null;
        }
        imageView.setVisibility(aOTPBottomSheetDetails4.getShowCloseIcon() ? 0 : 8);
        zQo6G().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: Yn.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VVpVRy.ncaY0ovd(this.njNibPNp, view);
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: Yn.JQAVH
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    VVpVRy.kizXFy(this.njNibPNp, dialogInterface);
                }
            });
        }
        AOTPBottomSheetDetails aOTPBottomSheetDetails5 = this.bottomSheetDetails;
        if (aOTPBottomSheetDetails5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails5 = null;
        }
        if (!aOTPBottomSheetDetails5.getShowErrorIcon()) {
            zQo6G().xINpNt2d.setPadding(0, 0, 0, 0);
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context = zQo6G().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRBJd1xA = mY3jR.eszJ2B0a(context).bJd1xA("TPAP_UPI", "AOTP_BOTTOM_SHEET");
        AOTPBottomSheetDetails aOTPBottomSheetDetails6 = this.bottomSheetDetails;
        if (aOTPBottomSheetDetails6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails6 = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRBJd1xA, Integer.valueOf(aOTPBottomSheetDetails6.getImageIcon()), null, 2, null);
        int i10 = net.one97.paytm.upi.Lx1jI.ic_upi_aotp_aadhar;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), zQo6G().xINpNt2d, null, 2, null);
        AOTPBottomSheetDetails aOTPBottomSheetDetails7 = this.bottomSheetDetails;
        if (aOTPBottomSheetDetails7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails7 = null;
        }
        int i11 = AAnYcst.eszJ2B0a[aOTPBottomSheetDetails7.getStatusType().ordinal()];
        if (i11 != 1) {
            if (i11 == 2) {
                zQo6G().vskcqLTQ.yxejkub();
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                AOTPBottomSheetDetails aOTPBottomSheetDetails8 = this.bottomSheetDetails;
                if (aOTPBottomSheetDetails8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
                    aOTPBottomSheetDetails8 = null;
                }
                if (aOTPBottomSheetDetails8.getShowErrorIcon()) {
                    zQo6G().xINpNt2d.setBackgroundResource(net.one97.paytm.upi.Lx1jI.upi_bg_circle_red);
                    ImageView errorIndicator = zQo6G().gmzPK;
                    Intrinsics.checkNotNullExpressionValue(errorIndicator, "errorIndicator");
                    ZKBAd.osx7Pl0E(errorIndicator);
                }
            }
        }
        AOTPBottomSheetDetails aOTPBottomSheetDetails9 = this.bottomSheetDetails;
        if (aOTPBottomSheetDetails9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails9 = null;
        }
        final ButtonDetails primaryButton = aOTPBottomSheetDetails9.getPrimaryButton();
        if (primaryButton != null) {
            TextView primaryButton2 = zQo6G().fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(primaryButton2, "primaryButton");
            primaryButton2.setText(primaryButton.getText());
            primaryButton2.setOnClickListener(new View.OnClickListener() { // from class: Yn.Lx1jI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VVpVRy.eKMa02P(primaryButton, view);
                }
            });
            Context context2 = getContext();
            if (context2 != null) {
                int iAXYSYCVY = Xn.MY3jR.aXYSYCVY(context2, net.one97.paytm.upi.W7Cnq5.backgroundPrimaryStrong);
                int iAXYSYCVY2 = Xn.MY3jR.aXYSYCVY(context2, net.one97.paytm.upi.W7Cnq5.textPrimaryMedium);
                int iAXYSYCVY3 = Xn.MY3jR.aXYSYCVY(context2, net.one97.paytm.upi.W7Cnq5.textUniversalStrong);
                int i12 = AAnYcst.aXYSYCVY[primaryButton.getButtonType().ordinal()];
                if (i12 == 1) {
                    primaryButton2.setTextColor(iAXYSYCVY2);
                } else if (i12 == 2) {
                    primaryButton2.setTextColor(iAXYSYCVY3);
                    primaryButton2.setBackgroundResource(net.one97.paytm.upi.Lx1jI.upi_setmpin_cta_capsule_ripple);
                    primaryButton2.setBackgroundTintList(ColorStateList.valueOf(iAXYSYCVY));
                } else {
                    if (i12 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    primaryButton2.setBackgroundResource(net.one97.paytm.upi.Lx1jI.upi_setmpin_border_capsule_bg);
                    primaryButton2.setTextColor(iAXYSYCVY2);
                }
            }
            ZKBAd.osx7Pl0E(primaryButton2);
        }
        AOTPBottomSheetDetails aOTPBottomSheetDetails10 = this.bottomSheetDetails;
        if (aOTPBottomSheetDetails10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
        } else {
            aOTPBottomSheetDetails2 = aOTPBottomSheetDetails10;
        }
        final ButtonDetails secondaryButton = aOTPBottomSheetDetails2.getSecondaryButton();
        if (secondaryButton != null) {
            TextView secondaryButton2 = zQo6G().pz7TsV;
            Intrinsics.checkNotNullExpressionValue(secondaryButton2, "secondaryButton");
            secondaryButton2.setText(secondaryButton.getText());
            secondaryButton2.setOnClickListener(new View.OnClickListener() { // from class: Yn.Bv3FS
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VVpVRy.yhZm6(secondaryButton, view);
                }
            });
            Context context3 = getContext();
            if (context3 != null) {
                int iAXYSYCVY4 = Xn.MY3jR.aXYSYCVY(context3, net.one97.paytm.upi.W7Cnq5.backgroundPrimaryStrong);
                int iAXYSYCVY5 = Xn.MY3jR.aXYSYCVY(context3, net.one97.paytm.upi.W7Cnq5.textPrimaryMedium);
                int iAXYSYCVY6 = Xn.MY3jR.aXYSYCVY(context3, net.one97.paytm.upi.W7Cnq5.textUniversalStrong);
                int i13 = AAnYcst.aXYSYCVY[secondaryButton.getButtonType().ordinal()];
                if (i13 == 1) {
                    secondaryButton2.setTextColor(iAXYSYCVY5);
                } else if (i13 == 2) {
                    secondaryButton2.setTextColor(iAXYSYCVY6);
                    secondaryButton2.setBackgroundResource(net.one97.paytm.upi.Lx1jI.upi_setmpin_cta_capsule_ripple);
                    secondaryButton2.setBackgroundTintList(ColorStateList.valueOf(iAXYSYCVY4));
                } else {
                    if (i13 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    secondaryButton2.setBackgroundResource(net.one97.paytm.upi.Lx1jI.upi_setmpin_border_capsule_bg);
                    secondaryButton2.setTextColor(iAXYSYCVY5);
                }
            }
            ZKBAd.osx7Pl0E(secondaryButton2);
        }
    }

    public static final void kizXFy(VVpVRy vVpVRy, DialogInterface dialogInterface) {
        if (vVpVRy.isBackClicked) {
            return;
        }
        AOTPBottomSheetDetails aOTPBottomSheetDetails = vVpVRy.bottomSheetDetails;
        if (aOTPBottomSheetDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails = null;
        }
        aOTPBottomSheetDetails.getOnGreyAreaClick().invoke();
    }

    public static final boolean nZA6mbkU(VVpVRy vVpVRy, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        AOTPBottomSheetDetails aOTPBottomSheetDetails = vVpVRy.bottomSheetDetails;
        AOTPBottomSheetDetails aOTPBottomSheetDetails2 = null;
        if (aOTPBottomSheetDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails = null;
        }
        if (aOTPBottomSheetDetails.getEnableBack()) {
            vVpVRy.isBackClicked = true;
            AOTPBottomSheetDetails aOTPBottomSheetDetails3 = vVpVRy.bottomSheetDetails;
            if (aOTPBottomSheetDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
                aOTPBottomSheetDetails3 = null;
            }
            aOTPBottomSheetDetails3.getOnBackClick().invoke();
        }
        AOTPBottomSheetDetails aOTPBottomSheetDetails4 = vVpVRy.bottomSheetDetails;
        if (aOTPBottomSheetDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
        } else {
            aOTPBottomSheetDetails2 = aOTPBottomSheetDetails4;
        }
        return !aOTPBottomSheetDetails2.getEnableBack();
    }

    public static final void ncaY0ovd(VVpVRy vVpVRy, View view) {
        AOTPBottomSheetDetails aOTPBottomSheetDetails = vVpVRy.bottomSheetDetails;
        if (aOTPBottomSheetDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
            aOTPBottomSheetDetails = null;
        }
        aOTPBottomSheetDetails.getOnCloseClick().invoke();
        vVpVRy.dismissAllowingStateLoss();
    }

    public static final void yhZm6(ButtonDetails buttonDetails, View view) {
        buttonDetails.getButtonClick().invoke();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        AOTPBottomSheetDetails aOTPBottomSheetDetails = null;
        if ((arguments != null ? (AOTPBottomSheetDetails) arguments.getParcelable(xINpNt2d) : null) != null) {
            Bundle arguments2 = getArguments();
            AOTPBottomSheetDetails aOTPBottomSheetDetails2 = arguments2 != null ? (AOTPBottomSheetDetails) arguments2.getParcelable(xINpNt2d) : null;
            Intrinsics.checkNotNull(aOTPBottomSheetDetails2, "null cannot be cast to non-null type net.one97.paytm.upi.onboarding.profile.adhaar.utils.AOTPBottomSheetDetails");
            this.bottomSheetDetails = aOTPBottomSheetDetails2;
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: Yn.W7Cnq5
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return VVpVRy.nZA6mbkU(this.njNibPNp, dialogInterface, i10, keyEvent);
            }
        });
        AOTPBottomSheetDetails aOTPBottomSheetDetails3 = this.bottomSheetDetails;
        if (aOTPBottomSheetDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetDetails");
        } else {
            aOTPBottomSheetDetails = aOTPBottomSheetDetails3;
        }
        bottomSheetDialog.setCanceledOnTouchOutside(aOTPBottomSheetDetails.getShowCloseIcon());
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Yn.GU39Hcg
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                VVpVRy.awwDYus(bottomSheetDialog, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        sxFvHXY(Jg4Z0Io9.eLbhX59K(inflater, container, false));
        initView();
        ConstraintLayout root = zQo6G().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy
    public void show(FragmentManager manager, String tag) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            UvR31Td uvR31TdRtsRj = manager.rtsRj();
            Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
            uvR31TdRtsRj.ivfTYNl(this, tag);
            uvR31TdRtsRj.qLLw0g();
        } catch (IllegalStateException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final void sxFvHXY(Jg4Z0Io9 jg4Z0Io9) {
        Intrinsics.checkNotNullParameter(jg4Z0Io9, "<set-?>");
        this.binding = jg4Z0Io9;
    }

    public final Jg4Z0Io9 zQo6G() {
        Jg4Z0Io9 jg4Z0Io9 = this.binding;
        if (jg4Z0Io9 != null) {
            return jg4Z0Io9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }
}
