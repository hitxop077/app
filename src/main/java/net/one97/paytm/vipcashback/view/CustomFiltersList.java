package net.one97.paytm.vipcashback.view;

import Kc.RFQ3AA8;
import Mp.W7Cnq5;
import X7.bmQ.LXsi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.VoucherFilterItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\f2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lnet/one97/paytm/vipcashback/view/CustomFiltersList;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "theme", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "count", "", "setVisibleCount", "(I)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "Lkotlin/collections/ArrayList;", "items", "eszJ2B0a", "(Ljava/util/ArrayList;)V", "getSelectedCount", "()I", "getSelectedFilter", "()Ljava/util/ArrayList;", "aXYSYCVY", "()V", "njNibPNp", "I", "VISIBLE_CHILD_COUNT", "Landroid/graphics/Paint;", "vo5p9AUA", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "setPaint", "(Landroid/graphics/Paint;)V", "paint", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomFiltersList extends LinearLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int VISIBLE_CHILD_COUNT;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Paint paint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomFiltersList(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.VISIBLE_CHILD_COUNT = 5;
        Paint paint = new Paint();
        this.paint = paint;
        Resources resources = context.getResources();
        paint.setColor(resources != null ? resources.getColor(RFQ3AA8.color_001d4d) : Color.parseColor(LXsi.cfrsCgCkz));
        Paint paint2 = this.paint;
        if (paint2 != null) {
            paint2.setStyle(Paint.Style.STROKE);
        }
        Paint paint3 = this.paint;
        if (paint3 != null) {
            paint3.setStrokeWidth(2.0f);
        }
        Paint paint4 = this.paint;
        if (paint4 != null) {
            paint4.setAntiAlias(true);
        }
    }

    public final void aXYSYCVY() {
        int childCount = getChildCount() - 1;
        if (childCount < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            View childAt = getChildAt(i10);
            if (childAt instanceof VoucherCheckBox) {
                VoucherCheckBox voucherCheckBox = (VoucherCheckBox) childAt;
                int i11 = W7Cnq5.checkbox;
                if (((CheckBox) voucherCheckBox.findViewById(i11)).isChecked()) {
                    ((CheckBox) voucherCheckBox.findViewById(i11)).setChecked(false);
                }
            }
            if (i10 == childCount) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void eszJ2B0a(ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int size = items.size() - 1;
        if (size >= 0) {
            int i10 = 0;
            while (true) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Object obj = items.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                VoucherCheckBox voucherCheckBox = new VoucherCheckBox(context, (VoucherFilterItem) obj);
                voucherCheckBox.setTag(items.get(i10));
                addView(voucherCheckBox);
                if (i10 == size) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        requestLayout();
    }

    public final Paint getPaint() {
        return this.paint;
    }

    public final int getSelectedCount() {
        int childCount = getChildCount() - 1;
        if (childCount >= 0) {
            int i10 = 0;
            while (true) {
                boolean z10 = getChildAt(i10) instanceof VoucherCheckBox;
                if (i10 == childCount) {
                    break;
                }
                i10++;
            }
        }
        return 0;
    }

    public final ArrayList<VoucherFilterItem> getSelectedFilter() {
        ArrayList<VoucherFilterItem> arrayList = new ArrayList<>();
        int childCount = getChildCount() - 1;
        if (childCount >= 0) {
            int i10 = 0;
            while (true) {
                View childAt = getChildAt(i10);
                if (childAt instanceof VoucherCheckBox) {
                    VoucherCheckBox voucherCheckBox = (VoucherCheckBox) childAt;
                    Object tag = voucherCheckBox.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.VoucherFilterItem");
                    VoucherFilterItem voucherFilterItem = (VoucherFilterItem) tag;
                    voucherFilterItem.setSelected(((CheckBox) voucherCheckBox.findViewById(W7Cnq5.checkbox)).isChecked());
                    if (voucherFilterItem.isSelected()) {
                        arrayList.add(voucherFilterItem);
                    }
                }
                if (i10 == childCount) {
                    break;
                }
                i10++;
            }
        }
        return arrayList;
    }

    public final void setPaint(Paint paint) {
        this.paint = paint;
    }

    public final void setVisibleCount(int count) {
        this.VISIBLE_CHILD_COUNT = count;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomFiltersList(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.VISIBLE_CHILD_COUNT = 5;
        Paint paint = new Paint();
        this.paint = paint;
        Resources resources = context.getResources();
        paint.setColor(resources != null ? resources.getColor(RFQ3AA8.color_001d4d) : Color.parseColor("#ff0000"));
        Paint paint2 = this.paint;
        if (paint2 != null) {
            paint2.setStyle(Paint.Style.STROKE);
        }
        Paint paint3 = this.paint;
        if (paint3 != null) {
            paint3.setStrokeWidth(2.0f);
        }
        Paint paint4 = this.paint;
        if (paint4 != null) {
            paint4.setAntiAlias(true);
        }
    }
}
