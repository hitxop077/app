package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LksRT6 implements LayoutInflater.Factory2 {
    public final FragmentManager njNibPNp;

    public LksRT6(FragmentManager fragmentManager) {
        this.njNibPNp = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        I1KGSb0S i1KGSb0SWtGiK9b;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.njNibPNp);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, Item.KEY_CLASS);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, nzq191.RFQ3AA8.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(nzq191.RFQ3AA8.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(nzq191.RFQ3AA8.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(nzq191.RFQ3AA8.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !Jg4Z0Io9.aXYSYCVY(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentYRhi0ouT = resourceId != -1 ? this.njNibPNp.yRhi0ouT(resourceId) : null;
        if (fragmentYRhi0ouT == null && string != null) {
            fragmentYRhi0ouT = this.njNibPNp.iQPti(string);
        }
        if (fragmentYRhi0ouT == null && id2 != -1) {
            fragmentYRhi0ouT = this.njNibPNp.yRhi0ouT(id2);
        }
        if (fragmentYRhi0ouT == null) {
            fragmentYRhi0ouT = this.njNibPNp.nZaGFW().eszJ2B0a(context.getClassLoader(), attributeValue);
            fragmentYRhi0ouT.mFromLayout = true;
            fragmentYRhi0ouT.mFragmentId = resourceId != 0 ? resourceId : id2;
            fragmentYRhi0ouT.mContainerId = id2;
            fragmentYRhi0ouT.mTag = string;
            fragmentYRhi0ouT.mInLayout = true;
            FragmentManager fragmentManager = this.njNibPNp;
            fragmentYRhi0ouT.mFragmentManager = fragmentManager;
            fragmentYRhi0ouT.mHost = fragmentManager.gGesuy64();
            fragmentYRhi0ouT.onInflate(this.njNibPNp.gGesuy64().osx7Pl0E(), attributeSet, fragmentYRhi0ouT.mSavedFragmentState);
            i1KGSb0SWtGiK9b = this.njNibPNp.q1ORKN(fragmentYRhi0ouT);
            if (FragmentManager.sxIF4R1(2)) {
                fragmentYRhi0ouT.toString();
                Integer.toHexString(resourceId);
            }
        } else {
            if (fragmentYRhi0ouT.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
            }
            fragmentYRhi0ouT.mInLayout = true;
            FragmentManager fragmentManager2 = this.njNibPNp;
            fragmentYRhi0ouT.mFragmentManager = fragmentManager2;
            fragmentYRhi0ouT.mHost = fragmentManager2.gGesuy64();
            fragmentYRhi0ouT.onInflate(this.njNibPNp.gGesuy64().osx7Pl0E(), attributeSet, fragmentYRhi0ouT.mSavedFragmentState);
            i1KGSb0SWtGiK9b = this.njNibPNp.wtGiK9b(fragmentYRhi0ouT);
            if (FragmentManager.sxIF4R1(2)) {
                fragmentYRhi0ouT.toString();
                Integer.toHexString(resourceId);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        djvjw.RFQ3AA8.dUI84(fragmentYRhi0ouT, viewGroup);
        fragmentYRhi0ouT.mContainer = viewGroup;
        i1KGSb0SWtGiK9b.uTIfLNK0();
        i1KGSb0SWtGiK9b.zPJpxWz();
        View view2 = fragmentYRhi0ouT.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentYRhi0ouT.mView.getTag() == null) {
            fragmentYRhi0ouT.mView.setTag(string);
        }
        fragmentYRhi0ouT.mView.addOnAttachStateChangeListener(new MY3jR(i1KGSb0SWtGiK9b));
        return fragmentYRhi0ouT.mView;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements View.OnAttachStateChangeListener {
        public final /* synthetic */ I1KGSb0S njNibPNp;

        public MY3jR(I1KGSb0S i1KGSb0S) {
            this.njNibPNp = i1KGSb0S;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentQLLw0g = this.njNibPNp.qLLw0g();
            this.njNibPNp.uTIfLNK0();
            ZTkvew3.n84TFkA9((ViewGroup) fragmentQLLw0g.mView.getParent(), LksRT6.this.njNibPNp).rJCQt16();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
