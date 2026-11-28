package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Gyx10a;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ProfileContainerLayoutBinding extends VI3TfJlk {
    public final ConstraintLayout accProfileContainer;
    public final LinearLayout accProfileContainerLayout;
    public final ShimmerFrameLayout accProfileShimmerContainer;
    public final ConstraintLayout accShimmerClParent;
    public final TextView actionButton;
    public final View bottomPaddingView;
    public final ImageView cameraIcon;
    public final AppCompatTextView copyUpiIv;
    public final LinearLayout dynamicLayoutShareDownload;
    public final View errorViewBg;
    public final Group errorViewGroup;
    public final Gyx10a firstRowStub;
    public final View groupProfileDetail;
    public final TextView icUserNameImg;
    public final ImageView ivLeftNavi;
    public final View ivLeftNaviShimmer;
    public final AppCompatImageView ivPaytmLogo;
    public final TextView linkedBankCtaTv;
    public final ImageView linkedBankIv;
    public final TextView linkedBankTv;
    public final View linkedBankView;
    public final AppCompatTextView lnNameTv;
    public final ImageView qrCodeImageView;
    public final View qrCodeImageViewBg;
    public final View qrCodeShimmerBgView;
    public final AppCompatTextView qrFailedTV;
    public final Gyx10a secondRowStub;
    public final ProgressBar shareProgressBar;
    public final View textShimmer1;
    public final View textShimmer3;
    public final View textShimmer4;
    public final View textShimmer5;
    public final TextView upiIdTv;
    public final View upiIdView;

    public ProfileContainerLayoutBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, LinearLayout linearLayout, ShimmerFrameLayout shimmerFrameLayout, ConstraintLayout constraintLayout2, TextView textView, View view2, ImageView imageView, AppCompatTextView appCompatTextView, LinearLayout linearLayout2, View view3, Group group, Gyx10a gyx10a, View view4, TextView textView2, ImageView imageView2, View view5, AppCompatImageView appCompatImageView, TextView textView3, ImageView imageView3, TextView textView4, View view6, AppCompatTextView appCompatTextView2, ImageView imageView4, View view7, View view8, AppCompatTextView appCompatTextView3, Gyx10a gyx10a2, ProgressBar progressBar, View view9, View view10, View view11, View view12, TextView textView5, View view13) {
        super(obj, view, i10);
        this.accProfileContainer = constraintLayout;
        this.accProfileContainerLayout = linearLayout;
        this.accProfileShimmerContainer = shimmerFrameLayout;
        this.accShimmerClParent = constraintLayout2;
        this.actionButton = textView;
        this.bottomPaddingView = view2;
        this.cameraIcon = imageView;
        this.copyUpiIv = appCompatTextView;
        this.dynamicLayoutShareDownload = linearLayout2;
        this.errorViewBg = view3;
        this.errorViewGroup = group;
        this.firstRowStub = gyx10a;
        this.groupProfileDetail = view4;
        this.icUserNameImg = textView2;
        this.ivLeftNavi = imageView2;
        this.ivLeftNaviShimmer = view5;
        this.ivPaytmLogo = appCompatImageView;
        this.linkedBankCtaTv = textView3;
        this.linkedBankIv = imageView3;
        this.linkedBankTv = textView4;
        this.linkedBankView = view6;
        this.lnNameTv = appCompatTextView2;
        this.qrCodeImageView = imageView4;
        this.qrCodeImageViewBg = view7;
        this.qrCodeShimmerBgView = view8;
        this.qrFailedTV = appCompatTextView3;
        this.secondRowStub = gyx10a2;
        this.shareProgressBar = progressBar;
        this.textShimmer1 = view9;
        this.textShimmer3 = view10;
        this.textShimmer4 = view11;
        this.textShimmer5 = view12;
        this.upiIdTv = textView5;
        this.upiIdView = view13;
    }

    public static ProfileContainerLayoutBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ProfileContainerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ProfileContainerLayoutBinding bind(View view, Object obj) {
        return (ProfileContainerLayoutBinding) VI3TfJlk.bind(obj, view, GU39Hcg.profile_container_layout);
    }

    @Deprecated
    public static ProfileContainerLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ProfileContainerLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.profile_container_layout, viewGroup, z10, obj);
    }

    public static ProfileContainerLayoutBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ProfileContainerLayoutBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ProfileContainerLayoutBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.profile_container_layout, null, false, obj);
    }
}
