package jcwfs78;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class KPH7ZX6 extends Fragment implements JQAVH {
    public static final WeakHashMap vo5p9AUA = new WeakHashMap();
    public final PxxW8Q1 njNibPNp = new PxxW8Q1();

    public static KPH7ZX6 ekiPo(FragmentActivity fragmentActivity) {
        KPH7ZX6 kph7zx6;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        WeakHashMap weakHashMap = vo5p9AUA;
        WeakReference weakReference = (WeakReference) weakHashMap.get(fragmentActivity);
        if (weakReference != null && (kph7zx6 = (KPH7ZX6) weakReference.get()) != null) {
            return kph7zx6;
        }
        try {
            KPH7ZX6 kph7zx7 = (KPH7ZX6) supportFragmentManager.iQPti("SLifecycleFragmentImpl");
            if (kph7zx7 == null || kph7zx7.isRemoving()) {
                kph7zx7 = new KPH7ZX6();
                supportFragmentManager.rtsRj().ivfTYNl(kph7zx7, "SLifecycleFragmentImpl").qLLw0g();
            }
            weakHashMap.put(fragmentActivity, new WeakReference(kph7zx7));
            return kph7zx7;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.njNibPNp.zPJpxWz(str, fileDescriptor, printWriter, strArr);
    }

    @Override // jcwfs78.JQAVH
    public final HicDZW oZuW0(String str, Class cls) {
        return this.njNibPNp.eszJ2B0a(str, cls);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.njNibPNp.osx7Pl0E(i10, i11, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.njNibPNp.eLbhX59K(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.njNibPNp.rjljd6i();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.njNibPNp.ivfTYNl();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.njNibPNp.dUI84(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.njNibPNp.zDWsfFRp();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.njNibPNp.oZ7qYn();
    }

    @Override // jcwfs78.JQAVH
    public final void tsE7SX(String str, HicDZW hicDZW) {
        this.njNibPNp.aXYSYCVY(str, hicDZW);
    }

    @Override // jcwfs78.JQAVH
    public final Activity ywA25jds() {
        return getActivity();
    }
}
