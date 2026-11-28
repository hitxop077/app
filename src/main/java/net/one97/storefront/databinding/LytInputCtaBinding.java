package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.customviews.AnimatingTextView;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytInputCtaBinding extends VI3TfJlk {
    public final RelativeLayout accInputCtaHeight;
    public final View goneMargin;
    public final SFBaseImageView imgCta;
    public final SFBaseImageView imgCtaRight;
    protected SmartGroupGrid4XNVH mHandler;
    protected net.one97.storefront.modal.sfcommon.View mView;
    public final AnimatingTextView txvCta;

    public LytInputCtaBinding(Object obj, View view, int i10, RelativeLayout relativeLayout, View view2, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, AnimatingTextView animatingTextView) {
        super(obj, view, i10);
        this.accInputCtaHeight = relativeLayout;
        this.goneMargin = view2;
        this.imgCta = sFBaseImageView;
        this.imgCtaRight = sFBaseImageView2;
        this.txvCta = animatingTextView;
    }

    public static LytInputCtaBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytInputCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public SmartGroupGrid4XNVH getHandler() {
        return this.mHandler;
    }

    public net.one97.storefront.modal.sfcommon.View getView() {
        return this.mView;
    }

    public abstract void setHandler(SmartGroupGrid4XNVH smartGroupGrid4XNVH);

    public abstract void setView(net.one97.storefront.modal.sfcommon.View view);

    @Deprecated
    public static LytInputCtaBinding bind(View view, Object obj) {
        return (LytInputCtaBinding) VI3TfJlk.bind(obj, view, R.layout.lyt_input_cta);
    }

    @Deprecated
    public static LytInputCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytInputCtaBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_input_cta, viewGroup, z10, obj);
    }

    public static LytInputCtaBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytInputCtaBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytInputCtaBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_input_cta, null, false, obj);
    }
}
