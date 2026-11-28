package net.one97.paytm.vipcashback.widget;

import Mp.HicDZW;
import Mp.LNd998w;
import Mp.XbU7b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ'\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ%\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u000e\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\"\u0010&\u001a\u00020\u00028\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0005¨\u0006'"}, d2 = {"Lnet/one97/paytm/vipcashback/widget/MerchantProgressTimelineView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "aXYSYCVY", "totalWidth", "currentTxnCount", "totalTxnCount", "eszJ2B0a", "(III)V", "eLbhX59K", "(II)V", "njNibPNp", "I", "getTotalWidth", "()I", "setTotalWidth", "(I)V", "vo5p9AUA", "getCurrentTxnCount", "setCurrentTxnCount", "gmzPK", "getTotalTxnCount", "setTotalTxnCount", "zYD7SXW6", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "mContext", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MerchantProgressTimelineView extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int totalTxnCount;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int totalWidth;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int currentTxnCount;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Context mContext;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MerchantProgressTimelineView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void aXYSYCVY(Context context, AttributeSet attrs, int defStyleAttr) {
        Intrinsics.checkNotNullParameter(context, "context");
        setMContext(context);
        setOrientation(0);
        setGravity(16);
    }

    public final void eLbhX59K(int currentTxnCount, int totalTxnCount) {
        removeAllViews();
        ProgressBar progressBar = new ProgressBar(getMContext(), null, R.attr.progressBarStyleHorizontal);
        progressBar.setBackgroundColor(RFQ3AA8.eLbhX59K(getMContext(), Kc.RFQ3AA8.color_e2ebee));
        progressBar.setProgressTintList(ColorStateList.valueOf(RFQ3AA8.eLbhX59K(getMContext(), LNd998w.color_00c673)));
        progressBar.setLayoutParams(new LinearLayout.LayoutParams((int) (((double) this.totalWidth) * 0.8d), getMContext().getResources().getDimensionPixelSize(Kc.LNd998w.dimen_3dp), 1.0f));
        progressBar.setMax(totalTxnCount);
        progressBar.setProgress(currentTxnCount);
        addView(progressBar);
        TextView textView = new TextView(getContext());
        textView.setText(getContext().getString(HicDZW.x_left, Integer.valueOf(totalTxnCount - currentTxnCount)));
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(RFQ3AA8.eLbhX59K(getContext(), Kc.RFQ3AA8.color_666666));
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(Kc.LNd998w.dimen_4dp);
        int i10 = dimensionPixelSize * 2;
        int i11 = dimensionPixelSize / 2;
        textView.setPadding(i10, i11, i10, i11);
        textView.setSingleLine();
        textView.setBackground(RFQ3AA8.osx7Pl0E(getContext(), XbU7b.shape_solid_bg_grey));
        addView(textView);
    }

    public final void eszJ2B0a(int totalWidth, int currentTxnCount, int totalTxnCount) {
        this.totalWidth = totalWidth;
        this.currentTxnCount = currentTxnCount;
        this.totalTxnCount = totalTxnCount;
        eLbhX59K(currentTxnCount, totalTxnCount);
    }

    public final int getCurrentTxnCount() {
        return this.currentTxnCount;
    }

    public final Context getMContext() {
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContext");
        return null;
    }

    public final int getTotalTxnCount() {
        return this.totalTxnCount;
    }

    public final int getTotalWidth() {
        return this.totalWidth;
    }

    public final void setCurrentTxnCount(int i10) {
        this.currentTxnCount = i10;
    }

    public final void setMContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.mContext = context;
    }

    public final void setTotalTxnCount(int i10) {
        this.totalTxnCount = i10;
    }

    public final void setTotalWidth(int i10) {
        this.totalWidth = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MerchantProgressTimelineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MerchantProgressTimelineView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        aXYSYCVY(context, attributeSet, i10);
    }
}
