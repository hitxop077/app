package com.bumptech.glide.integration.webp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.JQAVH;
import com.bumptech.glide.integration.webp.decoder.WebpDrawableEncoder;
import ffhdx.Lx1jI;
import ffhdx.N1vNRFSd;
import ffhdx.W7Cnq5;
import ffhdx.XbU7b;
import hw7y7j.LNd998w;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class WebpGlideModule implements x74g5hxs.AAnYcst {
    @Override // x74g5hxs.AAnYcst
    public void aXYSYCVY(Context context, com.bumptech.glide.RFQ3AA8 rfq3aa8, JQAVH jqavh) {
        Resources resources = context.getResources();
        LNd998w lNd998wOsx7Pl0E = rfq3aa8.osx7Pl0E();
        hw7y7j.AAnYcst aAnYcstIvfTYNl = rfq3aa8.ivfTYNl();
        ffhdx.JQAVH jqavh2 = new ffhdx.JQAVH(jqavh.dUI84(), resources.getDisplayMetrics(), lNd998wOsx7Pl0E, aAnYcstIvfTYNl);
        ffhdx.MY3jR mY3jR = new ffhdx.MY3jR(aAnYcstIvfTYNl, lNd998wOsx7Pl0E);
        ffhdx.RFQ3AA8 rfq3aa9 = new ffhdx.RFQ3AA8(jqavh2);
        XbU7b xbU7b = new XbU7b(jqavh2, aAnYcstIvfTYNl);
        ffhdx.LNd998w lNd998w = new ffhdx.LNd998w(context, aAnYcstIvfTYNl, lNd998wOsx7Pl0E);
        jqavh.rJCQt16("Bitmap", ByteBuffer.class, Bitmap.class, rfq3aa9).rJCQt16("Bitmap", InputStream.class, Bitmap.class, xbU7b).rJCQt16("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new pswdyn.MY3jR(resources, rfq3aa9)).rJCQt16("BitmapDrawable", InputStream.class, BitmapDrawable.class, new pswdyn.MY3jR(resources, xbU7b)).rJCQt16("Bitmap", ByteBuffer.class, Bitmap.class, new ffhdx.AAnYcst(mY3jR)).rJCQt16("Bitmap", InputStream.class, Bitmap.class, new N1vNRFSd(mY3jR)).yxejkub(ByteBuffer.class, Lx1jI.class, lNd998w).yxejkub(InputStream.class, Lx1jI.class, new W7Cnq5(lNd998w, aAnYcstIvfTYNl)).mTWLV(Lx1jI.class, new WebpDrawableEncoder());
    }

    @Override // x74g5hxs.AAnYcst
    public void eszJ2B0a(Context context, com.bumptech.glide.LNd998w lNd998w) {
    }
}
