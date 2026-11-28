package net.one97.paytm.vipcashback.view;

import Mp.W7Cnq5;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.vipcashback.VoucherFilterItem;
import net.one97.paytm.vipcashback.view.CustomRadioGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ%\u0010\u0010\u001a\u00020\u000f2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u0013R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR.\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/paytm/vipcashback/view/CustomRadioGroup;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "theme", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/vipcashback/VoucherFilterItem;", "Lkotlin/collections/ArrayList;", "items", "", "aXYSYCVY", "(Ljava/util/ArrayList;)V", "getSelectedCount", "()I", "getSelectedFilter", "()Ljava/util/ArrayList;", "selectedId", "eLbhX59K", "(I)V", "zDWsfFRp", "njNibPNp", "I", "selectedChildId", "Lkotlin/Function1;", "vo5p9AUA", "Lkotlin/jvm/functions/Function1;", "getClickListener", "()Lkotlin/jvm/functions/Function1;", "setClickListener", "(Lkotlin/jvm/functions/Function1;)V", "clickListener", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CustomRadioGroup extends LinearLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int selectedChildId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Function1 clickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomRadioGroup(Context context, AttributeSet attr, int i10) {
        super(context, attr, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.selectedChildId = -1;
        this.clickListener = new Function1() { // from class: fq.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomRadioGroup.ivfTYNl(this.njNibPNp, ((Integer) obj).intValue());
            }
        };
    }

    public static final Unit ivfTYNl(CustomRadioGroup customRadioGroup, int i10) {
        customRadioGroup.eLbhX59K(i10);
        return Unit.INSTANCE;
    }

    public final void aXYSYCVY(ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int size = items.size() - 1;
        if (size >= 0) {
            int i10 = 0;
            while (true) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Object obj = items.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                VoucherRadioBox voucherRadioBox = new VoucherRadioBox(context, (VoucherFilterItem) obj);
                voucherRadioBox.setTag(items.get(i10));
                String id2 = ((VoucherFilterItem) items.get(i10)).getId();
                Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                voucherRadioBox.setId(Integer.parseInt(id2));
                voucherRadioBox.eLbhX59K(this.clickListener);
                addView(voucherRadioBox);
                if (i10 == size) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        requestLayout();
    }

    public final void eLbhX59K(int selectedId) {
        VoucherRadioBox voucherRadioBox = (VoucherRadioBox) findViewById(selectedId);
        if (voucherRadioBox != null) {
            int i10 = this.selectedChildId;
            if (i10 != -1) {
                ((VoucherRadioBox) findViewById(i10)).zDWsfFRp(false);
            }
            voucherRadioBox.zDWsfFRp(true);
            this.selectedChildId = selectedId;
        }
    }

    public final Function1<Integer, Unit> getClickListener() {
        return this.clickListener;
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
                    if (((CheckBox) voucherCheckBox.findViewById(W7Cnq5.checkbox)).isChecked()) {
                        Object tag = voucherCheckBox.getTag();
                        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.VoucherFilterItem");
                        arrayList.add((VoucherFilterItem) tag);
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

    public final void setClickListener(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.clickListener = function1;
    }

    public final int zDWsfFRp() {
        Object tag = ((VoucherRadioBox) findViewById(this.selectedChildId)).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type net.one97.paytm.common.entity.vipcashback.VoucherFilterItem");
        ((VoucherFilterItem) tag).setSelected(true);
        return this.selectedChildId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomRadioGroup(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.selectedChildId = -1;
        this.clickListener = new Function1() { // from class: fq.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomRadioGroup.ivfTYNl(this.njNibPNp, ((Integer) obj).intValue());
            }
        };
    }
}
