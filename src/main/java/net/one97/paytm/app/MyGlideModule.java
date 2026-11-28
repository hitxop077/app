package net.one97.paytm.app;

import android.content.Context;
import com.paytm.utility.imagelib.urlloader.PaytmImageUrlLoaderFactory;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class MyGlideModule extends x74g5hxs.MY3jR {
    @Override // x74g5hxs.MY3jR
    public boolean aXYSYCVY() {
        return false;
    }

    public final void eLbhX59K(com.bumptech.glide.LNd998w lNd998w) {
        try {
            int iAXYSYCVY = NUIvmoc.aXYSYCVY();
            if (NUIvmoc.zDWsfFRp(iAXYSYCVY)) {
                lNd998w.aXYSYCVY(i050z.MY3jR.zPJpxWz(iAXYSYCVY, "disk-cache", i050z.MY3jR.N1vNRFSd.zDWsfFRp));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // x74g5hxs.MY3jR
    public void eszJ2B0a(Context context, com.bumptech.glide.LNd998w lNd998w) {
        super.eszJ2B0a(context, lNd998w);
        eLbhX59K(lNd998w);
    }

    @Override // x74g5hxs.RFQ3AA8
    public void registerComponents(Context context, com.bumptech.glide.RFQ3AA8 rfq3aa8, com.bumptech.glide.JQAVH jqavh) {
        super.registerComponents(context, rfq3aa8, jqavh);
        jqavh.eszJ2B0a(p706x7.AAnYcst.class, InputStream.class, new PaytmImageUrlLoaderFactory());
    }
}
