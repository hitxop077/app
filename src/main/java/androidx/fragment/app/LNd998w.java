package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.view.B7egvu;
import androidx.core.view.IJQvNt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends ZTkvew3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends XbU7b {
        public final boolean aXYSYCVY;
        public boolean eLbhX59K;
        public O5Z56VT6.MY3jR zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ZTkvew3.LNd998w operation, boolean z10) {
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.aXYSYCVY = z10;
        }

        public final O5Z56VT6.MY3jR eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.eLbhX59K) {
                return this.zDWsfFRp;
            }
            O5Z56VT6.MY3jR mY3jRAXYSYCVY = O5Z56VT6.aXYSYCVY(context, eszJ2B0a().oZ7qYn(), eszJ2B0a().dUI84() == ZTkvew3.LNd998w.AAnYcst.VISIBLE, this.aXYSYCVY);
            this.zDWsfFRp = mY3jRAXYSYCVY;
            this.eLbhX59K = true;
            return mY3jRAXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends XbU7b {
        public final Object aXYSYCVY;
        public final boolean eLbhX59K;
        public final Object zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(ZTkvew3.LNd998w operation, boolean z10, boolean z11) {
            Object returnTransition;
            super(operation);
            Intrinsics.checkNotNullParameter(operation, "operation");
            ZTkvew3.LNd998w.AAnYcst aAnYcstDUI84 = operation.dUI84();
            ZTkvew3.LNd998w.AAnYcst aAnYcst = ZTkvew3.LNd998w.AAnYcst.VISIBLE;
            if (aAnYcstDUI84 == aAnYcst) {
                Fragment fragmentOZ7qYn = operation.oZ7qYn();
                returnTransition = z10 ? fragmentOZ7qYn.getReenterTransition() : fragmentOZ7qYn.getEnterTransition();
            } else {
                Fragment fragmentOZ7qYn2 = operation.oZ7qYn();
                returnTransition = z10 ? fragmentOZ7qYn2.getReturnTransition() : fragmentOZ7qYn2.getExitTransition();
            }
            this.aXYSYCVY = returnTransition;
            this.eLbhX59K = operation.dUI84() == aAnYcst ? z10 ? operation.oZ7qYn().getAllowReturnTransitionOverlap() : operation.oZ7qYn().getAllowEnterTransitionOverlap() : true;
            this.zDWsfFRp = z11 ? z10 ? operation.oZ7qYn().getSharedElementReturnTransition() : operation.oZ7qYn().getSharedElementEnterTransition() : null;
        }

        public final boolean dUI84() {
            return this.zDWsfFRp != null;
        }

        public final YcaGN eLbhX59K() {
            YcaGN ycaGNZDWsfFRp = zDWsfFRp(this.aXYSYCVY);
            YcaGN ycaGNZDWsfFRp2 = zDWsfFRp(this.zDWsfFRp);
            if (ycaGNZDWsfFRp == null || ycaGNZDWsfFRp2 == null || ycaGNZDWsfFRp == ycaGNZDWsfFRp2) {
                return ycaGNZDWsfFRp == null ? ycaGNZDWsfFRp2 : ycaGNZDWsfFRp;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + eszJ2B0a().oZ7qYn() + " returned Transition " + this.aXYSYCVY + " which uses a different Transition  type than its shared element transition " + this.zDWsfFRp).toString());
        }

        public final Object ivfTYNl() {
            return this.zDWsfFRp;
        }

        public final boolean oZ7qYn() {
            return this.eLbhX59K;
        }

        public final Object osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public final YcaGN zDWsfFRp(Object obj) {
            if (obj == null) {
                return null;
            }
            YcaGN ycaGN = O0DWnU.aXYSYCVY;
            if (ycaGN != null && ycaGN.dUI84(obj)) {
                return ycaGN;
            }
            YcaGN ycaGN2 = O0DWnU.eLbhX59K;
            if (ycaGN2 != null && ycaGN2.dUI84(obj)) {
                return ycaGN2;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + eszJ2B0a().oZ7qYn() + " is not a valid framework Transition or AndroidX Transition");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class HicDZW extends Lambda implements Function1 {
        final /* synthetic */ Collection<String> $names;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Collection<String> collection) {
            super(1);
            this.$names = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Map.Entry<String, View> entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            return Boolean.valueOf(CollectionsKt.contains(this.$names, B7egvu.ceTXybVl(entry.getValue())));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C0600LNd998w {
        public static final C0600LNd998w eszJ2B0a = new C0600LNd998w();

        public final long eszJ2B0a(AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR extends ZTkvew3.AAnYcst {
        public final AAnYcst zDWsfFRp;

        /* JADX INFO: renamed from: androidx.fragment.app.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AnimationAnimationListenerC0601MY3jR implements Animation.AnimationListener {
            public final /* synthetic */ View gmzPK;
            public final /* synthetic */ ZTkvew3.LNd998w njNibPNp;
            public final /* synthetic */ ViewGroup vo5p9AUA;
            public final /* synthetic */ MY3jR zYD7SXW6;

            public AnimationAnimationListenerC0601MY3jR(ZTkvew3.LNd998w lNd998w, ViewGroup viewGroup, View view, MY3jR mY3jR) {
                this.njNibPNp = lNd998w;
                this.vo5p9AUA = viewGroup;
                this.gmzPK = view;
                this.zYD7SXW6 = mY3jR;
            }

            public static final void aXYSYCVY(ViewGroup container, View view, MY3jR this$0) {
                Intrinsics.checkNotNullParameter(container, "$container");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                container.endViewTransition(view);
                this$0.oZ7qYn().eszJ2B0a().ivfTYNl(this$0);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                final ViewGroup viewGroup = this.vo5p9AUA;
                final View view = this.gmzPK;
                final MY3jR mY3jR = this.zYD7SXW6;
                viewGroup.post(new Runnable() { // from class: androidx.fragment.app.RFQ3AA8
                    @Override // java.lang.Runnable
                    public final void run() {
                        LNd998w.MY3jR.AnimationAnimationListenerC0601MY3jR.aXYSYCVY(viewGroup, view, mY3jR);
                    }
                });
                if (FragmentManager.sxIF4R1(2)) {
                    Objects.toString(this.njNibPNp);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (FragmentManager.sxIF4R1(2)) {
                    Objects.toString(this.njNibPNp);
                }
            }
        }

        public MY3jR(AAnYcst animationInfo) {
            Intrinsics.checkNotNullParameter(animationInfo, "animationInfo");
            this.zDWsfFRp = animationInfo;
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void eLbhX59K(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            ZTkvew3.LNd998w lNd998wEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
            View view = lNd998wEszJ2B0a.oZ7qYn().mView;
            view.clearAnimation();
            container.endViewTransition(view);
            this.zDWsfFRp.eszJ2B0a().ivfTYNl(this);
            if (FragmentManager.sxIF4R1(2)) {
                lNd998wEszJ2B0a.toString();
            }
        }

        public final AAnYcst oZ7qYn() {
            return this.zDWsfFRp;
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void zDWsfFRp(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.zDWsfFRp.aXYSYCVY()) {
                this.zDWsfFRp.eszJ2B0a().ivfTYNl(this);
                return;
            }
            Context context = container.getContext();
            ZTkvew3.LNd998w lNd998wEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
            View view = lNd998wEszJ2B0a.oZ7qYn().mView;
            AAnYcst aAnYcst = this.zDWsfFRp;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            O5Z56VT6.MY3jR mY3jRELbhX59K = aAnYcst.eLbhX59K(context);
            if (mY3jRELbhX59K == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Animation animation = mY3jRELbhX59K.eszJ2B0a;
            if (animation == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (lNd998wEszJ2B0a.dUI84() != ZTkvew3.LNd998w.AAnYcst.REMOVED) {
                view.startAnimation(animation);
                this.zDWsfFRp.eszJ2B0a().ivfTYNl(this);
                return;
            }
            container.startViewTransition(view);
            O5Z56VT6.AAnYcst aAnYcst2 = new O5Z56VT6.AAnYcst(animation, container, view);
            aAnYcst2.setAnimationListener(new AnimationAnimationListenerC0601MY3jR(lNd998wEszJ2B0a, container, view, this));
            view.startAnimation(aAnYcst2);
            if (FragmentManager.sxIF4R1(2)) {
                lNd998wEszJ2B0a.toString();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class N1vNRFSd {
        public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

        public final void aXYSYCVY(AnimatorSet animatorSet, long j10) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.setCurrentPlayTime(j10);
        }

        public final void eszJ2B0a(AnimatorSet animatorSet) {
            Intrinsics.checkNotNullParameter(animatorSet, "animatorSet");
            animatorSet.reverse();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class RFQ3AA8 extends ZTkvew3.AAnYcst {
        public AnimatorSet ivfTYNl;
        public final AAnYcst zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AnimatorListenerAdapter {
            public final /* synthetic */ View aXYSYCVY;
            public final /* synthetic */ boolean eLbhX59K;
            public final /* synthetic */ ViewGroup eszJ2B0a;
            public final /* synthetic */ RFQ3AA8 ivfTYNl;
            public final /* synthetic */ ZTkvew3.LNd998w zDWsfFRp;

            public MY3jR(ViewGroup viewGroup, View view, boolean z10, ZTkvew3.LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
                this.eszJ2B0a = viewGroup;
                this.aXYSYCVY = view;
                this.eLbhX59K = z10;
                this.zDWsfFRp = lNd998w;
                this.ivfTYNl = rfq3aa8;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                Intrinsics.checkNotNullParameter(anim, "anim");
                this.eszJ2B0a.endViewTransition(this.aXYSYCVY);
                if (this.eLbhX59K) {
                    ZTkvew3.LNd998w.AAnYcst aAnYcstDUI84 = this.zDWsfFRp.dUI84();
                    View viewToAnimate = this.aXYSYCVY;
                    Intrinsics.checkNotNullExpressionValue(viewToAnimate, "viewToAnimate");
                    aAnYcstDUI84.applyState(viewToAnimate, this.eszJ2B0a);
                }
                this.ivfTYNl.oZ7qYn().eszJ2B0a().ivfTYNl(this.ivfTYNl);
                if (FragmentManager.sxIF4R1(2)) {
                    Objects.toString(this.zDWsfFRp);
                }
            }
        }

        public RFQ3AA8(AAnYcst animatorInfo) {
            Intrinsics.checkNotNullParameter(animatorInfo, "animatorInfo");
            this.zDWsfFRp = animatorInfo;
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public boolean aXYSYCVY() {
            return true;
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void eLbhX59K(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            AnimatorSet animatorSet = this.ivfTYNl;
            if (animatorSet == null) {
                this.zDWsfFRp.eszJ2B0a().ivfTYNl(this);
                return;
            }
            ZTkvew3.LNd998w lNd998wEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
            if (!lNd998wEszJ2B0a.uTIfLNK0()) {
                animatorSet.end();
            } else if (Build.VERSION.SDK_INT >= 26) {
                N1vNRFSd.eszJ2B0a.eszJ2B0a(animatorSet);
            }
            if (FragmentManager.sxIF4R1(2)) {
                lNd998wEszJ2B0a.toString();
                lNd998wEszJ2B0a.uTIfLNK0();
            }
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void ivfTYNl(androidx.activity.AAnYcst backEvent, ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            ZTkvew3.LNd998w lNd998wEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
            AnimatorSet animatorSet = this.ivfTYNl;
            if (animatorSet == null) {
                this.zDWsfFRp.eszJ2B0a().ivfTYNl(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !lNd998wEszJ2B0a.oZ7qYn().mTransitioning) {
                return;
            }
            if (FragmentManager.sxIF4R1(2)) {
                lNd998wEszJ2B0a.toString();
            }
            long jEszJ2B0a = C0600LNd998w.eszJ2B0a.eszJ2B0a(animatorSet);
            long jEszJ2B0a2 = (long) (backEvent.eszJ2B0a() * jEszJ2B0a);
            if (jEszJ2B0a2 == 0) {
                jEszJ2B0a2 = 1;
            }
            if (jEszJ2B0a2 == jEszJ2B0a) {
                jEszJ2B0a2 = jEszJ2B0a - 1;
            }
            if (FragmentManager.sxIF4R1(2)) {
                animatorSet.toString();
                lNd998wEszJ2B0a.toString();
            }
            N1vNRFSd.eszJ2B0a.aXYSYCVY(animatorSet, jEszJ2B0a2);
        }

        public final AAnYcst oZ7qYn() {
            return this.zDWsfFRp;
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void osx7Pl0E(ViewGroup container) {
            RFQ3AA8 rfq3aa8;
            Intrinsics.checkNotNullParameter(container, "container");
            if (this.zDWsfFRp.aXYSYCVY()) {
                return;
            }
            Context context = container.getContext();
            AAnYcst aAnYcst = this.zDWsfFRp;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            O5Z56VT6.MY3jR mY3jRELbhX59K = aAnYcst.eLbhX59K(context);
            this.ivfTYNl = mY3jRELbhX59K != null ? mY3jRELbhX59K.aXYSYCVY : null;
            ZTkvew3.LNd998w lNd998wEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
            Fragment fragmentOZ7qYn = lNd998wEszJ2B0a.oZ7qYn();
            boolean z10 = lNd998wEszJ2B0a.dUI84() == ZTkvew3.LNd998w.AAnYcst.GONE;
            View view = fragmentOZ7qYn.mView;
            container.startViewTransition(view);
            AnimatorSet animatorSet = this.ivfTYNl;
            if (animatorSet != null) {
                rfq3aa8 = this;
                animatorSet.addListener(new MY3jR(container, view, z10, lNd998wEszJ2B0a, rfq3aa8));
            } else {
                rfq3aa8 = this;
            }
            AnimatorSet animatorSet2 = rfq3aa8.ivfTYNl;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void zDWsfFRp(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            ZTkvew3.LNd998w lNd998wEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
            AnimatorSet animatorSet = this.ivfTYNl;
            if (animatorSet == null) {
                this.zDWsfFRp.eszJ2B0a().ivfTYNl(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.sxIF4R1(2)) {
                Objects.toString(lNd998wEszJ2B0a);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class W7Cnq5 extends ZTkvew3.AAnYcst {
        public final YcaGN dUI84;
        public final ZTkvew3.LNd998w ivfTYNl;
        public Object jAM6dcNA;
        public final boolean mTWLV;
        public final Object oZ7qYn;
        public final ZTkvew3.LNd998w osx7Pl0E;
        public final ArrayList q1ORKN;
        public final androidx.collection.MY3jR qLLw0g;
        public final p4g65ppv.N1vNRFSd rJCQt16;
        public final ArrayList rjljd6i;
        public boolean rtsRj;
        public final ArrayList uTIfLNK0;
        public final androidx.collection.MY3jR uYRSwDm;
        public final androidx.collection.MY3jR yxejkub;
        public final List zDWsfFRp;
        public final ArrayList zPJpxWz;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function0 {
            final /* synthetic */ ViewGroup $container;
            final /* synthetic */ Object $mergedTransition;
            final /* synthetic */ Ref.ObjectRef<Function0<Unit>> $seekCancelLambda;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends Lambda implements Function0 {
                final /* synthetic */ ViewGroup $container;
                final /* synthetic */ Object $mergedTransition;
                final /* synthetic */ W7Cnq5 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(W7Cnq5 w7Cnq5, Object obj, ViewGroup viewGroup) {
                    super(0);
                    this.this$0 = w7Cnq5;
                    this.$mergedTransition = obj;
                    this.$container = viewGroup;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$2(W7Cnq5 this$0, ViewGroup container) {
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(container, "$container");
                    Iterator it2 = this$0.sMxPLer().iterator();
                    while (it2.hasNext()) {
                        ZTkvew3.LNd998w lNd998wEszJ2B0a = ((GU39Hcg) it2.next()).eszJ2B0a();
                        View view = lNd998wEszJ2B0a.oZ7qYn().getView();
                        if (view != null) {
                            lNd998wEszJ2B0a.dUI84().applyState(view, container);
                        }
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$4(W7Cnq5 this$0) {
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    FragmentManager.sxIF4R1(2);
                    Iterator it2 = this$0.sMxPLer().iterator();
                    while (it2.hasNext()) {
                        ((GU39Hcg) it2.next()).eszJ2B0a().ivfTYNl(this$0);
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m294invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m294invoke() {
                    List listSMxPLer = this.this$0.sMxPLer();
                    if (!(listSMxPLer instanceof Collection) || !listSMxPLer.isEmpty()) {
                        Iterator it2 = listSMxPLer.iterator();
                        while (it2.hasNext()) {
                            if (!((GU39Hcg) it2.next()).eszJ2B0a().uTIfLNK0()) {
                                FragmentManager.sxIF4R1(2);
                                p4g65ppv.N1vNRFSd n1vNRFSd = new p4g65ppv.N1vNRFSd();
                                YcaGN ycaGNBsO5Vo = this.this$0.bsO5Vo();
                                Fragment fragmentOZ7qYn = ((GU39Hcg) this.this$0.sMxPLer().get(0)).eszJ2B0a().oZ7qYn();
                                Object obj = this.$mergedTransition;
                                final W7Cnq5 w7Cnq5 = this.this$0;
                                ycaGNBsO5Vo.sMxPLer(fragmentOZ7qYn, obj, n1vNRFSd, new Runnable() { // from class: androidx.fragment.app.Bv3FS
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LNd998w.W7Cnq5.AAnYcst.MY3jR.invoke$lambda$4(w7Cnq5);
                                    }
                                });
                                n1vNRFSd.eszJ2B0a();
                                return;
                            }
                        }
                    }
                    FragmentManager.sxIF4R1(2);
                    YcaGN ycaGNBsO5Vo2 = this.this$0.bsO5Vo();
                    Object objRtsRj = this.this$0.rtsRj();
                    Intrinsics.checkNotNull(objRtsRj);
                    final W7Cnq5 w7Cnq6 = this.this$0;
                    final ViewGroup viewGroup = this.$container;
                    ycaGNBsO5Vo2.zDWsfFRp(objRtsRj, new Runnable() { // from class: androidx.fragment.app.Lx1jI
                        @Override // java.lang.Runnable
                        public final void run() {
                            LNd998w.W7Cnq5.AAnYcst.MY3jR.invoke$lambda$2(w7Cnq6, viewGroup);
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(ViewGroup viewGroup, Object obj, Ref.ObjectRef<Function0<Unit>> objectRef) {
                super(0);
                this.$container = viewGroup;
                this.$mergedTransition = obj;
                this.$seekCancelLambda = objectRef;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m293invoke();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r2v2, types: [T, androidx.fragment.app.LNd998w$W7Cnq5$AAnYcst$MY3jR] */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m293invoke() {
                FragmentManager.sxIF4R1(2);
                W7Cnq5 w7Cnq5 = W7Cnq5.this;
                w7Cnq5.wtGiK9b(w7Cnq5.bsO5Vo().zPJpxWz(this.$container, this.$mergedTransition));
                if (W7Cnq5.this.rtsRj() == null) {
                    FragmentManager.sxIF4R1(2);
                    W7Cnq5.this.jdF33N(true);
                    return;
                }
                this.$seekCancelLambda.element = new MY3jR(W7Cnq5.this, this.$mergedTransition, this.$container);
                if (FragmentManager.sxIF4R1(2)) {
                    Objects.toString(W7Cnq5.this.oyaOvpOs());
                    Objects.toString(W7Cnq5.this.n84TFkA9());
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ ViewGroup $container;
            final /* synthetic */ Object $mergedTransition;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ViewGroup viewGroup, Object obj) {
                super(0);
                this.$container = viewGroup;
                this.$mergedTransition = obj;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m295invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m295invoke() {
                W7Cnq5.this.bsO5Vo().ivfTYNl(this.$container, this.$mergedTransition);
            }
        }

        public W7Cnq5(List transitionInfos, ZTkvew3.LNd998w lNd998w, ZTkvew3.LNd998w lNd998w2, YcaGN transitionImpl, Object obj, ArrayList sharedElementFirstOutViews, ArrayList sharedElementLastInViews, androidx.collection.MY3jR sharedElementNameMapping, ArrayList enteringNames, ArrayList exitingNames, androidx.collection.MY3jR firstOutViews, androidx.collection.MY3jR lastInViews, boolean z10) {
            Intrinsics.checkNotNullParameter(transitionInfos, "transitionInfos");
            Intrinsics.checkNotNullParameter(transitionImpl, "transitionImpl");
            Intrinsics.checkNotNullParameter(sharedElementFirstOutViews, "sharedElementFirstOutViews");
            Intrinsics.checkNotNullParameter(sharedElementLastInViews, "sharedElementLastInViews");
            Intrinsics.checkNotNullParameter(sharedElementNameMapping, "sharedElementNameMapping");
            Intrinsics.checkNotNullParameter(enteringNames, "enteringNames");
            Intrinsics.checkNotNullParameter(exitingNames, "exitingNames");
            Intrinsics.checkNotNullParameter(firstOutViews, "firstOutViews");
            Intrinsics.checkNotNullParameter(lastInViews, "lastInViews");
            this.zDWsfFRp = transitionInfos;
            this.ivfTYNl = lNd998w;
            this.osx7Pl0E = lNd998w2;
            this.dUI84 = transitionImpl;
            this.oZ7qYn = obj;
            this.rjljd6i = sharedElementFirstOutViews;
            this.zPJpxWz = sharedElementLastInViews;
            this.qLLw0g = sharedElementNameMapping;
            this.q1ORKN = enteringNames;
            this.uTIfLNK0 = exitingNames;
            this.uYRSwDm = firstOutViews;
            this.yxejkub = lastInViews;
            this.mTWLV = z10;
            this.rJCQt16 = new p4g65ppv.N1vNRFSd();
        }

        public static final void eImdmIyv(ZTkvew3.LNd998w operation, W7Cnq5 this$0) {
            Intrinsics.checkNotNullParameter(operation, "$operation");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (FragmentManager.sxIF4R1(2)) {
                Objects.toString(operation);
            }
            operation.ivfTYNl(this$0);
        }

        public static final void eTQUrp(ZTkvew3.LNd998w operation, W7Cnq5 this$0) {
            Intrinsics.checkNotNullParameter(operation, "$operation");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (FragmentManager.sxIF4R1(2)) {
                Objects.toString(operation);
            }
            operation.ivfTYNl(this$0);
        }

        public static final void jAM6dcNA(ArrayList transitioningViews) {
            Intrinsics.checkNotNullParameter(transitioningViews, "$transitioningViews");
            O0DWnU.ivfTYNl(transitioningViews, 4);
        }

        public static final void mK94T(Ref.ObjectRef seekCancelLambda) {
            Intrinsics.checkNotNullParameter(seekCancelLambda, "$seekCancelLambda");
            Function0 function0 = (Function0) seekCancelLambda.element;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public static final void mTWLV(ZTkvew3.LNd998w lNd998w, ZTkvew3.LNd998w lNd998w2, W7Cnq5 this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            O0DWnU.eszJ2B0a(lNd998w.oZ7qYn(), lNd998w2.oZ7qYn(), this$0.mTWLV, this$0.yxejkub, false);
        }

        public static final void rJCQt16(YcaGN impl, View view, Rect lastInEpicenterRect) {
            Intrinsics.checkNotNullParameter(impl, "$impl");
            Intrinsics.checkNotNullParameter(lastInEpicenterRect, "$lastInEpicenterRect");
            impl.qLLw0g(view, lastInEpicenterRect);
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public boolean aXYSYCVY() {
            if (!this.dUI84.uTIfLNK0()) {
                return false;
            }
            List<GU39Hcg> list = this.zDWsfFRp;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (GU39Hcg gU39Hcg : list) {
                    if (Build.VERSION.SDK_INT < 34 || gU39Hcg.osx7Pl0E() == null || !this.dUI84.uYRSwDm(gU39Hcg.osx7Pl0E())) {
                        return false;
                    }
                }
            }
            Object obj = this.oZ7qYn;
            return obj == null || this.dUI84.uYRSwDm(obj);
        }

        public final YcaGN bsO5Vo() {
            return this.dUI84;
        }

        public final boolean c1pvtY() {
            List list = this.zDWsfFRp;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!((GU39Hcg) it2.next()).eszJ2B0a().oZ7qYn().mTransitioning) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void eLbhX59K(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.rJCQt16.eszJ2B0a();
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void ivfTYNl(androidx.activity.AAnYcst backEvent, ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
            Object obj = this.jAM6dcNA;
            if (obj != null) {
                this.dUI84.oyaOvpOs(obj, backEvent.eszJ2B0a());
            }
        }

        public final void jdF33N(boolean z10) {
            this.rtsRj = z10;
        }

        public final ZTkvew3.LNd998w n84TFkA9() {
            return this.osx7Pl0E;
        }

        public final void nyeBEo(ArrayList arrayList, ViewGroup viewGroup, Function0 function0) {
            O0DWnU.ivfTYNl(arrayList, 4);
            ArrayList arrayListRJCQt16 = this.dUI84.rJCQt16(this.zPJpxWz);
            if (FragmentManager.sxIF4R1(2)) {
                for (Object sharedElementFirstOutViews : this.rjljd6i) {
                    Intrinsics.checkNotNullExpressionValue(sharedElementFirstOutViews, "sharedElementFirstOutViews");
                    View view = (View) sharedElementFirstOutViews;
                    Objects.toString(view);
                    B7egvu.ceTXybVl(view);
                }
                for (Object sharedElementLastInViews : this.zPJpxWz) {
                    Intrinsics.checkNotNullExpressionValue(sharedElementLastInViews, "sharedElementLastInViews");
                    View view2 = (View) sharedElementLastInViews;
                    Objects.toString(view2);
                    B7egvu.ceTXybVl(view2);
                }
            }
            function0.invoke();
            this.dUI84.eImdmIyv(viewGroup, this.rjljd6i, this.zPJpxWz, arrayListRJCQt16, this.qLLw0g);
            O0DWnU.ivfTYNl(arrayList, 0);
            this.dUI84.eTQUrp(this.oZ7qYn, this.rjljd6i, this.zPJpxWz);
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void osx7Pl0E(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut()) {
                Iterator it2 = this.zDWsfFRp.iterator();
                while (it2.hasNext()) {
                    ZTkvew3.LNd998w lNd998wEszJ2B0a = ((GU39Hcg) it2.next()).eszJ2B0a();
                    if (FragmentManager.sxIF4R1(2)) {
                        container.toString();
                        Objects.toString(lNd998wEszJ2B0a);
                    }
                }
                return;
            }
            if (c1pvtY() && this.oZ7qYn != null && !aXYSYCVY()) {
                Objects.toString(this.oZ7qYn);
                Objects.toString(this.ivfTYNl);
                Objects.toString(this.osx7Pl0E);
            }
            if (aXYSYCVY() && c1pvtY()) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                Pair pairYxejkub = yxejkub(container, this.osx7Pl0E, this.ivfTYNl);
                ArrayList arrayList = (ArrayList) pairYxejkub.component1();
                Object objComponent2 = pairYxejkub.component2();
                List list = this.zDWsfFRp;
                ArrayList<ZTkvew3.LNd998w> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((GU39Hcg) it3.next()).eszJ2B0a());
                }
                for (final ZTkvew3.LNd998w lNd998w : arrayList2) {
                    this.dUI84.c1pvtY(lNd998w.oZ7qYn(), objComponent2, this.rJCQt16, new Runnable() { // from class: androidx.fragment.app.N1vNRFSd
                        @Override // java.lang.Runnable
                        public final void run() {
                            LNd998w.W7Cnq5.mK94T(objectRef);
                        }
                    }, new Runnable() { // from class: androidx.fragment.app.XbU7b
                        @Override // java.lang.Runnable
                        public final void run() {
                            LNd998w.W7Cnq5.eTQUrp(lNd998w, this);
                        }
                    });
                }
                nyeBEo(arrayList, container, new AAnYcst(container, objComponent2, objectRef));
            }
        }

        public final ZTkvew3.LNd998w oyaOvpOs() {
            return this.ivfTYNl;
        }

        public final Object rtsRj() {
            return this.jAM6dcNA;
        }

        public final List sMxPLer() {
            return this.zDWsfFRp;
        }

        public final void uYRSwDm(ArrayList arrayList, View view) {
            if (!(view instanceof ViewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            if (IJQvNt.eLbhX59K(viewGroup)) {
                if (arrayList.contains(view)) {
                    return;
                }
                arrayList.add(view);
                return;
            }
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    uYRSwDm(arrayList, child);
                }
            }
        }

        public final void wtGiK9b(Object obj) {
            this.jAM6dcNA = obj;
        }

        public final Pair yxejkub(ViewGroup viewGroup, final ZTkvew3.LNd998w lNd998w, final ZTkvew3.LNd998w lNd998w2) {
            lNd998w = lNd998w;
            View view = new View(viewGroup.getContext());
            final Rect rect = new Rect();
            Iterator it2 = this.zDWsfFRp.iterator();
            boolean z10 = false;
            View view2 = null;
            while (it2.hasNext()) {
                if (((GU39Hcg) it2.next()).dUI84() && lNd998w2 != null && lNd998w != null && !this.qLLw0g.isEmpty() && this.oZ7qYn != null) {
                    O0DWnU.eszJ2B0a(lNd998w.oZ7qYn(), lNd998w2.oZ7qYn(), this.mTWLV, this.uYRSwDm, true);
                    androidx.core.view.QChIE25g.eszJ2B0a(viewGroup, new Runnable() { // from class: androidx.fragment.app.GU39Hcg
                        @Override // java.lang.Runnable
                        public final void run() {
                            LNd998w.W7Cnq5.mTWLV(lNd998w, lNd998w2, this);
                        }
                    });
                    this.rjljd6i.addAll(this.uYRSwDm.values());
                    if (!this.uTIfLNK0.isEmpty()) {
                        Object obj = this.uTIfLNK0.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj, "exitingNames[0]");
                        view2 = (View) this.uYRSwDm.get((String) obj);
                        this.dUI84.bsO5Vo(this.oZ7qYn, view2);
                    }
                    this.zPJpxWz.addAll(this.yxejkub.values());
                    if (!this.q1ORKN.isEmpty()) {
                        Object obj2 = this.q1ORKN.get(0);
                        Intrinsics.checkNotNullExpressionValue(obj2, "enteringNames[0]");
                        final View view3 = (View) this.yxejkub.get((String) obj2);
                        if (view3 != null) {
                            final YcaGN ycaGN = this.dUI84;
                            androidx.core.view.QChIE25g.eszJ2B0a(viewGroup, new Runnable() { // from class: androidx.fragment.app.HicDZW
                                @Override // java.lang.Runnable
                                public final void run() {
                                    LNd998w.W7Cnq5.rJCQt16(ycaGN, view3, rect);
                                }
                            });
                            z10 = true;
                        }
                    }
                    this.dUI84.mK94T(this.oZ7qYn, view, this.rjljd6i);
                    YcaGN ycaGN2 = this.dUI84;
                    Object obj3 = this.oZ7qYn;
                    ycaGN2.rtsRj(obj3, null, null, null, null, obj3, this.zPJpxWz);
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it3 = this.zDWsfFRp.iterator();
            Object objMTWLV = null;
            Object objMTWLV2 = null;
            while (it3.hasNext()) {
                GU39Hcg gU39Hcg = (GU39Hcg) it3.next();
                ZTkvew3.LNd998w lNd998wEszJ2B0a = gU39Hcg.eszJ2B0a();
                Object objOZ7qYn = this.dUI84.oZ7qYn(gU39Hcg.osx7Pl0E());
                if (objOZ7qYn != null) {
                    final ArrayList arrayList2 = new ArrayList();
                    boolean z11 = z10;
                    View view4 = lNd998wEszJ2B0a.oZ7qYn().mView;
                    Iterator it4 = it3;
                    Intrinsics.checkNotNullExpressionValue(view4, "operation.fragment.mView");
                    uYRSwDm(arrayList2, view4);
                    if (this.oZ7qYn != null && (lNd998wEszJ2B0a == lNd998w2 || lNd998wEszJ2B0a == lNd998w)) {
                        if (lNd998wEszJ2B0a == lNd998w2) {
                            arrayList2.removeAll(CollectionsKt.toSet(this.rjljd6i));
                        } else {
                            arrayList2.removeAll(CollectionsKt.toSet(this.zPJpxWz));
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        this.dUI84.eszJ2B0a(objOZ7qYn, view);
                    } else {
                        this.dUI84.aXYSYCVY(objOZ7qYn, arrayList2);
                        this.dUI84.rtsRj(objOZ7qYn, objOZ7qYn, arrayList2, null, null, null, null);
                        if (lNd998wEszJ2B0a.dUI84() == ZTkvew3.LNd998w.AAnYcst.GONE) {
                            lNd998wEszJ2B0a.rJCQt16(false);
                            ArrayList arrayList3 = new ArrayList(arrayList2);
                            arrayList3.remove(lNd998wEszJ2B0a.oZ7qYn().mView);
                            this.dUI84.jAM6dcNA(objOZ7qYn, lNd998wEszJ2B0a.oZ7qYn().mView, arrayList3);
                            androidx.core.view.QChIE25g.eszJ2B0a(viewGroup, new Runnable() { // from class: androidx.fragment.app.JQAVH
                                @Override // java.lang.Runnable
                                public final void run() {
                                    LNd998w.W7Cnq5.jAM6dcNA(arrayList2);
                                }
                            });
                        }
                    }
                    if (lNd998wEszJ2B0a.dUI84() == ZTkvew3.LNd998w.AAnYcst.VISIBLE) {
                        arrayList.addAll(arrayList2);
                        if (z11) {
                            this.dUI84.n84TFkA9(objOZ7qYn, rect);
                        }
                        if (FragmentManager.sxIF4R1(2)) {
                            objOZ7qYn.toString();
                            for (Object transitioningViews : arrayList2) {
                                Intrinsics.checkNotNullExpressionValue(transitioningViews, "transitioningViews");
                                Objects.toString((View) transitioningViews);
                            }
                        }
                    } else {
                        this.dUI84.bsO5Vo(objOZ7qYn, view2);
                        if (FragmentManager.sxIF4R1(2)) {
                            objOZ7qYn.toString();
                            for (Object transitioningViews2 : arrayList2) {
                                Intrinsics.checkNotNullExpressionValue(transitioningViews2, "transitioningViews");
                                Objects.toString((View) transitioningViews2);
                            }
                        }
                    }
                    if (gU39Hcg.oZ7qYn()) {
                        objMTWLV = this.dUI84.mTWLV(objMTWLV, objOZ7qYn, null);
                    } else {
                        objMTWLV2 = this.dUI84.mTWLV(objMTWLV2, objOZ7qYn, null);
                    }
                    z10 = z11;
                    it3 = it4;
                }
            }
            Object objYxejkub = this.dUI84.yxejkub(objMTWLV, objMTWLV2, this.oZ7qYn);
            if (FragmentManager.sxIF4R1(2)) {
                Objects.toString(objYxejkub);
                viewGroup.toString();
            }
            return new Pair(arrayList, objYxejkub);
        }

        @Override // androidx.fragment.app.ZTkvew3.AAnYcst
        public void zDWsfFRp(ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!container.isLaidOut() || this.rtsRj) {
                for (GU39Hcg gU39Hcg : this.zDWsfFRp) {
                    ZTkvew3.LNd998w lNd998wEszJ2B0a = gU39Hcg.eszJ2B0a();
                    if (FragmentManager.sxIF4R1(2)) {
                        if (this.rtsRj) {
                            Objects.toString(lNd998wEszJ2B0a);
                        } else {
                            container.toString();
                            Objects.toString(lNd998wEszJ2B0a);
                        }
                    }
                    gU39Hcg.eszJ2B0a().ivfTYNl(this);
                }
                this.rtsRj = false;
                return;
            }
            Object obj = this.jAM6dcNA;
            if (obj != null) {
                YcaGN ycaGN = this.dUI84;
                Intrinsics.checkNotNull(obj);
                ycaGN.eLbhX59K(obj);
                if (FragmentManager.sxIF4R1(2)) {
                    Objects.toString(this.ivfTYNl);
                    Objects.toString(this.osx7Pl0E);
                    return;
                }
                return;
            }
            Pair pairYxejkub = yxejkub(container, this.osx7Pl0E, this.ivfTYNl);
            ArrayList arrayList = (ArrayList) pairYxejkub.component1();
            Object objComponent2 = pairYxejkub.component2();
            List list = this.zDWsfFRp;
            ArrayList<ZTkvew3.LNd998w> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((GU39Hcg) it2.next()).eszJ2B0a());
            }
            for (final ZTkvew3.LNd998w lNd998w : arrayList2) {
                this.dUI84.sMxPLer(lNd998w.oZ7qYn(), objComponent2, this.rJCQt16, new Runnable() { // from class: androidx.fragment.app.W7Cnq5
                    @Override // java.lang.Runnable
                    public final void run() {
                        LNd998w.W7Cnq5.eImdmIyv(lNd998w, this);
                    }
                });
            }
            nyeBEo(arrayList, container, new MY3jR(container, objComponent2));
            if (FragmentManager.sxIF4R1(2)) {
                Objects.toString(this.ivfTYNl);
                Objects.toString(this.osx7Pl0E);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b {
        public final ZTkvew3.LNd998w eszJ2B0a;

        public XbU7b(ZTkvew3.LNd998w operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.eszJ2B0a = operation;
        }

        public final boolean aXYSYCVY() {
            View view = this.eszJ2B0a.oZ7qYn().mView;
            ZTkvew3.LNd998w.AAnYcst aAnYcstEszJ2B0a = view != null ? ZTkvew3.LNd998w.AAnYcst.Companion.eszJ2B0a(view) : null;
            ZTkvew3.LNd998w.AAnYcst aAnYcstDUI84 = this.eszJ2B0a.dUI84();
            if (aAnYcstEszJ2B0a == aAnYcstDUI84) {
                return true;
            }
            ZTkvew3.LNd998w.AAnYcst aAnYcst = ZTkvew3.LNd998w.AAnYcst.VISIBLE;
            return (aAnYcstEszJ2B0a == aAnYcst || aAnYcstDUI84 == aAnYcst) ? false : true;
        }

        public final ZTkvew3.LNd998w eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(ViewGroup container) {
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public static final void z3luKc(LNd998w this$0, ZTkvew3.LNd998w operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.eLbhX59K(operation);
    }

    public final void ceTXybVl(Map map, View view) {
        String strCeTXybVl = B7egvu.ceTXybVl(view);
        if (strCeTXybVl != null) {
            map.put(strCeTXybVl, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View child = viewGroup.getChildAt(i10);
                if (child.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(child, "child");
                    ceTXybVl(map, child);
                }
            }
        }
    }

    public final void d3penA(androidx.collection.MY3jR mY3jR, Collection collection) {
        Set entries = mY3jR.entrySet();
        Intrinsics.checkNotNullExpressionValue(entries, "entries");
        CollectionsKt.retainAll(entries, new HicDZW(collection));
    }

    public final void egsKh(List list, boolean z10, ZTkvew3.LNd998w lNd998w, ZTkvew3.LNd998w lNd998w2) {
        Object objNyeBEo;
        ArrayList arrayList;
        Iterator it2;
        ArrayList<String> sharedElementTargetNames;
        String strAXYSYCVY;
        int i10;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((GU39Hcg) obj).aXYSYCVY()) {
                arrayList2.add(obj);
            }
        }
        ArrayList<GU39Hcg> arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (((GU39Hcg) obj2).eLbhX59K() != null) {
                arrayList3.add(obj2);
            }
        }
        YcaGN ycaGN = null;
        for (GU39Hcg gU39Hcg : arrayList3) {
            YcaGN ycaGNELbhX59K = gU39Hcg.eLbhX59K();
            if (ycaGN != null && ycaGNELbhX59K != ycaGN) {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + gU39Hcg.eszJ2B0a().oZ7qYn() + " returned Transition " + gU39Hcg.osx7Pl0E() + " which uses a different Transition type than other Fragments.").toString());
            }
            ycaGN = ycaGNELbhX59K;
        }
        if (ycaGN == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        ArrayList<String> arrayList6 = new ArrayList<>();
        ArrayList<String> arrayList7 = new ArrayList<>();
        androidx.collection.MY3jR mY3jR2 = new androidx.collection.MY3jR();
        androidx.collection.MY3jR mY3jR3 = new androidx.collection.MY3jR();
        Iterator it3 = arrayList3.iterator();
        ArrayList<String> arrayList8 = arrayList6;
        ArrayList<String> sharedElementSourceNames = arrayList7;
        loop3: while (true) {
            objNyeBEo = null;
            while (true) {
                if (!it3.hasNext()) {
                    break loop3;
                }
                GU39Hcg gU39Hcg2 = (GU39Hcg) it3.next();
                if (!gU39Hcg2.dUI84() || lNd998w == null || lNd998w2 == null) {
                    arrayList = arrayList3;
                    it2 = it3;
                } else {
                    objNyeBEo = ycaGN.nyeBEo(ycaGN.oZ7qYn(gU39Hcg2.ivfTYNl()));
                    sharedElementSourceNames = lNd998w2.oZ7qYn().getSharedElementSourceNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementSourceNames2 = lNd998w.oZ7qYn().getSharedElementSourceNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames2 = lNd998w.oZ7qYn().getSharedElementTargetNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames2, "firstOut.fragment.sharedElementTargetNames");
                    int size = sharedElementTargetNames2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        ArrayList arrayList9 = arrayList3;
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames2.get(i11));
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i11));
                        }
                        i11++;
                        arrayList3 = arrayList9;
                    }
                    arrayList = arrayList3;
                    sharedElementTargetNames = lNd998w2.oZ7qYn().getSharedElementTargetNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames, "lastIn.fragment.sharedElementTargetNames");
                    Pair pair = !z10 ? TuplesKt.to(lNd998w.oZ7qYn().getExitTransitionCallback(), lNd998w2.oZ7qYn().getEnterTransitionCallback()) : TuplesKt.to(lNd998w.oZ7qYn().getEnterTransitionCallback(), lNd998w2.oZ7qYn().getExitTransitionCallback());
                    ypmo8tp.ItX6BnZf itX6BnZf = (ypmo8tp.ItX6BnZf) pair.component1();
                    ypmo8tp.ItX6BnZf itX6BnZf2 = (ypmo8tp.ItX6BnZf) pair.component2();
                    int size2 = sharedElementSourceNames.size();
                    int i12 = 0;
                    while (true) {
                        it2 = it3;
                        if (i12 >= size2) {
                            break;
                        }
                        int i13 = size2;
                        String str = sharedElementSourceNames.get(i12);
                        Intrinsics.checkNotNullExpressionValue(str, "exitingNames[i]");
                        String str2 = sharedElementTargetNames.get(i12);
                        Intrinsics.checkNotNullExpressionValue(str2, "enteringNames[i]");
                        mY3jR.put(str, str2);
                        i12++;
                        it3 = it2;
                        size2 = i13;
                    }
                    if (FragmentManager.sxIF4R1(2)) {
                        for (String str3 : sharedElementTargetNames) {
                        }
                        for (String str4 : sharedElementSourceNames) {
                        }
                    }
                    View view = lNd998w.oZ7qYn().mView;
                    Intrinsics.checkNotNullExpressionValue(view, "firstOut.fragment.mView");
                    ceTXybVl(mY3jR2, view);
                    mY3jR2.rtsRj(sharedElementSourceNames);
                    if (itX6BnZf != null) {
                        if (FragmentManager.sxIF4R1(2)) {
                            lNd998w.toString();
                        }
                        itX6BnZf.zDWsfFRp(sharedElementSourceNames, mY3jR2);
                        int size3 = sharedElementSourceNames.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i14 = size3 - 1;
                                Object obj3 = sharedElementSourceNames.get(size3);
                                Intrinsics.checkNotNullExpressionValue(obj3, "exitingNames[i]");
                                Object obj4 = (String) obj3;
                                View view2 = (View) mY3jR2.get(obj4);
                                if (view2 == null) {
                                    mY3jR.remove(obj4);
                                    i10 = i14;
                                } else {
                                    i10 = i14;
                                    if (!Intrinsics.areEqual(obj4, B7egvu.ceTXybVl(view2))) {
                                        mY3jR.put(B7egvu.ceTXybVl(view2), (String) mY3jR.remove(obj4));
                                    }
                                }
                                if (i10 < 0) {
                                    break;
                                } else {
                                    size3 = i10;
                                }
                            }
                        }
                    } else {
                        mY3jR.rtsRj(mY3jR2.keySet());
                    }
                    View view3 = lNd998w2.oZ7qYn().mView;
                    Intrinsics.checkNotNullExpressionValue(view3, "lastIn.fragment.mView");
                    ceTXybVl(mY3jR3, view3);
                    mY3jR3.rtsRj(sharedElementTargetNames);
                    mY3jR3.rtsRj(mY3jR.values());
                    if (itX6BnZf2 != null) {
                        if (FragmentManager.sxIF4R1(2)) {
                            lNd998w2.toString();
                        }
                        itX6BnZf2.zDWsfFRp(sharedElementTargetNames, mY3jR3);
                        int size4 = sharedElementTargetNames.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i15 = size4 - 1;
                                String str5 = sharedElementTargetNames.get(size4);
                                Intrinsics.checkNotNullExpressionValue(str5, "enteringNames[i]");
                                String str6 = str5;
                                View view4 = (View) mY3jR3.get(str6);
                                if (view4 == null) {
                                    String strAXYSYCVY2 = O0DWnU.aXYSYCVY(mY3jR, str6);
                                    if (strAXYSYCVY2 != null) {
                                        mY3jR.remove(strAXYSYCVY2);
                                    }
                                } else if (!Intrinsics.areEqual(str6, B7egvu.ceTXybVl(view4)) && (strAXYSYCVY = O0DWnU.aXYSYCVY(mY3jR, str6)) != null) {
                                    mY3jR.put(strAXYSYCVY, B7egvu.ceTXybVl(view4));
                                }
                                if (i15 < 0) {
                                    break;
                                } else {
                                    size4 = i15;
                                }
                            }
                        }
                    } else {
                        O0DWnU.zDWsfFRp(mY3jR, mY3jR3);
                    }
                    Collection collectionKeySet = mY3jR.keySet();
                    Intrinsics.checkNotNullExpressionValue(collectionKeySet, "sharedElementNameMapping.keys");
                    d3penA(mY3jR2, collectionKeySet);
                    Collection collectionValues = mY3jR.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "sharedElementNameMapping.values");
                    d3penA(mY3jR3, collectionValues);
                    if (mY3jR.isEmpty()) {
                        break;
                    } else {
                        arrayList8 = sharedElementTargetNames;
                    }
                }
                arrayList3 = arrayList;
                it3 = it2;
            }
            Objects.toString(objNyeBEo);
            lNd998w.toString();
            lNd998w2.toString();
            arrayList4.clear();
            arrayList5.clear();
            arrayList8 = sharedElementTargetNames;
            arrayList3 = arrayList;
            it3 = it2;
        }
        ArrayList arrayList10 = arrayList3;
        if (objNyeBEo == null) {
            if (arrayList10.isEmpty()) {
                return;
            }
            Iterator it4 = arrayList10.iterator();
            while (it4.hasNext()) {
                if (((GU39Hcg) it4.next()).osx7Pl0E() == null) {
                }
            }
            return;
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5(arrayList10, lNd998w, lNd998w2, ycaGN, objNyeBEo, arrayList4, arrayList5, mY3jR, arrayList8, sharedElementSourceNames, mY3jR2, mY3jR3, z10);
        Iterator it5 = arrayList10.iterator();
        while (it5.hasNext()) {
            ((GU39Hcg) it5.next()).eszJ2B0a().aXYSYCVY(w7Cnq5);
        }
    }

    public final void f4bPf(List list) {
        Fragment fragmentOZ7qYn = ((ZTkvew3.LNd998w) CollectionsKt.last(list)).oZ7qYn();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ZTkvew3.LNd998w lNd998w = (ZTkvew3.LNd998w) it2.next();
            lNd998w.oZ7qYn().mAnimationInfo.eLbhX59K = fragmentOZ7qYn.mAnimationInfo.eLbhX59K;
            lNd998w.oZ7qYn().mAnimationInfo.zDWsfFRp = fragmentOZ7qYn.mAnimationInfo.zDWsfFRp;
            lNd998w.oZ7qYn().mAnimationInfo.ivfTYNl = fragmentOZ7qYn.mAnimationInfo.ivfTYNl;
            lNd998w.oZ7qYn().mAnimationInfo.osx7Pl0E = fragmentOZ7qYn.mAnimationInfo.osx7Pl0E;
        }
    }

    public final void fk0tr(List list) {
        ArrayList<AAnYcst> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList2, ((AAnYcst) it2.next()).eszJ2B0a().osx7Pl0E());
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        Iterator it3 = list.iterator();
        boolean z10 = false;
        while (it3.hasNext()) {
            AAnYcst aAnYcst = (AAnYcst) it3.next();
            Context context = oyaOvpOs().getContext();
            ZTkvew3.LNd998w lNd998wEszJ2B0a = aAnYcst.eszJ2B0a();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            O5Z56VT6.MY3jR mY3jRELbhX59K = aAnYcst.eLbhX59K(context);
            if (mY3jRELbhX59K != null) {
                if (mY3jRELbhX59K.aXYSYCVY == null) {
                    arrayList.add(aAnYcst);
                } else {
                    Fragment fragmentOZ7qYn = lNd998wEszJ2B0a.oZ7qYn();
                    if (lNd998wEszJ2B0a.osx7Pl0E().isEmpty()) {
                        if (lNd998wEszJ2B0a.dUI84() == ZTkvew3.LNd998w.AAnYcst.GONE) {
                            lNd998wEszJ2B0a.rJCQt16(false);
                        }
                        lNd998wEszJ2B0a.aXYSYCVY(new RFQ3AA8(aAnYcst));
                        z10 = true;
                    } else if (FragmentManager.sxIF4R1(2)) {
                        Objects.toString(fragmentOZ7qYn);
                    }
                }
            }
        }
        for (AAnYcst aAnYcst2 : arrayList) {
            ZTkvew3.LNd998w lNd998wEszJ2B0a2 = aAnYcst2.eszJ2B0a();
            Fragment fragmentOZ7qYn2 = lNd998wEszJ2B0a2.oZ7qYn();
            if (zIsEmpty) {
                if (!z10) {
                    lNd998wEszJ2B0a2.aXYSYCVY(new MY3jR(aAnYcst2));
                } else if (FragmentManager.sxIF4R1(2)) {
                    Objects.toString(fragmentOZ7qYn2);
                }
            } else if (FragmentManager.sxIF4R1(2)) {
                Objects.toString(fragmentOZ7qYn2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a7  */
    @Override // androidx.fragment.app.ZTkvew3
    public void zDWsfFRp(List operations, boolean z10) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(operations, "operations");
        FragmentManager.sxIF4R1(2);
        Iterator it2 = operations.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            ZTkvew3.LNd998w lNd998w = (ZTkvew3.LNd998w) next;
            ZTkvew3.LNd998w.AAnYcst.MY3jR mY3jR = ZTkvew3.LNd998w.AAnYcst.Companion;
            View view = lNd998w.oZ7qYn().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            ZTkvew3.LNd998w.AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(view);
            ZTkvew3.LNd998w.AAnYcst aAnYcst = ZTkvew3.LNd998w.AAnYcst.VISIBLE;
            if (aAnYcstEszJ2B0a == aAnYcst && lNd998w.dUI84() != aAnYcst) {
                break;
            }
        }
        ZTkvew3.LNd998w lNd998w2 = (ZTkvew3.LNd998w) next;
        ListIterator listIterator = operations.listIterator(operations.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            ZTkvew3.LNd998w lNd998w3 = (ZTkvew3.LNd998w) objPrevious;
            ZTkvew3.LNd998w.AAnYcst.MY3jR mY3jR2 = ZTkvew3.LNd998w.AAnYcst.Companion;
            View view2 = lNd998w3.oZ7qYn().mView;
            Intrinsics.checkNotNullExpressionValue(view2, "operation.fragment.mView");
            ZTkvew3.LNd998w.AAnYcst aAnYcstEszJ2B0a2 = mY3jR2.eszJ2B0a(view2);
            ZTkvew3.LNd998w.AAnYcst aAnYcst2 = ZTkvew3.LNd998w.AAnYcst.VISIBLE;
            if (aAnYcstEszJ2B0a2 != aAnYcst2 && lNd998w3.dUI84() == aAnYcst2) {
                obj = objPrevious;
                break;
            }
        }
        ZTkvew3.LNd998w lNd998w4 = (ZTkvew3.LNd998w) obj;
        if (FragmentManager.sxIF4R1(2)) {
            Objects.toString(lNd998w2);
            Objects.toString(lNd998w4);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        f4bPf(operations);
        Iterator it3 = operations.iterator();
        while (it3.hasNext()) {
            final ZTkvew3.LNd998w lNd998w5 = (ZTkvew3.LNd998w) it3.next();
            arrayList.add(new AAnYcst(lNd998w5, z10));
            boolean z11 = false;
            if (z10) {
                if (lNd998w5 == lNd998w2) {
                    z11 = true;
                }
            } else if (lNd998w5 == lNd998w4) {
                z11 = true;
            }
            arrayList2.add(new GU39Hcg(lNd998w5, z10, z11));
            lNd998w5.eszJ2B0a(new Runnable() { // from class: androidx.fragment.app.AAnYcst
                @Override // java.lang.Runnable
                public final void run() {
                    LNd998w.z3luKc(this.njNibPNp, lNd998w5);
                }
            });
        }
        egsKh(arrayList2, z10, lNd998w2, lNd998w4);
        fk0tr(arrayList);
    }
}
