package com.paytm.android.pd.tomobile.fragments;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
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
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import p497q7.Db8eU7XV;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p497q7.VX4rr;
import p562sd.HicDZW;
import p760z3.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0091\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001E\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010 \u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010\u001fJ)\u0010$\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u000fH\u0016¢\u0006\u0004\b'\u0010\u0005J!\u0010+\u001a\u00020\u000f2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000f0(¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J#\u00103\u001a\u00020\u000f2\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u0002010\u0016\"\u000201H\u0007¢\u0006\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R6\u0010?\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001c0;j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u001c`<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010D\u001a\u0012\u0012\u0004\u0012\u00020\u00060@j\b\u0012\u0004\u0012\u00020\u0006`A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/paytm/android/pd/tomobile/fragments/BaseFragment;", "Lsd/HicDZW;", "Lcom/paytm/android/pd/tomobile/AAnYcst;", "", "<init>", "()V", "", "permission", "", "wPmIc", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "lF33E", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "", "onAttach", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Ljava/lang/Runnable;", CJRConstants.KEY_ACTION_GET, "oBgel", "(Ljava/lang/String;Ljava/lang/Runnable;)V", "tGEOvI2", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onStart", "onStop", "Lkotlin/Function1;", "Landroid/app/Activity;", "callback", "dxmdhl6", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "fNlKEW8", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/view/View;", SFAsyncDataSourceManager.DESTINATION_VIEWS, "k1LND7E1", "([Landroid/view/View;)V", "njNibPNp", "I", "KEY_PERMISSION_REQUEST_CODE", "vo5p9AUA", "Landroid/content/Context;", "mCtx", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "gmzPK", "Ljava/util/HashMap;", "permissionMap", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "zYD7SXW6", "Ljava/util/HashSet;", "sessionTimeOutRequests", "com/paytm/android/pd/tomobile/fragments/BaseFragment$reloginReceiver$1", "xINpNt2d", "Lcom/paytm/android/pd/tomobile/fragments/BaseFragment$reloginReceiver$1;", "reloginReceiver", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseFragment extends HicDZW implements com.paytm.android.pd.tomobile.AAnYcst {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Context mCtx;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int KEY_PERMISSION_REQUEST_CODE = 5000;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public HashMap permissionMap = new HashMap();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public HashSet sessionTimeOutRequests = new HashSet();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public BaseFragment$reloginReceiver$1 reloginReceiver = new BroadcastReceiver() { // from class: com.paytm.android.pd.tomobile.fragments.BaseFragment$reloginReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.AXWzg4r {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (i11 > 10 || i11 < -10) {
                Lx1jI.mO2eijT(BaseFragment.this.getActivity());
            }
        }
    }

    public static final boolean mEx3H(View view, MotionEvent motionEvent) {
        if ((motionEvent == null || motionEvent.getAction() != 1) && ((motionEvent == null || motionEvent.getAction() != 0) && (motionEvent == null || motionEvent.getAction() != 2))) {
            return false;
        }
        com.paytm.android.pd.tomobile.HicDZW hicDZW = com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a;
        Intrinsics.checkNotNull(view);
        hicDZW.q1ORKN(view);
        view.clearFocus();
        return false;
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

    public final void dxmdhl6(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !isAdded()) {
            return;
        }
        callback.invoke(activity);
    }

    public final void fNlKEW8(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(new MY3jR());
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        Context context = this.mCtx;
        return context == null ? super.getContext() : context;
    }

    public final void k1LND7E1(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.paytm.android.pd.tomobile.fragments.MY3jR
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return BaseFragment.mEx3H(view2, motionEvent);
                }
            });
        }
    }

    public final String lF33E(String permission, Context context) {
        if (StringsKt.equals(permission, "android.permission.CAMERA", true)) {
            String string = context.getString(VI3TfJlk.pd_camera);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (StringsKt.equals(permission, "android.permission.READ_EXTERNAL_STORAGE", true)) {
            String string2 = context.getString(VI3TfJlk.pd_external_storage);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(VI3TfJlk.pd_msg_this);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public void oBgel(String permission, Runnable get) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Context context = getContext();
        if (context != null) {
            oXxpXY(context, context.getString(VI3TfJlk.pd_need_permissions), context.getString(Db8eU7XV.msg_permission, lF33E(permission, context)), context.getString(Db8eU7XV.go_to_settings), new DialogInterface.OnClickListener() { // from class: com.paytm.android.pd.tomobile.fragments.AAnYcst
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    BaseFragment.zECWbFJ(this.njNibPNp, dialogInterface, i10);
                }
            });
        }
    }

    public void oXxpXY(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
        com.paytm.android.pd.tomobile.AAnYcst.MY3jR.aXYSYCVY(this, context, str, str2, str3, onClickListener);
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
            if (wPmIc(str)) {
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

    public final boolean wPmIc(String permission) {
        if (!VX4rr.dUI84()) {
            return true;
        }
        Context context = getContext();
        return context != null && fc6oya3h.RFQ3AA8.eszJ2B0a(context, permission) == 0;
    }
}
