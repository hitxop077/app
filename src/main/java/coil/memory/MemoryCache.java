package coil.memory;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import coil.util.Lx1jI;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface MemoryCache {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Map aXYSYCVY;
        public final Bitmap eszJ2B0a;

        public AAnYcst(Bitmap bitmap, Map map) {
            this.eszJ2B0a = bitmap;
            this.aXYSYCVY = map;
        }

        public final Map aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
        }

        public final Bitmap eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Value(bitmap=" + this.eszJ2B0a + ", extras=" + this.aXYSYCVY + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public double aXYSYCVY;
        public int eLbhX59K;
        public final Context eszJ2B0a;
        public boolean zDWsfFRp = true;
        public boolean ivfTYNl = true;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = Lx1jI.ivfTYNl(context);
        }

        public final MemoryCache eszJ2B0a() {
            W7Cnq5 mY3jR;
            GU39Hcg xbU7b = this.ivfTYNl ? new XbU7b() : new coil.memory.AAnYcst();
            if (this.zDWsfFRp) {
                double d10 = this.aXYSYCVY;
                int iELbhX59K = d10 > 0.0d ? Lx1jI.eLbhX59K(this.eszJ2B0a, d10) : this.eLbhX59K;
                mY3jR = iELbhX59K > 0 ? new N1vNRFSd(iELbhX59K, xbU7b) : new coil.memory.MY3jR(xbU7b);
            } else {
                mY3jR = new coil.memory.MY3jR(xbU7b);
            }
            return new LNd998w(mY3jR, xbU7b);
        }
    }

    AAnYcst aXYSYCVY(Key key);

    void eLbhX59K(Key key, AAnYcst aAnYcst);

    void eszJ2B0a(int i10);

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \"2\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcoil/memory/MemoryCache$Key;", "Landroid/os/Parcelable;", "", "key", "", SFMiYa.EXTRAS, "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "eszJ2B0a", "(Ljava/lang/String;Ljava/util/Map;)Lcoil/memory/MemoryCache$Key;", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "njNibPNp", "Ljava/lang/String;", "getKey", "vo5p9AUA", "Ljava/util/Map;", "eLbhX59K", "()Ljava/util/Map;", "gmzPK", "AAnYcst", "coil-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Key implements Parcelable {

        /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata and from toString */
        public final String key;

        /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata and from toString */
        public final Map extras;

        @Deprecated
        public static final Parcelable.Creator<Key> CREATOR = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public Key[] newArray(int i10) {
                return new Key[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public Key createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                Intrinsics.checkNotNull(string);
                int i10 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    String string2 = parcel.readString();
                    Intrinsics.checkNotNull(string2);
                    String string3 = parcel.readString();
                    Intrinsics.checkNotNull(string3);
                    linkedHashMap.put(string2, string3);
                }
                return new Key(string, linkedHashMap);
            }
        }

        public Key(String str, Map map) {
            this.key = str;
            this.extras = map;
        }

        public static /* synthetic */ Key aXYSYCVY(Key key, String str, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = key.key;
            }
            if ((i10 & 2) != 0) {
                map = key.extras;
            }
            return key.eszJ2B0a(str, map);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: eLbhX59K, reason: from getter */
        public final Map getExtras() {
            return this.extras;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return Intrinsics.areEqual(this.key, key.key) && Intrinsics.areEqual(this.extras, key.extras);
        }

        public final Key eszJ2B0a(String key, Map extras) {
            return new Key(key, extras);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.extras.hashCode();
        }

        public String toString() {
            return "Key(key=" + this.key + ", extras=" + this.extras + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            parcel.writeString(this.key);
            parcel.writeInt(this.extras.size());
            for (Map.Entry entry : this.extras.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                parcel.writeString(str);
                parcel.writeString(str2);
            }
        }

        public /* synthetic */ Key(String str, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? MapsKt.emptyMap() : map);
        }
    }
}
