package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LytRedirectPlaystoreV2Binding extends VI3TfJlk {
    public final View dragHandle;
    public final SFBaseImageView imgCross;
    public final AppCompatTextView notNowButton;
    public final AppCompatTextView rateUsButton;
    public final SFBaseImageView star;
    public final AppCompatTextView txvSubtitle;
    public final AppCompatTextView txvTitle;

    public LytRedirectPlaystoreV2Binding(Object obj, View view, int i10, View view2, SFBaseImageView sFBaseImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, SFBaseImageView sFBaseImageView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        super(obj, view, i10);
        this.dragHandle = view2;
        this.imgCross = sFBaseImageView;
        this.notNowButton = appCompatTextView;
        this.rateUsButton = appCompatTextView2;
        this.star = sFBaseImageView2;
        this.txvSubtitle = appCompatTextView3;
        this.txvTitle = appCompatTextView4;
    }

    public static LytRedirectPlaystoreV2Binding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LytRedirectPlaystoreV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LytRedirectPlaystoreV2Binding bind(View view, Object obj) {
        return (LytRedirectPlaystoreV2Binding) VI3TfJlk.bind(obj, view, R.layout.lyt_redirect_playstore_v2);
    }

    @Deprecated
    public static LytRedirectPlaystoreV2Binding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LytRedirectPlaystoreV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_redirect_playstore_v2, viewGroup, z10, obj);
    }

    public static LytRedirectPlaystoreV2Binding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LytRedirectPlaystoreV2Binding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LytRedirectPlaystoreV2Binding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.lyt_redirect_playstore_v2, null, false, obj);
    }
}
