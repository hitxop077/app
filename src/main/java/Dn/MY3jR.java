package Dn;

import Ac.HicDZW;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements XR9Xco {
    public static final C0032MY3jR zYD7SXW6 = new C0032MY3jR(null);
    public final ContentObserver gmzPK;
    public WeakReference njNibPNp;
    public AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onScreenCaptureDetectionError();

        void onScreenCaptured(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContentObserver {
        public String eszJ2B0a;

        public LNd998w(Handler handler) {
            super(handler);
            this.eszJ2B0a = "";
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10, Uri uri) {
            super.onChange(z10, uri);
            if (this.eszJ2B0a.length() != 0 && StringsKt.contains$default((CharSequence) String.valueOf(uri), (CharSequence) this.eszJ2B0a, false, 2, (Object) null)) {
                return;
            }
            this.eszJ2B0a = String.valueOf(uri);
            if (uri != null) {
                MY3jR.this.osx7Pl0E(uri);
            }
        }
    }

    /* JADX INFO: renamed from: Dn.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0032MY3jR {
        public /* synthetic */ C0032MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0032MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[VI3TfJlk.MY3jR.values().length];
            try {
                iArr[VI3TfJlk.MY3jR.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VI3TfJlk.MY3jR.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public MY3jR(FragmentActivity activity, AAnYcst listener, VI3TfJlk lifecycle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        lifecycle.eszJ2B0a(this);
        this.njNibPNp = new WeakReference(activity);
        this.vo5p9AUA = listener;
        this.gmzPK = new LNd998w(new Handler(Looper.getMainLooper()));
    }

    public final boolean aXYSYCVY() {
        FragmentActivity fragmentActivity;
        WeakReference weakReference = this.njNibPNp;
        if (weakReference != null && (fragmentActivity = (FragmentActivity) weakReference.get()) != null) {
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(fragmentActivity, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                return true;
            }
        }
        return false;
    }

    public final void dUI84() {
        WeakReference weakReference;
        FragmentActivity fragmentActivity;
        ContentResolver contentResolver;
        if (!aXYSYCVY() || (weakReference = this.njNibPNp) == null || (fragmentActivity = (FragmentActivity) weakReference.get()) == null || (contentResolver = fragmentActivity.getContentResolver()) == null) {
            return;
        }
        contentResolver.registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.gmzPK);
    }

    public final void eLbhX59K(Uri uri) {
        FragmentActivity fragmentActivity;
        ContentResolver contentResolver;
        Cursor cursorQuery;
        AAnYcst aAnYcst;
        try {
            String[] strArr = {"_data"};
            WeakReference weakReference = this.njNibPNp;
            if (weakReference == null || (fragmentActivity = (FragmentActivity) weakReference.get()) == null || (contentResolver = fragmentActivity.getContentResolver()) == null || (cursorQuery = contentResolver.query(uri, strArr, null, null, null)) == null) {
                return;
            }
            try {
                int columnIndex = cursorQuery.getColumnIndex("_data");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndex);
                    Intrinsics.checkNotNull(string);
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (StringsKt.contains((CharSequence) lowerCase, (CharSequence) "screenshot", true) && (aAnYcst = this.vo5p9AUA) != null) {
                        String string2 = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        aAnYcst.onScreenCaptured(string2);
                    }
                }
                cursorQuery.close();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorQuery, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            AAnYcst aAnYcst2 = this.vo5p9AUA;
            if (aAnYcst2 != null) {
                aAnYcst2.onScreenCaptureDetectionError();
            }
        }
    }

    public final void oZ7qYn() {
        FragmentActivity fragmentActivity;
        ContentResolver contentResolver;
        WeakReference weakReference = this.njNibPNp;
        if (weakReference == null || (fragmentActivity = (FragmentActivity) weakReference.get()) == null || (contentResolver = fragmentActivity.getContentResolver()) == null) {
            return;
        }
        contentResolver.unregisterContentObserver(this.gmzPK);
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(RkdvoZ source, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i10 = RFQ3AA8.eszJ2B0a[event.ordinal()];
        if (i10 == 1) {
            dUI84();
        } else {
            if (i10 != 2) {
                return;
            }
            oZ7qYn();
        }
    }

    public final void osx7Pl0E(Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            zDWsfFRp(uri);
        } else {
            eLbhX59K(uri);
        }
    }

    public final void zDWsfFRp(Uri uri) {
        FragmentActivity fragmentActivity;
        ContentResolver contentResolver;
        Cursor cursorQuery;
        AAnYcst aAnYcst;
        try {
            String[] strArr = {"_display_name", "relative_path"};
            WeakReference weakReference = this.njNibPNp;
            if (weakReference == null || (fragmentActivity = (FragmentActivity) weakReference.get()) == null || (contentResolver = fragmentActivity.getContentResolver()) == null || (cursorQuery = contentResolver.query(uri, strArr, null, null, null)) == null) {
                return;
            }
            try {
                int columnIndex = cursorQuery.getColumnIndex("relative_path");
                int columnIndex2 = cursorQuery.getColumnIndex("_display_name");
                while (cursorQuery.moveToNext()) {
                    String string = cursorQuery.getString(columnIndex2);
                    String string2 = cursorQuery.getString(columnIndex);
                    Intrinsics.checkNotNull(string);
                    Locale locale = Locale.ROOT;
                    String lowerCase = string.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    boolean zContains = StringsKt.contains((CharSequence) lowerCase, (CharSequence) "screenshot", true);
                    Intrinsics.checkNotNull(string2);
                    String lowerCase2 = string2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if ((zContains | StringsKt.contains((CharSequence) lowerCase2, (CharSequence) "screenshot", true)) && (aAnYcst = this.vo5p9AUA) != null) {
                        String string3 = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                        aAnYcst.onScreenCaptured(string3);
                    }
                }
                cursorQuery.close();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorQuery, th2);
                    throw th3;
                }
            }
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            AAnYcst aAnYcst2 = this.vo5p9AUA;
            if (aAnYcst2 != null) {
                aAnYcst2.onScreenCaptureDetectionError();
            }
        }
    }
}
