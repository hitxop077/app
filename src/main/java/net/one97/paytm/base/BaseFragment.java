package net.one97.paytm.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scannpay.R;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001C\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0014\u0010\u0013J/\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b!\u0010 J)\u0010%\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u000fH\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u000fH\u0016¢\u0006\u0004\b(\u0010\u0005J#\u0010,\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010\u00062\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020\u000f2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u000f0.¢\u0006\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R6\u0010=\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001d09j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001d`:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R&\u0010B\u001a\u0012\u0012\u0004\u0012\u00020\u00060>j\b\u0012\u0004\u0012\u00020\u0006`?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lnet/one97/paytm/base/BaseFragment;", "Lsd/HicDZW;", "Lnet/one97/paytm/base/XbU7b;", "Lnet/one97/paytm/base/MY3jR;", "<init>", "()V", "", "permission", "", "mEx3H", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "fNlKEW8", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "", "onAttach", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "catQJwg", "", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Ljava/lang/Runnable;", CJRConstants.KEY_ACTION_GET, "oBgel", "(Ljava/lang/String;Ljava/lang/Runnable;)V", "tGEOvI2", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onStart", "onStop", Item.KEY_TAG, "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "lF33E", "(Ljava/lang/String;Landroid/os/Bundle;)V", "Lkotlin/Function1;", "Landroid/app/Activity;", "callback", "wPmIc", "(Lkotlin/jvm/functions/Function1;)V", "njNibPNp", "I", "KEY_PERMISSION_REQUEST_CODE", "vo5p9AUA", "Landroid/content/Context;", "mCtx", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "gmzPK", "Ljava/util/HashMap;", "permissionMap", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "zYD7SXW6", "Ljava/util/HashSet;", "sessionTimeOutRequests", "net/one97/paytm/base/BaseFragment$reloginReceiver$1", "xINpNt2d", "Lnet/one97/paytm/base/BaseFragment$reloginReceiver$1;", "reloginReceiver", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseFragment extends p562sd.HicDZW implements XbU7b, MY3jR {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Context mCtx;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int KEY_PERMISSION_REQUEST_CODE = 5000;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public HashMap permissionMap = new HashMap();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public HashSet sessionTimeOutRequests = new HashSet();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public BaseFragment$reloginReceiver$1 reloginReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.base.BaseFragment$reloginReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                this.eszJ2B0a.lF33E(intent.getStringExtra(ScanNPayPaymentsConstants.KEY_RELOGIN_TAG), intent.getBundleExtra("extra_data"));
            }
        }
    };

    private final String fNlKEW8(String permission, Context context) {
        if (StringsKt.equals(permission, "android.permission.CAMERA", true)) {
            String string = context.getString(R.string.camera);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (StringsKt.equals(permission, "android.permission.READ_EXTERNAL_STORAGE", true)) {
            String string2 = context.getString(R.string.external_storage);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(R.string.msg_this);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    private final boolean mEx3H(String permission) {
        if (!VX4rr.dUI84()) {
            return true;
        }
        Context context = getContext();
        return context != null && fc6oya3h.RFQ3AA8.eszJ2B0a(context, permission) == 0;
    }

    public static final void zECWbFJ(BaseFragment baseFragment, DialogInterface dialogInterface, int i10) {
        if (baseFragment.isAdded()) {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            FragmentActivity activity = baseFragment.getActivity();
            intent.setData(Uri.fromParts(SFMiYa.KEY_PACKAGE, activity != null ? activity.getPackageName() : null, null));
            baseFragment.startActivityForResult(intent, baseFragment.KEY_PERMISSION_REQUEST_CODE);
            if (dialogInterface != null) {
                dialogInterface.dismiss();
            }
        }
    }

    public final Context catQJwg() {
        Context context = this.mCtx;
        if (context == null) {
            context = super.getContext();
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    public void dxmdhl6(String str, String str2, String str3, String str4, Context context, String str5) {
        MY3jR.C1594MY3jR.eLbhX59K(this, str, str2, str3, str4, context, str5);
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        Context context = this.mCtx;
        return context == null ? super.getContext() : context;
    }

    public void k1LND7E1(LottieAnimationView lottieAnimationView) {
        XbU7b.MY3jR.aXYSYCVY(this, lottieAnimationView);
    }

    public void oBgel(String permission, Runnable get) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Context context = getContext();
        if (context != null) {
            oXxpXY(context, context.getString(R.string.need_permissions), context.getString(R.string.msg_permission, fNlKEW8(permission, context)), context.getString(R.string.go_to_settings), new DialogInterface.OnClickListener() { // from class: net.one97.paytm.base.RFQ3AA8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    BaseFragment.zECWbFJ(this.njNibPNp, dialogInterface, i10);
                }
            });
        }
    }

    public void oXxpXY(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
        XbU7b.MY3jR.zDWsfFRp(this, context, str, str2, str3, onClickListener);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != this.KEY_PERMISSION_REQUEST_CODE) {
            super.onActivityResult(requestCode, resultCode, data);
            return;
        }
        Set<String> setKeySet = this.permissionMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            Intrinsics.checkNotNull(str);
            if (mEx3H(str)) {
                Runnable runnable = (Runnable) this.permissionMap.get(str);
                if (runnable != null) {
                    runnable.run();
                }
                this.permissionMap.remove(str);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCtx = context;
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (requestCode == this.KEY_PERMISSION_REQUEST_CODE) {
            int length = permissions.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                String str = permissions[i10];
                int i12 = i11 + 1;
                if (this.permissionMap.containsKey(str)) {
                    if (grantResults[i11] == 0) {
                        Runnable runnable = (Runnable) this.permissionMap.get(str);
                        if (runnable != null) {
                            runnable.run();
                        }
                        this.permissionMap.remove(str);
                    } else {
                        FragmentActivity activity = getActivity();
                        if (activity != null && !activity.isFinishing()) {
                            if (ypmo8tp.AAnYcst.eTQUrp(activity, str)) {
                                tGEOvI2(str, (Runnable) this.permissionMap.get(str));
                            } else {
                                oBgel(str, (Runnable) this.permissionMap.get(str));
                            }
                        }
                    }
                }
                i10++;
                i11 = i12;
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        Context context = getContext();
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context).eLbhX59K(this.reloginReceiver, new IntentFilter(ScanNPayPaymentsConstants.ACTION_RELOGIN_BROADCAST));
        }
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Context context = getContext();
        if (context != null) {
            aedbszp.MY3jR.aXYSYCVY(context).osx7Pl0E(this.reloginReceiver);
        }
    }

    public void tGEOvI2(String permission, Runnable get) {
        Intrinsics.checkNotNullParameter(permission, "permission");
    }

    public final void wPmIc(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !isAdded()) {
            return;
        }
        callback.invoke(activity);
    }

    public void lF33E(String tag, Bundle bundle) {
    }
}
