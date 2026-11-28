package net.one97.storefront.view.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import fc6oya3h.RFQ3AA8;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SimpleDividerItemDecoration extends RecyclerView.U080F {
    private static final float LINE_LINK_DISPLAY_DIVIDER_MARGIN_DARK = 68.0f;
    private static final float LIST_BIG_DIVIDER_HOME_EXP = 12.0f;
    private static final float LIST_BIG_DIVIDER_MARGIN_DARK = 12.0f;
    private Drawable mDivider;
    private boolean showDividerAfterLastItem;
    private String storefrontUIType;
    private String viewType;

    public SimpleDividerItemDecoration(Context context, int i10, String str, CustomAction customAction) {
        this.viewType = ViewHolderFactory.getViewType(i10);
        this.storefrontUIType = str;
        Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(context, R.drawable.rv_divider);
        this.mDivider = drawableOsx7Pl0E;
        drawableOsx7Pl0E.setColorFilter(SFPaletteUtility.resolveColor(context, SFPaletteUtility.createSfBorderColor(SFPalette.BORDER.DIVIDER_COLOR, R.color.color_ECF2F8, null, customAction)), PorterDuff.Mode.SRC_IN);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        int childAdapterPosition;
        if (!this.showDividerAfterLastItem || recyclerView.getAdapter() == null || (childAdapterPosition = recyclerView.getChildAdapterPosition(view)) == -1 || childAdapterPosition != recyclerView.getAdapter().getItemCount() - 1) {
            return;
        }
        rect.bottom = this.mDivider.getIntrinsicHeight();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    @Override // androidx.recyclerview.widget.RecyclerView.U080F
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
        int iConvertDpToPixel;
        int i10;
        View childAt;
        int childAdapterPosition;
        if (recyclerView.getAdapter() == null) {
            return;
        }
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        if (!ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equals(this.viewType)) {
            if (ViewHolderFactory.TYPE_LIST_BIG.equals(this.viewType)) {
                paddingLeft += ViewUtils.convertDpToPixel(12.0f, recyclerView.getContext());
                iConvertDpToPixel = ViewUtils.convertDpToPixel(1.0f, recyclerView.getContext());
            }
            int itemCount = recyclerView.getAdapter().getItemCount();
            for (i10 = 0; i10 < recyclerView.getChildCount(); i10++) {
                childAt = recyclerView.getChildAt(i10);
                childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                if (childAdapterPosition != -1 && (childAdapterPosition != itemCount - 1 || this.showDividerAfterLastItem)) {
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                    this.mDivider.setBounds(paddingLeft, bottom, width, this.mDivider.getIntrinsicHeight() + bottom);
                    this.mDivider.draw(canvas);
                }
            }
        }
        paddingLeft += ViewUtils.convertDpToPixel(LINE_LINK_DISPLAY_DIVIDER_MARGIN_DARK, recyclerView.getContext());
        iConvertDpToPixel = ViewUtils.convertDpToPixel(1.0f, recyclerView.getContext());
        width -= iConvertDpToPixel;
        int itemCount2 = recyclerView.getAdapter().getItemCount();
        while (i10 < recyclerView.getChildCount()) {
            childAt = recyclerView.getChildAt(i10);
            childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
            if (childAdapterPosition != -1) {
                int bottom2 = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                this.mDivider.setBounds(paddingLeft, bottom2, width, this.mDivider.getIntrinsicHeight() + bottom2);
                this.mDivider.draw(canvas);
            }
        }
    }

    public void setShowDividerAfterLastItem(boolean z10) {
        this.showDividerAfterLastItem = z10;
    }

    public SimpleDividerItemDecoration(Context context) {
        this.mDivider = RFQ3AA8.osx7Pl0E(context, R.drawable.rv_divider);
    }

    public SimpleDividerItemDecoration(Context context, String str) {
        this.storefrontUIType = str;
        this.mDivider = RFQ3AA8.osx7Pl0E(context, R.drawable.rv_divider);
    }

    public SimpleDividerItemDecoration(Context context, int i10) {
        this.mDivider = RFQ3AA8.osx7Pl0E(context, R.drawable.rv_divider);
        this.mDivider.setColorFilter(RFQ3AA8.eLbhX59K(context, i10), PorterDuff.Mode.SRC_IN);
    }
}
