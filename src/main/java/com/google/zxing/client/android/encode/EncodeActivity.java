package com.google.zxing.client.android.encode;

import S0.AXWzg4r;
import S0.HicDZW;
import S0.O5Z56VT6;
import S0.XR9Xco;
import X0.N1vNRFSd;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.Display;
import android.view.Menu;
import android.view.MenuItem;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.zxing.JmXmcSi;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.regex.Pattern;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EncodeActivity extends Activity {
    public static final Pattern vo5p9AUA = Pattern.compile("[^A-Za-z0-9]");
    public N1vNRFSd njNibPNp;

    public static CharSequence eszJ2B0a(CharSequence charSequence) {
        String strReplaceAll = vo5p9AUA.matcher(charSequence).replaceAll("_");
        return strReplaceAll.length() > 24 ? strReplaceAll.substring(0, 24) : strReplaceAll;
    }

    public final void aXYSYCVY() throws Throwable {
        String strRjljd6i;
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd == null || (strRjljd6i = n1vNRFSd.rjljd6i()) == null) {
            return;
        }
        try {
            Bitmap bitmapEszJ2B0a = n1vNRFSd.eszJ2B0a();
            if (bitmapEszJ2B0a == null) {
                return;
            }
            File file = new File(new File(Environment.getExternalStorageDirectory(), "BarcodeScanner"), "Barcodes");
            if (!file.exists() && !file.mkdirs()) {
                file.toString();
                eLbhX59K(XR9Xco.msg_unmount_usb);
                return;
            }
            File file2 = new File(file, ((Object) eszJ2B0a(strRjljd6i)) + ".png");
            if (!file2.delete()) {
                file2.toString();
            }
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                    try {
                        bitmapEszJ2B0a.compress(Bitmap.CompressFormat.PNG, 0, fileOutputStream2);
                        try {
                            fileOutputStream2.close();
                        } catch (IOException unused) {
                        }
                        Intent intent = new Intent("android.intent.action.SEND", Uri.parse(SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT));
                        intent.putExtra("android.intent.extra.SUBJECT", getString(XR9Xco.app_name) + " - " + n1vNRFSd.qLLw0g());
                        intent.putExtra("android.intent.extra.TEXT", strRjljd6i);
                        intent.putExtra("android.intent.extra.STREAM", Uri.parse("file://" + file2.getAbsolutePath()));
                        intent.setType("image/png");
                        intent.addFlags(524288);
                        startActivity(Intent.createChooser(intent, null));
                    } catch (FileNotFoundException e10) {
                        e = e10;
                        fileOutputStream = fileOutputStream2;
                        file2.toString();
                        e.toString();
                        eLbhX59K(XR9Xco.msg_unmount_usb);
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e11) {
                    e = e11;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (JmXmcSi unused4) {
        }
    }

    public final void eLbhX59K(int i10) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(i10);
        builder.setPositiveButton(XR9Xco.button_ok, new HicDZW(this));
        builder.setOnCancelListener(new HicDZW(this));
        builder.show();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String action = intent.getAction();
        if ("com.google.zxing.client.android.ENCODE".equals(action) || "android.intent.action.SEND".equals(action)) {
            setContentView(AXWzg4r.encode);
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(S0.JmXmcSi.encode, menu);
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        int i10 = (n1vNRFSd == null || !n1vNRFSd.uTIfLNK0()) ? XR9Xco.menu_encode_vcard : XR9Xco.menu_encode_mecard;
        MenuItem menuItemFindItem = menu.findItem(O5Z56VT6.menu_encode);
        menuItemFindItem.setTitle(i10);
        Intent intent = getIntent();
        if (intent != null) {
            menuItemFindItem.setVisible("CONTACT_TYPE".equals(intent.getStringExtra("ENCODE_TYPE")));
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) throws Throwable {
        Intent intent;
        int itemId = menuItem.getItemId();
        if (itemId == O5Z56VT6.menu_share) {
            aXYSYCVY();
            return true;
        }
        if (itemId != O5Z56VT6.menu_encode || (intent = getIntent()) == null) {
            return false;
        }
        intent.putExtra("USE_VCARD", !this.njNibPNp.uTIfLNK0());
        intent.addFlags(67108864);
        startActivity(intent);
        finish();
        return true;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i10 = point.x;
        int i11 = point.y;
        if (i10 >= i11) {
            i10 = i11;
        }
        int i12 = (i10 * 7) / 8;
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        try {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this, intent, i12, intent.getBooleanExtra("USE_VCARD", false));
            this.njNibPNp = n1vNRFSd;
            Bitmap bitmapEszJ2B0a = n1vNRFSd.eszJ2B0a();
            if (bitmapEszJ2B0a == null) {
                eLbhX59K(XR9Xco.msg_encode_contents_failed);
                this.njNibPNp = null;
                return;
            }
            ((ImageView) findViewById(O5Z56VT6.image_view)).setImageBitmap(bitmapEszJ2B0a);
            TextView textView = (TextView) findViewById(O5Z56VT6.contents_text_view);
            if (intent.getBooleanExtra("ENCODE_SHOW_CONTENTS", true)) {
                textView.setText(this.njNibPNp.zPJpxWz());
                setTitle(this.njNibPNp.qLLw0g());
            } else {
                textView.setText("");
                setTitle("");
            }
        } catch (JmXmcSi unused) {
            eLbhX59K(XR9Xco.msg_encode_contents_failed);
            this.njNibPNp = null;
        }
    }
}
