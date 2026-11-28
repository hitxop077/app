package p764z7;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import hw7y7j.LNd998w;
import java.security.MessageDigest;
import pswdyn.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class MY3jR extends N1vNRFSd {
    public RenderScript aXYSYCVY;

    public MY3jR(Context context) {
        this.aXYSYCVY = RenderScript.create(context);
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        messageDigest.update("blur transformation".getBytes());
    }

    @Override // pswdyn.N1vNRFSd
    public Bitmap eLbhX59K(LNd998w lNd998w, Bitmap bitmap, int i10, int i11) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.aXYSYCVY, bitmapCopy, Allocation.MipmapControl.MIPMAP_FULL, 128);
        Allocation allocationCreateTyped = Allocation.createTyped(this.aXYSYCVY, allocationCreateFromBitmap.getType());
        RenderScript renderScript = this.aXYSYCVY;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(10.0f);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(bitmapCopy);
        return bitmapCopy;
    }
}
