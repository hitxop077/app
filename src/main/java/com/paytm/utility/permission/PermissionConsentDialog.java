package com.paytm.utility.permission;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p497q7.B7egvu;
import p497q7.FtRxP0tp;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/paytm/utility/permission/PermissionConsentDialog;", "Lcom/paytm/utility/permission/PermissionConsentDialogBase;", "<init>", "()V", "", "rVUZ0kT", "()I", "tEbMphw", "Companion", "android-module-utilityCommon_paytmRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PermissionConsentDialog extends PermissionConsentDialogBase {

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static WeakReference vzUOf = new WeakReference(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WeakReference aXYSYCVY() {
            return PermissionConsentDialog.vzUOf;
        }

        public final void eLbhX59K(WeakReference weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            PermissionConsentDialog.vzUOf = weakReference;
        }

        public final void eszJ2B0a(FragmentActivity activity, ArrayList permissionsList, ArrayList alreadyGrantedPermissions, ArrayList isPermissionsOptional, String str, String verticalName, String screenName, String str2, MY3jR mY3jR, JQAVH handler, boolean z10) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Lx1jI lx1jIVerQq;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(permissionsList, "permissionsList");
            Intrinsics.checkNotNullParameter(alreadyGrantedPermissions, "alreadyGrantedPermissions");
            Intrinsics.checkNotNullParameter(isPermissionsOptional, "isPermissionsOptional");
            Intrinsics.checkNotNullParameter(verticalName, "verticalName");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(handler, "handler");
            eLbhX59K(new WeakReference(new PermissionConsentDialog()));
            PermissionConsentDialog permissionConsentDialog = (PermissionConsentDialog) aXYSYCVY().get();
            if (permissionConsentDialog != null && (lx1jIVerQq = permissionConsentDialog.getPermissionHandlerDelegate()) != null) {
                lx1jIVerQq.uTIfLNK0(handler);
            }
            Iterator it2 = permissionsList.iterator();
            boolean z11 = false;
            int i10 = 0;
            while (it2.hasNext()) {
                i10++;
                if (!((Boolean) isPermissionsOptional.get(i10)).booleanValue()) {
                    z11 = true;
                }
            }
            if (z11) {
                arrayList = isPermissionsOptional;
                arrayList2 = permissionsList;
            } else {
                String strPCNha = p497q7.Lx1jI.pCNha(activity, "permissionsRequirement");
                Gson gson = new Gson();
                Type type = new TypeToken<HashMap<String, Boolean>>() { // from class: com.paytm.utility.permission.PermissionConsentDialog$Companion$create$type$1
                }.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                HashMap map = (HashMap) gson.fromJson(strPCNha, type);
                boolean z12 = map != null;
                arrayList2 = new ArrayList();
                arrayList = new ArrayList();
                Iterator it3 = permissionsList.iterator();
                int i11 = 0;
                while (it3.hasNext()) {
                    i11++;
                    String str3 = (String) it3.next();
                    Intrinsics.checkNotNull(strPCNha);
                    if (strPCNha.length() == 0 || (map != null && !map.containsKey(str3))) {
                        arrayList2.add(str3);
                        arrayList.add((i11 < 0 || i11 >= isPermissionsOptional.size()) ? Boolean.FALSE : isPermissionsOptional.get(i11));
                        z12 = false;
                    }
                }
                if (z12) {
                    int size = isPermissionsOptional.size();
                    boolean z13 = true;
                    for (int i12 = 0; i12 < size; i12++) {
                        if (!((Boolean) isPermissionsOptional.get(i12)).booleanValue()) {
                            z13 = false;
                        }
                    }
                    if (z13) {
                        handler.onBlocked(activity, permissionsList);
                        return;
                    }
                }
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_META, mY3jR);
            bundle.putSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_META_LIST, arrayList2);
            bundle.putSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_META_ALREADY_GRANTED_LIST, alreadyGrantedPermissions);
            bundle.putSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_REQUIRED_FLAG_LIST, arrayList);
            bundle.putSerializable(SFMiYa.EXTRA_PERMISSION_CONSENT_META_RATIONALE, str);
            bundle.putSerializable("vertical", verticalName);
            bundle.putSerializable("screenName", screenName);
            bundle.putSerializable(SFMiYa.KEY_EVENT_NAME, str2);
            bundle.putSerializable(SFMiYa.KEY_PERMISSION_ENABLE_DIALOG, Boolean.valueOf(z10));
            PermissionConsentDialog permissionConsentDialog2 = (PermissionConsentDialog) aXYSYCVY().get();
            if (permissionConsentDialog2 != null) {
                permissionConsentDialog2.setArguments(bundle);
            }
            PermissionConsentDialogBase.Companion mY3jR2 = PermissionConsentDialogBase.INSTANCE;
            if (mY3jR2.eLbhX59K() || activity.getSupportFragmentManager().tV9jQB5() || activity.isFinishing()) {
                handler.onCancelled();
                return;
            }
            try {
                PermissionConsentDialog permissionConsentDialog3 = (PermissionConsentDialog) aXYSYCVY().get();
                if (permissionConsentDialog3 != null) {
                    permissionConsentDialog3.show(activity.getSupportFragmentManager(), Reflection.getOrCreateKotlinClass(PermissionConsentDialog.class).getSimpleName());
                }
                mY3jR2.ivfTYNl(true);
            } catch (IllegalStateException e10) {
                if (!Intrinsics.areEqual(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e10;
                }
                if (FtRxP0tp.eLbhX59K() != null) {
                    FtRxP0tp.eLbhX59K().oZ7qYn(activity, e10.getMessage(), permissionsList, screenName, verticalName);
                }
                handler.onCancelled();
            }
        }

        public Companion() {
        }
    }

    @Override // com.paytm.utility.permission.PermissionConsentDialogBase
    public int rVUZ0kT() {
        return B7egvu.permission_concent_bottomsheet_dialog;
    }
}
