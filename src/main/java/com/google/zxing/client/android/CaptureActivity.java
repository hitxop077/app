package com.google.zxing.client.android;

import S0.AXWzg4r;
import S0.H8UuVVi;
import S0.HicDZW;
import S0.LksRT6;
import S0.Lx1jI;
import S0.O5Z56VT6;
import S0.RFQ3AA8;
import S0.VVpVRy;
import S0.W7Cnq5;
import S0.XR9Xco;
import U0.N1vNRFSd;
import Y0.LNd998w;
import Z0.GU39Hcg;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.preference.PreferenceManager;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.zxing.Gyx10a;
import com.google.zxing.NUIvmoc;
import com.google.zxing.VI3TfJlk;
import java.io.IOException;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CaptureActivity extends Activity implements SurfaceHolder.Callback {
    public static final String[] aunfN = {"http://zxing.appspot.com/scan", "zxing://scan/"};
    public static final Collection lxTJQA = EnumSet.of(Gyx10a.ISSUE_NUMBER, Gyx10a.SUGGESTED_PRICE, Gyx10a.ERROR_CORRECTION_LEVEL, Gyx10a.POSSIBLE_COUNTRY);
    public String bBHqyf;
    public Collection cOkM2;
    public VVpVRy ca3iT;
    public VI3TfJlk dNE3s;
    public ImageView fdmP9GD;
    public VI3TfJlk gmzPK;
    public boolean gzG2nSGx = true;
    public boolean i2VlO;
    public S0.AAnYcst kEFka3;
    public LNd998w lw3QOa;
    public S0.MY3jR nhkrxQ;
    public N1vNRFSd njNibPNp;
    public View pz7TsV;
    public Lx1jI qLTwSRg;
    public Map sRtu3PUY;
    public RFQ3AA8 vo5p9AUA;
    public ImageView vskcqLTQ;
    public TextView xINpNt2d;
    public LksRT6 xnFvJEz;
    public String ytgMq;
    public ViewfinderView zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CaptureActivity.this.finish();
        }
    }

    public static void eLbhX59K(Canvas canvas, Paint paint, NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, float f10) {
        if (nUIvmoc == null || nUIvmoc2 == null) {
            return;
        }
        canvas.drawLine(f10 * nUIvmoc.eLbhX59K(), f10 * nUIvmoc.zDWsfFRp(), f10 * nUIvmoc2.eLbhX59K(), f10 * nUIvmoc2.zDWsfFRp(), paint);
    }

    public static boolean qLLw0g(String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : aunfN) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public final void aXYSYCVY() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(XR9Xco.app_name));
        builder.setMessage(getString(XR9Xco.msg_camera_framework_bug));
        builder.setPositiveButton(XR9Xco.button_ok, new HicDZW(this));
        builder.setOnCancelListener(new HicDZW(this));
        builder.show();
    }

    public Handler dUI84() {
        return this.vo5p9AUA;
    }

    public final void eszJ2B0a(Bitmap bitmap, VI3TfJlk vI3TfJlk) {
        RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
        if (rfq3aa8 == null) {
            this.gmzPK = vI3TfJlk;
            return;
        }
        if (vI3TfJlk != null) {
            this.gmzPK = vI3TfJlk;
        }
        VI3TfJlk vI3TfJlk2 = this.gmzPK;
        if (vI3TfJlk2 != null) {
            this.vo5p9AUA.sendMessage(Message.obtain(rfq3aa8, O5Z56VT6.decode_succeeded, vI3TfJlk2));
        }
        this.gmzPK = null;
    }

    public void ivfTYNl() {
        this.zYD7SXW6.aXYSYCVY();
    }

    public ViewfinderView oZ7qYn() {
        return this.zYD7SXW6;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        int intExtra;
        if (i11 == -1 && i10 == 47820 && (intExtra = intent.getIntExtra("ITEM_NUMBER", -1)) >= 0) {
            eszJ2B0a(null, this.lw3QOa.eLbhX59K(intExtra).aXYSYCVY());
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().addFlags(128);
        setContentView(AXWzg4r.capture);
        ImageView imageView = (ImageView) findViewById(O5Z56VT6.qr_header_close_menu);
        this.fdmP9GD = imageView;
        imageView.setOnClickListener(new MY3jR());
        ImageView imageView2 = (ImageView) findViewById(O5Z56VT6.qr_header_flash_icon);
        this.vskcqLTQ = imageView2;
        imageView2.setOnClickListener(new AAnYcst());
        this.i2VlO = false;
        this.qLTwSRg = new Lx1jI(this);
        this.kEFka3 = new S0.AAnYcst(this);
        this.nhkrxQ = new S0.MY3jR(this);
        PreferenceManager.setDefaultValues(this, H8UuVVi.preferences, false);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.qLTwSRg.oZ7qYn();
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 != 27 && i10 != 80) {
                if (i10 == 24) {
                    this.njNibPNp.uTIfLNK0(true);
                } else if (i10 == 25) {
                    this.njNibPNp.uTIfLNK0(false);
                    return true;
                }
            }
            return true;
        }
        VVpVRy vVpVRy = this.ca3iT;
        if (vVpVRy == VVpVRy.NATIVE_APP_INTENT) {
            setResult(0);
            finish();
            return true;
        }
        if ((vVpVRy == VVpVRy.NONE || vVpVRy == VVpVRy.ZXING_LINK) && this.dNE3s != null) {
            uTIfLNK0(0L);
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Activity
    public void onPause() {
        RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
        if (rfq3aa8 != null) {
            rfq3aa8.eszJ2B0a();
            this.vo5p9AUA = null;
        }
        this.qLTwSRg.osx7Pl0E();
        this.nhkrxQ.aXYSYCVY();
        this.kEFka3.close();
        this.njNibPNp.aXYSYCVY();
        if (!this.i2VlO) {
            ((SurfaceView) findViewById(O5Z56VT6.preview_view)).getHolder().removeCallback(this);
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() throws Throwable {
        int intExtra;
        super.onResume();
        LNd998w lNd998w = new LNd998w(this);
        this.lw3QOa = lNd998w;
        lNd998w.q1ORKN();
        this.njNibPNp = new N1vNRFSd(getApplication());
        ViewfinderView viewfinderView = (ViewfinderView) findViewById(O5Z56VT6.viewfinder_view);
        this.zYD7SXW6 = viewfinderView;
        viewfinderView.setCameraManager(this.njNibPNp);
        this.pz7TsV = findViewById(O5Z56VT6.result_view);
        this.xINpNt2d = (TextView) findViewById(O5Z56VT6.status_view);
        this.vo5p9AUA = null;
        this.dNE3s = null;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        boolean z10 = true;
        setRequestedOrientation(1);
        q1ORKN();
        this.kEFka3.dUI84();
        this.nhkrxQ.eszJ2B0a(this.njNibPNp);
        this.qLTwSRg.dUI84();
        Intent intent = getIntent();
        if (!defaultSharedPreferences.getBoolean("preferences_copy_to_clipboard", true) || (intent != null && !intent.getBooleanExtra("SAVE_HISTORY", true))) {
            z10 = false;
        }
        this.zigsCJW = z10;
        this.ca3iT = VVpVRy.NONE;
        this.bBHqyf = null;
        this.xnFvJEz = null;
        this.cOkM2 = null;
        this.ytgMq = null;
        if (intent != null) {
            String action = intent.getAction();
            String dataString = intent.getDataString();
            if ("com.google.zxing.client.android.SCAN".equals(action)) {
                this.ca3iT = VVpVRy.NATIVE_APP_INTENT;
                this.cOkM2 = S0.N1vNRFSd.eszJ2B0a(intent);
                this.sRtu3PUY = W7Cnq5.eszJ2B0a(intent);
                if (intent.hasExtra("SCAN_WIDTH") && intent.hasExtra("SCAN_HEIGHT")) {
                    int intExtra2 = intent.getIntExtra("SCAN_WIDTH", 0);
                    int intExtra3 = intent.getIntExtra("SCAN_HEIGHT", 0);
                    if (intExtra2 > 0 && intExtra3 > 0) {
                        this.njNibPNp.q1ORKN(intExtra2, intExtra3);
                    }
                }
                if (intent.hasExtra("SCAN_CAMERA_ID") && (intExtra = intent.getIntExtra("SCAN_CAMERA_ID", -1)) >= 0) {
                    this.njNibPNp.qLLw0g(intExtra);
                }
                String stringExtra = intent.getStringExtra("PROMPT_MESSAGE");
                if (stringExtra != null) {
                    this.xINpNt2d.setText(stringExtra);
                }
            } else if (dataString != null && dataString.contains("http://www.google") && dataString.contains("/m/products/scan")) {
                this.ca3iT = VVpVRy.PRODUCT_SEARCH_LINK;
                this.bBHqyf = dataString;
                this.cOkM2 = S0.N1vNRFSd.aXYSYCVY;
            } else if (qLLw0g(dataString)) {
                this.ca3iT = VVpVRy.ZXING_LINK;
                this.bBHqyf = dataString;
                Uri uri = Uri.parse(dataString);
                this.xnFvJEz = new LksRT6(uri);
                this.cOkM2 = S0.N1vNRFSd.aXYSYCVY(uri);
                this.sRtu3PUY = W7Cnq5.aXYSYCVY(uri);
            }
            this.ytgMq = intent.getStringExtra("CHARACTER_SET");
        }
        SurfaceHolder holder = ((SurfaceView) findViewById(O5Z56VT6.preview_view)).getHolder();
        if (this.i2VlO) {
            zPJpxWz(holder);
        } else {
            holder.addCallback(this);
        }
    }

    public N1vNRFSd osx7Pl0E() {
        return this.njNibPNp;
    }

    public final void q1ORKN() {
        this.pz7TsV.setVisibility(8);
        this.xINpNt2d.setBackgroundColor(0);
        this.xINpNt2d.setText(XR9Xco.msg_default_status);
        this.xINpNt2d.setVisibility(0);
        this.zYD7SXW6.setVisibility(0);
        this.dNE3s = null;
    }

    public void rjljd6i(VI3TfJlk vI3TfJlk, Bitmap bitmap, float f10) {
        this.qLTwSRg.ivfTYNl();
        this.dNE3s = vI3TfJlk;
        Z0.W7Cnq5 w7Cnq5EszJ2B0a = GU39Hcg.eszJ2B0a(this, vI3TfJlk);
        if (bitmap != null) {
            this.lw3QOa.eszJ2B0a(vI3TfJlk, w7Cnq5EszJ2B0a);
            this.kEFka3.ivfTYNl();
            zDWsfFRp(bitmap, f10, vI3TfJlk);
        }
        Intent intent = new Intent();
        intent.putExtra("qr_data", String.valueOf(vI3TfJlk));
        setResult(-1, intent);
        finish();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (this.i2VlO) {
            return;
        }
        this.i2VlO = true;
        zPJpxWz(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.i2VlO = false;
    }

    public void uTIfLNK0(long j10) {
        RFQ3AA8 rfq3aa8 = this.vo5p9AUA;
        if (rfq3aa8 != null) {
            rfq3aa8.sendEmptyMessageDelayed(O5Z56VT6.restart_preview, j10);
        }
        q1ORKN();
    }

    public final void zDWsfFRp(Bitmap bitmap, float f10, VI3TfJlk vI3TfJlk) {
        NUIvmoc[] nUIvmocArrIvfTYNl = vI3TfJlk.ivfTYNl();
        if (nUIvmocArrIvfTYNl == null || nUIvmocArrIvfTYNl.length <= 0) {
            return;
        }
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(S0.Gyx10a.result_points));
        if (nUIvmocArrIvfTYNl.length == 2) {
            paint.setStrokeWidth(4.0f);
            eLbhX59K(canvas, paint, nUIvmocArrIvfTYNl[0], nUIvmocArrIvfTYNl[1], f10);
            return;
        }
        if (nUIvmocArrIvfTYNl.length == 4 && (vI3TfJlk.aXYSYCVY() == com.google.zxing.MY3jR.UPC_A || vI3TfJlk.aXYSYCVY() == com.google.zxing.MY3jR.EAN_13)) {
            eLbhX59K(canvas, paint, nUIvmocArrIvfTYNl[0], nUIvmocArrIvfTYNl[1], f10);
            eLbhX59K(canvas, paint, nUIvmocArrIvfTYNl[2], nUIvmocArrIvfTYNl[3], f10);
            return;
        }
        paint.setStrokeWidth(10.0f);
        for (NUIvmoc nUIvmoc : nUIvmocArrIvfTYNl) {
            if (nUIvmoc != null) {
                canvas.drawPoint(nUIvmoc.eLbhX59K() * f10, nUIvmoc.zDWsfFRp() * f10, paint);
            }
        }
    }

    public final void zPJpxWz(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            throw new IllegalStateException("No SurfaceHolder provided");
        }
        if (this.njNibPNp.oZ7qYn()) {
            return;
        }
        try {
            this.njNibPNp.rjljd6i(surfaceHolder);
            if (this.vo5p9AUA == null) {
                try {
                    this.vo5p9AUA = new RFQ3AA8(this, this.cOkM2, this.sRtu3PUY, this.ytgMq, this.njNibPNp);
                } catch (IOException unused) {
                    aXYSYCVY();
                    return;
                } catch (RuntimeException unused2) {
                    aXYSYCVY();
                    return;
                }
            }
            eszJ2B0a(null, null);
        } catch (IOException unused3) {
        } catch (RuntimeException unused4) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements View.OnClickListener {
        public AAnYcst() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
    }
}
