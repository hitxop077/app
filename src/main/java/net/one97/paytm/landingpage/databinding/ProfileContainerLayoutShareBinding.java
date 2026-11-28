package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ProfileContainerLayoutShareBinding extends VI3TfJlk {
    public final TextView icUserNameImgCard;
    public final TextView infoTv;
    public final ImageView infoTvIv;
    public final ImageView ivLeftNaviCard;
    public final AppCompatImageView ivPaytmLogo;
    public final ImageView ivUpiId;
    public final AppCompatTextView lnNameTv;
    public final ConstraintLayout profileContainer;
    public final LinearLayout profileContainerNew;
    public final View qrCodeImageViewBg;
    public final ImageView qrCodeImageViewShare;
    public final TextView upiIdTv;

    public ProfileContainerLayoutShareBinding(Object obj, View view, int i10, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, AppCompatImageView appCompatImageView, ImageView imageView3, AppCompatTextView appCompatTextView, ConstraintLayout constraintLayout, LinearLayout linearLayout, View view2, ImageView imageView4, TextView textView3) {
        super(obj, view, i10);
        this.icUserNameImgCard = textView;
        this.infoTv = textView2;
        this.infoTvIv = imageView;
        this.ivLeftNaviCard = imageView2;
        this.ivPaytmLogo = appCompatImageView;
        this.ivUpiId = imageView3;
        this.lnNameTv = appCompatTextView;
        this.profileContainer = constraintLayout;
        this.profileContainerNew = linearLayout;
        this.qrCodeImageViewBg = view2;
        this.qrCodeImageViewShare = imageView4;
        this.upiIdTv = textView3;
    }

    public static ProfileContainerLayoutShareBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ProfileContainerLayoutShareBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ProfileContainerLayoutShareBinding bind(View view, Object obj) {
        return (ProfileContainerLayoutShareBinding) VI3TfJlk.bind(obj, view, GU39Hcg.profile_container_layout_share);
    }

    @Deprecated
    public static ProfileContainerLayoutShareBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ProfileContainerLayoutShareBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.profile_container_layout_share, viewGroup, z10, obj);
    }

    public static ProfileContainerLayoutShareBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ProfileContainerLayoutShareBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ProfileContainerLayoutShareBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.profile_container_layout_share, null, false, obj);
    }
}
