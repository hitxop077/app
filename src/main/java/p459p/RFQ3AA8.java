package p459p;

import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class RFQ3AA8 implements Comparator {
    public static final Comparator njNibPNp = new RFQ3AA8();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        Parcelable.Creator<Thing> creator = Thing.CREATOR;
        if (str == null) {
            return str2 != null ? -1 : 0;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareTo(str2);
    }
}
