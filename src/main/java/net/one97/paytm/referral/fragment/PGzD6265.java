package net.one97.paytm.referral.fragment;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.HttpStatusCodes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.referral.viewmodel.ContactReferralViewModel;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class PGzD6265 extends p562sd.W7Cnq5 implements View.OnClickListener {
    public ConstraintLayout dNE3s;
    public ConstraintLayout fdmP9GD;
    public final ContactReferralViewModel gmzPK;
    public AppCompatImageView i2VlO;
    public final Fragment njNibPNp;
    public AppCompatImageView pz7TsV;
    public Function1 vo5p9AUA;
    public ConstraintLayout vskcqLTQ;
    public ConstraintLayout xINpNt2d;
    public ConstraintLayout zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ BottomSheetBehavior eszJ2B0a;

        public MY3jR(BottomSheetBehavior bottomSheetBehavior) {
            this.eszJ2B0a = bottomSheetBehavior;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 1) {
                this.eszJ2B0a.setState(3);
            }
        }
    }

    public PGzD6265(Fragment fragment, Function1 clickEvent, ContactReferralViewModel contactReferralViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(clickEvent, "clickEvent");
        Intrinsics.checkNotNullParameter(contactReferralViewModel, "contactReferralViewModel");
        this.njNibPNp = fragment;
        this.vo5p9AUA = clickEvent;
        this.gmzPK = contactReferralViewModel;
    }

    public static final void dxmdhl6(DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        Intrinsics.checkNotNull(frameLayout);
        BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        bottomSheetBehaviorFrom.setState(3);
        bottomSheetBehaviorFrom.addBottomSheetCallback(new MY3jR(bottomSheetBehaviorFrom));
    }

    public static final boolean oXxpXY(PGzD6265 pGzD6265, View view) {
        Fragment fragment = pGzD6265.njNibPNp;
        if (fragment instanceof ContactReferralLandingFragment) {
            ((ContactReferralLandingFragment) fragment).fHcjTPEy("code_copied", pGzD6265.gmzPK.getIsMultiReferralScreen() ? "contact_section" : "referral new screen", ((ContactReferralLandingFragment) pGzD6265.njNibPNp).b4SuACK(), pGzD6265.gmzPK.getIsMultiReferralScreen() ? "/referral_landing_r3" : "/referral_landing_r2");
        }
        Context context = pGzD6265.getContext();
        if (context == null) {
            return true;
        }
        CommonMethods.Companion.mK94T(CommonMethods.eszJ2B0a, context, pGzD6265.gmzPK.rJf1uA1G(), false, 4, null);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        AppCompatImageView appCompatImageView = this.i2VlO;
        if (Intrinsics.areEqual(numValueOf, appCompatImageView != null ? Integer.valueOf(appCompatImageView.getId()) : null)) {
            dismiss();
            return;
        }
        ConstraintLayout constraintLayout = this.dNE3s;
        if (Intrinsics.areEqual(numValueOf, constraintLayout != null ? Integer.valueOf(constraintLayout.getId()) : null)) {
            this.vo5p9AUA.invoke(Integer.valueOf(HttpStatusCodes.STATUS_CODE_SEE_OTHER));
            dismiss();
            return;
        }
        ConstraintLayout constraintLayout2 = this.zYD7SXW6;
        if (Intrinsics.areEqual(numValueOf, constraintLayout2 != null ? Integer.valueOf(constraintLayout2.getId()) : null)) {
            this.vo5p9AUA.invoke(302);
            dismiss();
            return;
        }
        ConstraintLayout constraintLayout3 = this.xINpNt2d;
        if (Intrinsics.areEqual(numValueOf, constraintLayout3 != null ? Integer.valueOf(constraintLayout3.getId()) : null)) {
            this.vo5p9AUA.invoke(109);
            dismiss();
            return;
        }
        ConstraintLayout constraintLayout4 = this.fdmP9GD;
        if (Intrinsics.areEqual(numValueOf, constraintLayout4 != null ? Integer.valueOf(constraintLayout4.getId()) : null)) {
            this.vo5p9AUA.invoke(123);
            dismiss();
            return;
        }
        ConstraintLayout constraintLayout5 = this.vskcqLTQ;
        if (Intrinsics.areEqual(numValueOf, constraintLayout5 != null ? Integer.valueOf(constraintLayout5.getId()) : null)) {
            this.vo5p9AUA.invoke(Integer.valueOf(HttpStatusCodes.STATUS_CODE_SEE_OTHER));
            dismiss();
            return;
        }
        AppCompatImageView appCompatImageView2 = this.pz7TsV;
        if (Intrinsics.areEqual(numValueOf, appCompatImageView2 != null ? Integer.valueOf(appCompatImageView2.getId()) : null)) {
            LksRT6 lksRT6 = new LksRT6(this.njNibPNp);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            lksRT6.show(((AppCompatActivity) activity).getSupportFragmentManager(), "t_and_c");
            dismiss();
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, Mp.JQAVH.referral_bottom_sheet_theme);
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        net.one97.paytm.vipcashback.utils.LNd998w lNd998w = net.one97.paytm.vipcashback.utils.LNd998w.eszJ2B0a;
        lNd998w.osx7Pl0E(requireActivity().getCurrentFocus());
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        lNd998w.eLbhX59K(bottomSheetDialog);
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: net.one97.paytm.referral.fragment.RkdvoZ
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                PGzD6265.dxmdhl6(dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(Mp.GU39Hcg.bottomsheet_share_your_referral, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.dNE3s = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clShareReferralCode);
        this.i2VlO = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.acivCross);
        this.zYD7SXW6 = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clShareOptionWhatsApp);
        this.xINpNt2d = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clShareOptionSms);
        this.fdmP9GD = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clShareOptionQr);
        this.vskcqLTQ = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clShareOptionMore);
        this.pz7TsV = (AppCompatImageView) view.findViewById(Mp.W7Cnq5.acivEdit);
        p587t7.MY3jR mY3jR = p587t7.MY3jR.eszJ2B0a;
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.shareOptionWhatsAppImage);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        mY3jR.eLbhX59K("whatsappreferralOld.png", (AppCompatImageView) viewFindViewById, null);
        View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.shareOptionSmsImage);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        mY3jR.eLbhX59K("smsreferralOld.png", (AppCompatImageView) viewFindViewById2, null);
        View viewFindViewById3 = view.findViewById(Mp.W7Cnq5.shareOptionQrImage);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        mY3jR.eLbhX59K("scan.png", (AppCompatImageView) viewFindViewById3, null);
        View viewFindViewById4 = view.findViewById(Mp.W7Cnq5.shareOptionMoreImage);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatImageView");
        mY3jR.eLbhX59K("morereferralOld.png", (AppCompatImageView) viewFindViewById4, null);
        ConstraintLayout constraintLayout2 = this.dNE3s;
        if (constraintLayout2 != null) {
            constraintLayout2.setOnClickListener(this);
        }
        AppCompatImageView appCompatImageView = this.i2VlO;
        if (appCompatImageView != null) {
            appCompatImageView.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout3 = this.zYD7SXW6;
        if (constraintLayout3 != null) {
            constraintLayout3.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout4 = this.xINpNt2d;
        if (constraintLayout4 != null) {
            constraintLayout4.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout5 = this.fdmP9GD;
        if (constraintLayout5 != null) {
            constraintLayout5.setOnClickListener(this);
        }
        ConstraintLayout constraintLayout6 = this.vskcqLTQ;
        if (constraintLayout6 != null) {
            constraintLayout6.setOnClickListener(this);
        }
        AppCompatImageView appCompatImageView2 = this.pz7TsV;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setOnClickListener(this);
        }
        Context context = getContext();
        if (context != null) {
            ConstraintLayout constraintLayout7 = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clMainBottomSheet);
            CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
            constraintLayout7.setBackground(companion.htsFy(context, -1, xbU7b.eLbhX59K(view, Mp.RFQ3AA8.backgroundOffsetWeak), 25.0f, 25.0f, 0.0f, 0.0f, -1, -1));
            ConstraintLayout constraintLayout8 = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.clShareOptions);
            int i10 = Mp.RFQ3AA8.surface2;
            int iELbhX59K = xbU7b.eLbhX59K(view, i10);
            int i11 = Mp.RFQ3AA8.borderNeutralWeak;
            constraintLayout8.setBackground(companion.pXVfQS(iELbhX59K, 18.0f, 18.0f, 2, xbU7b.eLbhX59K(view, i11)));
            ConstraintLayout constraintLayout9 = this.dNE3s;
            if (constraintLayout9 != null) {
                constraintLayout9.setBackground(companion.pXVfQS(xbU7b.eLbhX59K(view, i10), 18.0f, 18.0f, 2, xbU7b.eLbhX59K(view, i11)));
            }
            if (!net.one97.paytm.referral.utility.Lx1jI.eszJ2B0a.osx7Pl0E("com.whatsapp", context) && (constraintLayout = this.zYD7SXW6) != null) {
                constraintLayout.setVisibility(8);
            }
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(Mp.W7Cnq5.actvReferralCode);
        if (appCompatTextView != null) {
            appCompatTextView.setText(this.gmzPK.rJf1uA1G());
        }
        if (this.gmzPK.gSaZIdj()) {
            AppCompatImageView appCompatImageView3 = this.pz7TsV;
            if (appCompatImageView3 != null) {
                appCompatImageView3.setVisibility(0);
            }
        } else {
            AppCompatImageView appCompatImageView4 = this.pz7TsV;
            if (appCompatImageView4 != null) {
                appCompatImageView4.setVisibility(8);
            }
        }
        ConstraintLayout constraintLayout10 = this.dNE3s;
        if (constraintLayout10 != null) {
            constraintLayout10.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.one97.paytm.referral.fragment.IMpOqqn
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return PGzD6265.oXxpXY(this.njNibPNp, view2);
                }
            });
        }
    }
}
