package net.one97.paytm.vipcashback.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.vipcashback.helper.CuakH3s9;
import net.one97.paytm.vipcashback.utils.CommonMethods;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RNKsLmd extends SFBaseViewHolder {
    public String bBHqyf;
    public String cOkM2;
    public String ca3iT;
    public final LinkedList dNE3s;
    public SFMiYa fdmP9GD;
    public final String gmzPK;
    public boolean i2VlO;
    public Runnable lw3QOa;
    public final String njNibPNp;
    public boolean pz7TsV;
    public String sRtu3PUY;
    public final String vo5p9AUA;
    public boolean vskcqLTQ;
    public U080F xINpNt2d;
    public String xnFvJEz;
    public String ytgMq;
    public final String zYD7SXW6;
    public U080F zigsCJW;
    public static final AAnYcst qLTwSRg = new AAnYcst(null);
    public static final int kEFka3 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RNKsLmd eszJ2B0a(ViewGroup parent, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            CuakH3s9.eLbhX59K.rJCQt16();
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(Mp.GU39Hcg.item_sc_trans_animation, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new RNKsLmd(viewInflate, iGAHandlerListener, customAction);
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends AnimatorListenerAdapter {
        public final /* synthetic */ Function0 eszJ2B0a;

        public GU39Hcg(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends AnimatorListenerAdapter {
        public final /* synthetic */ MaterialCardView aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final /* synthetic */ SFMiYa ivfTYNl;
        public final /* synthetic */ int zDWsfFRp;

        public HicDZW(MaterialCardView materialCardView, View view, int i10, SFMiYa sFMiYa) {
            this.aXYSYCVY = materialCardView;
            this.eLbhX59K = view;
            this.zDWsfFRp = i10;
            this.ivfTYNl = sFMiYa;
        }

        public static final Unit eLbhX59K(final RNKsLmd rNKsLmd, SFMiYa sFMiYa, MaterialCardView materialCardView) {
            rNKsLmd.fdmP9GD = sFMiYa;
            ImageView imageViewRCZ0V = rNKsLmd.rCZ0V(sFMiYa);
            Intrinsics.checkNotNull(materialCardView);
            rNKsLmd.akPTh9t(imageViewRCZ0V, materialCardView, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.CWlPQz9u
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RNKsLmd.HicDZW.zDWsfFRp(rNKsLmd);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit zDWsfFRp(RNKsLmd rNKsLmd) {
            rNKsLmd.cSo0B();
            return Unit.INSTANCE;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            RNKsLmd rNKsLmd = RNKsLmd.this;
            MaterialCardView materialCardView = this.aXYSYCVY;
            Intrinsics.checkNotNull(materialCardView);
            View view = this.eLbhX59K;
            Intrinsics.checkNotNull(view);
            int i10 = this.zDWsfFRp;
            final RNKsLmd rNKsLmd2 = RNKsLmd.this;
            final SFMiYa sFMiYa = this.ivfTYNl;
            final MaterialCardView materialCardView2 = this.aXYSYCVY;
            rNKsLmd.qCP0O(materialCardView, view, i10, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.YcaGN
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RNKsLmd.HicDZW.eLbhX59K(rNKsLmd2, sFMiYa, materialCardView2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends androidx.recyclerview.widget.U080F {
        public JQAVH(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.U080F
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AnimatorListenerAdapter {
        public final /* synthetic */ float aXYSYCVY;
        public final /* synthetic */ float dUI84;
        public final /* synthetic */ long eLbhX59K;
        public final /* synthetic */ float eszJ2B0a;
        public final /* synthetic */ float ivfTYNl;
        public final /* synthetic */ long oZ7qYn;
        public final /* synthetic */ long osx7Pl0E;
        public final /* synthetic */ Function0 rjljd6i;
        public final /* synthetic */ ImageView zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AnimatorListenerAdapter {
            public final /* synthetic */ float aXYSYCVY;
            public final /* synthetic */ Function0 dUI84;
            public final /* synthetic */ long eLbhX59K;
            public final /* synthetic */ float eszJ2B0a;
            public final /* synthetic */ float ivfTYNl;
            public final /* synthetic */ long osx7Pl0E;
            public final /* synthetic */ ImageView zDWsfFRp;

            /* JADX INFO: renamed from: net.one97.paytm.vipcashback.adapter.RNKsLmd$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C2087MY3jR extends AnimatorListenerAdapter {
                public final /* synthetic */ float aXYSYCVY;
                public final /* synthetic */ Function0 dUI84;
                public final /* synthetic */ long eLbhX59K;
                public final /* synthetic */ float eszJ2B0a;
                public final /* synthetic */ float ivfTYNl;
                public final /* synthetic */ long osx7Pl0E;
                public final /* synthetic */ ImageView zDWsfFRp;

                /* JADX INFO: renamed from: net.one97.paytm.vipcashback.adapter.RNKsLmd$LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C2088MY3jR extends AnimatorListenerAdapter {
                    public final /* synthetic */ float aXYSYCVY;
                    public final /* synthetic */ long eLbhX59K;
                    public final /* synthetic */ float eszJ2B0a;
                    public final /* synthetic */ Function0 ivfTYNl;
                    public final /* synthetic */ ImageView zDWsfFRp;

                    /* JADX INFO: renamed from: net.one97.paytm.vipcashback.adapter.RNKsLmd$LNd998w$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Obfuscated */
                    public static final class C2089MY3jR extends AnimatorListenerAdapter {
                        public final /* synthetic */ float aXYSYCVY;
                        public final /* synthetic */ long eLbhX59K;
                        public final /* synthetic */ float eszJ2B0a;
                        public final /* synthetic */ Function0 ivfTYNl;
                        public final /* synthetic */ ImageView zDWsfFRp;

                        /* JADX INFO: renamed from: net.one97.paytm.vipcashback.adapter.RNKsLmd$LNd998w$MY3jR$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: Obfuscated */
                        public static final class C2090MY3jR extends AnimatorListenerAdapter {
                            public final /* synthetic */ Function0 eszJ2B0a;

                            public C2090MY3jR(Function0 function0) {
                                this.eszJ2B0a = function0;
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator d10) {
                                Intrinsics.checkNotNullParameter(d10, "d");
                                Function0 function0 = this.eszJ2B0a;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                        }

                        public C2089MY3jR(float f10, float f11, long j10, ImageView imageView, Function0 function0) {
                            this.eszJ2B0a = f10;
                            this.aXYSYCVY = f11;
                            this.eLbhX59K = j10;
                            this.zDWsfFRp = imageView;
                            this.ivfTYNl = function0;
                        }

                        public static final void aXYSYCVY(ImageView imageView, ValueAnimator d10) {
                            Intrinsics.checkNotNullParameter(d10, "d");
                            Object animatedValue = d10.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            imageView.setTranslationY(((Float) animatedValue).floatValue());
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator c10) {
                            Intrinsics.checkNotNullParameter(c10, "c");
                            float f10 = this.eszJ2B0a;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10 - this.aXYSYCVY, f10);
                            long j10 = this.eLbhX59K;
                            final ImageView imageView = this.zDWsfFRp;
                            Function0 function0 = this.ivfTYNl;
                            valueAnimatorOfFloat.setDuration(j10);
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.O0DWnU
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    RNKsLmd.LNd998w.MY3jR.C2087MY3jR.C2088MY3jR.C2089MY3jR.aXYSYCVY(imageView, valueAnimator);
                                }
                            });
                            valueAnimatorOfFloat.addListener(new C2090MY3jR(function0));
                            valueAnimatorOfFloat.start();
                        }
                    }

                    public C2088MY3jR(float f10, float f11, long j10, ImageView imageView, Function0 function0) {
                        this.eszJ2B0a = f10;
                        this.aXYSYCVY = f11;
                        this.eLbhX59K = j10;
                        this.zDWsfFRp = imageView;
                        this.ivfTYNl = function0;
                    }

                    public static final void aXYSYCVY(ImageView imageView, ValueAnimator c10) {
                        Intrinsics.checkNotNullParameter(c10, "c");
                        Object animatedValue = c10.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        imageView.setTranslationY(((Float) animatedValue).floatValue());
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator b10) {
                        Intrinsics.checkNotNullParameter(b10, "b");
                        float f10 = this.eszJ2B0a;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f10 - this.aXYSYCVY);
                        long j10 = this.eLbhX59K;
                        final ImageView imageView = this.zDWsfFRp;
                        float f11 = this.eszJ2B0a;
                        float f12 = this.aXYSYCVY;
                        Function0 function0 = this.ivfTYNl;
                        valueAnimatorOfFloat.setDuration(j10);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.UvR31Td
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                RNKsLmd.LNd998w.MY3jR.C2087MY3jR.C2088MY3jR.aXYSYCVY(imageView, valueAnimator);
                            }
                        });
                        valueAnimatorOfFloat.addListener(new C2089MY3jR(f11, f12, j10, imageView, function0));
                        valueAnimatorOfFloat.start();
                    }
                }

                public C2087MY3jR(float f10, float f11, long j10, ImageView imageView, float f12, long j11, Function0 function0) {
                    this.eszJ2B0a = f10;
                    this.aXYSYCVY = f11;
                    this.eLbhX59K = j10;
                    this.zDWsfFRp = imageView;
                    this.ivfTYNl = f12;
                    this.osx7Pl0E = j11;
                    this.dUI84 = function0;
                }

                public static final void aXYSYCVY(ImageView imageView, ValueAnimator b10) {
                    Intrinsics.checkNotNullParameter(b10, "b");
                    Object animatedValue = b10.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    imageView.setTranslationY(((Float) animatedValue).floatValue());
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator a10) {
                    Intrinsics.checkNotNullParameter(a10, "a");
                    float f10 = this.eszJ2B0a;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10 - this.aXYSYCVY, f10);
                    long j10 = this.eLbhX59K;
                    final ImageView imageView = this.zDWsfFRp;
                    float f11 = this.eszJ2B0a;
                    float f12 = this.ivfTYNl;
                    long j11 = this.osx7Pl0E;
                    Function0 function0 = this.dUI84;
                    valueAnimatorOfFloat.setDuration(j10);
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.QChIE25g
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            RNKsLmd.LNd998w.MY3jR.C2087MY3jR.aXYSYCVY(imageView, valueAnimator);
                        }
                    });
                    valueAnimatorOfFloat.addListener(new C2088MY3jR(f11, f12, j11, imageView, function0));
                    valueAnimatorOfFloat.start();
                }
            }

            public MY3jR(float f10, float f11, long j10, ImageView imageView, float f12, long j11, Function0 function0) {
                this.eszJ2B0a = f10;
                this.aXYSYCVY = f11;
                this.eLbhX59K = j10;
                this.zDWsfFRp = imageView;
                this.ivfTYNl = f12;
                this.osx7Pl0E = j11;
                this.dUI84 = function0;
            }

            public static final void aXYSYCVY(ImageView imageView, ValueAnimator a10) {
                Intrinsics.checkNotNullParameter(a10, "a");
                Object animatedValue = a10.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                imageView.setTranslationY(((Float) animatedValue).floatValue());
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                Intrinsics.checkNotNullParameter(anim, "anim");
                float f10 = this.eszJ2B0a;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f10 - this.aXYSYCVY);
                long j10 = this.eLbhX59K;
                final ImageView imageView = this.zDWsfFRp;
                float f11 = this.eszJ2B0a;
                float f12 = this.aXYSYCVY;
                float f13 = this.ivfTYNl;
                long j11 = this.osx7Pl0E;
                Function0 function0 = this.dUI84;
                valueAnimatorOfFloat.setDuration(j10);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.UjGBKKw
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        RNKsLmd.LNd998w.MY3jR.aXYSYCVY(imageView, valueAnimator);
                    }
                });
                valueAnimatorOfFloat.addListener(new C2087MY3jR(f11, f12, j10, imageView, f13, j11, function0));
                valueAnimatorOfFloat.start();
            }
        }

        public LNd998w(float f10, float f11, long j10, ImageView imageView, float f12, long j11, float f13, long j12, Function0 function0) {
            this.eszJ2B0a = f10;
            this.aXYSYCVY = f11;
            this.eLbhX59K = j10;
            this.zDWsfFRp = imageView;
            this.ivfTYNl = f12;
            this.osx7Pl0E = j11;
            this.dUI84 = f13;
            this.oZ7qYn = j12;
            this.rjljd6i = function0;
        }

        public static final void aXYSYCVY(ImageView imageView, ValueAnimator anim) {
            Intrinsics.checkNotNullParameter(anim, "anim");
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            imageView.setTranslationY(((Float) animatedValue).floatValue());
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.eszJ2B0a, this.aXYSYCVY);
            long j10 = this.eLbhX59K;
            final ImageView imageView = this.zDWsfFRp;
            float f10 = this.aXYSYCVY;
            float f11 = this.ivfTYNl;
            long j11 = this.osx7Pl0E;
            float f12 = this.dUI84;
            long j12 = this.oZ7qYn;
            Function0 function0 = this.rjljd6i;
            valueAnimatorOfFloat.setDuration(j10);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.I1KGSb0S
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RNKsLmd.LNd998w.aXYSYCVY(imageView, valueAnimator);
                }
            });
            valueAnimatorOfFloat.addListener(new MY3jR(f10, f11, j11, imageView, f12, j12, function0));
            valueAnimatorOfFloat.start();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final U080F aXYSYCVY;
        public final net.one97.storefront.modal.sfcommon.View eszJ2B0a;

        public MY3jR(net.one97.storefront.modal.sfcommon.View view, U080F configSnapshot) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(configSnapshot, "configSnapshot");
            this.eszJ2B0a = view;
            this.aXYSYCVY = configSnapshot;
        }

        public final net.one97.storefront.modal.sfcommon.View aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final U080F eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "AnimationRequest(view=" + this.eszJ2B0a + ", configSnapshot=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public final /* synthetic */ RNKsLmd aXYSYCVY;
        public final /* synthetic */ MaterialCardView eLbhX59K;
        public final /* synthetic */ ShapeableImageView eszJ2B0a;
        public final /* synthetic */ String zDWsfFRp;

        public N1vNRFSd(ShapeableImageView shapeableImageView, RNKsLmd rNKsLmd, MaterialCardView materialCardView, String str) {
            this.eszJ2B0a = shapeableImageView;
            this.aXYSYCVY = rNKsLmd;
            this.eLbhX59K = materialCardView;
            this.zDWsfFRp = str;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.eLbhX59K.setStrokeWidth(0);
            this.eLbhX59K.setCardBackgroundColor(0);
            this.aXYSYCVY.cOkM2 = this.zDWsfFRp;
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            if (exc != null) {
                exc.getMessage();
            }
            this.eszJ2B0a.setVisibility(8);
            RNKsLmd rNKsLmd = this.aXYSYCVY;
            MaterialCardView materialCardView = this.eLbhX59K;
            Intrinsics.checkNotNull(materialCardView);
            rNKsLmd.pXVfQS(materialCardView);
            this.aXYSYCVY.cOkM2 = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[SFMiYa.values().length];
            try {
                iArr[SFMiYa.NO_CARDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SFMiYa.CARD_SINGLE_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SFMiYa.CARD_SINGLE_2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SFMiYa.CARD_MULTI_3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AnimatorListenerAdapter {
        public final /* synthetic */ Function0 eszJ2B0a;

        public W7Cnq5(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends AnimatorListenerAdapter {
        public final /* synthetic */ ShapeableImageView aXYSYCVY;
        public final /* synthetic */ View eLbhX59K;
        public final /* synthetic */ MaterialCardView eszJ2B0a;
        public final /* synthetic */ Function0 zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends AnimatorListenerAdapter {
            public final /* synthetic */ Function0 eszJ2B0a;

            public MY3jR(Function0 function0) {
                this.eszJ2B0a = function0;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                Intrinsics.checkNotNullParameter(anim, "anim");
                Function0 function0 = this.eszJ2B0a;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        public XbU7b(MaterialCardView materialCardView, ShapeableImageView shapeableImageView, View view, Function0 function0) {
            this.eszJ2B0a = materialCardView;
            this.aXYSYCVY = shapeableImageView;
            this.eLbhX59K = view;
            this.zDWsfFRp = function0;
        }

        public static final void aXYSYCVY(View view, ValueAnimator anim) {
            Intrinsics.checkNotNullParameter(anim, "anim");
            Object animatedValue = anim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            view.getLayoutParams().height = ((Integer) animatedValue).intValue();
            view.requestLayout();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            this.eszJ2B0a.setVisibility(8);
            this.aXYSYCVY.setVisibility(8);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.eLbhX59K.getHeight(), 0);
            final View view = this.eLbhX59K;
            Function0 function0 = this.zDWsfFRp;
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.QLaNltKD
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    RNKsLmd.XbU7b.aXYSYCVY(view, valueAnimator);
                }
            });
            valueAnimatorOfInt.addListener(new MY3jR(function0));
            valueAnimatorOfInt.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RNKsLmd(View itemView, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        setmCustomAction(customAction);
        setIgaHandlerListener(iGAHandlerListener);
        gbFHS2("ViewHolder created with hash: " + hashCode(), "ViewHolderLifecycle");
        this.njNibPNp = "scCardStateKey";
        this.vo5p9AUA = "previousItemTag";
        this.gmzPK = "itemTransactionId";
        this.zYD7SXW6 = "viewTransactionId";
        this.xINpNt2d = new U080F(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
        this.dNE3s = new LinkedList();
    }

    public static final Unit aB0u11(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit cNOKsX(RNKsLmd rNKsLmd) {
        rNKsLmd.cSo0B();
        return Unit.INSTANCE;
    }

    public static final Unit cn2fu(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void dhljW(U080F u080f, RNKsLmd rNKsLmd, net.one97.storefront.modal.sfcommon.View view, View view2) {
        String strQLLw0g = u080f.qLLw0g();
        if (strQLLw0g == null || strQLLw0g.length() == 0) {
            return;
        }
        net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
        Context context = rNKsLmd.itemView.getContext();
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eLbhX59K;
        String strEszJ2B0a = mY3jR.eszJ2B0a();
        String strZDWsfFRp = mY3jR.zDWsfFRp();
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(rNKsLmd.zgyCN88q(view));
        String gaKey = view.getGaKey();
        String str = gaKey == null ? "" : gaKey;
        String verticalName = view.getVerticalName();
        hicDZWELbhX59K.sendNewCustomGTMEventsWithMultipleLabel(context, strEszJ2B0a, strZDWsfFRp, arrayListArrayListOf, "", str, verticalName == null ? "" : verticalName);
        net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().checkDeepLinking(rNKsLmd.itemView.getContext(), u080f.qLLw0g());
    }

    public static final void e13FQ6(MaterialCardView materialCardView, ShapeableImageView shapeableImageView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        materialCardView.setScaleX(fFloatValue);
        shapeableImageView.setScaleX(fFloatValue);
    }

    public static final void gGesuy64(View view, ValueAnimator it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Object animatedValue = it2.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        view.requestLayout();
    }

    public static final void iQPti(ImageView imageView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final Unit k1RnCK1W(final RNKsLmd rNKsLmd, SFMiYa sFMiYa, final SFMiYa sFMiYa2, final MaterialCardView materialCardView) {
        final ImageView imageViewRCZ0V = rNKsLmd.rCZ0V(sFMiYa);
        rNKsLmd.yRhi0ouT(imageViewRCZ0V, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.pIeOLUO0(imageViewRCZ0V, rNKsLmd, sFMiYa2, materialCardView);
            }
        });
        View viewFindViewById = rNKsLmd.itemView.findViewById(Mp.W7Cnq5.sc_card_multi_animation_3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        rNKsLmd.yRhi0ouT((ImageView) viewFindViewById, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.AfGFIA
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.u4hrVG5i();
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit nZaGFW(RNKsLmd rNKsLmd) {
        rNKsLmd.cSo0B();
        return Unit.INSTANCE;
    }

    public static final void oFBLnx7(MaterialCardView materialCardView, ShapeableImageView shapeableImageView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        materialCardView.setScaleX(fFloatValue);
        shapeableImageView.setScaleX(fFloatValue);
    }

    public static final void oqgjooY(ImageView imageView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        imageView.setTranslationY(((Float) animatedValue).floatValue());
    }

    public static final Unit pIeOLUO0(ImageView imageView, final RNKsLmd rNKsLmd, SFMiYa sFMiYa, MaterialCardView materialCardView) {
        imageView.setVisibility(8);
        rNKsLmd.fdmP9GD = sFMiYa;
        ImageView imageViewRCZ0V = rNKsLmd.rCZ0V(sFMiYa);
        Intrinsics.checkNotNull(materialCardView);
        rNKsLmd.akPTh9t(imageViewRCZ0V, materialCardView, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.cNOKsX(this.njNibPNp);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit pv6OM(final RNKsLmd rNKsLmd, View view, MaterialCardView materialCardView, SFMiYa sFMiYa) {
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNull(materialCardView);
        rNKsLmd.baBvqf(view, materialCardView, sFMiYa, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.NUIvmoc
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.nZaGFW(this.njNibPNp);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void pwNLHN6(RNKsLmd rNKsLmd, MY3jR mY3jR) {
        rNKsLmd.oZuW0(mY3jR.aXYSYCVY());
    }

    public static final Unit rE2D9ww(RNKsLmd rNKsLmd) {
        rNKsLmd.cSo0B();
        return Unit.INSTANCE;
    }

    public static final void sxIF4R1(Function0 function0) {
        function0.invoke();
    }

    public static final Unit u4hrVG5i() {
        return Unit.INSTANCE;
    }

    public static final void xAepMXB(RecyclerView recyclerView, RNKsLmd rNKsLmd, int i10) {
        try {
            RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                JQAVH jqavh = new JQAVH(rNKsLmd.itemView.getContext());
                jqavh.setTargetPosition(i10);
                ((LinearLayoutManager) layoutManager).startSmoothScroll(jqavh);
                rNKsLmd.gbFHS2("Auto-scroll: Custom smooth scroll (100ms/dp)", "ScAutoScroll");
            } else {
                recyclerView.smoothScrollToPosition(i10);
                rNKsLmd.gbFHS2("Auto-scroll: Standard scroll", "ScAutoScroll");
            }
            rNKsLmd.lw3QOa = null;
        } catch (Exception e10) {
            rNKsLmd.gbFHS2("Auto-scroll: Error scrolling - " + e10.getMessage(), "ScAutoScroll");
        }
    }

    public static final Unit zlPyDfl(ImageView imageView, View view, RNKsLmd rNKsLmd, final MaterialCardView materialCardView, final ShapeableImageView shapeableImageView, View view2, Function0 function0) {
        imageView.setVisibility(8);
        view.setVisibility(8);
        rNKsLmd.fdmP9GD = null;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.XR9Xco
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RNKsLmd.oFBLnx7(materialCardView, shapeableImageView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new XbU7b(materialCardView, shapeableImageView, view2, function0));
        valueAnimatorOfFloat.start();
        return Unit.INSTANCE;
    }

    public final void ajI4U(Item item, net.one97.storefront.modal.sfcommon.View view) {
        String str;
        String borderColor;
        String bgColor;
        String bgColorForNonRV;
        String textColor;
        MetaLayout metaLayout;
        U080F u080f = this.xINpNt2d;
        int i10 = Mp.XbU7b.sc_revamp_placeholder;
        u080f.oyaOvpOs(Integer.valueOf(i10));
        U080F u080f2 = this.xINpNt2d;
        if (item == null || (str = item.getmImageUrl()) == null) {
            str = "";
        }
        u080f2.rtsRj(str);
        this.xINpNt2d.bsO5Vo(Integer.valueOf(i10));
        U080F u080f3 = this.xINpNt2d;
        String str2 = item.getmImageUrl();
        if (str2 == null) {
            str2 = "";
        }
        u080f3.n84TFkA9(str2);
        String strUYRSwDm = CuakH3s9.eLbhX59K.uYRSwDm();
        String tag = item.getTag();
        if (tag == null) {
            tag = "";
        }
        if (Intrinsics.areEqual(strUYRSwDm, tag)) {
            this.xINpNt2d.c1pvtY(Integer.valueOf(i10));
            U080F u080f4 = this.xINpNt2d;
            String str3 = item.getmImageUrl();
            if (str3 == null) {
                str3 = "";
            }
            u080f4.sMxPLer(str3);
        }
        U080F u080f5 = this.xINpNt2d;
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        Item.LayoutData layout = item.getLayout();
        if (layout == null || (borderColor = layout.getBorderColor()) == null) {
            borderColor = "";
        }
        u080f5.nyeBEo(Integer.valueOf(commonUtility.wtGiK9b(borderColor, "#161208")));
        U080F u080f6 = this.xINpNt2d;
        Item.LayoutData layout2 = item.getLayout();
        if (layout2 == null || (bgColor = layout2.getBgColor()) == null) {
            bgColor = "";
        }
        u080f6.mK94T(Integer.valueOf(commonUtility.wtGiK9b(bgColor, "#CA9B19")));
        U080F u080f7 = this.xINpNt2d;
        if (view == null || (metaLayout = view.getmMetaLayout()) == null || (bgColorForNonRV = metaLayout.getBgColorForNonRV()) == null) {
            bgColorForNonRV = "";
        }
        u080f7.jAM6dcNA(Integer.valueOf(commonUtility.wtGiK9b(bgColorForNonRV, "#FFFFFF")));
        U080F u080f8 = this.xINpNt2d;
        String str4 = item.getmName();
        if (str4 == null) {
            str4 = "";
        }
        u080f8.wtGiK9b(str4);
        U080F u080f9 = this.xINpNt2d;
        Item.LayoutData layout3 = item.getLayout();
        if (layout3 == null || (textColor = layout3.getTextColor()) == null) {
            textColor = "";
        }
        u080f9.jdF33N(Integer.valueOf(commonUtility.wtGiK9b(textColor, "#FFFFFF")));
        U080F u080f10 = this.xINpNt2d;
        String str5 = item.getmAltImageUrl();
        if (str5 == null) {
            str5 = "";
        }
        u080f10.eTQUrp(str5);
        U080F u080f11 = this.xINpNt2d;
        String url = item.getUrl();
        u080f11.eImdmIyv(url != null ? url : "");
    }

    public final void akPTh9t(final ImageView imageView, MaterialCardView materialCardView, Function0 function0) {
        View viewFindViewById = this.itemView.findViewById(Mp.W7Cnq5.sc_trasn_animation_root);
        View viewFindViewById2 = this.itemView.findViewById(Mp.W7Cnq5.black_color_view);
        float fApplyDimension = TypedValue.applyDimension(1, 40.0f, this.itemView.getContext().getResources().getDisplayMetrics());
        float fApplyDimension2 = TypedValue.applyDimension(1, 5.0f, this.itemView.getContext().getResources().getDisplayMetrics());
        float fApplyDimension3 = TypedValue.applyDimension(1, 15.0f, this.itemView.getContext().getResources().getDisplayMetrics());
        int height = viewFindViewById.getHeight() - imageView.getLayoutParams().height;
        float top = (materialCardView.getTop() - fApplyDimension2) - height;
        float fMax = Math.max(top - fApplyDimension3, 0 - height);
        viewFindViewById2.setVisibility(0);
        imageView.setTranslationY(fApplyDimension);
        imageView.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fApplyDimension, fMax);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.RkdvoZ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RNKsLmd.oqgjooY(imageView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new LNd998w(fMax, top, 150L, imageView, 20.0f, 100L, 10.0f, 75L, function0));
        valueAnimatorOfFloat.start();
    }

    public final void asrpyB(final SFMiYa sFMiYa, final SFMiYa sFMiYa2) {
        View viewFindViewById = this.itemView.findViewById(Mp.W7Cnq5.sc_trasn_animation_root);
        final MaterialCardView materialCardView = (MaterialCardView) this.itemView.findViewById(Mp.W7Cnq5.cvScAnimation);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 104.0f, this.itemView.getContext().getResources().getDisplayMetrics());
        int dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(Mp.N1vNRFSd.dimen_48dp);
        boolean z10 = viewFindViewById.getLayoutParams().height == iApplyDimension;
        final Function0 function0 = new Function0() { // from class: net.one97.paytm.vipcashback.adapter.GMtmhHQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.k1RnCK1W(this.njNibPNp, sFMiYa, sFMiYa2, materialCardView);
            }
        };
        if (z10) {
            function0.invoke();
            return;
        }
        Intrinsics.checkNotNull(viewFindViewById);
        Intrinsics.checkNotNull(materialCardView);
        supclA(viewFindViewById, materialCardView, iApplyDimension, dimensionPixelSize, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.ZKBAd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.aB0u11(function0);
            }
        });
    }

    public final String ax4dV(net.one97.storefront.modal.sfcommon.View view) {
        Object orDefault = view.getStateMap().getOrDefault(SFConstants.VERTICAL_CUSTOM_STATE, new HashMap());
        Intrinsics.checkNotNull(orDefault, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        Object orDefault2 = ((HashMap) orDefault).getOrDefault(this.vo5p9AUA, "");
        Intrinsics.checkNotNullExpressionValue(orDefault2, "getOrDefault(...)");
        return (String) orDefault2;
    }

    public final void bJd1xA(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof RNKsLmd) {
            Runnable runnable = this.lw3QOa;
            if (runnable != null) {
                this.itemView.removeCallbacks(runnable);
            }
            this.lw3QOa = null;
            this.dNE3s.clear();
            this.i2VlO = false;
            gbFHS2("ViewHolder recycled with hash: " + hashCode(), "ViewHolderLifecycle");
            gbFHS2("ViewHolder recycled, cleared queue", "isAllowedInConfig");
        }
    }

    public final void baBvqf(final View view, final MaterialCardView materialCardView, SFMiYa sFMiYa, final Function0 function0) {
        final View viewFindViewById = this.itemView.findViewById(Mp.W7Cnq5.black_color_view);
        final ShapeableImageView shapeableImageView = (ShapeableImageView) this.itemView.findViewById(Mp.W7Cnq5.iv_pill_background);
        final ImageView imageViewRCZ0V = rCZ0V(sFMiYa);
        yRhi0ouT(imageViewRCZ0V, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.zlPyDfl(imageViewRCZ0V, viewFindViewById, this, materialCardView, shapeableImageView, view, function0);
            }
        });
    }

    public final void bind(net.one97.storefront.modal.sfcommon.View view) {
        Item item;
        Item item2;
        Object orDefault;
        String tag;
        HashMap<Object, Object> stateMap;
        Object next;
        Object obj;
        Object next2;
        Intrinsics.checkNotNullParameter(view, "view");
        CommonUtility commonUtility = CommonUtility.eszJ2B0a;
        this.vskcqLTQ = commonUtility.zlPyDfl(view.getPropertiesMap().get("isAutoScroll"));
        this.pz7TsV = commonUtility.zlPyDfl(view.getPropertiesMap().get("isReceiveAutoScroll"));
        CuakH3s9.eLbhX59K.rJCQt16();
        gbFHS2("ViewHolder hash in bind: " + hashCode() + " isAutoScroll " + this.vskcqLTQ, "ScBind");
        Object orDefault2 = view.getStateMap().getOrDefault(SFConstants.VERTICAL_CUSTOM_STATE, new HashMap());
        Intrinsics.checkNotNull(orDefault2, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) orDefault2;
        Object orDefault3 = map.getOrDefault(this.njNibPNp, "");
        Intrinsics.checkNotNullExpressionValue(orDefault3, "getOrDefault(...)");
        String str = (String) orDefault3;
        Object orDefault4 = map.getOrDefault(this.vo5p9AUA, "");
        Intrinsics.checkNotNullExpressionValue(orDefault4, "getOrDefault(...)");
        String str2 = (String) orDefault4;
        List<Item> items = view.getItems();
        if (items != null) {
            Iterator<T> it2 = items.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((Item) next2).getTag(), str2));
            item = (Item) next2;
        } else {
            item = null;
        }
        List<Item> items2 = view.getItems();
        if (items2 != null) {
            Iterator<T> it3 = items2.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
                HashMap<Object, Object> stateMap2 = ((Item) next).getStateMap();
                String strAXYSYCVY = CuakH3s9.eLbhX59K.aXYSYCVY();
                obj = Boolean.FALSE;
                Object orDefault5 = stateMap2.getOrDefault(strAXYSYCVY, obj);
                if (orDefault5 != null) {
                    obj = orDefault5;
                }
            } while (!Intrinsics.areEqual(obj, Boolean.TRUE));
            item2 = (Item) next;
        } else {
            item2 = null;
        }
        String str3 = (String) map.getOrDefault(this.zYD7SXW6, "");
        if (str3 == null) {
            str3 = "";
        }
        if (item2 == null || (stateMap = item2.getStateMap()) == null || (orDefault = stateMap.getOrDefault(this.gmzPK, "")) == null) {
            orDefault = "";
        }
        String str4 = (String) orDefault;
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eLbhX59K;
        if (Intrinsics.areEqual(mY3jR.uTIfLNK0(), item2 != null ? item2.getTag() : null)) {
            item2 = null;
        }
        if (item == null && item2 == null) {
            return;
        }
        gbFHS2("currentItem = " + (item2 != null ? item2.getTag() : null), "ScBind");
        gbFHS2("previousItem = " + (item != null ? item.getTag() : null), "ScBind");
        gbFHS2("scCardState = " + str, "ScBind");
        if (this.pz7TsV) {
            if (item2 == null || (tag = item2.getTag()) == null) {
                tag = "";
            }
            this.pz7TsV = o2Yc6s8(tag);
        }
        if (item2 == null) {
            if (pfHToxF(view)) {
                net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
                Context context = this.itemView.getContext();
                String strEszJ2B0a = mY3jR.eszJ2B0a();
                String strELbhX59K = mY3jR.eLbhX59K();
                String gaKey = view.getGaKey();
                String str5 = gaKey == null ? "" : gaKey;
                String verticalName = view.getVerticalName();
                hicDZWELbhX59K.sendNewCustomGTMEventsWithMultipleLabel(context, strEszJ2B0a, strELbhX59K, null, "", str5, verticalName == null ? "" : verticalName);
            }
            this.xINpNt2d.rJCQt16(new VI3TfJlk(pGHyP(str), SFMiYa.NO_CARDS));
        } else if (item == null) {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K2 = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            Context context2 = this.itemView.getContext();
            String strEszJ2B0a2 = mY3jR.eszJ2B0a();
            String strIvfTYNl = mY3jR.ivfTYNl();
            ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(zgyCN88q(view));
            String gaKey2 = view.getGaKey();
            String str6 = gaKey2 == null ? "" : gaKey2;
            String verticalName2 = view.getVerticalName();
            hicDZWELbhX59K2.sendNewCustomGTMEventsWithMultipleLabel(context2, strEszJ2B0a2, strIvfTYNl, arrayListArrayListOf, "", str6, verticalName2 == null ? "" : verticalName2);
            String tag2 = item2.getTag();
            if (Intrinsics.areEqual(tag2, mY3jR.uYRSwDm())) {
                this.xINpNt2d.rJCQt16(new VI3TfJlk(SFMiYa.NO_CARDS, SFMiYa.CARD_MULTI_3));
            } else if (Intrinsics.areEqual(tag2, mY3jR.mTWLV()) || Intrinsics.areEqual(tag2, mY3jR.yxejkub())) {
                this.xINpNt2d.rJCQt16(new VI3TfJlk(SFMiYa.NO_CARDS, SFMiYa.CARD_SINGLE_1));
            }
        } else {
            SFMiYa sFMiYaPGHyP = pGHyP(str);
            String tag3 = item2.getTag();
            String str7 = tag3 != null ? tag3 : "";
            if (Intrinsics.areEqual(str7, mY3jR.yxejkub()) || Intrinsics.areEqual(str7, mY3jR.mTWLV())) {
                if (Intrinsics.areEqual(str3, str4)) {
                    gbFHS2("other Transaction Id same: other =  " + sFMiYaPGHyP, "ScAnimate");
                    this.xINpNt2d.rJCQt16(new VI3TfJlk(sFMiYaPGHyP, sFMiYaPGHyP));
                } else {
                    gbFHS2("Transaction Id different card: previous =  " + sFMiYaPGHyP, "ScAnimate");
                    U080F u080f = this.xINpNt2d;
                    SFMiYa sFMiYa = SFMiYa.CARD_SINGLE_1;
                    if (sFMiYaPGHyP == sFMiYa) {
                        sFMiYa = SFMiYa.CARD_SINGLE_2;
                    }
                    u080f.rJCQt16(new VI3TfJlk(sFMiYaPGHyP, sFMiYa));
                    map.put(this.zYD7SXW6, str4);
                }
            } else if (Intrinsics.areEqual(str7, mY3jR.uYRSwDm())) {
                this.xINpNt2d.rJCQt16(new VI3TfJlk(sFMiYaPGHyP, SFMiYa.CARD_MULTI_3));
            }
        }
        if (item2 != null) {
            item = item2;
        }
        String str8 = this.vo5p9AUA;
        Intrinsics.checkNotNull(item);
        map.put(str8, item.getTag());
        map.put(this.njNibPNp, this.xINpNt2d.eLbhX59K().eLbhX59K().toString());
        view.getStateMap().put(SFConstants.VERTICAL_CUSTOM_STATE, map);
        ajI4U(item, view);
        htsFy(view);
        U080F u080f2 = this.xINpNt2d;
        U080F u080fEszJ2B0a = u080f2.eszJ2B0a((49151 & 1) != 0 ? u080f2.eszJ2B0a : null, (49151 & 2) != 0 ? u080f2.aXYSYCVY : null, (49151 & 4) != 0 ? u080f2.eLbhX59K : null, (49151 & 8) != 0 ? u080f2.zDWsfFRp : null, (49151 & 16) != 0 ? u080f2.ivfTYNl : null, (49151 & 32) != 0 ? u080f2.osx7Pl0E : null, (49151 & 64) != 0 ? u080f2.dUI84 : null, (49151 & 128) != 0 ? u080f2.oZ7qYn : null, (49151 & 256) != 0 ? u080f2.rjljd6i : null, (49151 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? u080f2.zPJpxWz : null, (49151 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? u080f2.qLLw0g : null, (49151 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? u080f2.q1ORKN : null, (49151 & 4096) != 0 ? u080f2.uTIfLNK0 : null, (49151 & 8192) != 0 ? u080f2.uYRSwDm : null, (49151 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? u080f2.yxejkub : VI3TfJlk.aXYSYCVY(u080f2.eLbhX59K(), null, null, 3, null), (49151 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? u080f2.mTWLV : null);
        this.dNE3s.add(new MY3jR(view, u080fEszJ2B0a));
        gbFHS2("Added to animate queue with config snapshot, queue size: " + this.dNE3s.size() + ", state: prev=" + u080fEszJ2B0a.eLbhX59K().zDWsfFRp() + ", curr=" + u080fEszJ2B0a.eLbhX59K().eLbhX59K(), "ScQueue");
        rD35B();
    }

    public final void cSo0B() {
        gbFHS2("Animation complete", "ScQueue");
        this.i2VlO = false;
        this.zigsCJW = null;
        if (this.vskcqLTQ || this.pz7TsV) {
            h50zL1N();
        }
        rD35B();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        try {
            CuakH3s9.MY3jR mY3jR = CuakH3s9.eLbhX59K;
            mY3jR.rJCQt16();
            gbFHS2("ViewHolder hash in doBinding: " + hashCode(), "ViewHolderLifecycle");
            boolean zR5PETn = r5PETn(view);
            mY3jR.rJCQt16();
            if (view != null && zR5PETn && jwHWK(view)) {
                bind(view);
            }
        } catch (Exception e10) {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            e10.printStackTrace();
            hicDZWELbhX59K.logNonFatalExceptionFromCashback("Exception occur in doBinding() inside the Scratch Card Widget" + Unit.INSTANCE);
        }
    }

    public final void gbFHS2(String str, String str2) {
        String buildType = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K().getBuildType();
        if (buildType != null) {
            int iHashCode = buildType.hashCode();
            if (iHashCode == -1897523141) {
                buildType.equals(SDKConstants.KEY_STAGING_API);
            } else if (iHashCode == 95458899) {
                buildType.equals("debug");
            } else {
                if (iHashCode != 547382528) {
                    return;
                }
                buildType.equals("launchtime");
            }
        }
    }

    public final void h50zL1N() {
        try {
            ViewParent parent = this.itemView.getParent();
            final RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
            if (recyclerView == null) {
                gbFHS2("Auto-scroll: Parent is not RecyclerView", "ScAutoScroll");
                return;
            }
            final int bindingAdapterPosition = getBindingAdapterPosition();
            if (bindingAdapterPosition != -1 && bindingAdapterPosition >= 0) {
                Rect rect = new Rect();
                boolean localVisibleRect = this.itemView.getLocalVisibleRect(rect);
                int height = this.itemView.getHeight();
                int width = this.itemView.getWidth();
                int i10 = rect.bottom - rect.top;
                int i11 = rect.right - rect.left;
                boolean z10 = localVisibleRect && this.itemView.isShown() && ((double) i10) >= ((double) height) * 0.95d && ((double) i11) >= ((double) width) * 0.95d;
                gbFHS2("Auto-scroll: Position " + bindingAdapterPosition + " - viewHeight=" + height + ", visibleHeight=" + i10 + ", viewWidth=" + width + ", visibleWidth=" + i11 + ", completelyVisible=" + z10, "ScAutoScroll");
                if (z10) {
                    gbFHS2("Auto-scroll: Position " + bindingAdapterPosition + " already completely visible", "ScAutoScroll");
                    return;
                }
                gbFHS2("Auto-scroll: Scrolling to position " + bindingAdapterPosition + " (not fully visible or off-screen)", "ScAutoScroll");
                Runnable runnable = this.lw3QOa;
                if (runnable != null) {
                    this.itemView.removeCallbacks(runnable);
                }
                Runnable runnable2 = new Runnable() { // from class: net.one97.paytm.vipcashback.adapter.EY5bX
                    @Override // java.lang.Runnable
                    public final void run() {
                        RNKsLmd.xAepMXB(recyclerView, this, bindingAdapterPosition);
                    }
                };
                this.lw3QOa = runnable2;
                this.itemView.postDelayed(runnable2, 300L);
                return;
            }
            gbFHS2("Auto-scroll: Invalid position " + bindingAdapterPosition, "ScAutoScroll");
        } catch (Exception e10) {
            gbFHS2("Auto-scroll: Exception - " + e10.getMessage(), "ScAutoScroll");
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x016b  */
    public final void htsFy(final net.one97.storefront.modal.sfcommon.View view) {
        Object objGbFHS2;
        final U080F u080f = this.xINpNt2d;
        View viewFindViewById = this.itemView.findViewById(Mp.W7Cnq5.sc_trasn_animation_root);
        MaterialCardView materialCardView = (MaterialCardView) this.itemView.findViewById(Mp.W7Cnq5.cvScAnimation);
        ShapeableImageView shapeableImageView = (ShapeableImageView) this.itemView.findViewById(Mp.W7Cnq5.iv_pill_background);
        View viewFindViewById2 = this.itemView.findViewById(Mp.W7Cnq5.black_color_view);
        ImageView imageView = (ImageView) this.itemView.findViewById(Mp.W7Cnq5.sc_card_single_animation_1);
        ImageView imageView2 = (ImageView) this.itemView.findViewById(Mp.W7Cnq5.sc_card_single_animation_2);
        ImageView imageView3 = (ImageView) this.itemView.findViewById(Mp.W7Cnq5.sc_card_multi_animation_3);
        TextView textView = (TextView) this.itemView.findViewById(Mp.W7Cnq5.tv_pill_text);
        net.one97.paytm.vipcashback.utils.MY3jR mY3jR = net.one97.paytm.vipcashback.utils.MY3jR.eszJ2B0a;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        mY3jR.eszJ2B0a(itemView);
        this.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.vipcashback.adapter.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RNKsLmd.dhljW(u080f, this, view, view2);
            }
        });
        Integer numZDWsfFRp = u080f.zDWsfFRp();
        if (numZDWsfFRp != null) {
            int iIntValue = numZDWsfFRp.intValue();
            viewFindViewById.setBackgroundColor(iIntValue);
            viewFindViewById2.setBackgroundColor(iIntValue);
        }
        String strIvfTYNl = u080f.ivfTYNl();
        if (strIvfTYNl == null) {
            Integer numOsx7Pl0E = u080f.osx7Pl0E();
            if (numOsx7Pl0E != null) {
                imageView.setImageResource(numOsx7Pl0E.intValue());
                this.ca3iT = null;
            }
        } else if (strIvfTYNl.length() > 0 && !Intrinsics.areEqual(strIvfTYNl, this.ca3iT)) {
            gbFHS2("Loading card1 image: " + strIvfTYNl, "ScImageCache");
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRYRhi0ouT = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context), strIvfTYNl, null, 2, null).sgCXktTD(B7.JQAVH.IMMEDIATE).yRhi0ouT(true);
            Integer numOsx7Pl0E2 = u080f.osx7Pl0E();
            if (numOsx7Pl0E2 != null) {
                c1237MY3jRYRhi0ouT.aB0u11(Integer.valueOf(numOsx7Pl0E2.intValue()));
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRYRhi0ouT, imageView, null, 2, null);
            this.ca3iT = strIvfTYNl;
        } else if (Intrinsics.areEqual(strIvfTYNl, this.ca3iT)) {
            gbFHS2("Skipping card1 image load - same URL", "ScImageCache");
        }
        String strUTIfLNK0 = u080f.uTIfLNK0();
        if (strUTIfLNK0 == null) {
            shapeableImageView.setVisibility(8);
            Intrinsics.checkNotNull(materialCardView);
            pXVfQS(materialCardView);
            this.cOkM2 = null;
            Unit unit = Unit.INSTANCE;
        } else {
            if (strUTIfLNK0.length() > 0 && !Intrinsics.areEqual(strUTIfLNK0, this.cOkM2)) {
                gbFHS2("Loading pill background image: " + strUTIfLNK0, "ScImageCache");
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR3 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                objGbFHS2 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context2), strUTIfLNK0, null, 2, null).sgCXktTD(B7.JQAVH.IMMEDIATE).yRhi0ouT(true).gbFHS2(shapeableImageView, new N1vNRFSd(shapeableImageView, this, materialCardView, strUTIfLNK0));
            } else if (Intrinsics.areEqual(strUTIfLNK0, this.cOkM2)) {
                gbFHS2("Skipping pill background image load - same URL", "ScImageCache");
                materialCardView.setStrokeWidth(0);
                materialCardView.setCardBackgroundColor(0);
                objGbFHS2 = Unit.INSTANCE;
            } else {
                shapeableImageView.setVisibility(8);
                Intrinsics.checkNotNull(materialCardView);
                pXVfQS(materialCardView);
                this.cOkM2 = null;
                objGbFHS2 = Unit.INSTANCE;
            }
            if (objGbFHS2 == null) {
                shapeableImageView.setVisibility(8);
                Intrinsics.checkNotNull(materialCardView);
                pXVfQS(materialCardView);
                this.cOkM2 = null;
                Unit unit2 = Unit.INSTANCE;
            }
        }
        String strDUI84 = u080f.dUI84();
        if (strDUI84 == null) {
            Integer numOZ7qYn = u080f.oZ7qYn();
            if (numOZ7qYn != null) {
                imageView2.setImageResource(numOZ7qYn.intValue());
                this.bBHqyf = null;
            }
        } else if (strDUI84.length() > 0 && !Intrinsics.areEqual(strDUI84, this.bBHqyf)) {
            gbFHS2("Loading card2 image: " + strDUI84, "ScImageCache");
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR4 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRYRhi0ouT2 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR4.eszJ2B0a(context3), strDUI84, null, 2, null).sgCXktTD(B7.JQAVH.IMMEDIATE).yRhi0ouT(true);
            Integer numOZ7qYn2 = u080f.oZ7qYn();
            if (numOZ7qYn2 != null) {
                c1237MY3jRYRhi0ouT2.aB0u11(Integer.valueOf(numOZ7qYn2.intValue()));
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRYRhi0ouT2, imageView2, null, 2, null);
            this.bBHqyf = strDUI84;
        } else if (Intrinsics.areEqual(strDUI84, this.bBHqyf)) {
            gbFHS2("Skipping card2 image load - same URL", "ScImageCache");
        }
        String strRjljd6i = u080f.rjljd6i();
        if (strRjljd6i == null) {
            Integer numZPJpxWz = u080f.zPJpxWz();
            if (numZPJpxWz != null) {
                imageView3.setImageResource(numZPJpxWz.intValue());
                this.xnFvJEz = null;
            }
        } else if (strRjljd6i.length() > 0 && !Intrinsics.areEqual(strRjljd6i, this.xnFvJEz)) {
            gbFHS2("Loading card3 image: " + strRjljd6i, "ScImageCache");
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR5 = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context4 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRYRhi0ouT3 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR5.eszJ2B0a(context4), strRjljd6i, null, 2, null).sgCXktTD(B7.JQAVH.IMMEDIATE).yRhi0ouT(true);
            Integer numZPJpxWz2 = u080f.zPJpxWz();
            if (numZPJpxWz2 != null) {
                c1237MY3jRYRhi0ouT3.aB0u11(Integer.valueOf(numZPJpxWz2.intValue()));
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRYRhi0ouT3, imageView3, null, 2, null);
            this.xnFvJEz = strRjljd6i;
        } else if (Intrinsics.areEqual(strRjljd6i, this.xnFvJEz)) {
            gbFHS2("Skipping card3 image load - same URL", "ScImageCache");
        }
        String strYxejkub = u080f.yxejkub();
        if (strYxejkub != null) {
            textView.setText(CommonMethods.eszJ2B0a.rtsRj(strYxejkub));
        }
        Integer numMTWLV = u080f.mTWLV();
        if (numMTWLV != null) {
            textView.setTextColor(numMTWLV.intValue());
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160  */
    public final boolean jwHWK(net.one97.storefront.modal.sfcommon.View view) {
        Item item;
        boolean z10;
        String tag;
        HashMap<Object, Object> stateMap;
        String str;
        List<Item> items;
        Object next;
        Object obj;
        gbFHS2("isAllowedInConfig function triggered", "isAllowedInConfig");
        gbFHS2("ViewHolder hash: " + hashCode(), "isAllowedInConfig");
        gbFHS2("previousTransactionId -> " + this.ytgMq, "isAllowedInConfig");
        gbFHS2("previousItemState before -> " + this.sRtu3PUY, "isAllowedInConfig");
        gbFHS2("-----------------------------------", "isAllowedInConfig");
        if (view == null || (items = view.getItems()) == null) {
            item = null;
        } else {
            Iterator<T> it2 = items.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                HashMap<Object, Object> stateMap2 = ((Item) next).getStateMap();
                String strAXYSYCVY = CuakH3s9.eLbhX59K.aXYSYCVY();
                obj = Boolean.FALSE;
                Object orDefault = stateMap2.getOrDefault(strAXYSYCVY, obj);
                if (orDefault != null) {
                    obj = orDefault;
                }
            } while (!Intrinsics.areEqual(obj, Boolean.TRUE));
            item = (Item) next;
        }
        boolean z11 = false;
        if (view != null) {
            String strAx4dV = ax4dV(view);
            if (strAx4dV.length() != 0 && (str = this.sRtu3PUY) == null) {
                gbFHS2("previousItemState before override -> " + str, "isAllowedInConfig");
                this.sRtu3PUY = strAx4dV;
                gbFHS2("previousItemState After override -> " + strAx4dV, "isAllowedInConfig");
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (item == null || (tag = item.getTag()) == null) {
            tag = "";
        }
        Object orDefault2 = (item == null || (stateMap = item.getStateMap()) == null) ? null : stateMap.getOrDefault(this.gmzPK, "");
        String str2 = orDefault2 instanceof String ? (String) orDefault2 : null;
        String str3 = str2 != null ? str2 : "";
        gbFHS2("isAllowedInConfig :  currentTag " + tag, "isAllowedInConfig");
        gbFHS2("isAllowedInConfig :  currentTransactionId " + str3, "isAllowedInConfig");
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eLbhX59K;
        if (Intrinsics.areEqual(tag, mY3jR.mTWLV()) || Intrinsics.areEqual(tag, mY3jR.yxejkub())) {
            gbFHS2("isAllowedInConfig : state " + tag + " case execute ", "isAllowedInConfig");
            if (Intrinsics.areEqual(this.ytgMq, str3) && str3.length() > 0 && !z10) {
                z11 = true;
            }
        } else if (Intrinsics.areEqual(tag, mY3jR.uYRSwDm())) {
            gbFHS2("isAllowedInConfig : state " + tag + " case execute ", "isAllowedInConfig");
            if (Intrinsics.areEqual(this.sRtu3PUY, tag) && !z10) {
                z11 = true;
            }
        }
        gbFHS2("shouldBlock=" + z11, "isAllowedInConfig");
        if (z11) {
            gbFHS2("❌ Blocked: tag=" + tag + ", txnId=" + str3, "isAllowedInConfig");
        } else {
            this.sRtu3PUY = tag;
            this.ytgMq = str3;
            gbFHS2("✅ Allowed: tag=" + tag + ", txnId=" + str3 + ", previousItemState " + tag, "isAllowedInConfig");
        }
        return !z11;
    }

    public final boolean o2Yc6s8(String str) {
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eLbhX59K;
        return Intrinsics.areEqual(mY3jR.mTWLV(), str) || Intrinsics.areEqual(mY3jR.yxejkub(), str);
    }

    public final void oG3PNj(SFMiYa sFMiYa) {
        final View viewFindViewById = this.itemView.findViewById(Mp.W7Cnq5.sc_trasn_animation_root);
        MaterialCardView materialCardView = (MaterialCardView) this.itemView.findViewById(Mp.W7Cnq5.cvScAnimation);
        ShapeableImageView shapeableImageView = (ShapeableImageView) this.itemView.findViewById(Mp.W7Cnq5.iv_pill_background);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 104.0f, this.itemView.getContext().getResources().getDisplayMetrics());
        int dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(Mp.N1vNRFSd.dimen_48dp);
        viewFindViewById.getLayoutParams().height = 0;
        materialCardView.setVisibility(8);
        shapeableImageView.setVisibility(8);
        viewFindViewById.requestLayout();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iApplyDimension);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.PGzD6265
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RNKsLmd.gGesuy64(viewFindViewById, valueAnimator);
            }
        });
        valueAnimatorOfInt.addListener(new HicDZW(materialCardView, viewFindViewById, dimensionPixelSize, sFMiYa));
        valueAnimatorOfInt.start();
    }

    public final void oZuW0(net.one97.storefront.modal.sfcommon.View view) {
        U080F u080f = this.zigsCJW;
        if (u080f == null) {
            gbFHS2("No active config found, skipping animation", "ScAnimate");
            cSo0B();
            return;
        }
        VI3TfJlk vI3TfJlkELbhX59K = u080f.eLbhX59K();
        SFMiYa sFMiYaZDWsfFRp = vI3TfJlkELbhX59K.zDWsfFRp();
        SFMiYa sFMiYaELbhX59K = vI3TfJlkELbhX59K.eLbhX59K();
        gbFHS2("performAnimate: previousCard=" + sFMiYaZDWsfFRp + ", currentCard=" + sFMiYaELbhX59K + ", currentVisibleCard=" + this.fdmP9GD, "ScAnimate");
        SFMiYa sFMiYa = SFMiYa.NO_CARDS;
        String string = sFMiYaELbhX59K == sFMiYa ? sFMiYaZDWsfFRp.toString() : sFMiYaELbhX59K.toString();
        TextView textView = (TextView) this.itemView.findViewById(Mp.W7Cnq5.tv_pill_text);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        SFMiYa sFMiYa2 = SFMiYa.CARD_MULTI_3;
        if (Intrinsics.areEqual(sFMiYa2.toString(), string)) {
            layoutParams2.setMarginStart(p497q7.LNd998w.osx7Pl0E(120));
        } else {
            layoutParams2.setMarginStart(p497q7.LNd998w.osx7Pl0E(94));
        }
        textView.setLayoutParams(layoutParams2);
        if (sFMiYaZDWsfFRp == sFMiYaELbhX59K && sFMiYaELbhX59K == this.fdmP9GD) {
            gbFHS2("Same state already visible, skipping animation", "ScAnimate");
            cSo0B();
            return;
        }
        if (sFMiYaZDWsfFRp == sFMiYa && sFMiYaELbhX59K == sFMiYa) {
            gbFHS2("Both states are NO_CARDS, nothing to do", "ScAnimate");
            cSo0B();
            return;
        }
        if (sFMiYaELbhX59K == sFMiYa) {
            gbFHS2("Collapsing widget (currentCard is NO_CARDS)", "ScAnimate");
            sgCXktTD(sFMiYaZDWsfFRp);
            return;
        }
        if (sFMiYaZDWsfFRp == sFMiYa) {
            gbFHS2("Expanding widget (previousCard is NO_CARDS)", "ScAnimate");
            oG3PNj(sFMiYaELbhX59K);
            return;
        }
        int i10 = RFQ3AA8.eszJ2B0a[sFMiYaZDWsfFRp.ordinal()];
        if (i10 == 2) {
            gbFHS2("Flicking down CARD_SINGLE_1, then showing " + sFMiYaELbhX59K, "ScAnimate");
            asrpyB(SFMiYa.CARD_SINGLE_1, sFMiYaELbhX59K);
            return;
        }
        if (i10 == 3) {
            gbFHS2("Flicking down CARD_SINGLE_2, then showing " + sFMiYaELbhX59K, "ScAnimate");
            asrpyB(SFMiYa.CARD_SINGLE_2, sFMiYaELbhX59K);
            return;
        }
        if (i10 != 4) {
            cSo0B();
            return;
        }
        gbFHS2("Flicking down CARD_MULTI_3, then showing " + sFMiYaELbhX59K, "ScAnimate");
        asrpyB(sFMiYa2, sFMiYaELbhX59K);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.view.viewholder.interfaces.ISFVHMetaCallbackListener
    public void onRecycled(RecyclerView.GMtmhHQ holder, Object obj) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onRecycled(holder, obj);
        gbFHS2("ViewHolder recycled, cleared queue", "isAllowedInConfig");
        bJd1xA(holder);
    }

    public final SFMiYa pGHyP(String str) {
        try {
            return SFMiYa.valueOf(str);
        } catch (Exception unused) {
            return SFMiYa.NO_CARDS;
        }
    }

    public final void pXVfQS(MaterialCardView materialCardView) {
        Integer numQ1ORKN = this.xINpNt2d.q1ORKN();
        if (numQ1ORKN != null) {
            materialCardView.setCardBackgroundColor(numQ1ORKN.intValue());
        }
        Integer numUYRSwDm = this.xINpNt2d.uYRSwDm();
        if (numUYRSwDm != null) {
            materialCardView.setStrokeColor(numUYRSwDm.intValue());
        }
        materialCardView.setStrokeWidth((int) TypedValue.applyDimension(1, 3.0f, this.itemView.getContext().getResources().getDisplayMetrics()));
    }

    public final boolean pfHToxF(net.one97.storefront.modal.sfcommon.View view) {
        Item item;
        List<Item> items;
        Object next;
        if (view == null || (items = view.getItems()) == null) {
            item = null;
        } else {
            Iterator<T> it2 = items.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((Item) next).getStateMap().getOrDefault(CuakH3s9.eLbhX59K.aXYSYCVY(), Boolean.FALSE), Boolean.TRUE));
            item = (Item) next;
        }
        return Intrinsics.areEqual(item != null ? item.getTag() : null, CuakH3s9.eLbhX59K.uTIfLNK0());
    }

    public final void qCP0O(final MaterialCardView materialCardView, View view, int i10, Function0 function0) {
        final ShapeableImageView shapeableImageView = (ShapeableImageView) this.itemView.findViewById(Mp.W7Cnq5.iv_pill_background);
        int width = view.getWidth() - (((int) TypedValue.applyDimension(1, 16.0f, this.itemView.getContext().getResources().getDisplayMetrics())) * 2);
        materialCardView.getLayoutParams().width = width;
        materialCardView.getLayoutParams().height = i10;
        materialCardView.setScaleX(0.0f);
        float f10 = width / 2.0f;
        materialCardView.setPivotX(f10);
        materialCardView.requestLayout();
        shapeableImageView.getLayoutParams().width = width;
        shapeableImageView.getLayoutParams().height = i10;
        shapeableImageView.setScaleX(0.0f);
        shapeableImageView.setPivotX(f10);
        shapeableImageView.requestLayout();
        materialCardView.setVisibility(0);
        shapeableImageView.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.Jg4Z0Io9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RNKsLmd.e13FQ6(materialCardView, shapeableImageView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new W7Cnq5(function0));
        valueAnimatorOfFloat.start();
    }

    public final boolean r5PETn(net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items;
        Object orDefault;
        if (view == null || (items = view.getItems()) == null) {
            return false;
        }
        for (Item item : items) {
            HashMap<Object, Object> stateMap = item.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            for (Map.Entry<Object, Object> entry : stateMap.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                CuakH3s9.eLbhX59K.rJCQt16();
                Objects.toString(key);
                Objects.toString(value);
            }
            CuakH3s9.eLbhX59K.rJCQt16();
            HashMap<Object, Object> stateMap2 = item.getStateMap();
            if (stateMap2 == null || (orDefault = stateMap2.getOrDefault("isActive", Boolean.FALSE)) == null) {
                orDefault = Boolean.FALSE;
            }
            if ((orDefault instanceof Boolean) && ((Boolean) orDefault).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final ImageView rCZ0V(SFMiYa sFMiYa) {
        int i10 = RFQ3AA8.eszJ2B0a[sFMiYa.ordinal()];
        if (i10 == 1) {
            View viewFindViewById = this.itemView.findViewById(Mp.W7Cnq5.sc_card_single_animation_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
        if (i10 == 2) {
            View viewFindViewById2 = this.itemView.findViewById(Mp.W7Cnq5.sc_card_single_animation_1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            return (ImageView) viewFindViewById2;
        }
        if (i10 == 3) {
            View viewFindViewById3 = this.itemView.findViewById(Mp.W7Cnq5.sc_card_single_animation_2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            return (ImageView) viewFindViewById3;
        }
        if (i10 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        View viewFindViewById4 = this.itemView.findViewById(Mp.W7Cnq5.sc_card_multi_animation_3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        return (ImageView) viewFindViewById4;
    }

    public final void rD35B() {
        VI3TfJlk vI3TfJlkELbhX59K;
        VI3TfJlk vI3TfJlkELbhX59K2;
        if (this.i2VlO) {
            gbFHS2("Animation in progress, waiting...", "ScQueue");
            return;
        }
        if (this.dNE3s.isEmpty()) {
            gbFHS2("Animate queue is empty, nothing to process", "ScQueue");
            return;
        }
        final MY3jR mY3jR = (MY3jR) this.dNE3s.poll();
        if (mY3jR != null) {
            gbFHS2("Processing next animate in queue, remaining: " + this.dNE3s.size(), "ScQueue");
            this.i2VlO = true;
            U080F u080fEszJ2B0a = mY3jR.eszJ2B0a();
            this.zigsCJW = u080fEszJ2B0a;
            SFMiYa sFMiYaELbhX59K = null;
            SFMiYa sFMiYaZDWsfFRp = (u080fEszJ2B0a == null || (vI3TfJlkELbhX59K2 = u080fEszJ2B0a.eLbhX59K()) == null) ? null : vI3TfJlkELbhX59K2.zDWsfFRp();
            U080F u080f = this.zigsCJW;
            if (u080f != null && (vI3TfJlkELbhX59K = u080f.eLbhX59K()) != null) {
                sFMiYaELbhX59K = vI3TfJlkELbhX59K.eLbhX59K();
            }
            gbFHS2("Using config snapshot: previousCard=" + sFMiYaZDWsfFRp + ", currentCard=" + sFMiYaELbhX59K, "ScQueue");
            this.itemView.postDelayed(new Runnable() { // from class: net.one97.paytm.vipcashback.adapter.IMpOqqn
                @Override // java.lang.Runnable
                public final void run() {
                    RNKsLmd.pwNLHN6(this.njNibPNp, mY3jR);
                }
            }, 100L);
        }
    }

    public final void sgCXktTD(final SFMiYa sFMiYa) {
        final View viewFindViewById = this.itemView.findViewById(Mp.W7Cnq5.sc_trasn_animation_root);
        final MaterialCardView materialCardView = (MaterialCardView) this.itemView.findViewById(Mp.W7Cnq5.cvScAnimation);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 104.0f, this.itemView.getContext().getResources().getDisplayMetrics());
        int dimensionPixelSize = this.itemView.getContext().getResources().getDimensionPixelSize(Mp.N1vNRFSd.dimen_48dp);
        if (viewFindViewById.getLayoutParams().height == iApplyDimension) {
            Intrinsics.checkNotNull(viewFindViewById);
            Intrinsics.checkNotNull(materialCardView);
            baBvqf(viewFindViewById, materialCardView, sFMiYa, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.ItX6BnZf
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RNKsLmd.rE2D9ww(this.njNibPNp);
                }
            });
        } else {
            Intrinsics.checkNotNull(viewFindViewById);
            Intrinsics.checkNotNull(materialCardView);
            supclA(viewFindViewById, materialCardView, iApplyDimension, dimensionPixelSize, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.AliKj1I
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RNKsLmd.pv6OM(this.njNibPNp, viewFindViewById, materialCardView, sFMiYa);
                }
            });
        }
    }

    public final void supclA(View view, MaterialCardView materialCardView, int i10, int i11, final Function0 function0) {
        view.getLayoutParams().height = i10;
        view.requestLayout();
        tV9jQB5(materialCardView, view, i11, new Function0() { // from class: net.one97.paytm.vipcashback.adapter.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RNKsLmd.cn2fu(function0);
            }
        });
    }

    public final void tV9jQB5(MaterialCardView materialCardView, View view, int i10, final Function0 function0) {
        ShapeableImageView shapeableImageView = (ShapeableImageView) this.itemView.findViewById(Mp.W7Cnq5.iv_pill_background);
        int width = view.getWidth() - (((int) TypedValue.applyDimension(1, 16.0f, this.itemView.getContext().getResources().getDisplayMetrics())) * 2);
        materialCardView.getLayoutParams().width = width;
        materialCardView.getLayoutParams().height = i10;
        materialCardView.setScaleX(1.0f);
        materialCardView.setVisibility(0);
        materialCardView.requestLayout();
        shapeableImageView.getLayoutParams().width = width;
        shapeableImageView.getLayoutParams().height = i10;
        shapeableImageView.setScaleX(1.0f);
        shapeableImageView.setVisibility(0);
        shapeableImageView.requestLayout();
        materialCardView.post(new Runnable() { // from class: net.one97.paytm.vipcashback.adapter.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                RNKsLmd.sxIF4R1(function0);
            }
        });
    }

    public final void yRhi0ouT(final ImageView imageView, Function0 function0) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(imageView.getTranslationY(), TypedValue.applyDimension(1, 150.0f, this.itemView.getContext().getResources().getDisplayMetrics()));
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.vipcashback.adapter.LksRT6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RNKsLmd.iQPti(imageView, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new GU39Hcg(function0));
        valueAnimatorOfFloat.start();
    }

    public final String zgyCN88q(net.one97.storefront.modal.sfcommon.View view) {
        Item item;
        List<Item> items;
        Object next;
        if (view == null || (items = view.getItems()) == null) {
            item = null;
        } else {
            Iterator<T> it2 = items.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((Item) next).getStateMap().getOrDefault(CuakH3s9.eLbhX59K.aXYSYCVY(), Boolean.FALSE), Boolean.TRUE));
            item = (Item) next;
        }
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eLbhX59K;
        if (!Intrinsics.areEqual(mY3jR.mTWLV(), item != null ? item.getTag() : null)) {
            if (!Intrinsics.areEqual(mY3jR.yxejkub(), item != null ? item.getTag() : null)) {
                return Intrinsics.areEqual(mY3jR.uYRSwDm(), item != null ? item.getTag() : null) ? mY3jR.rjljd6i() : "";
            }
        }
        return mY3jR.zPJpxWz();
    }
}
