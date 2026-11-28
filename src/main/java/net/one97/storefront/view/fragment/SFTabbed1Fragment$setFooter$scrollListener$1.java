package net.one97.storefront.view.fragment;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.SfLytTabbed1FragmentBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"net/one97/storefront/view/fragment/SFTabbed1Fragment$setFooter$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTabbed1Fragment$setFooter$scrollListener$1 extends RecyclerView.AXWzg4r {
    final /* synthetic */ SFTabbed1Fragment this$0;

    public SFTabbed1Fragment$setFooter$scrollListener$1(SFTabbed1Fragment sFTabbed1Fragment) {
        this.this$0 = sFTabbed1Fragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScrolled$lambda$1$lambda$0(RecyclerView recyclerView, View view) {
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
    public void onScrolled(final RecyclerView recyclerView, int dx, int dy) {
        String bgColor;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        String aligned;
        ItemCTA cta;
        ItemCTA cta2;
        ItemCTA cta3;
        LinearLayout linearLayout3;
        ItemCTA cta4;
        TextView textView;
        TextView textView2;
        ItemCTA cta5;
        TextView textView3;
        ItemCTA cta6;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        if (dy > 0) {
            this.this$0.getTAG();
            SfLytTabbed1FragmentBinding mFragmentBinding = this.this$0.getMFragmentBinding();
            if (mFragmentBinding != null && (textView3 = mFragmentBinding.tab1CtaTv) != null) {
                Item item = this.this$0.getItem();
                textView3.setText((item == null || (cta6 = item.getCta()) == null) ? null : cta6.getLabel());
            }
            SfLytTabbed1FragmentBinding mFragmentBinding2 = this.this$0.getMFragmentBinding();
            if (mFragmentBinding2 != null && (textView = mFragmentBinding2.tab1CtaTv) != null) {
                Item item2 = this.this$0.getItem();
                String labelTextColor = (item2 == null || (cta5 = item2.getCta()) == null) ? null : cta5.getLabelTextColor();
                SfLytTabbed1FragmentBinding mFragmentBinding3 = this.this$0.getMFragmentBinding();
                textView.setTextColor(SFSColorUtils.getParsedColor(labelTextColor, (mFragmentBinding3 == null || (textView2 = mFragmentBinding3.tab1CtaTv) == null) ? null : textView2.getContext()));
            }
            Context context = this.this$0.getContext();
            if (context != null) {
                SFTabbed1Fragment sFTabbed1Fragment = this.this$0;
                Item item3 = sFTabbed1Fragment.getItem();
                if (item3 == null || (cta4 = item3.getCta()) == null || (bgColor = cta4.getBgColor()) == null) {
                    bgColor = "#00b8f5";
                }
                int parsedColor = SFSColorUtils.getParsedColor(bgColor, context, R.color.color_00b8f5);
                Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(sFTabbed1Fragment.requireContext(), R.drawable.sf_tabed1_cta_bg);
                Drawable drawableMutate = drawableOsx7Pl0E != null ? drawableOsx7Pl0E.mutate() : null;
                if (drawableMutate != null) {
                    drawableMutate.setColorFilter(parsedColor, PorterDuff.Mode.SRC_IN);
                }
                SfLytTabbed1FragmentBinding mFragmentBinding4 = sFTabbed1Fragment.getMFragmentBinding();
                if (mFragmentBinding4 != null && (linearLayout3 = mFragmentBinding4.tab1Cta) != null) {
                    linearLayout3.setBackground(drawableMutate);
                }
                Item item4 = sFTabbed1Fragment.getItem();
                String imageUrl = (item4 == null || (cta3 = item4.getCta()) == null) ? null : cta3.getImageUrl();
                if (imageUrl != null && imageUrl.length() != 0) {
                    SfLytTabbed1FragmentBinding mFragmentBinding5 = sFTabbed1Fragment.getMFragmentBinding();
                    if ((mFragmentBinding5 != null ? mFragmentBinding5.tab1CtaTv : null) != null) {
                        Item item5 = sFTabbed1Fragment.getItem();
                        String imageUrl2 = (item5 == null || (cta2 = item5.getCta()) == null) ? null : cta2.getImageUrl();
                        Intrinsics.checkNotNull(imageUrl2);
                        SfLytTabbed1FragmentBinding mFragmentBinding6 = sFTabbed1Fragment.getMFragmentBinding();
                        TextView textView4 = mFragmentBinding6 != null ? mFragmentBinding6.tab1CtaTv : null;
                        Intrinsics.checkNotNull(textView4);
                        Item item6 = sFTabbed1Fragment.getItem();
                        if (item6 == null || (cta = item6.getCta()) == null || (aligned = cta.getAligned()) == null) {
                            aligned = SFConstants.LEFT;
                        }
                        sFTabbed1Fragment.loadCtaImage(imageUrl2, textView4, aligned);
                    }
                }
                SfLytTabbed1FragmentBinding mFragmentBinding7 = sFTabbed1Fragment.getMFragmentBinding();
                if (mFragmentBinding7 != null && (linearLayout2 = mFragmentBinding7.tab1Cta) != null) {
                    linearLayout2.setVisibility(0);
                }
                SfLytTabbed1FragmentBinding mFragmentBinding8 = sFTabbed1Fragment.getMFragmentBinding();
                if (mFragmentBinding8 != null && (linearLayout = mFragmentBinding8.tab1Cta) != null) {
                    linearLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.fragment.QLaNltKD
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SFTabbed1Fragment$setFooter$scrollListener$1.onScrolled$lambda$1$lambda$0(recyclerView, view);
                        }
                    });
                }
                recyclerView.removeOnScrollListener(this);
            }
        }
    }
}
