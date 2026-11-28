package net.one97.paytm.oauth.utils;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.CheckBox;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class ZKBAd {
    public static final void aXYSYCVY(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void eLbhX59K(androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8, View view, View parentView) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        rfq3aa8.rtsRj(view.getId(), 3, parentView.getId(), 3);
        rfq3aa8.rtsRj(view.getId(), 6, parentView.getId(), 6);
        rfq3aa8.rtsRj(view.getId(), 7, parentView.getId(), 7);
        rfq3aa8.rtsRj(view.getId(), 4, parentView.getId(), 4);
    }

    public static final boolean eszJ2B0a(List list, List other) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (list.size() == other.size()) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            int i10 = 0;
            for (Object obj : list2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(Boolean.valueOf(Intrinsics.areEqual(obj, other.get(i10))));
                i10 = i11;
            }
            if (arrayList.isEmpty()) {
                return true;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (!((Boolean) it2.next()).booleanValue()) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void zDWsfFRp(CheckBox checkBox, String heading, String subHeading) {
        Intrinsics.checkNotNullParameter(checkBox, "<this>");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(subHeading, "subHeading");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(heading + "\n" + subHeading);
        StyleSpan styleSpan = new StyleSpan(1);
        StyleSpan styleSpan2 = new StyleSpan(0);
        spannableStringBuilder.setSpan(styleSpan, 0, heading.length(), 18);
        spannableStringBuilder.setSpan(styleSpan2, heading.length(), heading.length() + subHeading.length(), 18);
        checkBox.setText(spannableStringBuilder);
    }
}
