package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.foundation.lazy.mVyI.YXAkFhvmrjl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public List aXYSYCVY;
    public List eLbhX59K;
    public final Bundle eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public ArrayList aXYSYCVY;
        public ArrayList eLbhX59K;
        public final Bundle eszJ2B0a;

        public MY3jR(String str, String str2) {
            this.eszJ2B0a = new Bundle();
            uTIfLNK0(str);
            uYRSwDm(str2);
        }

        public MY3jR aXYSYCVY(Collection collection) {
            if (collection == null) {
                throw new IllegalArgumentException("filters must not be null");
            }
            if (!collection.isEmpty()) {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    eszJ2B0a((IntentFilter) it2.next());
                }
            }
            return this;
        }

        public MY3jR dUI84(int i10) {
            this.eszJ2B0a.putInt("connectionState", i10);
            return this;
        }

        public MY3jR eLbhX59K(String str) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("groupMemberId must not be empty");
            }
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = new ArrayList();
            }
            if (!this.aXYSYCVY.contains(str)) {
                this.aXYSYCVY.add(str);
            }
            return this;
        }

        public MY3jR eszJ2B0a(IntentFilter intentFilter) {
            if (intentFilter == null) {
                throw new IllegalArgumentException("filter must not be null");
            }
            if (this.eLbhX59K == null) {
                this.eLbhX59K = new ArrayList();
            }
            if (!this.eLbhX59K.contains(intentFilter)) {
                this.eLbhX59K.add(intentFilter);
            }
            return this;
        }

        public RFQ3AA8 ivfTYNl() {
            ArrayList<? extends Parcelable> arrayList = this.eLbhX59K;
            if (arrayList != null) {
                this.eszJ2B0a.putParcelableArrayList("controlFilters", arrayList);
            }
            ArrayList<String> arrayList2 = this.aXYSYCVY;
            if (arrayList2 != null) {
                this.eszJ2B0a.putStringArrayList("groupMemberIds", arrayList2);
            }
            return new RFQ3AA8(this.eszJ2B0a);
        }

        public MY3jR jAM6dcNA(int i10) {
            this.eszJ2B0a.putInt("volume", i10);
            return this;
        }

        public MY3jR mTWLV(int i10) {
            this.eszJ2B0a.putInt("playbackType", i10);
            return this;
        }

        public MY3jR osx7Pl0E(boolean z10) {
            this.eszJ2B0a.putBoolean("canDisconnect", z10);
            return this;
        }

        public MY3jR oyaOvpOs(int i10) {
            this.eszJ2B0a.putInt("volumeMax", i10);
            return this;
        }

        public MY3jR q1ORKN(Uri uri) {
            if (uri == null) {
                throw new IllegalArgumentException("iconUri must not be null");
            }
            this.eszJ2B0a.putString("iconUri", uri.toString());
            return this;
        }

        public MY3jR qLLw0g(Bundle bundle) {
            this.eszJ2B0a.putBundle(p497q7.SFMiYa.EXTRAS, bundle);
            return this;
        }

        public MY3jR rjljd6i(int i10) {
            this.eszJ2B0a.putInt("deviceType", i10);
            return this;
        }

        public MY3jR rtsRj(int i10) {
            this.eszJ2B0a.putInt("volumeHandling", i10);
            return this;
        }

        public MY3jR uTIfLNK0(String str) {
            this.eszJ2B0a.putString("id", str);
            return this;
        }

        public MY3jR uYRSwDm(String str) {
            this.eszJ2B0a.putString("name", str);
            return this;
        }

        public MY3jR yxejkub(int i10) {
            this.eszJ2B0a.putInt("playbackStream", i10);
            return this;
        }

        public MY3jR zDWsfFRp(Collection collection) {
            if (collection == null) {
                throw new IllegalArgumentException("groupMemberIds must not be null");
            }
            if (!collection.isEmpty()) {
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    eLbhX59K((String) it2.next());
                }
            }
            return this;
        }

        public MY3jR zPJpxWz(boolean z10) {
            this.eszJ2B0a.putBoolean(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, z10);
            return this;
        }

        public MY3jR oZ7qYn(String str) {
            this.eszJ2B0a.putString(AKXHYEfN.jiDjkBdAvb, str);
            return this;
        }

        public MY3jR rJCQt16(int i10) {
            this.eszJ2B0a.putInt(YXAkFhvmrjl.SVAPrFAJO, i10);
            return this;
        }

        public MY3jR(RFQ3AA8 rfq3aa8) {
            if (rfq3aa8 != null) {
                this.eszJ2B0a = new Bundle(rfq3aa8.eszJ2B0a);
                if (!rfq3aa8.qLLw0g().isEmpty()) {
                    this.aXYSYCVY = new ArrayList(rfq3aa8.qLLw0g());
                }
                if (rfq3aa8.dUI84().isEmpty()) {
                    return;
                }
                this.eLbhX59K = new ArrayList(rfq3aa8.eLbhX59K);
                return;
            }
            throw new IllegalArgumentException("descriptor must not be null");
        }
    }

    public RFQ3AA8(Bundle bundle) {
        this.eszJ2B0a = bundle;
    }

    public static RFQ3AA8 ivfTYNl(Bundle bundle) {
        if (bundle != null) {
            return new RFQ3AA8(bundle);
        }
        return null;
    }

    public boolean aXYSYCVY() {
        return this.eszJ2B0a.getBoolean("canDisconnect", false);
    }

    public int bsO5Vo() {
        return this.eszJ2B0a.getInt("volumeHandling", 0);
    }

    public boolean c1pvtY() {
        return this.eszJ2B0a.getBoolean(p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, true);
    }

    public List dUI84() {
        eLbhX59K();
        return this.eLbhX59K;
    }

    public boolean eImdmIyv() {
        eLbhX59K();
        return (TextUtils.isEmpty(uTIfLNK0()) || TextUtils.isEmpty(mTWLV()) || this.eLbhX59K.contains(null)) ? false : true;
    }

    public void eLbhX59K() {
        if (this.eLbhX59K == null) {
            ArrayList parcelableArrayList = this.eszJ2B0a.getParcelableArrayList("controlFilters");
            this.eLbhX59K = parcelableArrayList;
            if (parcelableArrayList == null) {
                this.eLbhX59K = Collections.EMPTY_LIST;
            }
        }
    }

    public Bundle eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int jAM6dcNA() {
        return this.eszJ2B0a.getInt("playbackType", 1);
    }

    public String mTWLV() {
        return this.eszJ2B0a.getString("name");
    }

    public int n84TFkA9() {
        return this.eszJ2B0a.getInt("volume");
    }

    public String oZ7qYn() {
        return this.eszJ2B0a.getString("status");
    }

    public int osx7Pl0E() {
        return this.eszJ2B0a.getInt("connectionState", 0);
    }

    public IntentSender oyaOvpOs() {
        return (IntentSender) this.eszJ2B0a.getParcelable("settingsIntent");
    }

    public Uri q1ORKN() {
        String string = this.eszJ2B0a.getString("iconUri");
        if (string == null) {
            return null;
        }
        return Uri.parse(string);
    }

    public List qLLw0g() {
        zDWsfFRp();
        return this.aXYSYCVY;
    }

    public int rJCQt16() {
        return this.eszJ2B0a.getInt("playbackStream", -1);
    }

    public int rjljd6i() {
        return this.eszJ2B0a.getInt("deviceType");
    }

    public int rtsRj() {
        return this.eszJ2B0a.getInt("presentationDisplayId", -1);
    }

    public int sMxPLer() {
        return this.eszJ2B0a.getInt("volumeMax");
    }

    public String toString() {
        return "MediaRouteDescriptor{ id=" + uTIfLNK0() + ", groupMemberIds=" + qLLw0g() + ", name=" + mTWLV() + ", description=" + oZ7qYn() + ", iconUri=" + q1ORKN() + ", isEnabled=" + c1pvtY() + ", connectionState=" + osx7Pl0E() + ", controlFilters=" + Arrays.toString(dUI84().toArray()) + ", playbackType=" + jAM6dcNA() + ", playbackStream=" + rJCQt16() + ", deviceType=" + rjljd6i() + ", volume=" + n84TFkA9() + ", volumeMax=" + sMxPLer() + ", volumeHandling=" + bsO5Vo() + ", presentationDisplayId=" + rtsRj() + ", extras=" + zPJpxWz() + ", isValid=" + eImdmIyv() + ", minClientVersion=" + yxejkub() + ", maxClientVersion=" + uYRSwDm() + " }";
    }

    public String uTIfLNK0() {
        return this.eszJ2B0a.getString("id");
    }

    public int uYRSwDm() {
        return this.eszJ2B0a.getInt("maxClientVersion", IntCompanionObject.MAX_VALUE);
    }

    public int yxejkub() {
        return this.eszJ2B0a.getInt("minClientVersion", 1);
    }

    public void zDWsfFRp() {
        if (this.aXYSYCVY == null) {
            ArrayList<String> stringArrayList = this.eszJ2B0a.getStringArrayList("groupMemberIds");
            this.aXYSYCVY = stringArrayList;
            if (stringArrayList == null) {
                this.aXYSYCVY = Collections.EMPTY_LIST;
            }
        }
    }

    public Bundle zPJpxWz() {
        return this.eszJ2B0a.getBundle(p497q7.SFMiYa.EXTRAS);
    }
}
