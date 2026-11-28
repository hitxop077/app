package Si;

import android.app.Activity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.util.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[XbU7b.values().length];
            try {
                iArr[XbU7b.ALL_MANDATORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XbU7b.ANY_ONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean aXYSYCVY(Activity context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Bv3FS bv3FSIvfTYNl = ivfTYNl(permission);
        if (bv3FSIvfTYNl == null) {
            String strZPJpxWz = zPJpxWz(permission);
            bv3FSIvfTYNl = strZPJpxWz != null ? ivfTYNl(strZPJpxWz) : null;
            if (bv3FSIvfTYNl == null) {
                return false;
            }
        }
        return dUI84(context, bv3FSIvfTYNl) == 1;
    }

    public static final int dUI84(Activity activity, Bv3FS phoenixPermission) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(phoenixPermission, "phoenixPermission");
        int[] iArr = new int[phoenixPermission.eszJ2B0a().length];
        String[] strArrEszJ2B0a = phoenixPermission.eszJ2B0a();
        int length = strArrEszJ2B0a.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str = strArrEszJ2B0a[i10];
            int i12 = i11 + 1;
            int iHashCode = str.hashCode();
            iArr[i11] = (iHashCode == -1142799244 ? !str.equals("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") : iHashCode == 175802396 ? !str.equals("android.permission.READ_MEDIA_IMAGES") : !(iHashCode == 710297143 && str.equals("android.permission.READ_MEDIA_VIDEO"))) ? fc6oya3h.RFQ3AA8.eszJ2B0a(activity, str) : 0;
            i10++;
            i11 = i12;
        }
        return eLbhX59K(phoenixPermission.aXYSYCVY(), iArr);
    }

    public static final int eLbhX59K(XbU7b permissionGrantedRequirement, int[] results) {
        Intrinsics.checkNotNullParameter(permissionGrantedRequirement, "permissionGrantedRequirement");
        Intrinsics.checkNotNullParameter(results, "results");
        int i10 = MY3jR.eszJ2B0a[permissionGrantedRequirement.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            for (int i11 : results) {
                if (i11 != 0) {
                }
            }
            return 0;
        }
        for (int i12 : results) {
            if (i12 != 0) {
                return 0;
            }
        }
        return 1;
    }

    public static final boolean eszJ2B0a(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return dUI84(context, new Bv3FS(net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.dUI84() ? new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, null, 2, null)) == 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Bv3FS ivfTYNl(String permissionToCheck) {
        int i10;
        String[] strArr;
        Intrinsics.checkNotNullParameter(permissionToCheck, "permissionToCheck");
        switch (permissionToCheck.hashCode()) {
            case -2130642286:
                if (permissionToCheck.equals("read_media_audio") && net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.dUI84()) {
                    return new Bv3FS(new String[]{"android.permission.READ_MEDIA_AUDIO"}, null, 2, null);
                }
                return null;
            case -2125976984:
                if (permissionToCheck.equals("record_audio")) {
                    return new Bv3FS(new String[]{"android.permission.RECORD_AUDIO"}, null, 2, null);
                }
                return null;
            case -2111605961:
                if (permissionToCheck.equals("read_media_video")) {
                    net.one97.paytm.phoenix.util.W7Cnq5 w7Cnq5 = net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a;
                    if (w7Cnq5.oZ7qYn()) {
                        return new Bv3FS(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}, null, 2, null);
                    }
                    if (w7Cnq5.dUI84()) {
                        return new Bv3FS(new String[]{"android.permission.READ_MEDIA_VIDEO"}, null, 2, null);
                    }
                    return null;
                }
                return null;
            case -2103101955:
                if (permissionToCheck.equals("receive_sms")) {
                    return new Bv3FS(new String[]{"android.permission.RECEIVE_SMS"}, null, 2, null);
                }
                return null;
            case -1884274053:
                if (permissionToCheck.equals("storage")) {
                    net.one97.paytm.phoenix.util.W7Cnq5 w7Cnq6 = net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a;
                    if (w7Cnq6.oZ7qYn()) {
                        i10 = 2;
                        strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
                    } else {
                        i10 = 2;
                        if (w7Cnq6.dUI84()) {
                            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"};
                        } else {
                            strArr = w7Cnq6.zPJpxWz() ? new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
                        }
                    }
                    return new Bv3FS(strArr, null, i10, null);
                }
                return null;
            case -1441860353:
                if (permissionToCheck.equals("access_fine_location")) {
                    return new Bv3FS(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, null, 2, null);
                }
                return null;
            case -1403847876:
                if (permissionToCheck.equals("read_media_images")) {
                    net.one97.paytm.phoenix.util.W7Cnq5 w7Cnq7 = net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a;
                    if (w7Cnq7.oZ7qYn()) {
                        return new Bv3FS(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}, null, 2, null);
                    }
                    if (w7Cnq7.dUI84()) {
                        return new Bv3FS(new String[]{"android.permission.READ_MEDIA_IMAGES"}, null, 2, null);
                    }
                    return null;
                }
                return null;
            case -1367751899:
                if (permissionToCheck.equals("camera")) {
                    return new Bv3FS(new String[]{"android.permission.CAMERA"}, null, 2, null);
                }
                return null;
            case -867202256:
                if (permissionToCheck.equals("read_sms")) {
                    return new Bv3FS(new String[]{"android.permission.READ_SMS"}, null, 2, null);
                }
                return null;
            case -845756524:
                if (permissionToCheck.equals("read_media_visual_user_selected") && net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.oZ7qYn()) {
                    return new Bv3FS(new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED"}, null, 2, null);
                }
                return null;
            case -730465904:
                if (permissionToCheck.equals("read_external_storage")) {
                    return net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.dUI84() ? new Bv3FS(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO"}, null, 2, null) : new Bv3FS(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, null, 2, null);
                }
                return null;
            case -567451565:
                if (permissionToCheck.equals("contacts")) {
                    return new Bv3FS(new String[]{"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS"}, XbU7b.ANY_ONE);
                }
                return null;
            case -178324674:
                if (permissionToCheck.equals("calendar")) {
                    return new Bv3FS(new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"}, null, 2, null);
                }
                return null;
            case -94789412:
                if (permissionToCheck.equals("read_contacts")) {
                    return new Bv3FS(new String[]{"android.permission.READ_CONTACTS"}, null, 2, null);
                }
                return null;
            case 56505959:
                if (permissionToCheck.equals("write_external_storage")) {
                    return new Bv3FS(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, null, 2, null);
                }
                return null;
            case 80355434:
                if (permissionToCheck.equals("access_coarse_location")) {
                    return new Bv3FS(new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, null, 2, null);
                }
                return null;
            case 80560732:
                if (permissionToCheck.equals("body_sensors")) {
                    return new Bv3FS(new String[]{"android.permission.BODY_SENSORS"}, null, 2, null);
                }
                return null;
            case 234765999:
                if (permissionToCheck.equals("get_accounts")) {
                    return new Bv3FS(new String[]{"android.permission.GET_ACCOUNTS"}, null, 2, null);
                }
                return null;
            case 294337479:
                if (permissionToCheck.equals("read_calendar")) {
                    return new Bv3FS(new String[]{"android.permission.READ_CALENDAR"}, null, 2, null);
                }
                return null;
            case 410756275:
                if (permissionToCheck.equals("write_contacts")) {
                    return new Bv3FS(new String[]{"android.permission.WRITE_CONTACTS"}, null, 2, null);
                }
                return null;
            case 579954569:
                if (permissionToCheck.equals("post_notifications") && net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.dUI84()) {
                    return new Bv3FS(new String[]{"android.permission.POST_NOTIFICATIONS"}, null, 2, null);
                }
                return null;
            case 799883166:
                if (permissionToCheck.equals("write_calendar")) {
                    return new Bv3FS(new String[]{"android.permission.WRITE_CALENDAR"}, null, 2, null);
                }
                return null;
            case 1247787042:
                if (permissionToCheck.equals("send_sms")) {
                    return new Bv3FS(new String[]{"android.permission.SEND_SMS"}, null, 2, null);
                }
                return null;
            case 1370921258:
                if (permissionToCheck.equals("microphone")) {
                    return new Bv3FS(new String[]{"android.permission.RECORD_AUDIO"}, null, 2, null);
                }
                return null;
            case 1405866384:
                if (permissionToCheck.equals("read_phone_numbers") && net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.osx7Pl0E()) {
                    return new Bv3FS(new String[]{"android.permission.READ_PHONE_NUMBERS"}, null, 2, null);
                }
                return null;
            case 1467490647:
                if (permissionToCheck.equals("read_phone_state")) {
                    return new Bv3FS(new String[]{"android.permission.READ_PHONE_STATE"}, null, 2, null);
                }
                return null;
            case 1901043637:
                if (permissionToCheck.equals("location")) {
                    return new Bv3FS(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, XbU7b.ANY_ONE);
                }
                return null;
            default:
                return null;
        }
    }

    public static final int oZ7qYn(Activity activity, String permission, String[] actualAskedPermissionArray, int[] grantResults) {
        String[] strArrEszJ2B0a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(actualAskedPermissionArray, "actualAskedPermissionArray");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        Bv3FS bv3FSIvfTYNl = ivfTYNl(permission);
        if (bv3FSIvfTYNl == null || (strArrEszJ2B0a = bv3FSIvfTYNl.eszJ2B0a()) == null) {
            return 0;
        }
        return eLbhX59K(bv3FSIvfTYNl.aXYSYCVY(), osx7Pl0E(activity, strArrEszJ2B0a, actualAskedPermissionArray, grantResults));
    }

    public static final int[] osx7Pl0E(Activity activity, String[] permissionsOfInterest, String[] actualAskedPermissionArray, int[] grantResults) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissionsOfInterest, "permissionsOfInterest");
        Intrinsics.checkNotNullParameter(actualAskedPermissionArray, "actualAskedPermissionArray");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        int[] iArr = new int[permissionsOfInterest.length];
        int length = permissionsOfInterest.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str = permissionsOfInterest[i10];
            int i12 = i11 + 1;
            int iIndexOf = ArraysKt.indexOf(actualAskedPermissionArray, str);
            if (iIndexOf == -1 || iIndexOf >= grantResults.length) {
                HashMap map = new HashMap();
                map.put("errorMessage", "Permission not found or index out of bounds for permission: " + str);
                map.put("customMessage", actualAskedPermissionArray.toString());
                map.put("customMessage1", String.valueOf(iIndexOf));
                map.put("flowName", "permission helper flow");
                O0DWnU.eszJ2B0a.aXYSYCVY(map);
            } else {
                iArr[i11] = grantResults[iIndexOf];
            }
            i10++;
            i11 = i12;
        }
        return iArr;
    }

    public static final boolean qLLw0g(Activity activity, String askedPermission, int i10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(askedPermission, "askedPermission");
        return net.one97.paytm.phoenix.util.W7Cnq5.eszJ2B0a.zDWsfFRp() && !activity.shouldShowRequestPermissionRationale(askedPermission) && i10 == -1;
    }

    public static final Pair rjljd6i(Activity activity, List askedPermissionParamArray) {
        String[] strArrEszJ2B0a;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(askedPermissionParamArray, "askedPermissionParamArray");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = askedPermissionParamArray.iterator();
        while (it2.hasNext()) {
            Bv3FS bv3FSIvfTYNl = ivfTYNl((String) it2.next());
            if (bv3FSIvfTYNl != null && (strArrEszJ2B0a = bv3FSIvfTYNl.eszJ2B0a()) != null) {
                for (String str : strArrEszJ2B0a) {
                    int iHashCode = str.hashCode();
                    arrayList2.add(Integer.valueOf((iHashCode == -1142799244 ? !str.equals("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") : iHashCode == 175802396 ? !str.equals("android.permission.READ_MEDIA_IMAGES") : !(iHashCode == 710297143 && str.equals("android.permission.READ_MEDIA_VIDEO"))) ? fc6oya3h.RFQ3AA8.eszJ2B0a(activity, str) : 0));
                    arrayList.add(str);
                }
            }
        }
        return new Pair(arrayList.toArray(new String[0]), CollectionsKt.toIntArray(arrayList2));
    }

    public static final String[] zDWsfFRp(String str) {
        Bv3FS bv3FSIvfTYNl;
        if (str == null || (bv3FSIvfTYNl = ivfTYNl(str)) == null) {
            return null;
        }
        return bv3FSIvfTYNl.eszJ2B0a();
    }

    public static final String zPJpxWz(String permissionToCheck) {
        Intrinsics.checkNotNullParameter(permissionToCheck, "permissionToCheck");
        switch (permissionToCheck) {
            case "android.permission.READ_SMS":
                return "read_sms";
            case "android.permission.READ_CALENDAR":
                return "calendar";
            case "android.permission.POST_NOTIFICATIONS":
                return "post_notifications";
            case "android.permission.ACCESS_FINE_LOCATION":
                return "location";
            case "android.permission.BODY_SENSORS":
                return "body_sensors";
            case "android.permission.READ_PHONE_NUMBERS":
                return "read_phone_numbers";
            case "android.permission.READ_MEDIA_VISUAL_USER_SELECTED":
                return "read_media_visual_user_selected";
            case "android.permission.RECEIVE_SMS":
                return "receive_sms";
            case "android.permission.READ_EXTERNAL_STORAGE":
                return "storage";
            case "android.permission.ACCESS_COARSE_LOCATION":
                return "location";
            case "android.permission.READ_PHONE_STATE":
                return "read_phone_state";
            case "android.permission.SEND_SMS":
                return "send_sms";
            case "android.permission.READ_MEDIA_IMAGES":
                return "read_media_images";
            case "android.permission.WRITE_CONTACTS":
                return "contacts";
            case "android.permission.CAMERA":
                return "camera";
            case "android.permission.WRITE_CALENDAR":
                return "calendar";
            case "android.permission.READ_MEDIA_AUDIO":
                return "read_media_audio";
            case "android.permission.READ_MEDIA_VIDEO":
                return "read_media_video";
            case "android.permission.GET_ACCOUNTS":
                return "get_accounts";
            case "android.permission.WRITE_EXTERNAL_STORAGE":
                return "storage";
            case "android.permission.RECORD_AUDIO":
                return "record_audio";
            case "android.permission.READ_CONTACTS":
                return "contacts";
            default:
                return null;
        }
    }
}
