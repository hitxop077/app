package net.one97.paytm.phoenix.provider;

import android.content.Context;
import kotlin.Metadata;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JI\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000eH&¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixPermissionProvider;", "", "requestPermission", "", "context", "Landroid/content/Context;", "permissions", "", "", "isMandatory", "", "screenName", TxnTagBottomSheetV3.EVENT_CATEGORY, "permissionCallback", "Lnet/one97/paytm/phoenix/provider/PhoenixPermissionCallback;", "(Landroid/content/Context;[Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lnet/one97/paytm/phoenix/provider/PhoenixPermissionCallback;)V", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixPermissionProvider {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void requestPermission$default(PhoenixPermissionProvider phoenixPermissionProvider, Context context, String[] strArr, boolean z10, String str, String str2, PhoenixPermissionCallback phoenixPermissionCallback, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestPermission");
            }
            if ((i10 & 4) != 0) {
                z10 = false;
            }
            phoenixPermissionProvider.requestPermission(context, strArr, z10, str, str2, phoenixPermissionCallback);
        }
    }

    void requestPermission(Context context, String[] permissions, boolean isMandatory, String screenName, String eventCategory, PhoenixPermissionCallback permissionCallback);
}
