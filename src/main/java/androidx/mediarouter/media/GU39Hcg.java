package androidx.mediarouter.media;

import android.content.IntentFilter;
import android.media.MediaRoute2Info;
import android.media.RouteDiscoveryPreference;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import jjxrs.C7hy1o;
import jjxrs.CPitRVD;
import jjxrs.FOuNY;
import jjxrs.HTDmd;
import jjxrs.MNBnd;
import jjxrs.ZQB7k;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {
    public static String aXYSYCVY(String str) {
        str.getClass();
        switch (str) {
            case "android.media.route.feature.REMOTE_PLAYBACK":
                return "android.media.intent.category.REMOTE_PLAYBACK";
            case "android.media.route.feature.LIVE_AUDIO":
                return "android.media.intent.category.LIVE_AUDIO";
            case "android.media.route.feature.LIVE_VIDEO":
                return "android.media.intent.category.LIVE_VIDEO";
            default:
                return str;
        }
    }

    public static String dUI84(String str) {
        str.getClass();
        switch (str) {
            case "android.media.intent.category.REMOTE_PLAYBACK":
                return "android.media.route.feature.REMOTE_PLAYBACK";
            case "android.media.intent.category.LIVE_AUDIO":
                return "android.media.route.feature.LIVE_AUDIO";
            case "android.media.intent.category.LIVE_VIDEO":
                return "android.media.route.feature.LIVE_VIDEO";
            default:
                return str;
        }
    }

    public static RouteDiscoveryPreference eLbhX59K(CPitRVD cPitRVD) {
        if (cPitRVD == null || !cPitRVD.osx7Pl0E()) {
            FOuNY.eszJ2B0a();
            return HTDmd.eszJ2B0a(new ArrayList(), false).build();
        }
        return HTDmd.eszJ2B0a((List) cPitRVD.zDWsfFRp().ivfTYNl().stream().map(new Function() { // from class: jjxrs.IGWlX
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return androidx.mediarouter.media.GU39Hcg.dUI84((String) obj);
            }
        }).collect(Collectors.toList()), cPitRVD.ivfTYNl()).build();
    }

    public static List eszJ2B0a(List list) {
        return list == null ? new ArrayList() : (List) list.stream().filter(new ZQB7k()).map(new Function() { // from class: jjxrs.Wl27nX2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((MediaRoute2Info) obj).getId();
            }
        }).collect(Collectors.toList());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006e  */
    /* JADX WARN: Code duplicated, block: B:17:0x00b7  */
    public static MediaRoute2Info ivfTYNl(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            return null;
        }
        MNBnd.eszJ2B0a();
        MediaRoute2Info.Builder iconUri = C7hy1o.eszJ2B0a(rfq3aa8.uTIfLNK0(), rfq3aa8.mTWLV()).setDescription(rfq3aa8.oZ7qYn()).setConnectionState(rfq3aa8.osx7Pl0E()).setVolumeHandling(rfq3aa8.bsO5Vo()).setVolume(rfq3aa8.n84TFkA9()).setVolumeMax(rfq3aa8.sMxPLer()).addFeatures(zDWsfFRp(rfq3aa8.dUI84())).setIconUri(rfq3aa8.q1ORKN());
        int iRjljd6i = rfq3aa8.rjljd6i();
        if (iRjljd6i != 1) {
            if (iRjljd6i == 2) {
            }
            if (!rfq3aa8.qLLw0g().isEmpty()) {
                iconUri.addFeature("android.media.route.feature.REMOTE_GROUP_PLAYBACK");
            }
            Bundle bundle = new Bundle();
            bundle.putBundle("androidx.mediarouter.media.KEY_EXTRAS", rfq3aa8.zPJpxWz());
            bundle.putParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS", new ArrayList<>(rfq3aa8.dUI84()));
            bundle.putInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", rfq3aa8.rjljd6i());
            bundle.putInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", rfq3aa8.jAM6dcNA());
            bundle.putString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID", rfq3aa8.uTIfLNK0());
            iconUri.setExtras(bundle);
            if (rfq3aa8.dUI84().isEmpty()) {
                iconUri.addFeature("android.media.route.feature.EMPTY");
            }
            return iconUri.build();
        }
        iconUri.addFeature("android.media.route.feature.REMOTE_VIDEO_PLAYBACK");
        iconUri.addFeature("android.media.route.feature.REMOTE_AUDIO_PLAYBACK");
        if (!rfq3aa8.qLLw0g().isEmpty()) {
            iconUri.addFeature("android.media.route.feature.REMOTE_GROUP_PLAYBACK");
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("androidx.mediarouter.media.KEY_EXTRAS", rfq3aa8.zPJpxWz());
        bundle2.putParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS", new ArrayList<>(rfq3aa8.dUI84()));
        bundle2.putInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", rfq3aa8.rjljd6i());
        bundle2.putInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", rfq3aa8.jAM6dcNA());
        bundle2.putString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID", rfq3aa8.uTIfLNK0());
        iconUri.setExtras(bundle2);
        if (rfq3aa8.dUI84().isEmpty()) {
            iconUri.addFeature("android.media.route.feature.EMPTY");
        }
        return iconUri.build();
    }

    public static RFQ3AA8 osx7Pl0E(MediaRoute2Info mediaRoute2Info) {
        if (mediaRoute2Info == null) {
            return null;
        }
        RFQ3AA8.MY3jR mY3jROsx7Pl0E = new RFQ3AA8.MY3jR(mediaRoute2Info.getId(), mediaRoute2Info.getName().toString()).dUI84(mediaRoute2Info.getConnectionState()).rtsRj(mediaRoute2Info.getVolumeHandling()).oyaOvpOs(mediaRoute2Info.getVolumeMax()).jAM6dcNA(mediaRoute2Info.getVolume()).qLLw0g(mediaRoute2Info.getExtras()).zPJpxWz(true).osx7Pl0E(false);
        CharSequence description = mediaRoute2Info.getDescription();
        if (description != null) {
            mY3jROsx7Pl0E.oZ7qYn(description.toString());
        }
        Uri iconUri = mediaRoute2Info.getIconUri();
        if (iconUri != null) {
            mY3jROsx7Pl0E.q1ORKN(iconUri);
        }
        Bundle extras = mediaRoute2Info.getExtras();
        if (extras == null || !extras.containsKey("androidx.mediarouter.media.KEY_EXTRAS") || !extras.containsKey("androidx.mediarouter.media.KEY_DEVICE_TYPE") || !extras.containsKey("androidx.mediarouter.media.KEY_CONTROL_FILTERS")) {
            return null;
        }
        mY3jROsx7Pl0E.qLLw0g(extras.getBundle("androidx.mediarouter.media.KEY_EXTRAS"));
        mY3jROsx7Pl0E.rjljd6i(extras.getInt("androidx.mediarouter.media.KEY_DEVICE_TYPE", 0));
        mY3jROsx7Pl0E.mTWLV(extras.getInt("androidx.mediarouter.media.KEY_PLAYBACK_TYPE", 1));
        ArrayList parcelableArrayList = extras.getParcelableArrayList("androidx.mediarouter.media.KEY_CONTROL_FILTERS");
        if (parcelableArrayList != null) {
            mY3jROsx7Pl0E.aXYSYCVY(parcelableArrayList);
        }
        return mY3jROsx7Pl0E.ivfTYNl();
    }

    public static Collection zDWsfFRp(List list) {
        HashSet hashSet = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            IntentFilter intentFilter = (IntentFilter) it2.next();
            int iCountCategories = intentFilter.countCategories();
            for (int i10 = 0; i10 < iCountCategories; i10++) {
                hashSet.add(dUI84(intentFilter.getCategory(i10)));
            }
        }
        return hashSet;
    }
}
