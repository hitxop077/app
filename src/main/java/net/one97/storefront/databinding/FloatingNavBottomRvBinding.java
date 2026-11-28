package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FloatingNavBottomRvBinding extends VI3TfJlk {
    public final ConstraintLayout accFloatingNavBottomCl;
    public final FrameLayout bottomFrame;
    public final CardView floatingNavBottomContainer;
    protected Item mItem;
    protected Integer mPosition;
    public final RecyclerView navBottomRv;

    public FloatingNavBottomRvBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, FrameLayout frameLayout, CardView cardView, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.accFloatingNavBottomCl = constraintLayout;
        this.bottomFrame = frameLayout;
        this.floatingNavBottomContainer = cardView;
        this.navBottomRv = recyclerView;
    }

    public static FloatingNavBottomRvBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FloatingNavBottomRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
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
    public static FloatingNavBottomRvBinding bind(View view, Object obj) {
        return (FloatingNavBottomRvBinding) VI3TfJlk.bind(obj, view, R.layout.floating_nav_bottom_rv);
    }

    @Deprecated
    public static FloatingNavBottomRvBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FloatingNavBottomRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.floating_nav_bottom_rv, viewGroup, z10, obj);
    }

    public static FloatingNavBottomRvBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FloatingNavBottomRvBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FloatingNavBottomRvBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.floating_nav_bottom_rv, null, false, obj);
    }
}
