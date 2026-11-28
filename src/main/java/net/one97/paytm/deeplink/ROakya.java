package net.one97.paytm.deeplink;

import android.content.Context;
import android.media.UnsupportedSchemeException;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.permission.TransparentPermissionRequestActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class ROakya {
    public static final ROakya eszJ2B0a = new ROakya();

    public static /* synthetic */ void ivfTYNl(ROakya rOakya, FragmentActivity fragmentActivity, PermissionRequest permissionRequest, com.paytm.utility.permission.JQAVH jqavh, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            jqavh = new MY3jR();
        }
        rOakya.zDWsfFRp(fragmentActivity, permissionRequest, jqavh);
    }

    public final com.paytm.utility.permission.VVpVRy.MY3jR aXYSYCVY(String str) {
        for (com.paytm.utility.permission.VVpVRy.MY3jR mY3jR : com.paytm.utility.permission.VVpVRy.MY3jR.values()) {
            if (Intrinsics.areEqual(mY3jR.consentTypeValue, str)) {
                return mY3jR;
            }
        }
        return null;
    }

    public final JmXmcSi dUI84(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("Invalid deeplink");
        }
        Object objOsx7Pl0E = osx7Pl0E(mDeepLinkUri);
        Result.m432exceptionOrNullimpl(objOsx7Pl0E);
        if (Result.m435isFailureimpl(objOsx7Pl0E)) {
            objOsx7Pl0E = null;
        }
        PermissionRequest permissionRequest = (PermissionRequest) objOsx7Pl0E;
        if (permissionRequest == null) {
            return new JmXmcSi.MY3jR("Unable to parse permission request");
        }
        if (!deepLinkData.getIsInternal()) {
            return new JmXmcSi.MY3jR("Deeplink is not internal. Aborting!");
        }
        if (context instanceof FragmentActivity) {
            ivfTYNl(this, (FragmentActivity) context, permissionRequest, null, 4, null);
        } else {
            TransparentPermissionRequestActivity.INSTANCE.eszJ2B0a(context, permissionRequest);
        }
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final String[] eLbhX59K(List permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        List<String> list = permissions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            if (Intrinsics.areEqual(str, "read_contacts")) {
                str = "android.permission.READ_CONTACTS";
            }
            arrayList.add(str);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        return mDeepLinkUri != null && Intrinsics.areEqual(mDeepLinkUri.getScheme(), "paytmmp") && Intrinsics.areEqual(mDeepLinkUri.getHost(), "invoke") && Intrinsics.areEqual(mDeepLinkUri.getQueryParameter("func"), "requestPermissions");
    }

    public final Object osx7Pl0E(Uri uri) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (!Intrinsics.areEqual(uri.getScheme(), "paytmmp")) {
                throw new UnsupportedSchemeException("Scheme is not supported for requesting permission");
            }
            if (!Intrinsics.areEqual(uri.getHost(), "invoke")) {
                throw new UnsupportedOperationException("Host is not supported for requesting permission");
            }
            String queryParameter = uri.getQueryParameter("permissions");
            if (queryParameter == null || (listSplit$default = StringsKt.split$default((CharSequence) queryParameter, new String[]{","}, false, 0, 6, (Object) null)) == null) {
                throw new IllegalStateException("Permissions are mandatory");
            }
            if (listSplit$default.isEmpty()) {
                throw new IllegalArgumentException("Permissions should not be empty");
            }
            String queryParameter2 = uri.getQueryParameter("consentType");
            com.paytm.utility.permission.VVpVRy.MY3jR mY3jRAXYSYCVY = queryParameter2 != null ? aXYSYCVY(queryParameter2) : null;
            String queryParameter3 = uri.getQueryParameter("vertical");
            if (queryParameter3 == null) {
                throw new IllegalStateException("Vertical name is required");
            }
            String queryParameter4 = uri.getQueryParameter("screen");
            if (queryParameter4 == null) {
                throw new IllegalStateException("Screen name is required");
            }
            String queryParameter5 = uri.getQueryParameter(TxnTagBottomSheetV3.EVENT_CATEGORY);
            if (queryParameter5 != null) {
                return Result.m429constructorimpl(new PermissionRequest(eLbhX59K(listSplit$default), mY3jRAXYSYCVY, queryParameter3, queryParameter4, queryParameter5));
            }
            throw new IllegalStateException("Event category is required");
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void zDWsfFRp(FragmentActivity activity, PermissionRequest permissionRequest, com.paytm.utility.permission.JQAVH handler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissionRequest, "permissionRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        com.paytm.utility.permission.VVpVRy.zPJpxWz(activity, permissionRequest.getPermissions(), permissionRequest.eszJ2B0a(), permissionRequest.getVertical(), permissionRequest.getScreen(), permissionRequest.getNet.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3.EVENT_CATEGORY java.lang.String(), handler, Boolean.valueOf(!permissionRequest.ivfTYNl()));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends com.paytm.utility.permission.JQAVH {
        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
        }
    }
}
