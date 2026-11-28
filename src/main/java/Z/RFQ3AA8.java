package Z;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.util.JQAVH;
import com.google.firebase.perf.util.W7Cnq5;
import java.util.WeakHashMap;
import p123e0.XbU7b;
import p276j0.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 extends FragmentManager.Bv3FS {
    public static final p094d0.MY3jR osx7Pl0E = p094d0.MY3jR.ivfTYNl();
    public final com.google.firebase.perf.util.MY3jR aXYSYCVY;
    public final Lx1jI eLbhX59K;
    public final WeakHashMap eszJ2B0a = new WeakHashMap();
    public final LNd998w ivfTYNl;
    public final MY3jR zDWsfFRp;

    public RFQ3AA8(com.google.firebase.perf.util.MY3jR mY3jR, Lx1jI lx1jI, MY3jR mY3jR2, LNd998w lNd998w) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = lx1jI;
        this.zDWsfFRp = mY3jR2;
        this.ivfTYNl = lNd998w;
    }

    public String eszJ2B0a(Fragment fragment) {
        return "_st_" + fragment.getClass().getSimpleName();
    }

    @Override // androidx.fragment.app.FragmentManager.Bv3FS
    public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentPaused(fragmentManager, fragment);
        p094d0.MY3jR mY3jR = osx7Pl0E;
        mY3jR.aXYSYCVY("FragmentMonitor %s.onFragmentPaused ", fragment.getClass().getSimpleName());
        if (!this.eszJ2B0a.containsKey(fragment)) {
            mY3jR.qLLw0g("FragmentMonitor: missed a fragment trace from %s", fragment.getClass().getSimpleName());
            return;
        }
        Trace trace = (Trace) this.eszJ2B0a.get(fragment);
        this.eszJ2B0a.remove(fragment);
        W7Cnq5 w7Cnq5Osx7Pl0E = this.ivfTYNl.osx7Pl0E(fragment);
        if (!w7Cnq5Osx7Pl0E.zDWsfFRp()) {
            mY3jR.qLLw0g("onFragmentPaused: recorder failed to trace %s", fragment.getClass().getSimpleName());
        } else {
            JQAVH.eszJ2B0a(trace, (XbU7b.MY3jR) w7Cnq5Osx7Pl0E.eLbhX59K());
            trace.stop();
        }
    }

    @Override // androidx.fragment.app.FragmentManager.Bv3FS
    public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        super.onFragmentResumed(fragmentManager, fragment);
        osx7Pl0E.aXYSYCVY("FragmentMonitor %s.onFragmentResumed", fragment.getClass().getSimpleName());
        Trace trace = new Trace(eszJ2B0a(fragment), this.eLbhX59K, this.aXYSYCVY, this.zDWsfFRp);
        trace.start();
        trace.putAttribute("Parent_fragment", fragment.getParentFragment() == null ? "No parent" : fragment.getParentFragment().getClass().getSimpleName());
        if (fragment.getActivity() != null) {
            trace.putAttribute("Hosting_activity", fragment.getActivity().getClass().getSimpleName());
        }
        this.eszJ2B0a.put(fragment, trace);
        this.ivfTYNl.zDWsfFRp(fragment);
    }
}
