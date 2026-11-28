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
public class StyledPlayerView extends FrameLayout {
    public boolean aunfN;
    public MHwrO bBHqyf;
    public int c7YX1WU9;
    public StyledPlayerControlView.VVpVRy cOkM2;
    public final FrameLayout ca3iT;
    public final TextView dNE3s;
    public final ImageView fdmP9GD;
    public final View gmzPK;
    public boolean gzG2nSGx;
    public final StyledPlayerControlView i2VlO;
    public CharSequence kEFka3;
    public int lw3QOa;
    public boolean lxTJQA;
    public int nhkrxQ;
    public final MY3jR njNibPNp;
    public final View pz7TsV;
    public boolean qLTwSRg;
    public boolean sRtu3PUY;
    public boolean unpHX;
    public final AspectRatioFrameLayout vo5p9AUA;
    public final SubtitleView vskcqLTQ;
    public final boolean xINpNt2d;
    public boolean xnFvJEz;
    public Drawable ytgMq;
    public final View zYD7SXW6;
    public final FrameLayout zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements MHwrO.LNd998w, View.OnLayoutChangeListener, View.OnClickListener, StyledPlayerControlView.VVpVRy {
        public final FgkUs1.AAnYcst njNibPNp = new FgkUs1.AAnYcst();
        public Object vo5p9AUA;

        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            StyledPlayerView.this.fk0tr();
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onCues(List list) {
            if (StyledPlayerView.this.vskcqLTQ != null) {
                StyledPlayerView.this.vskcqLTQ.setCues(list);
            }
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            StyledPlayerView.yxejkub((TextureView) view, StyledPlayerView.this.c7YX1WU9);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onPlayWhenReadyChanged(boolean z10, int i10) {
            StyledPlayerView.this.egsKh();
            StyledPlayerView.this.d3penA();
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onPlaybackStateChanged(int i10) {
            StyledPlayerView.this.egsKh();
            StyledPlayerView.this.f4bPf();
            StyledPlayerView.this.d3penA();
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onPositionDiscontinuity(MHwrO.N1vNRFSd n1vNRFSd, MHwrO.N1vNRFSd n1vNRFSd2, int i10) {
            if (StyledPlayerView.this.sMxPLer() && StyledPlayerView.this.aunfN) {
                StyledPlayerView.this.n84TFkA9();
            }
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onRenderedFirstFrame() {
            if (StyledPlayerView.this.gmzPK != null) {
                StyledPlayerView.this.gmzPK.setVisibility(4);
            }
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onTracksInfoChanged(Kb9URZ kb9URZ) {
            MHwrO mHwrO = (MHwrO) t3jmd7k.MY3jR.ivfTYNl(StyledPlayerView.this.bBHqyf);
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
            StyledPlayerView.this.myMyVU(false);
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onVideoSizeChanged(tbabm.RkdvoZ rkdvoZ) {
            StyledPlayerView.this.z3luKc();
        }

        @Override // com.google.android.exoplayer2.ui.StyledPlayerControlView.VVpVRy
        public void yxejkub(int i10) {
            StyledPlayerView.this.ceTXybVl();
        }
    }

    public StyledPlayerView(Context context) {
        this(context, null);
    }

    private boolean bsO5Vo(int i10) {
        return i10 == 19 || i10 == 270 || i10 == 22 || i10 == 271 || i10 == 20 || i10 == 269 || i10 == 21 || i10 == 268 || i10 == 23;
    }

    private void c1pvtY(boolean z10) {
        if (!(sMxPLer() && this.aunfN) && ydGaB1bU()) {
            boolean z11 = this.i2VlO.baBvqf() && this.i2VlO.getShowTimeoutMs() <= 0;
            boolean zWtGiK9b = wtGiK9b();
            if (z10 || z11 || zWtGiK9b) {
                gA0EO(zWtGiK9b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ceTXybVl() {
        StyledPlayerControlView styledPlayerControlView = this.i2VlO;
        if (styledPlayerControlView == null || !this.xnFvJEz) {
            setContentDescription(null);
        } else if (styledPlayerControlView.baBvqf()) {
            setContentDescription(this.lxTJQA ? getResources().getString(O5Z56VT6.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(O5Z56VT6.exo_controls_show));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3penA() {
        if (sMxPLer() && this.aunfN) {
            n84TFkA9();
        } else {
            c1pvtY(false);
        }
    }

    private boolean eTQUrp(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                eImdmIyv(this.vo5p9AUA, intrinsicWidth / intrinsicHeight);
                this.fdmP9GD.setImageDrawable(drawable);
                this.fdmP9GD.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public void egsKh() {
        boolean z10;
        if (this.pz7TsV != null) {
            MHwrO mHwrO = this.bBHqyf;
            if (mHwrO == null || mHwrO.oZ7qYn() != 2) {
                z10 = false;
            } else {
                int i10 = this.lw3QOa;
                z10 = true;
                if (i10 != 2 && (i10 != 1 || !this.bBHqyf.sMxPLer())) {
                    z10 = false;
                }
            }
            this.pz7TsV.setVisibility(z10 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f4bPf() {
        TextView textView = this.dNE3s;
        if (textView != null) {
            CharSequence charSequence = this.kEFka3;
            if (charSequence != null) {
                textView.setText(charSequence);
                this.dNE3s.setVisibility(0);
            } else {
                MHwrO mHwrO = this.bBHqyf;
                if (mHwrO != null) {
                    mHwrO.rJCQt16();
                }
                this.dNE3s.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fk0tr() {
        if (ydGaB1bU() && this.bBHqyf != null) {
            if (!this.i2VlO.baBvqf()) {
                c1pvtY(true);
                return true;
            }
            if (this.lxTJQA) {
                this.i2VlO.oqgjooY();
                return true;
            }
        }
        return false;
    }

    private void gA0EO(boolean z10) {
        if (ydGaB1bU()) {
            this.i2VlO.setShowTimeoutMs(z10 ? 0 : this.nhkrxQ);
            this.i2VlO.pGHyP();
        }
    }

    private static void jAM6dcNA(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(VVpVRy.exo_edit_mode_logo, null));
        imageView.setBackgroundColor(resources.getColor(Lx1jI.exo_edit_mode_background_color, null));
    }

    private boolean mK94T(FOuNY fOuNY) {
        byte[] bArr = fOuNY.zigsCJW;
        if (bArr == null) {
            return false;
        }
        return eTQUrp(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
    }

    private void mTWLV() {
        View view = this.gmzPK;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void myMyVU(boolean z10) {
        MHwrO mHwrO = this.bBHqyf;
        if (mHwrO == null || mHwrO.m7KrVcu().aXYSYCVY().isEmpty()) {
            if (this.qLTwSRg) {
                return;
            }
            oyaOvpOs();
            mTWLV();
            return;
        }
        if (z10 && !this.qLTwSRg) {
            mTWLV();
        }
        if (mHwrO.m7KrVcu().eLbhX59K(2)) {
            oyaOvpOs();
            return;
        }
        mTWLV();
        if (sgXstV() && (mK94T(mHwrO.qCP0O()) || eTQUrp(this.ytgMq))) {
            return;
        }
        oyaOvpOs();
    }

    private static void nyeBEo(AspectRatioFrameLayout aspectRatioFrameLayout, int i10) {
        aspectRatioFrameLayout.setResizeMode(i10);
    }

    private void oyaOvpOs() {
        ImageView imageView = this.fdmP9GD;
        if (imageView != null) {
            imageView.setImageResource(R.color.transparent);
            this.fdmP9GD.setVisibility(4);
        }
    }

    private static void rJCQt16(Resources resources, ImageView imageView) {
        imageView.setImageDrawable(resources.getDrawable(VVpVRy.exo_edit_mode_logo));
        imageView.setBackgroundColor(resources.getColor(Lx1jI.exo_edit_mode_background_color));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sMxPLer() {
        MHwrO mHwrO = this.bBHqyf;
        return mHwrO != null && mHwrO.qLLw0g() && this.bBHqyf.sMxPLer();
    }

    private boolean sgXstV() {
        if (!this.sRtu3PUY) {
            return false;
        }
        t3jmd7k.MY3jR.oZ7qYn(this.fdmP9GD);
        return true;
    }

    private boolean wtGiK9b() {
        MHwrO mHwrO = this.bBHqyf;
        if (mHwrO == null) {
            return true;
        }
        int iOZ7qYn = mHwrO.oZ7qYn();
        if (!this.gzG2nSGx || this.bBHqyf.rrOpSI().n84TFkA9()) {
            return false;
        }
        return iOZ7qYn == 1 || iOZ7qYn == 4 || !((MHwrO) t3jmd7k.MY3jR.ivfTYNl(this.bBHqyf)).sMxPLer();
    }

    private boolean ydGaB1bU() {
        if (!this.xnFvJEz) {
            return false;
        }
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void yxejkub(TextureView textureView, int i10) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void z3luKc() {
        MHwrO mHwrO = this.bBHqyf;
        tbabm.RkdvoZ rkdvoZWZvYQ = mHwrO != null ? mHwrO.wZvYQ() : tbabm.RkdvoZ.xINpNt2d;
        int i10 = rkdvoZWZvYQ.njNibPNp;
        int i11 = rkdvoZWZvYQ.vo5p9AUA;
        int i12 = rkdvoZWZvYQ.gmzPK;
        float f10 = (i11 == 0 || i10 == 0) ? 0.0f : (i10 * rkdvoZWZvYQ.zYD7SXW6) / i11;
        View view = this.zYD7SXW6;
        if (view instanceof TextureView) {
            if (f10 > 0.0f && (i12 == 90 || i12 == 270)) {
                f10 = 1.0f / f10;
            }
            if (this.c7YX1WU9 != 0) {
                view.removeOnLayoutChangeListener(this.njNibPNp);
            }
            this.c7YX1WU9 = i12;
            if (i12 != 0) {
                this.zYD7SXW6.addOnLayoutChangeListener(this.njNibPNp);
            }
            yxejkub((TextureView) this.zYD7SXW6, this.c7YX1WU9);
        }
        eImdmIyv(this.vo5p9AUA, this.xINpNt2d ? 0.0f : f10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        MHwrO mHwrO = this.bBHqyf;
        if (mHwrO != null && mHwrO.qLLw0g()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        boolean zBsO5Vo = bsO5Vo(keyEvent.getKeyCode());
        if (zBsO5Vo && ydGaB1bU() && !this.i2VlO.baBvqf()) {
            c1pvtY(true);
            return true;
        }
        if (rtsRj(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            c1pvtY(true);
            return true;
        }
        if (zBsO5Vo && ydGaB1bU()) {
            c1pvtY(true);
        }
        return false;
    }

    public void eImdmIyv(AspectRatioFrameLayout aspectRatioFrameLayout, float f10) {
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f10);
        }
    }

    public List<com.google.android.exoplayer2.ui.MY3jR> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.ca3iT;
        if (frameLayout != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.MY3jR(frameLayout, 4, "Transparent overlay does not impact viewability"));
        }
        StyledPlayerControlView styledPlayerControlView = this.i2VlO;
        if (styledPlayerControlView != null) {
            arrayList.add(new com.google.android.exoplayer2.ui.MY3jR(styledPlayerControlView, 1));
        }
        return UhFXwfhx.copyOf((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        return (ViewGroup) t3jmd7k.MY3jR.rjljd6i(this.zigsCJW, "exo_ad_overlay must be present for ad playback");
    }

    public boolean getControllerAutoShow() {
        return this.gzG2nSGx;
    }

    public boolean getControllerHideOnTouch() {
        return this.lxTJQA;
    }

    public int getControllerShowTimeoutMs() {
        return this.nhkrxQ;
    }

    public Drawable getDefaultArtwork() {
        return this.ytgMq;
    }

    public FrameLayout getOverlayFrameLayout() {
        return this.ca3iT;
    }

    public MHwrO getPlayer() {
        return this.bBHqyf;
    }

    public int getResizeMode() {
        t3jmd7k.MY3jR.oZ7qYn(this.vo5p9AUA);
        return this.vo5p9AUA.getResizeMode();
    }

    public SubtitleView getSubtitleView() {
        return this.vskcqLTQ;
    }

    public boolean getUseArtwork() {
        return this.sRtu3PUY;
    }

    public boolean getUseController() {
        return this.xnFvJEz;
    }

    public View getVideoSurfaceView() {
        return this.zYD7SXW6;
    }

    public void jdF33N() {
        gA0EO(wtGiK9b());
    }

    public void n84TFkA9() {
        StyledPlayerControlView styledPlayerControlView = this.i2VlO;
        if (styledPlayerControlView != null) {
            styledPlayerControlView.oqgjooY();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!ydGaB1bU() || this.bBHqyf == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.unpHX = true;
            return true;
        }
        if (action != 1 || !this.unpHX) {
            return false;
        }
        this.unpHX = false;
        return performClick();
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!ydGaB1bU() || this.bBHqyf == null) {
            return false;
        }
        c1pvtY(true);
        return true;
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return fk0tr();
    }

    public boolean rtsRj(KeyEvent keyEvent) {
        return ydGaB1bU() && this.i2VlO.yiLiUsMh(keyEvent);
    }

    public void setAspectRatioListener(AspectRatioFrameLayout.AAnYcst aAnYcst) {
        t3jmd7k.MY3jR.oZ7qYn(this.vo5p9AUA);
        this.vo5p9AUA.setAspectRatioListener(aAnYcst);
    }

    public void setControllerAutoShow(boolean z10) {
        this.gzG2nSGx = z10;
    }

    public void setControllerHideDuringAds(boolean z10) {
        this.aunfN = z10;
    }

    public void setControllerHideOnTouch(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.lxTJQA = z10;
        ceTXybVl();
    }

    public void setControllerOnFullScreenModeChangedListener(StyledPlayerControlView.LNd998w lNd998w) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setOnFullScreenModeChangedListener(lNd998w);
    }

    public void setControllerShowTimeoutMs(int i10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.nhkrxQ = i10;
        if (this.i2VlO.baBvqf()) {
            jdF33N();
        }
    }

    public void setControllerVisibilityListener(StyledPlayerControlView.VVpVRy vVpVRy) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        StyledPlayerControlView.VVpVRy vVpVRy2 = this.cOkM2;
        if (vVpVRy2 == vVpVRy) {
            return;
        }
        if (vVpVRy2 != null) {
            this.i2VlO.e13FQ6(vVpVRy2);
        }
        this.cOkM2 = vVpVRy;
        if (vVpVRy != null) {
            this.i2VlO.rrOpSI(vVpVRy);
        }
    }

    public void setCustomErrorMessage(CharSequence charSequence) {
        t3jmd7k.MY3jR.osx7Pl0E(this.dNE3s != null);
        this.kEFka3 = charSequence;
        f4bPf();
    }

    public void setDefaultArtwork(Drawable drawable) {
        if (this.ytgMq != drawable) {
            this.ytgMq = drawable;
            myMyVU(false);
        }
    }

    public void setErrorMessageProvider(t3jmd7k.Lx1jI lx1jI) {
        if (lx1jI != null) {
            f4bPf();
        }
    }

    public void setExtraAdGroupMarkers(long[] jArr, boolean[] zArr) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setExtraAdGroupMarkers(jArr, zArr);
    }

    public void setKeepContentOnPlayerReset(boolean z10) {
        if (this.qLTwSRg != z10) {
            this.qLTwSRg = z10;
            myMyVU(false);
        }
    }

    public void setPlayer(MHwrO mHwrO) {
        t3jmd7k.MY3jR.osx7Pl0E(Looper.myLooper() == Looper.getMainLooper());
        t3jmd7k.MY3jR.eszJ2B0a(mHwrO == null || mHwrO.hOK23P5() == Looper.getMainLooper());
        MHwrO mHwrO2 = this.bBHqyf;
        if (mHwrO2 == mHwrO) {
            return;
        }
        if (mHwrO2 != null) {
            mHwrO2.uTIfLNK0(this.njNibPNp);
            View view = this.zYD7SXW6;
            if (view instanceof TextureView) {
                mHwrO2.eTQUrp((TextureView) view);
            } else if (view instanceof SurfaceView) {
                mHwrO2.oFBLnx7((SurfaceView) view);
            }
        }
        SubtitleView subtitleView = this.vskcqLTQ;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.bBHqyf = mHwrO;
        if (ydGaB1bU()) {
            this.i2VlO.setPlayer(mHwrO);
        }
        egsKh();
        f4bPf();
        myMyVU(true);
        if (mHwrO == null) {
            n84TFkA9();
            return;
        }
        if (mHwrO.oyaOvpOs(27)) {
            View view2 = this.zYD7SXW6;
            if (view2 instanceof TextureView) {
                mHwrO.gOqrBax((TextureView) view2);
            } else if (view2 instanceof SurfaceView) {
                mHwrO.yxejkub((SurfaceView) view2);
            }
            z3luKc();
        }
        if (this.vskcqLTQ != null && mHwrO.oyaOvpOs(28)) {
            this.vskcqLTQ.setCues(mHwrO.aNB31q());
        }
        mHwrO.dhljW(this.njNibPNp);
        c1pvtY(false);
    }

    public void setRepeatToggleModes(int i10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setRepeatToggleModes(i10);
    }

    public void setResizeMode(int i10) {
        t3jmd7k.MY3jR.oZ7qYn(this.vo5p9AUA);
        this.vo5p9AUA.setResizeMode(i10);
    }

    public void setShowBuffering(int i10) {
        if (this.lw3QOa != i10) {
            this.lw3QOa = i10;
            egsKh();
        }
    }

    public void setShowFastForwardButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setShowFastForwardButton(z10);
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setShowMultiWindowTimeBar(z10);
    }

    public void setShowNextButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setShowNextButton(z10);
    }

    public void setShowPreviousButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setShowPreviousButton(z10);
    }

    public void setShowRewindButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setShowRewindButton(z10);
    }

    public void setShowShuffleButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setShowShuffleButton(z10);
    }

    public void setShowSubtitleButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setShowSubtitleButton(z10);
    }

    public void setShowVrButton(boolean z10) {
        t3jmd7k.MY3jR.oZ7qYn(this.i2VlO);
        this.i2VlO.setShowVrButton(z10);
    }

    public void setShutterBackgroundColor(int i10) {
        View view = this.gmzPK;
        if (view != null) {
            view.setBackgroundColor(i10);
        }
    }

    public void setUseArtwork(boolean z10) {
        t3jmd7k.MY3jR.osx7Pl0E((z10 && this.fdmP9GD == null) ? false : true);
        if (this.sRtu3PUY != z10) {
            this.sRtu3PUY = z10;
            myMyVU(false);
        }
    }

    public void setUseController(boolean z10) {
        t3jmd7k.MY3jR.osx7Pl0E((z10 && this.i2VlO == null) ? false : true);
        if (this.xnFvJEz == z10) {
            return;
        }
        this.xnFvJEz = z10;
        if (ydGaB1bU()) {
            this.i2VlO.setPlayer(this.bBHqyf);
        } else {
            StyledPlayerControlView styledPlayerControlView = this.i2VlO;
            if (styledPlayerControlView != null) {
                styledPlayerControlView.oqgjooY();
                this.i2VlO.setPlayer(null);
            }
        }
        ceTXybVl();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        View view = this.zYD7SXW6;
        if (view instanceof SurfaceView) {
            view.setVisibility(i10);
        }
    }

    public StyledPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StyledPlayerView(Context context, AttributeSet attributeSet, int i10) {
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
        this.njNibPNp = mY3jR;
        if (isInEditMode()) {
            this.vo5p9AUA = null;
            this.gmzPK = null;
            this.zYD7SXW6 = null;
            this.xINpNt2d = false;
            this.fdmP9GD = null;
            this.vskcqLTQ = null;
            this.pz7TsV = null;
            this.dNE3s = null;
            this.i2VlO = null;
            this.zigsCJW = null;
            this.ca3iT = null;
            ImageView imageView = new ImageView(context);
            if (t3jmd7k.YcaGN.eszJ2B0a >= 23) {
                jAM6dcNA(getResources(), imageView);
            } else {
                rJCQt16(getResources(), imageView);
            }
            addView(imageView);
            return;
        }
        int i17 = Gyx10a.exo_styled_player_view;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, JmXmcSi.StyledPlayerView, i10, 0);
            try {
                int i18 = JmXmcSi.StyledPlayerView_shutter_background_color;
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i18);
                int color = typedArrayObtainStyledAttributes.getColor(i18, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(JmXmcSi.StyledPlayerView_player_layout_id, i17);
                boolean z18 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerView_use_artwork, true);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(JmXmcSi.StyledPlayerView_default_artwork, 0);
                boolean z19 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerView_use_controller, true);
                int i19 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.StyledPlayerView_surface_type, 1);
                int i20 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.StyledPlayerView_resize_mode, 0);
                int i21 = typedArrayObtainStyledAttributes.getInt(JmXmcSi.StyledPlayerView_show_timeout, 5000);
                boolean z20 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerView_hide_on_touch, true);
                boolean z21 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerView_auto_show, true);
                integer = typedArrayObtainStyledAttributes.getInteger(JmXmcSi.StyledPlayerView_show_buffering, 0);
                this.qLTwSRg = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerView_keep_content_on_player_reset, this.qLTwSRg);
                boolean z22 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.StyledPlayerView_hide_during_ads, true);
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
        this.vo5p9AUA = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            nyeBEo(aspectRatioFrameLayout, i13);
        }
        View viewFindViewById = findViewById(U080F.exo_shutter);
        this.gmzPK = viewFindViewById;
        if (viewFindViewById != null && z14) {
            viewFindViewById.setBackgroundColor(i14);
        }
        if (aspectRatioFrameLayout != null && i11 != 0) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i11 == 2) {
                this.zYD7SXW6 = new TextureView(context);
            } else {
                if (i11 == 3) {
                    try {
                        int i22 = SphericalGLSurfaceView.bBHqyf;
                        this.zYD7SXW6 = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                        z17 = true;
                    } catch (Exception e10) {
                        throw new IllegalStateException("spherical_gl_surface_view requires an ExoPlayer dependency", e10);
                    }
                } else if (i11 != 4) {
                    this.zYD7SXW6 = new SurfaceView(context);
                } else {
                    try {
                        int i23 = VideoDecoderGLSurfaceView.vo5p9AUA;
                        this.zYD7SXW6 = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e11) {
                        throw new IllegalStateException("video_decoder_gl_surface_view requires an ExoPlayer dependency", e11);
                    }
                }
                this.zYD7SXW6.setLayoutParams(layoutParams);
                this.zYD7SXW6.setOnClickListener(mY3jR);
                this.zYD7SXW6.setClickable(false);
                aspectRatioFrameLayout.addView(this.zYD7SXW6, 0);
                z16 = z17;
            }
            z17 = false;
            this.zYD7SXW6.setLayoutParams(layoutParams);
            this.zYD7SXW6.setOnClickListener(mY3jR);
            this.zYD7SXW6.setClickable(false);
            aspectRatioFrameLayout.addView(this.zYD7SXW6, 0);
            z16 = z17;
        } else {
            this.zYD7SXW6 = null;
            z16 = false;
        }
        this.xINpNt2d = z16;
        this.zigsCJW = (FrameLayout) findViewById(U080F.exo_ad_overlay);
        this.ca3iT = (FrameLayout) findViewById(U080F.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(U080F.exo_artwork);
        this.fdmP9GD = imageView2;
        this.sRtu3PUY = z12 && imageView2 != null;
        if (i15 != 0) {
            this.ytgMq = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i15);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(U080F.exo_subtitles);
        this.vskcqLTQ = subtitleView;
        if (subtitleView != null) {
            subtitleView.setUserDefaultStyle();
            subtitleView.setUserDefaultTextSize();
        }
        View viewFindViewById2 = findViewById(U080F.exo_buffering);
        this.pz7TsV = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.lw3QOa = integer;
        TextView textView = (TextView) findViewById(U080F.exo_error_message);
        this.dNE3s = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        int i24 = U080F.exo_controller;
        StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) findViewById(i24);
        View viewFindViewById3 = findViewById(U080F.exo_controller_placeholder);
        if (styledPlayerControlView != null) {
            this.i2VlO = styledPlayerControlView;
            i16 = 0;
        } else if (viewFindViewById3 != null) {
            i16 = 0;
            StyledPlayerControlView styledPlayerControlView2 = new StyledPlayerControlView(context, null, 0, attributeSet);
            this.i2VlO = styledPlayerControlView2;
            styledPlayerControlView2.setId(i24);
            styledPlayerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(styledPlayerControlView2, iIndexOfChild);
        } else {
            i16 = 0;
            this.i2VlO = null;
        }
        StyledPlayerControlView styledPlayerControlView3 = this.i2VlO;
        this.nhkrxQ = styledPlayerControlView3 != null ? i12 : i16;
        this.lxTJQA = z11;
        this.gzG2nSGx = z10;
        this.aunfN = z15;
        this.xnFvJEz = (!z13 || styledPlayerControlView3 == null) ? i16 : 1;
        if (styledPlayerControlView3 != null) {
            styledPlayerControlView3.htsFy();
            this.i2VlO.rrOpSI(mY3jR);
        }
        ceTXybVl();
    }
}
