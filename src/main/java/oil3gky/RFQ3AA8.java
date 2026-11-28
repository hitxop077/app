package oil3gky;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.GU39Hcg;
import com.bumptech.glide.load.data.W7Cnq5;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RFQ3AA8 implements com.bumptech.glide.load.data.LNd998w {
    public InputStream gmzPK;
    public final Uri njNibPNp;
    public final N1vNRFSd vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements LNd998w {
        public static final String[] aXYSYCVY = {"_data"};
        public final ContentResolver eszJ2B0a;

        public AAnYcst(ContentResolver contentResolver) {
            this.eszJ2B0a = contentResolver;
        }

        @Override // oil3gky.LNd998w
        public Cursor eszJ2B0a(Uri uri) {
            return this.eszJ2B0a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, aXYSYCVY, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements LNd998w {
        public static final String[] aXYSYCVY = {"_data"};
        public final ContentResolver eszJ2B0a;

        public MY3jR(ContentResolver contentResolver) {
            this.eszJ2B0a = contentResolver;
        }

        @Override // oil3gky.LNd998w
        public Cursor eszJ2B0a(Uri uri) {
            return this.eszJ2B0a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, aXYSYCVY, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public RFQ3AA8(Uri uri, N1vNRFSd n1vNRFSd) {
        this.njNibPNp = uri;
        this.vo5p9AUA = n1vNRFSd;
    }

    public static RFQ3AA8 ivfTYNl(Context context, Uri uri) {
        return zDWsfFRp(context, uri, new MY3jR(context.getContentResolver()));
    }

    public static RFQ3AA8 osx7Pl0E(Context context, Uri uri) {
        return zDWsfFRp(context, uri, new AAnYcst(context.getContentResolver()));
    }

    public static RFQ3AA8 zDWsfFRp(Context context, Uri uri, LNd998w lNd998w) {
        return new RFQ3AA8(uri, new N1vNRFSd(com.bumptech.glide.RFQ3AA8.eLbhX59K(context).zPJpxWz().dUI84(), lNd998w, com.bumptech.glide.RFQ3AA8.eLbhX59K(context).ivfTYNl(), context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public wtq3v5k.MY3jR aXYSYCVY() {
        return wtq3v5k.MY3jR.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cleanup() {
        InputStream inputStream = this.gmzPK;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public final InputStream dUI84() throws Throwable {
        InputStream inputStreamZDWsfFRp = this.vo5p9AUA.zDWsfFRp(this.njNibPNp);
        int iEszJ2B0a = inputStreamZDWsfFRp != null ? this.vo5p9AUA.eszJ2B0a(this.njNibPNp) : -1;
        return iEszJ2B0a != -1 ? new W7Cnq5(inputStreamZDWsfFRp, iEszJ2B0a) : inputStreamZDWsfFRp;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void eLbhX59K(GU39Hcg gU39Hcg, com.bumptech.glide.load.data.LNd998w.MY3jR mY3jR) throws Throwable {
        try {
            InputStream inputStreamDUI84 = dUI84();
            this.gmzPK = inputStreamDUI84;
            mY3jR.zDWsfFRp(inputStreamDUI84);
        } catch (FileNotFoundException e10) {
            Log.isLoggable("MediaStoreThumbFetcher", 3);
            mY3jR.ivfTYNl(e10);
        }
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public Class eszJ2B0a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.LNd998w
    public void cancel() {
    }
}
