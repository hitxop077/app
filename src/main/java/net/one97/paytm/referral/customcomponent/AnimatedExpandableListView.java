package net.one97.paytm.referral.customcomponent;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0005\u001a\u001b\u001c\u001d\u001eB\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lnet/one97/paytm/referral/customcomponent/AnimatedExpandableListView;", "Landroid/widget/ExpandableListView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/widget/ExpandableListAdapter;", "adapter", "", "setAdapter", "(Landroid/widget/ExpandableListAdapter;)V", "groupPos", "", "aXYSYCVY", "(I)Z", "eszJ2B0a", "Lnet/one97/paytm/referral/customcomponent/AnimatedExpandableListView$MY3jR;", "njNibPNp", "Lnet/one97/paytm/referral/customcomponent/AnimatedExpandableListView$MY3jR;", "vo5p9AUA", "N1vNRFSd", "MY3jR", "RFQ3AA8", "LNd998w", "AAnYcst", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnimatedExpandableListView extends ExpandableListView {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MY3jR adapter;
    public static final int gmzPK = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Animation {
        public final View gmzPK;
        public final int njNibPNp;
        public final int vo5p9AUA;
        public final N1vNRFSd zYD7SXW6;

        public LNd998w(View v10, int i10, int i11, N1vNRFSd info) {
            Intrinsics.checkNotNullParameter(v10, "v");
            Intrinsics.checkNotNullParameter(info, "info");
            this.njNibPNp = i10;
            this.vo5p9AUA = i11 - i10;
            this.gmzPK = v10;
            this.zYD7SXW6 = info;
            v10.getLayoutParams().height = i10;
            v10.requestLayout();
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            super.applyTransformation(f10, t10);
            if (f10 < 1.0f) {
                int i10 = this.njNibPNp + ((int) (this.vo5p9AUA * f10));
                this.gmzPK.getLayoutParams().height = i10;
                this.zYD7SXW6.osx7Pl0E(i10);
                this.gmzPK.requestLayout();
                return;
            }
            int i11 = this.njNibPNp + this.vo5p9AUA;
            this.gmzPK.getLayoutParams().height = i11;
            this.zYD7SXW6.osx7Pl0E(i11);
            this.gmzPK.requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends BaseExpandableListAdapter {
        public static final C1963MY3jR eLbhX59K = new C1963MY3jR(null);
        public static final int zDWsfFRp = 8;
        public AnimatedExpandableListView aXYSYCVY;
        public final SparseArray eszJ2B0a = new SparseArray();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Animation.AnimationListener {
            public final /* synthetic */ View gmzPK;
            public final /* synthetic */ int vo5p9AUA;

            public AAnYcst(int i10, View view) {
                this.vo5p9AUA = i10;
                this.gmzPK = view;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                MY3jR.this.qLLw0g(this.vo5p9AUA);
                MY3jR.this.notifyDataSetChanged();
                ((RFQ3AA8) this.gmzPK).setTag(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.referral.customcomponent.AnimatedExpandableListView$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1963MY3jR {
            public /* synthetic */ C1963MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public C1963MY3jR() {
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements Animation.AnimationListener {
            public final /* synthetic */ ExpandableListView gmzPK;
            public final /* synthetic */ int vo5p9AUA;
            public final /* synthetic */ View xINpNt2d;
            public final /* synthetic */ N1vNRFSd zYD7SXW6;

            public RFQ3AA8(int i10, ExpandableListView expandableListView, N1vNRFSd n1vNRFSd, View view) {
                this.vo5p9AUA = i10;
                this.gmzPK = expandableListView;
                this.zYD7SXW6 = n1vNRFSd;
                this.xINpNt2d = view;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                MY3jR.this.qLLw0g(this.vo5p9AUA);
                this.gmzPK.collapseGroup(this.vo5p9AUA);
                MY3jR.this.notifyDataSetChanged();
                this.zYD7SXW6.osx7Pl0E(-1);
                ((RFQ3AA8) this.xINpNt2d).setTag(0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        }

        public final N1vNRFSd aXYSYCVY(int i10) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) this.eszJ2B0a.get(i10);
            if (n1vNRFSd != null) {
                return n1vNRFSd;
            }
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd();
            this.eszJ2B0a.put(i10, n1vNRFSd2);
            return n1vNRFSd2;
        }

        public final void dUI84(int i10) {
            aXYSYCVY(i10).osx7Pl0E(-1);
        }

        public final int eLbhX59K(int i10, int i11) {
            return 0;
        }

        @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
        public int getChildType(int i10, int i11) {
            if (aXYSYCVY(i10).eszJ2B0a()) {
                return 0;
            }
            return eLbhX59K(i10, i11) + 1;
        }

        @Override // android.widget.BaseExpandableListAdapter, android.widget.HeterogeneousExpandableList
        public int getChildTypeCount() {
            return zDWsfFRp() + 1;
        }

        @Override // android.widget.ExpandableListAdapter
        public View getChildView(int i10, int i11, boolean z10, View view, ViewGroup viewGroup) {
            int i12;
            int iIntValue;
            ViewGroup parent = viewGroup;
            Intrinsics.checkNotNullParameter(parent, "parent");
            N1vNRFSd n1vNRFSdAXYSYCVY = aXYSYCVY(i10);
            if (!n1vNRFSdAXYSYCVY.eszJ2B0a()) {
                return ivfTYNl(i10, i11, z10, view, viewGroup);
            }
            View rfq3aa8 = view;
            if (!(rfq3aa8 instanceof RFQ3AA8)) {
                rfq3aa8 = new RFQ3AA8(parent.getContext());
                rfq3aa8.setLayoutParams(new AbsListView.LayoutParams(-1, 0));
            }
            View view2 = rfq3aa8;
            if (i11 < n1vNRFSdAXYSYCVY.zDWsfFRp()) {
                ((RFQ3AA8) view2).getLayoutParams().height = 0;
                return view2;
            }
            ExpandableListView expandableListView = (ExpandableListView) parent;
            RFQ3AA8 rfq3aa9 = (RFQ3AA8) view2;
            rfq3aa9.aXYSYCVY();
            rfq3aa9.eLbhX59K(expandableListView.getDivider(), parent.getMeasuredWidth(), expandableListView.getDividerHeight());
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(parent.getWidth(), 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int height = parent.getHeight();
            int iOsx7Pl0E = osx7Pl0E(i10);
            int iZDWsfFRp = n1vNRFSdAXYSYCVY.zDWsfFRp();
            int i13 = 0;
            while (true) {
                if (iZDWsfFRp >= iOsx7Pl0E) {
                    i12 = 1;
                    break;
                }
                int i14 = iOsx7Pl0E;
                i12 = 1;
                View viewIvfTYNl = ivfTYNl(i10, iZDWsfFRp, iZDWsfFRp == iOsx7Pl0E + (-1), null, parent);
                ViewGroup.LayoutParams layoutParams = viewIvfTYNl.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.AbsListView.LayoutParams");
                int i15 = ((AbsListView.LayoutParams) layoutParams).height;
                viewIvfTYNl.measure(iMakeMeasureSpec, i15 > 0 ? View.MeasureSpec.makeMeasureSpec(i15, 1073741824) : iMakeMeasureSpec2);
                int measuredHeight = i13 + viewIvfTYNl.getMeasuredHeight();
                if (measuredHeight >= height) {
                    rfq3aa9.eszJ2B0a(viewIvfTYNl);
                    i13 = measuredHeight + (((i14 - iZDWsfFRp) - 1) * (measuredHeight / (iZDWsfFRp + 1)));
                    break;
                }
                rfq3aa9.eszJ2B0a(viewIvfTYNl);
                iZDWsfFRp++;
                parent = viewGroup;
                i13 = measuredHeight;
                iOsx7Pl0E = i14;
            }
            int i16 = i13;
            Object tag = rfq3aa9.getTag();
            if (tag == null) {
                iIntValue = 0;
            } else {
                Integer num = (Integer) tag;
                Intrinsics.checkNotNull(num);
                iIntValue = num.intValue();
            }
            if (n1vNRFSdAXYSYCVY.eLbhX59K() && iIntValue != i12) {
                LNd998w lNd998w = new LNd998w(view2, 0, i16, n1vNRFSdAXYSYCVY);
                lNd998w.setDuration(400L);
                lNd998w.setAnimationListener(new AAnYcst(i10, view2));
                rfq3aa9.startAnimation(lNd998w);
                rfq3aa9.setTag(Integer.valueOf(i12));
                return view2;
            }
            if (n1vNRFSdAXYSYCVY.eLbhX59K() || iIntValue == 2) {
                return view2;
            }
            if (n1vNRFSdAXYSYCVY.aXYSYCVY() == -1) {
                n1vNRFSdAXYSYCVY.osx7Pl0E(i16);
            }
            LNd998w lNd998w2 = new LNd998w(view2, n1vNRFSdAXYSYCVY.aXYSYCVY(), 0, n1vNRFSdAXYSYCVY);
            lNd998w2.setDuration(400L);
            lNd998w2.setAnimationListener(new RFQ3AA8(i10, expandableListView, n1vNRFSdAXYSYCVY, view2));
            rfq3aa9.startAnimation(lNd998w2);
            rfq3aa9.setTag(2);
            return view2;
        }

        @Override // android.widget.ExpandableListAdapter
        public int getChildrenCount(int i10) {
            N1vNRFSd n1vNRFSdAXYSYCVY = aXYSYCVY(i10);
            return n1vNRFSdAXYSYCVY.eszJ2B0a() ? n1vNRFSdAXYSYCVY.zDWsfFRp() + 1 : osx7Pl0E(i10);
        }

        public abstract View ivfTYNl(int i10, int i11, boolean z10, View view, ViewGroup viewGroup);

        public final void oZ7qYn(AnimatedExpandableListView parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.aXYSYCVY = parent;
        }

        public abstract int osx7Pl0E(int i10);

        public final void qLLw0g(int i10) {
            aXYSYCVY(i10).ivfTYNl(false);
        }

        public final void rjljd6i(int i10, int i11) {
            N1vNRFSd n1vNRFSdAXYSYCVY = aXYSYCVY(i10);
            n1vNRFSdAXYSYCVY.ivfTYNl(true);
            n1vNRFSdAXYSYCVY.oZ7qYn(i11);
            n1vNRFSdAXYSYCVY.dUI84(false);
        }

        public final int zDWsfFRp() {
            return 1;
        }

        public final void zPJpxWz(int i10, int i11) {
            N1vNRFSd n1vNRFSdAXYSYCVY = aXYSYCVY(i10);
            n1vNRFSdAXYSYCVY.ivfTYNl(true);
            n1vNRFSdAXYSYCVY.oZ7qYn(i11);
            n1vNRFSdAXYSYCVY.dUI84(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public boolean aXYSYCVY;
        public int eLbhX59K;
        public boolean eszJ2B0a;
        public int zDWsfFRp = -1;

        public final int aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final void dUI84(boolean z10) {
            this.aXYSYCVY = z10;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final void ivfTYNl(boolean z10) {
            this.eszJ2B0a = z10;
        }

        public final void oZ7qYn(int i10) {
            this.eLbhX59K = i10;
        }

        public final void osx7Pl0E(int i10) {
            this.zDWsfFRp = i10;
        }

        public final int zDWsfFRp() {
            return this.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends View {
        public int gmzPK;
        public final List njNibPNp;
        public Drawable vo5p9AUA;
        public int zYD7SXW6;

        public RFQ3AA8(Context context) {
            super(context);
            this.njNibPNp = new ArrayList();
        }

        public final void aXYSYCVY() {
            this.njNibPNp.clear();
        }

        @Override // android.view.View
        public void dispatchDraw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            canvas.save();
            Drawable drawable = this.vo5p9AUA;
            if (drawable != null) {
                Intrinsics.checkNotNull(drawable);
                drawable.setBounds(0, 0, this.gmzPK, this.zYD7SXW6);
            }
            int size = this.njNibPNp.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) this.njNibPNp.get(i10);
                canvas.save();
                canvas.clipRect(0, 0, getWidth(), view.getMeasuredHeight());
                view.draw(canvas);
                canvas.restore();
                Drawable drawable2 = this.vo5p9AUA;
                if (drawable2 != null) {
                    Intrinsics.checkNotNull(drawable2);
                    drawable2.draw(canvas);
                    canvas.translate(0.0f, this.zYD7SXW6);
                }
                canvas.translate(0.0f, view.getMeasuredHeight());
            }
            canvas.restore();
        }

        public final void eLbhX59K(Drawable drawable, int i10, int i11) {
            if (drawable != null) {
                this.vo5p9AUA = drawable;
                this.gmzPK = i10;
                this.zYD7SXW6 = i11;
                drawable.setBounds(0, 0, i10, i11);
            }
        }

        public final void eszJ2B0a(View childView) {
            Intrinsics.checkNotNullParameter(childView, "childView");
            childView.layout(0, 0, getWidth(), childView.getMeasuredHeight());
            this.njNibPNp.add(childView);
        }

        @Override // android.view.View
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            int size = this.njNibPNp.size();
            for (int i14 = 0; i14 < size; i14++) {
                View view = (View) this.njNibPNp.get(i14);
                view.layout(i10, i11, view.getMeasuredWidth() + i10, view.getMeasuredHeight() + i11);
            }
        }
    }

    public AnimatedExpandableListView(Context context) {
        super(context);
    }

    public final boolean aXYSYCVY(int groupPos) {
        int firstVisiblePosition;
        MY3jR mY3jR = this.adapter;
        Intrinsics.checkNotNull(mY3jR);
        if (groupPos == mY3jR.getGroupCount() - 1) {
            return expandGroup(groupPos, true);
        }
        int flatListPosition = getFlatListPosition(ExpandableListView.getPackedPositionForGroup(groupPos));
        if (flatListPosition == -1 || (firstVisiblePosition = flatListPosition - getFirstVisiblePosition()) >= getChildCount() || getChildAt(firstVisiblePosition).getBottom() < getBottom()) {
            MY3jR mY3jR2 = this.adapter;
            Intrinsics.checkNotNull(mY3jR2);
            mY3jR2.zPJpxWz(groupPos, 0);
            return expandGroup(groupPos);
        }
        MY3jR mY3jR3 = this.adapter;
        Intrinsics.checkNotNull(mY3jR3);
        mY3jR3.dUI84(groupPos);
        return expandGroup(groupPos);
    }

    public final boolean eszJ2B0a(int groupPos) {
        int flatListPosition = getFlatListPosition(ExpandableListView.getPackedPositionForGroup(groupPos));
        if (flatListPosition != -1) {
            int firstVisiblePosition = flatListPosition - getFirstVisiblePosition();
            if (firstVisiblePosition < 0 || firstVisiblePosition >= getChildCount()) {
                return collapseGroup(groupPos);
            }
            if (getChildAt(firstVisiblePosition).getBottom() >= getBottom()) {
                return collapseGroup(groupPos);
            }
        }
        long expandableListPosition = getExpandableListPosition(getFirstVisiblePosition());
        int packedPositionChild = ExpandableListView.getPackedPositionChild(expandableListPosition);
        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(expandableListPosition);
        if (packedPositionChild == -1 || packedPositionGroup != groupPos) {
            packedPositionChild = 0;
        }
        MY3jR mY3jR = this.adapter;
        Intrinsics.checkNotNull(mY3jR);
        mY3jR.rjljd6i(groupPos, packedPositionChild);
        MY3jR mY3jR2 = this.adapter;
        Intrinsics.checkNotNull(mY3jR2);
        mY3jR2.notifyDataSetChanged();
        return isGroupExpanded(groupPos);
    }

    @Override // android.widget.ExpandableListView
    public void setAdapter(ExpandableListAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        super.setAdapter(adapter);
        if (!(adapter instanceof MY3jR)) {
            throw new ClassCastException(adapter + " must implement AnimatedExpandableListAdapter");
        }
        MY3jR mY3jR = (MY3jR) adapter;
        this.adapter = mY3jR;
        Intrinsics.checkNotNull(mY3jR);
        mY3jR.oZ7qYn(this);
    }

    public AnimatedExpandableListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AnimatedExpandableListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
