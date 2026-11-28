package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public static final String[] fdmP9GD;
    public static final String[] vskcqLTQ;
    public static final String[] xINpNt2d;
    public static final androidx.collection.MY3jR zYD7SXW6;
    public MediaDescriptionCompat gmzPK;
    public final Bundle njNibPNp;
    public MediaMetadata vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat[] newArray(int i10) {
            return new MediaMetadataCompat[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }
    }

    static {
        androidx.collection.MY3jR mY3jR = new androidx.collection.MY3jR();
        zYD7SXW6 = mY3jR;
        mY3jR.put("android.media.metadata.TITLE", 1);
        mY3jR.put("android.media.metadata.ARTIST", 1);
        mY3jR.put("android.media.metadata.DURATION", 0);
        mY3jR.put("android.media.metadata.ALBUM", 1);
        mY3jR.put("android.media.metadata.AUTHOR", 1);
        mY3jR.put("android.media.metadata.WRITER", 1);
        mY3jR.put("android.media.metadata.COMPOSER", 1);
        mY3jR.put("android.media.metadata.COMPILATION", 1);
        mY3jR.put("android.media.metadata.DATE", 1);
        mY3jR.put("android.media.metadata.YEAR", 0);
        mY3jR.put("android.media.metadata.GENRE", 1);
        mY3jR.put("android.media.metadata.TRACK_NUMBER", 0);
        mY3jR.put("android.media.metadata.NUM_TRACKS", 0);
        mY3jR.put("android.media.metadata.DISC_NUMBER", 0);
        mY3jR.put("android.media.metadata.ALBUM_ARTIST", 1);
        mY3jR.put("android.media.metadata.ART", 2);
        mY3jR.put("android.media.metadata.ART_URI", 1);
        mY3jR.put("android.media.metadata.ALBUM_ART", 2);
        mY3jR.put("android.media.metadata.ALBUM_ART_URI", 1);
        mY3jR.put("android.media.metadata.USER_RATING", 3);
        mY3jR.put("android.media.metadata.RATING", 3);
        mY3jR.put("android.media.metadata.DISPLAY_TITLE", 1);
        mY3jR.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        mY3jR.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        mY3jR.put("android.media.metadata.DISPLAY_ICON", 2);
        mY3jR.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        mY3jR.put("android.media.metadata.MEDIA_ID", 1);
        mY3jR.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        mY3jR.put("android.media.metadata.MEDIA_URI", 1);
        mY3jR.put("android.media.metadata.ADVERTISEMENT", 0);
        mY3jR.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        xINpNt2d = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        fdmP9GD = new String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        vskcqLTQ = new String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new MY3jR();
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.njNibPNp = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    public static MediaMetadataCompat eszJ2B0a(Object obj) {
        if (obj == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        mediaMetadata.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel = CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        mediaMetadataCompatCreateFromParcel.vo5p9AUA = mediaMetadata;
        return mediaMetadataCompatCreateFromParcel;
    }

    public Bitmap aXYSYCVY(String str) {
        try {
            return (Bitmap) this.njNibPNp.getParcelable(str);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String ivfTYNl(String str) {
        CharSequence charSequence = this.njNibPNp.getCharSequence(str);
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public CharSequence osx7Pl0E(String str) {
        return this.njNibPNp.getCharSequence(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeBundle(this.njNibPNp);
    }

    public long zDWsfFRp(String str) {
        return this.njNibPNp.getLong(str, 0L);
    }

    public MediaDescriptionCompat eLbhX59K() {
        Bitmap bitmapAXYSYCVY;
        Uri uri;
        MediaDescriptionCompat mediaDescriptionCompat = this.gmzPK;
        if (mediaDescriptionCompat != null) {
            return mediaDescriptionCompat;
        }
        String strIvfTYNl = ivfTYNl("android.media.metadata.MEDIA_ID");
        CharSequence[] charSequenceArr = new CharSequence[3];
        CharSequence charSequenceOsx7Pl0E = osx7Pl0E("android.media.metadata.DISPLAY_TITLE");
        if (TextUtils.isEmpty(charSequenceOsx7Pl0E)) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < 3) {
                String[] strArr = xINpNt2d;
                if (i11 >= strArr.length) {
                    break;
                }
                int i12 = i11 + 1;
                CharSequence charSequenceOsx7Pl0E2 = osx7Pl0E(strArr[i11]);
                if (!TextUtils.isEmpty(charSequenceOsx7Pl0E2)) {
                    charSequenceArr[i10] = charSequenceOsx7Pl0E2;
                    i10++;
                }
                i11 = i12;
            }
        } else {
            charSequenceArr[0] = charSequenceOsx7Pl0E;
            charSequenceArr[1] = osx7Pl0E("android.media.metadata.DISPLAY_SUBTITLE");
            charSequenceArr[2] = osx7Pl0E(unxpZGuGQEiNMG.UCmKspvjqb);
        }
        int i13 = 0;
        while (true) {
            String[] strArr2 = fdmP9GD;
            if (i13 >= strArr2.length) {
                bitmapAXYSYCVY = null;
                break;
            }
            bitmapAXYSYCVY = aXYSYCVY(strArr2[i13]);
            if (bitmapAXYSYCVY != null) {
                break;
            }
            i13++;
        }
        int i14 = 0;
        while (true) {
            String[] strArr3 = vskcqLTQ;
            if (i14 >= strArr3.length) {
                uri = null;
                break;
            }
            String strIvfTYNl2 = ivfTYNl(strArr3[i14]);
            if (!TextUtils.isEmpty(strIvfTYNl2)) {
                uri = Uri.parse(strIvfTYNl2);
                break;
            }
            i14++;
        }
        String strIvfTYNl3 = ivfTYNl("android.media.metadata.MEDIA_URI");
        Uri uri2 = TextUtils.isEmpty(strIvfTYNl3) ? null : Uri.parse(strIvfTYNl3);
        MediaDescriptionCompat.LNd998w lNd998w = new MediaDescriptionCompat.LNd998w();
        lNd998w.osx7Pl0E(strIvfTYNl);
        lNd998w.rjljd6i(charSequenceArr[0]);
        lNd998w.oZ7qYn(charSequenceArr[1]);
        lNd998w.aXYSYCVY(charSequenceArr[2]);
        lNd998w.zDWsfFRp(bitmapAXYSYCVY);
        lNd998w.ivfTYNl(uri);
        lNd998w.dUI84(uri2);
        Bundle bundle = new Bundle();
        if (this.njNibPNp.containsKey("android.media.metadata.BT_FOLDER_TYPE")) {
            bundle.putLong("android.media.extra.BT_FOLDER_TYPE", zDWsfFRp("android.media.metadata.BT_FOLDER_TYPE"));
        }
        if (this.njNibPNp.containsKey("android.media.metadata.DOWNLOAD_STATUS")) {
            bundle.putLong("android.media.extra.DOWNLOAD_STATUS", zDWsfFRp("android.media.metadata.DOWNLOAD_STATUS"));
        }
        if (!bundle.isEmpty()) {
            lNd998w.eLbhX59K(bundle);
        }
        MediaDescriptionCompat mediaDescriptionCompatEszJ2B0a = lNd998w.eszJ2B0a();
        this.gmzPK = mediaDescriptionCompatEszJ2B0a;
        return mediaDescriptionCompatEszJ2B0a;
    }
}
