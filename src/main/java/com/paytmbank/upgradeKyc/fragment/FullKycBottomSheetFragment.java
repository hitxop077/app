package com.paytmbank.upgradeKyc.fragment;

import S8.SFMiYa;
import S8.U080F;
import S8.VI3TfJlk;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.upgradeKyc.activity.KYCConstants;
import com.paytmbank.upgradeKyc.activity.KYCNavigationActivity;
import com.paytmbank.upgradeKyc.fragment.FullKycBottomSheetFragment;
import com.paytmbank.upgradeKyc.helper.GTMConstants;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R(\u0010.\u001a\b\u0012\u0002\b\u0003\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00104\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010#\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/paytmbank/upgradeKyc/fragment/FullKycBottomSheetFragment;", "Lsd/W7Cnq5;", "Lcom/paytmbank/upgradeKyc/kyclibalias/KYCBaseBottomSheetDialogFragment;", "<init>", "()V", "", "setUpBehaviorCallBack", "Landroid/view/View;", SFConstants.VIEW, "initViews", "(Landroid/view/View;)V", "setCashBackText", "startWebViewActivityForKnowMore", "checkMandatoryOptions", "openUpgradeKycActivity", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/widget/Button;", "mBtnCompleteKyc", "Landroid/widget/Button;", "getMBtnCompleteKyc", "()Landroid/widget/Button;", "setMBtnCompleteKyc", "(Landroid/widget/Button;)V", "Landroid/widget/TextView;", "mTvDoItLater", "Landroid/widget/TextView;", "mTvKnowMore", "mEarnCashBackTv", "Landroid/widget/ImageView;", "mIvCross", "Landroid/widget/ImageView;", "getMIvCross", "()Landroid/widget/ImageView;", "setMIvCross", "(Landroid/widget/ImageView;)V", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "behavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "getBehavior", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "setBehavior", "(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V", "mTvKnmEarnCashBack", "getMTvKnmEarnCashBack", "()Landroid/widget/TextView;", "setMTvKnmEarnCashBack", "(Landroid/widget/TextView;)V", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullKycBottomSheetFragment extends W7Cnq5 {
    private BottomSheetBehavior<?> behavior;
    private Button mBtnCompleteKyc;
    private TextView mEarnCashBackTv;
    private ImageView mIvCross;
    private TextView mTvDoItLater;
    private TextView mTvKnmEarnCashBack;
    private TextView mTvKnowMore;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends BottomSheetBehavior.W7Cnq5 {
        public MY3jR() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            UpgradeKycGTMHelper companion;
            BottomSheetBehavior<?> behavior;
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 1) {
                UpgradeKycGTMHelper.Companion companion2 = UpgradeKycGTMHelper.INSTANCE;
                if (companion2.getInstance() == null || (companion = companion2.getInstance()) == null || !companion.getBoolean(GTMConstants.FULL_KYC_POP_UP_MANDATE, false) || (behavior = FullKycBottomSheetFragment.this.getBehavior()) == null) {
                    return;
                }
                behavior.setState(3);
            }
        }
    }

    private final void checkMandatoryOptions() {
        Dialog dialog;
        Dialog dialog2;
        UpgradeKycGTMHelper companion;
        UpgradeKycGTMHelper.Companion companion2 = UpgradeKycGTMHelper.INSTANCE;
        if ((companion2.getInstance() == null || (companion = companion2.getInstance()) == null) ? false : companion.getBoolean(GTMConstants.FULL_KYC_POP_UP_MANDATE, false)) {
            ImageView imageView = this.mIvCross;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (getDialog() == null || (dialog2 = getDialog()) == null) {
                return;
            }
            dialog2.setCanceledOnTouchOutside(false);
            return;
        }
        ImageView imageView2 = this.mIvCross;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (getDialog() == null || (dialog = getDialog()) == null) {
            return;
        }
        dialog.setCanceledOnTouchOutside(true);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005d  */
    private final void initViews(View view) {
        UpgradeKycGTMHelper companion;
        this.mBtnCompleteKyc = (Button) view.findViewById(SFMiYa.full_kyc_complete_kyc_btn);
        this.mTvDoItLater = (TextView) view.findViewById(SFMiYa.full_kyc_do_it_later_tv);
        this.mIvCross = (ImageView) view.findViewById(SFMiYa.full_kyc_cross_iv);
        this.mTvKnowMore = (TextView) view.findViewById(SFMiYa.full_kyc_know_more_tv);
        this.mEarnCashBackTv = (TextView) view.findViewById(SFMiYa.full_kyc_yellow_strip_complete_kyc_tv);
        if (getActivity() != null) {
            UpgradeKycGTMHelper.Companion companion2 = UpgradeKycGTMHelper.INSTANCE;
            if (companion2.getInstance() == null || (companion = companion2.getInstance()) == null || !companion.getBoolean(GTMConstants.KEY_SHOULD_SHOW_CASHBACK_VIEW, true)) {
                ((RelativeLayout) view.findViewById(SFMiYa.full_kyc_yellow_strip_lyt)).setVisibility(0);
            } else {
                ((RelativeLayout) view.findViewById(SFMiYa.full_kyc_yellow_strip_lyt)).setVisibility(8);
            }
        } else {
            ((RelativeLayout) view.findViewById(SFMiYa.full_kyc_yellow_strip_lyt)).setVisibility(0);
        }
        checkMandatoryOptions();
        setCashBackText();
        Button button = this.mBtnCompleteKyc;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: U8.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FullKycBottomSheetFragment.initViews$lambda$3(this.njNibPNp, view2);
                }
            });
        }
        ImageView imageView = this.mIvCross;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: U8.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    FullKycBottomSheetFragment.initViews$lambda$5(this.njNibPNp, view2);
                }
            });
        }
        TextView textView = this.mTvKnowMore;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: U8.LNd998w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.njNibPNp.startWebViewActivityForKnowMore();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$3(FullKycBottomSheetFragment fullKycBottomSheetFragment, View view) {
        FragmentActivity activity = fullKycBottomSheetFragment.getActivity();
        if (activity != null) {
            UpgradeKycHelper.INSTANCE.getUpgradeKycListener().sendNewCustomGTMEventsWithMultipleLabel(activity, "complete_full_kyc_popup", "complete_kyc_clicked", new ArrayList<>(), "", "/full-kyc/popup/", "kyc");
        }
        fullKycBottomSheetFragment.openUpgradeKycActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViews$lambda$5(FullKycBottomSheetFragment fullKycBottomSheetFragment, View view) {
        FragmentActivity activity = fullKycBottomSheetFragment.getActivity();
        if (activity != null) {
            UpgradeKycHelper.INSTANCE.getUpgradeKycListener().sendNewCustomGTMEventsWithMultipleLabel(activity, "complete_full_kyc_popup", "popup_closed", new ArrayList<>(), "", "/full-kyc/popup/", "kyc");
        }
        fullKycBottomSheetFragment.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$0(FullKycBottomSheetFragment fullKycBottomSheetFragment, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(g13xi.W7Cnq5.design_bottom_sheet);
        if (viewFindViewById != null) {
            fullKycBottomSheetFragment.behavior = BottomSheetBehavior.from(viewFindViewById);
        }
        fullKycBottomSheetFragment.setUpBehaviorCallBack();
    }

    private final void openUpgradeKycActivity() {
        Intent intent = new Intent(getActivity(), (Class<?>) KYCNavigationActivity.class);
        intent.putExtra(KYCConstants.EXTRA_PAGE_CALLED_FOR, 8);
        startActivity(intent);
        dismissAllowingStateLoss();
    }

    private final void setCashBackText() {
        UpgradeKycGTMHelper companion;
        UpgradeKycGTMHelper.Companion companion2 = UpgradeKycGTMHelper.INSTANCE;
        String string = null;
        if (companion2.getInstance() != null && (companion = companion2.getInstance()) != null) {
            string = companion.getString(GTMConstants.KEY_CASHBACK_KYC_TEXT);
        }
        TextView textView = this.mEarnCashBackTv;
        if (textView != null) {
            textView.setText(string);
        }
    }

    private final void setUpBehaviorCallBack() {
        MY3jR mY3jR = new MY3jR();
        BottomSheetBehavior<?> bottomSheetBehavior = this.behavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.addBottomSheetCallback(mY3jR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startWebViewActivityForKnowMore() {
        UpgradeKycGTMHelper companion;
        UpgradeKycGTMHelper.Companion companion2 = UpgradeKycGTMHelper.INSTANCE;
        Intent intent = null;
        String string = (companion2.getInstance() == null || (companion = companion2.getInstance()) == null) ? null : companion.getString(GTMConstants.URL_KYC_KNOW_MORE);
        if (com.paytmbank.upgradeKyc.MY3jR.eszJ2B0a.q1ORKN(string)) {
            try {
                intent = new Intent(getActivity(), Class.forName(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getEmbedWebViewClassName()));
            } catch (ClassNotFoundException unused) {
            }
            if (intent != null) {
                intent.putExtra("url", string);
                int i10 = VI3TfJlk.link_your_aadhaar;
                intent.putExtra("title", getString(i10));
                intent.putExtra("From", getString(i10));
                intent.putExtra("Close", true);
                startActivity(intent);
            }
        }
    }

    public final BottomSheetBehavior<?> getBehavior() {
        return this.behavior;
    }

    public final Button getMBtnCompleteKyc() {
        return this.mBtnCompleteKyc;
    }

    public final ImageView getMIvCross() {
        return this.mIvCross;
    }

    public final TextView getMTvKnmEarnCashBack() {
        return this.mTvKnmEarnCashBack;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: U8.MY3jR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                FullKycBottomSheetFragment.onCreateDialog$lambda$0(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(U080F.fragment_full_kyc_bottom_sheet, container, false);
        Intrinsics.checkNotNull(viewInflate);
        initViews(viewInflate);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            UpgradeKycHelper.INSTANCE.getUpgradeKycListener().sendOpenScreenWithDeviceInfo("/full-kyc/popup", "kyc", activity);
        }
        return viewInflate;
    }

    public final void setBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        this.behavior = bottomSheetBehavior;
    }

    public final void setMBtnCompleteKyc(Button button) {
        this.mBtnCompleteKyc = button;
    }

    public final void setMIvCross(ImageView imageView) {
        this.mIvCross = imageView;
    }

    public final void setMTvKnmEarnCashBack(TextView textView) {
        this.mTvKnmEarnCashBack = textView;
    }
}
