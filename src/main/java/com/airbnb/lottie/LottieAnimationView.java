package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    private static final YcaGN DEFAULT_FAILURE_LISTENER = new YcaGN() { // from class: com.airbnb.lottie.W7Cnq5
        @Override // com.airbnb.lottie.YcaGN
        public final void onResult(Object obj) {
            LottieAnimationView.osx7Pl0E((Throwable) obj);
        }
    };
    private static final String TAG = "LottieAnimationView";
    private String animationName;
    private int animationResId;
    private boolean autoPlay;
    private boolean cacheComposition;
    private ZTkvew3 compositionTask;
    private YcaGN failureListener;
    private int fallbackResource;
    private boolean ignoreUnschedule;
    private final YcaGN loadedListener;
    private final QChIE25g lottieDrawable;
    private final Set<BgOcqi> lottieOnCompositionLoadedListeners;
    private final Set<AAnYcst> userActionsTaken;
    private final YcaGN wrappedFailureListener;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements YcaGN {
        public final WeakReference njNibPNp;

        public LNd998w(LottieAnimationView lottieAnimationView) {
            this.njNibPNp = new WeakReference(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.YcaGN
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResult(HicDZW hicDZW) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.njNibPNp.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(hicDZW);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR extends j87p84j.RFQ3AA8 {
        public MY3jR(j87p84j.N1vNRFSd n1vNRFSd) {
        }

        @Override // j87p84j.RFQ3AA8
        public Object eszJ2B0a(j87p84j.AAnYcst aAnYcst) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements YcaGN {
        public final WeakReference njNibPNp;

        public RFQ3AA8(LottieAnimationView lottieAnimationView) {
            this.njNibPNp = new WeakReference(lottieAnimationView);
        }

        @Override // com.airbnb.lottie.YcaGN
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.njNibPNp.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.fallbackResource != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.fallbackResource);
            }
            (lottieAnimationView.failureListener == null ? LottieAnimationView.DEFAULT_FAILURE_LISTENER : lottieAnimationView.failureListener).onResult(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public int fdmP9GD;
        public float gmzPK;
        public String njNibPNp;
        public int vo5p9AUA;
        public int vskcqLTQ;
        public String xINpNt2d;
        public boolean zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, MY3jR mY3jR) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.njNibPNp);
            parcel.writeFloat(this.gmzPK);
            parcel.writeInt(this.zYD7SXW6 ? 1 : 0);
            parcel.writeString(this.xINpNt2d);
            parcel.writeInt(this.fdmP9GD);
            parcel.writeInt(this.vskcqLTQ);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.njNibPNp = parcel.readString();
            this.gmzPK = parcel.readFloat();
            this.zYD7SXW6 = parcel.readInt() == 1;
            this.xINpNt2d = parcel.readString();
            this.fdmP9GD = parcel.readInt();
            this.vskcqLTQ = parcel.readInt();
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.loadedListener = new LNd998w(this);
        this.wrappedFailureListener = new RFQ3AA8(this);
        this.fallbackResource = 0;
        this.lottieDrawable = new QChIE25g();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        init(null, AL02fFI.lottieAnimationViewStyle);
    }

    private void cancelLoaderTask() {
        ZTkvew3 zTkvew3 = this.compositionTask;
        if (zTkvew3 != null) {
            zTkvew3.qLLw0g(this.loadedListener);
            this.compositionTask.zPJpxWz(this.wrappedFailureListener);
        }
    }

    private void clearComposition() {
        this.lottieDrawable.mK94T();
    }

    public static /* synthetic */ Kuh1mAB7 dUI84(LottieAnimationView lottieAnimationView, int i10) {
        return lottieAnimationView.cacheComposition ? AXWzg4r.jdF33N(lottieAnimationView.getContext(), i10) : AXWzg4r.gA0EO(lottieAnimationView.getContext(), i10, null);
    }

    private ZTkvew3 fromAssets(final String str) {
        if (isInEditMode()) {
            return new ZTkvew3(new Callable() { // from class: com.airbnb.lottie.XbU7b
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.zDWsfFRp(this.njNibPNp, str);
                }
            }, true);
        }
        return this.cacheComposition ? AXWzg4r.uYRSwDm(getContext(), str) : AXWzg4r.yxejkub(getContext(), str, null);
    }

    private ZTkvew3 fromRawRes(final int i10) {
        if (isInEditMode()) {
            return new ZTkvew3(new Callable() { // from class: com.airbnb.lottie.GU39Hcg
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.dUI84(this.njNibPNp, i10);
                }
            }, true);
        }
        return this.cacheComposition ? AXWzg4r.nyeBEo(getContext(), i10) : AXWzg4r.wtGiK9b(getContext(), i10, null);
    }

    private void init(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, VX4rr.LottieAnimationView, i10, 0);
        this.cacheComposition = typedArrayObtainStyledAttributes.getBoolean(VX4rr.LottieAnimationView_lottie_cacheComposition, true);
        int i11 = VX4rr.LottieAnimationView_lottie_rawRes;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i11);
        int i12 = VX4rr.LottieAnimationView_lottie_fileName;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i12);
        int i13 = VX4rr.LottieAnimationView_lottie_url;
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i13);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(i12);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(i13)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(VX4rr.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(VX4rr.LottieAnimationView_lottie_autoPlay, false)) {
            this.autoPlay = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(VX4rr.LottieAnimationView_lottie_loop, false)) {
            this.lottieDrawable.wzitIAJ8(-1);
        }
        int i14 = VX4rr.LottieAnimationView_lottie_repeatMode;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(i14, 1));
        }
        int i15 = VX4rr.LottieAnimationView_lottie_repeatCount;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(i15, -1));
        }
        int i16 = VX4rr.LottieAnimationView_lottie_speed;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(i16, 1.0f));
        }
        int i17 = VX4rr.LottieAnimationView_lottie_clipToCompositionBounds;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(i17, true));
        }
        int i18 = VX4rr.LottieAnimationView_lottie_clipTextToBoundingBox;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            setClipTextToBoundingBox(typedArrayObtainStyledAttributes.getBoolean(i18, false));
        }
        int i19 = VX4rr.LottieAnimationView_lottie_defaultFontFileExtension;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(i19));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(VX4rr.LottieAnimationView_lottie_imageAssetsFolder));
        int i20 = VX4rr.LottieAnimationView_lottie_progress;
        setProgressInternal(typedArrayObtainStyledAttributes.getFloat(i20, 0.0f), typedArrayObtainStyledAttributes.hasValue(i20));
        enableMergePathsForKitKatAndAbove(typedArrayObtainStyledAttributes.getBoolean(VX4rr.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        int i21 = VX4rr.LottieAnimationView_lottie_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i21)) {
            addValueCallback(new h7sblt.N1vNRFSd("**"), FsJiNjAN.f4bPf, new j87p84j.RFQ3AA8(new DrXCNOo9(epklhjf.MY3jR.eszJ2B0a(getContext(), typedArrayObtainStyledAttributes.getResourceId(i21, -1)).getDefaultColor())));
        }
        int i22 = VX4rr.LottieAnimationView_lottie_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i22)) {
            ZnYtB8l znYtB8l = ZnYtB8l.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i22, znYtB8l.ordinal());
            if (iOrdinal >= ZnYtB8l.values().length) {
                iOrdinal = znYtB8l.ordinal();
            }
            setRenderMode(ZnYtB8l.values()[iOrdinal]);
        }
        int i23 = VX4rr.LottieAnimationView_lottie_asyncUpdates;
        if (typedArrayObtainStyledAttributes.hasValue(i23)) {
            com.airbnb.lottie.MY3jR mY3jR = com.airbnb.lottie.MY3jR.AUTOMATIC;
            int iOrdinal2 = typedArrayObtainStyledAttributes.getInt(i23, mY3jR.ordinal());
            if (iOrdinal2 >= ZnYtB8l.values().length) {
                iOrdinal2 = mY3jR.ordinal();
            }
            setAsyncUpdates(com.airbnb.lottie.MY3jR.values()[iOrdinal2]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(VX4rr.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        int i24 = VX4rr.LottieAnimationView_lottie_useCompositionFrameRate;
        if (typedArrayObtainStyledAttributes.hasValue(i24)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(i24, false));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void osx7Pl0E(Throwable th2) {
        if (!j05nfv3.Bv3FS.qLLw0g(th2)) {
            throw new IllegalStateException("Unable to parse composition", th2);
        }
        j05nfv3.XbU7b.zDWsfFRp("Unable to load composition.", th2);
    }

    private void setCompositionTask(ZTkvew3 zTkvew3) {
        Kuh1mAB7 kuh1mAB7IvfTYNl = zTkvew3.ivfTYNl();
        QChIE25g qChIE25g = this.lottieDrawable;
        if (kuh1mAB7IvfTYNl != null && qChIE25g == getDrawable() && qChIE25g.fIz14cTt() == kuh1mAB7IvfTYNl.aXYSYCVY()) {
            return;
        }
        this.userActionsTaken.add(AAnYcst.SET_ANIMATION);
        clearComposition();
        cancelLoaderTask();
        this.compositionTask = zTkvew3.zDWsfFRp(this.loadedListener).eLbhX59K(this.wrappedFailureListener);
    }

    private void setLottieDrawable() {
        boolean zIsAnimating = isAnimating();
        setImageDrawable(null);
        setImageDrawable(this.lottieDrawable);
        if (zIsAnimating) {
            this.lottieDrawable.u4hrVG5i();
        }
    }

    private void setProgressInternal(float f10, boolean z10) {
        if (z10) {
            this.userActionsTaken.add(AAnYcst.SET_PROGRESS);
        }
        this.lottieDrawable.yeAakhkZ(f10);
    }

    public static /* synthetic */ Kuh1mAB7 zDWsfFRp(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.cacheComposition ? AXWzg4r.mTWLV(lottieAnimationView.getContext(), str) : AXWzg4r.rJCQt16(lottieAnimationView.getContext(), str, null);
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.rtsRj(animatorListener);
    }

    public void addAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.lottieDrawable.oyaOvpOs(animatorPauseListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.n84TFkA9(animatorUpdateListener);
    }

    public boolean addLottieOnCompositionLoadedListener(BgOcqi bgOcqi) {
        HicDZW composition = getComposition();
        if (composition != null) {
            bgOcqi.nuVNgEgU(composition);
        }
        return this.lottieOnCompositionLoadedListeners.add(bgOcqi);
    }

    public <T> void addValueCallback(h7sblt.N1vNRFSd n1vNRFSd, T t10, j87p84j.RFQ3AA8 rfq3aa8) {
        this.lottieDrawable.bsO5Vo(n1vNRFSd, t10, rfq3aa8);
    }

    public void cancelAnimation() {
        this.autoPlay = false;
        this.userActionsTaken.add(AAnYcst.PLAY_OPTION);
        this.lottieDrawable.eImdmIyv();
    }

    public <T> void clearValueCallback(h7sblt.N1vNRFSd n1vNRFSd, T t10) {
        this.lottieDrawable.bsO5Vo(n1vNRFSd, t10, null);
    }

    @Deprecated
    public void disableExtraScaleModeInFitXY() {
        this.lottieDrawable.jdF33N();
    }

    public void enableFeatureFlag(UvR31Td uvR31Td, boolean z10) {
        this.lottieDrawable.z3luKc(uvR31Td, z10);
    }

    public void enableMergePathsForKitKatAndAbove(boolean z10) {
        this.lottieDrawable.z3luKc(UvR31Td.MergePathsApi19, z10);
    }

    public com.airbnb.lottie.MY3jR getAsyncUpdates() {
        return this.lottieDrawable.f4bPf();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.lottieDrawable.myMyVU();
    }

    public boolean getClipTextToBoundingBox() {
        return this.lottieDrawable.ydGaB1bU();
    }

    public boolean getClipToCompositionBounds() {
        return this.lottieDrawable.aNB31q();
    }

    public HicDZW getComposition() {
        Drawable drawable = getDrawable();
        QChIE25g qChIE25g = this.lottieDrawable;
        if (drawable == qChIE25g) {
            return qChIE25g.fIz14cTt();
        }
        return null;
    }

    public long getDuration() {
        HicDZW composition = getComposition();
        if (composition != null) {
            return (long) composition.zDWsfFRp();
        }
        return 0L;
    }

    public int getFrame() {
        return this.lottieDrawable.rrOpSI();
    }

    public String getImageAssetsFolder() {
        return this.lottieDrawable.yiLiUsMh();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.lottieDrawable.bzHsCEa();
    }

    public float getMaxFrame() {
        return this.lottieDrawable.kOOHmYh();
    }

    public float getMinFrame() {
        return this.lottieDrawable.wZvYQ();
    }

    public ZQB7k getPerformanceTracker() {
        return this.lottieDrawable.akPTh9t();
    }

    public float getProgress() {
        return this.lottieDrawable.oqgjooY();
    }

    public ZnYtB8l getRenderMode() {
        return this.lottieDrawable.htsFy();
    }

    public int getRepeatCount() {
        return this.lottieDrawable.dhljW();
    }

    public int getRepeatMode() {
        return this.lottieDrawable.pXVfQS();
    }

    public float getSpeed() {
        return this.lottieDrawable.baBvqf();
    }

    public boolean hasMasks() {
        return this.lottieDrawable.gbFHS2();
    }

    public boolean hasMatte() {
        return this.lottieDrawable.supclA();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof QChIE25g) && ((QChIE25g) drawable).htsFy() == ZnYtB8l.SOFTWARE) {
            this.lottieDrawable.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        QChIE25g qChIE25g = this.lottieDrawable;
        if (drawable2 == qChIE25g) {
            super.invalidateDrawable(qChIE25g);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean isAnimating() {
        return this.lottieDrawable.qCP0O();
    }

    public boolean isFeatureFlagEnabled(UvR31Td uvR31Td) {
        return this.lottieDrawable.yRhi0ouT(uvR31Td);
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.lottieDrawable.yRhi0ouT(UvR31Td.MergePathsApi19);
    }

    @Deprecated
    public void loop(boolean z10) {
        this.lottieDrawable.wzitIAJ8(z10 ? -1 : 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.autoPlay) {
            return;
        }
        this.lottieDrawable.rCZ0V();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.animationName = savedState.njNibPNp;
        Set<AAnYcst> set = this.userActionsTaken;
        AAnYcst aAnYcst = AAnYcst.SET_ANIMATION;
        if (!set.contains(aAnYcst) && !TextUtils.isEmpty(this.animationName)) {
            setAnimation(this.animationName);
        }
        this.animationResId = savedState.vo5p9AUA;
        if (!this.userActionsTaken.contains(aAnYcst) && (i10 = this.animationResId) != 0) {
            setAnimation(i10);
        }
        if (!this.userActionsTaken.contains(AAnYcst.SET_PROGRESS)) {
            setProgressInternal(savedState.gmzPK, false);
        }
        if (!this.userActionsTaken.contains(AAnYcst.PLAY_OPTION) && savedState.zYD7SXW6) {
            playAnimation();
        }
        if (!this.userActionsTaken.contains(AAnYcst.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.xINpNt2d);
        }
        if (!this.userActionsTaken.contains(AAnYcst.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.fdmP9GD);
        }
        if (this.userActionsTaken.contains(AAnYcst.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.vskcqLTQ);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = this.animationName;
        savedState.vo5p9AUA = this.animationResId;
        savedState.gmzPK = this.lottieDrawable.oqgjooY();
        savedState.zYD7SXW6 = this.lottieDrawable.e13FQ6();
        savedState.xINpNt2d = this.lottieDrawable.yiLiUsMh();
        savedState.fdmP9GD = this.lottieDrawable.pXVfQS();
        savedState.vskcqLTQ = this.lottieDrawable.dhljW();
        return savedState;
    }

    public void pauseAnimation() {
        this.autoPlay = false;
        this.lottieDrawable.iQPti();
    }

    public void playAnimation() {
        this.userActionsTaken.add(AAnYcst.PLAY_OPTION);
        this.lottieDrawable.rCZ0V();
    }

    public void removeAllAnimatorListeners() {
        this.lottieDrawable.pGHyP();
    }

    public void removeAllLottieOnCompositionLoadedListener() {
        this.lottieOnCompositionLoadedListeners.clear();
    }

    public void removeAllUpdateListeners() {
        this.lottieDrawable.zgyCN88q();
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.ax4dV(animatorListener);
    }

    public void removeAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.lottieDrawable.asrpyB(animatorPauseListener);
    }

    public boolean removeLottieOnCompositionLoadedListener(BgOcqi bgOcqi) {
        return this.lottieOnCompositionLoadedListeners.remove(bgOcqi);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.k1RnCK1W(animatorUpdateListener);
    }

    public List<h7sblt.N1vNRFSd> resolveKeyPath(h7sblt.N1vNRFSd n1vNRFSd) {
        return this.lottieDrawable.cNOKsX(n1vNRFSd);
    }

    public void resumeAnimation() {
        this.userActionsTaken.add(AAnYcst.PLAY_OPTION);
        this.lottieDrawable.u4hrVG5i();
    }

    public void reverseAnimationSpeed() {
        this.lottieDrawable.aB0u11();
    }

    public void setAnimation(int i10) {
        this.animationResId = i10;
        this.animationName = null;
        setCompositionTask(fromRawRes(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.cacheComposition ? AXWzg4r.fk0tr(getContext(), str) : AXWzg4r.z3luKc(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.lottieDrawable.pv6OM(z10);
    }

    public void setAsyncUpdates(com.airbnb.lottie.MY3jR mY3jR) {
        this.lottieDrawable.nZaGFW(mY3jR);
    }

    public void setCacheComposition(boolean z10) {
        this.cacheComposition = z10;
    }

    public void setClipTextToBoundingBox(boolean z10) {
        this.lottieDrawable.rE2D9ww(z10);
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.lottieDrawable.oG3PNj(z10);
    }

    public void setComposition(HicDZW hicDZW) {
        if (N1vNRFSd.eszJ2B0a) {
            Objects.toString(hicDZW);
        }
        this.lottieDrawable.setCallback(this);
        this.ignoreUnschedule = true;
        boolean zGGesuy64 = this.lottieDrawable.gGesuy64(hicDZW);
        if (this.autoPlay) {
            this.lottieDrawable.rCZ0V();
        }
        this.ignoreUnschedule = false;
        if (getDrawable() != this.lottieDrawable || zGGesuy64) {
            if (!zGGesuy64) {
                setLottieDrawable();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<BgOcqi> it2 = this.lottieOnCompositionLoadedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().nuVNgEgU(hicDZW);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.lottieDrawable.jwHWK(str);
    }

    public void setFailureListener(YcaGN ycaGN) {
        this.failureListener = ycaGN;
    }

    public void setFallbackResource(int i10) {
        this.fallbackResource = i10;
    }

    public void setFontAssetDelegate(com.airbnb.lottie.AAnYcst aAnYcst) {
        this.lottieDrawable.r5PETn(aAnYcst);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.lottieDrawable.pfHToxF(map);
    }

    public void setFrame(int i10) {
        this.lottieDrawable.o2Yc6s8(i10);
    }

    @Deprecated
    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.lottieDrawable.cSo0B(z10);
    }

    public void setImageAssetDelegate(com.airbnb.lottie.RFQ3AA8 rfq3aa8) {
        this.lottieDrawable.bJd1xA(rfq3aa8);
    }

    public void setImageAssetsFolder(String str) {
        this.lottieDrawable.oZuW0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.animationResId = 0;
        this.animationName = null;
        cancelLoaderTask();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.animationResId = 0;
        this.animationName = null;
        cancelLoaderTask();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        this.animationResId = 0;
        this.animationName = null;
        cancelLoaderTask();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.lottieDrawable.rD35B(z10);
    }

    public void setMaxFrame(int i10) {
        this.lottieDrawable.pwNLHN6(i10);
    }

    public void setMaxProgress(float f10) {
        this.lottieDrawable.xAepMXB(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.lottieDrawable.sxIF4R1(str);
    }

    public void setMinAndMaxProgress(float f10, float f11) {
        this.lottieDrawable.elpzZmY(f10, f11);
    }

    public void setMinFrame(int i10) {
        this.lottieDrawable.rxiMtKDl(i10);
    }

    public void setMinProgress(float f10) {
        this.lottieDrawable.k85yoboL(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.lottieDrawable.pjLCAo(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.lottieDrawable.ixFdeR(z10);
    }

    public void setProgress(float f10) {
        setProgressInternal(f10, true);
    }

    public void setRenderMode(ZnYtB8l znYtB8l) {
        this.lottieDrawable.nCkWf(znYtB8l);
    }

    public void setRepeatCount(int i10) {
        this.userActionsTaken.add(AAnYcst.SET_REPEAT_COUNT);
        this.lottieDrawable.wzitIAJ8(i10);
    }

    public void setRepeatMode(int i10) {
        this.userActionsTaken.add(AAnYcst.SET_REPEAT_MODE);
        this.lottieDrawable.g6RGH0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.lottieDrawable.bYzRfh(z10);
    }

    public void setSpeed(float f10) {
        this.lottieDrawable.fDw2PHn(f10);
    }

    public void setTextDelegate(B7egvu b7egvu) {
        this.lottieDrawable.e0iijGfH(b7egvu);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.lottieDrawable.fJF5ikJ(z10);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        QChIE25g qChIE25g;
        if (!this.ignoreUnschedule && drawable == (qChIE25g = this.lottieDrawable) && qChIE25g.qCP0O()) {
            pauseAnimation();
        } else if (!this.ignoreUnschedule && (drawable instanceof QChIE25g)) {
            QChIE25g qChIE25g2 = (QChIE25g) drawable;
            if (qChIE25g2.qCP0O()) {
                qChIE25g2.iQPti();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap) {
        return this.lottieDrawable.kuaYnerb(str, bitmap);
    }

    public <T> void addValueCallback(h7sblt.N1vNRFSd n1vNRFSd, T t10, j87p84j.N1vNRFSd n1vNRFSd2) {
        this.lottieDrawable.bsO5Vo(n1vNRFSd, t10, new MY3jR(n1vNRFSd2));
    }

    public void setAnimationFromJson(String str, String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void setMaxFrame(String str) {
        this.lottieDrawable.h50zL1N(str);
    }

    public void setMinAndMaxFrame(String str, String str2, boolean z10) {
        this.lottieDrawable.hFmLjv(str, str2, z10);
    }

    public void setMinFrame(String str) {
        this.lottieDrawable.jQ1un5PA(str);
    }

    public void setMinAndMaxFrame(int i10, int i11) {
        this.lottieDrawable.tV9jQB5(i10, i11);
    }

    public void setAnimation(String str) {
        this.animationName = str;
        this.animationResId = 0;
        setCompositionTask(fromAssets(str));
    }

    public void setAnimationFromUrl(String str, String str2) {
        setCompositionTask(AXWzg4r.z3luKc(getContext(), str, str2));
    }

    public void setAnimation(InputStream inputStream, String str) {
        setCompositionTask(AXWzg4r.jAM6dcNA(inputStream, str));
    }

    public void setAnimation(ZipInputStream zipInputStream, String str) {
        setCompositionTask(AXWzg4r.d3penA(zipInputStream, str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loadedListener = new LNd998w(this);
        this.wrappedFailureListener = new RFQ3AA8(this);
        this.fallbackResource = 0;
        this.lottieDrawable = new QChIE25g();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        init(attributeSet, AL02fFI.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.loadedListener = new LNd998w(this);
        this.wrappedFailureListener = new RFQ3AA8(this);
        this.fallbackResource = 0;
        this.lottieDrawable = new QChIE25g();
        this.ignoreUnschedule = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.userActionsTaken = new HashSet();
        this.lottieOnCompositionLoadedListeners = new HashSet();
        init(attributeSet, i10);
    }
}
