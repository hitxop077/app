package androidx.compose.ui.platform;

import android.R;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.graphics.TeLT1;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.ConstantsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Jg4Z0Io9 extends androidx.core.view.MY3jR {
    public static final LNd998w myMyVU = new LNd998w(null);
    public static final int sgXstV = 8;
    public static final androidx.collection.VVpVRy ydGaB1bU = androidx.collection.SFMiYa.eszJ2B0a(androidx.compose.ui.SFMiYa.accessibility_custom_action_0, androidx.compose.ui.SFMiYa.accessibility_custom_action_1, androidx.compose.ui.SFMiYa.accessibility_custom_action_2, androidx.compose.ui.SFMiYa.accessibility_custom_action_3, androidx.compose.ui.SFMiYa.accessibility_custom_action_4, androidx.compose.ui.SFMiYa.accessibility_custom_action_5, androidx.compose.ui.SFMiYa.accessibility_custom_action_6, androidx.compose.ui.SFMiYa.accessibility_custom_action_7, androidx.compose.ui.SFMiYa.accessibility_custom_action_8, androidx.compose.ui.SFMiYa.accessibility_custom_action_9, androidx.compose.ui.SFMiYa.accessibility_custom_action_10, androidx.compose.ui.SFMiYa.accessibility_custom_action_11, androidx.compose.ui.SFMiYa.accessibility_custom_action_12, androidx.compose.ui.SFMiYa.accessibility_custom_action_13, androidx.compose.ui.SFMiYa.accessibility_custom_action_14, androidx.compose.ui.SFMiYa.accessibility_custom_action_15, androidx.compose.ui.SFMiYa.accessibility_custom_action_16, androidx.compose.ui.SFMiYa.accessibility_custom_action_17, androidx.compose.ui.SFMiYa.accessibility_custom_action_18, androidx.compose.ui.SFMiYa.accessibility_custom_action_19, androidx.compose.ui.SFMiYa.accessibility_custom_action_20, androidx.compose.ui.SFMiYa.accessibility_custom_action_21, androidx.compose.ui.SFMiYa.accessibility_custom_action_22, androidx.compose.ui.SFMiYa.accessibility_custom_action_23, androidx.compose.ui.SFMiYa.accessibility_custom_action_24, androidx.compose.ui.SFMiYa.accessibility_custom_action_25, androidx.compose.ui.SFMiYa.accessibility_custom_action_26, androidx.compose.ui.SFMiYa.accessibility_custom_action_27, androidx.compose.ui.SFMiYa.accessibility_custom_action_28, androidx.compose.ui.SFMiYa.accessibility_custom_action_29, androidx.compose.ui.SFMiYa.accessibility_custom_action_30, androidx.compose.ui.SFMiYa.accessibility_custom_action_31);
    public final kotlinx.coroutines.channels.W7Cnq5 bsO5Vo;
    public W7Cnq5 c1pvtY;
    public final Runnable ceTXybVl;
    public final List d3penA;
    public final AccessibilityManager.AccessibilityStateChangeListener dUI84;
    public androidx.collection.U080F eImdmIyv;
    public androidx.collection.IMpOqqn eTQUrp;
    public boolean egsKh;
    public final AndroidComposeView eszJ2B0a;
    public final Function1 f4bPf;
    public androidx.collection.AliKj1I fk0tr;
    public final androidx.compose.ui.text.platform.Jg4Z0Io9 gA0EO;
    public boolean ivfTYNl;
    public androidx.collection.AL02fFI jAM6dcNA;
    public final String jdF33N;
    public androidx.collection.ItX6BnZf mK94T;
    public final androidx.collection.AliKj1I mTWLV;
    public final androidx.collection.AAnYcst n84TFkA9;
    public androidx.collection.IMpOqqn nyeBEo;
    public final AccessibilityManager.TouchExplorationStateChangeListener oZ7qYn;
    public long osx7Pl0E;
    public Integer oyaOvpOs;
    public int q1ORKN;
    public N1vNRFSd qLLw0g;
    public androidx.collection.AL02fFI rJCQt16;
    public List rjljd6i;
    public int rtsRj;
    public boolean sMxPLer;
    public n61oxo9k.LksRT6 uTIfLNK0;
    public boolean uYRSwDm;
    public final String wtGiK9b;
    public final androidx.collection.AliKj1I yxejkub;
    public SiyNFU z3luKc;
    public final AccessibilityManager zDWsfFRp;
    public final Handler zPJpxWz;
    public int aXYSYCVY = Integer.MIN_VALUE;
    public Function1 eLbhX59K = new VVpVRy();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static final AAnYcst eszJ2B0a = new AAnYcst();

        @JvmStatic
        public static final void eszJ2B0a(n61oxo9k.LksRT6 lksRT6, androidx.compose.ui.semantics.SFMiYa sFMiYa) {
            androidx.compose.ui.semantics.MY3jR mY3jR;
            if (!LksRT6.rjljd6i(sFMiYa) || (mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), androidx.compose.ui.semantics.HicDZW.eszJ2B0a.sMxPLer())) == null) {
                return;
            }
            lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(R.id.accessibilityActionSetProgress, mY3jR.aXYSYCVY()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends Lambda implements Function0 {
        public static final Bv3FS INSTANCE = new Bv3FS();

        public Bv3FS() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Comparator {
        public static final GU39Hcg njNibPNp = new GU39Hcg();

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.compose.ui.semantics.SFMiYa sFMiYa, androidx.compose.ui.semantics.SFMiYa sFMiYa2) {
            fu36n3.HicDZW hicDZWZPJpxWz = sFMiYa.zPJpxWz();
            fu36n3.HicDZW hicDZWZPJpxWz2 = sFMiYa2.zPJpxWz();
            int iCompare = Float.compare(hicDZWZPJpxWz2.zPJpxWz(), hicDZWZPJpxWz.zPJpxWz());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(hicDZWZPJpxWz.q1ORKN(), hicDZWZPJpxWz2.q1ORKN());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(hicDZWZPJpxWz.ivfTYNl(), hicDZWZPJpxWz2.ivfTYNl());
            return iCompare3 != 0 ? iCompare3 : Float.compare(hicDZWZPJpxWz2.rjljd6i(), hicDZWZPJpxWz.rjljd6i());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function1 {
        public static final Gyx10a INSTANCE = new Gyx10a();

        public Gyx10a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.node.EY5bX eY5bX) {
            return Boolean.valueOf(eY5bX.e13FQ6().jAM6dcNA(androidx.compose.ui.node.Db8eU7XV.eszJ2B0a(8)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Comparator {
        public static final HicDZW njNibPNp = new HicDZW();

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair pair, Pair pair2) {
            int iCompare = Float.compare(((fu36n3.HicDZW) pair.getFirst()).q1ORKN(), ((fu36n3.HicDZW) pair2.getFirst()).q1ORKN());
            return iCompare != 0 ? iCompare : Float.compare(((fu36n3.HicDZW) pair.getFirst()).ivfTYNl(), ((fu36n3.HicDZW) pair2.getFirst()).ivfTYNl());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class JQAVH {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[joef5.MY3jR.values().length];
            try {
                iArr[joef5.MY3jR.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[joef5.MY3jR.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[joef5.MY3jR.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public /* synthetic */ LNd998w(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public Lx1jI(Continuation<? super Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.nyeBEo(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnAttachStateChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager = Jg4Z0Io9.this.zDWsfFRp;
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            accessibilityManager.addAccessibilityStateChangeListener(jg4Z0Io9.dUI84);
            accessibilityManager.addTouchExplorationStateChangeListener(jg4Z0Io9.oZ7qYn);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            Jg4Z0Io9.this.zPJpxWz.removeCallbacks(Jg4Z0Io9.this.ceTXybVl);
            AccessibilityManager accessibilityManager = Jg4Z0Io9.this.zDWsfFRp;
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            accessibilityManager.removeAccessibilityStateChangeListener(jg4Z0Io9.dUI84);
            accessibilityManager.removeTouchExplorationStateChangeListener(jg4Z0Io9.oZ7qYn);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends n61oxo9k.RkdvoZ {
        public N1vNRFSd() {
        }

        @Override // n61oxo9k.RkdvoZ
        public n61oxo9k.LksRT6 aXYSYCVY(int i10) {
            n61oxo9k.LksRT6 lksRT6EgsKh = Jg4Z0Io9.this.egsKh(i10);
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
            if (jg4Z0Io9.uYRSwDm && i10 == jg4Z0Io9.q1ORKN) {
                jg4Z0Io9.uTIfLNK0 = lksRT6EgsKh;
            }
            return lksRT6EgsKh;
        }

        @Override // n61oxo9k.RkdvoZ
        public void eszJ2B0a(int i10, n61oxo9k.LksRT6 lksRT6, String str, Bundle bundle) {
            Jg4Z0Io9.this.mK94T(i10, lksRT6, str, bundle);
        }

        @Override // n61oxo9k.RkdvoZ
        public boolean osx7Pl0E(int i10, int i11, Bundle bundle) {
            return Jg4Z0Io9.this.cn2fu(i10, i11, bundle);
        }

        @Override // n61oxo9k.RkdvoZ
        public n61oxo9k.LksRT6 zDWsfFRp(int i10) {
            return aXYSYCVY(Jg4Z0Io9.this.q1ORKN);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function2 {
        public static final NUIvmoc INSTANCE = new NUIvmoc();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function0 {
            public static final AAnYcst INSTANCE = new AAnYcst();

            public AAnYcst() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        public NUIvmoc() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Integer invoke(androidx.compose.ui.semantics.SFMiYa sFMiYa, androidx.compose.ui.semantics.SFMiYa sFMiYa2) {
            androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
            androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
            return Integer.valueOf(Float.compare(((Number) jqavhSMxPLer.mTWLV(gyx10a.egsKh(), MY3jR.INSTANCE)).floatValue(), ((Number) sFMiYa2.sMxPLer().mTWLV(gyx10a.egsKh(), AAnYcst.INSTANCE)).floatValue()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        @JvmStatic
        public static final void eszJ2B0a(n61oxo9k.LksRT6 lksRT6, androidx.compose.ui.semantics.SFMiYa sFMiYa) {
            if (LksRT6.rjljd6i(sFMiYa)) {
                androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
                androidx.compose.ui.semantics.HicDZW hicDZW = androidx.compose.ui.semantics.HicDZW.eszJ2B0a;
                androidx.compose.ui.semantics.MY3jR mY3jR = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, hicDZW.rJCQt16());
                if (mY3jR != null) {
                    lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(R.id.accessibilityActionPageUp, mY3jR.aXYSYCVY()));
                }
                androidx.compose.ui.semantics.MY3jR mY3jR2 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.uYRSwDm());
                if (mY3jR2 != null) {
                    lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(R.id.accessibilityActionPageDown, mY3jR2.aXYSYCVY()));
                }
                androidx.compose.ui.semantics.MY3jR mY3jR3 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.yxejkub());
                if (mY3jR3 != null) {
                    lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(R.id.accessibilityActionPageLeft, mY3jR3.aXYSYCVY()));
                }
                androidx.compose.ui.semantics.MY3jR mY3jR4 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.mTWLV());
                if (mY3jR4 != null) {
                    lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(R.id.accessibilityActionPageRight, mY3jR4.aXYSYCVY()));
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function0 {
        final /* synthetic */ I8loLBkM $scrollObservationScope;
        final /* synthetic */ Jg4Z0Io9 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(I8loLBkM i8loLBkM, Jg4Z0Io9 jg4Z0Io9) {
            super(0);
            this.$scrollObservationScope = i8loLBkM;
            this.this$0 = jg4Z0Io9;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m238invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m238invoke() {
            androidx.compose.ui.semantics.SFMiYa sFMiYaAXYSYCVY;
            androidx.compose.ui.node.EY5bX eY5bXRJCQt16;
            androidx.compose.ui.semantics.GU39Hcg gU39HcgEszJ2B0a = this.$scrollObservationScope.eszJ2B0a();
            androidx.compose.ui.semantics.GU39Hcg gU39HcgIvfTYNl = this.$scrollObservationScope.ivfTYNl();
            Float fAXYSYCVY = this.$scrollObservationScope.aXYSYCVY();
            Float fELbhX59K = this.$scrollObservationScope.eLbhX59K();
            float fFloatValue = (gU39HcgEszJ2B0a == null || fAXYSYCVY == null) ? 0.0f : ((Number) gU39HcgEszJ2B0a.eLbhX59K().invoke()).floatValue() - fAXYSYCVY.floatValue();
            float fFloatValue2 = (gU39HcgIvfTYNl == null || fELbhX59K == null) ? 0.0f : ((Number) gU39HcgIvfTYNl.eLbhX59K().invoke()).floatValue() - fELbhX59K.floatValue();
            if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                int iAsrpyB = this.this$0.asrpyB(this.$scrollObservationScope.zDWsfFRp());
                LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) this.this$0.fIz14cTt().eLbhX59K(this.this$0.q1ORKN);
                if (lV4CzgpJ != null) {
                    Jg4Z0Io9 jg4Z0Io9 = this.this$0;
                    try {
                        n61oxo9k.LksRT6 lksRT6 = jg4Z0Io9.uTIfLNK0;
                        if (lksRT6 != null) {
                            lksRT6.ax4dV(jg4Z0Io9.eTQUrp(lV4CzgpJ));
                            Unit unit = Unit.INSTANCE;
                        }
                    } catch (IllegalStateException unused) {
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                this.this$0.akPTh9t().invalidate();
                LV4CzgpJ lV4CzgpJ2 = (LV4CzgpJ) this.this$0.fIz14cTt().eLbhX59K(iAsrpyB);
                if (lV4CzgpJ2 != null && (sFMiYaAXYSYCVY = lV4CzgpJ2.aXYSYCVY()) != null && (eY5bXRJCQt16 = sFMiYaAXYSYCVY.rJCQt16()) != null) {
                    Jg4Z0Io9 jg4Z0Io10 = this.this$0;
                    if (gU39HcgEszJ2B0a != null) {
                        jg4Z0Io10.yxejkub.oyaOvpOs(iAsrpyB, gU39HcgEszJ2B0a);
                    }
                    if (gU39HcgIvfTYNl != null) {
                        jg4Z0Io10.mTWLV.oyaOvpOs(iAsrpyB, gU39HcgIvfTYNl);
                    }
                    jg4Z0Io10.oFBLnx7(eY5bXRJCQt16);
                }
            }
            if (gU39HcgEszJ2B0a != null) {
                this.$scrollObservationScope.dUI84((Float) gU39HcgEszJ2B0a.eLbhX59K().invoke());
            }
            if (gU39HcgIvfTYNl != null) {
                this.$scrollObservationScope.oZ7qYn((Float) gU39HcgIvfTYNl.eLbhX59K().invoke());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function1 {
        public U080F() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((I8loLBkM) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(I8loLBkM i8loLBkM) {
            Jg4Z0Io9.this.zgyCN88q(i8loLBkM);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function1 {
        public static final VI3TfJlk INSTANCE = new VI3TfJlk();

        public VI3TfJlk() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.node.EY5bX eY5bX) {
            androidx.compose.ui.semantics.JQAVH jqavhMyMyVU = eY5bX.myMyVU();
            boolean z10 = false;
            if (jqavhMyMyVU != null && jqavhMyMyVU.eImdmIyv()) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function1 {
        public VVpVRy() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(Jg4Z0Io9.this.akPTh9t().getParent().requestSendAccessibilityEvent(Jg4Z0Io9.this.akPTh9t(), accessibilityEvent));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final androidx.compose.ui.semantics.SFMiYa eszJ2B0a;
        public final int ivfTYNl;
        public final long osx7Pl0E;
        public final int zDWsfFRp;

        public W7Cnq5(androidx.compose.ui.semantics.SFMiYa sFMiYa, int i10, int i11, int i12, int i13, long j10) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = i12;
            this.ivfTYNl = i13;
            this.osx7Pl0E = j10;
        }

        public final int aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final int eLbhX59K() {
            return this.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public final int ivfTYNl() {
            return this.ivfTYNl;
        }

        public final long osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public final androidx.compose.ui.semantics.SFMiYa zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Comparator {
        public static final XbU7b njNibPNp = new XbU7b();

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.compose.ui.semantics.SFMiYa sFMiYa, androidx.compose.ui.semantics.SFMiYa sFMiYa2) {
            fu36n3.HicDZW hicDZWZPJpxWz = sFMiYa.zPJpxWz();
            fu36n3.HicDZW hicDZWZPJpxWz2 = sFMiYa2.zPJpxWz();
            int iCompare = Float.compare(hicDZWZPJpxWz.rjljd6i(), hicDZWZPJpxWz2.rjljd6i());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(hicDZWZPJpxWz.q1ORKN(), hicDZWZPJpxWz2.q1ORKN());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(hicDZWZPJpxWz.ivfTYNl(), hicDZWZPJpxWz2.ivfTYNl());
            return iCompare3 != 0 ? iCompare3 : Float.compare(hicDZWZPJpxWz.zPJpxWz(), hicDZWZPJpxWz2.zPJpxWz());
        }
    }

    public Jg4Z0Io9(AndroidComposeView androidComposeView) {
        this.eszJ2B0a = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.zDWsfFRp = accessibilityManager;
        this.osx7Pl0E = 100L;
        this.dUI84 = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.O5Z56VT6
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z10) {
                Jg4Z0Io9.myMyVU(this.njNibPNp, z10);
            }
        };
        this.oZ7qYn = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.AXWzg4r
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z10) {
                Jg4Z0Io9.tV9jQB5(this.eszJ2B0a, z10);
            }
        };
        this.rjljd6i = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.zPJpxWz = new Handler(Looper.getMainLooper());
        this.qLLw0g = new N1vNRFSd();
        this.q1ORKN = Integer.MIN_VALUE;
        this.yxejkub = new androidx.collection.AliKj1I(0, 1, null);
        this.mTWLV = new androidx.collection.AliKj1I(0, 1, null);
        this.rJCQt16 = new androidx.collection.AL02fFI(0, 1, null);
        this.jAM6dcNA = new androidx.collection.AL02fFI(0, 1, null);
        this.rtsRj = -1;
        this.n84TFkA9 = new androidx.collection.AAnYcst(0, 1, null);
        this.bsO5Vo = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(1, null, null, 6, null);
        this.sMxPLer = true;
        this.eImdmIyv = androidx.collection.VI3TfJlk.eszJ2B0a();
        this.mK94T = new androidx.collection.ItX6BnZf(0, 1, null);
        this.eTQUrp = new androidx.collection.IMpOqqn(0, 1, null);
        this.nyeBEo = new androidx.collection.IMpOqqn(0, 1, null);
        this.wtGiK9b = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.jdF33N = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.gA0EO = new androidx.compose.ui.text.platform.Jg4Z0Io9();
        this.fk0tr = androidx.collection.VI3TfJlk.aXYSYCVY();
        this.z3luKc = new SiyNFU(androidComposeView.getSemanticsOwner().eszJ2B0a(), androidx.collection.VI3TfJlk.eszJ2B0a());
        androidComposeView.addOnAttachStateChangeListener(new MY3jR());
        this.ceTXybVl = new Runnable() { // from class: androidx.compose.ui.platform.JmXmcSi
            @Override // java.lang.Runnable
            public final void run() {
                Jg4Z0Io9.ax4dV(this.njNibPNp);
            }
        };
        this.d3penA = new ArrayList();
        this.f4bPf = new U080F();
    }

    public static final void ax4dV(Jg4Z0Io9 jg4Z0Io9) {
        Trace.beginSection("measureAndLayout");
        try {
            androidx.compose.ui.node.PNhZ1c.aXYSYCVY(jg4Z0Io9.eszJ2B0a, false, 1, null);
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                jg4Z0Io9.gA0EO();
                Trace.endSection();
                jg4Z0Io9.egsKh = false;
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public static final float e13FQ6(float f10, float f11) {
        if (Math.signum(f10) == Math.signum(f11)) {
            return Math.abs(f10) < Math.abs(f11) ? f10 : f11;
        }
        return 0.0f;
    }

    public static final boolean iQPti(androidx.compose.ui.semantics.GU39Hcg gU39Hcg) {
        if (((Number) gU39Hcg.eLbhX59K().invoke()).floatValue() >= ((Number) gU39Hcg.eszJ2B0a().invoke()).floatValue() || gU39Hcg.aXYSYCVY()) {
            return ((Number) gU39Hcg.eLbhX59K().invoke()).floatValue() > 0.0f && gU39Hcg.aXYSYCVY();
        }
        return true;
    }

    public static final void myMyVU(Jg4Z0Io9 jg4Z0Io9, boolean z10) {
        jg4Z0Io9.rjljd6i = z10 ? jg4Z0Io9.zDWsfFRp.getEnabledAccessibilityServiceList(-1) : CollectionsKt.emptyList();
    }

    public static final int oZuW0(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static final boolean qCP0O(androidx.compose.ui.semantics.GU39Hcg gU39Hcg, float f10) {
        if (f10 >= 0.0f || ((Number) gU39Hcg.eLbhX59K().invoke()).floatValue() <= 0.0f) {
            return f10 > 0.0f && ((Number) gU39Hcg.eLbhX59K().invoke()).floatValue() < ((Number) gU39Hcg.eszJ2B0a().invoke()).floatValue();
        }
        return true;
    }

    public static final boolean rD35B(ArrayList arrayList, androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        float fQ1ORKN = sFMiYa.zPJpxWz().q1ORKN();
        float fIvfTYNl = sFMiYa.zPJpxWz().ivfTYNl();
        boolean z10 = fQ1ORKN >= fIvfTYNl;
        int lastIndex = CollectionsKt.getLastIndex(arrayList);
        if (lastIndex >= 0) {
            int i10 = 0;
            while (true) {
                fu36n3.HicDZW hicDZW = (fu36n3.HicDZW) ((Pair) arrayList.get(i10)).getFirst();
                boolean z11 = hicDZW.q1ORKN() >= hicDZW.ivfTYNl();
                if (!z10 && !z11 && Math.max(fQ1ORKN, hicDZW.q1ORKN()) < Math.min(fIvfTYNl, hicDZW.ivfTYNl())) {
                    arrayList.set(i10, new Pair(hicDZW.yxejkub(0.0f, fQ1ORKN, Float.POSITIVE_INFINITY, fIvfTYNl), ((Pair) arrayList.get(i10)).getSecond()));
                    ((List) ((Pair) arrayList.get(i10)).getSecond()).add(sFMiYa);
                    return true;
                }
                if (i10 != lastIndex) {
                    i10++;
                }
            }
        }
        return false;
    }

    public static final void tV9jQB5(Jg4Z0Io9 jg4Z0Io9, boolean z10) {
        jg4Z0Io9.rjljd6i = jg4Z0Io9.zDWsfFRp.getEnabledAccessibilityServiceList(-1);
    }

    public static /* synthetic */ boolean u4hrVG5i(Jg4Z0Io9 jg4Z0Io9, int i10, int i11, Integer num, List list, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        if ((i12 & 8) != 0) {
            list = null;
        }
        return jg4Z0Io9.cNOKsX(i10, i11, num, list);
    }

    public static final boolean yRhi0ouT(androidx.compose.ui.semantics.GU39Hcg gU39Hcg) {
        if (((Number) gU39Hcg.eLbhX59K().invoke()).floatValue() <= 0.0f || gU39Hcg.aXYSYCVY()) {
            return ((Number) gU39Hcg.eLbhX59K().invoke()).floatValue() < ((Number) gU39Hcg.eszJ2B0a().invoke()).floatValue() && gU39Hcg.aXYSYCVY();
        }
        return true;
    }

    public final void aB0u11(int i10, int i11, String str) {
        AccessibilityEvent accessibilityEventZ3luKc = z3luKc(asrpyB(i10), 32);
        accessibilityEventZ3luKc.setContentChangeTypes(i11);
        if (str != null) {
            accessibilityEventZ3luKc.getText().add(str);
        }
        pIeOLUO0(accessibilityEventZ3luKc);
    }

    public final int aNB31q(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        return (jqavhSMxPLer.dUI84(gyx10a.zDWsfFRp()) || !sFMiYa.sMxPLer().dUI84(gyx10a.gA0EO())) ? this.rtsRj : androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(((androidx.compose.ui.text.Kuh1mAB7) sFMiYa.sMxPLer().yxejkub(gyx10a.gA0EO())).jAM6dcNA());
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0326  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ajI4U(int i10, n61oxo9k.LksRT6 lksRT6, androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        View viewDUI84;
        boolean z10;
        boolean zBooleanValue;
        boolean z11 = true;
        lksRT6.cNOKsX("android.view.View");
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        if (jqavhSMxPLer.dUI84(gyx10a.dUI84())) {
            lksRT6.cNOKsX("android.widget.EditText");
        }
        if (sFMiYa.sMxPLer().dUI84(gyx10a.jdF33N())) {
            lksRT6.cNOKsX("android.widget.TextView");
        }
        androidx.compose.ui.semantics.W7Cnq5 w7Cnq5 = (androidx.compose.ui.semantics.W7Cnq5) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.eImdmIyv());
        if (w7Cnq5 != null) {
            w7Cnq5.uYRSwDm();
            if (sFMiYa.c1pvtY() || sFMiYa.oyaOvpOs().isEmpty()) {
                androidx.compose.ui.semantics.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY;
                if (androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), mY3jR.dUI84())) {
                    lksRT6.k85yoboL(this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.tab));
                } else if (androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), mY3jR.osx7Pl0E())) {
                    lksRT6.k85yoboL(this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.switch_role));
                } else {
                    String strOZ7qYn = GAJbYy.oZ7qYn(w7Cnq5.uYRSwDm());
                    if (!androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), mY3jR.zDWsfFRp()) || sFMiYa.eTQUrp() || sFMiYa.sMxPLer().eImdmIyv()) {
                        lksRT6.cNOKsX(strOZ7qYn);
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        lksRT6.tV9jQB5(this.eszJ2B0a.getContext().getPackageName());
        lksRT6.bJd1xA(GAJbYy.osx7Pl0E(sFMiYa));
        List listOyaOvpOs = sFMiYa.oyaOvpOs();
        int size = listOyaOvpOs.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.semantics.SFMiYa sFMiYa2 = (androidx.compose.ui.semantics.SFMiYa) listOyaOvpOs.get(i11);
            if (fIz14cTt().eszJ2B0a(sFMiYa2.yxejkub())) {
                AndroidViewHolder androidViewHolder = this.eszJ2B0a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(sFMiYa2.rJCQt16());
                if (sFMiYa2.yxejkub() != -1) {
                    if (androidViewHolder != null) {
                        lksRT6.eLbhX59K(androidViewHolder);
                    } else {
                        lksRT6.zDWsfFRp(this.eszJ2B0a, sFMiYa2.yxejkub());
                    }
                }
            }
        }
        if (i10 == this.q1ORKN) {
            lksRT6.iQPti(true);
            lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.q1ORKN);
        } else {
            lksRT6.iQPti(false);
            lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.qLLw0g);
        }
        o2Yc6s8(sFMiYa, lksRT6);
        gGesuy64(sFMiYa, lksRT6);
        pfHToxF(sFMiYa, lksRT6);
        jwHWK(sFMiYa, lksRT6);
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer2 = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a2 = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        joef5.MY3jR mY3jR2 = (joef5.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer2, gyx10a2.z3luKc());
        if (mY3jR2 != null) {
            if (mY3jR2 == joef5.MY3jR.On) {
                lksRT6.pIeOLUO0(true);
            } else if (mY3jR2 == joef5.MY3jR.Off) {
                lksRT6.pIeOLUO0(false);
            }
            Unit unit2 = Unit.INSTANCE;
        }
        Boolean bool = (Boolean) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a2.eTQUrp());
        if (bool != null) {
            boolean zBooleanValue2 = bool.booleanValue();
            if (w7Cnq5 == null ? false : androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.dUI84())) {
                lksRT6.yeAakhkZ(zBooleanValue2);
            } else {
                lksRT6.pIeOLUO0(zBooleanValue2);
            }
            Unit unit3 = Unit.INSTANCE;
        }
        if (!sFMiYa.sMxPLer().eImdmIyv() || sFMiYa.oyaOvpOs().isEmpty()) {
            List list = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a2.zDWsfFRp());
            lksRT6.pv6OM(list != null ? (String) CollectionsKt.firstOrNull(list) : null);
        }
        String str = (String) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a2.wtGiK9b());
        if (str != null) {
            androidx.compose.ui.semantics.SFMiYa sFMiYaJAM6dcNA = sFMiYa;
            while (true) {
                if (sFMiYaJAM6dcNA == null) {
                    zBooleanValue = false;
                    break;
                }
                androidx.compose.ui.semantics.JQAVH jqavhSMxPLer3 = sFMiYaJAM6dcNA.sMxPLer();
                androidx.compose.ui.semantics.NUIvmoc nUIvmoc = androidx.compose.ui.semantics.NUIvmoc.eszJ2B0a;
                if (jqavhSMxPLer3.dUI84(nUIvmoc.eszJ2B0a())) {
                    zBooleanValue = ((Boolean) sFMiYaJAM6dcNA.sMxPLer().yxejkub(nUIvmoc.eszJ2B0a())).booleanValue();
                    break;
                }
                sFMiYaJAM6dcNA = sFMiYaJAM6dcNA.jAM6dcNA();
            }
            if (zBooleanValue) {
                lksRT6.r1Qlf(str);
            }
        }
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer4 = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a3 = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        if (((Unit) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer4, gyx10a3.zPJpxWz())) != null) {
            lksRT6.o2Yc6s8(true);
            Unit unit4 = Unit.INSTANCE;
        }
        lksRT6.rxiMtKDl(sFMiYa.sMxPLer().dUI84(gyx10a3.sMxPLer()));
        lksRT6.oG3PNj(sFMiYa.sMxPLer().dUI84(gyx10a3.mTWLV()));
        Integer num = (Integer) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a3.n84TFkA9());
        lksRT6.h50zL1N(num != null ? num.intValue() : -1);
        lksRT6.gGesuy64(LksRT6.rjljd6i(sFMiYa));
        lksRT6.r5PETn(sFMiYa.sMxPLer().dUI84(gyx10a3.rjljd6i()));
        if (lksRT6.jNLC3lHE()) {
            lksRT6.pfHToxF(((Boolean) sFMiYa.sMxPLer().yxejkub(gyx10a3.rjljd6i())).booleanValue());
            if (lksRT6.kOOHmYh()) {
                lksRT6.eszJ2B0a(2);
            } else {
                lksRT6.eszJ2B0a(1);
            }
        }
        lksRT6.iQJlO(LksRT6.uTIfLNK0(sFMiYa));
        androidx.compose.ui.semantics.N1vNRFSd n1vNRFSd = (androidx.compose.ui.semantics.N1vNRFSd) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a3.oyaOvpOs());
        if (n1vNRFSd != null) {
            int iRjljd6i = n1vNRFSd.rjljd6i();
            androidx.compose.ui.semantics.N1vNRFSd.MY3jR mY3jR3 = androidx.compose.ui.semantics.N1vNRFSd.aXYSYCVY;
            lksRT6.rD35B((androidx.compose.ui.semantics.N1vNRFSd.osx7Pl0E(iRjljd6i, mY3jR3.aXYSYCVY()) || !androidx.compose.ui.semantics.N1vNRFSd.osx7Pl0E(iRjljd6i, mY3jR3.eszJ2B0a())) ? 1 : 2);
            Unit unit5 = Unit.INSTANCE;
        }
        lksRT6.u4hrVG5i(false);
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer5 = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.HicDZW hicDZW = androidx.compose.ui.semantics.HicDZW.eszJ2B0a;
        androidx.compose.ui.semantics.MY3jR mY3jR4 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer5, hicDZW.qLLw0g());
        if (mY3jR4 != null) {
            boolean zAreEqual = Intrinsics.areEqual(androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a3.eTQUrp()), Boolean.TRUE);
            androidx.compose.ui.semantics.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY;
            if (w7Cnq5 == null ? false : androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), mY3jR5.dUI84())) {
                z10 = true;
            } else if (w7Cnq5 == null ? false : androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), mY3jR5.ivfTYNl())) {
                z10 = true;
            } else {
                z10 = false;
            }
            lksRT6.u4hrVG5i(!z10 || (z10 && !zAreEqual));
            if (LksRT6.rjljd6i(sFMiYa) && lksRT6.hOK23P5()) {
                lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(16, mY3jR4.aXYSYCVY()));
            }
            Unit unit6 = Unit.INSTANCE;
        }
        lksRT6.pwNLHN6(false);
        androidx.compose.ui.semantics.MY3jR mY3jR6 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.uTIfLNK0());
        if (mY3jR6 != null) {
            lksRT6.pwNLHN6(true);
            if (LksRT6.rjljd6i(sFMiYa)) {
                lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(32, mY3jR6.aXYSYCVY()));
            }
            Unit unit7 = Unit.INSTANCE;
        }
        androidx.compose.ui.semantics.MY3jR mY3jR7 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.eLbhX59K());
        if (mY3jR7 != null) {
            lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE, mY3jR7.aXYSYCVY()));
            Unit unit8 = Unit.INSTANCE;
        }
        if (LksRT6.rjljd6i(sFMiYa)) {
            androidx.compose.ui.semantics.MY3jR mY3jR8 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.eImdmIyv());
            if (mY3jR8 != null) {
                lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(2097152, mY3jR8.aXYSYCVY()));
                Unit unit9 = Unit.INSTANCE;
            }
            androidx.compose.ui.semantics.MY3jR mY3jR9 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.q1ORKN());
            if (mY3jR9 != null) {
                lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(R.id.accessibilityActionImeEnter, mY3jR9.aXYSYCVY()));
                Unit unit10 = Unit.INSTANCE;
            }
            androidx.compose.ui.semantics.MY3jR mY3jR10 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.ivfTYNl());
            if (mY3jR10 != null) {
                lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(65536, mY3jR10.aXYSYCVY()));
                Unit unit11 = Unit.INSTANCE;
            }
            androidx.compose.ui.semantics.MY3jR mY3jR11 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.jAM6dcNA());
            if (mY3jR11 != null) {
                if (lksRT6.kOOHmYh() && this.eszJ2B0a.getClipboardManager().eszJ2B0a()) {
                    lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE, mY3jR11.aXYSYCVY()));
                }
                Unit unit12 = Unit.INSTANCE;
            }
        }
        String strJNLC3lHE = jNLC3lHE(sFMiYa);
        if (!(strJNLC3lHE == null || strJNLC3lHE.length() == 0)) {
            lksRT6.e0iijGfH(aNB31q(sFMiYa), ydGaB1bU(sFMiYa));
            androidx.compose.ui.semantics.MY3jR mY3jR12 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.c1pvtY());
            lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(131072, mY3jR12 != null ? mY3jR12.aXYSYCVY() : null));
            lksRT6.eszJ2B0a(256);
            lksRT6.eszJ2B0a(ConstantsKt.MINIMUM_BLOCK_SIZE);
            lksRT6.xAepMXB(11);
            List list2 = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a3.zDWsfFRp());
            if ((list2 == null || list2.isEmpty()) && sFMiYa.sMxPLer().dUI84(hicDZW.rjljd6i()) && !LksRT6.zPJpxWz(sFMiYa)) {
                lksRT6.xAepMXB(lksRT6.jdF33N() | 20);
            }
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 26) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("androidx.compose.ui.semantics.id");
            CharSequence charSequenceD3penA = lksRT6.d3penA();
            if (!(charSequenceD3penA == null || charSequenceD3penA.length() == 0) && sFMiYa.sMxPLer().dUI84(hicDZW.rjljd6i())) {
                arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
            }
            if (sFMiYa.sMxPLer().dUI84(gyx10a3.wtGiK9b())) {
                arrayList.add("androidx.compose.ui.semantics.testTag");
            }
            lksRT6.rCZ0V(arrayList);
        }
        androidx.compose.ui.semantics.XbU7b xbU7b = (androidx.compose.ui.semantics.XbU7b) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a3.c1pvtY());
        if (xbU7b != null) {
            if (sFMiYa.sMxPLer().dUI84(hicDZW.sMxPLer())) {
                lksRT6.cNOKsX("android.widget.SeekBar");
            } else {
                lksRT6.cNOKsX("android.widget.ProgressBar");
            }
            if (xbU7b != androidx.compose.ui.semantics.XbU7b.zDWsfFRp.eszJ2B0a()) {
                lksRT6.jQ1un5PA(n61oxo9k.LksRT6.GU39Hcg.eszJ2B0a(1, ((Number) xbU7b.eLbhX59K().getStart()).floatValue(), ((Number) xbU7b.eLbhX59K().getEndInclusive()).floatValue(), xbU7b.aXYSYCVY()));
            }
            if (sFMiYa.sMxPLer().dUI84(hicDZW.sMxPLer()) && LksRT6.rjljd6i(sFMiYa)) {
                if (xbU7b.aXYSYCVY() < RangesKt.coerceAtLeast(((Number) xbU7b.eLbhX59K().getEndInclusive()).floatValue(), ((Number) xbU7b.eLbhX59K().getStart()).floatValue())) {
                    lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.rJCQt16);
                }
                if (xbU7b.aXYSYCVY() > RangesKt.coerceAtMost(((Number) xbU7b.eLbhX59K().getStart()).floatValue(), ((Number) xbU7b.eLbhX59K().getEndInclusive()).floatValue())) {
                    lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.jAM6dcNA);
                }
            }
        }
        AAnYcst.eszJ2B0a(lksRT6, sFMiYa);
        marire.MY3jR.zDWsfFRp(sFMiYa, lksRT6);
        marire.MY3jR.ivfTYNl(sFMiYa, lksRT6);
        androidx.compose.ui.semantics.GU39Hcg gU39Hcg = (androidx.compose.ui.semantics.GU39Hcg) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a3.qLLw0g());
        androidx.compose.ui.semantics.MY3jR mY3jR13 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.oyaOvpOs());
        if (gU39Hcg != null && mY3jR13 != null) {
            if (!marire.MY3jR.aXYSYCVY(sFMiYa)) {
                lksRT6.cNOKsX("android.widget.HorizontalScrollView");
            }
            if (((Number) gU39Hcg.eszJ2B0a().invoke()).floatValue() > 0.0f) {
                lksRT6.ixFdeR(true);
            }
            if (LksRT6.rjljd6i(sFMiYa)) {
                if (iQPti(gU39Hcg)) {
                    lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.rJCQt16);
                    lksRT6.aXYSYCVY(!LksRT6.q1ORKN(sFMiYa) ? n61oxo9k.LksRT6.MY3jR.fk0tr : n61oxo9k.LksRT6.MY3jR.jdF33N);
                }
                if (yRhi0ouT(gU39Hcg)) {
                    lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.jAM6dcNA);
                    lksRT6.aXYSYCVY(!LksRT6.q1ORKN(sFMiYa) ? n61oxo9k.LksRT6.MY3jR.jdF33N : n61oxo9k.LksRT6.MY3jR.fk0tr);
                }
            }
        }
        androidx.compose.ui.semantics.GU39Hcg gU39Hcg2 = (androidx.compose.ui.semantics.GU39Hcg) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a3.ceTXybVl());
        if (gU39Hcg2 != null && mY3jR13 != null) {
            if (!marire.MY3jR.aXYSYCVY(sFMiYa)) {
                lksRT6.cNOKsX("android.widget.ScrollView");
            }
            if (((Number) gU39Hcg2.eszJ2B0a().invoke()).floatValue() > 0.0f) {
                lksRT6.ixFdeR(true);
            }
            if (LksRT6.rjljd6i(sFMiYa)) {
                if (iQPti(gU39Hcg2)) {
                    lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.rJCQt16);
                    lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.gA0EO);
                }
                if (yRhi0ouT(gU39Hcg2)) {
                    lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.jAM6dcNA);
                    lksRT6.aXYSYCVY(n61oxo9k.LksRT6.MY3jR.wtGiK9b);
                }
            }
        }
        if (i12 >= 29) {
            RFQ3AA8.eszJ2B0a(lksRT6, sFMiYa);
        }
        lksRT6.sxIF4R1((CharSequence) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a3.bsO5Vo()));
        if (LksRT6.rjljd6i(sFMiYa)) {
            androidx.compose.ui.semantics.MY3jR mY3jR14 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.dUI84());
            if (mY3jR14 != null) {
                lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(262144, mY3jR14.aXYSYCVY()));
                Unit unit13 = Unit.INSTANCE;
            }
            androidx.compose.ui.semantics.MY3jR mY3jR15 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.aXYSYCVY());
            if (mY3jR15 != null) {
                lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(524288, mY3jR15.aXYSYCVY()));
                Unit unit14 = Unit.INSTANCE;
            }
            androidx.compose.ui.semantics.MY3jR mY3jR16 = (androidx.compose.ui.semantics.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), hicDZW.osx7Pl0E());
            if (mY3jR16 != null) {
                lksRT6.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(1048576, mY3jR16.aXYSYCVY()));
                Unit unit15 = Unit.INSTANCE;
            }
            if (sFMiYa.sMxPLer().dUI84(hicDZW.zDWsfFRp())) {
                List list3 = (List) sFMiYa.sMxPLer().yxejkub(hicDZW.zDWsfFRp());
                int size2 = list3.size();
                androidx.collection.VVpVRy vVpVRy = ydGaB1bU;
                if (size2 >= vVpVRy.aXYSYCVY()) {
                    throw new IllegalStateException("Can't have more than " + vVpVRy.aXYSYCVY() + " custom actions for one widget");
                }
                androidx.collection.AL02fFI aL02fFI = new androidx.collection.AL02fFI(0, 1, null);
                androidx.collection.Qq2TyU2J qq2TyU2JAXYSYCVY = androidx.collection.O0DWnU.aXYSYCVY();
                if (this.jAM6dcNA.zDWsfFRp(i10)) {
                    androidx.collection.Qq2TyU2J qq2TyU2J = (androidx.collection.Qq2TyU2J) this.jAM6dcNA.ivfTYNl(i10);
                    androidx.collection.PGzD6265 pGzD6265 = new androidx.collection.PGzD6265(0, 1, null);
                    int[] iArr = vVpVRy.eszJ2B0a;
                    int i13 = vVpVRy.aXYSYCVY;
                    int i14 = 0;
                    while (i14 < i13) {
                        pGzD6265.oZ7qYn(iArr[i14]);
                        i14++;
                        z11 = z11;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    if (list3.size() > 0) {
                        android.support.v4.media.MY3jR.eszJ2B0a(list3.get(0));
                        Intrinsics.checkNotNull(qq2TyU2J);
                        throw null;
                    }
                    if (arrayList2.size() > 0) {
                        android.support.v4.media.MY3jR.eszJ2B0a(arrayList2.get(0));
                        pGzD6265.eszJ2B0a(0);
                        throw null;
                    }
                } else if (list3.size() > 0) {
                    android.support.v4.media.MY3jR.eszJ2B0a(list3.get(0));
                    vVpVRy.eszJ2B0a(0);
                    throw null;
                }
                this.rJCQt16.uYRSwDm(i10, aL02fFI);
                this.jAM6dcNA.uYRSwDm(i10, qq2TyU2JAXYSYCVY);
            }
        }
        lksRT6.pjLCAo(baBvqf(sFMiYa));
        int iIvfTYNl = this.eTQUrp.ivfTYNl(i10, -1);
        if (iIvfTYNl != -1) {
            View viewDUI85 = GAJbYy.dUI84(this.eszJ2B0a.getAndroidViewsHandler$ui_release(), iIvfTYNl);
            if (viewDUI85 != null) {
                lksRT6.kuaYnerb(viewDUI85);
            } else {
                lksRT6.k3b39g5(this.eszJ2B0a, iIvfTYNl);
            }
            mK94T(i10, lksRT6, this.wtGiK9b, null);
        }
        int iIvfTYNl2 = this.nyeBEo.ivfTYNl(i10, -1);
        if (iIvfTYNl2 == -1 || (viewDUI84 = GAJbYy.dUI84(this.eszJ2B0a.getAndroidViewsHandler$ui_release(), iIvfTYNl2)) == null) {
            return;
        }
        lksRT6.fJF5ikJ(viewDUI84);
        mK94T(i10, lksRT6, this.jdF33N, null);
    }

    public final AndroidComposeView akPTh9t() {
        return this.eszJ2B0a;
    }

    public final int asrpyB(int i10) {
        if (i10 == this.eszJ2B0a.getSemanticsOwner().eszJ2B0a().yxejkub()) {
            return -1;
        }
        return i10;
    }

    public final List bJd1xA(boolean z10, ArrayList arrayList, androidx.collection.AliKj1I aliKj1I) {
        ArrayList arrayList2 = new ArrayList();
        int lastIndex = CollectionsKt.getLastIndex(arrayList);
        int size = 0;
        if (lastIndex >= 0) {
            int i10 = 0;
            while (true) {
                androidx.compose.ui.semantics.SFMiYa sFMiYa = (androidx.compose.ui.semantics.SFMiYa) arrayList.get(i10);
                if (i10 == 0 || !rD35B(arrayList2, sFMiYa)) {
                    arrayList2.add(new Pair(sFMiYa.zPJpxWz(), CollectionsKt.mutableListOf(sFMiYa)));
                }
                if (i10 == lastIndex) {
                    break;
                }
                i10++;
            }
        }
        CollectionsKt.sortWith(arrayList2, HicDZW.njNibPNp);
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            Pair pair = (Pair) arrayList2.get(i11);
            CollectionsKt.sortWith((List) pair.getSecond(), new H8UuVVi(new XR9Xco(z10 ? GU39Hcg.njNibPNp : XbU7b.njNibPNp, androidx.compose.ui.node.EY5bX.xDFeab8G.aXYSYCVY())));
            arrayList3.addAll((Collection) pair.getSecond());
        }
        final NUIvmoc nUIvmoc = NUIvmoc.INSTANCE;
        CollectionsKt.sortWith(arrayList3, new Comparator() { // from class: androidx.compose.ui.platform.NUIvmoc
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Jg4Z0Io9.oZuW0(nUIvmoc, obj, obj2);
            }
        });
        while (size <= CollectionsKt.getLastIndex(arrayList3)) {
            List list = (List) aliKj1I.eLbhX59K(((androidx.compose.ui.semantics.SFMiYa) arrayList3.get(size)).yxejkub());
            if (list != null) {
                if (baBvqf((androidx.compose.ui.semantics.SFMiYa) arrayList3.get(size))) {
                    size++;
                } else {
                    arrayList3.remove(size);
                }
                arrayList3.addAll(size, list);
                size += list.size();
            } else {
                size++;
            }
        }
        return arrayList3;
    }

    public final boolean baBvqf(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        List list = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.zDWsfFRp());
        return sFMiYa.sMxPLer().eImdmIyv() || (sFMiYa.eTQUrp() && ((list != null ? (String) CollectionsKt.firstOrNull(list) : null) != null || bzHsCEa(sFMiYa) != null || gOqrBax(sFMiYa) != null || yiLiUsMh(sFMiYa)));
    }

    public final androidx.compose.ui.text.LNd998w bzHsCEa(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.text.LNd998w lNd998wWZvYQ = wZvYQ(sFMiYa.sMxPLer());
        List list = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.jdF33N());
        return lNd998wWZvYQ == null ? list != null ? (androidx.compose.ui.text.LNd998w) CollectionsKt.firstOrNull(list) : null : lNd998wWZvYQ;
    }

    public final boolean cNOKsX(int i10, int i11, Integer num, List list) {
        if (i10 == Integer.MIN_VALUE || !pXVfQS()) {
            return false;
        }
        AccessibilityEvent accessibilityEventZ3luKc = z3luKc(i10, i11);
        if (num != null) {
            accessibilityEventZ3luKc.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventZ3luKc.setContentDescription(bz1me5.MY3jR.ivfTYNl(list, ",", null, null, 0, null, null, 62, null));
        }
        Trace.beginSection("sendEvent");
        try {
            return pIeOLUO0(accessibilityEventZ3luKc);
        } finally {
            Trace.endSection();
        }
    }

    public final void cSo0B() {
        this.eTQUrp.rjljd6i();
        this.nyeBEo.rjljd6i();
        LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) fIz14cTt().eLbhX59K(-1);
        androidx.compose.ui.semantics.SFMiYa sFMiYaAXYSYCVY = lV4CzgpJ != null ? lV4CzgpJ.aXYSYCVY() : null;
        Intrinsics.checkNotNull(sFMiYaAXYSYCVY);
        List listPwNLHN6 = pwNLHN6(LksRT6.q1ORKN(sFMiYaAXYSYCVY), CollectionsKt.mutableListOf(sFMiYaAXYSYCVY));
        int lastIndex = CollectionsKt.getLastIndex(listPwNLHN6);
        int i10 = 1;
        if (1 > lastIndex) {
            return;
        }
        while (true) {
            int iYxejkub = ((androidx.compose.ui.semantics.SFMiYa) listPwNLHN6.get(i10 - 1)).yxejkub();
            int iYxejkub2 = ((androidx.compose.ui.semantics.SFMiYa) listPwNLHN6.get(i10)).yxejkub();
            this.eTQUrp.rJCQt16(iYxejkub, iYxejkub2);
            this.nyeBEo.rJCQt16(iYxejkub2, iYxejkub);
            if (i10 == lastIndex) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final String ceTXybVl(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.semantics.JQAVH jqavhUYRSwDm = sFMiYa.eszJ2B0a().uYRSwDm();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        Collection collection = (Collection) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhUYRSwDm, gyx10a.zDWsfFRp());
        if (collection != null && !collection.isEmpty()) {
            return null;
        }
        Collection collection2 = (Collection) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhUYRSwDm, gyx10a.jdF33N());
        if (collection2 != null && !collection2.isEmpty()) {
            return null;
        }
        CharSequence charSequence = (CharSequence) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhUYRSwDm, gyx10a.dUI84());
        if (charSequence == null || charSequence.length() == 0) {
            return this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.state_empty);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0194 -> B:95:0x0195). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:95:0x0195
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final boolean cn2fu(int r19, int r20, android.os.Bundle r21) {
        /*
            Method dump skipped, instruction units count: 1854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.Jg4Z0Io9.cn2fu(int, int, android.os.Bundle):boolean");
    }

    public final AccessibilityEvent d3penA(int i10, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventZ3luKc = z3luKc(i10, 8192);
        if (num != null) {
            accessibilityEventZ3luKc.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventZ3luKc.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventZ3luKc.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventZ3luKc.getText().add(charSequence);
        }
        return accessibilityEventZ3luKc;
    }

    public final boolean dhljW(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        return !jqavhSMxPLer.dUI84(gyx10a.zDWsfFRp()) && sFMiYa.sMxPLer().dUI84(gyx10a.dUI84());
    }

    public final Rect eTQUrp(LV4CzgpJ lV4CzgpJ) {
        Rect rectEszJ2B0a = lV4CzgpJ.eszJ2B0a();
        long jEImdmIyv = this.eszJ2B0a.eImdmIyv(fu36n3.GU39Hcg.eszJ2B0a(rectEszJ2B0a.left, rectEszJ2B0a.top));
        long jEImdmIyv2 = this.eszJ2B0a.eImdmIyv(fu36n3.GU39Hcg.eszJ2B0a(rectEszJ2B0a.right, rectEszJ2B0a.bottom));
        return new Rect((int) Math.floor(fu36n3.W7Cnq5.uTIfLNK0(jEImdmIyv)), (int) Math.floor(fu36n3.W7Cnq5.uYRSwDm(jEImdmIyv)), (int) Math.ceil(fu36n3.W7Cnq5.uTIfLNK0(jEImdmIyv2)), (int) Math.ceil(fu36n3.W7Cnq5.uYRSwDm(jEImdmIyv2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n61oxo9k.LksRT6 egsKh(int i10) {
        androidx.lifecycle.RkdvoZ rkdvoZEszJ2B0a;
        androidx.lifecycle.VI3TfJlk lifecycle;
        AndroidComposeView.AAnYcst viewTreeOwners = this.eszJ2B0a.getViewTreeOwners();
        if (((viewTreeOwners == null || (rkdvoZEszJ2B0a = viewTreeOwners.eszJ2B0a()) == null || (lifecycle = rkdvoZEszJ2B0a.getLifecycle()) == null) ? null : lifecycle.aXYSYCVY()) == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            return null;
        }
        n61oxo9k.LksRT6 lksRT6GbFHS2 = n61oxo9k.LksRT6.gbFHS2();
        LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) fIz14cTt().eLbhX59K(i10);
        if (lV4CzgpJ == null) {
            return null;
        }
        androidx.compose.ui.semantics.SFMiYa sFMiYaAXYSYCVY = lV4CzgpJ.aXYSYCVY();
        if (i10 == -1) {
            ViewParent parentForAccessibility = this.eszJ2B0a.getParentForAccessibility();
            lksRT6GbFHS2.hFmLjv(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
        } else {
            androidx.compose.ui.semantics.SFMiYa sFMiYaJAM6dcNA = sFMiYaAXYSYCVY.jAM6dcNA();
            Integer numValueOf = sFMiYaJAM6dcNA != null ? Integer.valueOf(sFMiYaJAM6dcNA.yxejkub()) : null;
            if (numValueOf == null) {
                hery3p.MY3jR.eLbhX59K("semanticsNode " + i10 + " has null parent");
                throw new KotlinNothingValueException();
            }
            int iIntValue = numValueOf.intValue();
            lksRT6GbFHS2.elpzZmY(this.eszJ2B0a, iIntValue != this.eszJ2B0a.getSemanticsOwner().eszJ2B0a().yxejkub() ? iIntValue : -1);
        }
        lksRT6GbFHS2.g6RGH0(this.eszJ2B0a, i10);
        lksRT6GbFHS2.ax4dV(eTQUrp(lV4CzgpJ));
        ajI4U(i10, lksRT6GbFHS2, sFMiYaAXYSYCVY);
        return lksRT6GbFHS2;
    }

    public final void elpzZmY(int i10) {
        int i11 = this.aXYSYCVY;
        if (i11 == i10) {
            return;
        }
        this.aXYSYCVY = i10;
        u4hrVG5i(this, i10, 128, null, null, 12, null);
        u4hrVG5i(this, i11, 256, null, null, 12, null);
    }

    public final boolean f4bPf(MotionEvent motionEvent) {
        if (!zlPyDfl()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iOqgjooY = oqgjooY(motionEvent.getX(), motionEvent.getY());
            boolean zDispatchGenericMotionEvent = this.eszJ2B0a.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
            elpzZmY(iOqgjooY);
            if (iOqgjooY == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.aXYSYCVY == Integer.MIN_VALUE) {
            return this.eszJ2B0a.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
        }
        elpzZmY(Integer.MIN_VALUE);
        return true;
    }

    public final androidx.collection.U080F fIz14cTt() {
        if (this.sMxPLer) {
            this.sMxPLer = false;
            this.eImdmIyv = GAJbYy.aXYSYCVY(this.eszJ2B0a.getSemanticsOwner());
            if (pXVfQS()) {
                cSo0B();
            }
        }
        return this.eImdmIyv;
    }

    public final boolean fk0tr(int i10) {
        if (!htsFy(i10)) {
            return false;
        }
        this.q1ORKN = Integer.MIN_VALUE;
        this.uTIfLNK0 = null;
        this.eszJ2B0a.invalidate();
        u4hrVG5i(this, i10, 65536, null, null, 12, null);
        return true;
    }

    public final void gA0EO() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (pXVfQS()) {
                k1RnCK1W(this.eszJ2B0a.getSemanticsOwner().eszJ2B0a(), this.z3luKc);
            }
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                pv6OM(fIz14cTt());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    rxiMtKDl();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    public final void gGesuy64(androidx.compose.ui.semantics.SFMiYa sFMiYa, n61oxo9k.LksRT6 lksRT6) {
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        if (jqavhSMxPLer.dUI84(gyx10a.oZ7qYn())) {
            lksRT6.nZaGFW(true);
            lksRT6.jwHWK((CharSequence) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.oZ7qYn()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String gOqrBax(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        Object objEszJ2B0a = androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, gyx10a.nyeBEo());
        joef5.MY3jR mY3jR = (joef5.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.z3luKc());
        androidx.compose.ui.semantics.W7Cnq5 w7Cnq5 = (androidx.compose.ui.semantics.W7Cnq5) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.eImdmIyv());
        int iCoerceIn = 0;
        if (mY3jR != null) {
            int i10 = JQAVH.eszJ2B0a[mY3jR.ordinal()];
            if (i10 == 1) {
                if ((w7Cnq5 == null ? false : androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.osx7Pl0E())) && objEszJ2B0a == null) {
                    objEszJ2B0a = this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.state_on);
                }
            } else if (i10 == 2) {
                if ((w7Cnq5 == null ? false : androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.osx7Pl0E())) && objEszJ2B0a == null) {
                    objEszJ2B0a = this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.state_off);
                }
            } else if (i10 == 3 && objEszJ2B0a == null) {
                objEszJ2B0a = this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.indeterminate);
            }
        }
        Boolean bool = (Boolean) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.eTQUrp());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(w7Cnq5 == null ? false : androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.dUI84())) && objEszJ2B0a == null) {
                objEszJ2B0a = zBooleanValue ? this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.selected) : this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.not_selected);
            }
        }
        androidx.compose.ui.semantics.XbU7b xbU7b = (androidx.compose.ui.semantics.XbU7b) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.c1pvtY());
        if (xbU7b != null) {
            if (xbU7b != androidx.compose.ui.semantics.XbU7b.zDWsfFRp.eszJ2B0a()) {
                if (objEszJ2B0a == null) {
                    ClosedFloatingPointRange closedFloatingPointRangeELbhX59K = xbU7b.eLbhX59K();
                    float fAXYSYCVY = ((((Number) closedFloatingPointRangeELbhX59K.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRangeELbhX59K.getStart()).floatValue()) > 0.0f ? 1 : ((((Number) closedFloatingPointRangeELbhX59K.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRangeELbhX59K.getStart()).floatValue()) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (xbU7b.aXYSYCVY() - ((Number) closedFloatingPointRangeELbhX59K.getStart()).floatValue()) / (((Number) closedFloatingPointRangeELbhX59K.getEndInclusive()).floatValue() - ((Number) closedFloatingPointRangeELbhX59K.getStart()).floatValue());
                    if (fAXYSYCVY < 0.0f) {
                        fAXYSYCVY = 0.0f;
                    }
                    if (fAXYSYCVY > 1.0f) {
                        fAXYSYCVY = 1.0f;
                    }
                    if (!(fAXYSYCVY == 0.0f)) {
                        iCoerceIn = (fAXYSYCVY == 1.0f ? 1 : 0) != 0 ? 100 : RangesKt.coerceIn(Math.round(fAXYSYCVY * 100), 1, 99);
                    }
                    objEszJ2B0a = this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.template_percent, Integer.valueOf(iCoerceIn));
                }
            } else if (objEszJ2B0a == null) {
                objEszJ2B0a = this.eszJ2B0a.getContext().getResources().getString(androidx.compose.ui.U080F.in_progress);
            }
        }
        if (sFMiYa.sMxPLer().dUI84(gyx10a.dUI84())) {
            objEszJ2B0a = ceTXybVl(sFMiYa);
        }
        return (String) objEszJ2B0a;
    }

    public final void gbFHS2(androidx.compose.ui.node.EY5bX eY5bX) {
        this.sMxPLer = true;
        if (pXVfQS()) {
            oFBLnx7(eY5bX);
        }
    }

    @Override // androidx.core.view.MY3jR
    public n61oxo9k.RkdvoZ getAccessibilityNodeProvider(View view) {
        return this.qLLw0g;
    }

    public final RectF h50zL1N(androidx.compose.ui.semantics.SFMiYa sFMiYa, fu36n3.HicDZW hicDZW) {
        if (sFMiYa == null) {
            return null;
        }
        fu36n3.HicDZW hicDZWOyaOvpOs = hicDZW.oyaOvpOs(sFMiYa.rtsRj());
        fu36n3.HicDZW hicDZWRjljd6i = sFMiYa.rjljd6i();
        fu36n3.HicDZW hicDZWMTWLV = hicDZWOyaOvpOs.jAM6dcNA(hicDZWRjljd6i) ? hicDZWOyaOvpOs.mTWLV(hicDZWRjljd6i) : null;
        if (hicDZWMTWLV == null) {
            return null;
        }
        long jEImdmIyv = this.eszJ2B0a.eImdmIyv(fu36n3.GU39Hcg.eszJ2B0a(hicDZWMTWLV.rjljd6i(), hicDZWMTWLV.q1ORKN()));
        long jEImdmIyv2 = this.eszJ2B0a.eImdmIyv(fu36n3.GU39Hcg.eszJ2B0a(hicDZWMTWLV.zPJpxWz(), hicDZWMTWLV.ivfTYNl()));
        return new RectF(fu36n3.W7Cnq5.uTIfLNK0(jEImdmIyv), fu36n3.W7Cnq5.uYRSwDm(jEImdmIyv), fu36n3.W7Cnq5.uTIfLNK0(jEImdmIyv2), fu36n3.W7Cnq5.uYRSwDm(jEImdmIyv2));
    }

    public final CharSequence hFmLjv(CharSequence charSequence, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (charSequence == null || charSequence.length() == 0 || charSequence.length() <= i10) {
            return charSequence;
        }
        int i11 = i10 - 1;
        if (Character.isHighSurrogate(charSequence.charAt(i11)) && Character.isLowSurrogate(charSequence.charAt(i10))) {
            i10 = i11;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i10);
        Intrinsics.checkNotNull(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    public final androidx.collection.IMpOqqn hOK23P5() {
        return this.eTQUrp;
    }

    public final boolean htsFy(int i10) {
        return this.q1ORKN == i10;
    }

    public final String jNLC3lHE(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.text.LNd998w lNd998w;
        if (sFMiYa == null) {
            return null;
        }
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        if (jqavhSMxPLer.dUI84(gyx10a.zDWsfFRp())) {
            return bz1me5.MY3jR.ivfTYNl((List) sFMiYa.sMxPLer().yxejkub(gyx10a.zDWsfFRp()), ",", null, null, 0, null, null, 62, null);
        }
        if (sFMiYa.sMxPLer().dUI84(gyx10a.dUI84())) {
            androidx.compose.ui.text.LNd998w lNd998wWZvYQ = wZvYQ(sFMiYa.sMxPLer());
            if (lNd998wWZvYQ != null) {
                return lNd998wWZvYQ.qLLw0g();
            }
            return null;
        }
        List list = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.jdF33N());
        if (list == null || (lNd998w = (androidx.compose.ui.text.LNd998w) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return lNd998w.qLLw0g();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    public final boolean jdF33N(androidx.collection.U080F u080f, boolean z10, int i10, long j10) {
        androidx.compose.ui.semantics.Jg4Z0Io9 jg4Z0Io9QLLw0g;
        androidx.compose.ui.semantics.GU39Hcg gU39Hcg;
        if (fu36n3.W7Cnq5.zPJpxWz(j10, fu36n3.W7Cnq5.aXYSYCVY.aXYSYCVY()) || !fu36n3.W7Cnq5.mTWLV(j10)) {
            return false;
        }
        if (z10) {
            jg4Z0Io9QLLw0g = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.ceTXybVl();
        } else {
            if (z10) {
                throw new NoWhenBranchMatchedException();
            }
            jg4Z0Io9QLLw0g = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.qLLw0g();
        }
        Object[] objArr = u080f.eLbhX59K;
        long[] jArr = u080f.eszJ2B0a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i11 = 0;
        boolean z11 = false;
        while (true) {
            long j11 = jArr[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((j11 & 255) < 128) {
                        LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) objArr[(i11 << 3) + i13];
                        if (TeLT1.ivfTYNl(lV4CzgpJ.eszJ2B0a()).aXYSYCVY(j10) && (gU39Hcg = (androidx.compose.ui.semantics.GU39Hcg) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(lV4CzgpJ.aXYSYCVY().sMxPLer(), jg4Z0Io9QLLw0g)) != null) {
                            int i14 = gU39Hcg.aXYSYCVY() ? -i10 : i10;
                            if (i10 == 0 && gU39Hcg.aXYSYCVY()) {
                                i14 = -1;
                            }
                            if (i14 < 0) {
                                if (((Number) gU39Hcg.eLbhX59K().invoke()).floatValue() > 0.0f) {
                                    z11 = true;
                                }
                            } else if (((Number) gU39Hcg.eLbhX59K().invoke()).floatValue() < ((Number) gU39Hcg.eszJ2B0a().invoke()).floatValue()) {
                                z11 = true;
                            }
                        }
                    }
                    j11 >>= 8;
                }
                if (i12 != 8) {
                    return z11;
                }
            }
            if (i11 == length) {
                return z11;
            }
            i11++;
        }
    }

    public final void jwHWK(androidx.compose.ui.semantics.SFMiYa sFMiYa, n61oxo9k.LksRT6 lksRT6) {
        lksRT6.k1RnCK1W(yiLiUsMh(sFMiYa));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0094 A[LOOP:1: B:15:0x0054->B:28:0x0094, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x0097 A[EDGE_INSN: B:42:0x0097->B:29:0x0097 BREAK  A[LOOP:1: B:15:0x0054->B:28:0x0094], SYNTHETIC] */
    public final void k1RnCK1W(androidx.compose.ui.semantics.SFMiYa sFMiYa, SiyNFU siyNFU) {
        androidx.collection.ItX6BnZf itX6BnZfAXYSYCVY = androidx.collection.NUIvmoc.aXYSYCVY();
        List listOyaOvpOs = sFMiYa.oyaOvpOs();
        int size = listOyaOvpOs.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.semantics.SFMiYa sFMiYa2 = (androidx.compose.ui.semantics.SFMiYa) listOyaOvpOs.get(i10);
            if (fIz14cTt().eszJ2B0a(sFMiYa2.yxejkub())) {
                if (!siyNFU.eszJ2B0a().eszJ2B0a(sFMiYa2.yxejkub())) {
                    oFBLnx7(sFMiYa.rJCQt16());
                    return;
                }
                itX6BnZfAXYSYCVY.osx7Pl0E(sFMiYa2.yxejkub());
            }
        }
        androidx.collection.ItX6BnZf itX6BnZfEszJ2B0a = siyNFU.eszJ2B0a();
        int[] iArr = itX6BnZfEszJ2B0a.aXYSYCVY;
        long[] jArr = itX6BnZfEszJ2B0a.eszJ2B0a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i11 != length) {
                        break;
                        break;
                    }
                    i11++;
                } else {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128 && !itX6BnZfAXYSYCVY.eszJ2B0a(iArr[(i11 << 3) + i13])) {
                            oFBLnx7(sFMiYa.rJCQt16());
                            return;
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    } else if (i11 != length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
        }
        List listOyaOvpOs2 = sFMiYa.oyaOvpOs();
        int size2 = listOyaOvpOs2.size();
        for (int i14 = 0; i14 < size2; i14++) {
            androidx.compose.ui.semantics.SFMiYa sFMiYa3 = (androidx.compose.ui.semantics.SFMiYa) listOyaOvpOs2.get(i14);
            if (fIz14cTt().eszJ2B0a(sFMiYa3.yxejkub())) {
                Object objELbhX59K = this.fk0tr.eLbhX59K(sFMiYa3.yxejkub());
                Intrinsics.checkNotNull(objELbhX59K);
                k1RnCK1W(sFMiYa3, (SiyNFU) objELbhX59K);
            }
        }
    }

    public final androidx.compose.ui.platform.XbU7b kOOHmYh(androidx.compose.ui.semantics.SFMiYa sFMiYa, int i10) {
        String strJNLC3lHE;
        androidx.compose.ui.text.QLaNltKD qLaNltKDIvfTYNl;
        if (sFMiYa == null || (strJNLC3lHE = jNLC3lHE(sFMiYa)) == null || strJNLC3lHE.length() == 0) {
            return null;
        }
        if (i10 == 1) {
            androidx.compose.ui.platform.AAnYcst aAnYcstEszJ2B0a = androidx.compose.ui.platform.AAnYcst.zDWsfFRp.eszJ2B0a(this.eszJ2B0a.getContext().getResources().getConfiguration().locale);
            aAnYcstEszJ2B0a.ivfTYNl(strJNLC3lHE);
            return aAnYcstEszJ2B0a;
        }
        if (i10 == 2) {
            androidx.compose.ui.platform.W7Cnq5 w7Cnq5EszJ2B0a = androidx.compose.ui.platform.W7Cnq5.zDWsfFRp.eszJ2B0a(this.eszJ2B0a.getContext().getResources().getConfiguration().locale);
            w7Cnq5EszJ2B0a.ivfTYNl(strJNLC3lHE);
            return w7Cnq5EszJ2B0a;
        }
        if (i10 != 4) {
            if (i10 == 8) {
                androidx.compose.ui.platform.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.compose.ui.platform.N1vNRFSd.eLbhX59K.eszJ2B0a();
                n1vNRFSdEszJ2B0a.ivfTYNl(strJNLC3lHE);
                return n1vNRFSdEszJ2B0a;
            }
            if (i10 != 16) {
                return null;
            }
        }
        if (!sFMiYa.sMxPLer().dUI84(androidx.compose.ui.semantics.HicDZW.eszJ2B0a.rjljd6i()) || (qLaNltKDIvfTYNl = GAJbYy.ivfTYNl(sFMiYa.sMxPLer())) == null) {
            return null;
        }
        if (i10 == 4) {
            androidx.compose.ui.platform.RFQ3AA8 rfq3aa8EszJ2B0a = androidx.compose.ui.platform.RFQ3AA8.zDWsfFRp.eszJ2B0a();
            rfq3aa8EszJ2B0a.zPJpxWz(strJNLC3lHE, qLaNltKDIvfTYNl);
            return rfq3aa8EszJ2B0a;
        }
        androidx.compose.ui.platform.LNd998w lNd998wEszJ2B0a = androidx.compose.ui.platform.LNd998w.osx7Pl0E.eszJ2B0a();
        lNd998wEszJ2B0a.zPJpxWz(strJNLC3lHE, qLaNltKDIvfTYNl, sFMiYa);
        return lNd998wEszJ2B0a;
    }

    public final String m7KrVcu() {
        return this.wtGiK9b;
    }

    public final void mK94T(int i10, n61oxo9k.LksRT6 lksRT6, String str, Bundle bundle) {
        androidx.compose.ui.semantics.SFMiYa sFMiYaAXYSYCVY;
        androidx.compose.ui.text.QLaNltKD qLaNltKDIvfTYNl;
        LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) fIz14cTt().eLbhX59K(i10);
        if (lV4CzgpJ == null || (sFMiYaAXYSYCVY = lV4CzgpJ.aXYSYCVY()) == null) {
            return;
        }
        String strJNLC3lHE = jNLC3lHE(sFMiYaAXYSYCVY);
        if (Intrinsics.areEqual(str, this.wtGiK9b)) {
            int iIvfTYNl = this.eTQUrp.ivfTYNl(i10, -1);
            if (iIvfTYNl != -1) {
                lksRT6.nyeBEo().putInt(str, iIvfTYNl);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, this.jdF33N)) {
            int iIvfTYNl2 = this.nyeBEo.ivfTYNl(i10, -1);
            if (iIvfTYNl2 != -1) {
                lksRT6.nyeBEo().putInt(str, iIvfTYNl2);
                return;
            }
            return;
        }
        if (!sFMiYaAXYSYCVY.sMxPLer().dUI84(androidx.compose.ui.semantics.HicDZW.eszJ2B0a.rjljd6i()) || bundle == null || !Intrinsics.areEqual(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYaAXYSYCVY.sMxPLer();
            androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
            if (!jqavhSMxPLer.dUI84(gyx10a.wtGiK9b()) || bundle == null || !Intrinsics.areEqual(str, "androidx.compose.ui.semantics.testTag")) {
                if (Intrinsics.areEqual(str, "androidx.compose.ui.semantics.id")) {
                    lksRT6.nyeBEo().putInt(str, sFMiYaAXYSYCVY.yxejkub());
                    return;
                }
                return;
            } else {
                String str2 = (String) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYaAXYSYCVY.sMxPLer(), gyx10a.wtGiK9b());
                if (str2 != null) {
                    lksRT6.nyeBEo().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i11 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i12 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i12 <= 0 || i11 < 0) {
            return;
        }
        if (i11 < (strJNLC3lHE != null ? strJNLC3lHE.length() : IntCompanionObject.MAX_VALUE) && (qLaNltKDIvfTYNl = GAJbYy.ivfTYNl(sFMiYaAXYSYCVY.sMxPLer())) != null) {
            ArrayList arrayList = new ArrayList();
            for (int i13 = 0; i13 < i12; i13++) {
                int i14 = i11 + i13;
                if (i14 >= qLaNltKDIvfTYNl.q1ORKN().zPJpxWz().length()) {
                    arrayList.add(null);
                } else {
                    arrayList.add(h50zL1N(sFMiYaAXYSYCVY, qLaNltKDIvfTYNl.zDWsfFRp(i14)));
                }
            }
            lksRT6.nyeBEo().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
        }
    }

    public final void nZaGFW(androidx.compose.ui.node.EY5bX eY5bX, androidx.collection.ItX6BnZf itX6BnZf) {
        androidx.compose.ui.semantics.JQAVH jqavhMyMyVU;
        androidx.compose.ui.node.EY5bX eY5bXQLLw0g;
        if (eY5bX.oyaOvpOs() && !this.eszJ2B0a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(eY5bX)) {
            if (!eY5bX.e13FQ6().jAM6dcNA(androidx.compose.ui.node.Db8eU7XV.eszJ2B0a(8))) {
                eY5bX = LksRT6.qLLw0g(eY5bX, Gyx10a.INSTANCE);
            }
            if (eY5bX == null || (jqavhMyMyVU = eY5bX.myMyVU()) == null) {
                return;
            }
            if (!jqavhMyMyVU.eImdmIyv() && (eY5bXQLLw0g = LksRT6.qLLw0g(eY5bX, VI3TfJlk.INSTANCE)) != null) {
                eY5bX = eY5bXQLLw0g;
            }
            int iZgyCN88q = eY5bX.zgyCN88q();
            if (itX6BnZf.osx7Pl0E(iZgyCN88q)) {
                u4hrVG5i(this, asrpyB(iZgyCN88q), EmiUtil.EMI_PLAN_REQUEST_CODE, 1, null, 8, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:25:0x0065, B:29:0x0077, B:31:0x007f, B:33:0x0088, B:35:0x0091, B:36:0x00a2, B:38:0x00a9, B:39:0x00b2, B:20:0x0051), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0088 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:25:0x0065, B:29:0x0077, B:31:0x007f, B:33:0x0088, B:35:0x0091, B:36:0x00a2, B:38:0x00a9, B:39:0x00b2, B:20:0x0051), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0091 A[Catch: all -> 0x003a, LOOP:0: B:34:0x008f->B:35:0x0091, LOOP_END, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:25:0x0065, B:29:0x0077, B:31:0x007f, B:33:0x0088, B:35:0x0091, B:36:0x00a2, B:38:0x00a9, B:39:0x00b2, B:20:0x0051), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:25:0x0065, B:29:0x0077, B:31:0x007f, B:33:0x0088, B:35:0x0091, B:36:0x00a2, B:38:0x00a9, B:39:0x00b2, B:20:0x0051), top: B:49:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0086 -> B:42:0x00d2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00cf -> B:42:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object nyeBEo(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.Jg4Z0Io9.nyeBEo(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void o2Yc6s8(androidx.compose.ui.semantics.SFMiYa sFMiYa, n61oxo9k.LksRT6 lksRT6) {
        androidx.compose.ui.text.LNd998w lNd998wBzHsCEa = bzHsCEa(sFMiYa);
        lksRT6.fDw2PHn(lNd998wBzHsCEa != null ? xAepMXB(lNd998wBzHsCEa) : null);
    }

    public final void oFBLnx7(androidx.compose.ui.node.EY5bX eY5bX) {
        if (this.n84TFkA9.add(eY5bX)) {
            this.bsO5Vo.eLbhX59K(Unit.INSTANCE);
        }
    }

    public final boolean oG3PNj(androidx.compose.ui.semantics.SFMiYa sFMiYa, int i10, int i11, boolean z10) {
        String strJNLC3lHE;
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.HicDZW hicDZW = androidx.compose.ui.semantics.HicDZW.eszJ2B0a;
        if (jqavhSMxPLer.dUI84(hicDZW.c1pvtY()) && LksRT6.rjljd6i(sFMiYa)) {
            Function3 function3 = (Function3) ((androidx.compose.ui.semantics.MY3jR) sFMiYa.sMxPLer().yxejkub(hicDZW.c1pvtY())).eszJ2B0a();
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(i10), Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
            }
            return false;
        }
        if ((i10 == i11 && i11 == this.rtsRj) || (strJNLC3lHE = jNLC3lHE(sFMiYa)) == null) {
            return false;
        }
        if (i10 < 0 || i10 != i11 || i11 > strJNLC3lHE.length()) {
            i10 = -1;
        }
        this.rtsRj = i10;
        boolean z11 = strJNLC3lHE.length() > 0;
        pIeOLUO0(d3penA(asrpyB(sFMiYa.yxejkub()), z11 ? Integer.valueOf(this.rtsRj) : null, z11 ? Integer.valueOf(this.rtsRj) : null, z11 ? Integer.valueOf(strJNLC3lHE.length()) : null, strJNLC3lHE));
        sgCXktTD(sFMiYa.yxejkub());
        return true;
    }

    public final int oqgjooY(float f10, float f11) {
        androidx.compose.ui.node.VX4rr vX4rrE13FQ6;
        androidx.compose.ui.node.PNhZ1c.aXYSYCVY(this.eszJ2B0a, false, 1, null);
        androidx.compose.ui.node.JmXmcSi jmXmcSi = new androidx.compose.ui.node.JmXmcSi();
        androidx.compose.ui.node.EY5bX.pv6OM(this.eszJ2B0a.getRoot(), fu36n3.GU39Hcg.eszJ2B0a(f10, f11), jmXmcSi, false, false, 12, null);
        androidx.compose.ui.JQAVH.RFQ3AA8 rfq3aa8 = (androidx.compose.ui.JQAVH.RFQ3AA8) CollectionsKt.lastOrNull((List) jmXmcSi);
        androidx.compose.ui.node.EY5bX eY5bXUTIfLNK0 = rfq3aa8 != null ? androidx.compose.ui.node.Lx1jI.uTIfLNK0(rfq3aa8) : null;
        if (eY5bXUTIfLNK0 != null && (vX4rrE13FQ6 = eY5bXUTIfLNK0.e13FQ6()) != null && vX4rrE13FQ6.jAM6dcNA(androidx.compose.ui.node.Db8eU7XV.eszJ2B0a(8)) && LksRT6.uTIfLNK0(androidx.compose.ui.semantics.U080F.eszJ2B0a(eY5bXUTIfLNK0, false)) && this.eszJ2B0a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(eY5bXUTIfLNK0) == null) {
            return asrpyB(eY5bXUTIfLNK0.zgyCN88q());
        }
        return Integer.MIN_VALUE;
    }

    public final boolean pGHyP(int i10) {
        if (!zlPyDfl() || htsFy(i10)) {
            return false;
        }
        int i11 = this.q1ORKN;
        if (i11 != Integer.MIN_VALUE) {
            u4hrVG5i(this, i11, 65536, null, null, 12, null);
        }
        this.q1ORKN = i10;
        this.eszJ2B0a.invalidate();
        u4hrVG5i(this, i10, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE, null, null, 12, null);
        return true;
    }

    public final boolean pIeOLUO0(AccessibilityEvent accessibilityEvent) {
        if (!pXVfQS()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.uYRSwDm = true;
        }
        try {
            return ((Boolean) this.eLbhX59K.invoke(accessibilityEvent)).booleanValue();
        } finally {
            this.uYRSwDm = false;
        }
    }

    public final boolean pXVfQS() {
        if (this.ivfTYNl) {
            return true;
        }
        return this.zDWsfFRp.isEnabled() && !this.rjljd6i.isEmpty();
    }

    public final void pfHToxF(androidx.compose.ui.semantics.SFMiYa sFMiYa, n61oxo9k.LksRT6 lksRT6) {
        lksRT6.bYzRfh(gOqrBax(sFMiYa));
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0532  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v23 */
    /* JADX WARN: Type inference failed for: r21v24 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.util.Collection, java.util.LinkedHashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.util.Collection, java.util.LinkedHashSet, java.util.Set] */
    public final void pv6OM(androidx.collection.U080F u080f) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.semantics.SFMiYa sFMiYa;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        AccessibilityEvent accessibilityEventD3penA;
        int i22;
        int i23;
        Jg4Z0Io9 jg4Z0Io9 = this;
        ArrayList arrayList = new ArrayList(jg4Z0Io9.d3penA);
        jg4Z0Io9.d3penA.clear();
        int[] iArr = u080f.aXYSYCVY;
        long[] jArr = u080f.eszJ2B0a;
        int i24 = 2;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i25 = 0;
        Jg4Z0Io9 jg4Z0Io10 = jg4Z0Io9;
        while (true) {
            long j10 = jArr[i25];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i26 = 8;
                int i27 = 8 - ((~(i25 - length)) >>> 31);
                long j11 = j10;
                int i28 = 0;
                Jg4Z0Io9 jg4Z0Io11 = jg4Z0Io10;
                while (i28 < i27) {
                    if ((j11 & 255) < 128) {
                        int i29 = iArr[(i25 << 3) + i28];
                        SiyNFU siyNFU = (SiyNFU) jg4Z0Io11.fk0tr.eLbhX59K(i29);
                        if (siyNFU == null) {
                            i11 = i28;
                            i12 = i24;
                            i13 = i27;
                        } else {
                            LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) u080f.eLbhX59K(i29);
                            androidx.compose.ui.semantics.SFMiYa sFMiYaAXYSYCVY = lV4CzgpJ != null ? lV4CzgpJ.aXYSYCVY() : null;
                            if (sFMiYaAXYSYCVY == null) {
                                hery3p.MY3jR.eLbhX59K("no value for specified key");
                                throw new KotlinNothingValueException();
                            }
                            int i30 = 0;
                            for (Map.Entry entry : sFMiYaAXYSYCVY.sMxPLer()) {
                                Object key = entry.getKey();
                                androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
                                int i31 = i24;
                                if ((Intrinsics.areEqual(key, gyx10a.qLLw0g()) || Intrinsics.areEqual(entry.getKey(), gyx10a.ceTXybVl())) ? jg4Z0Io11.rCZ0V(i29, arrayList) : false) {
                                    i15 = 0;
                                } else {
                                    i15 = 0;
                                    if (Intrinsics.areEqual(entry.getValue(), androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(siyNFU.aXYSYCVY(), (androidx.compose.ui.semantics.Jg4Z0Io9) entry.getKey()))) {
                                        i16 = i28;
                                        i17 = i29;
                                        i18 = i27;
                                        sFMiYa = sFMiYaAXYSYCVY;
                                        i19 = i30;
                                        i27 = i18;
                                        i29 = i17;
                                    }
                                    i24 = i31;
                                    i28 = i16;
                                    sFMiYaAXYSYCVY = sFMiYa;
                                    i26 = 8;
                                    i30 = i19;
                                }
                                androidx.compose.ui.semantics.Jg4Z0Io9 jg4Z0Io12 = (androidx.compose.ui.semantics.Jg4Z0Io9) entry.getKey();
                                if (Intrinsics.areEqual(jg4Z0Io12, gyx10a.bsO5Vo())) {
                                    Object value = entry.getValue();
                                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                                    String str = (String) value;
                                    if (siyNFU.aXYSYCVY().dUI84(gyx10a.bsO5Vo())) {
                                        jg4Z0Io11.aB0u11(i29, i26, str);
                                    }
                                    i16 = i28;
                                    i17 = i29;
                                    i18 = i27;
                                    sFMiYa = sFMiYaAXYSYCVY;
                                    i19 = i30;
                                    i27 = i18;
                                    i29 = i17;
                                } else {
                                    if (Intrinsics.areEqual(jg4Z0Io12, gyx10a.nyeBEo()) ? true : Intrinsics.areEqual(jg4Z0Io12, gyx10a.z3luKc())) {
                                        i22 = i27;
                                        i16 = i28;
                                        sFMiYa = sFMiYaAXYSYCVY;
                                        i23 = i29;
                                        u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i29), EmiUtil.EMI_PLAN_REQUEST_CODE, 64, null, 8, null);
                                        u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i23), EmiUtil.EMI_PLAN_REQUEST_CODE, Integer.valueOf(i15), null, 8, null);
                                    } else {
                                        i16 = i28;
                                        int i32 = i29;
                                        sFMiYa = sFMiYaAXYSYCVY;
                                        int i33 = i27;
                                        if (Intrinsics.areEqual(jg4Z0Io12, gyx10a.c1pvtY())) {
                                            i22 = i33;
                                            i23 = i32;
                                            u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i32), EmiUtil.EMI_PLAN_REQUEST_CODE, 64, null, 8, null);
                                            u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i23), EmiUtil.EMI_PLAN_REQUEST_CODE, Integer.valueOf(i15), null, 8, null);
                                        } else if (Intrinsics.areEqual(jg4Z0Io12, gyx10a.eTQUrp())) {
                                            androidx.compose.ui.semantics.W7Cnq5 w7Cnq5 = (androidx.compose.ui.semantics.W7Cnq5) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.eImdmIyv());
                                            if ((w7Cnq5 == null ? i15 : androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.dUI84())) == 0) {
                                                i17 = i32;
                                                u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i32), EmiUtil.EMI_PLAN_REQUEST_CODE, 64, null, 8, null);
                                                u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i17), EmiUtil.EMI_PLAN_REQUEST_CODE, Integer.valueOf(i15), null, 8, null);
                                                i18 = i33;
                                                i19 = i30;
                                            } else if (Intrinsics.areEqual(androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.eTQUrp()), Boolean.TRUE)) {
                                                AccessibilityEvent accessibilityEventZ3luKc = jg4Z0Io11.z3luKc(jg4Z0Io11.asrpyB(i32), 4);
                                                androidx.compose.ui.semantics.SFMiYa sFMiYaEszJ2B0a = sFMiYa.eszJ2B0a();
                                                List list = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYaEszJ2B0a.uYRSwDm(), gyx10a.zDWsfFRp());
                                                String strIvfTYNl = list != null ? bz1me5.MY3jR.ivfTYNl(list, ",", null, null, 0, null, null, 62, null) : null;
                                                List list2 = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYaEszJ2B0a.uYRSwDm(), gyx10a.jdF33N());
                                                String strIvfTYNl2 = list2 != null ? bz1me5.MY3jR.ivfTYNl(list2, ",", null, null, 0, null, null, 62, null) : null;
                                                if (strIvfTYNl != null) {
                                                    accessibilityEventZ3luKc.setContentDescription(strIvfTYNl);
                                                    Unit unit = Unit.INSTANCE;
                                                }
                                                if (strIvfTYNl2 != null) {
                                                    accessibilityEventZ3luKc.getText().add(strIvfTYNl2);
                                                }
                                                jg4Z0Io11.pIeOLUO0(accessibilityEventZ3luKc);
                                                i17 = i32;
                                                i18 = i33;
                                                i19 = i30;
                                            } else {
                                                u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i32), EmiUtil.EMI_PLAN_REQUEST_CODE, Integer.valueOf(i15), null, 8, null);
                                                i18 = i33;
                                                i17 = i32;
                                                i19 = i30;
                                            }
                                            i27 = i18;
                                            i29 = i17;
                                        } else {
                                            i17 = i32;
                                            if (Intrinsics.areEqual(jg4Z0Io12, gyx10a.zDWsfFRp())) {
                                                int iAsrpyB = jg4Z0Io11.asrpyB(i17);
                                                Object value2 = entry.getValue();
                                                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                jg4Z0Io11.cNOKsX(iAsrpyB, EmiUtil.EMI_PLAN_REQUEST_CODE, 4, (List) value2);
                                                i18 = i33;
                                                i19 = i30;
                                                i27 = i18;
                                                i29 = i17;
                                            } else {
                                                if (!Intrinsics.areEqual(jg4Z0Io12, gyx10a.dUI84())) {
                                                    i18 = i33;
                                                    if (Intrinsics.areEqual(jg4Z0Io12, gyx10a.gA0EO())) {
                                                        androidx.compose.ui.text.LNd998w lNd998wWZvYQ = jg4Z0Io11.wZvYQ(sFMiYa.sMxPLer());
                                                        String str2 = "";
                                                        if (lNd998wWZvYQ != null) {
                                                            String strQLLw0g = lNd998wWZvYQ.qLLw0g();
                                                            str2 = "";
                                                            if (strQLLw0g != null) {
                                                                str2 = strQLLw0g;
                                                            }
                                                        }
                                                        long jJAM6dcNA = ((androidx.compose.ui.text.Kuh1mAB7) sFMiYa.sMxPLer().yxejkub(gyx10a.gA0EO())).jAM6dcNA();
                                                        jg4Z0Io11.pIeOLUO0(jg4Z0Io11.d3penA(jg4Z0Io11.asrpyB(i17), Integer.valueOf(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(jJAM6dcNA)), Integer.valueOf(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(jJAM6dcNA)), Integer.valueOf(str2.length()), jg4Z0Io11.hFmLjv(str2, 100000)));
                                                        jg4Z0Io11.sgCXktTD(sFMiYa.yxejkub());
                                                        i19 = i30;
                                                    } else if (Intrinsics.areEqual(jg4Z0Io12, gyx10a.qLLw0g()) ? true : Intrinsics.areEqual(jg4Z0Io12, gyx10a.ceTXybVl())) {
                                                        jg4Z0Io11.oFBLnx7(sFMiYa.rJCQt16());
                                                        I8loLBkM i8loLBkMEszJ2B0a = GAJbYy.eszJ2B0a(jg4Z0Io11.d3penA, i17);
                                                        Intrinsics.checkNotNull(i8loLBkMEszJ2B0a);
                                                        i8loLBkMEszJ2B0a.osx7Pl0E((androidx.compose.ui.semantics.GU39Hcg) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.qLLw0g()));
                                                        i8loLBkMEszJ2B0a.rjljd6i((androidx.compose.ui.semantics.GU39Hcg) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.ceTXybVl()));
                                                        jg4Z0Io11.zgyCN88q(i8loLBkMEszJ2B0a);
                                                        i19 = i30;
                                                    } else if (Intrinsics.areEqual(jg4Z0Io12, gyx10a.rjljd6i())) {
                                                        Object value3 = entry.getValue();
                                                        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Boolean");
                                                        if (((Boolean) value3).booleanValue()) {
                                                            jg4Z0Io11.pIeOLUO0(jg4Z0Io11.z3luKc(jg4Z0Io11.asrpyB(sFMiYa.yxejkub()), 8));
                                                        }
                                                        u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(sFMiYa.yxejkub()), EmiUtil.EMI_PLAN_REQUEST_CODE, Integer.valueOf(i15), null, 8, null);
                                                        i19 = i30;
                                                    } else {
                                                        androidx.compose.ui.semantics.HicDZW hicDZW = androidx.compose.ui.semantics.HicDZW.eszJ2B0a;
                                                        if (Intrinsics.areEqual(jg4Z0Io12, hicDZW.zDWsfFRp())) {
                                                            List list3 = (List) sFMiYa.sMxPLer().yxejkub(hicDZW.zDWsfFRp());
                                                            List list4 = (List) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(siyNFU.aXYSYCVY(), hicDZW.zDWsfFRp());
                                                            if (list4 != null) {
                                                                ?? linkedHashSet = new LinkedHashSet();
                                                                if (list3.size() > 0) {
                                                                    android.support.v4.media.MY3jR.eszJ2B0a(list3.get(i15));
                                                                    throw null;
                                                                }
                                                                ?? linkedHashSet2 = new LinkedHashSet();
                                                                if (list4.size() > 0) {
                                                                    android.support.v4.media.MY3jR.eszJ2B0a(list4.get(i15));
                                                                    throw null;
                                                                }
                                                                if (linkedHashSet.containsAll(linkedHashSet2) && linkedHashSet2.containsAll(linkedHashSet)) {
                                                                    i19 = i15;
                                                                } else {
                                                                    i19 = 1;
                                                                }
                                                            } else {
                                                                i19 = i30;
                                                                if (!list3.isEmpty()) {
                                                                    i27 = i18;
                                                                    i29 = i17;
                                                                    i19 = 1;
                                                                }
                                                            }
                                                        } else if (entry.getValue() instanceof androidx.compose.ui.semantics.MY3jR) {
                                                            Object value4 = entry.getValue();
                                                            Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                                                            if (LksRT6.oZ7qYn((androidx.compose.ui.semantics.MY3jR) value4, androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(siyNFU.aXYSYCVY(), (androidx.compose.ui.semantics.Jg4Z0Io9) entry.getKey()))) {
                                                                i19 = 0;
                                                            } else {
                                                                i19 = 1;
                                                            }
                                                        } else {
                                                            i19 = 1;
                                                        }
                                                    }
                                                } else if (sFMiYa.sMxPLer().dUI84(androidx.compose.ui.semantics.HicDZW.eszJ2B0a.eImdmIyv())) {
                                                    androidx.compose.ui.text.LNd998w lNd998wWZvYQ2 = jg4Z0Io11.wZvYQ(siyNFU.aXYSYCVY());
                                                    if (lNd998wWZvYQ2 == null) {
                                                        lNd998wWZvYQ2 = "";
                                                    }
                                                    androidx.compose.ui.text.LNd998w lNd998wWZvYQ3 = jg4Z0Io11.wZvYQ(sFMiYa.sMxPLer());
                                                    androidx.compose.ui.text.LNd998w lNd998w = lNd998wWZvYQ3 != null ? lNd998wWZvYQ3 : "";
                                                    CharSequence charSequenceHFmLjv = jg4Z0Io11.hFmLjv(lNd998w, 100000);
                                                    int length2 = lNd998wWZvYQ2.length();
                                                    int length3 = lNd998w.length();
                                                    int iCoerceAtMost = RangesKt.coerceAtMost(length2, length3);
                                                    int i34 = i15;
                                                    while (true) {
                                                        i20 = length2;
                                                        if (i34 >= iCoerceAtMost) {
                                                            i18 = i33;
                                                            break;
                                                        }
                                                        i18 = i33;
                                                        if (lNd998wWZvYQ2.charAt(i34) != lNd998w.charAt(i34)) {
                                                            break;
                                                        }
                                                        i34++;
                                                        length2 = i20;
                                                        i33 = i18;
                                                    }
                                                    int i35 = i15;
                                                    while (true) {
                                                        if (i35 >= iCoerceAtMost - i34) {
                                                            i21 = i35;
                                                            break;
                                                        }
                                                        i21 = i35;
                                                        if (lNd998wWZvYQ2.charAt((i20 - 1) - i35) != lNd998w.charAt((length3 - 1) - i21)) {
                                                            break;
                                                        } else {
                                                            i35 = i21 + 1;
                                                        }
                                                    }
                                                    int i36 = (i20 - i21) - i34;
                                                    int i37 = (length3 - i21) - i34;
                                                    androidx.compose.ui.semantics.JQAVH jqavhAXYSYCVY = siyNFU.aXYSYCVY();
                                                    androidx.compose.ui.semantics.Gyx10a gyx10a2 = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
                                                    boolean zDUI84 = jqavhAXYSYCVY.dUI84(gyx10a2.sMxPLer());
                                                    boolean zDUI85 = sFMiYa.sMxPLer().dUI84(gyx10a2.sMxPLer());
                                                    boolean zDUI86 = siyNFU.aXYSYCVY().dUI84(gyx10a2.dUI84());
                                                    int i38 = (zDUI86 && !zDUI84 && zDUI85) ? 1 : i15;
                                                    int i39 = (zDUI86 && zDUI84 && !zDUI85) ? 1 : i15;
                                                    if (i38 == 0 && i39 == 0) {
                                                        accessibilityEventD3penA = jg4Z0Io11.z3luKc(jg4Z0Io11.asrpyB(i17), 16);
                                                        accessibilityEventD3penA.setFromIndex(i34);
                                                        accessibilityEventD3penA.setRemovedCount(i36);
                                                        accessibilityEventD3penA.setAddedCount(i37);
                                                        accessibilityEventD3penA.setBeforeText(lNd998wWZvYQ2);
                                                        accessibilityEventD3penA.getText().add(charSequenceHFmLjv);
                                                    } else {
                                                        accessibilityEventD3penA = jg4Z0Io11.d3penA(jg4Z0Io11.asrpyB(i17), Integer.valueOf(i15), Integer.valueOf(i15), Integer.valueOf(length3), charSequenceHFmLjv);
                                                    }
                                                    accessibilityEventD3penA.setClassName("android.widget.EditText");
                                                    jg4Z0Io11.pIeOLUO0(accessibilityEventD3penA);
                                                    i19 = i30;
                                                    if (i38 != 0 || i39 != 0) {
                                                        long jJAM6dcNA2 = ((androidx.compose.ui.text.Kuh1mAB7) sFMiYa.sMxPLer().yxejkub(gyx10a2.gA0EO())).jAM6dcNA();
                                                        accessibilityEventD3penA.setFromIndex(androidx.compose.ui.text.Kuh1mAB7.uYRSwDm(jJAM6dcNA2));
                                                        accessibilityEventD3penA.setToIndex(androidx.compose.ui.text.Kuh1mAB7.rjljd6i(jJAM6dcNA2));
                                                        jg4Z0Io11.pIeOLUO0(accessibilityEventD3penA);
                                                        i19 = i30;
                                                    }
                                                } else {
                                                    i18 = i33;
                                                    u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i17), EmiUtil.EMI_PLAN_REQUEST_CODE, Integer.valueOf(i31), null, 8, null);
                                                    i19 = i30;
                                                }
                                                i27 = i18;
                                                i29 = i17;
                                            }
                                        }
                                    }
                                    i18 = i22;
                                    i17 = i23;
                                    i19 = i30;
                                    i27 = i18;
                                    i29 = i17;
                                }
                                i24 = i31;
                                i28 = i16;
                                sFMiYaAXYSYCVY = sFMiYa;
                                i26 = 8;
                                i30 = i19;
                            }
                            i11 = i28;
                            int i40 = i29;
                            androidx.compose.ui.semantics.SFMiYa sFMiYa2 = sFMiYaAXYSYCVY;
                            i12 = i24;
                            i13 = i27;
                            ?? UYRSwDm = i30;
                            if (i30 == 0) {
                                UYRSwDm = LksRT6.uYRSwDm(sFMiYa2, siyNFU.aXYSYCVY());
                            }
                            if (UYRSwDm != 0) {
                                u4hrVG5i(jg4Z0Io11, jg4Z0Io11.asrpyB(i40), EmiUtil.EMI_PLAN_REQUEST_CODE, 0, null, 8, null);
                            }
                        }
                        i14 = 8;
                    } else {
                        i11 = i28;
                        i12 = i24;
                        i13 = i27;
                        i14 = i26;
                    }
                    j11 >>= i14;
                    i28 = i11 + 1;
                    jg4Z0Io11 = this;
                    i26 = i14;
                    i27 = i13;
                    i24 = i12;
                }
                i10 = i24;
                if (i27 != i26) {
                    return;
                }
            } else {
                i10 = i24;
            }
            if (i25 == length) {
                return;
            }
            i25++;
            jg4Z0Io10 = this;
            i24 = i10;
        }
    }

    public final List pwNLHN6(boolean z10, List list) {
        androidx.collection.AliKj1I aliKj1IAXYSYCVY = androidx.collection.VI3TfJlk.aXYSYCVY();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            sgXstV((androidx.compose.ui.semantics.SFMiYa) list.get(i10), arrayList, aliKj1IAXYSYCVY);
        }
        return bJd1xA(z10, arrayList, aliKj1IAXYSYCVY);
    }

    public final void r5PETn(long j10) {
        this.osx7Pl0E = j10;
    }

    public final boolean rCZ0V(int i10, List list) {
        boolean z10;
        I8loLBkM i8loLBkMEszJ2B0a = GAJbYy.eszJ2B0a(list, i10);
        if (i8loLBkMEszJ2B0a != null) {
            z10 = false;
        } else {
            I8loLBkM i8loLBkM = new I8loLBkM(i10, this.d3penA, null, null, null, null);
            z10 = true;
            i8loLBkMEszJ2B0a = i8loLBkM;
        }
        this.d3penA.add(i8loLBkMEszJ2B0a);
        return z10;
    }

    public final void rE2D9ww(androidx.compose.ui.node.EY5bX eY5bX) {
        if (eY5bX.oyaOvpOs() && !this.eszJ2B0a.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(eY5bX)) {
            int iZgyCN88q = eY5bX.zgyCN88q();
            androidx.compose.ui.semantics.GU39Hcg gU39Hcg = (androidx.compose.ui.semantics.GU39Hcg) this.yxejkub.eLbhX59K(iZgyCN88q);
            androidx.compose.ui.semantics.GU39Hcg gU39Hcg2 = (androidx.compose.ui.semantics.GU39Hcg) this.mTWLV.eLbhX59K(iZgyCN88q);
            if (gU39Hcg == null && gU39Hcg2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventZ3luKc = z3luKc(iZgyCN88q, 4096);
            if (gU39Hcg != null) {
                accessibilityEventZ3luKc.setScrollX((int) ((Number) gU39Hcg.eLbhX59K().invoke()).floatValue());
                accessibilityEventZ3luKc.setMaxScrollX((int) ((Number) gU39Hcg.eszJ2B0a().invoke()).floatValue());
            }
            if (gU39Hcg2 != null) {
                accessibilityEventZ3luKc.setScrollY((int) ((Number) gU39Hcg2.eLbhX59K().invoke()).floatValue());
                accessibilityEventZ3luKc.setMaxScrollY((int) ((Number) gU39Hcg2.eszJ2B0a().invoke()).floatValue());
            }
            pIeOLUO0(accessibilityEventZ3luKc);
        }
    }

    public final androidx.collection.IMpOqqn rrOpSI() {
        return this.nyeBEo;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0150 A[LOOP:2: B:39:0x00da->B:54:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x0159 A[EDGE_INSN: B:64:0x0159->B:55:0x0159 BREAK  A[LOOP:2: B:39:0x00da->B:54:0x0150], SYNTHETIC] */
    public final void rxiMtKDl() {
        long j10;
        long j11;
        long j12;
        long j13;
        androidx.compose.ui.semantics.JQAVH jqavhAXYSYCVY;
        androidx.collection.ItX6BnZf itX6BnZf = new androidx.collection.ItX6BnZf(0, 1, null);
        androidx.collection.ItX6BnZf itX6BnZf2 = this.mK94T;
        int[] iArr = itX6BnZf2.aXYSYCVY;
        long[] jArr = itX6BnZf2.eszJ2B0a;
        int length = jArr.length - 2;
        long j14 = 128;
        long j15 = 255;
        char c10 = 7;
        long j16 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j17 = jArr[i10];
                int[] iArr2 = iArr;
                if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j17 & j15) < j14) {
                            j12 = j14;
                            int i13 = iArr2[(i10 << 3) + i12];
                            LV4CzgpJ lV4CzgpJ = (LV4CzgpJ) fIz14cTt().eLbhX59K(i13);
                            androidx.compose.ui.semantics.SFMiYa sFMiYaAXYSYCVY = lV4CzgpJ != null ? lV4CzgpJ.aXYSYCVY() : null;
                            if (sFMiYaAXYSYCVY != null) {
                                j13 = j15;
                                if (!sFMiYaAXYSYCVY.sMxPLer().dUI84(androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.bsO5Vo())) {
                                }
                            } else {
                                j13 = j15;
                            }
                            itX6BnZf.osx7Pl0E(i13);
                            SiyNFU siyNFU = (SiyNFU) this.fk0tr.eLbhX59K(i13);
                            aB0u11(i13, 32, (siyNFU == null || (jqavhAXYSYCVY = siyNFU.aXYSYCVY()) == null) ? null : (String) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhAXYSYCVY, androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.bsO5Vo()));
                        } else {
                            j12 = j14;
                            j13 = j15;
                        }
                        j17 >>= 8;
                        i12++;
                        j14 = j12;
                        j15 = j13;
                    }
                    j10 = j14;
                    j11 = j15;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    j10 = j14;
                    j11 = j15;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                iArr = iArr2;
                j14 = j10;
                j15 = j11;
            }
        } else {
            j10 = 128;
            j11 = 255;
        }
        this.mK94T.jAM6dcNA(itX6BnZf);
        this.fk0tr.rjljd6i();
        androidx.collection.U080F u080fFIz14cTt = fIz14cTt();
        int[] iArr3 = u080fFIz14cTt.aXYSYCVY;
        Object[] objArr = u080fFIz14cTt.eLbhX59K;
        long[] jArr2 = u080fFIz14cTt.eszJ2B0a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i14 = 0;
            while (true) {
                long j18 = jArr2[i14];
                if ((((~j18) << c10) & j18 & j16) != j16) {
                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                    for (int i16 = 0; i16 < i15; i16++) {
                        if ((j18 & j11) < j10) {
                            int i17 = (i14 << 3) + i16;
                            int i18 = iArr3[i17];
                            LV4CzgpJ lV4CzgpJ2 = (LV4CzgpJ) objArr[i17];
                            androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = lV4CzgpJ2.aXYSYCVY().sMxPLer();
                            androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
                            if (jqavhSMxPLer.dUI84(gyx10a.bsO5Vo()) && this.mK94T.osx7Pl0E(i18)) {
                                aB0u11(i18, 16, (String) lV4CzgpJ2.aXYSYCVY().sMxPLer().yxejkub(gyx10a.bsO5Vo()));
                            }
                            this.fk0tr.oyaOvpOs(i18, new SiyNFU(lV4CzgpJ2.aXYSYCVY(), fIz14cTt()));
                        }
                        j18 >>= 8;
                    }
                    if (i15 != 8) {
                        break;
                    }
                    if (i14 != length2) {
                        break;
                    }
                    i14++;
                    c10 = 7;
                    j16 = -9187201950435737472L;
                } else if (i14 != length2) {
                    break;
                    break;
                } else {
                    i14++;
                    c10 = 7;
                    j16 = -9187201950435737472L;
                }
            }
        }
        this.z3luKc = new SiyNFU(this.eszJ2B0a.getSemanticsOwner().eszJ2B0a(), fIz14cTt());
    }

    public final String sVizei() {
        return this.jdF33N;
    }

    public final void sgCXktTD(int i10) {
        W7Cnq5 w7Cnq5 = this.c1pvtY;
        if (w7Cnq5 != null) {
            if (i10 != w7Cnq5.zDWsfFRp().yxejkub()) {
                return;
            }
            if (SystemClock.uptimeMillis() - w7Cnq5.osx7Pl0E() <= 1000) {
                AccessibilityEvent accessibilityEventZ3luKc = z3luKc(asrpyB(w7Cnq5.zDWsfFRp().yxejkub()), 131072);
                accessibilityEventZ3luKc.setFromIndex(w7Cnq5.aXYSYCVY());
                accessibilityEventZ3luKc.setToIndex(w7Cnq5.ivfTYNl());
                accessibilityEventZ3luKc.setAction(w7Cnq5.eszJ2B0a());
                accessibilityEventZ3luKc.setMovementGranularity(w7Cnq5.eLbhX59K());
                accessibilityEventZ3luKc.getText().add(jNLC3lHE(w7Cnq5.zDWsfFRp()));
                pIeOLUO0(accessibilityEventZ3luKc);
            }
        }
        this.c1pvtY = null;
    }

    public final void sgXstV(androidx.compose.ui.semantics.SFMiYa sFMiYa, ArrayList arrayList, androidx.collection.AliKj1I aliKj1I) {
        boolean zQ1ORKN = LksRT6.q1ORKN(sFMiYa);
        boolean zBooleanValue = ((Boolean) sFMiYa.sMxPLer().mTWLV(androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.rtsRj(), Bv3FS.INSTANCE)).booleanValue();
        if ((zBooleanValue || baBvqf(sFMiYa)) && fIz14cTt().aXYSYCVY(sFMiYa.yxejkub())) {
            arrayList.add(sFMiYa);
        }
        if (zBooleanValue) {
            aliKj1I.oyaOvpOs(sFMiYa.yxejkub(), pwNLHN6(zQ1ORKN, CollectionsKt.toMutableList((Collection) sFMiYa.qLLw0g())));
            return;
        }
        List listQLLw0g = sFMiYa.qLLw0g();
        int size = listQLLw0g.size();
        for (int i10 = 0; i10 < size; i10++) {
            sgXstV((androidx.compose.ui.semantics.SFMiYa) listQLLw0g.get(i10), arrayList, aliKj1I);
        }
    }

    public final void supclA() {
        this.sMxPLer = true;
        if (!pXVfQS() || this.egsKh) {
            return;
        }
        this.egsKh = true;
        this.zPJpxWz.post(this.ceTXybVl);
    }

    public final boolean sxIF4R1(androidx.compose.ui.semantics.SFMiYa sFMiYa, int i10, boolean z10, boolean z11) {
        int iANB31q;
        int i11;
        int iYxejkub = sFMiYa.yxejkub();
        Integer num = this.oyaOvpOs;
        if (num == null || iYxejkub != num.intValue()) {
            this.rtsRj = -1;
            this.oyaOvpOs = Integer.valueOf(sFMiYa.yxejkub());
        }
        String strJNLC3lHE = jNLC3lHE(sFMiYa);
        boolean z12 = false;
        if (strJNLC3lHE != null && strJNLC3lHE.length() != 0) {
            androidx.compose.ui.platform.XbU7b xbU7bKOOHmYh = kOOHmYh(sFMiYa, i10);
            if (xbU7bKOOHmYh == null) {
                return false;
            }
            int iYdGaB1bU = ydGaB1bU(sFMiYa);
            if (iYdGaB1bU == -1) {
                iYdGaB1bU = z10 ? 0 : strJNLC3lHE.length();
            }
            int[] iArrEszJ2B0a = z10 ? xbU7bKOOHmYh.eszJ2B0a(iYdGaB1bU) : xbU7bKOOHmYh.aXYSYCVY(iYdGaB1bU);
            if (iArrEszJ2B0a == null) {
                return false;
            }
            int i12 = iArrEszJ2B0a[0];
            z12 = true;
            int i13 = iArrEszJ2B0a[1];
            if (z11 && dhljW(sFMiYa)) {
                iANB31q = aNB31q(sFMiYa);
                if (iANB31q == -1) {
                    iANB31q = z10 ? i12 : i13;
                }
                i11 = z10 ? i13 : i12;
            } else {
                iANB31q = z10 ? i13 : i12;
                i11 = iANB31q;
            }
            this.c1pvtY = new W7Cnq5(sFMiYa, z10 ? 256 : ConstantsKt.MINIMUM_BLOCK_SIZE, i10, i12, i13, SystemClock.uptimeMillis());
            oG3PNj(sFMiYa, iANB31q, i11, true);
        }
        return z12;
    }

    public final androidx.compose.ui.text.LNd998w wZvYQ(androidx.compose.ui.semantics.JQAVH jqavh) {
        return (androidx.compose.ui.text.LNd998w) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavh, androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.dUI84());
    }

    public final boolean wtGiK9b(boolean z10, int i10, long j10) {
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return jdF33N(fIz14cTt(), z10, i10, j10);
        }
        return false;
    }

    public final SpannableString xAepMXB(androidx.compose.ui.text.LNd998w lNd998w) {
        return (SpannableString) hFmLjv(androidx.compose.ui.text.platform.MY3jR.aXYSYCVY(lNd998w, this.eszJ2B0a.getDensity(), this.eszJ2B0a.getFontFamilyResolver(), this.gA0EO), 100000);
    }

    public final int ydGaB1bU(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        return (jqavhSMxPLer.dUI84(gyx10a.zDWsfFRp()) || !sFMiYa.sMxPLer().dUI84(gyx10a.gA0EO())) ? this.rtsRj : androidx.compose.ui.text.Kuh1mAB7.rjljd6i(((androidx.compose.ui.text.Kuh1mAB7) sFMiYa.sMxPLer().yxejkub(gyx10a.gA0EO())).jAM6dcNA());
    }

    public final boolean yiLiUsMh(androidx.compose.ui.semantics.SFMiYa sFMiYa) {
        androidx.compose.ui.semantics.JQAVH jqavhSMxPLer = sFMiYa.sMxPLer();
        androidx.compose.ui.semantics.Gyx10a gyx10a = androidx.compose.ui.semantics.Gyx10a.eszJ2B0a;
        joef5.MY3jR mY3jR = (joef5.MY3jR) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(jqavhSMxPLer, gyx10a.z3luKc());
        androidx.compose.ui.semantics.W7Cnq5 w7Cnq5 = (androidx.compose.ui.semantics.W7Cnq5) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.eImdmIyv());
        boolean z10 = mY3jR != null;
        if (((Boolean) androidx.compose.ui.semantics.Lx1jI.eszJ2B0a(sFMiYa.sMxPLer(), gyx10a.eTQUrp())) != null) {
            if (!(w7Cnq5 != null ? androidx.compose.ui.semantics.W7Cnq5.qLLw0g(w7Cnq5.uYRSwDm(), androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.dUI84()) : false)) {
                return true;
            }
        }
        return z10;
    }

    public final AccessibilityEvent z3luKc(int i10, int i11) {
        LV4CzgpJ lV4CzgpJ;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.eszJ2B0a.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.eszJ2B0a, i10);
        if (pXVfQS() && (lV4CzgpJ = (LV4CzgpJ) fIz14cTt().eLbhX59K(i10)) != null) {
            accessibilityEventObtain.setPassword(lV4CzgpJ.aXYSYCVY().sMxPLer().dUI84(androidx.compose.ui.semantics.Gyx10a.eszJ2B0a.sMxPLer()));
        }
        return accessibilityEventObtain;
    }

    public final void zgyCN88q(I8loLBkM i8loLBkM) {
        if (i8loLBkM.cn2fu()) {
            this.eszJ2B0a.getSnapshotObserver().rjljd6i(i8loLBkM, this.f4bPf, new SFMiYa(i8loLBkM, this));
        }
    }

    public final boolean zlPyDfl() {
        if (this.ivfTYNl) {
            return true;
        }
        return this.zDWsfFRp.isEnabled() && this.zDWsfFRp.isTouchExplorationEnabled();
    }
}
