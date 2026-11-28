package izbzua8;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.Jg4Z0Io9;
import androidx.core.view.B7egvu;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR extends RecyclerView.GU39Hcg implements izbzua8.RFQ3AA8 {
    public boolean dNE3s;
    public W7Cnq5 fdmP9GD;
    public final Jg4Z0Io9 gmzPK;
    public final VI3TfJlk njNibPNp;
    public boolean pz7TsV;
    public final FragmentManager vo5p9AUA;
    public XbU7b vskcqLTQ;
    public final Jg4Z0Io9 xINpNt2d;
    public final Jg4Z0Io9 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends FragmentManager.Bv3FS {
        public final /* synthetic */ FrameLayout aXYSYCVY;
        public final /* synthetic */ Fragment eszJ2B0a;

        public AAnYcst(Fragment fragment, FrameLayout frameLayout) {
            this.eszJ2B0a = fragment;
            this.aXYSYCVY = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.Bv3FS
        public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
            if (fragment == this.eszJ2B0a) {
                fragmentManager.t6NhO2(this);
                MY3jR.this.rjljd6i(view, this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements XR9Xco {
        public final /* synthetic */ Handler njNibPNp;
        public final /* synthetic */ Runnable vo5p9AUA;

        public LNd998w(Handler handler, Runnable runnable) {
            this.njNibPNp = handler;
            this.vo5p9AUA = runnable;
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR) {
            if (mY3jR == VI3TfJlk.MY3jR.ON_DESTROY) {
                this.njNibPNp.removeCallbacks(this.vo5p9AUA);
                rkdvoZ.getLifecycle().zDWsfFRp(this);
            }
        }
    }

    /* JADX INFO: renamed from: izbzua8.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1464MY3jR implements XR9Xco {
        public final /* synthetic */ izbzua8.AAnYcst njNibPNp;

        public C1464MY3jR(izbzua8.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR) {
            if (MY3jR.this.jdF33N()) {
                return;
            }
            rkdvoZ.getLifecycle().zDWsfFRp(this);
            if (B7egvu.hOK23P5(this.njNibPNp.bsO5Vo())) {
                MY3jR.this.mK94T(this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd extends RecyclerView.JQAVH {
        public N1vNRFSd() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public abstract void onChanged();

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeChanged(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeInserted(int i10, int i11) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeMoved(int i10, int i11, int i12) {
            onChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeRemoved(int i10, int i11) {
            onChanged();
        }

        public /* synthetic */ N1vNRFSd(C1464MY3jR c1464MY3jR) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.JQAVH
        public final void onItemRangeChanged(int i10, int i11, Object obj) {
            onChanged();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MY3jR mY3jR = MY3jR.this;
            mY3jR.pz7TsV = false;
            mY3jR.mTWLV();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 {
        public RecyclerView.JQAVH aXYSYCVY;
        public XR9Xco eLbhX59K;
        public ViewPager2.HicDZW eszJ2B0a;
        public long ivfTYNl = -1;
        public ViewPager2 zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst extends N1vNRFSd {
            public AAnYcst() {
                super(null);
            }

            @Override // izbzua8.MY3jR.N1vNRFSd, androidx.recyclerview.widget.RecyclerView.JQAVH
            public void onChanged() {
                W7Cnq5.this.zDWsfFRp(true);
            }
        }

        /* JADX INFO: renamed from: izbzua8.MY3jR$W7Cnq5$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1465MY3jR extends ViewPager2.HicDZW {
            public C1465MY3jR() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
            public void onPageScrollStateChanged(int i10) {
                W7Cnq5.this.zDWsfFRp(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.HicDZW
            public void onPageSelected(int i10) {
                W7Cnq5.this.zDWsfFRp(false);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements XR9Xco {
            public RFQ3AA8() {
            }

            @Override // androidx.lifecycle.XR9Xco
            public void onStateChanged(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR) {
                W7Cnq5.this.zDWsfFRp(false);
            }
        }

        public W7Cnq5() {
        }

        public void aXYSYCVY(RecyclerView recyclerView) {
            this.zDWsfFRp = eszJ2B0a(recyclerView);
            C1465MY3jR c1465MY3jR = new C1465MY3jR();
            this.eszJ2B0a = c1465MY3jR;
            this.zDWsfFRp.zPJpxWz(c1465MY3jR);
            AAnYcst aAnYcst = new AAnYcst();
            this.aXYSYCVY = aAnYcst;
            MY3jR.this.registerAdapterDataObserver(aAnYcst);
            RFQ3AA8 rfq3aa8 = new RFQ3AA8();
            this.eLbhX59K = rfq3aa8;
            MY3jR.this.njNibPNp.eszJ2B0a(rfq3aa8);
        }

        public void eLbhX59K(RecyclerView recyclerView) {
            eszJ2B0a(recyclerView).rJCQt16(this.eszJ2B0a);
            MY3jR.this.unregisterAdapterDataObserver(this.aXYSYCVY);
            MY3jR.this.njNibPNp.zDWsfFRp(this.eLbhX59K);
            this.zDWsfFRp = null;
        }

        public final ViewPager2 eszJ2B0a(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public void zDWsfFRp(boolean z10) {
            int currentItem;
            Fragment fragment;
            if (MY3jR.this.jdF33N() || this.zDWsfFRp.getScrollState() != 0 || MY3jR.this.gmzPK.osx7Pl0E() || MY3jR.this.getItemCount() == 0 || (currentItem = this.zDWsfFRp.getCurrentItem()) >= MY3jR.this.getItemCount()) {
                return;
            }
            long itemId = MY3jR.this.getItemId(currentItem);
            if ((itemId != this.ivfTYNl || z10) && (fragment = (Fragment) MY3jR.this.gmzPK.zDWsfFRp(itemId)) != null && fragment.isAdded()) {
                this.ivfTYNl = itemId;
                UvR31Td uvR31TdRtsRj = MY3jR.this.vo5p9AUA.rtsRj();
                ArrayList arrayList = new ArrayList();
                Fragment fragment2 = null;
                for (int i10 = 0; i10 < MY3jR.this.gmzPK.mTWLV(); i10++) {
                    long jOZ7qYn = MY3jR.this.gmzPK.oZ7qYn(i10);
                    Fragment fragment3 = (Fragment) MY3jR.this.gmzPK.rJCQt16(i10);
                    if (fragment3.isAdded()) {
                        if (jOZ7qYn != this.ivfTYNl) {
                            VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                            uvR31TdRtsRj.eImdmIyv(fragment3, aAnYcst);
                            arrayList.add(MY3jR.this.vskcqLTQ.eszJ2B0a(fragment3, aAnYcst));
                        } else {
                            fragment2 = fragment3;
                        }
                        fragment3.setMenuVisibility(jOZ7qYn == this.ivfTYNl);
                    }
                }
                if (fragment2 != null) {
                    VI3TfJlk.AAnYcst aAnYcst2 = VI3TfJlk.AAnYcst.RESUMED;
                    uvR31TdRtsRj.eImdmIyv(fragment2, aAnYcst2);
                    arrayList.add(MY3jR.this.vskcqLTQ.eszJ2B0a(fragment2, aAnYcst2));
                }
                if (uvR31TdRtsRj.jAM6dcNA()) {
                    return;
                }
                uvR31TdRtsRj.q1ORKN();
                Collections.reverse(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    MY3jR.this.vskcqLTQ.aXYSYCVY((List) it2.next());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
        public List eszJ2B0a = new CopyOnWriteArrayList();

        public void aXYSYCVY(List list) {
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                throw null;
            }
        }

        public List eLbhX59K(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.eszJ2B0a.iterator();
            if (!it2.hasNext()) {
                return arrayList;
            }
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }

        public List eszJ2B0a(Fragment fragment, VI3TfJlk.AAnYcst aAnYcst) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.eszJ2B0a.iterator();
            if (!it2.hasNext()) {
                return arrayList;
            }
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }

        public List ivfTYNl(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.eszJ2B0a.iterator();
            if (!it2.hasNext()) {
                return arrayList;
            }
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }

        public List zDWsfFRp(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = this.eszJ2B0a.iterator();
            if (!it2.hasNext()) {
                return arrayList;
            }
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public MY3jR(FragmentActivity fragmentActivity) {
        this(fragmentActivity.getSupportFragmentManager(), fragmentActivity.getLifecycle());
    }

    public static long eImdmIyv(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    public static boolean jAM6dcNA(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    public static String q1ORKN(String str, long j10) {
        return str + j10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
    public final boolean onFailedToRecycleView(izbzua8.AAnYcst aAnYcst) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public final void onViewRecycled(izbzua8.AAnYcst aAnYcst) {
        Long lRtsRj = rtsRj(aAnYcst.bsO5Vo().getId());
        if (lRtsRj != null) {
            eTQUrp(lRtsRj.longValue());
            this.xINpNt2d.uTIfLNK0(lRtsRj.longValue());
        }
    }

    public final void eTQUrp(long j10) {
        ViewParent parent;
        Fragment fragment = (Fragment) this.gmzPK.zDWsfFRp(j10);
        if (fragment == null) {
            return;
        }
        if (fragment.getView() != null && (parent = fragment.getView().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!zPJpxWz(j10)) {
            this.zYD7SXW6.uTIfLNK0(j10);
        }
        if (!fragment.isAdded()) {
            this.gmzPK.uTIfLNK0(j10);
            return;
        }
        if (jdF33N()) {
            this.dNE3s = true;
            return;
        }
        if (fragment.isAdded() && zPJpxWz(j10)) {
            List listIvfTYNl = this.vskcqLTQ.ivfTYNl(fragment);
            Fragment.SavedState savedStateQ621agW = this.vo5p9AUA.q621agW(fragment);
            this.vskcqLTQ.aXYSYCVY(listIvfTYNl);
            this.zYD7SXW6.rjljd6i(j10, savedStateQ621agW);
        }
        List listZDWsfFRp = this.vskcqLTQ.zDWsfFRp(fragment);
        try {
            this.vo5p9AUA.rtsRj().rtsRj(fragment).q1ORKN();
            this.gmzPK.uTIfLNK0(j10);
        } finally {
            this.vskcqLTQ.aXYSYCVY(listZDWsfFRp);
        }
    }

    @Override // izbzua8.RFQ3AA8
    public final Parcelable eszJ2B0a() {
        Bundle bundle = new Bundle(this.gmzPK.mTWLV() + this.zYD7SXW6.mTWLV());
        for (int i10 = 0; i10 < this.gmzPK.mTWLV(); i10++) {
            long jOZ7qYn = this.gmzPK.oZ7qYn(i10);
            Fragment fragment = (Fragment) this.gmzPK.zDWsfFRp(jOZ7qYn);
            if (fragment != null && fragment.isAdded()) {
                this.vo5p9AUA.leZeY(bundle, q1ORKN("f#", jOZ7qYn), fragment);
            }
        }
        for (int i11 = 0; i11 < this.zYD7SXW6.mTWLV(); i11++) {
            long jOZ7qYn2 = this.zYD7SXW6.oZ7qYn(i11);
            if (zPJpxWz(jOZ7qYn2)) {
                bundle.putParcelable(q1ORKN("s#", jOZ7qYn2), (Parcelable) this.zYD7SXW6.zDWsfFRp(jOZ7qYn2));
            }
        }
        return bundle;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        return i10;
    }

    public boolean jdF33N() {
        return this.vo5p9AUA.ixFdeR();
    }

    public void mK94T(izbzua8.AAnYcst aAnYcst) {
        Fragment fragment = (Fragment) this.gmzPK.zDWsfFRp(aAnYcst.getItemId());
        if (fragment == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayoutBsO5Vo = aAnYcst.bsO5Vo();
        View view = fragment.getView();
        if (!fragment.isAdded() && view != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragment.isAdded() && view == null) {
            wtGiK9b(fragment, frameLayoutBsO5Vo);
            return;
        }
        if (fragment.isAdded() && view.getParent() != null) {
            if (view.getParent() != frameLayoutBsO5Vo) {
                rjljd6i(view, frameLayoutBsO5Vo);
                return;
            }
            return;
        }
        if (fragment.isAdded()) {
            rjljd6i(view, frameLayoutBsO5Vo);
            return;
        }
        if (jdF33N()) {
            if (this.vo5p9AUA.tV9jQB5()) {
                return;
            }
            this.njNibPNp.eszJ2B0a(new C1464MY3jR(aAnYcst));
            return;
        }
        wtGiK9b(fragment, frameLayoutBsO5Vo);
        List listELbhX59K = this.vskcqLTQ.eLbhX59K(fragment);
        try {
            fragment.setMenuVisibility(false);
            this.vo5p9AUA.rtsRj().ivfTYNl(fragment, "f" + aAnYcst.getItemId()).eImdmIyv(fragment, VI3TfJlk.AAnYcst.STARTED).q1ORKN();
            this.fdmP9GD.zDWsfFRp(false);
        } finally {
            this.vskcqLTQ.aXYSYCVY(listELbhX59K);
        }
    }

    public void mTWLV() {
        if (!this.dNE3s || jdF33N()) {
            return;
        }
        androidx.collection.AAnYcst aAnYcst = new androidx.collection.AAnYcst();
        for (int i10 = 0; i10 < this.gmzPK.mTWLV(); i10++) {
            long jOZ7qYn = this.gmzPK.oZ7qYn(i10);
            if (!zPJpxWz(jOZ7qYn)) {
                aAnYcst.add(Long.valueOf(jOZ7qYn));
                this.xINpNt2d.uTIfLNK0(jOZ7qYn);
            }
        }
        if (!this.pz7TsV) {
            this.dNE3s = false;
            for (int i11 = 0; i11 < this.gmzPK.mTWLV(); i11++) {
                long jOZ7qYn2 = this.gmzPK.oZ7qYn(i11);
                if (!rJCQt16(jOZ7qYn2)) {
                    aAnYcst.add(Long.valueOf(jOZ7qYn2));
                }
            }
        }
        Iterator it2 = aAnYcst.iterator();
        while (it2.hasNext()) {
            eTQUrp(((Long) it2.next()).longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public final izbzua8.AAnYcst onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return izbzua8.AAnYcst.n84TFkA9(viewGroup);
    }

    public final void nyeBEo() {
        Handler handler = new Handler(Looper.getMainLooper());
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.njNibPNp.eszJ2B0a(new LNd998w(handler, rfq3aa8));
        handler.postDelayed(rfq3aa8, 10000L);
    }

    @Override // izbzua8.RFQ3AA8
    public final void oZ7qYn(Parcelable parcelable) {
        if (!this.zYD7SXW6.osx7Pl0E() || !this.gmzPK.osx7Pl0E()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (jAM6dcNA(str, "f#")) {
                this.gmzPK.rjljd6i(eImdmIyv(str, "f#"), this.vo5p9AUA.sgCXktTD(bundle, str));
            } else {
                if (!jAM6dcNA(str, "s#")) {
                    throw new IllegalArgumentException("Unexpected key in savedState: " + str);
                }
                long jEImdmIyv = eImdmIyv(str, "s#");
                Fragment.SavedState savedState = (Fragment.SavedState) bundle.getParcelable(str);
                if (zPJpxWz(jEImdmIyv)) {
                    this.zYD7SXW6.rjljd6i(jEImdmIyv, savedState);
                }
            }
        }
        if (this.gmzPK.osx7Pl0E()) {
            return;
        }
        this.dNE3s = true;
        this.pz7TsV = true;
        mTWLV();
        nyeBEo();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        HicDZW.eszJ2B0a(this.fdmP9GD == null);
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        this.fdmP9GD = w7Cnq5;
        w7Cnq5.aXYSYCVY(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.fdmP9GD.eLbhX59K(recyclerView);
        this.fdmP9GD = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: oyaOvpOs, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(izbzua8.AAnYcst aAnYcst, int i10) {
        long itemId = aAnYcst.getItemId();
        int id2 = aAnYcst.bsO5Vo().getId();
        Long lRtsRj = rtsRj(id2);
        if (lRtsRj != null && lRtsRj.longValue() != itemId) {
            eTQUrp(lRtsRj.longValue());
            this.xINpNt2d.uTIfLNK0(lRtsRj.longValue());
        }
        this.xINpNt2d.rjljd6i(itemId, Integer.valueOf(id2));
        uTIfLNK0(i10);
        if (B7egvu.hOK23P5(aAnYcst.bsO5Vo())) {
            mK94T(aAnYcst);
        }
        mTWLV();
    }

    public abstract Fragment qLLw0g(int i10);

    public final boolean rJCQt16(long j10) {
        View view;
        if (this.xINpNt2d.eLbhX59K(j10)) {
            return true;
        }
        Fragment fragment = (Fragment) this.gmzPK.zDWsfFRp(j10);
        return (fragment == null || (view = fragment.getView()) == null || view.getParent() == null) ? false : true;
    }

    public void rjljd6i(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public final Long rtsRj(int i10) {
        Long lValueOf = null;
        for (int i11 = 0; i11 < this.xINpNt2d.mTWLV(); i11++) {
            if (((Integer) this.xINpNt2d.rJCQt16(i11)).intValue() == i10) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.xINpNt2d.oZ7qYn(i11));
            }
        }
        return lValueOf;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public final void onViewAttachedToWindow(izbzua8.AAnYcst aAnYcst) {
        mK94T(aAnYcst);
        mTWLV();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public final void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public final void uTIfLNK0(int i10) {
        long itemId = getItemId(i10);
        if (this.gmzPK.eLbhX59K(itemId)) {
            return;
        }
        Fragment fragmentQLLw0g = qLLw0g(i10);
        fragmentQLLw0g.setInitialSavedState((Fragment.SavedState) this.zYD7SXW6.zDWsfFRp(itemId));
        this.gmzPK.rjljd6i(itemId, fragmentQLLw0g);
    }

    public final void wtGiK9b(Fragment fragment, FrameLayout frameLayout) {
        this.vo5p9AUA.qTUhfZ(new AAnYcst(fragment, frameLayout), false);
    }

    public boolean zPJpxWz(long j10) {
        return j10 >= 0 && j10 < ((long) getItemCount());
    }

    public MY3jR(FragmentManager fragmentManager, VI3TfJlk vI3TfJlk) {
        this.gmzPK = new Jg4Z0Io9();
        this.zYD7SXW6 = new Jg4Z0Io9();
        this.xINpNt2d = new Jg4Z0Io9();
        this.vskcqLTQ = new XbU7b();
        this.pz7TsV = false;
        this.dNE3s = false;
        this.vo5p9AUA = fragmentManager;
        this.njNibPNp = vI3TfJlk;
        super.setHasStableIds(true);
    }
}
