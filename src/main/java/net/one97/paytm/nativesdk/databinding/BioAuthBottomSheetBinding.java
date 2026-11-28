package net.one97.paytm.nativesdk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class BioAuthBottomSheetBinding extends VI3TfJlk {
    public final NestedScrollView bioAuthScrollContent;
    public final TextView btnBioAuthGotIt;
    public final FrameLayout iconBioAuth1;
    public final FrameLayout iconBioAuth2;
    public final FrameLayout iconBioAuth3;
    public final FrameLayout iconBioAuth4;
    public final AppCompatImageView ivBioAuthHero;
    public final ConstraintLayout rowBioAuth1;
    public final ConstraintLayout rowBioAuth2;
    public final ConstraintLayout rowBioAuth3;
    public final ConstraintLayout rowBioAuth4;
    public final TextView tvBioAuthBadge;
    public final TextView tvBioAuthRow1Desc;
    public final TextView tvBioAuthRow1Title;
    public final TextView tvBioAuthRow2Desc;
    public final TextView tvBioAuthRow2Title;
    public final TextView tvBioAuthRow3Desc;
    public final TextView tvBioAuthRow3Title;
    public final TextView tvBioAuthRow4Desc;
    public final TextView tvBioAuthRow4Title;
    public final TextView tvBioAuthSubtitle;
    public final TextView tvBioAuthTitle;

    public BioAuthBottomSheetBinding(Object obj, View view, int i10, NestedScrollView nestedScrollView, TextView textView, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12) {
        super(obj, view, i10);
        this.bioAuthScrollContent = nestedScrollView;
        this.btnBioAuthGotIt = textView;
        this.iconBioAuth1 = frameLayout;
        this.iconBioAuth2 = frameLayout2;
        this.iconBioAuth3 = frameLayout3;
        this.iconBioAuth4 = frameLayout4;
        this.ivBioAuthHero = appCompatImageView;
        this.rowBioAuth1 = constraintLayout;
        this.rowBioAuth2 = constraintLayout2;
        this.rowBioAuth3 = constraintLayout3;
        this.rowBioAuth4 = constraintLayout4;
        this.tvBioAuthBadge = textView2;
        this.tvBioAuthRow1Desc = textView3;
        this.tvBioAuthRow1Title = textView4;
        this.tvBioAuthRow2Desc = textView5;
        this.tvBioAuthRow2Title = textView6;
        this.tvBioAuthRow3Desc = textView7;
        this.tvBioAuthRow3Title = textView8;
        this.tvBioAuthRow4Desc = textView9;
        this.tvBioAuthRow4Title = textView10;
        this.tvBioAuthSubtitle = textView11;
        this.tvBioAuthTitle = textView12;
    }

    public static BioAuthBottomSheetBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static BioAuthBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static BioAuthBottomSheetBinding bind(View view, Object obj) {
        return (BioAuthBottomSheetBinding) VI3TfJlk.bind(obj, view, R.layout.bio_auth_bottom_sheet);
    }

    @Deprecated
    public static BioAuthBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (BioAuthBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bio_auth_bottom_sheet, viewGroup, z10, obj);
    }

    public static BioAuthBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static BioAuthBottomSheetBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (BioAuthBottomSheetBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.bio_auth_bottom_sheet, null, false, obj);
    }
}
