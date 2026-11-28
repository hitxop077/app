package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.view.customviews.CustomMenuView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class SfLayoutMenuBinding extends VI3TfJlk {
    public final ConstraintLayout clMenuRoot;
    public final CustomMenuView customMenuView;
    public final FrameLayout frameLayout;

    public SfLayoutMenuBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, CustomMenuView customMenuView, FrameLayout frameLayout) {
        super(obj, view, i10);
        this.clMenuRoot = constraintLayout;
        this.customMenuView = customMenuView;
        this.frameLayout = frameLayout;
    }

    public static SfLayoutMenuBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static SfLayoutMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static SfLayoutMenuBinding bind(View view, Object obj) {
        return (SfLayoutMenuBinding) VI3TfJlk.bind(obj, view, R.layout.sf_layout_menu);
    }

    @Deprecated
    public static SfLayoutMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (SfLayoutMenuBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_layout_menu, viewGroup, z10, obj);
    }

    public static SfLayoutMenuBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static SfLayoutMenuBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (SfLayoutMenuBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.sf_layout_menu, null, false, obj);
    }
}
