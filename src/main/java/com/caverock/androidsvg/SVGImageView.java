package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.Objects;
import sa7qfgf.GU39Hcg;
import sa7qfgf.Lx1jI;
import sa7qfgf.W7Cnq5;
import sa7qfgf.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SVGImageView extends ImageView {
    public static Method gmzPK;
    public GU39Hcg njNibPNp;
    public W7Cnq5 vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AsyncTask {
        public int aXYSYCVY;
        public Context eszJ2B0a;

        public AAnYcst(Context context, int i10) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = i10;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(GU39Hcg gU39Hcg) {
            SVGImageView.this.njNibPNp = gU39Hcg;
            SVGImageView.this.eLbhX59K();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public GU39Hcg doInBackground(Integer... numArr) {
            try {
                return GU39Hcg.uTIfLNK0(this.eszJ2B0a, this.aXYSYCVY);
            } catch (Lx1jI e10) {
                String.format("Error loading resource 0x%x: %s", Integer.valueOf(this.aXYSYCVY), e10.getMessage());
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AsyncTask {
        public RFQ3AA8() {
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(GU39Hcg gU39Hcg) {
            SVGImageView.this.njNibPNp = gU39Hcg;
            SVGImageView.this.eLbhX59K();
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public GU39Hcg doInBackground(InputStream... inputStreamArr) {
            try {
                return GU39Hcg.q1ORKN(inputStreamArr[0]);
            } catch (Lx1jI e10) {
                e10.getMessage();
                try {
                    return null;
                } catch (IOException unused) {
                    return null;
                }
            } finally {
                try {
                    inputStreamArr[0].close();
                } catch (IOException unused2) {
                }
            }
        }
    }

    static {
        try {
            gmzPK = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
    }

    public SVGImageView(Context context) {
        super(context);
        this.njNibPNp = null;
        this.vo5p9AUA = new W7Cnq5();
    }

    private void setFromString(String str) {
        try {
            this.njNibPNp = GU39Hcg.yxejkub(str);
            eLbhX59K();
        } catch (Lx1jI unused) {
        }
    }

    public final void dUI84() {
        if (gmzPK == null) {
            return;
        }
        try {
            gmzPK.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(new View(getContext()))), null);
        } catch (Exception unused) {
        }
    }

    public final void eLbhX59K() {
        GU39Hcg gU39Hcg = this.njNibPNp;
        if (gU39Hcg == null) {
            return;
        }
        Picture pictureOyaOvpOs = gU39Hcg.oyaOvpOs(this.vo5p9AUA);
        dUI84();
        setImageDrawable(new PictureDrawable(pictureOyaOvpOs));
    }

    public final boolean ivfTYNl(String str) {
        try {
            new RFQ3AA8().execute(getContext().getAssets().open(str));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public final boolean osx7Pl0E(Uri uri) {
        try {
            new RFQ3AA8().execute(getContext().getContentResolver().openInputStream(uri));
            return true;
        } catch (FileNotFoundException unused) {
            return false;
        }
    }

    public void setCSS(String str) {
        this.vo5p9AUA.eszJ2B0a(str);
        eLbhX59K();
    }

    public void setImageAsset(String str) {
        ivfTYNl(str);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        new AAnYcst(getContext(), i10).execute(new Integer[0]);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (osx7Pl0E(uri)) {
            return;
        }
        Objects.toString(uri);
    }

    public void setSVG(GU39Hcg gU39Hcg) {
        if (gU39Hcg == null) {
            throw new IllegalArgumentException("Null value passed to setSVG()");
        }
        this.njNibPNp = gU39Hcg;
        eLbhX59K();
    }

    public final void zDWsfFRp(AttributeSet attributeSet, int i10) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, XbU7b.SVGImageView, i10, 0);
        try {
            String string = typedArrayObtainStyledAttributes.getString(XbU7b.SVGImageView_css);
            if (string != null) {
                this.vo5p9AUA.eszJ2B0a(string);
            }
            int i11 = XbU7b.SVGImageView_svg;
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i11, -1);
            if (resourceId != -1) {
                setImageResource(resourceId);
                return;
            }
            String string2 = typedArrayObtainStyledAttributes.getString(i11);
            if (string2 != null) {
                if (osx7Pl0E(Uri.parse(string2))) {
                    return;
                }
                if (ivfTYNl(string2)) {
                } else {
                    setFromString(string2);
                }
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public SVGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.njNibPNp = null;
        this.vo5p9AUA = new W7Cnq5();
        zDWsfFRp(attributeSet, 0);
    }

    public void setSVG(GU39Hcg gU39Hcg, String str) {
        if (gU39Hcg != null) {
            this.njNibPNp = gU39Hcg;
            this.vo5p9AUA.eszJ2B0a(str);
            eLbhX59K();
            return;
        }
        throw new IllegalArgumentException("Null value passed to setSVG()");
    }

    public SVGImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = null;
        this.vo5p9AUA = new W7Cnq5();
        zDWsfFRp(attributeSet, i10);
    }
}
