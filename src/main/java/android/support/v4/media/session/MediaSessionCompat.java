package android.support.v4.media.session;

import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oa53b.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MediaSessionCompat {
    public static final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new MY3jR();
        public ResultReceiver njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i10) {
                return new ResultReceiverWrapper[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.njNibPNp = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.njNibPNp.writeToParcel(parcel, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new MY3jR();
        public AAnYcst gmzPK;
        public final Object njNibPNp;
        public final Object vo5p9AUA;
        public LNd998w zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i10) {
                return new Token[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }
        }

        public Token(Object obj) {
            this(obj, null, null);
        }

        public static Token aXYSYCVY(Object obj, AAnYcst aAnYcst) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof MediaSession.Token) {
                return new Token(obj, aAnYcst);
            }
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
        }

        public static Token eszJ2B0a(Object obj) {
            return aXYSYCVY(obj, null);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public AAnYcst eLbhX59K() {
            AAnYcst aAnYcst;
            synchronized (this.njNibPNp) {
                aAnYcst = this.gmzPK;
            }
            return aAnYcst;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.vo5p9AUA;
            if (obj2 == null) {
                return token.vo5p9AUA == null;
            }
            Object obj3 = token.vo5p9AUA;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.vo5p9AUA;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public void ivfTYNl(AAnYcst aAnYcst) {
            synchronized (this.njNibPNp) {
                this.gmzPK = aAnYcst;
            }
        }

        public void osx7Pl0E(LNd998w lNd998w) {
            synchronized (this.njNibPNp) {
                this.zYD7SXW6 = lNd998w;
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable((Parcelable) this.vo5p9AUA, i10);
        }

        public Object zDWsfFRp() {
            return this.vo5p9AUA;
        }

        public Token(Object obj, AAnYcst aAnYcst) {
            this(obj, aAnYcst, null);
        }

        public Token(Object obj, AAnYcst aAnYcst, LNd998w lNd998w) {
            this.njNibPNp = new Object();
            this.vo5p9AUA = obj;
            this.gmzPK = aAnYcst;
            this.zYD7SXW6 = lNd998w;
        }
    }

    static {
        eszJ2B0a = p4g65ppv.MY3jR.eLbhX59K() ? 33554432 : 0;
    }

    public static Bundle eLbhX59K(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        eszJ2B0a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            return null;
        }
    }

    public static void eszJ2B0a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    public abstract Token aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new MY3jR();
        public MediaSession.QueueItem gmzPK;
        public final MediaDescriptionCompat njNibPNp;
        public final long vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static class AAnYcst {
            public static MediaDescription aXYSYCVY(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            public static long eLbhX59K(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }

            public static MediaSession.QueueItem eszJ2B0a(MediaDescription mediaDescription, long j10) {
                return new MediaSession.QueueItem(mediaDescription, j10);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i10) {
                return new QueueItem[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }
        }

        public QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j10 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.njNibPNp = mediaDescriptionCompat;
            this.vo5p9AUA = j10;
            this.gmzPK = queueItem;
        }

        public static List aXYSYCVY(List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(eszJ2B0a(it2.next()));
            }
            return arrayList;
        }

        public static QueueItem eszJ2B0a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.eszJ2B0a(AAnYcst.aXYSYCVY(queueItem)), AAnYcst.eLbhX59K(queueItem));
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.njNibPNp + ", Id=" + this.vo5p9AUA + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            this.njNibPNp.writeToParcel(parcel, i10);
            parcel.writeLong(this.vo5p9AUA);
        }

        public QueueItem(Parcel parcel) {
            this.njNibPNp = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.vo5p9AUA = parcel.readLong();
        }
    }
}
