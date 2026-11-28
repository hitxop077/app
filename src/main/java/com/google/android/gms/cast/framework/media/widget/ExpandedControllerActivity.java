package com.google.android.gms.cast.framework.media.widget;

import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.cast.AdBreakClipInfo;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.framework.media.ImageHints;
import dklu2j7.AfGFIA;
import dklu2j7.Gyx10a;
import dklu2j7.NUIvmoc;
import dklu2j7.O5Z56VT6;
import dklu2j7.Qq2TyU2J;
import gqjl703.AAnYcst;
import java.util.Timer;
import n6gcj6.Bv3FS;
import n6gcj6.GU39Hcg;
import n6gcj6.JQAVH;
import n6gcj6.LNd998w;
import n6gcj6.MY3jR;
import n6gcj6.U080F;
import n6gcj6.VI3TfJlk;
import n6gcj6.W7Cnq5;
import u0o4ehiy.HicDZW;
import u0o4ehiy.Lx1jI;
import u0o4ehiy.VVpVRy;
import uted8rvi.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ExpandedControllerActivity extends AppCompatActivity {
    public CastSeekBar aunfN;
    public int bBHqyf;
    public ImageView c7YX1WU9;
    public int cOkM2;
    public int ca3iT;
    public int dNE3s;
    public View egwiL;
    public int fdmP9GD;
    public TextView gWHlGdCk;
    public int gmzPK;
    public SeekBar gzG2nSGx;
    public View hPPIn;
    public int i2VlO;
    public AAnYcst iAc5tE;
    public String iKLSkMU1;
    public U080F jjhZYMmG;
    public int kEFka3;
    public boolean kTQyJgB;
    public int lw3QOa;
    public ImageView lxTJQA;
    public tawlm.AAnYcst mmRtg;
    public TextView nhkrxQ;
    public int pz7TsV;
    public int qLTwSRg;
    public Timer qfNLGfG;
    public TextView rNBr2J6;
    public int sRtu3PUY;
    public ImageView tEbMphw;
    public TextView tsE7SX;
    public int[] unpHX;
    public int vskcqLTQ;
    public TextView vzUOf;
    public boolean xDFeab8G;
    public int xINpNt2d;
    public int xnFvJEz;
    public int ytgMq;
    public int zYD7SXW6;
    public int zigsCJW;
    public final VI3TfJlk njNibPNp = new u0o4ehiy.U080F(this, null);
    public final RFQ3AA8.MY3jR vo5p9AUA = new VVpVRy(this, null);
    public ImageView[] jac3rpKK = new ImageView[4];

    public final void dPwO8aR(RFQ3AA8 rfq3aa8) {
        MediaStatus mediaStatusRjljd6i;
        if (this.xDFeab8G || (mediaStatusRjljd6i = rfq3aa8.rjljd6i()) == null || rfq3aa8.q1ORKN()) {
            return;
        }
        this.rNBr2J6.setVisibility(8);
        this.gWHlGdCk.setVisibility(8);
        AdBreakClipInfo adBreakClipInfoYxejkub = mediaStatusRjljd6i.yxejkub();
        if (adBreakClipInfoYxejkub == null || adBreakClipInfoYxejkub.kD6QDVn() == -1) {
            return;
        }
        if (!this.kTQyJgB) {
            Lx1jI lx1jI = new Lx1jI(this, rfq3aa8);
            Timer timer = new Timer();
            this.qfNLGfG = timer;
            timer.scheduleAtFixedRate(lx1jI, 0L, 500L);
            this.kTQyJgB = true;
        }
        float fKD6QDVn = adBreakClipInfoYxejkub.kD6QDVn() - rfq3aa8.eLbhX59K();
        if (fKD6QDVn > 0.0f) {
            this.gWHlGdCk.setVisibility(0);
            this.gWHlGdCk.setText(getResources().getString(n6gcj6.Lx1jI.cast_expanded_controller_skip_ad_text, Integer.valueOf((int) Math.ceil(fKD6QDVn / 1000.0f))));
            this.rNBr2J6.setClickable(false);
        } else {
            if (this.kTQyJgB) {
                this.qfNLGfG.cancel();
                this.kTQyJgB = false;
            }
            this.rNBr2J6.setVisibility(0);
            this.rNBr2J6.setClickable(true);
        }
    }

    public final void dalcauvV(String str) {
        this.mmRtg.zDWsfFRp(Uri.parse(str));
        this.hPPIn.setVisibility(8);
    }

    public final void f65E22u() {
        this.jjhZYMmG.eLbhX59K();
        this.nhkrxQ.setText("");
    }

    public final void jeZdGEk(View view, int i10, int i11, AAnYcst aAnYcst) {
        ImageView imageView = (ImageView) view.findViewById(i10);
        if (i11 == GU39Hcg.cast_button_type_empty) {
            imageView.setVisibility(4);
            return;
        }
        if (i11 == GU39Hcg.cast_button_type_play_pause_toggle) {
            imageView.setBackgroundResource(this.gmzPK);
            Drawable drawableAXYSYCVY = u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.xINpNt2d);
            Drawable drawableAXYSYCVY2 = u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.zYD7SXW6);
            Drawable drawableAXYSYCVY3 = u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.fdmP9GD);
            imageView.setImageDrawable(drawableAXYSYCVY2);
            aAnYcst.eLbhX59K(imageView, drawableAXYSYCVY2, drawableAXYSYCVY, drawableAXYSYCVY3, null, false);
            return;
        }
        if (i11 == GU39Hcg.cast_button_type_skip_previous) {
            imageView.setBackgroundResource(this.gmzPK);
            imageView.setImageDrawable(u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.vskcqLTQ));
            imageView.setContentDescription(getResources().getString(n6gcj6.Lx1jI.cast_skip_prev));
            aAnYcst.zPJpxWz(imageView, 0);
            return;
        }
        if (i11 == GU39Hcg.cast_button_type_skip_next) {
            imageView.setBackgroundResource(this.gmzPK);
            imageView.setImageDrawable(u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.pz7TsV));
            imageView.setContentDescription(getResources().getString(n6gcj6.Lx1jI.cast_skip_next));
            aAnYcst.rjljd6i(imageView, 0);
            return;
        }
        if (i11 == GU39Hcg.cast_button_type_rewind_30_seconds) {
            imageView.setBackgroundResource(this.gmzPK);
            imageView.setImageDrawable(u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.dNE3s));
            imageView.setContentDescription(getResources().getString(n6gcj6.Lx1jI.cast_rewind_30));
            aAnYcst.oZ7qYn(imageView, 30000L);
            return;
        }
        if (i11 == GU39Hcg.cast_button_type_forward_30_seconds) {
            imageView.setBackgroundResource(this.gmzPK);
            imageView.setImageDrawable(u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.i2VlO));
            imageView.setContentDescription(getResources().getString(n6gcj6.Lx1jI.cast_forward_30));
            aAnYcst.osx7Pl0E(imageView, 30000L);
            return;
        }
        if (i11 == GU39Hcg.cast_button_type_mute_toggle) {
            imageView.setBackgroundResource(this.gmzPK);
            imageView.setImageDrawable(u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.zigsCJW));
            aAnYcst.aXYSYCVY(imageView);
        } else if (i11 == GU39Hcg.cast_button_type_closed_caption) {
            imageView.setBackgroundResource(this.gmzPK);
            imageView.setImageDrawable(u0o4ehiy.VI3TfJlk.aXYSYCVY(this, this.ytgMq, this.ca3iT));
            aAnYcst.ivfTYNl(imageView);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        U080F u080fAXYSYCVY = MY3jR.eLbhX59K(this).aXYSYCVY();
        this.jjhZYMmG = u080fAXYSYCVY;
        u080fAXYSYCVY.eLbhX59K();
        finish();
        AAnYcst aAnYcst = new AAnYcst(this);
        this.iAc5tE = aAnYcst;
        aAnYcst.bsO5Vo(this.vo5p9AUA);
        setContentView(JQAVH.cast_expanded_controller_activity);
        TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(new int[]{phbrmr.MY3jR.selectableItemBackgroundBorderless});
        this.gmzPK = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = obtainStyledAttributes(null, n6gcj6.VVpVRy.CastExpandedController, LNd998w.castExpandedControllerStyle, Bv3FS.CastExpandedController);
        this.ytgMq = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castButtonColor, 0);
        this.zYD7SXW6 = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castPlayButtonDrawable, 0);
        this.xINpNt2d = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castPauseButtonDrawable, 0);
        this.fdmP9GD = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castStopButtonDrawable, 0);
        this.vskcqLTQ = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castSkipPreviousButtonDrawable, 0);
        this.pz7TsV = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castSkipNextButtonDrawable, 0);
        this.dNE3s = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castRewind30ButtonDrawable, 0);
        this.i2VlO = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castForward30ButtonDrawable, 0);
        this.zigsCJW = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castMuteToggleButtonDrawable, 0);
        this.ca3iT = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castClosedCaptionsButtonDrawable, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castControlButtons, 0);
        if (resourceId != 0) {
            TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(resourceId);
            f5zilcb.VVpVRy.eszJ2B0a(typedArrayObtainTypedArray.length() == 4);
            this.unpHX = new int[typedArrayObtainTypedArray.length()];
            for (int i10 = 0; i10 < typedArrayObtainTypedArray.length(); i10++) {
                this.unpHX[i10] = typedArrayObtainTypedArray.getResourceId(i10, 0);
            }
            typedArrayObtainTypedArray.recycle();
        } else {
            int i11 = GU39Hcg.cast_button_type_empty;
            this.unpHX = new int[]{i11, i11, i11, i11};
        }
        this.sRtu3PUY = typedArrayObtainStyledAttributes2.getColor(n6gcj6.VVpVRy.CastExpandedController_castExpandedControllerLoadingIndicatorColor, 0);
        this.bBHqyf = getResources().getColor(typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castAdLabelColor, 0));
        this.xnFvJEz = getResources().getColor(typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castAdInProgressTextColor, 0));
        this.cOkM2 = getResources().getColor(typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castAdLabelTextColor, 0));
        this.lw3QOa = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castAdLabelTextAppearance, 0);
        this.qLTwSRg = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castAdInProgressLabelTextAppearance, 0);
        this.kEFka3 = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castAdInProgressText, 0);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(n6gcj6.VVpVRy.CastExpandedController_castDefaultAdPosterUrl, 0);
        if (resourceId2 != 0) {
            this.iKLSkMU1 = getApplicationContext().getResources().getString(resourceId2);
        }
        typedArrayObtainStyledAttributes2.recycle();
        View viewFindViewById = findViewById(GU39Hcg.expanded_controller_layout);
        AAnYcst aAnYcst2 = this.iAc5tE;
        this.lxTJQA = (ImageView) viewFindViewById.findViewById(GU39Hcg.background_image_view);
        this.c7YX1WU9 = (ImageView) viewFindViewById.findViewById(GU39Hcg.blurred_background_image_view);
        View viewFindViewById2 = viewFindViewById.findViewById(GU39Hcg.background_place_holder_image_view);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        aAnYcst2.eszJ2B0a(this.lxTJQA, new ImageHints(4, displayMetrics.widthPixels, displayMetrics.heightPixels), viewFindViewById2);
        this.nhkrxQ = (TextView) viewFindViewById.findViewById(GU39Hcg.status_text);
        ProgressBar progressBar = (ProgressBar) viewFindViewById.findViewById(GU39Hcg.loading_indicator);
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        int i12 = this.sRtu3PUY;
        if (i12 != 0) {
            indeterminateDrawable.setColorFilter(i12, PorterDuff.Mode.SRC_IN);
        }
        aAnYcst2.dUI84(progressBar);
        TextView textView = (TextView) viewFindViewById.findViewById(GU39Hcg.start_text);
        TextView textView2 = (TextView) viewFindViewById.findViewById(GU39Hcg.end_text);
        this.gzG2nSGx = (SeekBar) viewFindViewById.findViewById(GU39Hcg.seek_bar);
        CastSeekBar castSeekBar = (CastSeekBar) viewFindViewById.findViewById(GU39Hcg.cast_seek_bar);
        this.aunfN = castSeekBar;
        aAnYcst2.zDWsfFRp(castSeekBar, 1000L);
        aAnYcst2.qLLw0g(textView, new NUIvmoc(textView, aAnYcst2.sMxPLer()));
        aAnYcst2.qLLw0g(textView2, new dklu2j7.VI3TfJlk(textView2, aAnYcst2.sMxPLer()));
        View viewFindViewById3 = viewFindViewById.findViewById(GU39Hcg.live_indicators);
        AAnYcst aAnYcst3 = this.iAc5tE;
        aAnYcst3.qLLw0g(viewFindViewById3, new Gyx10a(viewFindViewById3, aAnYcst3.sMxPLer()));
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById.findViewById(GU39Hcg.tooltip_container);
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(relativeLayout, this.aunfN, this.iAc5tE.sMxPLer());
        this.iAc5tE.qLLw0g(relativeLayout, o5z56vt6);
        this.iAc5tE.eTQUrp(o5z56vt6);
        ImageView[] imageViewArr = this.jac3rpKK;
        int i13 = GU39Hcg.button_0;
        imageViewArr[0] = (ImageView) viewFindViewById.findViewById(i13);
        ImageView[] imageViewArr2 = this.jac3rpKK;
        int i14 = GU39Hcg.button_1;
        imageViewArr2[1] = (ImageView) viewFindViewById.findViewById(i14);
        ImageView[] imageViewArr3 = this.jac3rpKK;
        int i15 = GU39Hcg.button_2;
        imageViewArr3[2] = (ImageView) viewFindViewById.findViewById(i15);
        ImageView[] imageViewArr4 = this.jac3rpKK;
        int i16 = GU39Hcg.button_3;
        imageViewArr4[3] = (ImageView) viewFindViewById.findViewById(i16);
        jeZdGEk(viewFindViewById, i13, this.unpHX[0], aAnYcst2);
        jeZdGEk(viewFindViewById, i14, this.unpHX[1], aAnYcst2);
        jeZdGEk(viewFindViewById, GU39Hcg.button_play_pause_toggle, GU39Hcg.cast_button_type_play_pause_toggle, aAnYcst2);
        jeZdGEk(viewFindViewById, i15, this.unpHX[2], aAnYcst2);
        jeZdGEk(viewFindViewById, i16, this.unpHX[3], aAnYcst2);
        View viewFindViewById4 = findViewById(GU39Hcg.ad_container);
        this.egwiL = viewFindViewById4;
        this.tEbMphw = (ImageView) viewFindViewById4.findViewById(GU39Hcg.ad_image_view);
        this.hPPIn = this.egwiL.findViewById(GU39Hcg.ad_background_image_view);
        TextView textView3 = (TextView) this.egwiL.findViewById(GU39Hcg.ad_label);
        this.tsE7SX = textView3;
        textView3.setTextColor(this.cOkM2);
        this.tsE7SX.setBackgroundColor(this.bBHqyf);
        this.vzUOf = (TextView) this.egwiL.findViewById(GU39Hcg.ad_in_progress_label);
        this.gWHlGdCk = (TextView) findViewById(GU39Hcg.ad_skip_text);
        TextView textView4 = (TextView) findViewById(GU39Hcg.ad_skip_button);
        this.rNBr2J6 = textView4;
        textView4.setOnClickListener(new HicDZW(this));
        setSupportActionBar((Toolbar) findViewById(GU39Hcg.toolbar));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.sMxPLer(true);
            supportActionBar.wtGiK9b(W7Cnq5.quantum_ic_keyboard_arrow_down_white_36);
        }
        f65E22u();
        tsmgBj0M();
        if (this.vzUOf != null && this.kEFka3 != 0) {
            if (an89d.U080F.oZ7qYn()) {
                this.vzUOf.setTextAppearance(this.qLTwSRg);
            } else {
                this.vzUOf.setTextAppearance(getApplicationContext(), this.qLTwSRg);
            }
            this.vzUOf.setTextColor(this.xnFvJEz);
            this.vzUOf.setText(this.kEFka3);
        }
        tawlm.AAnYcst aAnYcst4 = new tawlm.AAnYcst(getApplicationContext(), new ImageHints(-1, this.tEbMphw.getWidth(), this.tEbMphw.getHeight()));
        this.mmRtg = aAnYcst4;
        aAnYcst4.eLbhX59K(new u0o4ehiy.GU39Hcg(this));
        AfGFIA.eszJ2B0a(Qq2TyU2J.CAF_EXPANDED_CONTROLLER);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.mmRtg.eszJ2B0a();
        AAnYcst aAnYcst = this.iAc5tE;
        if (aAnYcst != null) {
            aAnYcst.bsO5Vo(null);
            this.iAc5tE.q1ORKN();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return true;
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        MY3jR.eLbhX59K(this).aXYSYCVY().ivfTYNl(this.njNibPNp, n6gcj6.AAnYcst.class);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        MY3jR.eLbhX59K(this).aXYSYCVY().eszJ2B0a(this.njNibPNp, n6gcj6.AAnYcst.class);
        MY3jR.eLbhX59K(this).aXYSYCVY().eLbhX59K();
        finish();
        vX83xAS8();
        this.xDFeab8G = true;
        f65E22u();
        yTRok27e();
        super.onResume();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        if (z10) {
            int systemUiVisibility = getWindow().getDecorView().getSystemUiVisibility();
            int i10 = systemUiVisibility ^ 2;
            if (an89d.U080F.aXYSYCVY()) {
                i10 = systemUiVisibility ^ 6;
            }
            if (an89d.U080F.ivfTYNl()) {
                i10 ^= 4096;
            }
            getWindow().getDecorView().setSystemUiVisibility(i10);
            if (an89d.U080F.zDWsfFRp()) {
                setImmersive(true);
            }
        }
    }

    public final void tsmgBj0M() {
        vX83xAS8();
    }

    public final RFQ3AA8 vX83xAS8() {
        this.jjhZYMmG.eLbhX59K();
        return null;
    }

    public final void yTRok27e() {
        vX83xAS8();
    }
}
