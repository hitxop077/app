package net.one97.paytm.passbook.utility;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lnet/one97/paytm/passbook/utility/PbCancellableChip;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "q1ORKN", "()V", "", "isSelected", "setSelectedState", "(Z)V", "", "title", "setText", "(Ljava/lang/String;)V", "Lnet/one97/paytm/passbook/utility/PbCancellableChip$MY3jR;", "listener", "setChipClickListener", "(Lnet/one97/paytm/passbook/utility/PbCancellableChip$MY3jR;)V", "Lkh/LNd998w;", "njNibPNp", "Lkh/LNd998w;", "binding", "vo5p9AUA", "Lnet/one97/paytm/passbook/utility/PbCancellableChip$MY3jR;", "chipClickListener", "gmzPK", "Z", "isSelectedState", "MY3jR", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PbCancellableChip extends ConstraintLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public boolean isSelectedState;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final p324kh.LNd998w binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public MY3jR chipClickListener;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(boolean z10);

        void eszJ2B0a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PbCancellableChip(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        p324kh.LNd998w lNd998wELbhX59K = p324kh.LNd998w.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(lNd998wELbhX59K, "inflate(...)");
        this.binding = lNd998wELbhX59K;
        this.isSelectedState = true;
        q1ORKN();
    }

    private final void q1ORKN() {
        p324kh.LNd998w lNd998w = this.binding;
        CardView chipContainer = lNd998w.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(chipContainer, "chipContainer");
        NUIvmoc.zPJpxWz(chipContainer, 0L, new Function0() { // from class: net.one97.paytm.passbook.utility.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PbCancellableChip.uTIfLNK0(this.njNibPNp);
            }
        }, 1, null);
        AppCompatImageView ivCross = lNd998w.gmzPK;
        Intrinsics.checkNotNullExpressionValue(ivCross, "ivCross");
        NUIvmoc.zPJpxWz(ivCross, 0L, new Function0() { // from class: net.one97.paytm.passbook.utility.ECK8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PbCancellableChip.uYRSwDm(this.njNibPNp);
            }
        }, 1, null);
    }

    public static final Unit uTIfLNK0(PbCancellableChip pbCancellableChip) {
        MY3jR mY3jR = pbCancellableChip.chipClickListener;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY(!pbCancellableChip.isSelectedState);
        }
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(PbCancellableChip pbCancellableChip) {
        MY3jR mY3jR = pbCancellableChip.chipClickListener;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        return Unit.INSTANCE;
    }

    public final void setChipClickListener(MY3jR listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.chipClickListener = listener;
    }

    public final void setSelectedState(boolean isSelected) {
        p324kh.LNd998w lNd998w = this.binding;
        if (isSelected) {
            this.isSelectedState = true;
            TextView textView = lNd998w.zYD7SXW6;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setTextColor(UvR31Td.dUI84(context, net.one97.paytm.passbook.Bv3FS.textNeutralInverse));
            CardView cardView = lNd998w.vo5p9AUA;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            cardView.setCardBackgroundColor(UvR31Td.dUI84(context2, net.one97.paytm.passbook.Bv3FS.backgroundPrimaryStrong));
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            AppCompatImageView ivCross = lNd998w.gmzPK;
            Intrinsics.checkNotNullExpressionValue(ivCross, "ivCross");
            ycaGN.aXYSYCVY(ivCross, net.one97.paytm.passbook.Bv3FS.iconNeutralInverse);
            return;
        }
        this.isSelectedState = false;
        TextView textView2 = lNd998w.zYD7SXW6;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView2.setTextColor(UvR31Td.dUI84(context3, net.one97.paytm.passbook.Bv3FS.textNeutralMedium));
        CardView cardView2 = lNd998w.vo5p9AUA;
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        cardView2.setCardBackgroundColor(UvR31Td.dUI84(context4, net.one97.paytm.passbook.Bv3FS.backgroundNeutralWeak));
        YcaGN ycaGN2 = YcaGN.eszJ2B0a;
        AppCompatImageView ivCross2 = lNd998w.gmzPK;
        Intrinsics.checkNotNullExpressionValue(ivCross2, "ivCross");
        ycaGN2.aXYSYCVY(ivCross2, net.one97.paytm.passbook.Bv3FS.iconNeutralMedium);
    }

    public final void setText(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.binding.zYD7SXW6.setText(title);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PbCancellableChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        p324kh.LNd998w lNd998wELbhX59K = p324kh.LNd998w.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(lNd998wELbhX59K, "inflate(...)");
        this.binding = lNd998wELbhX59K;
        this.isSelectedState = true;
        q1ORKN();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PbCancellableChip(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        p324kh.LNd998w lNd998wELbhX59K = p324kh.LNd998w.eLbhX59K(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(lNd998wELbhX59K, "inflate(...)");
        this.binding = lNd998wELbhX59K;
        this.isSelectedState = true;
        q1ORKN();
    }
}
