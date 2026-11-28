package com.paytm.android.pd.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.paytm.android.ebd.ui.EBDTextInputEditText;
import com.paytm.android.ebd.ui.EBDTextInputLayout;
import com.paytm.android.ebd.view.Ctz0A;
import com.paytm.android.ebd.viewmodel.EBDViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class EbdLayoutBinding extends androidx.databinding.VI3TfJlk {
    public final EBDTextInputLayout bankAccountNumber;
    public final Barrier barrierCopySection;
    public final ConstraintLayout clSubParentContainer;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final EBDTextInputEditText etReceiverName;
    public final LayoutEbdGetCopiedTextBinding getCopiedTextTop;
    public final ImageView ivBackButton;
    public final AppCompatImageView ivBankLogo;
    public final ImageView ivCopyBtn;
    public final Gyx10a logoContainer;
    protected Ctz0A mFragment;
    protected EBDViewModel mViewModel;
    public final CoordinatorLayout nsvParent;
    public final ProceedButtonLayoutBinding proceedButtonTop;
    public final EBDTextInputLayout ptilAccountHolderName;
    public final EBDTextInputLayout ptilBankName;
    public final EBDTextInputLayout ptilIFSC;
    public final ConstraintLayout rootView;
    public final RecyclerView rvChats;
    public final EbdShimmerLayoutBinding shimmerMtEbdLayout;
    public final Space spaceInScrollView;
    public final Space spaceLogo;
    public final AppBarLayout toolbarContainer;
    public final ConstraintLayout toolbarRootContainer;
    public final AppCompatTextView tvBankName;
    public final AppCompatTextView tvBankNameHelperLabel;
    public final LayoutEbdCopiedTextBinding tvCopiedText;
    public final AppCompatTextView tvIfscHelperText;
    public final AppCompatTextView tvLabelChangeBank;
    public final AppCompatTextView tvLabelIFSC;

    public EbdLayoutBinding(Object obj, View view, int i10, EBDTextInputLayout eBDTextInputLayout, Barrier barrier, ConstraintLayout constraintLayout, CollapsingToolbarLayout collapsingToolbarLayout, EBDTextInputEditText eBDTextInputEditText, LayoutEbdGetCopiedTextBinding layoutEbdGetCopiedTextBinding, ImageView imageView, AppCompatImageView appCompatImageView, ImageView imageView2, Gyx10a gyx10a, CoordinatorLayout coordinatorLayout, ProceedButtonLayoutBinding proceedButtonLayoutBinding, EBDTextInputLayout eBDTextInputLayout2, EBDTextInputLayout eBDTextInputLayout3, EBDTextInputLayout eBDTextInputLayout4, ConstraintLayout constraintLayout2, RecyclerView recyclerView, EbdShimmerLayoutBinding ebdShimmerLayoutBinding, Space space, Space space2, AppBarLayout appBarLayout, ConstraintLayout constraintLayout3, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, LayoutEbdCopiedTextBinding layoutEbdCopiedTextBinding, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, AppCompatTextView appCompatTextView5) {
        super(obj, view, i10);
        this.bankAccountNumber = eBDTextInputLayout;
        this.barrierCopySection = barrier;
        this.clSubParentContainer = constraintLayout;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.etReceiverName = eBDTextInputEditText;
        this.getCopiedTextTop = layoutEbdGetCopiedTextBinding;
        this.ivBackButton = imageView;
        this.ivBankLogo = appCompatImageView;
        this.ivCopyBtn = imageView2;
        this.logoContainer = gyx10a;
        this.nsvParent = coordinatorLayout;
        this.proceedButtonTop = proceedButtonLayoutBinding;
        this.ptilAccountHolderName = eBDTextInputLayout2;
        this.ptilBankName = eBDTextInputLayout3;
        this.ptilIFSC = eBDTextInputLayout4;
        this.rootView = constraintLayout2;
        this.rvChats = recyclerView;
        this.shimmerMtEbdLayout = ebdShimmerLayoutBinding;
        this.spaceInScrollView = space;
        this.spaceLogo = space2;
        this.toolbarContainer = appBarLayout;
        this.toolbarRootContainer = constraintLayout3;
        this.tvBankName = appCompatTextView;
        this.tvBankNameHelperLabel = appCompatTextView2;
        this.tvCopiedText = layoutEbdCopiedTextBinding;
        this.tvIfscHelperText = appCompatTextView3;
        this.tvLabelChangeBank = appCompatTextView4;
        this.tvLabelIFSC = appCompatTextView5;
    }

    public static EbdLayoutBinding bind(View view) {
        androidx.databinding.W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static EbdLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Ctz0A getFragment() {
        return this.mFragment;
    }

    public EBDViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setFragment(Ctz0A ctz0A);

    public abstract void setViewModel(EBDViewModel eBDViewModel);

    @Deprecated
    public static EbdLayoutBinding bind(View view, Object obj) {
        return (EbdLayoutBinding) androidx.databinding.VI3TfJlk.bind(obj, view, p760z3.VVpVRy.ebd_layout);
    }

    @Deprecated
    public static EbdLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (EbdLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.ebd_layout, viewGroup, z10, obj);
    }

    public static EbdLayoutBinding inflate(LayoutInflater layoutInflater) {
        androidx.databinding.W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static EbdLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (EbdLayoutBinding) androidx.databinding.VI3TfJlk.inflateInternal(layoutInflater, p760z3.VVpVRy.ebd_layout, null, false, obj);
    }
}
