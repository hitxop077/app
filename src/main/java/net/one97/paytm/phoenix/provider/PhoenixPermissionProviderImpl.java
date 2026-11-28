package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJI\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixPermissionProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixPermissionProvider;", "<init>", "()V", "", "", "stringPermissions", "Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "getConsentType", "([Ljava/lang/String;)Lcom/paytm/utility/permission/VVpVRy$MY3jR;", "Landroid/content/Context;", "context", "permissions", "", "isMandatory", "screenName", TxnTagBottomSheetV3.EVENT_CATEGORY, "Lnet/one97/paytm/phoenix/provider/PhoenixPermissionCallback;", "permissionCallback", "", "requestPermission", "(Landroid/content/Context;[Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/provider/PhoenixPermissionCallback;)V", "", "blackListPermissions", "Ljava/util/List;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixPermissionProviderImpl implements PhoenixPermissionProvider {
    public static final int $stable = 8;
    private final List<String> blackListPermissions = CollectionsKt.mutableListOf("android.permission.WRITE_CALENDAR", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS", "android.permission.READ_CALENDAR", "android.permission.BODY_SENSORS");

    private final com.paytm.utility.permission.VVpVRy.MY3jR getConsentType(String[] stringPermissions) {
        if (ArraysKt.contains(stringPermissions, "android.permission.CAMERA")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.CAMERA;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.ACCESS_FINE_LOCATION") || ArraysKt.contains(stringPermissions, "android.permission.ACCESS_FINE_LOCATION")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.LOCATION;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.RECORD_AUDIO")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.MICROPHONE;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.READ_EXTERNAL_STORAGE") || ArraysKt.contains(stringPermissions, "android.permission.WRITE_EXTERNAL_STORAGE") || ArraysKt.toList(stringPermissions).containsAll(CollectionsKt.mutableListOf("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO")) || ArraysKt.toList(stringPermissions).containsAll(CollectionsKt.mutableListOf("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"))) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.FILE;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.READ_CONTACTS")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.CONTACTS;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.READ_SMS")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.SMS;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.SEND_SMS")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.SMS;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.RECEIVE_SMS")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.SMS;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.READ_PHONE_STATE")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.PHONE_STATE;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.READ_PHONE_NUMBERS")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.PHONE_STATE;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.READ_MEDIA_IMAGES")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.IMAGE;
        }
        if (ArraysKt.contains(stringPermissions, "android.permission.READ_MEDIA_VIDEO")) {
            return com.paytm.utility.permission.VVpVRy.MY3jR.VIDEO;
        }
        return ArraysKt.contains(stringPermissions, "android.permission.READ_MEDIA_AUDIO") ? com.paytm.utility.permission.VVpVRy.MY3jR.AUDIO_FILE : com.paytm.utility.permission.VVpVRy.MY3jR.DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean requestPermission$lambda$3$lambda$1(PhoenixPermissionProviderImpl phoenixPermissionProviderImpl, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return phoenixPermissionProviderImpl.blackListPermissions.contains(it2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean requestPermission$lambda$3$lambda$2(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixPermissionProvider
    public void requestPermission(Context context, final String[] permissions, final boolean isMandatory, String screenName, String eventCategory, final PhoenixPermissionCallback permissionCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(permissionCallback, "permissionCallback");
        if (permissions.length == 1 && (Intrinsics.areEqual(permissions[0], "android.permission.READ_MEDIA_IMAGES") || Intrinsics.areEqual(permissions[0], "android.permission.READ_MEDIA_VIDEO") || Intrinsics.areEqual(permissions[0], "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"))) {
            permissionCallback.onPermissionResultReceived(permissions);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : permissions) {
            if (!Intrinsics.areEqual(str, "android.permission.READ_MEDIA_IMAGES") && !Intrinsics.areEqual(str, "android.permission.READ_MEDIA_VIDEO") && !Intrinsics.areEqual(str, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                arrayList.add(str);
            }
        }
        List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        final Function1 function1 = new Function1() { // from class: net.one97.paytm.phoenix.provider.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(PhoenixPermissionProviderImpl.requestPermission$lambda$3$lambda$1(this.njNibPNp, (String) obj));
            }
        };
        mutableList.removeIf(new Predicate() { // from class: net.one97.paytm.phoenix.provider.NUIvmoc
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PhoenixPermissionProviderImpl.requestPermission$lambda$3$lambda$2(function1, obj);
            }
        });
        String[] strArr = (String[]) mutableList.toArray(new String[0]);
        if (strArr.length == 0) {
            permissionCallback.onPermissionResultReceived(permissions);
            return;
        }
        com.paytm.utility.permission.JQAVH jqavh = new com.paytm.utility.permission.JQAVH() { // from class: net.one97.paytm.phoenix.provider.PhoenixPermissionProviderImpl$requestPermission$handler$1
            @Override // com.paytm.utility.permission.JQAVH
            public boolean onBlocked(Context context2, ArrayList<String> blockedList) {
                if (!isMandatory) {
                    permissionCallback.onPermissionResultReceived(permissions);
                }
                return !isMandatory;
            }

            @Override // com.paytm.utility.permission.JQAVH
            public void onCancelled() {
                permissionCallback.onPermissionResultReceived(permissions);
            }

            @Override // com.paytm.utility.permission.JQAVH
            public void onDenied(Context context2, ArrayList<String> deniedPermissions) {
                permissionCallback.onPermissionResultReceived(permissions);
            }

            @Override // com.paytm.utility.permission.JQAVH
            public void onGranted(Context context2, ArrayList<String> grantedPermissions) {
                permissionCallback.onPermissionResultReceived(permissions);
            }

            @Override // com.paytm.utility.permission.JQAVH
            public void onJustBlocked(Context context2, ArrayList<String> justBlockedList, ArrayList<String> deniedPermissions) {
                super.onJustBlocked(context2, justBlockedList, deniedPermissions);
            }
        };
        if (isMandatory) {
            com.paytm.utility.permission.VVpVRy.rjljd6i(context, strArr, getConsentType(strArr), "H5", screenName == null ? "" : screenName, eventCategory, jqavh);
        } else {
            com.paytm.utility.permission.VVpVRy.qLLw0g(context, strArr, true, getConsentType(strArr), "H5", screenName == null ? "" : screenName, eventCategory, jqavh);
        }
    }
}
