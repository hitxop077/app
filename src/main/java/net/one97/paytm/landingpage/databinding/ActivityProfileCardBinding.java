package net.one97.paytm.landingpage.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import p229he.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class ActivityProfileCardBinding extends VI3TfJlk {
    public final ConstraintLayout profileCardActivityContainer;
    public final RelativeLayout profileCardActivityLayout;
    public final ImageView profileCardClose;
    public final ProfileContainerLayoutBinding profileContainerLayoutActivity;

    public ActivityProfileCardBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, ImageView imageView, ProfileContainerLayoutBinding profileContainerLayoutBinding) {
        super(obj, view, i10);
        this.profileCardActivityContainer = constraintLayout;
        this.profileCardActivityLayout = relativeLayout;
        this.profileCardClose = imageView;
        this.profileContainerLayoutActivity = profileContainerLayoutBinding;
    }

    public static ActivityProfileCardBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityProfileCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityProfileCardBinding bind(View view, Object obj) {
        return (ActivityProfileCardBinding) VI3TfJlk.bind(obj, view, GU39Hcg.activity_profile_card);
    }

    @Deprecated
    public static ActivityProfileCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityProfileCardBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.activity_profile_card, viewGroup, z10, obj);
    }

    public static ActivityProfileCardBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityProfileCardBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityProfileCardBinding) VI3TfJlk.inflateInternal(layoutInflater, GU39Hcg.activity_profile_card, null, false, obj);
    }
}
