package net.one97.paytm.permission;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.paytm.utility.permission.JQAVH;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.PermissionRequest;
import net.one97.paytm.deeplink.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/permission/TransparentPermissionRequestActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/paytm/utility/permission/JQAVH;", "nimiGA", "()Lcom/paytm/utility/permission/JQAVH;", "Lnet/one97/paytm/deeplink/PermissionRequest;", "kbvYIwF", "()Lnet/one97/paytm/deeplink/PermissionRequest;", "", "", "permissions", "", "z4RQA", "([Ljava/lang/String;)Z", "njNibPNp", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransparentPermissionRequestActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: net.one97.paytm.permission.TransparentPermissionRequestActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, PermissionRequest permissionRequest) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(permissionRequest, "permissionRequest");
            Intent intent = new Intent(context, (Class<?>) TransparentPermissionRequestActivity.class);
            intent.putExtra("key_permission_request", permissionRequest);
            intent.setFlags(872415232);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public final PermissionRequest kbvYIwF() {
        return (PermissionRequest) getIntent().getParcelableExtra("key_permission_request");
    }

    public final JQAVH nimiGA() {
        return new AAnYcst();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PermissionRequest permissionRequestKbvYIwF = kbvYIwF();
        if (permissionRequestKbvYIwF == null) {
            finish();
        } else if (z4RQA(permissionRequestKbvYIwF.getPermissions())) {
            finish();
        } else {
            ROakya.eszJ2B0a.zDWsfFRp(this, permissionRequestKbvYIwF, nimiGA());
        }
    }

    public final boolean z4RQA(String[] permissions) {
        for (String str : permissions) {
            if (checkSelfPermission(str) != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends JQAVH {
        public AAnYcst() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onCancelled() {
            super.onCancelled();
            TransparentPermissionRequestActivity.this.finish();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDialogDestroyed() {
            super.onDialogDestroyed();
            TransparentPermissionRequestActivity.this.finish();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDialogDismissed() {
            super.onDialogDismissed();
            TransparentPermissionRequestActivity.this.finish();
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList arrayList) {
        }
    }
}
