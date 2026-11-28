package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import com.paytm.utility.RoboTextView;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GenericOffersListItemBinding extends VI3TfJlk {
    public final ConstraintLayout clParent;
    public final SFBaseImageView expiringSoonImageView;
    public final SFBaseImageView offerLogo;
    public final SFBaseImageView offerLogoViewAll;
    public final RoboTextView offerSubTitle;
    public final RoboTextView offerTitle;
    public final RoboTextView offerTitle2;
    public final RoboTextView offerViewAll;
    public final SFBaseImageView offerbg;
    public final RelativeLayout overlayView;
    public final SFBaseImageView timerImageView;

    public GenericOffersListItemBinding(Object obj, View view, int i10, ConstraintLayout constraintLayout, SFBaseImageView sFBaseImageView, SFBaseImageView sFBaseImageView2, SFBaseImageView sFBaseImageView3, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, RoboTextView roboTextView4, SFBaseImageView sFBaseImageView4, RelativeLayout relativeLayout, SFBaseImageView sFBaseImageView5) {
        super(obj, view, i10);
        this.clParent = constraintLayout;
        this.expiringSoonImageView = sFBaseImageView;
        this.offerLogo = sFBaseImageView2;
        this.offerLogoViewAll = sFBaseImageView3;
        this.offerSubTitle = roboTextView;
        this.offerTitle = roboTextView2;
        this.offerTitle2 = roboTextView3;
        this.offerViewAll = roboTextView4;
        this.offerbg = sFBaseImageView4;
        this.overlayView = relativeLayout;
        this.timerImageView = sFBaseImageView5;
    }

    public static GenericOffersListItemBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static GenericOffersListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static GenericOffersListItemBinding bind(View view, Object obj) {
        return (GenericOffersListItemBinding) VI3TfJlk.bind(obj, view, R.layout.generic_offers_list_item);
    }

    @Deprecated
    public static GenericOffersListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (GenericOffersListItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.generic_offers_list_item, viewGroup, z10, obj);
    }

    public static GenericOffersListItemBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static GenericOffersListItemBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (GenericOffersListItemBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.generic_offers_list_item, null, false, obj);
    }
}
