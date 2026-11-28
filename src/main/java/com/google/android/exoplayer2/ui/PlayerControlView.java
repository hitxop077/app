package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.MHwrO;
import com.google.android.exoplayer2.OhhnIqrf;
import java.util.Arrays;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class PlayerControlView extends FrameLayout {
    public final Drawable aunfN;
    public final TextView bBHqyf;
    public final String c7YX1WU9;
    public final StringBuilder cOkM2;
    public final TextView ca3iT;
    public final ImageView dNE3s;
    public boolean dUMDR3;
    public final Drawable egwiL;
    public final View fdmP9GD;
    public long fhDfH;
    public boolean gWHlGdCk;
    public final View gmzPK;
    public final Drawable gzG2nSGx;
    public final float hPPIn;
    public final ImageView i2VlO;
    public boolean iAc5tE;
    public boolean iKLSkMU1;
    public boolean[] jG3Kcwxd;
    public final Drawable jac3rpKK;
    public boolean jjhZYMmG;
    public final Runnable kEFka3;
    public int kTQyJgB;
    public long lMYBjm1Z;
    public final FgkUs1.LNd998w lw3QOa;
    public final String lxTJQA;
    public boolean mmRtg;
    public final Drawable nhkrxQ;
    public final RFQ3AA8 njNibPNp;
    public long[] pLwVUFgf;
    public boolean pl7gz;
    public final View pz7TsV;
    public boolean qIFPdAS;
    public final Runnable qLTwSRg;
    public int qfNLGfG;
    public long rIHX3;
    public MHwrO rNBr2J6;
    public long[] rVVCuD;
    public final Formatter sRtu3PUY;
    public final float tEbMphw;
    public final String tsE7SX;
    public final String unpHX;
    public boolean utI2b6;
    public final CopyOnWriteArrayList vo5p9AUA;
    public final View vskcqLTQ;
    public final String vzUOf;
    public boolean[] x7Pg0Y;
    public int xDFeab8G;
    public final View xINpNt2d;
    public long xKNXp;
    public final AL02fFI xnFvJEz;
    public final FgkUs1.AAnYcst ytgMq;
    public final View zYD7SXW6;
    public final View zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static boolean eszJ2B0a(View view) {
            return view.isAccessibilityFocused();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void yxejkub(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements MHwrO.LNd998w, AL02fFI.MY3jR, View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // com.google.android.exoplayer2.ui.AL02fFI.MY3jR
        public void bsO5Vo(AL02fFI aL02fFI, long j10) {
            PlayerControlView.this.jjhZYMmG = true;
            if (PlayerControlView.this.bBHqyf != null) {
                PlayerControlView.this.bBHqyf.setText(t3jmd7k.YcaGN.oqgjooY(PlayerControlView.this.cOkM2, PlayerControlView.this.sRtu3PUY, j10));
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MHwrO mHwrO = PlayerControlView.this.rNBr2J6;
            if (mHwrO == null) {
                return;
            }
            if (PlayerControlView.this.zYD7SXW6 == view) {
                mHwrO.yiLiUsMh();
                return;
            }
            if (PlayerControlView.this.gmzPK == view) {
                mHwrO.sgXstV();
                return;
            }
            if (PlayerControlView.this.vskcqLTQ == view) {
                if (mHwrO.oZ7qYn() != 4) {
                    mHwrO.egsKh();
                    return;
                }
                return;
            }
            if (PlayerControlView.this.pz7TsV == view) {
                mHwrO.cn2fu();
                return;
            }
            if (PlayerControlView.this.xINpNt2d == view) {
                PlayerControlView.this.wtGiK9b(mHwrO);
                return;
            }
            if (PlayerControlView.this.fdmP9GD == view) {
                PlayerControlView.this.nyeBEo(mHwrO);
            } else if (PlayerControlView.this.dNE3s == view) {
                mHwrO.zlPyDfl(t3jmd7k.Qq2TyU2J.eszJ2B0a(mHwrO.fk0tr(), PlayerControlView.this.qfNLGfG));
            } else if (PlayerControlView.this.i2VlO == view) {
                mHwrO.c1pvtY(!mHwrO.supclA());
            }
        }

        @Override // com.google.android.exoplayer2.MHwrO.LNd998w
        public void onEvents(MHwrO mHwrO, MHwrO.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8.aXYSYCVY(4, 5)) {
                PlayerControlView.this.hOK23P5();
            }
            if (rfq3aa8.aXYSYCVY(4, 5, 7)) {
                PlayerControlView.this.yiLiUsMh();
            }
            if (rfq3aa8.eszJ2B0a(8)) {
                PlayerControlView.this.gOqrBax();
            }
            if (rfq3aa8.eszJ2B0a(9)) {
                PlayerControlView.this.bzHsCEa();
            }
            if (rfq3aa8.aXYSYCVY(8, 9, 11, 0, 13)) {
                PlayerControlView.this.rrOpSI();
            }
            if (rfq3aa8.aXYSYCVY(11, 0)) {
                PlayerControlView.this.jNLC3lHE();
            }
        }

        @Override // com.google.android.exoplayer2.ui.AL02fFI.MY3jR
        public void oyaOvpOs(AL02fFI aL02fFI, long j10) {
            if (PlayerControlView.this.bBHqyf != null) {
                PlayerControlView.this.bBHqyf.setText(t3jmd7k.YcaGN.oqgjooY(PlayerControlView.this.cOkM2, PlayerControlView.this.sRtu3PUY, j10));
            }
        }

        @Override // com.google.android.exoplayer2.ui.AL02fFI.MY3jR
        public void yxejkub(AL02fFI aL02fFI, long j10, boolean z10) {
            PlayerControlView.this.jjhZYMmG = false;
            if (z10 || PlayerControlView.this.rNBr2J6 == null) {
                return;
            }
            PlayerControlView playerControlView = PlayerControlView.this;
            playerControlView.ydGaB1bU(playerControlView.rNBr2J6, j10);
        }
    }

    static {
        OhhnIqrf.eszJ2B0a("goog.exo.ui");
    }

    public PlayerControlView(Context context) {
        this(context, null);
    }

    public static boolean egsKh(int i10) {
        return i10 == 90 || i10 == 89 || i10 == 85 || i10 == 79 || i10 == 126 || i10 == 127 || i10 == 87 || i10 == 88;
    }

    public static int gA0EO(TypedArray typedArray, int i10) {
        return typedArray.getInt(JmXmcSi.PlayerControlView_repeat_toggle_modes, i10);
    }

    public static boolean mK94T(FgkUs1 fgkUs1, FgkUs1.LNd998w lNd998w) {
        if (fgkUs1.oyaOvpOs() > 100) {
            return false;
        }
        int iOyaOvpOs = fgkUs1.oyaOvpOs();
        for (int i10 = 0; i10 < iOyaOvpOs; i10++) {
            if (fgkUs1.jAM6dcNA(i10, lNd998w).xnFvJEz == -9223372036854775807L) {
                return false;
            }
        }
        return true;
    }

    public final boolean aNB31q() {
        MHwrO mHwrO = this.rNBr2J6;
        return (mHwrO == null || mHwrO.oZ7qYn() == 4 || this.rNBr2J6.oZ7qYn() == 1 || !this.rNBr2J6.sMxPLer()) ? false : true;
    }

    public final void bzHsCEa() {
        ImageView imageView;
        if (ceTXybVl() && this.gWHlGdCk && (imageView = this.i2VlO) != null) {
            MHwrO mHwrO = this.rNBr2J6;
            if (!this.qIFPdAS) {
                m7KrVcu(false, false, imageView);
                return;
            }
            if (mHwrO == null) {
                m7KrVcu(true, false, imageView);
                this.i2VlO.setImageDrawable(this.egwiL);
                this.i2VlO.setContentDescription(this.tsE7SX);
            } else {
                m7KrVcu(true, true, imageView);
                this.i2VlO.setImageDrawable(mHwrO.supclA() ? this.jac3rpKK : this.egwiL);
                this.i2VlO.setContentDescription(mHwrO.supclA() ? this.vzUOf : this.tsE7SX);
            }
        }
    }

    public boolean ceTXybVl() {
        return getVisibility() == 0;
    }

    public void d3penA(N1vNRFSd n1vNRFSd) {
        this.vo5p9AUA.remove(n1vNRFSd);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return eTQUrp(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            removeCallbacks(this.kEFka3);
        } else if (motionEvent.getAction() == 1) {
            z3luKc();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void eImdmIyv(N1vNRFSd n1vNRFSd) {
        t3jmd7k.MY3jR.ivfTYNl(n1vNRFSd);
        this.vo5p9AUA.add(n1vNRFSd);
    }

    public boolean eTQUrp(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        MHwrO mHwrO = this.rNBr2J6;
        if (mHwrO == null || !egsKh(keyCode)) {
            return false;
        }
        if (keyEvent.getAction() != 0) {
            return true;
        }
        if (keyCode == 90) {
            if (mHwrO.oZ7qYn() == 4) {
                return true;
            }
            mHwrO.egsKh();
            return true;
        }
        if (keyCode == 89) {
            mHwrO.cn2fu();
            return true;
        }
        if (keyEvent.getRepeatCount() != 0) {
            return true;
        }
        if (keyCode == 79 || keyCode == 85) {
            jdF33N(mHwrO);
            return true;
        }
        if (keyCode == 87) {
            mHwrO.yiLiUsMh();
            return true;
        }
        if (keyCode == 88) {
            mHwrO.sgXstV();
            return true;
        }
        if (keyCode == 126) {
            wtGiK9b(mHwrO);
            return true;
        }
        if (keyCode != 127) {
            return true;
        }
        nyeBEo(mHwrO);
        return true;
    }

    public final void f4bPf() {
        View view;
        View view2;
        boolean zANB31q = aNB31q();
        if (!zANB31q && (view2 = this.xINpNt2d) != null) {
            view2.sendAccessibilityEvent(8);
        } else {
            if (!zANB31q || (view = this.fdmP9GD) == null) {
                return;
            }
            view.sendAccessibilityEvent(8);
        }
    }

    public void fIz14cTt() {
        if (!ceTXybVl()) {
            setVisibility(0);
            Iterator it2 = this.vo5p9AUA.iterator();
            while (it2.hasNext()) {
                ((N1vNRFSd) it2.next()).yxejkub(getVisibility());
            }
            sVizei();
            myMyVU();
            f4bPf();
        }
        z3luKc();
    }

    public void fk0tr() {
        if (ceTXybVl()) {
            setVisibility(8);
            Iterator it2 = this.vo5p9AUA.iterator();
            while (it2.hasNext()) {
                ((N1vNRFSd) it2.next()).yxejkub(getVisibility());
            }
            removeCallbacks(this.qLTwSRg);
            removeCallbacks(this.kEFka3);
            this.rIHX3 = -9223372036854775807L;
        }
    }

    public final void gOqrBax() {
        ImageView imageView;
        if (ceTXybVl() && this.gWHlGdCk && (imageView = this.dNE3s) != null) {
            if (this.qfNLGfG == 0) {
                m7KrVcu(false, false, imageView);
                return;
            }
            MHwrO mHwrO = this.rNBr2J6;
            if (mHwrO == null) {
                m7KrVcu(true, false, imageView);
                this.dNE3s.setImageDrawable(this.nhkrxQ);
                this.dNE3s.setContentDescription(this.lxTJQA);
                return;
            }
            m7KrVcu(true, true, imageView);
            int iFk0tr = mHwrO.fk0tr();
            if (iFk0tr == 0) {
                this.dNE3s.setImageDrawable(this.nhkrxQ);
                this.dNE3s.setContentDescription(this.lxTJQA);
            } else if (iFk0tr == 1) {
                this.dNE3s.setImageDrawable(this.gzG2nSGx);
                this.dNE3s.setContentDescription(this.c7YX1WU9);
            } else if (iFk0tr == 2) {
                this.dNE3s.setImageDrawable(this.aunfN);
                this.dNE3s.setContentDescription(this.unpHX);
            }
            this.dNE3s.setVisibility(0);
        }
    }

    public MHwrO getPlayer() {
        return this.rNBr2J6;
    }

    public int getRepeatToggleModes() {
        return this.qfNLGfG;
    }

    public boolean getShowShuffleButton() {
        return this.qIFPdAS;
    }

    public int getShowTimeoutMs() {
        return this.xDFeab8G;
    }

    public boolean getShowVrButton() {
        View view = this.zigsCJW;
        return view != null && view.getVisibility() == 0;
    }

    public final void hOK23P5() {
        boolean z10;
        boolean z11;
        if (ceTXybVl() && this.gWHlGdCk) {
            boolean zANB31q = aNB31q();
            View view = this.xINpNt2d;
            boolean z12 = true;
            if (view != null) {
                z10 = zANB31q && view.isFocused();
                if (t3jmd7k.YcaGN.eszJ2B0a < 21) {
                    z11 = z10;
                } else {
                    z11 = zANB31q && AAnYcst.eszJ2B0a(this.xINpNt2d);
                }
                this.xINpNt2d.setVisibility(zANB31q ? 8 : 0);
            } else {
                z10 = false;
                z11 = false;
            }
            View view2 = this.fdmP9GD;
            if (view2 != null) {
                z10 |= !zANB31q && view2.isFocused();
                if (t3jmd7k.YcaGN.eszJ2B0a < 21) {
                    z12 = z10;
                } else if (zANB31q || !AAnYcst.eszJ2B0a(this.fdmP9GD)) {
                    z12 = false;
                }
                z11 |= z12;
                this.fdmP9GD.setVisibility(zANB31q ? 0 : 8);
            }
            if (z10) {
                myMyVU();
            }
            if (z11) {
                f4bPf();
            }
        }
    }

    public final void jNLC3lHE() {
        int i10;
        FgkUs1.LNd998w lNd998w;
        long j10;
        MHwrO mHwrO = this.rNBr2J6;
        if (mHwrO == null) {
            return;
        }
        boolean z10 = true;
        this.iAc5tE = this.mmRtg && mK94T(mHwrO.rrOpSI(), this.lw3QOa);
        long j11 = 0;
        this.lMYBjm1Z = 0L;
        FgkUs1 fgkUs1RrOpSI = mHwrO.rrOpSI();
        if (fgkUs1RrOpSI.n84TFkA9()) {
            i10 = 0;
        } else {
            int iBaBvqf = mHwrO.baBvqf();
            boolean z11 = this.iAc5tE;
            int i11 = z11 ? 0 : iBaBvqf;
            int iOyaOvpOs = z11 ? fgkUs1RrOpSI.oyaOvpOs() - 1 : iBaBvqf;
            i10 = 0;
            long j12 = 0;
            while (i11 <= iOyaOvpOs) {
                if (i11 == iBaBvqf) {
                    this.lMYBjm1Z = t3jmd7k.YcaGN.rD35B(j12);
                }
                fgkUs1RrOpSI.jAM6dcNA(i11, this.lw3QOa);
                FgkUs1.LNd998w lNd998w2 = this.lw3QOa;
                if (lNd998w2.xnFvJEz == -9223372036854775807L) {
                    t3jmd7k.MY3jR.osx7Pl0E(this.iAc5tE ^ z10);
                    break;
                }
                int i12 = lNd998w2.cOkM2;
                while (true) {
                    lNd998w = this.lw3QOa;
                    if (i12 <= lNd998w.sRtu3PUY) {
                        fgkUs1RrOpSI.zPJpxWz(i12, this.ytgMq);
                        int iJAM6dcNA = this.ytgMq.jAM6dcNA();
                        int iOsx7Pl0E = this.ytgMq.osx7Pl0E();
                        while (iJAM6dcNA < iOsx7Pl0E) {
                            long jRjljd6i = this.ytgMq.rjljd6i(iJAM6dcNA);
                            if (jRjljd6i == Long.MIN_VALUE) {
                                j10 = j11;
                                long j13 = this.ytgMq.zYD7SXW6;
                                if (j13 != -9223372036854775807L) {
                                    jRjljd6i = j13;
                                }
                                iJAM6dcNA++;
                                j11 = j10;
                            } else {
                                j10 = j11;
                            }
                            long jRJCQt16 = jRjljd6i + this.ytgMq.rJCQt16();
                            if (jRJCQt16 >= j10) {
                                long[] jArr = this.rVVCuD;
                                if (i10 == jArr.length) {
                                    int length = jArr.length == 0 ? 1 : jArr.length * 2;
                                    this.rVVCuD = Arrays.copyOf(jArr, length);
                                    this.jG3Kcwxd = Arrays.copyOf(this.jG3Kcwxd, length);
                                }
                                this.rVVCuD[i10] = t3jmd7k.YcaGN.rD35B(j12 + jRJCQt16);
                                this.jG3Kcwxd[i10] = this.ytgMq.rtsRj(iJAM6dcNA);
                                i10++;
                            }
                            iJAM6dcNA++;
                            j11 = j10;
                        }
                        i12++;
                    }
                }
                j12 += lNd998w.xnFvJEz;
                i11++;
                j11 = j11;
                z10 = true;
            }
            j11 = j12;
        }
        long jRD35B = t3jmd7k.YcaGN.rD35B(j11);
        TextView textView = this.ca3iT;
        if (textView != null) {
            textView.setText(t3jmd7k.YcaGN.oqgjooY(this.cOkM2, this.sRtu3PUY, jRD35B));
        }
        AL02fFI aL02fFI = this.xnFvJEz;
        if (aL02fFI != null) {
            aL02fFI.setDuration(jRD35B);
            int length2 = this.pLwVUFgf.length;
            int i13 = i10 + length2;
            long[] jArr2 = this.rVVCuD;
            if (i13 > jArr2.length) {
                this.rVVCuD = Arrays.copyOf(jArr2, i13);
                this.jG3Kcwxd = Arrays.copyOf(this.jG3Kcwxd, i13);
            }
            System.arraycopy(this.pLwVUFgf, 0, this.rVVCuD, i10, length2);
            System.arraycopy(this.x7Pg0Y, 0, this.jG3Kcwxd, i10, length2);
            this.xnFvJEz.setAdGroupTimesMs(this.rVVCuD, this.jG3Kcwxd, i13);
        }
        yiLiUsMh();
    }

    public final void jdF33N(MHwrO mHwrO) {
        int iOZ7qYn = mHwrO.oZ7qYn();
        if (iOZ7qYn == 1 || iOZ7qYn == 4 || !mHwrO.sMxPLer()) {
            wtGiK9b(mHwrO);
        } else {
            nyeBEo(mHwrO);
        }
    }

    public final void m7KrVcu(boolean z10, boolean z11, View view) {
        if (view == null) {
            return;
        }
        view.setEnabled(z11);
        view.setAlpha(z11 ? this.hPPIn : this.tEbMphw);
        view.setVisibility(z10 ? 0 : 8);
    }

    public final void myMyVU() {
        View view;
        View view2;
        boolean zANB31q = aNB31q();
        if (!zANB31q && (view2 = this.xINpNt2d) != null) {
            view2.requestFocus();
        } else {
            if (!zANB31q || (view = this.fdmP9GD) == null) {
                return;
            }
            view.requestFocus();
        }
    }

    public final void nyeBEo(MHwrO mHwrO) {
        mHwrO.eszJ2B0a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.gWHlGdCk = true;
        long j10 = this.rIHX3;
        if (j10 != -9223372036854775807L) {
            long jUptimeMillis = j10 - SystemClock.uptimeMillis();
            if (jUptimeMillis <= 0) {
                fk0tr();
            } else {
                postDelayed(this.kEFka3, jUptimeMillis);
            }
        } else if (ceTXybVl()) {
            z3luKc();
        }
        sVizei();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.gWHlGdCk = false;
        removeCallbacks(this.qLTwSRg);
        removeCallbacks(this.kEFka3);
    }

    public final void rrOpSI() {
        boolean zOyaOvpOs;
        boolean zOyaOvpOs2;
        boolean zOyaOvpOs3;
        boolean zOyaOvpOs4;
        boolean zOyaOvpOs5;
        if (ceTXybVl() && this.gWHlGdCk) {
            MHwrO mHwrO = this.rNBr2J6;
            if (mHwrO != null) {
                zOyaOvpOs = mHwrO.oyaOvpOs(5);
                zOyaOvpOs3 = mHwrO.oyaOvpOs(7);
                zOyaOvpOs4 = mHwrO.oyaOvpOs(11);
                zOyaOvpOs5 = mHwrO.oyaOvpOs(12);
                zOyaOvpOs2 = mHwrO.oyaOvpOs(9);
            } else {
                zOyaOvpOs = false;
                zOyaOvpOs2 = false;
                zOyaOvpOs3 = false;
                zOyaOvpOs4 = false;
                zOyaOvpOs5 = false;
            }
            m7KrVcu(this.dUMDR3, zOyaOvpOs3, this.gmzPK);
            m7KrVcu(this.iKLSkMU1, zOyaOvpOs4, this.pz7TsV);
            m7KrVcu(this.pl7gz, zOyaOvpOs5, this.vskcqLTQ);
            m7KrVcu(this.utI2b6, zOyaOvpOs2, this.zYD7SXW6);
            AL02fFI aL02fFI = this.xnFvJEz;
            if (aL02fFI != null) {
                aL02fFI.setEnabled(zOyaOvpOs);
            }
        }
    }

    public final void sVizei() {
        hOK23P5();
        rrOpSI();
        gOqrBax();
        bzHsCEa();
        jNLC3lHE();
    }

    public void setExtraAdGroupMarkers(long[] jArr, boolean[] zArr) {
        if (jArr == null) {
            this.pLwVUFgf = new long[0];
            this.x7Pg0Y = new boolean[0];
        } else {
            boolean[] zArr2 = (boolean[]) t3jmd7k.MY3jR.ivfTYNl(zArr);
            t3jmd7k.MY3jR.eszJ2B0a(jArr.length == zArr2.length);
            this.pLwVUFgf = jArr;
            this.x7Pg0Y = zArr2;
        }
        jNLC3lHE();
    }

    public void setPlayer(MHwrO mHwrO) {
        t3jmd7k.MY3jR.osx7Pl0E(Looper.myLooper() == Looper.getMainLooper());
        t3jmd7k.MY3jR.eszJ2B0a(mHwrO == null || mHwrO.hOK23P5() == Looper.getMainLooper());
        MHwrO mHwrO2 = this.rNBr2J6;
        if (mHwrO2 == mHwrO) {
            return;
        }
        if (mHwrO2 != null) {
            mHwrO2.uTIfLNK0(this.njNibPNp);
        }
        this.rNBr2J6 = mHwrO;
        if (mHwrO != null) {
            mHwrO.dhljW(this.njNibPNp);
        }
        sVizei();
    }

    public void setRepeatToggleModes(int i10) {
        this.qfNLGfG = i10;
        MHwrO mHwrO = this.rNBr2J6;
        if (mHwrO != null) {
            int iFk0tr = mHwrO.fk0tr();
            if (i10 == 0 && iFk0tr != 0) {
                this.rNBr2J6.zlPyDfl(0);
            } else if (i10 == 1 && iFk0tr == 2) {
                this.rNBr2J6.zlPyDfl(1);
            } else if (i10 == 2 && iFk0tr == 1) {
                this.rNBr2J6.zlPyDfl(2);
            }
        }
        gOqrBax();
    }

    public void setShowFastForwardButton(boolean z10) {
        this.pl7gz = z10;
        rrOpSI();
    }

    public void setShowMultiWindowTimeBar(boolean z10) {
        this.mmRtg = z10;
        jNLC3lHE();
    }

    public void setShowNextButton(boolean z10) {
        this.utI2b6 = z10;
        rrOpSI();
    }

    public void setShowPreviousButton(boolean z10) {
        this.dUMDR3 = z10;
        rrOpSI();
    }

    public void setShowRewindButton(boolean z10) {
        this.iKLSkMU1 = z10;
        rrOpSI();
    }

    public void setShowShuffleButton(boolean z10) {
        this.qIFPdAS = z10;
        bzHsCEa();
    }

    public void setShowTimeoutMs(int i10) {
        this.xDFeab8G = i10;
        if (ceTXybVl()) {
            z3luKc();
        }
    }

    public void setShowVrButton(boolean z10) {
        View view = this.zigsCJW;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setTimeBarMinUpdateInterval(int i10) {
        this.kTQyJgB = t3jmd7k.YcaGN.mTWLV(i10, 16, 1000);
    }

    public void setVrButtonListener(View.OnClickListener onClickListener) {
        View view = this.zigsCJW;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            m7KrVcu(getShowVrButton(), onClickListener != null, this.zigsCJW);
        }
    }

    public final void sgXstV(MHwrO mHwrO, int i10, long j10) {
        mHwrO.bzHsCEa(i10, j10);
    }

    public final void wtGiK9b(MHwrO mHwrO) {
        int iOZ7qYn = mHwrO.oZ7qYn();
        if (iOZ7qYn == 1) {
            mHwrO.dUI84();
        } else if (iOZ7qYn == 4) {
            sgXstV(mHwrO, mHwrO.baBvqf(), -9223372036854775807L);
        }
        mHwrO.zDWsfFRp();
    }

    public final void ydGaB1bU(MHwrO mHwrO, long j10) {
        int iBaBvqf;
        FgkUs1 fgkUs1RrOpSI = mHwrO.rrOpSI();
        if (this.iAc5tE && !fgkUs1RrOpSI.n84TFkA9()) {
            int iOyaOvpOs = fgkUs1RrOpSI.oyaOvpOs();
            iBaBvqf = 0;
            while (true) {
                long jDUI84 = fgkUs1RrOpSI.jAM6dcNA(iBaBvqf, this.lw3QOa).dUI84();
                if (j10 < jDUI84) {
                    break;
                }
                if (iBaBvqf == iOyaOvpOs - 1) {
                    j10 = jDUI84;
                    break;
                } else {
                    j10 -= jDUI84;
                    iBaBvqf++;
                }
            }
        } else {
            iBaBvqf = mHwrO.baBvqf();
        }
        sgXstV(mHwrO, iBaBvqf, j10);
        yiLiUsMh();
    }

    public final void yiLiUsMh() {
        long jHtsFy;
        long jZ3luKc;
        if (ceTXybVl() && this.gWHlGdCk) {
            MHwrO mHwrO = this.rNBr2J6;
            if (mHwrO != null) {
                jHtsFy = this.lMYBjm1Z + mHwrO.htsFy();
                jZ3luKc = this.lMYBjm1Z + mHwrO.z3luKc();
            } else {
                jHtsFy = 0;
                jZ3luKc = 0;
            }
            boolean z10 = jHtsFy != this.fhDfH;
            this.fhDfH = jHtsFy;
            this.xKNXp = jZ3luKc;
            TextView textView = this.bBHqyf;
            if (textView != null && !this.jjhZYMmG && z10) {
                textView.setText(t3jmd7k.YcaGN.oqgjooY(this.cOkM2, this.sRtu3PUY, jHtsFy));
            }
            AL02fFI aL02fFI = this.xnFvJEz;
            if (aL02fFI != null) {
                aL02fFI.setPosition(jHtsFy);
                this.xnFvJEz.setBufferedPosition(jZ3luKc);
            }
            removeCallbacks(this.qLTwSRg);
            int iOZ7qYn = mHwrO == null ? 1 : mHwrO.oZ7qYn();
            if (mHwrO == null || !mHwrO.gA0EO()) {
                if (iOZ7qYn == 4 || iOZ7qYn == 1) {
                    return;
                }
                postDelayed(this.qLTwSRg, 1000L);
                return;
            }
            AL02fFI aL02fFI2 = this.xnFvJEz;
            long jMin = Math.min(aL02fFI2 != null ? aL02fFI2.getPreferredUpdateDelay() : 1000L, 1000 - (jHtsFy % 1000));
            float f10 = mHwrO.osx7Pl0E().njNibPNp;
            postDelayed(this.qLTwSRg, t3jmd7k.YcaGN.rJCQt16(f10 > 0.0f ? (long) (jMin / f10) : 1000L, this.kTQyJgB, 1000L));
        }
    }

    public final void z3luKc() {
        removeCallbacks(this.kEFka3);
        if (this.xDFeab8G <= 0) {
            this.rIHX3 = -9223372036854775807L;
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i10 = this.xDFeab8G;
        this.rIHX3 = jUptimeMillis + ((long) i10);
        if (this.gWHlGdCk) {
            postDelayed(this.kEFka3, i10);
        }
    }

    public PlayerControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, attributeSet);
    }

    public PlayerControlView(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2) {
        super(context, attributeSet, i10);
        int resourceId = Gyx10a.exo_player_control_view;
        this.xDFeab8G = 5000;
        this.qfNLGfG = 0;
        this.kTQyJgB = 200;
        this.rIHX3 = -9223372036854775807L;
        this.iKLSkMU1 = true;
        this.pl7gz = true;
        this.dUMDR3 = true;
        this.utI2b6 = true;
        this.qIFPdAS = false;
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, JmXmcSi.PlayerControlView, i10, 0);
            try {
                this.xDFeab8G = typedArrayObtainStyledAttributes.getInt(JmXmcSi.PlayerControlView_show_timeout, this.xDFeab8G);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(JmXmcSi.PlayerControlView_controller_layout_id, resourceId);
                this.qfNLGfG = gA0EO(typedArrayObtainStyledAttributes, this.qfNLGfG);
                this.iKLSkMU1 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerControlView_show_rewind_button, this.iKLSkMU1);
                this.pl7gz = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerControlView_show_fastforward_button, this.pl7gz);
                this.dUMDR3 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerControlView_show_previous_button, this.dUMDR3);
                this.utI2b6 = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerControlView_show_next_button, this.utI2b6);
                this.qIFPdAS = typedArrayObtainStyledAttributes.getBoolean(JmXmcSi.PlayerControlView_show_shuffle_button, this.qIFPdAS);
                setTimeBarMinUpdateInterval(typedArrayObtainStyledAttributes.getInt(JmXmcSi.PlayerControlView_time_bar_min_update_interval, this.kTQyJgB));
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        this.vo5p9AUA = new CopyOnWriteArrayList();
        this.ytgMq = new FgkUs1.AAnYcst();
        this.lw3QOa = new FgkUs1.LNd998w();
        StringBuilder sb2 = new StringBuilder();
        this.cOkM2 = sb2;
        this.sRtu3PUY = new Formatter(sb2, Locale.getDefault());
        this.rVVCuD = new long[0];
        this.jG3Kcwxd = new boolean[0];
        this.pLwVUFgf = new long[0];
        this.x7Pg0Y = new boolean[0];
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.njNibPNp = rfq3aa8;
        this.qLTwSRg = new Runnable() { // from class: com.google.android.exoplayer2.ui.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.yiLiUsMh();
            }
        };
        this.kEFka3 = new Runnable() { // from class: com.google.android.exoplayer2.ui.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.fk0tr();
            }
        };
        LayoutInflater.from(context).inflate(resourceId, this);
        setDescendantFocusability(262144);
        int i11 = U080F.exo_progress;
        AL02fFI aL02fFI = (AL02fFI) findViewById(i11);
        View viewFindViewById = findViewById(U080F.exo_progress_placeholder);
        if (aL02fFI != null) {
            this.xnFvJEz = aL02fFI;
        } else if (viewFindViewById != null) {
            DefaultTimeBar defaultTimeBar = new DefaultTimeBar(context, null, 0, attributeSet2);
            defaultTimeBar.setId(i11);
            defaultTimeBar.setLayoutParams(viewFindViewById.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById);
            viewGroup.removeView(viewFindViewById);
            viewGroup.addView(defaultTimeBar, iIndexOfChild);
            this.xnFvJEz = defaultTimeBar;
        } else {
            this.xnFvJEz = null;
        }
        this.ca3iT = (TextView) findViewById(U080F.exo_duration);
        this.bBHqyf = (TextView) findViewById(U080F.exo_position);
        AL02fFI aL02fFI2 = this.xnFvJEz;
        if (aL02fFI2 != null) {
            aL02fFI2.eszJ2B0a(rfq3aa8);
        }
        View viewFindViewById2 = findViewById(U080F.exo_play);
        this.xINpNt2d = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById3 = findViewById(U080F.exo_pause);
        this.fdmP9GD = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById4 = findViewById(U080F.exo_prev);
        this.gmzPK = viewFindViewById4;
        if (viewFindViewById4 != null) {
            viewFindViewById4.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById5 = findViewById(U080F.exo_next);
        this.zYD7SXW6 = viewFindViewById5;
        if (viewFindViewById5 != null) {
            viewFindViewById5.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById6 = findViewById(U080F.exo_rew);
        this.pz7TsV = viewFindViewById6;
        if (viewFindViewById6 != null) {
            viewFindViewById6.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById7 = findViewById(U080F.exo_ffwd);
        this.vskcqLTQ = viewFindViewById7;
        if (viewFindViewById7 != null) {
            viewFindViewById7.setOnClickListener(rfq3aa8);
        }
        ImageView imageView = (ImageView) findViewById(U080F.exo_repeat_toggle);
        this.dNE3s = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(rfq3aa8);
        }
        ImageView imageView2 = (ImageView) findViewById(U080F.exo_shuffle);
        this.i2VlO = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(rfq3aa8);
        }
        View viewFindViewById8 = findViewById(U080F.exo_vr);
        this.zigsCJW = viewFindViewById8;
        setShowVrButton(false);
        m7KrVcu(false, false, viewFindViewById8);
        Resources resources = context.getResources();
        this.hPPIn = resources.getInteger(VI3TfJlk.exo_media_button_opacity_percentage_enabled) / 100.0f;
        this.tEbMphw = resources.getInteger(VI3TfJlk.exo_media_button_opacity_percentage_disabled) / 100.0f;
        this.nhkrxQ = resources.getDrawable(VVpVRy.exo_controls_repeat_off);
        this.gzG2nSGx = resources.getDrawable(VVpVRy.exo_controls_repeat_one);
        this.aunfN = resources.getDrawable(VVpVRy.exo_controls_repeat_all);
        this.jac3rpKK = resources.getDrawable(VVpVRy.exo_controls_shuffle_on);
        this.egwiL = resources.getDrawable(VVpVRy.exo_controls_shuffle_off);
        this.lxTJQA = resources.getString(O5Z56VT6.exo_controls_repeat_off_description);
        this.c7YX1WU9 = resources.getString(O5Z56VT6.exo_controls_repeat_one_description);
        this.unpHX = resources.getString(O5Z56VT6.exo_controls_repeat_all_description);
        this.vzUOf = resources.getString(O5Z56VT6.exo_controls_shuffle_on_description);
        this.tsE7SX = resources.getString(O5Z56VT6.exo_controls_shuffle_off_description);
        this.fhDfH = -9223372036854775807L;
        this.xKNXp = -9223372036854775807L;
    }

    public void setProgressUpdateListener(LNd998w lNd998w) {
    }
}
