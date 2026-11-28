package ypmo8tp;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst extends fc6oya3h.RFQ3AA8 {

    /* JADX INFO: renamed from: ypmo8tp.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2366AAnYcst {
        public static void aXYSYCVY(Activity activity, String[] strArr, int i10) {
            activity.requestPermissions(strArr, i10);
        }

        public static boolean eLbhX59K(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }

        public static void eszJ2B0a(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public static boolean eszJ2B0a(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static void aXYSYCVY(Activity activity) {
            activity.postponeEnterTransition();
        }

        public static void eLbhX59K(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        public static void eszJ2B0a(Activity activity) {
            activity.finishAfterTransition();
        }

        public static void ivfTYNl(Activity activity) {
            activity.startPostponedEnterTransition();
        }

        public static void zDWsfFRp(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        void validateRequestPermissionsRequestCode(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public static boolean eszJ2B0a(Activity activity, String str) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class XbU7b extends SharedElementCallback {
        public final ItX6BnZf eszJ2B0a;

        public XbU7b(ItX6BnZf itX6BnZf) {
            this.eszJ2B0a = itX6BnZf;
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.eszJ2B0a.aXYSYCVY(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.eszJ2B0a.eLbhX59K(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List list, Map map) {
            this.eszJ2B0a.zDWsfFRp(list, map);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List list) {
            this.eszJ2B0a.ivfTYNl(list);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List list, List list2, List list3) {
            this.eszJ2B0a.osx7Pl0E(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List list, List list2, List list3) {
            this.eszJ2B0a.dUI84(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementsArrived(List list, List list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.eszJ2B0a.oZ7qYn(list, list2, new ItX6BnZf.MY3jR() { // from class: ypmo8tp.RFQ3AA8
                @Override // ypmo8tp.ItX6BnZf.MY3jR
                public final void eszJ2B0a() {
                    AAnYcst.C2366AAnYcst.eszJ2B0a(onSharedElementsReadyListener);
                }
            });
        }
    }

    public static void bsO5Vo(Activity activity) {
        MY3jR.aXYSYCVY(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c1pvtY(Activity activity, String[] strArr, int i10) {
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (TextUtils.isEmpty(strArr[i11])) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i11], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i11));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i12 = 0;
            for (int i13 = 0; i13 < strArr.length; i13++) {
                if (!hashSet.contains(Integer.valueOf(i13))) {
                    strArr2[i12] = strArr[i13];
                    i12++;
                }
            }
        }
        if (activity instanceof N1vNRFSd) {
            ((N1vNRFSd) activity).validateRequestPermissionsRequestCode(i10);
        }
        C2366AAnYcst.aXYSYCVY(activity, strArr, i10);
    }

    public static void eImdmIyv(Activity activity, ItX6BnZf itX6BnZf) {
        MY3jR.eLbhX59K(activity, itX6BnZf != null ? new XbU7b(itX6BnZf) : null);
    }

    public static boolean eTQUrp(Activity activity, String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i10 >= 32) {
            return LNd998w.eszJ2B0a(activity, str);
        }
        return i10 == 31 ? RFQ3AA8.eszJ2B0a(activity, str) : C2366AAnYcst.eLbhX59K(activity, str);
    }

    public static void jdF33N(Activity activity) {
        MY3jR.ivfTYNl(activity);
    }

    public static void mK94T(Activity activity, ItX6BnZf itX6BnZf) {
        MY3jR.zDWsfFRp(activity, itX6BnZf != null ? new XbU7b(itX6BnZf) : null);
    }

    public static void n84TFkA9(Activity activity) {
        MY3jR.eszJ2B0a(activity);
    }

    public static void nyeBEo(Activity activity, Intent intent, int i10, Bundle bundle) {
        activity.startActivityForResult(intent, i10, bundle);
    }

    public static void oyaOvpOs(Activity activity) {
        activity.finishAffinity();
    }

    public static /* synthetic */ void rtsRj(Activity activity) {
        if (activity.isFinishing() || ypmo8tp.XbU7b.rjljd6i(activity)) {
            return;
        }
        activity.recreate();
    }

    public static void sMxPLer(final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: ypmo8tp.MY3jR
                @Override // java.lang.Runnable
                public final void run() {
                    AAnYcst.rtsRj(activity);
                }
            });
        }
    }

    public static void wtGiK9b(Activity activity, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        activity.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }
}
