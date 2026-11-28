package net.one97.storefront.utils;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.SeekBar;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/one97/storefront/utils/ScrollIndicatorUtils;", "", "<init>", "()V", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollIndicatorUtils {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lnet/one97/storefront/utils/ScrollIndicatorUtils$Companion;", "", "<init>", "()V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "isScrollIndicatorEnabled", "(Lnet/one97/storefront/modal/sfcommon/View;)Z", "", "offset", "extent", "range", "Lnet/one97/storefront/utils/ScrollIndicatorScrollState;", "computeScrollProgress", "(III)Lnet/one97/storefront/utils/ScrollIndicatorScrollState;", "", "minOffset", "maxOffset", "computeNormalizedHorizontalScrollProgress$storefront_release", "(FFF)I", "computeNormalizedHorizontalScrollProgress", "Landroidx/compose/foundation/lazy/PGzD6265;", "listState", "computeLazyListHorizontalScroll", "(Landroidx/compose/foundation/lazy/PGzD6265;)Lnet/one97/storefront/utils/ScrollIndicatorScrollState;", "Landroid/widget/SeekBar;", "seekBar", "thumbColor", "backgroundColor", "", "setSeekBarColors", "(Landroid/widget/SeekBar;II)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "updateIndicator", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/widget/SeekBar;)Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ScrollIndicatorScrollState computeLazyListHorizontalScroll(androidx.compose.foundation.lazy.PGzD6265 listState) {
            Intrinsics.checkNotNullParameter(listState, "listState");
            androidx.compose.foundation.lazy.Gyx10a gyx10aC1pvtY = listState.c1pvtY();
            int iDUI84 = fxz8mb.NUIvmoc.dUI84(gyx10aC1pvtY.aXYSYCVY());
            if (iDUI84 <= 0 || gyx10aC1pvtY.dUI84() == 0) {
                return new ScrollIndicatorScrollState(false, 0);
            }
            List listRjljd6i = gyx10aC1pvtY.rjljd6i();
            if (listRjljd6i.isEmpty()) {
                return new ScrollIndicatorScrollState(false, 0);
            }
            Iterator it2 = listRjljd6i.iterator();
            int iAXYSYCVY = 0;
            while (it2.hasNext()) {
                iAXYSYCVY += ((androidx.compose.foundation.lazy.Bv3FS) it2.next()).aXYSYCVY();
            }
            float size = iAXYSYCVY / listRjljd6i.size();
            float fOZ7qYn = gyx10aC1pvtY.oZ7qYn();
            float fOsx7Pl0E = gyx10aC1pvtY.osx7Pl0E();
            float fELbhX59K = gyx10aC1pvtY.eLbhX59K();
            int iDUI85 = gyx10aC1pvtY.dUI84();
            float fMax = (iDUI85 * size) + fOsx7Pl0E + (Math.max(0, iDUI85 - 1) * fOZ7qYn) + fELbhX59K;
            float fRtsRj = (listState.rtsRj() * (size + fOZ7qYn)) + fOsx7Pl0E + listState.oyaOvpOs();
            float f10 = iDUI84;
            return new ScrollIndicatorScrollState(fMax > f10, computeNormalizedHorizontalScrollProgress$storefront_release(fRtsRj, fOsx7Pl0E, RangesKt.coerceAtLeast(fMax - f10, 0.0f)));
        }

        public final int computeNormalizedHorizontalScrollProgress$storefront_release(float offset, float minOffset, float maxOffset) {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(maxOffset - minOffset, 0.0f);
            if (fCoerceAtLeast <= 0.0f) {
                return 0;
            }
            return RangesKt.coerceIn((int) ((RangesKt.coerceIn(offset - minOffset, 0.0f, fCoerceAtLeast) * 100.0f) / fCoerceAtLeast), 0, 100);
        }

        public final ScrollIndicatorScrollState computeScrollProgress(int offset, int extent, int range) {
            int iCoerceIn = 0;
            boolean z10 = extent != range;
            int i10 = range - extent;
            if (z10 && i10 > 0) {
                iCoerceIn = RangesKt.coerceIn((int) ((offset * 100.0f) / i10), 0, 100);
            }
            return new ScrollIndicatorScrollState(z10, iCoerceIn);
        }

        public final boolean isScrollIndicatorEnabled(View view) {
            MetaLayout metaLayout;
            return (view == null || (metaLayout = view.getmMetaLayout()) == null || !metaLayout.getShowScrollIndicator()) ? false : true;
        }

        public final void setSeekBarColors(SeekBar seekBar, int thumbColor, int backgroundColor) {
            if (seekBar != null) {
                Drawable thumb = seekBar.getThumb();
                if (thumb instanceof LayerDrawable) {
                    Drawable drawable = ((LayerDrawable) thumb).getDrawable(0);
                    if (drawable instanceof GradientDrawable) {
                        GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                        gradientDrawable.clearColorFilter();
                        gradientDrawable.setColor(thumbColor);
                    }
                }
                Drawable progressDrawable = seekBar.getProgressDrawable();
                if (progressDrawable instanceof LayerDrawable) {
                    Drawable drawable2 = ((LayerDrawable) progressDrawable).getDrawable(0);
                    if (drawable2 instanceof GradientDrawable) {
                        GradientDrawable gradientDrawable2 = (GradientDrawable) drawable2;
                        gradientDrawable2.clearColorFilter();
                        gradientDrawable2.setColor(backgroundColor);
                    }
                }
            }
        }

        public final boolean updateIndicator(RecyclerView recyclerView, SeekBar seekBar) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
            int iComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
            int i10 = (int) ((iComputeHorizontalScrollOffset * 100.0f) / (iComputeHorizontalScrollRange - iComputeHorizontalScrollExtent));
            if (seekBar != null) {
                seekBar.setProgress(i10);
            }
            return iComputeHorizontalScrollExtent != iComputeHorizontalScrollRange;
        }

        private Companion() {
        }
    }
}
