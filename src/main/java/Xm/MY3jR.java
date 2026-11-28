package Xm;

import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public String aXYSYCVY;
    public String eLbhX59K;
    public String eszJ2B0a;
    public long ivfTYNl;
    public Item zDWsfFRp;

    public MY3jR(String id2, String url, String vertical_id, Item item, long j10) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(vertical_id, "vertical_id");
        Intrinsics.checkNotNullParameter(item, "item");
        this.eszJ2B0a = id2;
        this.aXYSYCVY = url;
        this.eLbhX59K = vertical_id;
        this.zDWsfFRp = item;
        this.ivfTYNl = j10;
    }

    public final Item aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final long eLbhX59K() {
        return this.ivfTYNl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && this.ivfTYNl == mY3jR.ivfTYNl;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + Long.hashCode(this.ivfTYNl);
    }

    public final String ivfTYNl() {
        return this.eLbhX59K;
    }

    public String toString() {
        return "RecentSearch(id=" + this.eszJ2B0a + ", url=" + this.aXYSYCVY + ", vertical_id=" + this.eLbhX59K + ", item=" + this.zDWsfFRp + ", timestamp=" + this.ivfTYNl + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
