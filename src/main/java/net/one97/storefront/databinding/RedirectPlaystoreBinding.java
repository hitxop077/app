package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RedirectPlaystoreBinding extends VI3TfJlk {
    public final AppCompatImageButton cancelButton;
    public final AppCompatButton rateUsButton;
    public final AppCompatTextView recommendUsTextView;
    public final SFBaseImageView star;
    public final AppCompatTextView tvLoveUsingPaytm;

    public RedirectPlaystoreBinding(Object obj, View view, int i10, AppCompatImageButton appCompatImageButton, AppCompatButton appCompatButton, AppCompatTextView appCompatTextView, SFBaseImageView sFBaseImageView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.cancelButton = appCompatImageButton;
        this.rateUsButton = appCompatButton;
        this.recommendUsTextView = appCompatTextView;
        this.star = sFBaseImageView;
        this.tvLoveUsingPaytm = appCompatTextView2;
    }

    public static RedirectPlaystoreBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static RedirectPlaystoreBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static RedirectPlaystoreBinding bind(View view, Object obj) {
        return (RedirectPlaystoreBinding) VI3TfJlk.bind(obj, view, R.layout.redirect_playstore);
    }

    @Deprecated
    public static RedirectPlaystoreBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (RedirectPlaystoreBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.redirect_playstore, viewGroup, z10, obj);
    }

    public static RedirectPlaystoreBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static RedirectPlaystoreBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (RedirectPlaystoreBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.redirect_playstore, null, false, obj);
    }
}
