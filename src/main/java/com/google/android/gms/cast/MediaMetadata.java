package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.util.Iterator;
import java.util.List;
import p497q7.SFMiYa;
import pdtz1zs.AliKj1I;
import pdtz1zs.IMpOqqn;
import yp21t1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MediaMetadata extends AbstractSafeParcelable {
    public static final IMpOqqn fdmP9GD;
    public int gmzPK;
    public final List njNibPNp;
    public final Bundle vo5p9AUA;
    public final MY3jR zYD7SXW6 = new MY3jR();
    public static final String[] xINpNt2d = {"none", "String", "int", "double", "ISO-8601 date String", "Time in milliseconds as long"};
    public static final Parcelable.Creator<MediaMetadata> CREATOR = new AliKj1I();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR {
        public MY3jR() {
        }
    }

    public MediaMetadata(List list, Bundle bundle, int i10) {
        this.njNibPNp = list;
        this.vo5p9AUA = bundle;
        this.gmzPK = i10;
    }

    public static void aB0u11(String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("null and empty keys are not allowed");
        }
        int iEszJ2B0a = fdmP9GD.eszJ2B0a(str);
        if (iEszJ2B0a == i10 || iEszJ2B0a == 0) {
            return;
        }
        String str2 = xINpNt2d[i10];
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
        sb2.append("Value for ");
        sb2.append(str);
        sb2.append(" must be a ");
        sb2.append(str2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public String egsKh(String str) {
        aB0u11(str, 1);
        return this.vo5p9AUA.getString(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaMetadata)) {
            return false;
        }
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        return vY04b(this.vo5p9AUA, mediaMetadata.vo5p9AUA) && this.njNibPNp.equals(mediaMetadata.njNibPNp);
    }

    public long fIz14cTt(String str) {
        aB0u11(str, 5);
        return this.vo5p9AUA.getLong(str);
    }

    public int hashCode() {
        Bundle bundle = this.vo5p9AUA;
        int iHashCode = 17;
        if (bundle != null) {
            Iterator<String> it2 = bundle.keySet().iterator();
            while (it2.hasNext()) {
                Object obj = this.vo5p9AUA.get(it2.next());
                iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (iHashCode * 31) + this.njNibPNp.hashCode();
    }

    public List q1ORKN() {
        return this.njNibPNp;
    }

    public boolean qLLw0g(String str) {
        return this.vo5p9AUA.containsKey(str);
    }

    public final boolean vY04b(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !vY04b((Bundle) obj, (Bundle) obj2)) {
                return false;
            }
            if (obj == null) {
                if (obj2 != null || !bundle2.containsKey(str)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iEszJ2B0a = AAnYcst.eszJ2B0a(parcel);
        AAnYcst.jdF33N(parcel, 2, q1ORKN(), false);
        AAnYcst.ivfTYNl(parcel, 3, this.vo5p9AUA, false);
        AAnYcst.yxejkub(parcel, 4, yxejkub());
        AAnYcst.aXYSYCVY(parcel, iEszJ2B0a);
    }

    public int yxejkub() {
        return this.gmzPK;
    }

    public boolean zlPyDfl() {
        List list = this.njNibPNp;
        return (list == null || list.isEmpty()) ? false : true;
    }

    static {
        IMpOqqn iMpOqqn = new IMpOqqn();
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.CREATION_DATE", "creationDateTime", 4);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.RELEASE_DATE", "releaseDate", 4);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.BROADCAST_DATE", "originalAirdate", 4);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.TITLE", "title", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.SUBTITLE", "subtitle", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.ARTIST", "artist", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.ALBUM_ARTIST", "albumArtist", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.ALBUM_TITLE", "albumName", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.COMPOSER", "composer", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.DISC_NUMBER", "discNumber", 2);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.TRACK_NUMBER", "trackNumber", 2);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.SEASON_NUMBER", "season", 2);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.EPISODE_NUMBER", "episode", 2);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.SERIES_TITLE", "seriesTitle", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.STUDIO", "studio", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.WIDTH", SFMiYa.WIDTH, 2);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.HEIGHT", "height", 2);
        iMpOqqn.aXYSYCVY(lLImZ.pYJ, "location", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "latitude", 3);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "longitude", 3);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.SECTION_DURATION", "sectionDuration", 5);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "sectionStartTimeInMedia", 5);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "sectionStartAbsoluteTime", 5);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "sectionStartTimeInContainer", 5);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.QUEUE_ITEM_ID", "queueItemId", 2);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.BOOK_TITLE", "bookTitle", 1);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "chapterNumber", 2);
        iMpOqqn.aXYSYCVY("com.google.android.gms.cast.metadata.CHAPTER_TITLE", "chapterTitle", 1);
        fdmP9GD = iMpOqqn;
    }
}
