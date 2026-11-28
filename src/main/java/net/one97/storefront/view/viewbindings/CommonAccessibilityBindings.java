package net.one97.storefront.view.viewbindings;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import androidx.recyclerview.widget.RecyclerView;
import n61oxo9k.LksRT6;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CommonAccessibilityBindings {
    private CommonAccessibilityBindings() {
    }

    public static void comboTableAccessibility(View view, Item item) {
        if (item == null || item.getAccessibility() == null || item.getAccessibility().getAccessibilityLabel() == null || item.getAccessibility().getAccessibilityLabel().isEmpty()) {
            return;
        }
        view.setContentDescription(item.getAccessibility().getAccessibilityLabel());
    }

    public static void setAccessibilityItemContentDescription(View view, Item item, String str, String str2) {
        if (item != null) {
            if (item.getAccessibility() == null || item.getAccessibility().getAccessibilityLabel() == null || item.getAccessibility().getAccessibilityLabel().isEmpty()) {
                view.setContentDescription(str);
                return;
            }
            String accessibilityLabel = item.getAccessibility().getAccessibilityLabel();
            if (str2 == null) {
                view.setContentDescription(accessibilityLabel);
                return;
            }
            view.setContentDescription(accessibilityLabel + " " + str2);
        }
    }

    public static void setAccessibilityItemContentDescriptionWithDefaultPos(View view, Item item, String str, String str2) {
        if (item != null) {
            if (item.getAccessibility() != null && item.getAccessibility().getAccessibilityLabel() != null && !item.getAccessibility().getAccessibilityLabel().isEmpty()) {
                str = item.getAccessibility().getAccessibilityLabel();
            }
            if (str2 == null) {
                view.setContentDescription(str);
                return;
            }
            view.setContentDescription(str + " " + str2);
        }
    }

    public static void setAccessibilityTitleContentDescription(View view, net.one97.storefront.modal.sfcommon.View view2, String str) {
        if (view2 != null) {
            if (view2.getAccessibility() == null || view2.getAccessibility().getAccessibilityLabel() == null || view2.getAccessibility().getAccessibilityLabel().isEmpty()) {
                view.setContentDescription(str);
            } else {
                view.setContentDescription(view2.getAccessibility().getAccessibilityLabel());
            }
        }
    }

    public static void setBannerContentDescription(ImageView imageView, Integer num, Item item) {
        String str = " " + (num.intValue() + 1) + " " + SFConstants.IMAGE + " " + SFConstants.SF_BANNER_DOUBLE_TAP_TO_ACTIVATE;
        setAccessibilityItemContentDescription(imageView, item, "Banner" + str, str);
        B7egvu.iQPti(imageView, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewbindings.CommonAccessibilityBindings.1
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
                lksRT6.cNOKsX(null);
            }
        });
    }

    public static void setCarouselBs1Description(View view, Integer num, Item item) {
        String str;
        String str2 = " Image " + (num.intValue() + 1) + " of " + item.getItemListSize();
        if (TextUtils.isEmpty(item.getmName())) {
            str = "Banner" + str2;
        } else {
            str = item.getmName() + " " + str2;
        }
        setAccessibilityItemContentDescription(view, item, str, str2);
        B7egvu.iQPti(view, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewbindings.CommonAccessibilityBindings.2
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View view2, LksRT6 lksRT6) {
                super.onInitializeAccessibilityNodeInfo(view2, lksRT6);
                lksRT6.cNOKsX(null);
            }
        });
    }

    public static void setItemContentDescription(View view, Item item, int i10, boolean z10) {
        String str;
        if (item == null) {
            return;
        }
        String str2 = " " + (i10 + 1) + " of " + item.getItemListSize();
        if (z10 && item.getmTitle() != null) {
            str = item.getmTitle() + str2;
        } else if (item.getmName() != null) {
            str = item.getmName() + str2;
        } else {
            str = str2;
        }
        setAccessibilityItemContentDescription(view, item, str, str2);
    }

    public static void setListBigContent(View view, Item item, int i10, boolean z10, boolean z11) {
        String str;
        if (item == null) {
            return;
        }
        if (z10 && item.getLayout() != null && !TextUtils.isEmpty(item.mLayout.mLabel)) {
            str = SFConstants.sf_label + item.mLayout.mLabel;
        } else if (z11 && !TextUtils.isEmpty(item.getItemSubtitle())) {
            str = item.getItemSubtitle() + " " + (i10 + 1) + " of " + item.getItemListSize();
        } else if (TextUtils.isEmpty(item.getmTitle())) {
            str = "";
        } else {
            str = SFConstants.sf_time_would_be + item.getmTitle();
        }
        view.setContentDescription(str);
    }

    public static void setListContet(View view, Item item, int i10, boolean z10) {
        String str;
        String string;
        String str2 = " " + (i10 + 1) + " of " + item.getItemListSize();
        if (z10) {
            view.setContentDescription(item.getItemSubtitle() + str2);
            return;
        }
        String str3 = item.getmName();
        if (TextUtils.isEmpty(item.getItemSubtitle())) {
            str = str2;
            string = str3 + str2;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            str = SFConstants.sf_this_section_includes;
            sb2.append(SFConstants.sf_this_section_includes);
            string = sb2.toString();
        }
        setAccessibilityItemContentDescription(view, item, string, str);
    }

    public static void setTitleContentDescription(TextView textView, String str) {
        textView.setContentDescription(str + " " + SFConstants.SF_HEADING_CONTENT_DESCRIPTION);
    }

    public static void setTitleViewContentDescription(View view, String str) {
        view.setContentDescription(str + " " + SFConstants.SF_HEADING_CONTENT_DESCRIPTION);
    }

    public static void setVerticalListContentDesc(View view, Item item, int i10) {
        String str = " " + (i10 + 1) + " of " + item.getItemListSize();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(item.getmName() != null ? item.getmName() : "");
        sb2.append(item.getmTitle() != null ? item.getmTitle() : "");
        sb2.append(str);
        view.setContentDescription(sb2.toString());
    }

    public static void stopRowAndColumnCallouts(RecyclerView recyclerView) {
        B7egvu.iQPti(recyclerView, new androidx.core.view.MY3jR() { // from class: net.one97.storefront.view.viewbindings.CommonAccessibilityBindings.3
            @Override // androidx.core.view.MY3jR
            public void onInitializeAccessibilityNodeInfo(View view, LksRT6 lksRT6) {
                super.onInitializeAccessibilityNodeInfo(view, lksRT6);
                LksRT6.W7Cnq5 w7Cnq5BsO5Vo = lksRT6.bsO5Vo();
                if (w7Cnq5BsO5Vo != null) {
                    lksRT6.aB0u11(LksRT6.W7Cnq5.osx7Pl0E(w7Cnq5BsO5Vo.eLbhX59K(), w7Cnq5BsO5Vo.zDWsfFRp(), w7Cnq5BsO5Vo.eszJ2B0a(), w7Cnq5BsO5Vo.aXYSYCVY(), w7Cnq5BsO5Vo.ivfTYNl(), false));
                }
            }
        });
    }
}
