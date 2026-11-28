package net.one97.storefront.widgets.component.apprating.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001a\u001a\u00020\u000fJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012J\b\u0010\u001e\u001a\u00020\fH\u0002J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0007H\u0002J\b\u0010!\u001a\u00020\u001cH\u0002R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006#"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/ui/AppRatingStarsV2View;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "starViews", "", "Landroid/widget/ImageView;", "[Landroid/widget/ImageView;", "hiddenRatingBar", "Landroid/widget/RatingBar;", "selectedRating", "useDarkTheme", "", "value", "", "rating", "getRating", "()F", "setRating", "(F)V", "getRatingBarDelegate", "applyTheme", "", "isDarkTheme", "createStarView", "onStarClicked", "starIndex", "refreshStars", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingStarsV2View extends LinearLayout {

    @Deprecated
    public static final int NUM_STARS = 5;
    private final RatingBar hiddenRatingBar;
    private int selectedRating;
    private final ImageView[] starViews;
    private boolean useDarkTheme;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/ui/AppRatingStarsV2View$Companion;", "", "<init>", "()V", "NUM_STARS", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppRatingStarsV2View(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ImageView createStarView() {
        AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
        appCompatImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        appCompatImageView.setContentDescription(appCompatImageView.getContext().getString(R.string.app_rating_title));
        return appCompatImageView;
    }

    public static void eszJ2B0a(AppRatingStarsV2View appRatingStarsV2View, int i10, View view) {
        appRatingStarsV2View.onStarClicked(i10 + 1);
    }

    private final void onStarClicked(int starIndex) {
        if (this.selectedRating == starIndex) {
            return;
        }
        this.selectedRating = starIndex;
        float f10 = starIndex;
        this.hiddenRatingBar.setRating(f10);
        refreshStars();
        RatingBar.OnRatingBarChangeListener onRatingBarChangeListener = this.hiddenRatingBar.getOnRatingBarChangeListener();
        if (onRatingBarChangeListener != null) {
            onRatingBarChangeListener.onRatingChanged(this.hiddenRatingBar, f10, true);
        }
    }

    private final void refreshStars() {
        int i10 = this.useDarkTheme ? R.drawable.sf_star_v2_empty_dark : R.drawable.sf_star_v2_empty_light;
        int i11 = 0;
        while (i11 < 5) {
            this.starViews[i11].setImageDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i11 < this.selectedRating ? R.drawable.sf_star_v2_fill : i10));
            i11++;
        }
    }

    public final void applyTheme(boolean isDarkTheme) {
        this.useDarkTheme = isDarkTheme;
        refreshStars();
    }

    public final float getRating() {
        return this.selectedRating;
    }

    /* JADX INFO: renamed from: getRatingBarDelegate, reason: from getter */
    public final RatingBar getHiddenRatingBar() {
        return this.hiddenRatingBar;
    }

    public final void setRating(float f10) {
        int iCoerceIn = RangesKt.coerceIn((int) f10, 0, 5);
        this.selectedRating = iCoerceIn;
        this.hiddenRatingBar.setRating(iCoerceIn);
        refreshStars();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppRatingStarsV2View(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AppRatingStarsV2View(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppRatingStarsV2View(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        ImageView[] imageViewArr = new ImageView[5];
        for (int i11 = 0; i11 < 5; i11++) {
            imageViewArr[i11] = createStarView();
        }
        this.starViews = imageViewArr;
        this.hiddenRatingBar = new RatingBar(context, null, android.R.attr.ratingBarStyleSmall);
        setOrientation(0);
        setGravity(17);
        for (final int i12 = 0; i12 < 5; i12++) {
            View view = this.starViews[i12];
            Resources resources = getResources();
            int i13 = R.dimen.dimen_44dp;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(resources.getDimensionPixelSize(i13), getResources().getDimensionPixelSize(i13));
            if (i12 < 4) {
                layoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dimen_sf_rating_v2_star_gap));
            }
            addView(view, layoutParams);
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.apprating.ui.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AppRatingStarsV2View.eszJ2B0a(this.njNibPNp, i12, view2);
                }
            });
        }
        this.hiddenRatingBar.setVisibility(8);
        this.hiddenRatingBar.setNumStars(5);
        this.hiddenRatingBar.setStepSize(1.0f);
        this.hiddenRatingBar.setMax(5);
        addView(this.hiddenRatingBar, new LinearLayout.LayoutParams(0, 0));
    }
}
