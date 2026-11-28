package net.one97.paytm.common.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\u0018\u00002\u00020\u0001:\u0001=B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010$J)\u0010(\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\b\b\u0002\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lnet/one97/paytm/common/widget/FastScrollerLinearLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "", "headerList", "Lnet/one97/paytm/common/widget/FastScrollerLinearLayout$MY3jR;", "listener", "", "setUpWithRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;[Ljava/lang/String;Lnet/one97/paytm/common/widget/FastScrollerLinearLayout$MY3jR;)V", "", "margin", "setVerticalIndexMargin", "(F)V", "setHorizontalIndexMargin", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "zDWsfFRp", "()V", "newHighLightedPosition", "eLbhX59K", "(I)V", "position", "color", "highlightItem", "eszJ2B0a", "(IIZ)V", "njNibPNp", "Landroidx/recyclerview/widget/RecyclerView;", "parentRv", "vo5p9AUA", "[Ljava/lang/String;", "sectionList", "gmzPK", "I", "highlightedPosition", "zYD7SXW6", "F", "verticalIndexMargin", "xINpNt2d", "horizontalIndexMargin", "Lnet/one97/paytm/common/widget/FastScrollerLinearLayout$MY3jR;", "getListener", "()Lnet/one97/paytm/common/widget/FastScrollerLinearLayout$MY3jR;", "setListener", "(Lnet/one97/paytm/common/widget/FastScrollerLinearLayout$MY3jR;)V", "MY3jR", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastScrollerLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int highlightedPosition;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RecyclerView parentRv;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String[] sectionList;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public float horizontalIndexMargin;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public float verticalIndexMargin;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastScrollerLinearLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.highlightedPosition = -1;
        this.verticalIndexMargin = 3.0f;
        this.horizontalIndexMargin = 7.0f;
    }

    public static /* synthetic */ void aXYSYCVY(FastScrollerLinearLayout fastScrollerLinearLayout, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        fastScrollerLinearLayout.eszJ2B0a(i10, i11, z10);
    }

    public final void eLbhX59K(int newHighLightedPosition) {
        int i10 = this.highlightedPosition;
        this.highlightedPosition = newHighLightedPosition;
        if (newHighLightedPosition != i10) {
            if (i10 >= 0) {
                aXYSYCVY(this, i10, R.color.color_7f8386, false, 4, null);
            }
            eszJ2B0a(newHighLightedPosition, R.color.color_00b9f5, true);
        }
    }

    public final void eszJ2B0a(int position, int color, boolean highlightItem) {
        View childAt = getChildAt(position);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        View viewFindViewById = childAt.findViewById(R.id.tv_fast_scroller_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        SpannableString spannableString = new SpannableString(textView.getText());
        Context context = getContext();
        if (highlightItem) {
            spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.color_00b9f5)), 0, textView.length(), 33);
            spannableString.setSpan(new StyleSpan(1), 0, textView.length(), 33);
            textView.setText(spannableString);
        } else {
            textView.setTextColor(RFQ3AA8.eLbhX59K(getContext(), color));
            String string = spannableString.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            textView.setText(string);
        }
    }

    public final MY3jR getListener() {
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1) {
            getListener();
            throw null;
        }
        int iRoundToInt = MathKt.roundToInt(ev.getY());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.View");
            if (iRoundToInt >= childAt.getTop() && iRoundToInt <= childAt.getBottom() && i10 != this.highlightedPosition) {
                View viewFindViewById = childAt.findViewById(R.id.tv_fast_scroller_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextView textView = (TextView) viewFindViewById;
                RecyclerView recyclerView = this.parentRv;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("parentRv");
                    recyclerView = null;
                }
                RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
                if (layoutManager == null || !layoutManager.isSmoothScrolling()) {
                    eLbhX59K(i10);
                }
                getListener();
                textView.getText().toString();
                throw null;
            }
        }
        return true;
    }

    public final void setHorizontalIndexMargin(float margin) {
        this.verticalIndexMargin = margin;
    }

    public final void setListener(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
    }

    public final void setUpWithRecyclerView(RecyclerView recyclerView, String[] headerList, MY3jR listener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(headerList, "headerList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        setOrientation(1);
        this.parentRv = recyclerView;
        this.sectionList = headerList;
        setListener(listener);
        zDWsfFRp();
        eLbhX59K(0);
    }

    public final void setVerticalIndexMargin(float margin) {
        this.verticalIndexMargin = margin;
    }

    public final void zDWsfFRp() {
        removeAllViews();
        String[] strArr = this.sectionList;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sectionList");
            strArr = null;
        }
        for (String str : strArr) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.index_bar_item, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            View viewFindViewById = viewInflate.findViewById(R.id.tv_fast_scroller_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            textView.setPadding(p454op.MY3jR.aXYSYCVY(this.horizontalIndexMargin, getContext()), p454op.MY3jR.aXYSYCVY(this.verticalIndexMargin, getContext()), p454op.MY3jR.aXYSYCVY(this.horizontalIndexMargin, getContext()), p454op.MY3jR.aXYSYCVY(this.verticalIndexMargin, getContext()));
            textView.setText(str);
            textView.setGravity(1);
            addView(viewInflate);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastScrollerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.highlightedPosition = -1;
        this.verticalIndexMargin = 3.0f;
        this.horizontalIndexMargin = 7.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastScrollerLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.highlightedPosition = -1;
        this.verticalIndexMargin = 3.0f;
        this.horizontalIndexMargin = 7.0f;
    }
}
