package androidx.mediarouter.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.VI3TfJlk;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg extends VI3TfJlk {
    public static final boolean iKLSkMU1 = Log.isLoggable("MediaRouteCtrlDialog", 3);
    public boolean aunfN;
    public final Handler bBHqyf;
    public Button c7YX1WU9;
    public C0618GU39Hcg cOkM2;
    public long ca3iT;
    public Context dNE3s;
    public ImageView egwiL;
    public final List fdmP9GD;
    public MediaDescriptionCompat gWHlGdCk;
    public androidx.mediarouter.media.XbU7b gmzPK;
    public boolean gzG2nSGx;
    public TextView hPPIn;
    public boolean i2VlO;
    public Bitmap iAc5tE;
    public View jac3rpKK;
    public Uri jjhZYMmG;
    public boolean kEFka3;
    public Bitmap kTQyJgB;
    public androidx.mediarouter.media.W7Cnq5.HicDZW lw3QOa;
    public ImageButton lxTJQA;
    public LNd998w mmRtg;
    public boolean nhkrxQ;
    public final androidx.mediarouter.media.W7Cnq5 njNibPNp;
    public final List pz7TsV;
    public Map qLTwSRg;
    public int qfNLGfG;
    public N1vNRFSd rNBr2J6;
    public JQAVH sRtu3PUY;
    public TextView tEbMphw;
    public MediaControllerCompat tsE7SX;
    public ImageView unpHX;
    public final W7Cnq5 vo5p9AUA;
    public final List vskcqLTQ;
    public String vzUOf;
    public boolean xDFeab8G;
    public final List xINpNt2d;
    public RecyclerView xnFvJEz;
    public Map ytgMq;
    public androidx.mediarouter.media.W7Cnq5.HicDZW zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GU39Hcg.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Comparator {
        public static final HicDZW njNibPNp = new HicDZW();

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW2) {
            return hicDZW.uTIfLNK0().compareToIgnoreCase(hicDZW2.uTIfLNK0());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements SeekBar.OnSeekBarChangeListener {
        public JQAVH() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            if (z10) {
                androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) seekBar.getTag();
                XbU7b xbU7b = (XbU7b) GU39Hcg.this.ytgMq.get(hicDZW.qLLw0g());
                if (xbU7b != null) {
                    xbU7b.sMxPLer(i10 == 0);
                }
                hicDZW.z3luKc(i10);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            GU39Hcg gU39Hcg = GU39Hcg.this;
            if (gU39Hcg.lw3QOa != null) {
                gU39Hcg.bBHqyf.removeMessages(2);
            }
            GU39Hcg.this.lw3QOa = (androidx.mediarouter.media.W7Cnq5.HicDZW) seekBar.getTag();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            GU39Hcg.this.bBHqyf.sendEmptyMessageDelayed(2, 500L);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends AsyncTask {
        public final Uri aXYSYCVY;
        public int eLbhX59K;
        public final Bitmap eszJ2B0a;

        public LNd998w() {
            MediaDescriptionCompat mediaDescriptionCompat = GU39Hcg.this.gWHlGdCk;
            Bitmap bitmapAXYSYCVY = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.aXYSYCVY();
            this.eszJ2B0a = GU39Hcg.oZ7qYn(bitmapAXYSYCVY) ? null : bitmapAXYSYCVY;
            MediaDescriptionCompat mediaDescriptionCompat2 = GU39Hcg.this.gWHlGdCk;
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
                                options.inSampleSize = Math.max(1, Integer.highestOneBit(options.outHeight / GU39Hcg.this.dNE3s.getResources().getDimensionPixelSize(o27dfwyf.LNd998w.mr_cast_meta_art_size)));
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
            if (GU39Hcg.oZ7qYn(bitmap)) {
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
                inputStreamOpenInputStream = GU39Hcg.this.dNE3s.getContentResolver().openInputStream(uri);
            } else {
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(uri.toString()).openConnection());
                uRLConnection.setConnectTimeout(SDKConstants.DEFAULT_TIMEOUT);
                uRLConnection.setReadTimeout(SDKConstants.DEFAULT_TIMEOUT);
                inputStreamOpenInputStream = uRLConnection.getInputStream();
            }
            if (inputStreamOpenInputStream == null) {
                return null;
            }
            return new BufferedInputStream(inputStreamOpenInputStream);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            GU39Hcg.this.osx7Pl0E();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Bitmap bitmap) {
            GU39Hcg gU39Hcg = GU39Hcg.this;
            gU39Hcg.mmRtg = null;
            if (wodoxfe.LNd998w.eszJ2B0a(gU39Hcg.iAc5tE, this.eszJ2B0a) && wodoxfe.LNd998w.eszJ2B0a(GU39Hcg.this.jjhZYMmG, this.aXYSYCVY)) {
                return;
            }
            GU39Hcg gU39Hcg2 = GU39Hcg.this;
            gU39Hcg2.iAc5tE = this.eszJ2B0a;
            gU39Hcg2.kTQyJgB = bitmap;
            gU39Hcg2.jjhZYMmG = this.aXYSYCVY;
            gU39Hcg2.qfNLGfG = this.eLbhX59K;
            gU39Hcg2.xDFeab8G = true;
            gU39Hcg2.rJCQt16();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Handler {
        public MY3jR() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                GU39Hcg.this.rtsRj();
                return;
            }
            if (i10 != 2) {
                return;
            }
            GU39Hcg gU39Hcg = GU39Hcg.this;
            if (gU39Hcg.lw3QOa != null) {
                gU39Hcg.lw3QOa = null;
                gU39Hcg.oyaOvpOs();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd extends MediaControllerCompat.MY3jR {
        public N1vNRFSd() {
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.MY3jR
        public void rjljd6i() {
            GU39Hcg gU39Hcg = GU39Hcg.this;
            MediaControllerCompat mediaControllerCompat = gU39Hcg.tsE7SX;
            if (mediaControllerCompat != null) {
                mediaControllerCompat.oZ7qYn(gU39Hcg.rNBr2J6);
                GU39Hcg.this.tsE7SX = null;
            }
        }

        @Override // android.support.v4.media.session.MediaControllerCompat.MY3jR
        public void zDWsfFRp(MediaMetadataCompat mediaMetadataCompat) {
            GU39Hcg.this.gWHlGdCk = mediaMetadataCompat == null ? null : mediaMetadataCompat.eLbhX59K();
            GU39Hcg.this.qLLw0g();
            GU39Hcg.this.rJCQt16();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (GU39Hcg.this.zYD7SXW6.wtGiK9b()) {
                GU39Hcg.this.njNibPNp.oyaOvpOs(2);
            }
            GU39Hcg.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class W7Cnq5 extends androidx.mediarouter.media.W7Cnq5.AAnYcst {
        public W7Cnq5() {
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void dUI84(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            GU39Hcg.this.rtsRj();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void ivfTYNl(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            androidx.mediarouter.media.W7Cnq5.HicDZW.MY3jR mY3jROZ7qYn;
            if (hicDZW == GU39Hcg.this.zYD7SXW6 && hicDZW.dUI84() != null) {
                for (androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW2 : hicDZW.rJCQt16().osx7Pl0E()) {
                    if (!GU39Hcg.this.zYD7SXW6.q1ORKN().contains(hicDZW2) && (mY3jROZ7qYn = GU39Hcg.this.zYD7SXW6.oZ7qYn(hicDZW2)) != null && mY3jROZ7qYn.aXYSYCVY() && !GU39Hcg.this.fdmP9GD.contains(hicDZW2)) {
                        GU39Hcg.this.oyaOvpOs();
                        GU39Hcg.this.jAM6dcNA();
                        return;
                    }
                }
            }
            GU39Hcg.this.rtsRj();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void oZ7qYn(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            GU39Hcg gU39Hcg = GU39Hcg.this;
            gU39Hcg.zYD7SXW6 = hicDZW;
            gU39Hcg.kEFka3 = false;
            gU39Hcg.oyaOvpOs();
            GU39Hcg.this.jAM6dcNA();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void qLLw0g(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            GU39Hcg.this.rtsRj();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void uTIfLNK0(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            XbU7b xbU7b;
            hicDZW.rtsRj();
            boolean z10 = GU39Hcg.iKLSkMU1;
            GU39Hcg gU39Hcg = GU39Hcg.this;
            if (gU39Hcg.lw3QOa == hicDZW || (xbU7b = (XbU7b) gU39Hcg.ytgMq.get(hicDZW.qLLw0g())) == null) {
                return;
            }
            xbU7b.c1pvtY();
        }

        @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
        public void zDWsfFRp(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            GU39Hcg.this.rtsRj();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class XbU7b extends RecyclerView.GMtmhHQ {
        public final MediaRouteVolumeSlider gmzPK;
        public androidx.mediarouter.media.W7Cnq5.HicDZW njNibPNp;
        public final ImageButton vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements View.OnClickListener {
            public MY3jR() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                GU39Hcg gU39Hcg = GU39Hcg.this;
                if (gU39Hcg.lw3QOa != null) {
                    gU39Hcg.bBHqyf.removeMessages(2);
                }
                XbU7b xbU7b = XbU7b.this;
                GU39Hcg.this.lw3QOa = xbU7b.njNibPNp;
                boolean zIsActivated = view.isActivated();
                boolean z10 = !zIsActivated;
                int iBsO5Vo = !zIsActivated ? 0 : XbU7b.this.bsO5Vo();
                XbU7b.this.sMxPLer(z10);
                XbU7b.this.gmzPK.setProgress(iBsO5Vo);
                XbU7b.this.njNibPNp.z3luKc(iBsO5Vo);
                GU39Hcg.this.bBHqyf.sendEmptyMessageDelayed(2, 500L);
            }
        }

        public XbU7b(View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
            super(view);
            this.vo5p9AUA = imageButton;
            this.gmzPK = mediaRouteVolumeSlider;
            imageButton.setImageDrawable(androidx.mediarouter.app.HicDZW.qLLw0g(GU39Hcg.this.dNE3s));
            androidx.mediarouter.app.HicDZW.bsO5Vo(GU39Hcg.this.dNE3s, mediaRouteVolumeSlider);
        }

        public int bsO5Vo() {
            Integer num = (Integer) GU39Hcg.this.qLTwSRg.get(this.njNibPNp.qLLw0g());
            if (num == null) {
                return 1;
            }
            return Math.max(1, num.intValue());
        }

        public void c1pvtY() {
            int iRtsRj = this.njNibPNp.rtsRj();
            sMxPLer(iRtsRj == 0);
            this.gmzPK.setProgress(iRtsRj);
        }

        public void n84TFkA9(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
            int iRtsRj = hicDZW.rtsRj();
            this.vo5p9AUA.setActivated(iRtsRj == 0);
            this.vo5p9AUA.setOnClickListener(new MY3jR());
            this.gmzPK.setTag(this.njNibPNp);
            this.gmzPK.setMax(hicDZW.n84TFkA9());
            this.gmzPK.setProgress(iRtsRj);
            this.gmzPK.setOnSeekBarChangeListener(GU39Hcg.this.sRtu3PUY);
        }

        public void sMxPLer(boolean z10) {
            if (this.vo5p9AUA.isActivated() == z10) {
                return;
            }
            this.vo5p9AUA.setActivated(z10);
            if (z10) {
                GU39Hcg.this.qLTwSRg.put(this.njNibPNp.qLLw0g(), Integer.valueOf(this.gmzPK.getProgress()));
            } else {
                GU39Hcg.this.qLTwSRg.remove(this.njNibPNp.qLLw0g());
            }
        }
    }

    public GU39Hcg(Context context) {
        this(context, 0);
    }

    public static Bitmap ivfTYNl(Bitmap bitmap, float f10, Context context) {
        RenderScript renderScriptCreate = RenderScript.create(context);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(renderScriptCreate, bitmap);
        Allocation allocationCreateTyped = Allocation.createTyped(renderScriptCreate, allocationCreateFromBitmap.getType());
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        scriptIntrinsicBlurCreate.setRadius(f10);
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        Bitmap bitmapCopy = bitmap.copy(bitmap.getConfig(), true);
        allocationCreateTyped.copyTo(bitmapCopy);
        allocationCreateFromBitmap.destroy();
        allocationCreateTyped.destroy();
        scriptIntrinsicBlurCreate.destroy();
        renderScriptCreate.destroy();
        return bitmapCopy;
    }

    public static boolean oZ7qYn(Bitmap bitmap) {
        return bitmap != null && bitmap.isRecycled();
    }

    public static void q1ORKN(View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i10;
        view.setLayoutParams(layoutParams);
    }

    private void uTIfLNK0(MediaSessionCompat.Token token) {
        MediaControllerCompat mediaControllerCompat = this.tsE7SX;
        if (mediaControllerCompat != null) {
            mediaControllerCompat.oZ7qYn(this.rNBr2J6);
            this.tsE7SX = null;
        }
        if (token != null && this.zigsCJW) {
            MediaControllerCompat mediaControllerCompat2 = new MediaControllerCompat(this.dNE3s, token);
            this.tsE7SX = mediaControllerCompat2;
            mediaControllerCompat2.osx7Pl0E(this.rNBr2J6);
            MediaMetadataCompat mediaMetadataCompatAXYSYCVY = this.tsE7SX.aXYSYCVY();
            this.gWHlGdCk = mediaMetadataCompatAXYSYCVY != null ? mediaMetadataCompatAXYSYCVY.eLbhX59K() : null;
            qLLw0g();
            rJCQt16();
        }
    }

    public List dUI84() {
        ArrayList arrayList = new ArrayList();
        for (androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW : this.zYD7SXW6.rJCQt16().osx7Pl0E()) {
            androidx.mediarouter.media.W7Cnq5.HicDZW.MY3jR mY3jROZ7qYn = this.zYD7SXW6.oZ7qYn(hicDZW);
            if (mY3jROZ7qYn != null && mY3jROZ7qYn.aXYSYCVY()) {
                arrayList.add(hicDZW);
            }
        }
        return arrayList;
    }

    public void jAM6dcNA() {
        this.xINpNt2d.clear();
        this.fdmP9GD.clear();
        this.vskcqLTQ.clear();
        this.xINpNt2d.addAll(this.zYD7SXW6.q1ORKN());
        for (androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW : this.zYD7SXW6.rJCQt16().osx7Pl0E()) {
            androidx.mediarouter.media.W7Cnq5.HicDZW.MY3jR mY3jROZ7qYn = this.zYD7SXW6.oZ7qYn(hicDZW);
            if (mY3jROZ7qYn != null) {
                if (mY3jROZ7qYn.aXYSYCVY()) {
                    this.fdmP9GD.add(hicDZW);
                }
                if (mY3jROZ7qYn.eLbhX59K()) {
                    this.vskcqLTQ.add(hicDZW);
                }
            }
        }
        zPJpxWz(this.fdmP9GD);
        zPJpxWz(this.vskcqLTQ);
        List list = this.xINpNt2d;
        HicDZW hicDZW2 = HicDZW.njNibPNp;
        Collections.sort(list, hicDZW2);
        Collections.sort(this.fdmP9GD, hicDZW2);
        Collections.sort(this.vskcqLTQ, hicDZW2);
        this.cOkM2.jAM6dcNA();
    }

    public void mTWLV() {
        getWindow().setLayout(androidx.mediarouter.app.XbU7b.eLbhX59K(this.dNE3s), androidx.mediarouter.app.XbU7b.eszJ2B0a(this.dNE3s));
        this.iAc5tE = null;
        this.jjhZYMmG = null;
        qLLw0g();
        rJCQt16();
        rtsRj();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.zigsCJW = true;
        this.njNibPNp.aXYSYCVY(this.gmzPK, this.vo5p9AUA, 1);
        jAM6dcNA();
        uTIfLNK0(this.njNibPNp.rjljd6i());
    }

    @Override // androidx.appcompat.app.VI3TfJlk, androidx.activity.Gyx10a, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(o27dfwyf.HicDZW.mr_cast_dialog);
        androidx.mediarouter.app.HicDZW.rtsRj(this.dNE3s, this);
        ImageButton imageButton = (ImageButton) findViewById(o27dfwyf.XbU7b.mr_cast_close_button);
        this.lxTJQA = imageButton;
        imageButton.setColorFilter(-1);
        this.lxTJQA.setOnClickListener(new AAnYcst());
        Button button = (Button) findViewById(o27dfwyf.XbU7b.mr_cast_stop_button);
        this.c7YX1WU9 = button;
        button.setTextColor(-1);
        this.c7YX1WU9.setOnClickListener(new RFQ3AA8());
        this.cOkM2 = new C0618GU39Hcg();
        RecyclerView recyclerView = (RecyclerView) findViewById(o27dfwyf.XbU7b.mr_cast_list);
        this.xnFvJEz = recyclerView;
        recyclerView.setAdapter(this.cOkM2);
        this.xnFvJEz.setLayoutManager(new LinearLayoutManager(this.dNE3s));
        this.sRtu3PUY = new JQAVH();
        this.ytgMq = new HashMap();
        this.qLTwSRg = new HashMap();
        this.unpHX = (ImageView) findViewById(o27dfwyf.XbU7b.mr_cast_meta_background);
        this.jac3rpKK = findViewById(o27dfwyf.XbU7b.mr_cast_meta_black_scrim);
        this.egwiL = (ImageView) findViewById(o27dfwyf.XbU7b.mr_cast_meta_art);
        TextView textView = (TextView) findViewById(o27dfwyf.XbU7b.mr_cast_meta_title);
        this.hPPIn = textView;
        textView.setTextColor(-1);
        TextView textView2 = (TextView) findViewById(o27dfwyf.XbU7b.mr_cast_meta_subtitle);
        this.tEbMphw = textView2;
        textView2.setTextColor(-1);
        this.vzUOf = this.dNE3s.getResources().getString(o27dfwyf.JQAVH.mr_cast_dialog_title_view_placeholder);
        this.i2VlO = true;
        mTWLV();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.zigsCJW = false;
        this.njNibPNp.mTWLV(this.vo5p9AUA);
        this.bBHqyf.removeCallbacksAndMessages(null);
        uTIfLNK0(null);
    }

    public void osx7Pl0E() {
        this.xDFeab8G = false;
        this.kTQyJgB = null;
        this.qfNLGfG = 0;
    }

    public void oyaOvpOs() {
        if (this.gzG2nSGx) {
            rtsRj();
        }
        if (this.aunfN) {
            rJCQt16();
        }
    }

    public void qLLw0g() {
        MediaDescriptionCompat mediaDescriptionCompat = this.gWHlGdCk;
        Bitmap bitmapAXYSYCVY = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.aXYSYCVY();
        MediaDescriptionCompat mediaDescriptionCompat2 = this.gWHlGdCk;
        Uri uriELbhX59K = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.eLbhX59K() : null;
        LNd998w lNd998w = this.mmRtg;
        Bitmap bitmapAXYSYCVY2 = lNd998w == null ? this.iAc5tE : lNd998w.aXYSYCVY();
        LNd998w lNd998w2 = this.mmRtg;
        Uri uriELbhX59K2 = lNd998w2 == null ? this.jjhZYMmG : lNd998w2.eLbhX59K();
        if (bitmapAXYSYCVY2 != bitmapAXYSYCVY || (bitmapAXYSYCVY2 == null && !wodoxfe.LNd998w.eszJ2B0a(uriELbhX59K2, uriELbhX59K))) {
            LNd998w lNd998w3 = this.mmRtg;
            if (lNd998w3 != null) {
                lNd998w3.cancel(true);
            }
            LNd998w lNd998w4 = new LNd998w();
            this.mmRtg = lNd998w4;
            lNd998w4.execute(new Void[0]);
        }
    }

    public void rJCQt16() {
        if (yxejkub()) {
            this.aunfN = true;
            return;
        }
        this.aunfN = false;
        if (!this.zYD7SXW6.wtGiK9b() || this.zYD7SXW6.sMxPLer()) {
            dismiss();
        }
        if (!this.xDFeab8G || oZ7qYn(this.kTQyJgB) || this.kTQyJgB == null) {
            if (oZ7qYn(this.kTQyJgB)) {
                Objects.toString(this.kTQyJgB);
            }
            this.egwiL.setVisibility(8);
            this.jac3rpKK.setVisibility(8);
            this.unpHX.setImageBitmap(null);
        } else {
            this.egwiL.setVisibility(0);
            this.egwiL.setImageBitmap(this.kTQyJgB);
            this.egwiL.setBackgroundColor(this.qfNLGfG);
            this.jac3rpKK.setVisibility(0);
            this.unpHX.setImageBitmap(ivfTYNl(this.kTQyJgB, 10.0f, this.dNE3s));
        }
        osx7Pl0E();
        MediaDescriptionCompat mediaDescriptionCompat = this.gWHlGdCk;
        CharSequence charSequenceOsx7Pl0E = mediaDescriptionCompat == null ? null : mediaDescriptionCompat.osx7Pl0E();
        boolean zIsEmpty = TextUtils.isEmpty(charSequenceOsx7Pl0E);
        MediaDescriptionCompat mediaDescriptionCompat2 = this.gWHlGdCk;
        CharSequence charSequenceIvfTYNl = mediaDescriptionCompat2 != null ? mediaDescriptionCompat2.ivfTYNl() : null;
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequenceIvfTYNl);
        if (zIsEmpty) {
            this.hPPIn.setText(this.vzUOf);
        } else {
            this.hPPIn.setText(charSequenceOsx7Pl0E);
        }
        if (zIsEmpty2) {
            this.tEbMphw.setVisibility(8);
        } else {
            this.tEbMphw.setText(charSequenceIvfTYNl);
            this.tEbMphw.setVisibility(0);
        }
    }

    public boolean rjljd6i(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
        return !hicDZW.sMxPLer() && hicDZW.c1pvtY() && hicDZW.gA0EO(this.gmzPK) && this.zYD7SXW6 != hicDZW;
    }

    public void rtsRj() {
        if (this.zigsCJW) {
            if (SystemClock.uptimeMillis() - this.ca3iT < 300) {
                this.bBHqyf.removeMessages(1);
                this.bBHqyf.sendEmptyMessageAtTime(1, this.ca3iT + 300);
            } else {
                if (yxejkub()) {
                    this.gzG2nSGx = true;
                    return;
                }
                this.gzG2nSGx = false;
                if (!this.zYD7SXW6.wtGiK9b() || this.zYD7SXW6.sMxPLer()) {
                    dismiss();
                }
                this.ca3iT = SystemClock.uptimeMillis();
                this.cOkM2.rJCQt16();
            }
        }
    }

    public void uYRSwDm(androidx.mediarouter.media.XbU7b xbU7b) {
        if (xbU7b == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.gmzPK.equals(xbU7b)) {
            return;
        }
        this.gmzPK = xbU7b;
        if (this.zigsCJW) {
            this.njNibPNp.mTWLV(this.vo5p9AUA);
            this.njNibPNp.aXYSYCVY(xbU7b, this.vo5p9AUA, 1);
            jAM6dcNA();
        }
    }

    public final boolean yxejkub() {
        if (this.lw3QOa != null || this.kEFka3 || this.nhkrxQ) {
            return true;
        }
        return !this.i2VlO;
    }

    public void zPJpxWz(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            if (!rjljd6i((androidx.mediarouter.media.W7Cnq5.HicDZW) list.get(size))) {
                list.remove(size);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GU39Hcg(Context context, int i10) {
        Context contextAXYSYCVY = androidx.mediarouter.app.HicDZW.aXYSYCVY(context, i10, false);
        super(contextAXYSYCVY, androidx.mediarouter.app.HicDZW.eLbhX59K(contextAXYSYCVY));
        this.gmzPK = androidx.mediarouter.media.XbU7b.eLbhX59K;
        this.xINpNt2d = new ArrayList();
        this.fdmP9GD = new ArrayList();
        this.vskcqLTQ = new ArrayList();
        this.pz7TsV = new ArrayList();
        this.bBHqyf = new MY3jR();
        Context context2 = getContext();
        this.dNE3s = context2;
        androidx.mediarouter.media.W7Cnq5 w7Cnq5OZ7qYn = androidx.mediarouter.media.W7Cnq5.oZ7qYn(context2);
        this.njNibPNp = w7Cnq5OZ7qYn;
        this.vo5p9AUA = new W7Cnq5();
        this.zYD7SXW6 = w7Cnq5OZ7qYn.q1ORKN();
        this.rNBr2J6 = new N1vNRFSd();
        uTIfLNK0(w7Cnq5OZ7qYn.rjljd6i());
    }

    /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0618GU39Hcg extends RecyclerView.GU39Hcg {
        public final Drawable fdmP9GD;
        public final Drawable gmzPK;
        public final int pz7TsV;
        public final LayoutInflater vo5p9AUA;
        public XbU7b vskcqLTQ;
        public final Drawable xINpNt2d;
        public final Drawable zYD7SXW6;
        public final ArrayList njNibPNp = new ArrayList();
        public final Interpolator dNE3s = new AccelerateDecelerateInterpolator();

        /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$LNd998w */
        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w extends XbU7b {
            public final int fdmP9GD;
            public final TextView xINpNt2d;

            public LNd998w(View view) {
                super(view, (ImageButton) view.findViewById(o27dfwyf.XbU7b.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(o27dfwyf.XbU7b.mr_cast_volume_slider));
                this.xINpNt2d = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_group_volume_route_name);
                Resources resources = GU39Hcg.this.dNE3s.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(o27dfwyf.LNd998w.mr_dynamic_volume_group_list_item_height, typedValue, true);
                this.fdmP9GD = (int) typedValue.getDimension(displayMetrics);
            }

            public void eImdmIyv(XbU7b xbU7b) {
                GU39Hcg.q1ORKN(this.itemView, C0618GU39Hcg.this.uTIfLNK0() ? this.fdmP9GD : 0);
                androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) xbU7b.eszJ2B0a();
                super.n84TFkA9(hicDZW);
                this.xINpNt2d.setText(hicDZW.uTIfLNK0());
            }

            public int mK94T() {
                return this.fdmP9GD;
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR extends Animation {
            public final /* synthetic */ View gmzPK;
            public final /* synthetic */ int njNibPNp;
            public final /* synthetic */ int vo5p9AUA;

            public MY3jR(int i10, int i11, View view) {
                this.njNibPNp = i10;
                this.vo5p9AUA = i11;
                this.gmzPK = view;
            }

            @Override // android.view.animation.Animation
            public void applyTransformation(float f10, Transformation transformation) {
                int i10 = this.njNibPNp;
                int i11 = this.vo5p9AUA;
                GU39Hcg.q1ORKN(this.gmzPK, i11 + ((int) ((i10 - i11) * f10)));
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$N1vNRFSd */
        /* JADX INFO: compiled from: Obfuscated */
        public class N1vNRFSd extends RecyclerView.GMtmhHQ {
            public final TextView njNibPNp;

            public N1vNRFSd(View view) {
                super(view);
                this.njNibPNp = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_cast_header_name);
            }

            public void n84TFkA9(XbU7b xbU7b) {
                this.njNibPNp.setText(xbU7b.eszJ2B0a().toString());
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$RFQ3AA8 */
        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 extends RecyclerView.GMtmhHQ {
            public androidx.mediarouter.media.W7Cnq5.HicDZW fdmP9GD;
            public final ProgressBar gmzPK;
            public final View njNibPNp;
            public final ImageView vo5p9AUA;
            public final float xINpNt2d;
            public final TextView zYD7SXW6;

            /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$RFQ3AA8$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements View.OnClickListener {
                public MY3jR() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                    GU39Hcg.this.njNibPNp.rtsRj(rfq3aa8.fdmP9GD);
                    RFQ3AA8.this.vo5p9AUA.setVisibility(4);
                    RFQ3AA8.this.gmzPK.setVisibility(0);
                }
            }

            public RFQ3AA8(View view) {
                super(view);
                this.njNibPNp = view;
                this.vo5p9AUA = (ImageView) view.findViewById(o27dfwyf.XbU7b.mr_cast_group_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(o27dfwyf.XbU7b.mr_cast_group_progress_bar);
                this.gmzPK = progressBar;
                this.zYD7SXW6 = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_cast_group_name);
                this.xINpNt2d = androidx.mediarouter.app.HicDZW.oZ7qYn(GU39Hcg.this.dNE3s);
                androidx.mediarouter.app.HicDZW.oyaOvpOs(GU39Hcg.this.dNE3s, progressBar);
            }

            private boolean bsO5Vo(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
                List listQ1ORKN = GU39Hcg.this.zYD7SXW6.q1ORKN();
                return (listQ1ORKN.size() == 1 && listQ1ORKN.get(0) == hicDZW) ? false : true;
            }

            public void n84TFkA9(XbU7b xbU7b) {
                androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) xbU7b.eszJ2B0a();
                this.fdmP9GD = hicDZW;
                this.vo5p9AUA.setVisibility(0);
                this.gmzPK.setVisibility(4);
                this.njNibPNp.setAlpha(bsO5Vo(hicDZW) ? 1.0f : this.xINpNt2d);
                this.njNibPNp.setOnClickListener(new MY3jR());
                this.vo5p9AUA.setImageDrawable(C0618GU39Hcg.this.qLLw0g(hicDZW));
                this.zYD7SXW6.setText(hicDZW.uTIfLNK0());
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$W7Cnq5 */
        /* JADX INFO: compiled from: Obfuscated */
        public class W7Cnq5 extends XbU7b {
            public final int bBHqyf;
            public final int ca3iT;
            public final RelativeLayout dNE3s;
            public final ImageView fdmP9GD;
            public final CheckBox i2VlO;
            public final TextView pz7TsV;
            public final ProgressBar vskcqLTQ;
            public final View xINpNt2d;
            public final View.OnClickListener xnFvJEz;
            public final float zigsCJW;

            /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$W7Cnq5$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements View.OnClickListener {
                public MY3jR() {
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    W7Cnq5 w7Cnq5 = W7Cnq5.this;
                    boolean zETQUrp = w7Cnq5.eTQUrp(w7Cnq5.njNibPNp);
                    boolean z10 = !zETQUrp;
                    boolean zEImdmIyv = W7Cnq5.this.njNibPNp.eImdmIyv();
                    if (zETQUrp) {
                        W7Cnq5 w7Cnq6 = W7Cnq5.this;
                        GU39Hcg.this.njNibPNp.rJCQt16(w7Cnq6.njNibPNp);
                    } else {
                        W7Cnq5 w7Cnq7 = W7Cnq5.this;
                        GU39Hcg.this.njNibPNp.eLbhX59K(w7Cnq7.njNibPNp);
                    }
                    W7Cnq5.this.nyeBEo(z10, !zEImdmIyv);
                    if (zEImdmIyv) {
                        List listQ1ORKN = GU39Hcg.this.zYD7SXW6.q1ORKN();
                        for (androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW : W7Cnq5.this.njNibPNp.q1ORKN()) {
                            if (listQ1ORKN.contains(hicDZW) != z10) {
                                XbU7b xbU7b = (XbU7b) GU39Hcg.this.ytgMq.get(hicDZW.qLLw0g());
                                if (xbU7b instanceof W7Cnq5) {
                                    ((W7Cnq5) xbU7b).nyeBEo(z10, true);
                                }
                            }
                        }
                    }
                    W7Cnq5 w7Cnq8 = W7Cnq5.this;
                    C0618GU39Hcg.this.mTWLV(w7Cnq8.njNibPNp, z10);
                }
            }

            public W7Cnq5(View view) {
                super(view, (ImageButton) view.findViewById(o27dfwyf.XbU7b.mr_cast_mute_button), (MediaRouteVolumeSlider) view.findViewById(o27dfwyf.XbU7b.mr_cast_volume_slider));
                this.xnFvJEz = new MY3jR();
                this.xINpNt2d = view;
                this.fdmP9GD = (ImageView) view.findViewById(o27dfwyf.XbU7b.mr_cast_route_icon);
                ProgressBar progressBar = (ProgressBar) view.findViewById(o27dfwyf.XbU7b.mr_cast_route_progress_bar);
                this.vskcqLTQ = progressBar;
                this.pz7TsV = (TextView) view.findViewById(o27dfwyf.XbU7b.mr_cast_route_name);
                this.dNE3s = (RelativeLayout) view.findViewById(o27dfwyf.XbU7b.mr_cast_volume_layout);
                CheckBox checkBox = (CheckBox) view.findViewById(o27dfwyf.XbU7b.mr_cast_checkbox);
                this.i2VlO = checkBox;
                checkBox.setButtonDrawable(androidx.mediarouter.app.HicDZW.ivfTYNl(GU39Hcg.this.dNE3s));
                androidx.mediarouter.app.HicDZW.oyaOvpOs(GU39Hcg.this.dNE3s, progressBar);
                this.zigsCJW = androidx.mediarouter.app.HicDZW.oZ7qYn(GU39Hcg.this.dNE3s);
                Resources resources = GU39Hcg.this.dNE3s.getResources();
                DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                TypedValue typedValue = new TypedValue();
                resources.getValue(o27dfwyf.LNd998w.mr_dynamic_dialog_row_height, typedValue, true);
                this.ca3iT = (int) typedValue.getDimension(displayMetrics);
                this.bBHqyf = 0;
            }

            public void eImdmIyv(XbU7b xbU7b) {
                androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW = (androidx.mediarouter.media.W7Cnq5.HicDZW) xbU7b.eszJ2B0a();
                if (hicDZW == GU39Hcg.this.zYD7SXW6 && hicDZW.q1ORKN().size() > 0) {
                    for (androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW2 : hicDZW.q1ORKN()) {
                        if (!GU39Hcg.this.fdmP9GD.contains(hicDZW2)) {
                            hicDZW = hicDZW2;
                            break;
                        }
                    }
                }
                n84TFkA9(hicDZW);
                this.fdmP9GD.setImageDrawable(C0618GU39Hcg.this.qLLw0g(hicDZW));
                this.pz7TsV.setText(hicDZW.uTIfLNK0());
                this.i2VlO.setVisibility(0);
                boolean zETQUrp = eTQUrp(hicDZW);
                boolean zMK94T = mK94T(hicDZW);
                this.i2VlO.setChecked(zETQUrp);
                this.vskcqLTQ.setVisibility(4);
                this.fdmP9GD.setVisibility(0);
                this.xINpNt2d.setEnabled(zMK94T);
                this.i2VlO.setEnabled(zMK94T);
                this.vo5p9AUA.setEnabled(zMK94T || zETQUrp);
                this.gmzPK.setEnabled(zMK94T || zETQUrp);
                this.xINpNt2d.setOnClickListener(this.xnFvJEz);
                this.i2VlO.setOnClickListener(this.xnFvJEz);
                GU39Hcg.q1ORKN(this.dNE3s, (!zETQUrp || this.njNibPNp.eImdmIyv()) ? this.bBHqyf : this.ca3iT);
                float f10 = 1.0f;
                this.xINpNt2d.setAlpha((zMK94T || zETQUrp) ? 1.0f : this.zigsCJW);
                CheckBox checkBox = this.i2VlO;
                if (!zMK94T && zETQUrp) {
                    f10 = this.zigsCJW;
                }
                checkBox.setAlpha(f10);
            }

            public boolean eTQUrp(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
                if (hicDZW.wtGiK9b()) {
                    return true;
                }
                androidx.mediarouter.media.W7Cnq5.HicDZW.MY3jR mY3jROZ7qYn = GU39Hcg.this.zYD7SXW6.oZ7qYn(hicDZW);
                return mY3jROZ7qYn != null && mY3jROZ7qYn.eszJ2B0a() == 3;
            }

            public final boolean mK94T(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
                if (GU39Hcg.this.pz7TsV.contains(hicDZW)) {
                    return false;
                }
                if (eTQUrp(hicDZW) && GU39Hcg.this.zYD7SXW6.q1ORKN().size() < 2) {
                    return false;
                }
                if (!eTQUrp(hicDZW)) {
                    return true;
                }
                androidx.mediarouter.media.W7Cnq5.HicDZW.MY3jR mY3jROZ7qYn = GU39Hcg.this.zYD7SXW6.oZ7qYn(hicDZW);
                return mY3jROZ7qYn != null && mY3jROZ7qYn.zDWsfFRp();
            }

            public void nyeBEo(boolean z10, boolean z11) {
                this.i2VlO.setEnabled(false);
                this.xINpNt2d.setEnabled(false);
                this.i2VlO.setChecked(z10);
                if (z10) {
                    this.fdmP9GD.setVisibility(4);
                    this.vskcqLTQ.setVisibility(0);
                }
                if (z11) {
                    C0618GU39Hcg.this.rjljd6i(this.dNE3s, z10 ? this.ca3iT : this.bBHqyf);
                }
            }
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$XbU7b */
        /* JADX INFO: compiled from: Obfuscated */
        public class XbU7b {
            public final int aXYSYCVY;
            public final Object eszJ2B0a;

            public XbU7b(Object obj, int i10) {
                this.eszJ2B0a = obj;
                this.aXYSYCVY = i10;
            }

            public int aXYSYCVY() {
                return this.aXYSYCVY;
            }

            public Object eszJ2B0a() {
                return this.eszJ2B0a;
            }
        }

        public C0618GU39Hcg() {
            this.vo5p9AUA = LayoutInflater.from(GU39Hcg.this.dNE3s);
            this.gmzPK = androidx.mediarouter.app.HicDZW.dUI84(GU39Hcg.this.dNE3s);
            this.zYD7SXW6 = androidx.mediarouter.app.HicDZW.rJCQt16(GU39Hcg.this.dNE3s);
            this.xINpNt2d = androidx.mediarouter.app.HicDZW.uTIfLNK0(GU39Hcg.this.dNE3s);
            this.fdmP9GD = androidx.mediarouter.app.HicDZW.uYRSwDm(GU39Hcg.this.dNE3s);
            this.pz7TsV = GU39Hcg.this.dNE3s.getResources().getInteger(o27dfwyf.W7Cnq5.mr_cast_volume_slider_layout_animation_duration_ms);
            jAM6dcNA();
        }

        private Drawable zPJpxWz(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            int iOsx7Pl0E = hicDZW.osx7Pl0E();
            if (iOsx7Pl0E == 1) {
                return this.zYD7SXW6;
            }
            if (iOsx7Pl0E != 2) {
                return hicDZW.eImdmIyv() ? this.fdmP9GD : this.gmzPK;
            }
            return this.xINpNt2d;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemCount() {
            return this.njNibPNp.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public int getItemViewType(int i10) {
            return q1ORKN(i10).aXYSYCVY();
        }

        public void jAM6dcNA() {
            this.njNibPNp.clear();
            this.vskcqLTQ = new XbU7b(GU39Hcg.this.zYD7SXW6, 1);
            if (GU39Hcg.this.xINpNt2d.isEmpty()) {
                this.njNibPNp.add(new XbU7b(GU39Hcg.this.zYD7SXW6, 3));
            } else {
                Iterator it2 = GU39Hcg.this.xINpNt2d.iterator();
                while (it2.hasNext()) {
                    this.njNibPNp.add(new XbU7b((androidx.mediarouter.media.W7Cnq5.HicDZW) it2.next(), 3));
                }
            }
            boolean z10 = false;
            if (!GU39Hcg.this.fdmP9GD.isEmpty()) {
                boolean z11 = false;
                for (androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW : GU39Hcg.this.fdmP9GD) {
                    if (!GU39Hcg.this.xINpNt2d.contains(hicDZW)) {
                        if (!z11) {
                            androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstDUI84 = GU39Hcg.this.zYD7SXW6.dUI84();
                            String strQLLw0g = aAnYcstDUI84 != null ? aAnYcstDUI84.qLLw0g() : null;
                            if (TextUtils.isEmpty(strQLLw0g)) {
                                strQLLw0g = GU39Hcg.this.dNE3s.getString(o27dfwyf.JQAVH.mr_dialog_groupable_header);
                            }
                            this.njNibPNp.add(new XbU7b(strQLLw0g, 2));
                            z11 = true;
                        }
                        this.njNibPNp.add(new XbU7b(hicDZW, 3));
                    }
                }
            }
            if (!GU39Hcg.this.vskcqLTQ.isEmpty()) {
                for (androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW2 : GU39Hcg.this.vskcqLTQ) {
                    androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW3 = GU39Hcg.this.zYD7SXW6;
                    if (hicDZW3 != hicDZW2) {
                        if (!z10) {
                            androidx.mediarouter.media.LNd998w.AAnYcst aAnYcstDUI85 = hicDZW3.dUI84();
                            String strQ1ORKN = aAnYcstDUI85 != null ? aAnYcstDUI85.q1ORKN() : null;
                            if (TextUtils.isEmpty(strQ1ORKN)) {
                                strQ1ORKN = GU39Hcg.this.dNE3s.getString(o27dfwyf.JQAVH.mr_dialog_transferable_header);
                            }
                            this.njNibPNp.add(new XbU7b(strQ1ORKN, 2));
                            z10 = true;
                        }
                        this.njNibPNp.add(new XbU7b(hicDZW2, 4));
                    }
                }
            }
            rJCQt16();
        }

        public void mTWLV(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW, boolean z10) {
            List listQ1ORKN = GU39Hcg.this.zYD7SXW6.q1ORKN();
            int iMax = Math.max(1, listQ1ORKN.size());
            if (hicDZW.eImdmIyv()) {
                Iterator it2 = hicDZW.q1ORKN().iterator();
                while (it2.hasNext()) {
                    if (listQ1ORKN.contains((androidx.mediarouter.media.W7Cnq5.HicDZW) it2.next()) != z10) {
                        iMax += z10 ? 1 : -1;
                    }
                }
            } else {
                iMax += z10 ? 1 : -1;
            }
            boolean zUTIfLNK0 = uTIfLNK0();
            boolean z11 = iMax >= 2;
            if (zUTIfLNK0 != z11) {
                RecyclerView.GMtmhHQ gMtmhHQFindViewHolderForAdapterPosition = GU39Hcg.this.xnFvJEz.findViewHolderForAdapterPosition(0);
                if (gMtmhHQFindViewHolderForAdapterPosition instanceof LNd998w) {
                    LNd998w lNd998w = (LNd998w) gMtmhHQFindViewHolderForAdapterPosition;
                    rjljd6i(lNd998w.itemView, z11 ? lNd998w.mK94T() : 0);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10) {
            int itemViewType = getItemViewType(i10);
            XbU7b xbU7bQ1ORKN = q1ORKN(i10);
            if (itemViewType == 1) {
                GU39Hcg.this.ytgMq.put(((androidx.mediarouter.media.W7Cnq5.HicDZW) xbU7bQ1ORKN.eszJ2B0a()).qLLw0g(), (XbU7b) gMtmhHQ);
                ((LNd998w) gMtmhHQ).eImdmIyv(xbU7bQ1ORKN);
            } else {
                if (itemViewType == 2) {
                    ((N1vNRFSd) gMtmhHQ).n84TFkA9(xbU7bQ1ORKN);
                    return;
                }
                if (itemViewType != 3) {
                    if (itemViewType != 4) {
                        return;
                    }
                    ((RFQ3AA8) gMtmhHQ).n84TFkA9(xbU7bQ1ORKN);
                } else {
                    GU39Hcg.this.ytgMq.put(((androidx.mediarouter.media.W7Cnq5.HicDZW) xbU7bQ1ORKN.eszJ2B0a()).qLLw0g(), (XbU7b) gMtmhHQ);
                    ((W7Cnq5) gMtmhHQ).eImdmIyv(xbU7bQ1ORKN);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if (i10 == 1) {
                return new LNd998w(this.vo5p9AUA.inflate(o27dfwyf.HicDZW.mr_cast_group_volume_item, viewGroup, false));
            }
            if (i10 == 2) {
                return new N1vNRFSd(this.vo5p9AUA.inflate(o27dfwyf.HicDZW.mr_cast_header_item, viewGroup, false));
            }
            if (i10 == 3) {
                return new W7Cnq5(this.vo5p9AUA.inflate(o27dfwyf.HicDZW.mr_cast_route_item, viewGroup, false));
            }
            if (i10 != 4) {
                return null;
            }
            return new RFQ3AA8(this.vo5p9AUA.inflate(o27dfwyf.HicDZW.mr_cast_group_item, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
        public void onViewRecycled(RecyclerView.GMtmhHQ gMtmhHQ) {
            super.onViewRecycled(gMtmhHQ);
            GU39Hcg.this.ytgMq.values().remove(gMtmhHQ);
        }

        public XbU7b q1ORKN(int i10) {
            return i10 == 0 ? this.vskcqLTQ : (XbU7b) this.njNibPNp.get(i10 - 1);
        }

        public Drawable qLLw0g(androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
            Uri uriZPJpxWz = hicDZW.zPJpxWz();
            if (uriZPJpxWz != null) {
                try {
                    Drawable drawableCreateFromStream = Drawable.createFromStream(GU39Hcg.this.dNE3s.getContentResolver().openInputStream(uriZPJpxWz), null);
                    if (drawableCreateFromStream != null) {
                        return drawableCreateFromStream;
                    }
                } catch (IOException unused) {
                    uriZPJpxWz.toString();
                }
            }
            return zPJpxWz(hicDZW);
        }

        public void rJCQt16() {
            GU39Hcg.this.pz7TsV.clear();
            GU39Hcg gU39Hcg = GU39Hcg.this;
            gU39Hcg.pz7TsV.addAll(androidx.mediarouter.app.XbU7b.dUI84(gU39Hcg.fdmP9GD, gU39Hcg.dUI84()));
            notifyDataSetChanged();
        }

        public void rjljd6i(View view, int i10) {
            MY3jR mY3jR = new MY3jR(i10, view.getLayoutParams().height, view);
            mY3jR.setAnimationListener(new AAnYcst());
            mY3jR.setDuration(this.pz7TsV);
            mY3jR.setInterpolator(this.dNE3s);
            view.startAnimation(mY3jR);
        }

        public boolean uTIfLNK0() {
            return GU39Hcg.this.zYD7SXW6.q1ORKN().size() > 1;
        }

        /* JADX INFO: renamed from: androidx.mediarouter.app.GU39Hcg$GU39Hcg$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Animation.AnimationListener {
            public AAnYcst() {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                GU39Hcg gU39Hcg = GU39Hcg.this;
                gU39Hcg.nhkrxQ = false;
                gU39Hcg.oyaOvpOs();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                GU39Hcg.this.nhkrxQ = true;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }
        }
    }
}
