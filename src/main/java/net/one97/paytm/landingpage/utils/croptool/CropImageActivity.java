package net.one97.paytm.landingpage.utils.croptool;

import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import com.paytm.utility.permission.JQAVH;
import com.paytm.utility.permission.VVpVRy;
import java.io.File;
import java.util.ArrayList;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CropImageActivity extends PaytmActivity implements CropImageView.HicDZW, CropImageView.N1vNRFSd, View.OnClickListener {
    public CropImageOptions gmzPK;
    public CropImageView njNibPNp;
    public Uri vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
            CropImage.q1ORKN(CropImageActivity.this);
        }
    }

    public void fdmP9GD() {
        setResult(0);
        finish();
    }

    public void gmzPK(int i10) {
        this.njNibPNp.yxejkub(i10);
    }

    @Override // net.one97.paytm.landingpage.utils.croptool.CropImageView.N1vNRFSd
    public void h50zL1N(CropImageView cropImageView, CropImageView.AAnYcst aAnYcst) {
        xINpNt2d(aAnYcst.dUI84(), aAnYcst.eLbhX59K(), aAnYcst.osx7Pl0E());
    }

    public final void i2VlO(Menu menu, int i10, int i11) {
        Drawable icon;
        MenuItem menuItemFindItem = menu.findItem(i10);
        if (menuItemFindItem == null || (icon = menuItemFindItem.getIcon()) == null) {
            return;
        }
        try {
            icon.mutate();
            icon.setColorFilter(i11, PorterDuff.Mode.SRC_ATOP);
            menuItemFindItem.setIcon(icon);
        } catch (Exception unused) {
        }
    }

    public Uri kbvYIwF() {
        String str;
        if (Environment.getExternalStorageState().equalsIgnoreCase("mounted")) {
            try {
                String string = getExternalFilesDir(null).toString();
                File file = new File(string);
                if (!file.exists() ? file.mkdirs() : true) {
                    if (this.gmzPK.pLwVUFgf) {
                        str = string + "/picture" + (System.currentTimeMillis() / 1000) + ".jpg";
                    } else {
                        str = string + "/picture.jpg";
                    }
                    return Uri.fromFile(new File(str));
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final boolean ldrPnFf5(Intent intent) {
        return intent != null && intent.getBooleanExtra("is_camera_needed", false);
    }

    public Intent nimiGA(Uri uri, Exception exc, int i10) {
        CropImage.ActivityResult activityResult = new CropImage.ActivityResult(this.njNibPNp.getImageUri(), uri, exc, this.njNibPNp.getCropPoints(), this.njNibPNp.getCropRect(), this.njNibPNp.getRotatedDegrees(), this.njNibPNp.getWholeImageRect(), i10);
        Intent intent = new Intent();
        intent.putExtras(getIntent());
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", activityResult);
        return intent;
    }

    public final boolean njNibPNp(Intent intent) {
        return intent != null && intent.getBooleanExtra("is_gallery_neeedd", false);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 200) {
            if (i11 == 0) {
                fdmP9GD();
            }
            if (i11 == -1) {
                Uri uriRjljd6i = CropImage.rjljd6i(this, intent);
                this.vo5p9AUA = uriRjljd6i;
                this.njNibPNp.setImageUriAsync(uriRjljd6i);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        fdmP9GD();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.cancelText) {
            fdmP9GD();
        } else if (id2 == R.id.chooseText) {
            z4RQA();
        } else if (id2 == R.id.rotateView) {
            gmzPK(-this.gmzPK.utI2b6);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.crop_image_activity_v2);
        this.njNibPNp = (CropImageView) findViewById(R.id.cropImageView);
        Bundle bundleExtra = getIntent().getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE");
        this.vo5p9AUA = (Uri) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_SOURCE");
        this.gmzPK = (CropImageOptions) bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
        if (bundle == null) {
            Uri uri = this.vo5p9AUA;
            if (uri != null && !uri.equals(Uri.EMPTY)) {
                this.njNibPNp.setImageUriAsync(this.vo5p9AUA);
            } else if (CropImage.qLLw0g(this)) {
                VVpVRy.rjljd6i(this, new String[]{"android.permission.CAMERA"}, VVpVRy.MY3jR.IMAGE, "app_permission", "crop image profile screen", "app_permissions", new MY3jR());
            } else {
                CropImage.uTIfLNK0(this, ldrPnFf5(getIntent()), njNibPNp(getIntent()));
            }
        }
        vo5p9AUA();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.crop_image_menu, menu);
        CropImageOptions cropImageOptions = this.gmzPK;
        if (!cropImageOptions.iKLSkMU1) {
            menu.removeItem(R.id.crop_image_menu_rotate_left);
            menu.removeItem(R.id.crop_image_menu_rotate_right);
        } else if (cropImageOptions.dUMDR3) {
            menu.findItem(R.id.crop_image_menu_rotate_left).setVisible(true);
        }
        if (!this.gmzPK.pl7gz) {
            menu.removeItem(R.id.crop_image_menu_flip);
        }
        if (this.gmzPK.rVVCuD != null) {
            menu.findItem(R.id.crop_image_menu_crop).setTitle(this.gmzPK.rVVCuD);
        }
        Drawable drawableOsx7Pl0E = null;
        try {
            int i10 = this.gmzPK.jG3Kcwxd;
            if (i10 != 0) {
                drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, i10);
                menu.findItem(R.id.crop_image_menu_crop).setIcon(drawableOsx7Pl0E);
            }
        } catch (Exception unused) {
        }
        int i11 = this.gmzPK.vzUOf;
        if (i11 != 0) {
            i2VlO(menu, R.id.crop_image_menu_rotate_left, i11);
            i2VlO(menu, R.id.crop_image_menu_rotate_right, this.gmzPK.vzUOf);
            i2VlO(menu, R.id.crop_image_menu_flip, this.gmzPK.vzUOf);
            if (drawableOsx7Pl0E != null) {
                i2VlO(menu, R.id.crop_image_menu_crop, this.gmzPK.vzUOf);
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.crop_image_menu_crop) {
            z4RQA();
            return true;
        }
        if (menuItem.getItemId() == R.id.crop_image_menu_rotate_left) {
            gmzPK(-this.gmzPK.utI2b6);
            return true;
        }
        if (menuItem.getItemId() == R.id.crop_image_menu_rotate_right) {
            gmzPK(this.gmzPK.utI2b6);
            return true;
        }
        if (menuItem.getItemId() == R.id.crop_image_menu_flip_horizontally) {
            this.njNibPNp.osx7Pl0E();
            return true;
        }
        if (menuItem.getItemId() == R.id.crop_image_menu_flip_vertically) {
            this.njNibPNp.dUI84();
            return true;
        }
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        fdmP9GD();
        return true;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.njNibPNp.setOnSetImageUriCompleteListener(this);
        this.njNibPNp.setOnCropImageCompleteListener(this);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.njNibPNp.setOnSetImageUriCompleteListener(null);
        this.njNibPNp.setOnCropImageCompleteListener(null);
    }

    public final void vo5p9AUA() {
        findViewById(R.id.cancelText).setOnClickListener(this);
        findViewById(R.id.chooseText).setOnClickListener(this);
        findViewById(R.id.rotateView).setOnClickListener(this);
    }

    public void xINpNt2d(Uri uri, Exception exc, int i10) {
        setResult(exc == null ? -1 : 204, nimiGA(uri, exc, i10));
        finish();
    }

    @Override // net.one97.paytm.landingpage.utils.croptool.CropImageView.HicDZW
    public void ygu2r(CropImageView cropImageView, Uri uri, Exception exc) {
        if (exc != null) {
            xINpNt2d(null, exc, 1);
            return;
        }
        Rect rect = this.gmzPK.kTQyJgB;
        if (rect != null) {
            this.njNibPNp.setCropRect(rect);
        }
        int i10 = this.gmzPK.qfNLGfG;
        if (i10 > -1) {
            this.njNibPNp.setRotatedDegrees(i10);
        }
    }

    public void z4RQA() {
        if (this.gmzPK.xDFeab8G) {
            xINpNt2d(null, null, 1);
            return;
        }
        Uri uriKbvYIwF = kbvYIwF();
        CropImageView cropImageView = this.njNibPNp;
        CropImageOptions cropImageOptions = this.gmzPK;
        cropImageView.mTWLV(uriKbvYIwF, cropImageOptions.rNBr2J6, cropImageOptions.gWHlGdCk, cropImageOptions.mmRtg, cropImageOptions.iAc5tE, cropImageOptions.jjhZYMmG);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
    }
}
