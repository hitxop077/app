package tawlm;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import dklu2j7.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends AsyncTask {
    public static final mo6arccs.AAnYcst eLbhX59K = new mo6arccs.AAnYcst("FetchBitmapTask");
    public final AAnYcst aXYSYCVY;
    public final HicDZW eszJ2B0a;

    public XbU7b(Context context, int i10, int i11, boolean z10, long j10, int i12, int i13, int i14, AAnYcst aAnYcst, byte[] bArr) {
        this.aXYSYCVY = aAnYcst;
        this.eszJ2B0a = RNKsLmd.aXYSYCVY(context.getApplicationContext(), this, new N1vNRFSd(this, null), i10, i11, false, 2097152L, 5, 333, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        Uri uri;
        HicDZW hicDZW;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length != 1 || (uri = uriArr[0]) == null || (hicDZW = this.eszJ2B0a) == null) {
            return null;
        }
        try {
            return hicDZW.rxiMtKDl(uri);
        } catch (RemoteException e10) {
            eLbhX59K.aXYSYCVY(e10, "Unable to call %s on %s.", "doFetch", HicDZW.class.getSimpleName());
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY(bitmap);
        }
    }
}
