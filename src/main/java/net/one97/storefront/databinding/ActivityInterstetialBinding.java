package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ActivityInterstetialBinding extends VI3TfJlk {
    public final ConstraintLayout clRoot;
    public final SFBaseImageView ivAdvertisement;
    public final SFBaseImageView ivClose;

    public ActivityInterstetialBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2) {
        super(obj, view, i10);
        this.clRoot = constraintLayout;
        this.ivAdvertisement = sFBaseImageView;
        this.ivClose = sFBaseImageView2;
    }

    public static ActivityInterstetialBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static ActivityInterstetialBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static ActivityInterstetialBinding bind(View view, Object obj) {
        return (ActivityInterstetialBinding) VI3TfJlk.bind(obj, view, R.layout.activity_interstetial);
    }

    @Deprecated
    public static ActivityInterstetialBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (ActivityInterstetialBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_interstetial, viewGroup, z10, obj);
    }

    public static ActivityInterstetialBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static ActivityInterstetialBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (ActivityInterstetialBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.activity_interstetial, null, false, obj);
    }
}
