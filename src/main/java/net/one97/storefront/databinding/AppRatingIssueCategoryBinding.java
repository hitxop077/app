package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AppRatingIssueCategoryBinding extends VI3TfJlk {
    public final AppCompatButton bSubmit;
    public final AppCompatImageButton cancelButton;
    public final AppCompatEditText etComments;
    public final RecyclerView rvChoices;
    public final AppCompatTextView tvLoveUsingPaytm;

    public AppRatingIssueCategoryBinding(Object obj, View view, int i10, AppCompatButton appCompatButton, AppCompatImageButton appCompatImageButton, AppCompatEditText appCompatEditText, RecyclerView recyclerView, AppCompatTextView appCompatTextView) {
        super(obj, view, i10);
        this.bSubmit = appCompatButton;
        this.cancelButton = appCompatImageButton;
        this.etComments = appCompatEditText;
        this.rvChoices = recyclerView;
        this.tvLoveUsingPaytm = appCompatTextView;
    }

    public static AppRatingIssueCategoryBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static AppRatingIssueCategoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static AppRatingIssueCategoryBinding bind(View view, Object obj) {
        return (AppRatingIssueCategoryBinding) VI3TfJlk.bind(obj, view, R.layout.app_rating_issue_category);
    }

    @Deprecated
    public static AppRatingIssueCategoryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AppRatingIssueCategoryBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.app_rating_issue_category, viewGroup, z10, obj);
    }

    public static AppRatingIssueCategoryBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static AppRatingIssueCategoryBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (AppRatingIssueCategoryBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.app_rating_issue_category, null, false, obj);
    }
}
