package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FloatingNavRvBinding extends VI3TfJlk {
    public final ConstraintLayout accFloatingNavCl;
    public final FrameLayout bottomFramet;

    /* JADX INFO: renamed from: cb, reason: collision with root package name */
    public final SFBaseImageView f4086cb;
    public final ConstraintLayout floatingNavContainer;
    public final RelativeLayout floatingQr;
    protected Item mItem;
    protected Integer mPosition;
    public final RecyclerView navRv;

    public FloatingNavRvBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, FrameLayout frameLayout, SFBaseImageView sFBaseImageView, ConstraintLayout constraintLayout2, RelativeLayout relativeLayout, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.accFloatingNavCl = constraintLayout;
        this.bottomFramet = frameLayout;
        this.f4086cb = sFBaseImageView;
        this.floatingNavContainer = constraintLayout2;
        this.floatingQr = relativeLayout;
        this.navRv = recyclerView;
    }

    public static FloatingNavRvBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FloatingNavRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public Item getItem() {
        return this.mItem;
    }

    public Integer getPosition() {
        return this.mPosition;
    }

    public abstract void setItem(Item item);

    public abstract void setPosition(Integer num);

    @Deprecated
    public static FloatingNavRvBinding bind(View view, Object obj) {
        return (FloatingNavRvBinding) VI3TfJlk.bind(obj, view, R.layout.floating_nav_rv);
    }

    @Deprecated
    public static FloatingNavRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FloatingNavRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.floating_nav_rv, viewGroup, z10, obj);
    }

    public static FloatingNavRvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FloatingNavRvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FloatingNavRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.floating_nav_rv, null, false, obj);
    }
}
