package com.google.android.exoplayer2.ui;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.FOuNY;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.Kb9URZ;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.UhFXwfhx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class PlayerView extends FrameLayout {
    private static final int PICTURE_TYPE_FRONT_COVER = 3;
    private static final int PICTURE_TYPE_NOT_SET = -1;
    public static final int SHOW_BUFFERING_ALWAYS = 2;
    public static final int SHOW_BUFFERING_NEVER = 0;
    public static final int SHOW_BUFFERING_WHEN_PLAYING = 1;
    private static final int SURFACE_TYPE_NONE = 0;
    private static final int SURFACE_TYPE_SPHERICAL_GL_SURFACE_VIEW = 3;
    private static final int SURFACE_TYPE_SURFACE_VIEW = 1;
    private static final int SURFACE_TYPE_TEXTURE_VIEW = 2;
    private static final int SURFACE_TYPE_VIDEO_DECODER_GL_SURFACE_VIEW = 4;
    private final FrameLayout adOverlayFrameLayout;
    private final ImageView artworkView;
    private final View bufferingView;
    private final MY3jR componentListener;
    private final AspectRatioFrameLayout contentFrame;
    private final PlayerControlView controller;
    private boolean controllerAutoShow;
    private boolean controllerHideDuringAds;
    private boolean controllerHideOnTouch;
    private int controllerShowTimeoutMs;
    private PlayerControlView.N1vNRFSd controllerVisibilityListener;
    private CharSequence customErrorMessage;
    private Drawable defaultArtwork;
    private t3jmd7k.Lx1jI errorMessageProvider;
    private final TextView errorMessageView;
    private boolean isTouching;
    private boolean keepContentOnPlayerReset;
    private final FrameLayout overlayFrameLayout;
    private MHwrO player;
    private int showBuffering;
    private final View shutterView;
    private final SubtitleView subtitleView;
    private final View surfaceView;
    private final boolean surfaceViewIgnoresVideoAspectRatio;
    private int textureViewRotation;
    private boolean useArtwork;
    private boolean useController;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements MHwrO.LNd998w, View.OnLayoutChangeListener, View.OnClickListener, PlayerControlView.N1vNRFSd {
        public final FgkUs1.AAnYcst njNibPNp = new FgkUs1.AAnYcst();
        public Object vo5p9AUA;

        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlayerView.this.rJCQt16();
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onCues(List list) {
            if (PlayerView.this.subtitleView != null) {
                PlayerView.this.subtitleView.setCues(list);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            PlayerView.aXYSYCVY((TextureView) view, PlayerView.this.textureViewRotation);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onPlayWhenReadyChanged(boolean z10, int i10) {
            PlayerView.this.rtsRj();
            PlayerView.this.n84TFkA9();
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onPlaybackStateChanged(int i10) {
            PlayerView.this.rtsRj();
            PlayerView.this.bsO5Vo();
            PlayerView.this.n84TFkA9();
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onPositionDiscontinuity(MHwrO.N1vNRFSd n1vNRFSd, MHwrO.N1vNRFSd n1vNRFSd2, int i10) {
            if (PlayerView.this.zPJpxWz() && PlayerView.this.controllerHideDuringAds) {
                PlayerView.this.hideController();
            }
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onRenderedFirstFrame() {
            if (PlayerView.this.shutterView != null) {
                PlayerView.this.shutterView.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onTracksInfoChanged(Kb9URZ kb9URZ) {
            MHwrO mHwrO = (MHwrO) t3jmd7k.MY3jR.ivfTYNl(PlayerView.this.player);
            FgkUs1 fgkUs1RrOpSI = mHwrO.rrOpSI();
            if (fgkUs1RrOpSI.n84TFkA9()) {
                this.vo5p9AUA = null;
            } else if (mHwrO.m7KrVcu().aXYSYCVY().isEmpty()) {
                Object obj = this.vo5p9AUA;
                if (obj != null) {
                    int iOsx7Pl0E = fgkUs1RrOpSI.osx7Pl0E(obj);
                    if (iOsx7Pl0E != -1) {
                        if (mHwrO.baBvqf() == fgkUs1RrOpSI.zPJpxWz(iOsx7Pl0E, this.njNibPNp).gmzPK) {
                            return;
                        }
                    }
                    this.vo5p9AUA = null;
                }
            } else {
                this.vo5p9AUA = fgkUs1RrOpSI.qLLw0g(mHwrO.mK94T(), this.njNibPNp, true).vo5p9AUA;
            }
            PlayerView.this.sMxPLer(false);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onVideoSizeChanged(tbabm.RkdvoZ rkdvoZ) {
            PlayerView.this.jAM6dcNA();
        }

        @Override // com.google.android.exoplayer2.ui.PlayerControlView.N1vNRFSd
        public void yxejkub(int i10) {
            PlayerView.this.oyaOvpOs();
        }
    }

    public PlayerView(Context context) {
        this(context, null);
    }

    public static void aXYSYCVY(TextureView textureView, int i10) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i10 != 0) {
            float f10 = width / 2.0f;
            float f11 = height / 2.0f;
            matrix.postRotate(i10, f10, f11);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f10, f11);
        }
        textureView.setTransform(matrix);
    }

    public static void dUI84(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(VVpVRy.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(Lx1jI.exo_edit_mode_background_color, null));
    }

    public static void osx7Pl0E(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(VVpVRy.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(Lx1jI.exo_edit_mode_background_color));
    }

    public static void switchTargetView(MHwrO mHwrO, PlayerView playerView, PlayerView playerView2) {
        if (playerView == playerView2) {
            return;
        }
        if (playerView2 != null) {
            playerView2.setPlayer(mHwrO);
        }
        if (playerView != null) {
            playerView.setPlayer(null);
        }
    }

    public static void uYRSwDm(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    public final void bsO5Vo() {
        TextView textView = this.errorMessageView;
        if (textView != null) {
            CharSequence charSequence = this.customErrorMessage;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.errorMessageView.setVisibility(0);
            } else {
                MHwrO mHwrO = this.player;
                if (mHwrO != null) {
                    mHwrO.rJCQt16();
                }
                this.errorMessageView.setVisibility(8);
            }
        }
    }

    public final boolean c1pvtY() {
        if (!this.useArtwork) {
            return false;
        }
        t3jmd7k.MY3jR.oZ7qYn(this.artworkView);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        MHwrO mHwrO = this.player;
        if (mHwrO != null && mHwrO.qLLw0g()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zRjljd6i = rjljd6i(keyEvent.getKeyCode());
        if (zRjljd6i && eImdmIyv() && !this.controller.ceTXybVl()) {
            qLLw0g(true);
            return true;
        }
        if (dispatchMediaKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            qLLw0g(true);
            return true;
        }
        if (zRjljd6i && eImdmIyv()) {
            qLLw0g(true);
        }
        return false;
    }

    public boolean dispatchMediaKeyEvent(KeyEvent keyEvent) {
        return eImdmIyv() && this.controller.eTQUrp(keyEvent);
    }

    public final boolean eImdmIyv() {
        if (!this.useController) {
            return false;
        }
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        return true;
    }

    public List<com.google.android.exoplayer2.ui.MY3jR> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.overlayFrameLayout;
        if (frameLayout != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.MY3jR(frameLayout, 4, "Transparent overlay does not impact viewability"));
        }
        PlayerControlView playerControlView = this.controller;
        if (playerControlView != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.MY3jR(playerControlView, 1));
        }
        return UhFXwfhx.copyOf((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) t3jmd7k.MY3jR.rjljd6i(this.adOverlayFrameLayout, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.controllerAutoShow;
    }

    public boolean getControllerHideOnTouch() {
        return this.controllerHideOnTouch;
    }

    public int getControllerShowTimeoutMs() {
        return this.controllerShowTimeoutMs;
    }

    public Drawable getDefaultArtwork() {
        return this.defaultArtwork;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.overlayFrameLayout;
    }

    public MHwrO getPlayer() {
        return this.player;
    }

    public int getResizeMode() {
        t3jmd7k.MY3jR.oZ7qYn(this.contentFrame);
        return this.contentFrame.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.subtitleView;
    }

    public boolean getUseArtwork() {
        return this.useArtwork;
    }

    public boolean getUseController() {
        return this.useController;
    }

    public View getVideoSurfaceView() {
        return this.surfaceView;
    }

    public void hideController() {
        PlayerControlView playerControlView = this.controller;
        if (playerControlView != null) {
            playerControlView.fk0tr();
        }
    }

    public boolean isControllerVisible() {
        PlayerControlView playerControlView = this.controller;
        return playerControlView != null && playerControlView.ceTXybVl();
    }

    public final void jAM6dcNA() {
        MHwrO mHwrO = this.player;
        tbabm.RkdvoZ rkdvoZWZvYQ = mHwrO != null ? mHwrO.wZvYQ() : tbabm.RkdvoZ.xINpNt2d;
        int i10 = rkdvoZWZvYQ.njNibPNp;
        int i11 = rkdvoZWZvYQ.vo5p9AUA;
        int i12 = rkdvoZWZvYQ.gmzPK;
        float f10 = (i11 == 0 || i10 == 0) ? 0.0f : (i10 * rkdvoZWZvYQ.zYD7SXW6) / i11;
        View view = this.surfaceView;
        if (view instanceof TextureView) {
            if (f10 > 0.0f && (i12 == 90 || i12 == 270)) {
                f10 = 1.0f / f10;
            }
            if (this.textureViewRotation != 0) {
                view.removeOnLayoutChangeListener(this.componentListener);
            }
            this.textureViewRotation = i12;
            if (i12 != 0) {
                this.surfaceView.addOnLayoutChangeListener(this.componentListener);
            }
            aXYSYCVY((TextureView) this.surfaceView, this.textureViewRotation);
        }
        onContentAspectRatioChanged(this.contentFrame, this.surfaceViewIgnoresVideoAspectRatio ? 0.0f : f10);
    }

    public final void mTWLV(boolean z10) {
        if (eImdmIyv()) {
            this.controller.setShowTimeoutMs(z10 ? 0 : this.controllerShowTimeoutMs);
            this.controller.fIz14cTt();
        }
    }

    public final void n84TFkA9() {
        if (zPJpxWz() && this.controllerHideDuringAds) {
            hideController();
        } else {
            qLLw0g(false);
        }
    }

    public final void oZ7qYn() {
        ImageView imageView = this.artworkView;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.artworkView.setVisibility(4);
        }
    }

    public void onContentAspectRatioChanged(AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f10);
        }
    }

    public void onPause() {
        View view = this.surfaceView;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onPause();
        }
    }

    public void onResume() {
        View view = this.surfaceView;
        if (view instanceof GLSurfaceView) {
            ((GLSurfaceView) view).onResume();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!eImdmIyv() || this.player == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.isTouching = true;
            return true;
        }
        if (action != 1 || !this.isTouching) {
            return false;
        }
        this.isTouching = false;
        performClick();
        return true;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!eImdmIyv() || this.player == null) {
            return false;
        }
        qLLw0g(true);
        return true;
    }

    public final void oyaOvpOs() {
        PlayerControlView playerControlView = this.controller;
        if (playerControlView == null || !this.useController) {
            setContentDescription(null);
        } else if (playerControlView.getVisibility() == 0) {
            setContentDescription(this.controllerHideOnTouch ? getResources().getString(O5Z56VT6.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(O5Z56VT6.exo_controls_show));
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return rJCQt16();
    }

    public final boolean q1ORKN(FOuNY fOuNY) {
        byte[] bArr = fOuNY.zigsCJW;
        if (bArr == null) {
            return false;
        }
        return uTIfLNK0(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    public final void qLLw0g(boolean z10) {
        if (!(zPJpxWz() && this.controllerHideDuringAds) && eImdmIyv()) {
            boolean z11 = this.controller.ceTXybVl() && this.controller.getShowTimeoutMs() <= 0;
            boolean zYxejkub = yxejkub();
            if (z10 || z11 || zYxejkub) {
                mTWLV(zYxejkub);
            }
        }
    }

    public final boolean rJCQt16() {
        if (!eImdmIyv() || this.player == null) {
            return false;
        }
        if (!this.controller.ceTXybVl()) {
            qLLw0g(true);
        } else if (this.controllerHideOnTouch) {
            this.controller.fk0tr();
        }
        return true;
    }

    public final boolean rjljd6i(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public final void rtsRj() {
        boolean z10;
        if (this.bufferingView != null) {
            MHwrO mHwrO = this.player;
            if (mHwrO == null || mHwrO.oZ7qYn() != 2) {
                z10 = false;
            } else {
                int i10 = this.showBuffering;
                z10 = true;
                if (i10 != 2 && (i10 != 1 || !this.player.sMxPLer())) {
                    z10 = false;
                }
            }
            this.bufferingView.setVisibility(z10 ? 0 : 8);
        }
    }

    public final void sMxPLer(boolean z10) {
        MHwrO mHwrO = this.player;
        if (mHwrO == null || !mHwrO.oyaOvpOs(30) || mHwrO.m7KrVcu().aXYSYCVY().isEmpty()) {
            if (this.keepContentOnPlayerReset) {
                return;
            }
            oZ7qYn();
            zDWsfFRp();
            return;
        }
        if (z10 && !this.keepContentOnPlayerReset) {
            zDWsfFRp();
        }
        if (mHwrO.m7KrVcu().eLbhX59K(2)) {
            oZ7qYn();
            return;
        }
        zDWsfFRp();
        if (c1pvtY() && (q1ORKN(mHwrO.qCP0O()) || uTIfLNK0(this.defaultArtwork))) {
            return;
        }
        oZ7qYn();
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AAnYcst aAnYcst) {
        t3jmd7k.MY3jR.oZ7qYn(this.contentFrame);
        this.contentFrame.setAspectRatioListener(aAnYcst);
    }

    public void setControllerAutoShow(boolean z10) {
        this.controllerAutoShow = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.controllerHideDuringAds = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controllerHideOnTouch = z10;
        oyaOvpOs();
    }

    public void setControllerShowTimeoutMs(int i10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controllerShowTimeoutMs = i10;
        if (this.controller.ceTXybVl()) {
            showController();
        }
    }

    public void setControllerVisibilityListener(PlayerControlView.N1vNRFSd n1vNRFSd) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        PlayerControlView.N1vNRFSd n1vNRFSd2 = this.controllerVisibilityListener;
        if (n1vNRFSd2 == n1vNRFSd) {
            return;
        }
        if (n1vNRFSd2 != null) {
            this.controller.d3penA(n1vNRFSd2);
        }
        this.controllerVisibilityListener = n1vNRFSd;
        if (n1vNRFSd != null) {
            this.controller.eImdmIyv(n1vNRFSd);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        t3jmd7k.MY3jR.osx7Pl0E(this.errorMessageView != null);
        this.customErrorMessage = charSequence;
        bsO5Vo();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.defaultArtwork != drawable) {
            this.defaultArtwork = drawable;
            sMxPLer(false);
        }
    }

    public void setErrorMessageProvider(t3jmd7k.Lx1jI lx1jI) {
        if (lx1jI != null) {
            bsO5Vo();
        }
    }

    public void setExtraAdGroupMarkers(long[] jArr, boolean[] zArr) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controller.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.keepContentOnPlayerReset != z10) {
            this.keepContentOnPlayerReset = z10;
            sMxPLer(false);
        }
    }

    public void setPlayer(MHwrO mHwrO) {
        t3jmd7k.MY3jR.osx7Pl0E(Looper.myLooper() == Looper.getMainLooper());
        t3jmd7k.MY3jR.eszJ2B0a(mHwrO == null || mHwrO.hOK23P5() == Looper.getMainLooper());
        MHwrO mHwrO2 = this.player;
        if (mHwrO2 == mHwrO) {
            return;
        }
        if (mHwrO2 != null) {
            mHwrO2.uTIfLNK0(this.componentListener);
            if (mHwrO2.oyaOvpOs(27)) {
                View view = this.surfaceView;
                if (view instanceof TextureView) {
                    mHwrO2.eTQUrp((TextureView) view);
                } else if (view instanceof SurfaceView) {
                    mHwrO2.oFBLnx7((SurfaceView) view);
                }
            }
        }
        SubtitleView subtitleView = this.subtitleView;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.player = mHwrO;
        if (eImdmIyv()) {
            this.controller.setPlayer(mHwrO);
        }
        rtsRj();
        bsO5Vo();
        sMxPLer(true);
        if (mHwrO == null) {
            hideController();
            return;
        }
        if (mHwrO.oyaOvpOs(27)) {
            View view2 = this.surfaceView;
            if (view2 instanceof TextureView) {
                mHwrO.gOqrBax((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                mHwrO.yxejkub((SurfaceView) view2);
            }
            jAM6dcNA();
        }
        if (this.subtitleView != null && mHwrO.oyaOvpOs(28)) {
            this.subtitleView.setCues(mHwrO.aNB31q());
        }
        mHwrO.dhljW(this.componentListener);
        qLLw0g(false);
    }

    public void setRepeatToggleModes(int i10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controller.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        t3jmd7k.MY3jR.oZ7qYn(this.contentFrame);
        this.contentFrame.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.showBuffering != i10) {
            this.showBuffering = i10;
            rtsRj();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controller.setShowFastForwardButton(z10);
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controller.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controller.setShowNextButton(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controller.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controller.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.controller);
        this.controller.setShowShuffleButton(z10);
    }

    public void setShutterBackgroundColor(int i10) {
        View view = this.shutterView;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void setUseArtwork(boolean z10) {
        t3jmd7k.MY3jR.osx7Pl0E((z10 && this.artworkView == null) ? false : true);
        if (this.useArtwork != z10) {
            this.useArtwork = z10;
            sMxPLer(false);
        }
    }

    public void setUseController(boolean z10) {
        t3jmd7k.MY3jR.osx7Pl0E((z10 && this.controller == null) ? false : true);
        if (this.useController == z10) {
            return;
        }
        this.useController = z10;
        if (eImdmIyv()) {
            this.controller.setPlayer(this.player);
        } else {
            PlayerControlView playerControlView = this.controller;
            if (playerControlView != null) {
                playerControlView.fk0tr();
                this.controller.setPlayer(null);
            }
        }
        oyaOvpOs();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.surfaceView;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    public void showController() {
        mTWLV(yxejkub());
    }

    public final boolean uTIfLNK0(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                onContentAspectRatioChanged(this.contentFrame, intrinsicWidth / intrinsicHeight);
                this.artworkView.setImageDrawable(drawable);
                this.artworkView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final boolean yxejkub() {
        MHwrO mHwrO = this.player;
        if (mHwrO == null) {
            return true;
        }
        int iOZ7qYn = mHwrO.oZ7qYn();
        if (this.controllerAutoShow) {
            return iOZ7qYn == 1 || iOZ7qYn == 4 || !this.player.sMxPLer();
        }
        return false;
    }

    public final void zDWsfFRp() {
        View view = this.shutterView;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final boolean zPJpxWz() {
        MHwrO mHwrO = this.player;
        return mHwrO != null && mHwrO.qLLw0g() && this.player.sMxPLer();
    }

    public PlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int integer;
        int i13;
        int i14;
        boolean z14;
        int i15;
        boolean z15;
        boolean z16;
        int i16;
        boolean z17;
        super(context, attributeSet, i10);
        MY3jR mY3jR = new MY3jR();
        this.componentListener = mY3jR;
        if (isInEditMode()) {
            this.contentFrame = null;
            this.shutterView = null;
            this.surfaceView = null;
            this.surfaceViewIgnoresVideoAspectRatio = false;
            this.artworkView = null;
            this.subtitleView = null;
            this.bufferingView = null;
            this.errorMessageView = null;
            this.controller = null;
            this.adOverlayFrameLayout = null;
            this.overlayFrameLayout = null;
            ImageView imageView = new ImageView(context);
            if (t3jmd7k.YcaGN.eszJ2B0a >= 23) {
                dUI84(getResources(), imageView);
            } else {
                osx7Pl0E(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i17 = Gyx10a.exo_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, JmXmcSi.PlayerView, i10, 0);
            try {
                int i18 = JmXmcSi.PlayerView_shutter_background_color;
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i18);
                int color = typedArrayObtainStyledAttributes.getColor(i18, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(JmXmcSi.PlayerView_player_layout_id, i17);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerView_use_artwork, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(JmXmcSi.PlayerView_default_artwork, 0);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerView_use_controller, true);
                int i19 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.PlayerView_surface_type, 1);
                int i20 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.PlayerView_resize_mode, 0);
                int i21 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.PlayerView_show_timeout, 5000);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerView_hide_on_touch, true);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerView_auto_show, true);
                integer = typedArrayObtainStyledAttributes.getInteger(JmXmcSi.PlayerView_show_buffering, 0);
                this.keepContentOnPlayerReset = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerView_keep_content_on_player_reset, this.keepContentOnPlayerReset);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerView_hide_during_ads, true);
                typedArrayObtainStyledAttributes.recycle();
                i17 = resourceId;
                i12 = i21;
                z15 = z22;
                z13 = z19;
                i11 = i19;
                i13 = i20;
                z12 = z18;
                i15 = resourceId2;
                i14 = color;
                z14 = zHasValue;
                z11 = z20;
                z10 = z21;
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            i11 = 1;
            z10 = true;
            z11 = true;
            z12 = true;
            z13 = true;
            i12 = 5000;
            integer = 0;
            i13 = 0;
            i14 = 0;
            z14 = false;
            i15 = 0;
            z15 = true;
        }
        LayoutInflater.from(context).inflate(i17, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(U080F.exo_content_frame);
        this.contentFrame = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            uYRSwDm(aspectRatioFrameLayout, i13);
        }
        View viewFindViewById = findViewById(U080F.exo_shutter);
        this.shutterView = viewFindViewById;
        if (viewFindViewById != null && z14) {
            viewFindViewById.setBackgroundColor(i14);
        }
        if (aspectRatioFrameLayout != null && i11 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i11 == 2) {
                this.surfaceView = new TextureView(context);
            } else {
                if (i11 == 3) {
                    try {
                        int i22 = SphericalGLSurfaceView.bBHqyf;
                        this.surfaceView = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                        z17 = true;
                    } catch (Exception e10) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                    }
                } else if (i11 != 4) {
                    this.surfaceView = new SurfaceView(context);
                } else {
                    try {
                        int i23 = VideoDecoderGLSurfaceView.vo5p9AUA;
                        this.surfaceView = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e11) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                    }
                }
                this.surfaceView.setLayoutParams(layoutParams);
                this.surfaceView.setOnClickListener(mY3jR);
                this.surfaceView.setClickable(false);
                aspectRatioFrameLayout.addView(this.surfaceView, 0);
                z16 = z17;
            }
            z17 = false;
            this.surfaceView.setLayoutParams(layoutParams);
            this.surfaceView.setOnClickListener(mY3jR);
            this.surfaceView.setClickable(false);
            aspectRatioFrameLayout.addView(this.surfaceView, 0);
            z16 = z17;
        } else {
            this.surfaceView = null;
            z16 = false;
        }
        this.surfaceViewIgnoresVideoAspectRatio = z16;
        this.adOverlayFrameLayout = (FrameLayout) findViewById(U080F.exo_ad_overlay);
        this.overlayFrameLayout = (FrameLayout) findViewById(U080F.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(U080F.exo_artwork);
        this.artworkView = imageView2;
        this.useArtwork = z12 && imageView2 != null;
        if (i15 != 0) {
            this.defaultArtwork = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(U080F.exo_subtitles);
        this.subtitleView = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(U080F.exo_buffering);
        this.bufferingView = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.showBuffering = integer;
        TextView textView = (TextView) findViewById(U080F.exo_error_message);
        this.errorMessageView = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i24 = U080F.exo_controller;
        PlayerControlView playerControlView = (PlayerControlView) findViewById(i24);
        View viewFindViewById3 = findViewById(U080F.exo_controller_placeholder);
        if (playerControlView != null) {
            this.controller = playerControlView;
            i16 = 0;
        } else if (viewFindViewById3 != null) {
            i16 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.controller = playerControlView2;
            playerControlView2.setId(i24);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i16 = 0;
            this.controller = null;
        }
        PlayerControlView playerControlView3 = this.controller;
        this.controllerShowTimeoutMs = playerControlView3 != null ? i12 : i16;
        this.controllerHideOnTouch = z11;
        this.controllerAutoShow = z10;
        this.controllerHideDuringAds = z15;
        this.useController = (!z13 || playerControlView3 == null) ? i16 : 1;
        hideController();
        oyaOvpOs();
        PlayerControlView playerControlView4 = this.controller;
        if (playerControlView4 != null) {
            playerControlView4.eImdmIyv(mY3jR);
        }
    }
}
