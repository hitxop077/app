package com.paytmbank.walletnew.walletaddmoney;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.UpCEL;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\u0018\u00002\u00020\u0001:\u0001DB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b(\u0010)R\"\u00100\u001a\u00020\f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00107\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010C\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010\u0018¨\u0006E"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "", "headerList", "Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout$MY3jR;", "listener", "", "setUpWithRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;[Ljava/lang/String;Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout$MY3jR;)V", "newHighLightedPosition", "aXYSYCVY", "(I)V", "Landroid/view/MotionEvent;", "ev", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "name", "zDWsfFRp", "(Ljava/lang/String;)V", "eszJ2B0a", "()V", "position", "color", "eLbhX59K", "(II)V", "searchString", "ivfTYNl", "(Ljava/lang/String;)I", "njNibPNp", "Landroidx/recyclerview/widget/RecyclerView;", "getParentRv", "()Landroidx/recyclerview/widget/RecyclerView;", "setParentRv", "(Landroidx/recyclerview/widget/RecyclerView;)V", "parentRv", "vo5p9AUA", "[Ljava/lang/String;", "getSectionList", "()[Ljava/lang/String;", "setSectionList", "([Ljava/lang/String;)V", "sectionList", "gmzPK", "Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout$MY3jR;", "getListener", "()Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout$MY3jR;", "setListener", "(Lcom/paytmbank/walletnew/walletaddmoney/FastScrollerLinearLayout$MY3jR;)V", "zYD7SXW6", "I", "getHighlightedPosition", "()I", "setHighlightedPosition", "highlightedPosition", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FastScrollerLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public MY3jR listener;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public RecyclerView parentRv;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String[] sectionList;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int highlightedPosition;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RecyclerView.JQAVH {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a(String str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastScrollerLinearLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.highlightedPosition = -1;
    }

    public final void aXYSYCVY(int newHighLightedPosition) {
        int i10 = this.highlightedPosition;
        this.highlightedPosition = newHighLightedPosition;
        if (newHighLightedPosition != i10) {
            if (i10 >= 0) {
                eLbhX59K(i10, GOEop.text_grey);
            }
            eLbhX59K(newHighLightedPosition, GOEop.color_00b9f5);
        }
    }

    public final void eLbhX59K(int position, int color) {
        View childAt = getChildAt(position);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        View viewFindViewById = childAt.findViewById(IN53Wicu.tv_fast_scroller_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        ((TextView) viewFindViewById).setTextColor(RFQ3AA8.eLbhX59K(context, color));
    }

    public final void eszJ2B0a() {
        removeAllViews();
        for (String str : getSectionList()) {
            Object systemService = getContext().getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View viewInflate = ((LayoutInflater) systemService).inflate(UpCEL.fast_scroll_item, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            View viewFindViewById = viewInflate.findViewById(IN53Wicu.tv_fast_scroller_item);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ((TextView) viewFindViewById).setText(str);
            addView(viewInflate);
        }
    }

    public final int getHighlightedPosition() {
        return this.highlightedPosition;
    }

    public final MY3jR getListener() {
        MY3jR mY3jR = this.listener;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    public final RecyclerView getParentRv() {
        RecyclerView recyclerView = this.parentRv;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parentRv");
        return null;
    }

    public final int ivfTYNl(String searchString) {
        int length = getSectionList().length;
        for (int i10 = 0; i10 < length; i10++) {
            if (StringsKt.equals(getSectionList()[i10], searchString, true)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1) {
            return false;
        }
        int iRound = Math.round(ev.getY());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.view.View");
            if (iRound >= childAt.getTop() && iRound <= childAt.getBottom() && i10 != this.highlightedPosition) {
                View viewFindViewById = childAt.findViewById(IN53Wicu.tv_fast_scroller_item);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                TextView textView = (TextView) viewFindViewById;
                RecyclerView.VI3TfJlk layoutManager = getParentRv().getLayoutManager();
                Boolean boolValueOf = layoutManager != null ? Boolean.valueOf(layoutManager.isSmoothScrolling()) : null;
                Intrinsics.checkNotNull(boolValueOf);
                if (!boolValueOf.booleanValue()) {
                    aXYSYCVY(i10);
                }
                getListener().a(textView.getText().toString());
            }
        }
        return true;
    }

    public final void setHighlightedPosition(int i10) {
        this.highlightedPosition = i10;
    }

    public final void setListener(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.listener = mY3jR;
    }

    public final void setParentRv(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.parentRv = recyclerView;
    }

    public final void setSectionList(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.sectionList = strArr;
    }

    public final void setUpWithRecyclerView(RecyclerView recyclerView, String[] headerList, MY3jR listener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(headerList, "headerList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        setOrientation(1);
        setParentRv(recyclerView);
        setSectionList(headerList);
        setListener(listener);
        eszJ2B0a();
        aXYSYCVY(0);
        RecyclerView.GU39Hcg adapter = getParentRv().getAdapter();
        if (adapter != null) {
            adapter.registerAdapterDataObserver(new AAnYcst());
        }
    }

    public final void zDWsfFRp(String name) {
        int iIvfTYNl = ivfTYNl(name);
        if (iIvfTYNl != -1) {
            aXYSYCVY(iIvfTYNl);
        }
    }

    public final String[] getSectionList() {
        String[] strArr = this.sectionList;
        if (strArr != null) {
            return strArr;
        }
        Intrinsics.throwUninitializedPropertyAccessException(COsHXoE.wGIoa);
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastScrollerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.highlightedPosition = -1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastScrollerLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.highlightedPosition = -1;
    }
}
