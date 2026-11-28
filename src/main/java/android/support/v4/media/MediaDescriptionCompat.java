package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new MY3jR();
    public MediaDescription dNE3s;
    public final Uri fdmP9GD;
    public final CharSequence gmzPK;
    public final String njNibPNp;
    public final Uri pz7TsV;
    public final CharSequence vo5p9AUA;
    public final Bundle vskcqLTQ;
    public final Bitmap xINpNt2d;
    public final CharSequence zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static MediaDescription.Builder aXYSYCVY() {
            return new MediaDescription.Builder();
        }

        public static String dUI84(MediaDescription mediaDescription) {
            return mediaDescription.getMediaId();
        }

        public static CharSequence eLbhX59K(MediaDescription mediaDescription) {
            return mediaDescription.getDescription();
        }

        public static MediaDescription eszJ2B0a(MediaDescription.Builder builder) {
            return builder.build();
        }

        public static Bitmap ivfTYNl(MediaDescription mediaDescription) {
            return mediaDescription.getIconBitmap();
        }

        public static void mTWLV(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setTitle(charSequence);
        }

        public static CharSequence oZ7qYn(MediaDescription mediaDescription) {
            return mediaDescription.getSubtitle();
        }

        public static Uri osx7Pl0E(MediaDescription mediaDescription) {
            return mediaDescription.getIconUri();
        }

        public static void q1ORKN(MediaDescription.Builder builder, Bitmap bitmap) {
            builder.setIconBitmap(bitmap);
        }

        public static void qLLw0g(MediaDescription.Builder builder, Bundle bundle) {
            builder.setExtras(bundle);
        }

        public static CharSequence rjljd6i(MediaDescription mediaDescription) {
            return mediaDescription.getTitle();
        }

        public static void uTIfLNK0(MediaDescription.Builder builder, Uri uri) {
            builder.setIconUri(uri);
        }

        public static void uYRSwDm(MediaDescription.Builder builder, String str) {
            builder.setMediaId(str);
        }

        public static void yxejkub(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setSubtitle(charSequence);
        }

        public static Bundle zDWsfFRp(MediaDescription mediaDescription) {
            return mediaDescription.getExtras();
        }

        public static void zPJpxWz(MediaDescription.Builder builder, CharSequence charSequence) {
            builder.setDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public CharSequence aXYSYCVY;
        public Bundle dUI84;
        public CharSequence eLbhX59K;
        public String eszJ2B0a;
        public Bitmap ivfTYNl;
        public Uri oZ7qYn;
        public Uri osx7Pl0E;
        public CharSequence zDWsfFRp;

        public LNd998w aXYSYCVY(CharSequence charSequence) {
            this.zDWsfFRp = charSequence;
            return this;
        }

        public LNd998w dUI84(Uri uri) {
            this.oZ7qYn = uri;
            return this;
        }

        public LNd998w eLbhX59K(Bundle bundle) {
            this.dUI84 = bundle;
            return this;
        }

        public MediaDescriptionCompat eszJ2B0a() {
            return new MediaDescriptionCompat(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn);
        }

        public LNd998w ivfTYNl(Uri uri) {
            this.osx7Pl0E = uri;
            return this;
        }

        public LNd998w oZ7qYn(CharSequence charSequence) {
            this.eLbhX59K = charSequence;
            return this;
        }

        public LNd998w osx7Pl0E(String str) {
            this.eszJ2B0a = str;
            return this;
        }

        public LNd998w rjljd6i(CharSequence charSequence) {
            this.aXYSYCVY = charSequence;
            return this;
        }

        public LNd998w zDWsfFRp(Bitmap bitmap) {
            this.ivfTYNl = bitmap;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.eszJ2B0a(MediaDescription.CREATOR.createFromParcel(parcel));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static void aXYSYCVY(MediaDescription.Builder builder, Uri uri) {
            builder.setMediaUri(uri);
        }

        public static Uri eszJ2B0a(MediaDescription mediaDescription) {
            return mediaDescription.getMediaUri();
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.njNibPNp = str;
        this.vo5p9AUA = charSequence;
        this.gmzPK = charSequence2;
        this.zYD7SXW6 = charSequence3;
        this.xINpNt2d = bitmap;
        this.fdmP9GD = uri;
        this.vskcqLTQ = bundle;
        this.pz7TsV = uri2;
    }

    public static MediaDescriptionCompat eszJ2B0a(Object obj) {
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        LNd998w lNd998w = new LNd998w();
        MediaDescription mediaDescription = (MediaDescription) obj;
        lNd998w.osx7Pl0E(AAnYcst.dUI84(mediaDescription));
        lNd998w.rjljd6i(AAnYcst.rjljd6i(mediaDescription));
        lNd998w.oZ7qYn(AAnYcst.oZ7qYn(mediaDescription));
        lNd998w.aXYSYCVY(AAnYcst.eLbhX59K(mediaDescription));
        lNd998w.zDWsfFRp(AAnYcst.ivfTYNl(mediaDescription));
        lNd998w.ivfTYNl(AAnYcst.osx7Pl0E(mediaDescription));
        Bundle bundleZDWsfFRp = AAnYcst.zDWsfFRp(mediaDescription);
        if (bundleZDWsfFRp != null) {
            bundleZDWsfFRp = MediaSessionCompat.eLbhX59K(bundleZDWsfFRp);
        }
        Uri uri = bundleZDWsfFRp != null ? (Uri) bundleZDWsfFRp.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri == null) {
            bundle = bundleZDWsfFRp;
        } else if (!bundleZDWsfFRp.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleZDWsfFRp.size() != 2) {
            bundleZDWsfFRp.remove("android.support.v4.media.description.MEDIA_URI");
            bundleZDWsfFRp.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = bundleZDWsfFRp;
        }
        lNd998w.eLbhX59K(bundle);
        if (uri != null) {
            lNd998w.dUI84(uri);
        } else {
            lNd998w.dUI84(RFQ3AA8.eszJ2B0a(mediaDescription));
        }
        MediaDescriptionCompat mediaDescriptionCompatEszJ2B0a = lNd998w.eszJ2B0a();
        mediaDescriptionCompatEszJ2B0a.dNE3s = mediaDescription;
        return mediaDescriptionCompatEszJ2B0a;
    }

    public Bitmap aXYSYCVY() {
        return this.xINpNt2d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Uri eLbhX59K() {
        return this.fdmP9GD;
    }

    public CharSequence ivfTYNl() {
        return this.gmzPK;
    }

    public CharSequence osx7Pl0E() {
        return this.vo5p9AUA;
    }

    public String toString() {
        return ((Object) this.vo5p9AUA) + ", " + ((Object) this.gmzPK) + ", " + ((Object) this.zYD7SXW6);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ((MediaDescription) zDWsfFRp()).writeToParcel(parcel, i10);
    }

    public Object zDWsfFRp() {
        MediaDescription mediaDescription = this.dNE3s;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builderAXYSYCVY = AAnYcst.aXYSYCVY();
        AAnYcst.uYRSwDm(builderAXYSYCVY, this.njNibPNp);
        AAnYcst.mTWLV(builderAXYSYCVY, this.vo5p9AUA);
        AAnYcst.yxejkub(builderAXYSYCVY, this.gmzPK);
        AAnYcst.zPJpxWz(builderAXYSYCVY, this.zYD7SXW6);
        AAnYcst.q1ORKN(builderAXYSYCVY, this.xINpNt2d);
        AAnYcst.uTIfLNK0(builderAXYSYCVY, this.fdmP9GD);
        AAnYcst.qLLw0g(builderAXYSYCVY, this.vskcqLTQ);
        RFQ3AA8.aXYSYCVY(builderAXYSYCVY, this.pz7TsV);
        MediaDescription mediaDescriptionEszJ2B0a = AAnYcst.eszJ2B0a(builderAXYSYCVY);
        this.dNE3s = mediaDescriptionEszJ2B0a;
        return mediaDescriptionEszJ2B0a;
    }
}
