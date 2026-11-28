package androidx.mediarouter.app;

import android.R;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class RFQ3AA8 extends androidx.appcompat.app.AAnYcst {
    public static final boolean fUgw8K = Log.isLoggable("MediaRouteCtrlDialog", 3);
    public static final int vuQglJb = (int) TimeUnit.SECONDS.toMillis(30);
    public boolean aunfN;
    public ImageButton bBHqyf;
    public RelativeLayout c7YX1WU9;
    public FrameLayout cOkM2;
    public boolean cYUiV;
    public ImageButton ca3iT;
    public View dNE3s;
    public U080F dUMDR3;
    public final AccessibilityManager e6J7pX;
    public OverlayListView egwiL;
    public boolean fdmP9GD;
    public boolean fhDfH;
    public Interpolator fuOP47Cb;
    public Interpolator gCEutX;
    public SeekBar gWHlGdCk;
    public final VI3TfJlk gmzPK;
    public TextView gzG2nSGx;
    public NUIvmoc hPPIn;
    public Button i2VlO;
    public androidx.mediarouter.media.W7Cnq5.HicDZW iAc5tE;
    public Map iKLSkMU1;
    public Interpolator j22Ow9vN;
    public Uri jG3Kcwxd;
    public View jac3rpKK;
    public int jjhZYMmG;
    public TextView kEFka3;
    public int kTQyJgB;
    public int lMYBjm1Z;
    public FrameLayout lw3QOa;
    public LinearLayout lxTJQA;
    public Gyx10a mmRtg;
    public Runnable n9X1Hwmn;
    public TextView nhkrxQ;
    public int pJRO5;
    public boolean pLwVUFgf;
    public MediaControllerCompat pl7gz;
    public int pz7TsV;
    public MediaDescriptionCompat qIFPdAS;
    public ImageView qLTwSRg;
    public final int qfNLGfG;
    public SFMiYa rIHX3;
    public Set rNBr2J6;
    public Bitmap rVVCuD;
    public Interpolator rpQQ1bZ;
    public LinearLayout sRtu3PUY;
    public int t6vEnjR;
    public List tEbMphw;
    public Set tsE7SX;
    public LinearLayout unpHX;
    public PlaybackStateCompat utI2b6;
    public int v89owQ;
    public final androidx.mediarouter.media.W7Cnq5 vo5p9AUA;
    public boolean vskcqLTQ;
    public Set vzUOf;
    public boolean w8CBmK;
    public Bitmap x7Pg0Y;
    public int xDFeab8G;
    public Context xINpNt2d;
    public boolean xKNXp;
    public MediaRouteExpandCollapseButton xnFvJEz;
    public boolean yTL1Gt;
    public FrameLayout ytgMq;
    public final androidx.mediarouter.media.W7Cnq5.HicDZW zYD7SXW6;
    public Button zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ViewTreeObserver.OnGlobalLayoutListener {
        public AAnYcst() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RFQ3AA8.this.egwiL.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            RFQ3AA8.this.gA0EO();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements View.OnClickListener {
        public GU39Hcg() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            boolean z10 = rfq3aa8.w8CBmK;
            rfq3aa8.w8CBmK = !z10;
            if (!z10) {
                rfq3aa8.egwiL.setVisibility(0);
            }
            RFQ3AA8.this.eImdmIyv();
            RFQ3AA8.this.ceTXybVl(true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Gyx10a implements SeekBar.OnSeekBarChangeListener {
        public final Runnable eszJ2B0a = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                if (rfq3aa8.iAc5tE != null) {
                    rfq3aa8.iAc5tE = null;
                    if (rfq3aa8.fhDfH) {
                        rfq3aa8.fk0tr(rfq3aa8.xKNXp);
                    }
                }
            }
        }

        public Gyx10a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) seekBar.getTag();
                boolean z11 = RFQ3AA8.fUgw8K;
                hicDZW.z3luKc(i10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            if (rfq3aa8.iAc5tE != null) {
                rfq3aa8.gWHlGdCk.removeCallbacks(this.eszJ2B0a);
            }
            RFQ3AA8.this.iAc5tE = (androidx.mediarouter.media.W7Cnq5.HicDZW) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            RFQ3AA8.this.gWHlGdCk.postDelayed(this.eszJ2B0a, 500L);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ boolean njNibPNp;

        public HicDZW(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RFQ3AA8.this.ytgMq.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            if (rfq3aa8.yTL1Gt) {
                rfq3aa8.cYUiV = true;
            } else {
                rfq3aa8.d3penA(this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH extends Animation {
        public final /* synthetic */ View gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public JQAVH(int i10, int i11, View view) {
            this.njNibPNp = i10;
            this.vo5p9AUA = i11;
            this.gmzPK = view;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            int i10 = this.njNibPNp;
            RFQ3AA8.nyeBEo(this.gmzPK, i10 - ((int) ((i10 - this.vo5p9AUA) * f10)));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RFQ3AA8.this.jdF33N();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Lx1jI implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ Map njNibPNp;
        public final /* synthetic */ Map vo5p9AUA;

        public Lx1jI(Map map, Map map2) {
            this.njNibPNp = map;
            this.vo5p9AUA = map2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RFQ3AA8.this.egwiL.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            RFQ3AA8.this.rjljd6i(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements OverlayListView.MY3jR.InterfaceC0620MY3jR {
        public final /* synthetic */ androidx.mediarouter.media.W7Cnq5.HicDZW eszJ2B0a;

        public MY3jR(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            this.eszJ2B0a = hicDZW;
        }

        @Override // androidx.mediarouter.app.OverlayListView.MY3jR.InterfaceC0620MY3jR
        public void eszJ2B0a() {
            RFQ3AA8.this.rNBr2J6.remove(this.eszJ2B0a);
            RFQ3AA8.this.hPPIn.notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements View.OnClickListener {
        public N1vNRFSd() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RFQ3AA8.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class NUIvmoc extends ArrayAdapter {
        public final float njNibPNp;

        public NUIvmoc(Context context, List list) {
            super(context, 0, list);
            this.njNibPNp = androidx.mediarouter.app.HicDZW.oZ7qYn(context);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(o27dfwyf.HicDZW.mr_controller_volume_item, viewGroup, false);
            } else {
                RFQ3AA8.this.ydGaB1bU(view);
            }
            androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) getItem(i10);
            if (hicDZW != null) {
                boolean zC1pvtY = hicDZW.c1pvtY();
                TextView textView = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_name);
                textView.setEnabled(zC1pvtY);
                textView.setText(hicDZW.uTIfLNK0());
                MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(o27dfwyf.XbU7b.mr_volume_slider);
                androidx.mediarouter.app.HicDZW.sMxPLer(viewGroup.getContext(), mediaRouteVolumeSlider, RFQ3AA8.this.egwiL);
                mediaRouteVolumeSlider.setTag(hicDZW);
                RFQ3AA8.this.iKLSkMU1.put(hicDZW, mediaRouteVolumeSlider);
                mediaRouteVolumeSlider.eLbhX59K(!zC1pvtY);
                mediaRouteVolumeSlider.setEnabled(zC1pvtY);
                if (zC1pvtY) {
                    if (RFQ3AA8.this.c1pvtY(hicDZW)) {
                        mediaRouteVolumeSlider.setMax(hicDZW.n84TFkA9());
                        mediaRouteVolumeSlider.setProgress(hicDZW.rtsRj());
                        mediaRouteVolumeSlider.setOnSeekBarChangeListener(RFQ3AA8.this.mmRtg);
                    } else {
                        mediaRouteVolumeSlider.setMax(100);
                        mediaRouteVolumeSlider.setProgress(100);
                        mediaRouteVolumeSlider.setEnabled(false);
                    }
                }
                ((ImageView) view.findViewById(o27dfwyf.XbU7b.mr_volume_item_icon)).setAlpha(zC1pvtY ? 255 : (int) (this.njNibPNp * 255.0f));
                ((LinearLayout) view.findViewById(o27dfwyf.XbU7b.volume_item_container)).setVisibility(RFQ3AA8.this.rNBr2J6.contains(hicDZW) ? 4 : 0);
                Set set = RFQ3AA8.this.vzUOf;
                if (set != null && set.contains(hicDZW)) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                    alphaAnimation.setDuration(0L);
                    alphaAnimation.setFillEnabled(true);
                    alphaAnimation.setFillAfter(true);
                    view.clearAnimation();
                    view.startAnimation(alphaAnimation);
                }
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class SFMiYa extends AsyncTask {
        public final Uri aXYSYCVY;
        public int eLbhX59K;
        public final Bitmap eszJ2B0a;
        public long zDWsfFRp;

        public SFMiYa() {
            MediaDescriptionCompat mediaDescriptionCompat = RFQ3AA8.this.qIFPdAS;
            Bitmap bitmapAXYSYCVY = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.aXYSYCVY();
            this.eszJ2B0a = RFQ3AA8.rtsRj(bitmapAXYSYCVY) ? null : bitmapAXYSYCVY;
            MediaDescriptionCompat mediaDescriptionCompat2 = RFQ3AA8.this.qIFPdAS;
            this.aXYSYCVY = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.eLbhX59K() : null;
        }

        public Bitmap aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public Uri eLbhX59K() {
            return this.aXYSYCVY;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6, types: [java.io.InputStream] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Bitmap doInBackground(Void... voidArr) throws Throwable {
            InputStream inputStreamIvfTYNl;
            Bitmap bitmap = this.eszJ2B0a;
            ?? r10 = 0;
            if (bitmap == null) {
                Uri uri = this.aXYSYCVY;
                try {
                    if (uri != null) {
                        try {
                            inputStreamIvfTYNl = ivfTYNl(uri);
                            try {
                                if (inputStreamIvfTYNl == null) {
                                    Objects.toString(this.aXYSYCVY);
                                    if (inputStreamIvfTYNl != null) {
                                        try {
                                            inputStreamIvfTYNl.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    return null;
                                }
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeStream(inputStreamIvfTYNl, null, options);
                                if (options.outWidth == 0 || options.outHeight == 0) {
                                    try {
                                        inputStreamIvfTYNl.close();
                                    } catch (IOException unused2) {
                                    }
                                    return null;
                                }
                                try {
                                    inputStreamIvfTYNl.reset();
                                } catch (IOException unused3) {
                                    inputStreamIvfTYNl.close();
                                    inputStreamIvfTYNl = ivfTYNl(this.aXYSYCVY);
                                    if (inputStreamIvfTYNl == null) {
                                        Objects.toString(this.aXYSYCVY);
                                        if (inputStreamIvfTYNl != null) {
                                            try {
                                                inputStreamIvfTYNl.close();
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        return null;
                                    }
                                }
                                options.inJustDecodeBounds = false;
                                options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / RFQ3AA8.this.mTWLV(options.outWidth, options.outHeight)));
                                if (isCancelled()) {
                                    try {
                                        inputStreamIvfTYNl.close();
                                    } catch (IOException unused5) {
                                    }
                                    return null;
                                }
                                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamIvfTYNl, null, options);
                                try {
                                    inputStreamIvfTYNl.close();
                                } catch (IOException unused6) {
                                }
                                bitmap = bitmapDecodeStream;
                            } catch (IOException unused7) {
                                Objects.toString(this.aXYSYCVY);
                                if (inputStreamIvfTYNl != null) {
                                    try {
                                        inputStreamIvfTYNl.close();
                                    } catch (IOException unused8) {
                                    }
                                }
                                bitmap = null;
                            }
                        } catch (IOException unused9) {
                            inputStreamIvfTYNl = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (r10 != 0) {
                                try {
                                    r10.close();
                                } catch (IOException unused10) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        bitmap = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r10 = uri;
                }
            }
            if (RFQ3AA8.rtsRj(bitmap)) {
                Objects.toString(bitmap);
                return null;
            }
            if (bitmap != null && bitmap.getWidth() < bitmap.getHeight()) {
                lgeeqa6.AAnYcst aAnYcstEszJ2B0a = new lgeeqa6.AAnYcst.C1545AAnYcst(bitmap).eLbhX59K(1).eszJ2B0a();
                this.eLbhX59K = aAnYcstEszJ2B0a.osx7Pl0E().isEmpty() ? 0 : ((lgeeqa6.AAnYcst.LNd998w) aAnYcstEszJ2B0a.osx7Pl0E().get(0)).ivfTYNl();
            }
            return bitmap;
        }

        public final InputStream ivfTYNl(Uri uri) throws IOException {
            InputStream inputStreamOpenInputStream;
            String lowerCase = uri.getScheme().toLowerCase();
            if ("android.resource".equals(lowerCase) || "content".equals(lowerCase) || "file".equals(lowerCase)) {
                inputStreamOpenInputStream = RFQ3AA8.this.xINpNt2d.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(uri.toString()).openConnection());
                int i10 = RFQ3AA8.vuQglJb;
                uRLConnection.setConnectTimeout(i10);
                uRLConnection.setReadTimeout(i10);
                inputStreamOpenInputStream = uRLConnection.getInputStream();
            }
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            return new BufferedInputStream(inputStreamOpenInputStream);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            this.zDWsfFRp = SystemClock.uptimeMillis();
            RFQ3AA8.this.uTIfLNK0();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            rfq3aa8.rIHX3 = null;
            if (wodoxfe.LNd998w.eszJ2B0a(rfq3aa8.rVVCuD, this.eszJ2B0a) && wodoxfe.LNd998w.eszJ2B0a(RFQ3AA8.this.jG3Kcwxd, this.aXYSYCVY)) {
                return;
            }
            RFQ3AA8 rfq3aa9 = RFQ3AA8.this;
            rfq3aa9.rVVCuD = this.eszJ2B0a;
            rfq3aa9.x7Pg0Y = bitmap;
            rfq3aa9.jG3Kcwxd = this.aXYSYCVY;
            rfq3aa9.lMYBjm1Z = this.eLbhX59K;
            rfq3aa9.pLwVUFgf = true;
            RFQ3AA8.this.fk0tr(SystemClock.uptimeMillis() - this.zDWsfFRp > 120);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class U080F extends MediaControllerCompat.MY3jR {
        public U080F() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.MY3jR
        public void ivfTYNl(PlaybackStateCompat playbackStateCompat) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            rfq3aa8.utI2b6 = playbackStateCompat;
            rfq3aa8.fk0tr(false);
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.MY3jR
        public void rjljd6i() {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            MediaControllerCompat mediaControllerCompat = rfq3aa8.pl7gz;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.oZ7qYn(rfq3aa8.dUMDR3);
                RFQ3AA8.this.pl7gz = null;
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.MY3jR
        public void zDWsfFRp(MediaMetadataCompat mediaMetadataCompat) {
            RFQ3AA8.this.qIFPdAS = mediaMetadataCompat == null ? null : mediaMetadataCompat.eLbhX59K();
            RFQ3AA8.this.z3luKc();
            RFQ3AA8.this.fk0tr(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class VI3TfJlk extends androidx.mediarouter.media.W7Cnq5.AAnYcst {
        public VI3TfJlk() {
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void ivfTYNl(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            RFQ3AA8.this.fk0tr(true);
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void qLLw0g(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            RFQ3AA8.this.fk0tr(false);
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void uTIfLNK0(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            SeekBar seekBar = (SeekBar) RFQ3AA8.this.iKLSkMU1.get(hicDZW);
            int iRtsRj = hicDZW.rtsRj();
            boolean z10 = RFQ3AA8.fUgw8K;
            if (seekBar == null || RFQ3AA8.this.iAc5tE == hicDZW) {
                return;
            }
            seekBar.setProgress(iRtsRj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class VVpVRy implements View.OnClickListener {
        public VVpVRy() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PlaybackStateCompat playbackStateCompat;
            int id2 = view.getId();
            if (id2 == 16908313 || id2 == 16908314) {
                if (RFQ3AA8.this.zYD7SXW6.wtGiK9b()) {
                    RFQ3AA8.this.vo5p9AUA.oyaOvpOs(id2 == 16908313 ? 2 : 1);
                }
                RFQ3AA8.this.dismiss();
                return;
            }
            if (id2 != o27dfwyf.XbU7b.mr_control_playback_ctrl) {
                if (id2 == o27dfwyf.XbU7b.mr_close) {
                    RFQ3AA8.this.dismiss();
                    return;
                }
                return;
            }
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            if (rfq3aa8.pl7gz == null || (playbackStateCompat = rfq3aa8.utI2b6) == null) {
                return;
            }
            int i10 = 0;
            int i11 = playbackStateCompat.eLbhX59K() != 3 ? 0 : 1;
            if (i11 != 0 && RFQ3AA8.this.n84TFkA9()) {
                RFQ3AA8.this.pl7gz.ivfTYNl().eszJ2B0a();
                i10 = o27dfwyf.JQAVH.mr_controller_pause;
            } else if (i11 != 0 && RFQ3AA8.this.sMxPLer()) {
                RFQ3AA8.this.pl7gz.ivfTYNl().eLbhX59K();
                i10 = o27dfwyf.JQAVH.mr_controller_stop;
            } else if (i11 == 0 && RFQ3AA8.this.bsO5Vo()) {
                RFQ3AA8.this.pl7gz.ivfTYNl().aXYSYCVY();
                i10 = o27dfwyf.JQAVH.mr_controller_play;
            }
            AccessibilityManager accessibilityManager = RFQ3AA8.this.e6J7pX;
            if (accessibilityManager == null || !accessibilityManager.isEnabled() || i10 == 0) {
                return;
            }
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
            accessibilityEventObtain.setPackageName(RFQ3AA8.this.xINpNt2d.getPackageName());
            accessibilityEventObtain.setClassName(VVpVRy.class.getName());
            accessibilityEventObtain.getText().add(RFQ3AA8.this.xINpNt2d.getString(i10));
            RFQ3AA8.this.e6J7pX.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements View.OnClickListener {
        public W7Cnq5() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PendingIntent pendingIntentZDWsfFRp;
            MediaControllerCompat mediaControllerCompat = RFQ3AA8.this.pl7gz;
            if (mediaControllerCompat == null || (pendingIntentZDWsfFRp = mediaControllerCompat.zDWsfFRp()) == null) {
                return;
            }
            try {
                pendingIntentZDWsfFRp.send();
                RFQ3AA8.this.dismiss();
            } catch (PendingIntent.CanceledException unused) {
                pendingIntentZDWsfFRp.toString();
            }
        }
    }

    public RFQ3AA8(Context context) {
        this(context, 0);
    }

    public static boolean aNB31q(Uri uri, Uri uri2) {
        if (uri == null || !uri.equals(uri2)) {
            return uri == null && uri2 == null;
        }
        return true;
    }

    public static void nyeBEo(View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i10;
        view.setLayoutParams(layoutParams);
    }

    public static int rJCQt16(View view) {
        return view.getLayoutParams().height;
    }

    public static boolean rtsRj(Bitmap bitmap) {
        return bitmap != null && bitmap.isRecycled();
    }

    private void zPJpxWz(View view, int i10) {
        JQAVH jqavh = new JQAVH(rJCQt16(view), i10, view);
        jqavh.setDuration(this.v89owQ);
        jqavh.setInterpolator(this.gCEutX);
        view.startAnimation(jqavh);
    }

    public boolean bsO5Vo() {
        return (this.utI2b6.aXYSYCVY() & 516) != 0;
    }

    public boolean c1pvtY(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
        return this.aunfN && hicDZW.oyaOvpOs() == 1;
    }

    public void ceTXybVl(boolean z10) {
        this.ytgMq.requestLayout();
        this.ytgMq.getViewTreeObserver().addOnGlobalLayoutListener(new HicDZW(z10));
    }

    public void d3penA(boolean z10) {
        int iMTWLV;
        Bitmap bitmap;
        int iRJCQt16 = rJCQt16(this.lxTJQA);
        nyeBEo(this.lxTJQA, -1);
        f4bPf(qLLw0g());
        View decorView = getWindow().getDecorView();
        decorView.measure(View.MeasureSpec.makeMeasureSpec(getWindow().getAttributes().width, 1073741824), 0);
        nyeBEo(this.lxTJQA, iRJCQt16);
        if (this.dNE3s == null && (this.qLTwSRg.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) this.qLTwSRg.getDrawable()).getBitmap()) != null) {
            iMTWLV = mTWLV(bitmap.getWidth(), bitmap.getHeight());
            this.qLTwSRg.setScaleType(bitmap.getWidth() >= bitmap.getHeight() ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.FIT_CENTER);
        } else {
            iMTWLV = 0;
        }
        int iJAM6dcNA = jAM6dcNA(qLLw0g());
        int size = this.tEbMphw.size();
        int size2 = this.zYD7SXW6.eImdmIyv() ? this.xDFeab8G * this.zYD7SXW6.q1ORKN().size() : 0;
        if (size > 0) {
            size2 += this.qfNLGfG;
        }
        int iMin = Math.min(size2, this.kTQyJgB);
        if (!this.w8CBmK) {
            iMin = 0;
        }
        int iMax = Math.max(iMTWLV, iMin) + iJAM6dcNA;
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int iHeight = rect.height() - (this.sRtu3PUY.getMeasuredHeight() - this.ytgMq.getMeasuredHeight());
        if (this.dNE3s != null || iMTWLV <= 0 || iMax > iHeight) {
            if (rJCQt16(this.egwiL) + this.lxTJQA.getMeasuredHeight() >= this.ytgMq.getMeasuredHeight()) {
                this.qLTwSRg.setVisibility(8);
            }
            iMax = iMin + iJAM6dcNA;
            iMTWLV = 0;
        } else {
            this.qLTwSRg.setVisibility(0);
            nyeBEo(this.qLTwSRg, iMTWLV);
        }
        if (!qLLw0g() || iMax > iHeight) {
            this.c7YX1WU9.setVisibility(8);
        } else {
            this.c7YX1WU9.setVisibility(0);
        }
        f4bPf(this.c7YX1WU9.getVisibility() == 0);
        int iJAM6dcNA2 = jAM6dcNA(this.c7YX1WU9.getVisibility() == 0);
        int iMax2 = Math.max(iMTWLV, iMin) + iJAM6dcNA2;
        if (iMax2 > iHeight) {
            iMin -= iMax2 - iHeight;
        } else {
            iHeight = iMax2;
        }
        this.lxTJQA.clearAnimation();
        this.egwiL.clearAnimation();
        this.ytgMq.clearAnimation();
        if (z10) {
            zPJpxWz(this.lxTJQA, iJAM6dcNA2);
            zPJpxWz(this.egwiL, iMin);
            zPJpxWz(this.ytgMq, iHeight);
        } else {
            nyeBEo(this.lxTJQA, iJAM6dcNA2);
            nyeBEo(this.egwiL, iMin);
            nyeBEo(this.ytgMq, iHeight);
        }
        nyeBEo(this.cOkM2, rect.height());
        eTQUrp(z10);
    }

    public void eImdmIyv() {
        this.gCEutX = this.w8CBmK ? this.fuOP47Cb : this.rpQQ1bZ;
    }

    public final void eTQUrp(boolean z10) {
        List listQ1ORKN = this.zYD7SXW6.q1ORKN();
        if (listQ1ORKN.isEmpty()) {
            this.tEbMphw.clear();
            this.hPPIn.notifyDataSetChanged();
            return;
        }
        if (androidx.mediarouter.app.XbU7b.rjljd6i(this.tEbMphw, listQ1ORKN)) {
            this.hPPIn.notifyDataSetChanged();
            return;
        }
        HashMap mapIvfTYNl = z10 ? androidx.mediarouter.app.XbU7b.ivfTYNl(this.egwiL, this.hPPIn) : null;
        HashMap mapZDWsfFRp = z10 ? androidx.mediarouter.app.XbU7b.zDWsfFRp(this.xINpNt2d, this.egwiL, this.hPPIn) : null;
        this.vzUOf = androidx.mediarouter.app.XbU7b.osx7Pl0E(this.tEbMphw, listQ1ORKN);
        this.tsE7SX = androidx.mediarouter.app.XbU7b.dUI84(this.tEbMphw, listQ1ORKN);
        this.tEbMphw.addAll(0, this.vzUOf);
        this.tEbMphw.removeAll(this.tsE7SX);
        this.hPPIn.notifyDataSetChanged();
        if (z10 && this.w8CBmK && this.vzUOf.size() + this.tsE7SX.size() > 0) {
            oZ7qYn(mapIvfTYNl, mapZDWsfFRp);
        } else {
            this.vzUOf = null;
            this.tsE7SX = null;
        }
    }

    public void egsKh() {
        int iAXYSYCVY = androidx.mediarouter.app.XbU7b.aXYSYCVY(this.xINpNt2d);
        getWindow().setLayout(iAXYSYCVY, -2);
        View decorView = getWindow().getDecorView();
        this.pz7TsV = (iAXYSYCVY - decorView.getPaddingLeft()) - decorView.getPaddingRight();
        Resources resources = this.xINpNt2d.getResources();
        this.jjhZYMmG = resources.getDimensionPixelSize(o27dfwyf.LNd998w.mr_controller_volume_group_list_item_icon_size);
        this.xDFeab8G = resources.getDimensionPixelSize(o27dfwyf.LNd998w.mr_controller_volume_group_list_item_height);
        this.kTQyJgB = resources.getDimensionPixelSize(o27dfwyf.LNd998w.mr_controller_volume_group_list_max_height);
        this.rVVCuD = null;
        this.jG3Kcwxd = null;
        z3luKc();
        fk0tr(false);
    }

    public final void f4bPf(boolean z10) {
        int i10 = 0;
        this.jac3rpKK.setVisibility((this.unpHX.getVisibility() == 0 && z10) ? 0 : 8);
        LinearLayout linearLayout = this.lxTJQA;
        if (this.unpHX.getVisibility() == 8 && !z10) {
            i10 = 8;
        }
        linearLayout.setVisibility(i10);
    }

    public void fk0tr(boolean z10) {
        if (this.iAc5tE != null) {
            this.fhDfH = true;
            this.xKNXp = z10 | this.xKNXp;
            return;
        }
        this.fhDfH = false;
        this.xKNXp = false;
        if (!this.zYD7SXW6.wtGiK9b() || this.zYD7SXW6.sMxPLer()) {
            dismiss();
            return;
        }
        if (this.fdmP9GD) {
            this.gzG2nSGx.setText(this.zYD7SXW6.uTIfLNK0());
            this.i2VlO.setVisibility(this.zYD7SXW6.eszJ2B0a() ? 0 : 8);
            if (this.dNE3s == null && this.pLwVUFgf) {
                if (rtsRj(this.x7Pg0Y)) {
                    Objects.toString(this.x7Pg0Y);
                } else {
                    this.qLTwSRg.setImageBitmap(this.x7Pg0Y);
                    this.qLTwSRg.setBackgroundColor(this.lMYBjm1Z);
                }
                uTIfLNK0();
            }
            sgXstV();
            myMyVU();
            ceTXybVl(z10);
        }
    }

    public void gA0EO() {
        Set set = this.vzUOf;
        if (set == null || set.size() == 0) {
            yxejkub(true);
        } else {
            uYRSwDm();
        }
    }

    public final int jAM6dcNA(boolean z10) {
        if (!z10 && this.unpHX.getVisibility() != 0) {
            return 0;
        }
        int paddingTop = this.lxTJQA.getPaddingTop() + this.lxTJQA.getPaddingBottom();
        if (z10) {
            paddingTop += this.c7YX1WU9.getMeasuredHeight();
        }
        if (this.unpHX.getVisibility() == 0) {
            paddingTop += this.unpHX.getMeasuredHeight();
        }
        return (z10 && this.unpHX.getVisibility() == 0) ? paddingTop + this.jac3rpKK.getMeasuredHeight() : paddingTop;
    }

    public void jdF33N() {
        q1ORKN(true);
        this.egwiL.requestLayout();
        this.egwiL.getViewTreeObserver().addOnGlobalLayoutListener(new AAnYcst());
    }

    public View mK94T(Bundle bundle) {
        return null;
    }

    public int mTWLV(int i10, int i11) {
        return i10 >= i11 ? (int) (((this.pz7TsV * i11) / i10) + 0.5f) : (int) (((this.pz7TsV * 9.0f) / 16.0f) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public final void myMyVU() {
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        PlaybackStateCompat playbackStateCompat;
        boolean z12;
        Context context;
        int i12;
        int i13;
        if (qLLw0g()) {
            MediaDescriptionCompat mediaDescriptionCompat = this.qIFPdAS;
            CharSequence charSequenceOsx7Pl0E = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.osx7Pl0E();
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceOsx7Pl0E);
            MediaDescriptionCompat mediaDescriptionCompat2 = this.qIFPdAS;
            CharSequence charSequenceIvfTYNl = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.ivfTYNl() : null;
            boolean zIsEmpty2 = TextUtils.isEmpty(charSequenceIvfTYNl);
            boolean z13 = true;
            if (this.zYD7SXW6.mTWLV() != -1) {
                this.kEFka3.setText(o27dfwyf.JQAVH.mr_controller_casting_screen);
            } else {
                PlaybackStateCompat playbackStateCompat2 = this.utI2b6;
                if (playbackStateCompat2 != null && playbackStateCompat2.eLbhX59K() != 0) {
                    if (zIsEmpty && zIsEmpty2) {
                        this.kEFka3.setText(o27dfwyf.JQAVH.mr_controller_no_info_available);
                    } else {
                        if (zIsEmpty) {
                            z10 = false;
                        } else {
                            this.kEFka3.setText(charSequenceOsx7Pl0E);
                            z10 = true;
                        }
                        if (zIsEmpty2) {
                            z11 = false;
                        } else {
                            this.nhkrxQ.setText(charSequenceIvfTYNl);
                            z11 = true;
                        }
                    }
                    TextView textView = this.kEFka3;
                    if (z10) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    textView.setVisibility(i10);
                    TextView textView2 = this.nhkrxQ;
                    if (z11) {
                        i11 = 0;
                    } else {
                        i11 = 8;
                    }
                    textView2.setVisibility(i11);
                    playbackStateCompat = this.utI2b6;
                    if (playbackStateCompat != null) {
                        if (playbackStateCompat.eLbhX59K() != 6 || this.utI2b6.eLbhX59K() == 3) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        context = this.ca3iT.getContext();
                        if (!z12 && n84TFkA9()) {
                            i12 = o27dfwyf.MY3jR.mediaRoutePauseDrawable;
                            i13 = o27dfwyf.JQAVH.mr_controller_pause;
                        } else if (!z12 && sMxPLer()) {
                            i12 = o27dfwyf.MY3jR.mediaRouteStopDrawable;
                            i13 = o27dfwyf.JQAVH.mr_controller_stop;
                        } else if (z12 && bsO5Vo()) {
                            i12 = o27dfwyf.MY3jR.mediaRoutePlayDrawable;
                            i13 = o27dfwyf.JQAVH.mr_controller_play;
                        } else {
                            i12 = 0;
                            i13 = 0;
                            z13 = false;
                        }
                        this.ca3iT.setVisibility(z13 ? 0 : 8);
                        if (z13) {
                            this.ca3iT.setImageResource(androidx.mediarouter.app.HicDZW.mTWLV(context, i12));
                            this.ca3iT.setContentDescription(context.getResources().getText(i13));
                        }
                    }
                }
                this.kEFka3.setText(o27dfwyf.JQAVH.mr_controller_no_media_selected);
            }
            z10 = true;
            z11 = false;
            TextView textView3 = this.kEFka3;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            textView3.setVisibility(i10);
            TextView textView4 = this.nhkrxQ;
            if (z11) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView4.setVisibility(i11);
            playbackStateCompat = this.utI2b6;
            if (playbackStateCompat != null) {
                if (playbackStateCompat.eLbhX59K() != 6) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                context = this.ca3iT.getContext();
                if (!z12) {
                    if (!z12) {
                        if (z12) {
                            i12 = 0;
                            i13 = 0;
                            z13 = false;
                        } else {
                            i12 = 0;
                            i13 = 0;
                            z13 = false;
                        }
                    } else if (z12) {
                        i12 = 0;
                        i13 = 0;
                        z13 = false;
                    } else {
                        i12 = 0;
                        i13 = 0;
                        z13 = false;
                    }
                } else if (!z12) {
                    if (z12) {
                        i12 = 0;
                        i13 = 0;
                        z13 = false;
                    } else {
                        i12 = 0;
                        i13 = 0;
                        z13 = false;
                    }
                } else if (z12) {
                    i12 = 0;
                    i13 = 0;
                    z13 = false;
                } else {
                    i12 = 0;
                    i13 = 0;
                    z13 = false;
                }
                this.ca3iT.setVisibility(z13 ? 0 : 8);
                if (z13) {
                    this.ca3iT.setImageResource(androidx.mediarouter.app.HicDZW.mTWLV(context, i12));
                    this.ca3iT.setContentDescription(context.getResources().getText(i13));
                }
            }
        }
    }

    public boolean n84TFkA9() {
        return (this.utI2b6.aXYSYCVY() & 514) != 0;
    }

    public final void oZ7qYn(Map map, Map map2) {
        this.egwiL.setEnabled(false);
        this.egwiL.requestLayout();
        this.yTL1Gt = true;
        this.egwiL.getViewTreeObserver().addOnGlobalLayoutListener(new Lx1jI(map, map2));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.vskcqLTQ = true;
        this.vo5p9AUA.aXYSYCVY(androidx.mediarouter.media.XbU7b.eLbhX59K, this.gmzPK, 2);
        wtGiK9b(this.vo5p9AUA.rjljd6i());
    }

    @Override // androidx.appcompat.app.AAnYcst, androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        setContentView(o27dfwyf.HicDZW.mr_controller_material_dialog_b);
        findViewById(R.id.button3).setVisibility(8);
        VVpVRy vVpVRy = new VVpVRy();
        FrameLayout frameLayout = (FrameLayout) findViewById(o27dfwyf.XbU7b.mr_expandable_area);
        this.cOkM2 = frameLayout;
        frameLayout.setOnClickListener(new N1vNRFSd());
        LinearLayout linearLayout = (LinearLayout) findViewById(o27dfwyf.XbU7b.mr_dialog_area);
        this.sRtu3PUY = linearLayout;
        linearLayout.setOnClickListener(new XbU7b());
        int iZDWsfFRp = androidx.mediarouter.app.HicDZW.zDWsfFRp(this.xINpNt2d);
        Button button = (Button) findViewById(R.id.button2);
        this.i2VlO = button;
        button.setText(o27dfwyf.JQAVH.mr_controller_disconnect);
        this.i2VlO.setTextColor(iZDWsfFRp);
        this.i2VlO.setOnClickListener(vVpVRy);
        Button button2 = (Button) findViewById(R.id.button1);
        this.zigsCJW = button2;
        button2.setText(o27dfwyf.JQAVH.mr_controller_stop_casting);
        this.zigsCJW.setTextColor(iZDWsfFRp);
        this.zigsCJW.setOnClickListener(vVpVRy);
        this.gzG2nSGx = (TextView) findViewById(o27dfwyf.XbU7b.mr_name);
        ImageButton imageButton = (ImageButton) findViewById(o27dfwyf.XbU7b.mr_close);
        this.bBHqyf = imageButton;
        imageButton.setOnClickListener(vVpVRy);
        this.lw3QOa = (FrameLayout) findViewById(o27dfwyf.XbU7b.mr_custom_control);
        this.ytgMq = (FrameLayout) findViewById(o27dfwyf.XbU7b.mr_default_control);
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        ImageView imageView = (ImageView) findViewById(o27dfwyf.XbU7b.mr_art);
        this.qLTwSRg = imageView;
        imageView.setOnClickListener(w7Cnq5);
        findViewById(o27dfwyf.XbU7b.mr_control_title_container).setOnClickListener(w7Cnq5);
        this.lxTJQA = (LinearLayout) findViewById(o27dfwyf.XbU7b.mr_media_main_control);
        this.jac3rpKK = findViewById(o27dfwyf.XbU7b.mr_control_divider);
        this.c7YX1WU9 = (RelativeLayout) findViewById(o27dfwyf.XbU7b.mr_playback_control);
        this.kEFka3 = (TextView) findViewById(o27dfwyf.XbU7b.mr_control_title);
        this.nhkrxQ = (TextView) findViewById(o27dfwyf.XbU7b.mr_control_subtitle);
        ImageButton imageButton2 = (ImageButton) findViewById(o27dfwyf.XbU7b.mr_control_playback_ctrl);
        this.ca3iT = imageButton2;
        imageButton2.setOnClickListener(vVpVRy);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(o27dfwyf.XbU7b.mr_volume_control);
        this.unpHX = linearLayout2;
        linearLayout2.setVisibility(8);
        SeekBar seekBar = (SeekBar) findViewById(o27dfwyf.XbU7b.mr_volume_slider);
        this.gWHlGdCk = seekBar;
        seekBar.setTag(this.zYD7SXW6);
        Gyx10a gyx10a = new Gyx10a();
        this.mmRtg = gyx10a;
        this.gWHlGdCk.setOnSeekBarChangeListener(gyx10a);
        this.egwiL = (OverlayListView) findViewById(o27dfwyf.XbU7b.mr_volume_group_list);
        this.tEbMphw = new ArrayList();
        NUIvmoc nUIvmoc = new NUIvmoc(this.egwiL.getContext(), this.tEbMphw);
        this.hPPIn = nUIvmoc;
        this.egwiL.setAdapter((ListAdapter) nUIvmoc);
        this.rNBr2J6 = new HashSet();
        androidx.mediarouter.app.HicDZW.n84TFkA9(this.xINpNt2d, this.lxTJQA, this.egwiL, this.zYD7SXW6.eImdmIyv());
        androidx.mediarouter.app.HicDZW.sMxPLer(this.xINpNt2d, (MediaRouteVolumeSlider) this.gWHlGdCk, this.lxTJQA);
        HashMap map = new HashMap();
        this.iKLSkMU1 = map;
        map.put(this.zYD7SXW6, this.gWHlGdCk);
        MediaRouteExpandCollapseButton mediaRouteExpandCollapseButton = (MediaRouteExpandCollapseButton) findViewById(o27dfwyf.XbU7b.mr_group_expand_collapse);
        this.xnFvJEz = mediaRouteExpandCollapseButton;
        mediaRouteExpandCollapseButton.setOnClickListener(new GU39Hcg());
        eImdmIyv();
        this.v89owQ = this.xINpNt2d.getResources().getInteger(o27dfwyf.W7Cnq5.mr_controller_volume_group_list_animation_duration_ms);
        this.pJRO5 = this.xINpNt2d.getResources().getInteger(o27dfwyf.W7Cnq5.mr_controller_volume_group_list_fade_in_duration_ms);
        this.t6vEnjR = this.xINpNt2d.getResources().getInteger(o27dfwyf.W7Cnq5.mr_controller_volume_group_list_fade_out_duration_ms);
        View viewMK94T = mK94T(bundle);
        this.dNE3s = viewMK94T;
        if (viewMK94T != null) {
            this.lw3QOa.addView(viewMK94T);
            this.lw3QOa.setVisibility(0);
        }
        this.fdmP9GD = true;
        egsKh();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.vo5p9AUA.mTWLV(this.gmzPK);
        wtGiK9b(null);
        this.vskcqLTQ = false;
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.app.AAnYcst, android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 25 && i10 != 24) {
            return super.onKeyDown(i10, keyEvent);
        }
        this.zYD7SXW6.egsKh(i10 == 25 ? -1 : 1);
        return true;
    }

    @Override // androidx.appcompat.app.AAnYcst, android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 == 25 || i10 == 24) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    public final boolean oyaOvpOs() {
        MediaDescriptionCompat mediaDescriptionCompat = this.qIFPdAS;
        Bitmap bitmapAXYSYCVY = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.aXYSYCVY();
        MediaDescriptionCompat mediaDescriptionCompat2 = this.qIFPdAS;
        Uri uriELbhX59K = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.eLbhX59K() : null;
        SFMiYa sFMiYa = this.rIHX3;
        Bitmap bitmapAXYSYCVY2 = sFMiYa == null ? this.rVVCuD : sFMiYa.aXYSYCVY();
        SFMiYa sFMiYa2 = this.rIHX3;
        Uri uriELbhX59K2 = sFMiYa2 == null ? this.jG3Kcwxd : sFMiYa2.eLbhX59K();
        if (bitmapAXYSYCVY2 != bitmapAXYSYCVY) {
            return true;
        }
        return bitmapAXYSYCVY2 == null && !aNB31q(uriELbhX59K2, uriELbhX59K);
    }

    public void q1ORKN(boolean z10) {
        Set set;
        int firstVisiblePosition = this.egwiL.getFirstVisiblePosition();
        for (int i10 = 0; i10 < this.egwiL.getChildCount(); i10++) {
            View childAt = this.egwiL.getChildAt(i10);
            androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) this.hPPIn.getItem(firstVisiblePosition + i10);
            if (!z10 || (set = this.vzUOf) == null || !set.contains(hicDZW)) {
                ((LinearLayout) childAt.findViewById(o27dfwyf.XbU7b.volume_item_container)).setVisibility(0);
                AnimationSet animationSet = new AnimationSet(true);
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 1.0f);
                alphaAnimation.setDuration(0L);
                animationSet.addAnimation(alphaAnimation);
                new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f).setDuration(0L);
                animationSet.setFillAfter(true);
                animationSet.setFillEnabled(true);
                childAt.clearAnimation();
                childAt.startAnimation(animationSet);
            }
        }
        this.egwiL.eLbhX59K();
        if (z10) {
            return;
        }
        yxejkub(false);
    }

    public final boolean qLLw0g() {
        if (this.dNE3s == null) {
            return (this.qIFPdAS == null && this.utI2b6 == null) ? false : true;
        }
        return false;
    }

    public void rjljd6i(Map map, Map map2) {
        OverlayListView.MY3jR mY3jRZDWsfFRp;
        Set set = this.vzUOf;
        if (set == null || this.tsE7SX == null) {
            return;
        }
        int size = set.size() - this.tsE7SX.size();
        Bv3FS bv3FS = new Bv3FS();
        int firstVisiblePosition = this.egwiL.getFirstVisiblePosition();
        boolean z10 = false;
        for (int i10 = 0; i10 < this.egwiL.getChildCount(); i10++) {
            View childAt = this.egwiL.getChildAt(i10);
            Object obj = (androidx.mediarouter.media.W7Cnq5.HicDZW) this.hPPIn.getItem(firstVisiblePosition + i10);
            Rect rect = (Rect) map.get(obj);
            int top = childAt.getTop();
            int i11 = rect != null ? rect.top : (this.xDFeab8G * size) + top;
            AnimationSet animationSet = new AnimationSet(true);
            Set set2 = this.vzUOf;
            if (set2 != null && set2.contains(obj)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(this.pJRO5);
                animationSet.addAnimation(alphaAnimation);
                i11 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i11 - top, 0.0f);
            translateAnimation.setDuration(this.v89owQ);
            animationSet.addAnimation(translateAnimation);
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(this.gCEutX);
            if (!z10) {
                animationSet.setAnimationListener(bv3FS);
                z10 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            map.remove(obj);
            map2.remove(obj);
        }
        for (Map.Entry entry : map2.entrySet()) {
            androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) map.get(hicDZW);
            if (this.tsE7SX.contains(hicDZW)) {
                mY3jRZDWsfFRp = new OverlayListView.MY3jR(bitmapDrawable, rect2).eLbhX59K(1.0f, 0.0f).ivfTYNl(this.t6vEnjR).osx7Pl0E(this.gCEutX);
            } else {
                mY3jRZDWsfFRp = new OverlayListView.MY3jR(bitmapDrawable, rect2).dUI84(this.xDFeab8G * size).ivfTYNl(this.v89owQ).osx7Pl0E(this.gCEutX).zDWsfFRp(new MY3jR(hicDZW));
                this.rNBr2J6.add(hicDZW);
            }
            this.egwiL.eszJ2B0a(mY3jRZDWsfFRp);
        }
    }

    public boolean sMxPLer() {
        return (this.utI2b6.aXYSYCVY() & 1) != 0;
    }

    public final void sgXstV() {
        if (!c1pvtY(this.zYD7SXW6)) {
            this.unpHX.setVisibility(8);
        } else if (this.unpHX.getVisibility() == 8) {
            this.unpHX.setVisibility(0);
            this.gWHlGdCk.setMax(this.zYD7SXW6.n84TFkA9());
            this.gWHlGdCk.setProgress(this.zYD7SXW6.rtsRj());
            this.xnFvJEz.setVisibility(this.zYD7SXW6.eImdmIyv() ? 0 : 8);
        }
    }

    public void uTIfLNK0() {
        this.pLwVUFgf = false;
        this.x7Pg0Y = null;
        this.lMYBjm1Z = 0;
    }

    public final void uYRSwDm() {
        AnimationAnimationListenerC0621RFQ3AA8 animationAnimationListenerC0621RFQ3AA8 = new AnimationAnimationListenerC0621RFQ3AA8();
        int firstVisiblePosition = this.egwiL.getFirstVisiblePosition();
        boolean z10 = false;
        for (int i10 = 0; i10 < this.egwiL.getChildCount(); i10++) {
            View childAt = this.egwiL.getChildAt(i10);
            if (this.vzUOf.contains((androidx.mediarouter.media.W7Cnq5.HicDZW) this.hPPIn.getItem(firstVisiblePosition + i10))) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(this.pJRO5);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                if (!z10) {
                    alphaAnimation.setAnimationListener(animationAnimationListenerC0621RFQ3AA8);
                    z10 = true;
                }
                childAt.clearAnimation();
                childAt.startAnimation(alphaAnimation);
            }
        }
    }

    public final void wtGiK9b(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.pl7gz;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.oZ7qYn(this.dUMDR3);
            this.pl7gz = null;
        }
        if (token != null && this.vskcqLTQ) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.xINpNt2d, token);
            this.pl7gz = mediaControllerCompat2;
            mediaControllerCompat2.osx7Pl0E(this.dUMDR3);
            MediaMetadataCompat mediaMetadataCompatAXYSYCVY = this.pl7gz.aXYSYCVY();
            this.qIFPdAS = mediaMetadataCompatAXYSYCVY != null ? mediaMetadataCompatAXYSYCVY.eLbhX59K() : null;
            this.utI2b6 = this.pl7gz.eLbhX59K();
            z3luKc();
            fk0tr(false);
        }
    }

    public void ydGaB1bU(View view) {
        nyeBEo((LinearLayout) view.findViewById(o27dfwyf.XbU7b.volume_item_container), this.xDFeab8G);
        View viewFindViewById = view.findViewById(o27dfwyf.XbU7b.mr_volume_item_icon);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        int i10 = this.jjhZYMmG;
        layoutParams.width = i10;
        layoutParams.height = i10;
        viewFindViewById.setLayoutParams(layoutParams);
    }

    public void yxejkub(boolean z10) {
        this.vzUOf = null;
        this.tsE7SX = null;
        this.yTL1Gt = false;
        if (this.cYUiV) {
            this.cYUiV = false;
            ceTXybVl(z10);
        }
        this.egwiL.setEnabled(true);
    }

    public void z3luKc() {
        if (this.dNE3s == null && oyaOvpOs()) {
            SFMiYa sFMiYa = this.rIHX3;
            if (sFMiYa != null) {
                sFMiYa.cancel(true);
            }
            SFMiYa sFMiYa2 = new SFMiYa();
            this.rIHX3 = sFMiYa2;
            sFMiYa2.execute(new Void[0]);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RFQ3AA8(Context context, int i10) {
        Context contextAXYSYCVY = androidx.mediarouter.app.HicDZW.aXYSYCVY(context, i10, true);
        super(contextAXYSYCVY, androidx.mediarouter.app.HicDZW.eLbhX59K(contextAXYSYCVY));
        this.aunfN = true;
        this.n9X1Hwmn = new LNd998w();
        this.xINpNt2d = getContext();
        this.dUMDR3 = new U080F();
        androidx.mediarouter.media.W7Cnq5 w7Cnq5OZ7qYn = androidx.mediarouter.media.W7Cnq5.oZ7qYn(this.xINpNt2d);
        this.vo5p9AUA = w7Cnq5OZ7qYn;
        this.gmzPK = new VI3TfJlk();
        this.zYD7SXW6 = w7Cnq5OZ7qYn.q1ORKN();
        wtGiK9b(w7Cnq5OZ7qYn.rjljd6i());
        this.qfNLGfG = this.xINpNt2d.getResources().getDimensionPixelSize(o27dfwyf.LNd998w.mr_controller_volume_group_list_padding_top);
        this.e6J7pX = (AccessibilityManager) this.xINpNt2d.getSystemService("accessibility");
        this.fuOP47Cb = AnimationUtils.loadInterpolator(contextAXYSYCVY, o27dfwyf.GU39Hcg.mr_linear_out_slow_in);
        this.rpQQ1bZ = AnimationUtils.loadInterpolator(contextAXYSYCVY, o27dfwyf.GU39Hcg.mr_fast_out_slow_in);
        this.j22Ow9vN = new AccelerateDecelerateInterpolator();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class Bv3FS implements Animation.AnimationListener {
        public Bv3FS() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            RFQ3AA8.this.egwiL.aXYSYCVY();
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            rfq3aa8.egwiL.postDelayed(rfq3aa8.n9X1Hwmn, rfq3aa8.v89owQ);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class AnimationAnimationListenerC0621RFQ3AA8 implements Animation.AnimationListener {
        public AnimationAnimationListenerC0621RFQ3AA8() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            RFQ3AA8.this.yxejkub(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements View.OnClickListener {
        public XbU7b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
