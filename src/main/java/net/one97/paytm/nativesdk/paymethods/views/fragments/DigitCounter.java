package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.AmountFormatUtils;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0002&'B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ,\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bJ(\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J \u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\b\u0010#\u001a\u00020\u000eH\u0002J\b\u0010$\u001a\u00020\u000eH\u0002J\b\u0010%\u001a\u00020\u000eH\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/DigitCounter;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "counterHeight", "dimenHeight", "function", "Lkotlin/Function0;", "", "digitCount", "animatedCount", "digits", "Landroid/widget/LinearLayout;", CJRConstants.KEY_ACTION_SET, "input", "gap", "useComma", "", "useDot", "addText", "text", "", "setText", "setCounter", "addDigit", "index", "before", "after", "animationRollCount", "addComma", "addDot", AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, "CounterNumberAdapter", "DigitCounterView", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DigitCounter extends RelativeLayout {
    public static final int $stable = 8;
    private int animatedCount;
    private int counterHeight;
    private int digitCount;
    private final LinearLayout digits;
    private final int dimenHeight;
    private Function0<Unit> function;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/DigitCounter$CounterNumberAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "getItemCount", "()I", "", "getItemId", "(I)J", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CounterNumberAdapter extends RecyclerView.GU39Hcg {
        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return ModuleDescriptor.MODULE_VERSION;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public long getItemId(int position) {
            return position % 10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof DigitCounterView) {
                ((DigitCounterView) holder).setNumber(position % 10);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.digitview, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new DigitCounterView(viewInflate);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0007\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/DigitCounter$DigitCounterView;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/view/View;", SFConstants.VIEW, "<init>", "(Landroid/view/View;)V", "", "number", "", "setNumber", "(I)V", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getNumber", "()Landroid/widget/TextView;", "(Landroid/widget/TextView;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DigitCounterView extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private TextView number;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DigitCounterView(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = view.findViewById(R.id.digit_number);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.number = (TextView) viewFindViewById;
        }

        public final TextView getNumber() {
            return this.number;
        }

        public final void setNumber(TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.number = textView;
        }

        public final void setNumber(int number) {
            this.number.setText(String.valueOf(number));
            TextView textView = this.number;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(SafeColors.color(context, Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light));
            TextView textView2 = this.number;
            textView2.setTypeface(textView2.getTypeface(), 1);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DigitCounter(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void addComma() {
        TextView textView = new TextView(getContext());
        textView.setText(",");
        textView.setTextSize(36.0f);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SafeColors.color(context, Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light));
        textView.setTypeface(textView.getTypeface(), 1);
        this.digits.addView(textView);
    }

    private final void addDigit(int index, int before, int after) {
        final int iAnimationRollCount = animationRollCount(index) + before;
        final RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-2, this.counterHeight));
        recyclerView.setAdapter(new CounterNumberAdapter());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setClickable(false);
        recyclerView.setFocusable(false);
        recyclerView.setTag(String.valueOf(after));
        this.digits.addView(recyclerView);
        recyclerView.post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                DigitCounter.addDigit$lambda$5(iAnimationRollCount, this, recyclerView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addDigit$lambda$5(int i10, DigitCounter digitCounter, RecyclerView recyclerView) {
        recyclerView.smoothScrollBy(0, (i10 + 2) * digitCounter.dimenHeight, null, 1500);
    }

    private final void addDot() {
        TextView textView = new TextView(getContext());
        textView.setText(".");
        textView.setTextSize(36.0f);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SafeColors.color(context, Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light));
        textView.setTypeface(textView.getTypeface(), 1);
        this.digits.addView(textView);
    }

    private final void addText(String text) {
        final View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.digitview, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.digit_number);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        textView.setText(text);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(SafeColors.color(context, Kc.AAnYcst.textUniversalLight, R.color.pg_text_universal_light));
        textView.setTypeface(textView.getTypeface(), 1);
        this.digits.addView(viewInflate);
        viewInflate.post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                DigitCounter.addText$lambda$4(this.njNibPNp, viewInflate);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addText$lambda$4(DigitCounter digitCounter, View view) {
        digitCounter.counterHeight = view.getHeight();
    }

    private final int animationRollCount(int index) {
        if (index > 5) {
            index = 5;
        }
        return ((index + 1) * 10) - 2;
    }

    private final void reset() {
        this.animatedCount = 0;
        this.digitCount = 0;
        this.digits.removeAllViews();
    }

    public static /* synthetic */ void set$default(DigitCounter digitCounter, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        if ((i12 & 4) != 0) {
            z10 = true;
        }
        if ((i12 & 8) != 0) {
            z11 = false;
        }
        digitCounter.set(i10, i11, z10, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit set$lambda$2(DigitCounter digitCounter, int i10, int i11, boolean z10, boolean z11) {
        digitCounter.setCounter(i10, i11, z10, z11);
        return Unit.INSTANCE;
    }

    private final void setCounter(int input, int gap, boolean useComma, boolean useDot) {
        reset();
        int i10 = input - gap;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        if (input == 0) {
            linkedList.push(0);
            linkedList2.push(0);
        } else {
            int i11 = input;
            while (i11 > 0) {
                linkedList.push(Integer.valueOf(i11 % 10));
                i11 /= 10;
                linkedList2.push(Integer.valueOf(i10 % 10));
                i10 /= 10;
            }
        }
        if (input <= 9) {
            linkedList.push(0);
            linkedList2.push(0);
            linkedList.push(0);
            linkedList2.push(0);
        } else if (10 <= input && input < 100) {
            linkedList.push(0);
            linkedList2.push(0);
        }
        if (linkedList.size() > linkedList2.size()) {
            linkedList2.add(0, 0);
        }
        this.digitCount = linkedList.size();
        int size = linkedList.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (useComma && (((useDot && linkedList.size() > 5) || (!useDot && linkedList.size() > 3)) && i12 != 0 && (((useDot && i12 < linkedList.size() - 3) || (!useDot && i12 < linkedList.size() - 1)) && (linkedList.size() - i12) % 2 == 1))) {
                addComma();
            }
            if (useDot && i12 == this.digitCount - 2) {
                addDot();
            }
            Object obj = linkedList2.get(i12);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            int iIntValue = ((Number) obj).intValue();
            Object obj2 = linkedList.get(i12);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            addDigit(i12, iIntValue, ((Number) obj2).intValue());
        }
    }

    public final void set(final int input, final int gap, final boolean useComma, final boolean useDot) {
        final Function0<Unit> function0 = this.function;
        removeCallbacks(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.U080F
            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
        reset();
        final Function0<Unit> function1 = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DigitCounter.set$lambda$2(this.njNibPNp, input, gap, useComma, useDot);
            }
        };
        this.function = function1;
        post(new Runnable() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                function1.invoke();
            }
        });
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        LinearLayout linearLayout = this.digits;
        if (linearLayout != null) {
            linearLayout.removeAllViewsInLayout();
            addText(text);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DigitCounter(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ DigitCounter(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitCounter(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = getResources();
        int i11 = R.dimen.dimen_42sp;
        this.counterHeight = resources.getDimensionPixelSize(i11);
        this.dimenHeight = getResources().getDimensionPixelSize(i11);
        this.function = new Function0() { // from class: net.one97.paytm.nativesdk.paymethods.views.fragments.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        };
        View.inflate(context, R.layout.digit_counter, this);
        this.digits = (LinearLayout) findViewById(R.id.digits);
        addText(AmountFormatUtils.priceWithDecimal(MerchantBL.getMerchantInstance().getAmount()));
    }
}
