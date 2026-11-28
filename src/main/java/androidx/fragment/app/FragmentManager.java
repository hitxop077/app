package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.VaiTyLF;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentManager {
    public static boolean gOqrBax = true;
    public static boolean yiLiUsMh;
    public ArrayList aNB31q;
    public boolean aXYSYCVY;
    public XR9Xco c1pvtY;
    public boolean d3penA;
    public androidx.activity.EY5bX dUI84;
    public AXWzg4r eImdmIyv;
    public Fragment eTQUrp;
    public by9d0b1.AAnYcst egsKh;
    public boolean f4bPf;
    public ArrayList fIz14cTt;
    public by9d0b1.AAnYcst fk0tr;
    public ArrayList ivfTYNl;
    public FragmentManagerViewModel m7KrVcu;
    public Fragment mK94T;
    public boolean myMyVU;
    public djvjw.RFQ3AA8.C1318RFQ3AA8 rrOpSI;
    public ArrayList sVizei;
    public boolean sgXstV;
    public boolean ydGaB1bU;
    public by9d0b1.AAnYcst z3luKc;
    public final ArrayList eszJ2B0a = new ArrayList();
    public final QChIE25g eLbhX59K = new QChIE25g();
    public ArrayList zDWsfFRp = new ArrayList();
    public final LksRT6 osx7Pl0E = new LksRT6(this);
    public androidx.fragment.app.MY3jR oZ7qYn = null;
    public boolean rjljd6i = false;
    public final androidx.activity.ZKBAd zPJpxWz = new AAnYcst(false);
    public final AtomicInteger qLLw0g = new AtomicInteger();
    public final Map q1ORKN = Collections.synchronizedMap(new HashMap());
    public final Map uTIfLNK0 = Collections.synchronizedMap(new HashMap());
    public final Map uYRSwDm = Collections.synchronizedMap(new HashMap());
    public ArrayList yxejkub = new ArrayList();
    public final RkdvoZ mTWLV = new RkdvoZ(this);
    public final CopyOnWriteArrayList rJCQt16 = new CopyOnWriteArrayList();
    public final wodoxfe.MY3jR jAM6dcNA = new wodoxfe.MY3jR() { // from class: androidx.fragment.app.IMpOqqn
        @Override // wodoxfe.MY3jR
        public final void accept(Object obj) {
            FragmentManager.osx7Pl0E(this.eszJ2B0a, (Configuration) obj);
        }
    };
    public final wodoxfe.MY3jR rtsRj = new wodoxfe.MY3jR() { // from class: androidx.fragment.app.PGzD6265
        @Override // wodoxfe.MY3jR
        public final void accept(Object obj) {
            FragmentManager.eszJ2B0a(this.eszJ2B0a, (Integer) obj);
        }
    };
    public final wodoxfe.MY3jR oyaOvpOs = new wodoxfe.MY3jR() { // from class: androidx.fragment.app.AliKj1I
        @Override // wodoxfe.MY3jR
        public final void accept(Object obj) {
            FragmentManager.ivfTYNl(this.eszJ2B0a, (ypmo8tp.VI3TfJlk) obj);
        }
    };
    public final wodoxfe.MY3jR n84TFkA9 = new wodoxfe.MY3jR() { // from class: androidx.fragment.app.ItX6BnZf
        @Override // wodoxfe.MY3jR
        public final void accept(Object obj) {
            FragmentManager.zDWsfFRp(this.eszJ2B0a, (ypmo8tp.IMpOqqn) obj);
        }
    };
    public final androidx.core.view.AliKj1I bsO5Vo = new RFQ3AA8();
    public int sMxPLer = -1;
    public Jg4Z0Io9 nyeBEo = null;
    public Jg4Z0Io9 wtGiK9b = new LNd998w();
    public ZQB7k jdF33N = null;
    public ZQB7k gA0EO = new N1vNRFSd();
    public ArrayDeque ceTXybVl = new ArrayDeque();
    public Runnable hOK23P5 = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class AAnYcst extends androidx.activity.ZKBAd {
        public AAnYcst(boolean z10) {
            super(z10);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackCancelled() {
            if (FragmentManager.sxIF4R1(3)) {
                boolean z10 = FragmentManager.yiLiUsMh;
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.gOqrBax) {
                FragmentManager.this.oyaOvpOs();
            }
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            if (FragmentManager.sxIF4R1(3)) {
                boolean z10 = FragmentManager.yiLiUsMh;
                Objects.toString(FragmentManager.this);
            }
            FragmentManager.this.pwNLHN6();
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackProgressed(androidx.activity.AAnYcst aAnYcst) {
            if (FragmentManager.sxIF4R1(2)) {
                boolean z10 = FragmentManager.yiLiUsMh;
                Objects.toString(FragmentManager.this);
            }
            FragmentManager fragmentManager = FragmentManager.this;
            if (fragmentManager.oZ7qYn != null) {
                Iterator it2 = fragmentManager.nyeBEo(new ArrayList(Collections.singletonList(FragmentManager.this.oZ7qYn)), 0, 1).iterator();
                while (it2.hasNext()) {
                    ((ZTkvew3) it2.next()).eTQUrp(aAnYcst);
                }
                Iterator it3 = FragmentManager.this.yxejkub.iterator();
                while (it3.hasNext()) {
                    ((SFMiYa) it3.next()).onBackStackChangeProgressed(aAnYcst);
                }
            }
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackStarted(androidx.activity.AAnYcst aAnYcst) {
            if (FragmentManager.sxIF4R1(3)) {
                boolean z10 = FragmentManager.yiLiUsMh;
                Objects.toString(FragmentManager.this);
            }
            if (FragmentManager.gOqrBax) {
                FragmentManager.this.pXVfQS();
                FragmentManager.this.tF6en9aP();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class GU39Hcg implements Qq2TyU2J {
        public final /* synthetic */ Fragment njNibPNp;

        public GU39Hcg(Fragment fragment) {
            this.njNibPNp = fragment;
        }

        @Override // androidx.fragment.app.Qq2TyU2J
        public void eszJ2B0a(FragmentManager fragmentManager, Fragment fragment) {
            this.njNibPNp.onAttachFragment(fragment);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class Gyx10a implements U080F {
        public Gyx10a() {
        }

        @Override // androidx.fragment.app.FragmentManager.U080F
        public boolean eszJ2B0a(ArrayList arrayList, ArrayList arrayList2) {
            boolean zYRR2N = FragmentManager.this.yRR2N(arrayList, arrayList2);
            if (!FragmentManager.this.yxejkub.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = ((Boolean) arrayList2.get(arrayList.size() - 1)).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.addAll(FragmentManager.this.asrpyB((androidx.fragment.app.MY3jR) it2.next()));
                }
                for (SFMiYa sFMiYa : FragmentManager.this.yxejkub) {
                    Iterator it3 = linkedHashSet.iterator();
                    while (it3.hasNext()) {
                        sFMiYa.onBackStackChangeStarted((Fragment) it3.next(), zBooleanValue);
                    }
                }
            }
            return zYRR2N;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class HicDZW implements by9d0b1.MY3jR {
        public HicDZW() {
        }

        @Override // by9d0b1.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.ceTXybVl.pollLast();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.njNibPNp;
            int i10 = launchedFragmentInfo.vo5p9AUA;
            Fragment fragmentRjljd6i = FragmentManager.this.eLbhX59K.rjljd6i(str);
            if (fragmentRjljd6i == null) {
                return;
            }
            fragmentRjljd6i.onActivityResult(i10, activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), activityResult.getData());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class JQAVH implements by9d0b1.MY3jR {
        public JQAVH() {
        }

        @Override // by9d0b1.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(ActivityResult activityResult) {
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.ceTXybVl.pollFirst();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.njNibPNp;
            int i10 = launchedFragmentInfo.vo5p9AUA;
            Fragment fragmentRjljd6i = FragmentManager.this.eLbhX59K.rjljd6i(str);
            if (fragmentRjljd6i == null) {
                return;
            }
            fragmentRjljd6i.onActivityResult(i10, activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), activityResult.getData());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class LNd998w extends Jg4Z0Io9 {
        public LNd998w() {
        }

        @Override // androidx.fragment.app.Jg4Z0Io9
        public Fragment eszJ2B0a(ClassLoader classLoader, String str) {
            return FragmentManager.this.gGesuy64().aXYSYCVY(FragmentManager.this.gGesuy64().osx7Pl0E(), str, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class Lx1jI extends bvyou.MY3jR {
        @Override // bvyou.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public ActivityResult eLbhX59K(int i10, Intent intent) {
            return new ActivityResult(i10, intent);
        }

        @Override // bvyou.MY3jR
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public Intent eszJ2B0a(Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentEszJ2B0a = intentSenderRequest.getFillInIntent();
            if (intentEszJ2B0a != null && (bundleExtra = intentEszJ2B0a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentEszJ2B0a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentEszJ2B0a.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    intentSenderRequest = new IntentSenderRequest.MY3jR(intentSenderRequest.getIntentSender()).aXYSYCVY(null).eLbhX59K(intentSenderRequest.getFlagsValues(), intentSenderRequest.getFlagsMask()).eszJ2B0a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
            if (FragmentManager.sxIF4R1(2)) {
                intent.toString();
            }
            return intent;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR implements by9d0b1.MY3jR {
        public MY3jR() {
        }

        @Override // by9d0b1.MY3jR
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo launchedFragmentInfo = (LaunchedFragmentInfo) FragmentManager.this.ceTXybVl.pollFirst();
            if (launchedFragmentInfo == null) {
                toString();
                return;
            }
            String str = launchedFragmentInfo.njNibPNp;
            int i11 = launchedFragmentInfo.vo5p9AUA;
            Fragment fragmentRjljd6i = FragmentManager.this.eLbhX59K.rjljd6i(str);
            if (fragmentRjljd6i == null) {
                return;
            }
            fragmentRjljd6i.onRequestPermissionsResult(i11, strArr, iArr);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class N1vNRFSd implements ZQB7k {
        public N1vNRFSd() {
        }

        @Override // androidx.fragment.app.ZQB7k
        public ZTkvew3 eszJ2B0a(ViewGroup viewGroup) {
            return new androidx.fragment.app.LNd998w(viewGroup);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class NUIvmoc implements U080F {
        public final String eszJ2B0a;

        public NUIvmoc(String str) {
            this.eszJ2B0a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.U080F
        public boolean eszJ2B0a(ArrayList arrayList, ArrayList arrayList2) {
            return FragmentManager.this.jAMNa31d(arrayList, arrayList2, this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class O5Z56VT6 implements U080F {
        public final String eszJ2B0a;

        public O5Z56VT6(String str) {
            this.eszJ2B0a = str;
        }

        @Override // androidx.fragment.app.FragmentManager.U080F
        public boolean eszJ2B0a(ArrayList arrayList, ArrayList arrayList2) {
            return FragmentManager.this.hdY4U1I(arrayList, arrayList2, this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class RFQ3AA8 implements androidx.core.view.AliKj1I {
        public RFQ3AA8() {
        }

        @Override // androidx.core.view.AliKj1I
        public void aXYSYCVY(Menu menu) {
            FragmentManager.this.m7KrVcu(menu);
        }

        @Override // androidx.core.view.AliKj1I
        public void eLbhX59K(Menu menu) {
            FragmentManager.this.gOqrBax(menu);
        }

        @Override // androidx.core.view.AliKj1I
        public void eszJ2B0a(Menu menu, MenuInflater menuInflater) {
            FragmentManager.this.d3penA(menu, menuInflater);
        }

        @Override // androidx.core.view.AliKj1I
        public boolean zDWsfFRp(MenuItem menuItem) {
            return FragmentManager.this.sVizei(menuItem);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface U080F {
        boolean eszJ2B0a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class VI3TfJlk implements U080F {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;

        public VI3TfJlk(String str, int i10, int i11) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }

        @Override // androidx.fragment.app.FragmentManager.U080F
        public boolean eszJ2B0a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = FragmentManager.this.eTQUrp;
            if (fragment == null || this.aXYSYCVY >= 0 || this.eszJ2B0a != null || !fragment.getChildFragmentManager().k3b39g5()) {
                return FragmentManager.this.iqeJCB(arrayList, arrayList2, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class VVpVRy implements RNKsLmd {
        public final RNKsLmd aXYSYCVY;
        public final androidx.lifecycle.XR9Xco eLbhX59K;
        public final androidx.lifecycle.VI3TfJlk eszJ2B0a;

        public VVpVRy(androidx.lifecycle.VI3TfJlk vI3TfJlk, RNKsLmd rNKsLmd, androidx.lifecycle.XR9Xco xR9Xco) {
            this.eszJ2B0a = vI3TfJlk;
            this.aXYSYCVY = rNKsLmd;
            this.eLbhX59K = xR9Xco;
        }

        public boolean aXYSYCVY(androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
            return this.eszJ2B0a.aXYSYCVY().isAtLeast(aAnYcst);
        }

        public void eLbhX59K() {
            this.eszJ2B0a.zDWsfFRp(this.eLbhX59K);
        }

        @Override // androidx.fragment.app.RNKsLmd
        public void eszJ2B0a(String str, Bundle bundle) {
            this.aXYSYCVY.eszJ2B0a(str, bundle);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class W7Cnq5 implements androidx.lifecycle.XR9Xco {
        public final /* synthetic */ androidx.lifecycle.VI3TfJlk gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ RNKsLmd vo5p9AUA;

        public W7Cnq5(String str, RNKsLmd rNKsLmd, androidx.lifecycle.VI3TfJlk vI3TfJlk) {
            this.njNibPNp = str;
            this.vo5p9AUA = rNKsLmd;
            this.gmzPK = vI3TfJlk;
        }

        @Override // androidx.lifecycle.XR9Xco
        public void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
            Bundle bundle;
            if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_START && (bundle = (Bundle) FragmentManager.this.uTIfLNK0.get(this.njNibPNp)) != null) {
                this.vo5p9AUA.eszJ2B0a(this.njNibPNp, bundle);
                FragmentManager.this.eImdmIyv(this.njNibPNp);
            }
            if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
                this.gmzPK.zDWsfFRp(this);
                FragmentManager.this.uYRSwDm.remove(this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class XbU7b implements Runnable {
        public XbU7b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentManager.this.oFBLnx7(true);
        }
    }

    public static /* synthetic */ void eLbhX59K(FragmentManager fragmentManager) {
        Iterator it2 = fragmentManager.yxejkub.iterator();
        while (it2.hasNext()) {
            ((SFMiYa) it2.next()).onBackStackChangeCancelled();
        }
    }

    public static /* synthetic */ void eszJ2B0a(FragmentManager fragmentManager, Integer num) {
        if (fragmentManager.elpzZmY() && num.intValue() == 80) {
            fragmentManager.sgXstV(false);
        }
    }

    public static int hykDcAq(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    public static /* synthetic */ void ivfTYNl(FragmentManager fragmentManager, ypmo8tp.VI3TfJlk vI3TfJlk) {
        if (fragmentManager.elpzZmY()) {
            fragmentManager.ydGaB1bU(vI3TfJlk.eszJ2B0a(), false);
        }
    }

    public static Fragment oZuW0(View view) {
        Object tag = view.getTag(nzq191.AAnYcst.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static /* synthetic */ void osx7Pl0E(FragmentManager fragmentManager, Configuration configuration) {
        if (fragmentManager.elpzZmY()) {
            fragmentManager.z3luKc(configuration, false);
        }
    }

    public static FragmentManager pGHyP(View view) {
        FragmentActivity fragmentActivity;
        Fragment fragmentZgyCN88q = zgyCN88q(view);
        if (fragmentZgyCN88q != null) {
            if (fragmentZgyCN88q.isAdded()) {
                return fragmentZgyCN88q.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentZgyCN88q + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                fragmentActivity = null;
                break;
            }
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    public static void supclA(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        while (i10 < i11) {
            androidx.fragment.app.MY3jR mY3jR = (androidx.fragment.app.MY3jR) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                mY3jR.jdF33N(-1);
                mY3jR.d3penA();
            } else {
                mY3jR.jdF33N(1);
                mY3jR.ceTXybVl();
            }
            i10++;
        }
    }

    public static boolean sxIF4R1(int i10) {
        return yiLiUsMh || Log.isLoggable("FragmentManager", i10);
    }

    public static /* synthetic */ void zDWsfFRp(FragmentManager fragmentManager, ypmo8tp.IMpOqqn iMpOqqn) {
        if (fragmentManager.elpzZmY()) {
            fragmentManager.yiLiUsMh(iMpOqqn.eszJ2B0a(), false);
        }
    }

    public static Fragment zgyCN88q(View view) {
        while (view != null) {
            Fragment fragmentOZuW0 = oZuW0(view);
            if (fragmentOZuW0 != null) {
                return fragmentOZuW0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    public AXWzg4r aB0u11() {
        return this.eImdmIyv;
    }

    public void aNB31q(Fragment fragment) {
        Iterator it2 = this.rJCQt16.iterator();
        while (it2.hasNext()) {
            ((Qq2TyU2J) it2.next()).eszJ2B0a(this, fragment);
        }
    }

    public final int ajI4U(String str, int i10, boolean z10) {
        if (this.zDWsfFRp.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.zDWsfFRp.size() - 1;
        }
        int size = this.zDWsfFRp.size() - 1;
        while (size >= 0) {
            androidx.fragment.app.MY3jR mY3jR = (androidx.fragment.app.MY3jR) this.zDWsfFRp.get(size);
            if ((str != null && str.equals(mY3jR.myMyVU())) || (i10 >= 0 && i10 == mY3jR.bsO5Vo)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.zDWsfFRp.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            androidx.fragment.app.MY3jR mY3jR2 = (androidx.fragment.app.MY3jR) this.zDWsfFRp.get(size - 1);
            if ((str == null || !str.equals(mY3jR2.myMyVU())) && (i10 < 0 || i10 != mY3jR2.bsO5Vo)) {
                break;
            }
            size--;
        }
        return size;
    }

    public void akPTh9t() {
        this.myMyVU = true;
        this.m7KrVcu.p5ixf7A(true);
        wZvYQ(4);
    }

    public Set asrpyB(androidx.fragment.app.MY3jR mY3jR) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < mY3jR.eLbhX59K.size(); i10++) {
            Fragment fragment = ((UvR31Td.MY3jR) mY3jR.eLbhX59K.get(i10)).aXYSYCVY;
            if (fragment != null && mY3jR.rjljd6i) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public final void ax4dV() {
        Iterator it2 = eTQUrp().iterator();
        while (it2.hasNext()) {
            ((ZTkvew3) it2.next()).jAM6dcNA();
        }
    }

    public djvjw.RFQ3AA8.C1318RFQ3AA8 bJd1xA() {
        return this.rrOpSI;
    }

    public void bYzRfh() {
        if (this.c1pvtY == null) {
            return;
        }
        this.f4bPf = false;
        this.myMyVU = false;
        this.m7KrVcu.p5ixf7A(false);
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public void baBvqf(U080F u080f, boolean z10) {
        if (!z10) {
            if (this.c1pvtY == null) {
                if (!this.sgXstV) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            bsO5Vo();
        }
        synchronized (this.eszJ2B0a) {
            try {
                if (this.c1pvtY == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.eszJ2B0a.add(u080f);
                    wsnPLH();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void bbHLTg0() {
        synchronized (this.eszJ2B0a) {
            try {
                if (!this.eszJ2B0a.isEmpty()) {
                    this.zPJpxWz.setEnabled(true);
                    if (sxIF4R1(3)) {
                        toString();
                    }
                } else {
                    boolean z10 = cNOKsX() > 0 && k85yoboL(this.mK94T);
                    if (sxIF4R1(3)) {
                        toString();
                    }
                    this.zPJpxWz.setEnabled(z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void bsO5Vo() {
        if (ixFdeR()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    public void bzHsCEa() {
        bbHLTg0();
        rrOpSI(this.eTQUrp);
    }

    public final void c1pvtY() {
        boolean zVZ7b2;
        XR9Xco xR9Xco = this.c1pvtY;
        if (xR9Xco instanceof VaiTyLF) {
            zVZ7b2 = this.eLbhX59K.mTWLV().vZ7b2();
        } else {
            zVZ7b2 = xR9Xco.osx7Pl0E() instanceof Activity ? !((Activity) this.c1pvtY.osx7Pl0E()).isChangingConfigurations() : true;
        }
        if (zVZ7b2) {
            Iterator it2 = this.q1ORKN.values().iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((BackStackState) it2.next()).njNibPNp.iterator();
                while (it3.hasNext()) {
                    this.eLbhX59K.mTWLV().wsnPLH((String) it3.next(), false);
                }
            }
        }
    }

    public int cNOKsX() {
        return this.zDWsfFRp.size() + (this.oZ7qYn != null ? 1 : 0);
    }

    public ZQB7k cSo0B() {
        ZQB7k zQB7k = this.jdF33N;
        if (zQB7k != null) {
            return zQB7k;
        }
        Fragment fragment = this.mK94T;
        return fragment != null ? fragment.mFragmentManager.cSo0B() : this.gA0EO;
    }

    public void ceTXybVl() {
        this.f4bPf = false;
        this.myMyVU = false;
        this.m7KrVcu.p5ixf7A(false);
        wZvYQ(1);
    }

    public final void cn2fu(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        boolean z10 = ((androidx.fragment.app.MY3jR) arrayList.get(i10)).jAM6dcNA;
        ArrayList arrayList3 = this.sVizei;
        if (arrayList3 == null) {
            this.sVizei = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.sVizei.addAll(this.eLbhX59K.yxejkub());
        Fragment fragmentO2Yc6s8 = o2Yc6s8();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            androidx.fragment.app.MY3jR mY3jR = (androidx.fragment.app.MY3jR) arrayList.get(i12);
            fragmentO2Yc6s8 = !((Boolean) arrayList2.get(i12)).booleanValue() ? mY3jR.f4bPf(this.sVizei, fragmentO2Yc6s8) : mY3jR.ydGaB1bU(this.sVizei, fragmentO2Yc6s8);
            z11 = z11 || mY3jR.rjljd6i;
        }
        this.sVizei.clear();
        if (!z10 && this.sMxPLer >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator it2 = ((androidx.fragment.app.MY3jR) arrayList.get(i13)).eLbhX59K.iterator();
                while (it2.hasNext()) {
                    Fragment fragment = ((UvR31Td.MY3jR) it2.next()).aXYSYCVY;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.eLbhX59K.jAM6dcNA(wtGiK9b(fragment));
                    }
                }
            }
        }
        supclA(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i11 - 1)).booleanValue();
        if (z11 && !this.yxejkub.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                linkedHashSet.addAll(asrpyB((androidx.fragment.app.MY3jR) it3.next()));
            }
            if (this.oZ7qYn == null) {
                for (SFMiYa sFMiYa : this.yxejkub) {
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        sFMiYa.onBackStackChangeStarted((Fragment) it4.next(), zBooleanValue);
                    }
                }
                for (SFMiYa sFMiYa2 : this.yxejkub) {
                    Iterator it5 = linkedHashSet.iterator();
                    while (it5.hasNext()) {
                        sFMiYa2.onBackStackChangeCommitted((Fragment) it5.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i14 = i10; i14 < i11; i14++) {
            androidx.fragment.app.MY3jR mY3jR2 = (androidx.fragment.app.MY3jR) arrayList.get(i14);
            if (zBooleanValue) {
                for (int size = mY3jR2.eLbhX59K.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = ((UvR31Td.MY3jR) mY3jR2.eLbhX59K.get(size)).aXYSYCVY;
                    if (fragment2 != null) {
                        wtGiK9b(fragment2).uTIfLNK0();
                    }
                }
            } else {
                Iterator it6 = mY3jR2.eLbhX59K.iterator();
                while (it6.hasNext()) {
                    Fragment fragment3 = ((UvR31Td.MY3jR) it6.next()).aXYSYCVY;
                    if (fragment3 != null) {
                        wtGiK9b(fragment3).uTIfLNK0();
                    }
                }
            }
        }
        g6RGH0(this.sMxPLer, true);
        for (ZTkvew3 zTkvew3 : nyeBEo(arrayList, i10, i11)) {
            zTkvew3.jdF33N(zBooleanValue);
            zTkvew3.mK94T();
            zTkvew3.uYRSwDm();
        }
        while (i10 < i11) {
            androidx.fragment.app.MY3jR mY3jR3 = (androidx.fragment.app.MY3jR) arrayList.get(i10);
            if (((Boolean) arrayList2.get(i10)).booleanValue() && mY3jR3.bsO5Vo >= 0) {
                mY3jR3.bsO5Vo = -1;
            }
            mY3jR3.sgXstV();
            i10++;
        }
        if (z11) {
            dSqtT();
        }
    }

    public boolean d3penA(Menu menu, MenuInflater menuInflater) {
        if (this.sMxPLer < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z10 = false;
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null && jQ1un5PA(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z10 = true;
            }
        }
        if (this.ivfTYNl != null) {
            for (int i10 = 0; i10 < this.ivfTYNl.size(); i10++) {
                Fragment fragment2 = (Fragment) this.ivfTYNl.get(i10);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.ivfTYNl = arrayList;
        return z10;
    }

    public final void dSqtT() {
        for (int i10 = 0; i10 < this.yxejkub.size(); i10++) {
            ((SFMiYa) this.yxejkub.get(i10)).onBackStackChanged();
        }
    }

    public void dhljW(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.eLbhX59K.ivfTYNl(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.ivfTYNl;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = (Fragment) this.ivfTYNl.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        int size2 = this.zDWsfFRp.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size2; i11++) {
                androidx.fragment.app.MY3jR mY3jR = (androidx.fragment.app.MY3jR) this.zDWsfFRp.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(mY3jR.toString());
                mY3jR.z3luKc(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.qLLw0g.get());
        synchronized (this.eszJ2B0a) {
            try {
                int size3 = this.eszJ2B0a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        U080F u080f = (U080F) this.eszJ2B0a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(u080f);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.c1pvtY);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.eImdmIyv);
        if (this.mK94T != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mK94T);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.sMxPLer);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f4bPf);
        printWriter.print(" mStopped=");
        printWriter.print(this.myMyVU);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.sgXstV);
        if (this.d3penA) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.d3penA);
        }
    }

    public void e0iijGfH(I1KGSb0S i1KGSb0S) {
        Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
        if (fragmentQLLw0g.mDeferStart) {
            if (this.aXYSYCVY) {
                this.ydGaB1bU = true;
            } else {
                fragmentQLLw0g.mDeferStart = false;
                i1KGSb0S.uTIfLNK0();
            }
        }
    }

    public Fragment e13FQ6(String str) {
        return this.eLbhX59K.osx7Pl0E(str);
    }

    public final void eImdmIyv(String str) {
        this.uTIfLNK0.remove(str);
        sxIF4R1(2);
    }

    public void eS7gMnr(Fragment fragment) {
        if (sxIF4R1(2)) {
            Objects.toString(fragment);
            int i10 = fragment.mBackStackNesting;
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.eLbhX59K.n84TFkA9(fragment);
        if (hFmLjv(fragment)) {
            this.d3penA = true;
        }
        fragment.mRemoving = true;
        vZ7b2(fragment);
    }

    public final Set eTQUrp() {
        HashSet hashSet = new HashSet();
        Iterator it2 = this.eLbhX59K.qLLw0g().iterator();
        while (it2.hasNext()) {
            ViewGroup viewGroup = ((I1KGSb0S) it2.next()).qLLw0g().mContainer;
            if (viewGroup != null) {
                hashSet.add(ZTkvew3.bsO5Vo(viewGroup, cSo0B()));
            }
        }
        return hashSet;
    }

    public boolean egsKh(MenuItem menuItem) {
        if (this.sMxPLer < 1) {
            return false;
        }
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final boolean elpzZmY() {
        Fragment fragment = this.mK94T;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.mK94T.getParentFragmentManager().elpzZmY();
    }

    public void f4bPf() {
        this.sgXstV = true;
        oFBLnx7(true);
        pXVfQS();
        c1pvtY();
        wZvYQ(-1);
        Object obj = this.c1pvtY;
        if (obj instanceof fc6oya3h.XbU7b) {
            ((fc6oya3h.XbU7b) obj).removeOnTrimMemoryListener(this.rtsRj);
        }
        Object obj2 = this.c1pvtY;
        if (obj2 instanceof fc6oya3h.N1vNRFSd) {
            ((fc6oya3h.N1vNRFSd) obj2).removeOnConfigurationChangedListener(this.jAM6dcNA);
        }
        Object obj3 = this.c1pvtY;
        if (obj3 instanceof ypmo8tp.XR9Xco) {
            ((ypmo8tp.XR9Xco) obj3).removeOnMultiWindowModeChangedListener(this.oyaOvpOs);
        }
        Object obj4 = this.c1pvtY;
        if (obj4 instanceof ypmo8tp.H8UuVVi) {
            ((ypmo8tp.H8UuVVi) obj4).removeOnPictureInPictureModeChangedListener(this.n84TFkA9);
        }
        Object obj5 = this.c1pvtY;
        if ((obj5 instanceof androidx.core.view.H8UuVVi) && this.mK94T == null) {
            ((androidx.core.view.H8UuVVi) obj5).removeMenuProvider(this.bsO5Vo);
        }
        this.c1pvtY = null;
        this.eImdmIyv = null;
        this.mK94T = null;
        if (this.dUI84 != null) {
            this.zPJpxWz.remove();
            this.dUI84 = null;
        }
        by9d0b1.AAnYcst aAnYcst = this.fk0tr;
        if (aAnYcst != null) {
            aAnYcst.zDWsfFRp();
            this.z3luKc.zDWsfFRp();
            this.egsKh.zDWsfFRp();
        }
    }

    public final void fDw2PHn(FragmentContainerView fragmentContainerView) {
        View view;
        for (I1KGSb0S i1KGSb0S : this.eLbhX59K.qLLw0g()) {
            Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
            if (fragmentQLLw0g.mContainerId == fragmentContainerView.getId() && (view = fragmentQLLw0g.mView) != null && view.getParent() == null) {
                fragmentQLLw0g.mContainer = fragmentContainerView;
                i1KGSb0S.aXYSYCVY();
                i1KGSb0S.uTIfLNK0();
            }
        }
    }

    public void fIz14cTt() {
        for (Fragment fragment : this.eLbhX59K.q1ORKN()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.fIz14cTt();
            }
        }
    }

    public void fJF5ikJ() {
        baBvqf(new VI3TfJlk(null, -1, 0), false);
    }

    public void fk0tr() {
        this.f4bPf = false;
        this.myMyVU = false;
        this.m7KrVcu.p5ixf7A(false);
        wZvYQ(0);
    }

    public void g6RGH0(int i10, boolean z10) {
        XR9Xco xR9Xco;
        if (this.c1pvtY == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.sMxPLer) {
            this.sMxPLer = i10;
            this.eLbhX59K.oyaOvpOs();
            p5ixf7A();
            if (this.d3penA && (xR9Xco = this.c1pvtY) != null && this.sMxPLer == 7) {
                xR9Xco.mTWLV();
                this.d3penA = false;
            }
        }
    }

    public void gA0EO() {
        this.f4bPf = false;
        this.myMyVU = false;
        this.m7KrVcu.p5ixf7A(false);
        wZvYQ(4);
    }

    public XR9Xco gGesuy64() {
        return this.c1pvtY;
    }

    public boolean gOqrBax(Menu menu) {
        boolean z10 = false;
        if (this.sMxPLer < 1) {
            return false;
        }
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null && jQ1un5PA(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    public void gbFHS2(U080F u080f, boolean z10) {
        if (z10 && (this.c1pvtY == null || this.sgXstV)) {
            return;
        }
        zlPyDfl(z10);
        androidx.fragment.app.MY3jR mY3jR = this.oZ7qYn;
        boolean z11 = false;
        if (mY3jR != null) {
            mY3jR.n84TFkA9 = false;
            mY3jR.gA0EO();
            if (sxIF4R1(3)) {
                Objects.toString(this.oZ7qYn);
                Objects.toString(u080f);
            }
            this.oZ7qYn.fk0tr(false, false);
            boolean zEszJ2B0a = this.oZ7qYn.eszJ2B0a(this.aNB31q, this.fIz14cTt);
            Iterator it2 = this.oZ7qYn.eLbhX59K.iterator();
            while (it2.hasNext()) {
                Fragment fragment = ((UvR31Td.MY3jR) it2.next()).aXYSYCVY;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.oZ7qYn = null;
            z11 = zEszJ2B0a;
        }
        boolean zEszJ2B0a2 = u080f.eszJ2B0a(this.aNB31q, this.fIz14cTt);
        if (z11 || zEszJ2B0a2) {
            this.aXYSYCVY = true;
            try {
                pCNha(this.aNB31q, this.fIz14cTt);
                sMxPLer();
            } catch (Throwable th2) {
                sMxPLer();
                throw th2;
            }
        }
        bbHLTg0();
        htsFy();
        this.eLbhX59K.aXYSYCVY();
    }

    public void h50zL1N(Fragment fragment) {
        if (sxIF4R1(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        vZ7b2(fragment);
    }

    public final boolean hFmLjv(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.n84TFkA9();
    }

    public void hOK23P5() {
        wZvYQ(5);
    }

    public boolean hdY4U1I(ArrayList arrayList, ArrayList arrayList2, String str) {
        int i10;
        int iAjI4U = ajI4U(str, -1, true);
        if (iAjI4U < 0) {
            return false;
        }
        for (int i11 = iAjI4U; i11 < this.zDWsfFRp.size(); i11++) {
            androidx.fragment.app.MY3jR mY3jR = (androidx.fragment.app.MY3jR) this.zDWsfFRp.get(i11);
            if (!mY3jR.jAM6dcNA) {
                pYrsb(new IllegalArgumentException("saveBackStack(\"" + str + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + mY3jR + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i12 = iAjI4U; i12 < this.zDWsfFRp.size(); i12++) {
            androidx.fragment.app.MY3jR mY3jR2 = (androidx.fragment.app.MY3jR) this.zDWsfFRp.get(i12);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            for (UvR31Td.MY3jR mY3jR3 : mY3jR2.eLbhX59K) {
                Fragment fragment = mY3jR3.aXYSYCVY;
                if (fragment != null) {
                    if (!mY3jR3.eLbhX59K || (i10 = mY3jR3.eszJ2B0a) == 1 || i10 == 2 || i10 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i13 = mY3jR3.eszJ2B0a;
                    if (i13 == 1 || i13 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("saveBackStack(\"");
                sb2.append(str);
                sb2.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                sb2.append(hashSet2.size() == 1 ? " " + hashSet2.iterator().next() : "s " + hashSet2);
                sb2.append(" in ");
                sb2.append(mY3jR2);
                sb2.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                pYrsb(new IllegalArgumentException(sb2.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("saveBackStack(\"");
                sb3.append(str);
                sb3.append("\") must not contain retained fragments. Found ");
                sb3.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb3.append("fragment ");
                sb3.append(fragment2);
                pYrsb(new IllegalArgumentException(sb3.toString()));
            }
            for (Fragment fragment3 : fragment2.mChildFragmentManager.pIeOLUO0()) {
                if (fragment3 != null) {
                    arrayDeque.addLast(fragment3);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Fragment) it2.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.zDWsfFRp.size() - iAjI4U);
        for (int i14 = iAjI4U; i14 < this.zDWsfFRp.size(); i14++) {
            arrayList4.add(null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        for (int size = this.zDWsfFRp.size() - 1; size >= iAjI4U; size--) {
            androidx.fragment.app.MY3jR mY3jR4 = (androidx.fragment.app.MY3jR) this.zDWsfFRp.remove(size);
            androidx.fragment.app.MY3jR mY3jR5 = new androidx.fragment.app.MY3jR(mY3jR4);
            mY3jR5.gA0EO();
            arrayList4.set(size - iAjI4U, new BackStackRecordState(mY3jR5));
            mY3jR4.sMxPLer = true;
            arrayList.add(mY3jR4);
            arrayList2.add(Boolean.TRUE);
        }
        this.q1ORKN.put(str, backStackState);
        return true;
    }

    public void hk3cm(Fragment fragment) {
        if (sxIF4R1(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final void htsFy() {
        if (this.ydGaB1bU) {
            this.ydGaB1bU = false;
            p5ixf7A();
        }
    }

    public void i8UtiT(Fragment fragment) {
        if (fragment == null || (fragment.equals(e13FQ6(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.eTQUrp;
            this.eTQUrp = fragment;
            rrOpSI(fragment2);
            rrOpSI(this.eTQUrp);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public void iH2Sq1o7(Parcelable parcelable) {
        I1KGSb0S i1KGSb0S;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.c1pvtY.osx7Pl0E().getClassLoader());
                this.uTIfLNK0.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.c1pvtY.osx7Pl0E().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.eLbhX59K.c1pvtY(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
        if (fragmentManagerState == null) {
            return;
        }
        this.eLbhX59K.bsO5Vo();
        Iterator it2 = fragmentManagerState.njNibPNp.iterator();
        while (it2.hasNext()) {
            Bundle bundleNyeBEo = this.eLbhX59K.nyeBEo((String) it2.next(), null);
            if (bundleNyeBEo != null) {
                Fragment fragmentPRC4y = this.m7KrVcu.pRC4y(((FragmentState) bundleNyeBEo.getParcelable("state")).vo5p9AUA);
                if (fragmentPRC4y != null) {
                    if (sxIF4R1(2)) {
                        fragmentPRC4y.toString();
                    }
                    i1KGSb0S = new I1KGSb0S(this.mTWLV, this.eLbhX59K, fragmentPRC4y, bundleNyeBEo);
                } else {
                    i1KGSb0S = new I1KGSb0S(this.mTWLV, this.eLbhX59K, this.c1pvtY.osx7Pl0E().getClassLoader(), nZaGFW(), bundleNyeBEo);
                }
                Fragment fragmentQLLw0g = i1KGSb0S.qLLw0g();
                fragmentQLLw0g.mSavedFragmentState = bundleNyeBEo;
                fragmentQLLw0g.mFragmentManager = this;
                if (sxIF4R1(2)) {
                    fragmentQLLw0g.toString();
                }
                i1KGSb0S.yxejkub(this.c1pvtY.osx7Pl0E().getClassLoader());
                this.eLbhX59K.jAM6dcNA(i1KGSb0S);
                i1KGSb0S.oyaOvpOs(this.sMxPLer);
            }
        }
        for (Fragment fragment : this.m7KrVcu.vY04b()) {
            if (!this.eLbhX59K.eLbhX59K(fragment.mWho)) {
                if (sxIF4R1(2)) {
                    fragment.toString();
                    Objects.toString(fragmentManagerState.njNibPNp);
                }
                this.m7KrVcu.hk3cm(fragment);
                fragment.mFragmentManager = this;
                I1KGSb0S i1KGSb0S2 = new I1KGSb0S(this.mTWLV, this.eLbhX59K, fragment);
                i1KGSb0S2.oyaOvpOs(1);
                i1KGSb0S2.uTIfLNK0();
                fragment.mRemoving = true;
                i1KGSb0S2.uTIfLNK0();
            }
        }
        this.eLbhX59K.sMxPLer(fragmentManagerState.vo5p9AUA);
        if (fragmentManagerState.gmzPK != null) {
            this.zDWsfFRp = new ArrayList(fragmentManagerState.gmzPK.length);
            int i10 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.gmzPK;
                if (i10 >= backStackRecordStateArr.length) {
                    break;
                }
                androidx.fragment.app.MY3jR mY3jRAXYSYCVY = backStackRecordStateArr[i10].aXYSYCVY(this);
                if (sxIF4R1(2)) {
                    int i11 = mY3jRAXYSYCVY.bsO5Vo;
                    mY3jRAXYSYCVY.toString();
                    PrintWriter printWriter = new PrintWriter(new FsJiNjAN("FragmentManager"));
                    mY3jRAXYSYCVY.egsKh("  ", printWriter, false);
                    printWriter.close();
                }
                this.zDWsfFRp.add(mY3jRAXYSYCVY);
                i10++;
            }
        } else {
            this.zDWsfFRp = new ArrayList();
        }
        this.qLLw0g.set(fragmentManagerState.zYD7SXW6);
        String str3 = fragmentManagerState.xINpNt2d;
        if (str3 != null) {
            Fragment fragmentE13FQ6 = e13FQ6(str3);
            this.eTQUrp = fragmentE13FQ6;
            rrOpSI(fragmentE13FQ6);
        }
        ArrayList arrayList = fragmentManagerState.fdmP9GD;
        if (arrayList != null) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                this.q1ORKN.put((String) arrayList.get(i12), (BackStackState) fragmentManagerState.vskcqLTQ.get(i12));
            }
        }
        this.ceTXybVl = new ArrayDeque(fragmentManagerState.pz7TsV);
    }

    public boolean iQJlO(String str, int i10) {
        return pe41HzYS(str, -1, i10);
    }

    public Fragment iQPti(String str) {
        return this.eLbhX59K.oZ7qYn(str);
    }

    public boolean iqeJCB(ArrayList arrayList, ArrayList arrayList2, String str, int i10, int i11) {
        int iAjI4U = ajI4U(str, i10, (i11 & 1) != 0);
        if (iAjI4U < 0) {
            return false;
        }
        for (int size = this.zDWsfFRp.size() - 1; size >= iAjI4U; size--) {
            arrayList.add((androidx.fragment.app.MY3jR) this.zDWsfFRp.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public boolean ixFdeR() {
        return this.f4bPf || this.myMyVU;
    }

    public void jAM6dcNA(Fragment fragment) {
        if (sxIF4R1(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.eLbhX59K.eszJ2B0a(fragment);
            if (sxIF4R1(2)) {
                fragment.toString();
            }
            if (hFmLjv(fragment)) {
                this.d3penA = true;
            }
        }
    }

    public boolean jAMNa31d(ArrayList arrayList, ArrayList arrayList2, String str) {
        BackStackState backStackState = (BackStackState) this.q1ORKN.remove(str);
        if (backStackState == null) {
            return false;
        }
        HashMap map = new HashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            androidx.fragment.app.MY3jR mY3jR = (androidx.fragment.app.MY3jR) it2.next();
            if (mY3jR.sMxPLer) {
                Iterator it3 = mY3jR.eLbhX59K.iterator();
                while (it3.hasNext()) {
                    Fragment fragment = ((UvR31Td.MY3jR) it3.next()).aXYSYCVY;
                    if (fragment != null) {
                        map.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator it4 = backStackState.eszJ2B0a(this, map).iterator();
        while (true) {
            boolean z10 = false;
            while (it4.hasNext()) {
                if (((androidx.fragment.app.MY3jR) it4.next()).eszJ2B0a(arrayList, arrayList2) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    public void jNLC3lHE() {
        this.f4bPf = false;
        this.myMyVU = false;
        this.m7KrVcu.p5ixf7A(false);
        wZvYQ(7);
    }

    public boolean jQ1un5PA(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    public void jdF33N(Fragment fragment) {
        if (sxIF4R1(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (sxIF4R1(2)) {
                fragment.toString();
            }
            this.eLbhX59K.n84TFkA9(fragment);
            if (hFmLjv(fragment)) {
                this.d3penA = true;
            }
            vZ7b2(fragment);
        }
    }

    public LayoutInflater.Factory2 jwHWK() {
        return this.osx7Pl0E;
    }

    public final boolean k1RnCK1W(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.eszJ2B0a) {
            if (this.eszJ2B0a.isEmpty()) {
                return false;
            }
            try {
                int size = this.eszJ2B0a.size();
                boolean zEszJ2B0a = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zEszJ2B0a |= ((U080F) this.eszJ2B0a.get(i10)).eszJ2B0a(arrayList, arrayList2);
                }
                this.eszJ2B0a.clear();
                this.c1pvtY.oZ7qYn().removeCallbacks(this.hOK23P5);
                return zEszJ2B0a;
            } catch (Throwable th2) {
                this.eszJ2B0a.clear();
                this.c1pvtY.oZ7qYn().removeCallbacks(this.hOK23P5);
                throw th2;
            }
        }
    }

    public boolean k3b39g5() {
        return pe41HzYS(null, -1, 0);
    }

    public boolean k85yoboL(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.o2Yc6s8()) && k85yoboL(fragmentManager.mK94T);
    }

    public void kOOHmYh() {
        this.f4bPf = false;
        this.myMyVU = false;
        this.m7KrVcu.p5ixf7A(false);
        wZvYQ(5);
    }

    public Bundle ksKCnVS() {
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle = new Bundle();
        ax4dV();
        pXVfQS();
        oFBLnx7(true);
        this.f4bPf = true;
        this.m7KrVcu.p5ixf7A(true);
        ArrayList arrayListEImdmIyv = this.eLbhX59K.eImdmIyv();
        HashMap mapUTIfLNK0 = this.eLbhX59K.uTIfLNK0();
        if (mapUTIfLNK0.isEmpty()) {
            sxIF4R1(2);
            return bundle;
        }
        ArrayList arrayListMK94T = this.eLbhX59K.mK94T();
        int size = this.zDWsfFRp.size();
        if (size > 0) {
            backStackRecordStateArr = new BackStackRecordState[size];
            for (int i10 = 0; i10 < size; i10++) {
                backStackRecordStateArr[i10] = new BackStackRecordState((androidx.fragment.app.MY3jR) this.zDWsfFRp.get(i10));
                if (sxIF4R1(2)) {
                    Objects.toString(this.zDWsfFRp.get(i10));
                }
            }
        } else {
            backStackRecordStateArr = null;
        }
        FragmentManagerState fragmentManagerState = new FragmentManagerState();
        fragmentManagerState.njNibPNp = arrayListEImdmIyv;
        fragmentManagerState.vo5p9AUA = arrayListMK94T;
        fragmentManagerState.gmzPK = backStackRecordStateArr;
        fragmentManagerState.zYD7SXW6 = this.qLLw0g.get();
        Fragment fragment = this.eTQUrp;
        if (fragment != null) {
            fragmentManagerState.xINpNt2d = fragment.mWho;
        }
        fragmentManagerState.fdmP9GD.addAll(this.q1ORKN.keySet());
        fragmentManagerState.vskcqLTQ.addAll(this.q1ORKN.values());
        fragmentManagerState.pz7TsV = new ArrayList(this.ceTXybVl);
        bundle.putParcelable("state", fragmentManagerState);
        for (String str : this.uTIfLNK0.keySet()) {
            bundle.putBundle("result_" + str, (Bundle) this.uTIfLNK0.get(str));
        }
        for (String str2 : mapUTIfLNK0.keySet()) {
            bundle.putBundle("fragment_" + str2, (Bundle) mapUTIfLNK0.get(str2));
        }
        return bundle;
    }

    public void kuaYnerb(String str, int i10) {
        baBvqf(new VI3TfJlk(str, -1, i10), false);
    }

    public void leZeY(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            pYrsb(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    public void m7KrVcu(Menu menu) {
        if (this.sMxPLer < 1) {
            return;
        }
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void mK94T(String str) {
        VVpVRy vVpVRy = (VVpVRy) this.uYRSwDm.remove(str);
        if (vVpVRy != null) {
            vVpVRy.eLbhX59K();
        }
        sxIF4R1(2);
    }

    public int mTWLV() {
        return this.qLLw0g.getAndIncrement();
    }

    public void mdZSo(Fragment fragment, boolean z10) {
        ViewGroup viewGroupPv6OM = pv6OM(fragment);
        if (viewGroupPv6OM == null || !(viewGroupPv6OM instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupPv6OM).setDrawDisappearingViewsLast(!z10);
    }

    public void myMyVU() {
        wZvYQ(1);
    }

    public final void n40GqHTQ(String str, Bundle bundle) {
        VVpVRy vVpVRy = (VVpVRy) this.uYRSwDm.get(str);
        if (vVpVRy == null || !vVpVRy.aXYSYCVY(androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED)) {
            this.uTIfLNK0.put(str, bundle);
        } else {
            vVpVRy.eszJ2B0a(str, bundle);
        }
        if (sxIF4R1(2)) {
            Objects.toString(bundle);
        }
    }

    public boolean n84TFkA9() {
        boolean zHFmLjv = false;
        for (Fragment fragment : this.eLbhX59K.q1ORKN()) {
            if (fragment != null) {
                zHFmLjv = hFmLjv(fragment);
            }
            if (zHFmLjv) {
                return true;
            }
        }
        return false;
    }

    public void nCkWf(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (this.fk0tr == null) {
            this.c1pvtY.uYRSwDm(fragment, intent, i10, bundle);
            return;
        }
        this.ceTXybVl.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.fk0tr.aXYSYCVY(intent);
    }

    public Jg4Z0Io9 nZaGFW() {
        Jg4Z0Io9 jg4Z0Io9 = this.nyeBEo;
        if (jg4Z0Io9 != null) {
            return jg4Z0Io9;
        }
        Fragment fragment = this.mK94T;
        return fragment != null ? fragment.mFragmentManager.nZaGFW() : this.wtGiK9b;
    }

    public Set nyeBEo(ArrayList arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator it2 = ((androidx.fragment.app.MY3jR) arrayList.get(i10)).eLbhX59K.iterator();
            while (it2.hasNext()) {
                Fragment fragment = ((UvR31Td.MY3jR) it2.next()).aXYSYCVY;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(ZTkvew3.n84TFkA9(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    public Fragment o2Yc6s8() {
        return this.eTQUrp;
    }

    public boolean oFBLnx7(boolean z10) {
        androidx.fragment.app.MY3jR mY3jR;
        zlPyDfl(z10);
        boolean z11 = false;
        if (!this.rjljd6i && (mY3jR = this.oZ7qYn) != null) {
            mY3jR.n84TFkA9 = false;
            mY3jR.gA0EO();
            if (sxIF4R1(3)) {
                Objects.toString(this.oZ7qYn);
                Objects.toString(this.eszJ2B0a);
            }
            this.oZ7qYn.fk0tr(false, false);
            this.eszJ2B0a.add(0, this.oZ7qYn);
            Iterator it2 = this.oZ7qYn.eLbhX59K.iterator();
            while (it2.hasNext()) {
                Fragment fragment = ((UvR31Td.MY3jR) it2.next()).aXYSYCVY;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.oZ7qYn = null;
        }
        while (k1RnCK1W(this.aNB31q, this.fIz14cTt)) {
            z11 = true;
            this.aXYSYCVY = true;
            try {
                pCNha(this.aNB31q, this.fIz14cTt);
                sMxPLer();
            } catch (Throwable th2) {
                sMxPLer();
                throw th2;
            }
        }
        bbHLTg0();
        htsFy();
        this.eLbhX59K.aXYSYCVY();
        return z11;
    }

    public List oG3PNj() {
        return this.eLbhX59K.yxejkub();
    }

    public void oqgjooY() {
        wZvYQ(2);
    }

    public void owktvLvb(String str) {
        baBvqf(new NUIvmoc(str), false);
    }

    public void oyaOvpOs() {
        if (sxIF4R1(3)) {
            Objects.toString(this.oZ7qYn);
        }
        androidx.fragment.app.MY3jR mY3jR = this.oZ7qYn;
        if (mY3jR != null) {
            mY3jR.n84TFkA9 = false;
            mY3jR.gA0EO();
            this.oZ7qYn.bsO5Vo(true, new Runnable() { // from class: androidx.fragment.app.ZKBAd
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentManager.eLbhX59K(this.njNibPNp);
                }
            });
            this.oZ7qYn.zPJpxWz();
            this.rjljd6i = true;
            qCP0O();
            this.rjljd6i = false;
            this.oZ7qYn = null;
        }
    }

    public final void p5ixf7A() {
        Iterator it2 = this.eLbhX59K.qLLw0g().iterator();
        while (it2.hasNext()) {
            e0iijGfH((I1KGSb0S) it2.next());
        }
    }

    public final void pCNha(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!((androidx.fragment.app.MY3jR) arrayList.get(i10)).jAM6dcNA) {
                if (i11 != i10) {
                    cn2fu(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (((Boolean) arrayList2.get(i10)).booleanValue()) {
                    while (i11 < size && ((Boolean) arrayList2.get(i11)).booleanValue() && !((androidx.fragment.app.MY3jR) arrayList.get(i11)).jAM6dcNA) {
                        i11++;
                    }
                }
                cn2fu(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            cn2fu(arrayList, arrayList2, i11, size);
        }
    }

    public List pIeOLUO0() {
        return this.eLbhX59K.q1ORKN();
    }

    public void pRC4y(Jg4Z0Io9 jg4Z0Io9) {
        this.nyeBEo = jg4Z0Io9;
    }

    public final void pXVfQS() {
        Iterator it2 = eTQUrp().iterator();
        while (it2.hasNext()) {
            ((ZTkvew3) it2.next()).rJCQt16();
        }
    }

    public final void pYrsb(RuntimeException runtimeException) {
        runtimeException.getMessage();
        PrintWriter printWriter = new PrintWriter(new FsJiNjAN("FragmentManager"));
        XR9Xco xR9Xco = this.c1pvtY;
        try {
            if (xR9Xco != null) {
                xR9Xco.rjljd6i("  ", null, printWriter, new String[0]);
            } else {
                dhljW("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception unused) {
            throw runtimeException;
        }
    }

    public final boolean pe41HzYS(String str, int i10, int i11) {
        oFBLnx7(false);
        zlPyDfl(true);
        Fragment fragment = this.eTQUrp;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().k3b39g5()) {
            return true;
        }
        boolean zIqeJCB = iqeJCB(this.aNB31q, this.fIz14cTt, str, i10, i11);
        if (zIqeJCB) {
            this.aXYSYCVY = true;
            try {
                pCNha(this.aNB31q, this.fIz14cTt);
                sMxPLer();
            } catch (Throwable th2) {
                sMxPLer();
                throw th2;
            }
        }
        bbHLTg0();
        htsFy();
        this.eLbhX59K.aXYSYCVY();
        return zIqeJCB;
    }

    public Fragment pfHToxF() {
        return this.mK94T;
    }

    public boolean pjLCAo(int i10) {
        return this.sMxPLer >= i10;
    }

    public final ViewGroup pv6OM(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.eImdmIyv.zDWsfFRp()) {
            View viewELbhX59K = this.eImdmIyv.eLbhX59K(fragment.mContainerId);
            if (viewELbhX59K instanceof ViewGroup) {
                return (ViewGroup) viewELbhX59K;
            }
        }
        return null;
    }

    public void pwNLHN6() {
        this.rjljd6i = true;
        oFBLnx7(true);
        this.rjljd6i = false;
        if (!gOqrBax || this.oZ7qYn == null) {
            if (this.zPJpxWz.isEnabled()) {
                sxIF4R1(3);
                k3b39g5();
                return;
            } else {
                sxIF4R1(3);
                this.dUI84.q1ORKN();
                return;
            }
        }
        if (!this.yxejkub.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(asrpyB(this.oZ7qYn));
            for (SFMiYa sFMiYa : this.yxejkub) {
                Iterator it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    sFMiYa.onBackStackChangeCommitted((Fragment) it2.next(), true);
                }
            }
        }
        Iterator it3 = this.oZ7qYn.eLbhX59K.iterator();
        while (it3.hasNext()) {
            Fragment fragment = ((UvR31Td.MY3jR) it3.next()).aXYSYCVY;
            if (fragment != null) {
                fragment.mTransitioning = false;
            }
        }
        Iterator it4 = nyeBEo(new ArrayList(Collections.singletonList(this.oZ7qYn)), 0, 1).iterator();
        while (it4.hasNext()) {
            ((ZTkvew3) it4.next()).osx7Pl0E();
        }
        Iterator it5 = this.oZ7qYn.eLbhX59K.iterator();
        while (it5.hasNext()) {
            Fragment fragment2 = ((UvR31Td.MY3jR) it5.next()).aXYSYCVY;
            if (fragment2 != null && fragment2.mContainer == null) {
                wtGiK9b(fragment2).uTIfLNK0();
            }
        }
        this.oZ7qYn = null;
        bbHLTg0();
        if (sxIF4R1(3)) {
            this.zPJpxWz.isEnabled();
            toString();
        }
    }

    public I1KGSb0S q1ORKN(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            djvjw.RFQ3AA8.osx7Pl0E(fragment, str);
        }
        if (sxIF4R1(2)) {
            fragment.toString();
        }
        I1KGSb0S i1KGSb0SWtGiK9b = wtGiK9b(fragment);
        fragment.mFragmentManager = this;
        this.eLbhX59K.jAM6dcNA(i1KGSb0SWtGiK9b);
        if (!fragment.mDetached) {
            this.eLbhX59K.eszJ2B0a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (hFmLjv(fragment)) {
                this.d3penA = true;
            }
        }
        return i1KGSb0SWtGiK9b;
    }

    public boolean qCP0O() {
        boolean zOFBLnx7 = oFBLnx7(true);
        ax4dV();
        return zOFBLnx7;
    }

    public void qLLw0g(androidx.fragment.app.MY3jR mY3jR) {
        this.zDWsfFRp.add(mY3jR);
    }

    public void qTUhfZ(Bv3FS bv3FS, boolean z10) {
        this.mTWLV.yxejkub(bv3FS, z10);
    }

    public boolean r1Qlf(int i10, int i11) {
        if (i10 >= 0) {
            return pe41HzYS(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public RkdvoZ r5PETn() {
        return this.mTWLV;
    }

    public Fragment rCZ0V(String str) {
        return this.eLbhX59K.rjljd6i(str);
    }

    public PNhZ1c rD35B(Fragment fragment) {
        return this.m7KrVcu.i8UtiT(fragment);
    }

    public QChIE25g rE2D9ww() {
        return this.eLbhX59K;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void rJCQt16(XR9Xco xR9Xco, AXWzg4r aXWzg4r, Fragment fragment) {
        String str;
        if (this.c1pvtY != null) {
            throw new IllegalStateException("Already attached");
        }
        this.c1pvtY = xR9Xco;
        this.eImdmIyv = aXWzg4r;
        this.mK94T = fragment;
        if (fragment != null) {
            uTIfLNK0(new GU39Hcg(fragment));
        } else if (xR9Xco instanceof Qq2TyU2J) {
            uTIfLNK0((Qq2TyU2J) xR9Xco);
        }
        if (this.mK94T != null) {
            bbHLTg0();
        }
        if (xR9Xco instanceof androidx.activity.RNKsLmd) {
            androidx.activity.RNKsLmd rNKsLmd = (androidx.activity.RNKsLmd) xR9Xco;
            androidx.activity.EY5bX onBackPressedDispatcher = rNKsLmd.getOnBackPressedDispatcher();
            this.dUI84 = onBackPressedDispatcher;
            androidx.lifecycle.RkdvoZ rkdvoZ = rNKsLmd;
            if (fragment != null) {
                rkdvoZ = fragment;
            }
            onBackPressedDispatcher.rjljd6i(rkdvoZ, this.zPJpxWz);
        }
        if (fragment != null) {
            this.m7KrVcu = fragment.mFragmentManager.u4hrVG5i(fragment);
        } else if (xR9Xco instanceof VaiTyLF) {
            this.m7KrVcu = FragmentManagerViewModel.ueK9oLv(((VaiTyLF) xR9Xco).getViewModelStore());
        } else {
            this.m7KrVcu = new FragmentManagerViewModel(false);
        }
        this.m7KrVcu.p5ixf7A(ixFdeR());
        this.eLbhX59K.eTQUrp(this.m7KrVcu);
        Object obj = this.c1pvtY;
        if ((obj instanceof sw8h7mi.JQAVH) && fragment == null) {
            sw8h7mi.W7Cnq5 savedStateRegistry = ((sw8h7mi.JQAVH) obj).getSavedStateRegistry();
            savedStateRegistry.eLbhX59K("android:support:fragments", new sw8h7mi.W7Cnq5.AAnYcst() { // from class: androidx.fragment.app.GMtmhHQ
                @Override // sw8h7mi.W7Cnq5.AAnYcst
                public final Bundle eszJ2B0a() {
                    return this.eszJ2B0a.ksKCnVS();
                }
            });
            Bundle bundleEszJ2B0a = savedStateRegistry.eszJ2B0a("android:support:fragments");
            if (bundleEszJ2B0a != null) {
                iH2Sq1o7(bundleEszJ2B0a);
            }
        }
        Object obj2 = this.c1pvtY;
        if (obj2 instanceof by9d0b1.N1vNRFSd) {
            by9d0b1.LNd998w activityResultRegistry = ((by9d0b1.N1vNRFSd) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + p497q7.SFMiYa.COLON;
            } else {
                str = "";
            }
            String str2 = "FragmentManager:" + str;
            this.fk0tr = activityResultRegistry.uTIfLNK0(str2 + "StartActivityForResult", new bvyou.JQAVH(), new HicDZW());
            this.z3luKc = activityResultRegistry.uTIfLNK0(str2 + "StartIntentSenderForResult", new Lx1jI(), new JQAVH());
            this.egsKh = activityResultRegistry.uTIfLNK0(str2 + "RequestPermissions", new bvyou.GU39Hcg(), new MY3jR());
        }
        Object obj3 = this.c1pvtY;
        if (obj3 instanceof fc6oya3h.N1vNRFSd) {
            ((fc6oya3h.N1vNRFSd) obj3).addOnConfigurationChangedListener(this.jAM6dcNA);
        }
        Object obj4 = this.c1pvtY;
        if (obj4 instanceof fc6oya3h.XbU7b) {
            ((fc6oya3h.XbU7b) obj4).addOnTrimMemoryListener(this.rtsRj);
        }
        Object obj5 = this.c1pvtY;
        if (obj5 instanceof ypmo8tp.XR9Xco) {
            ((ypmo8tp.XR9Xco) obj5).addOnMultiWindowModeChangedListener(this.oyaOvpOs);
        }
        Object obj6 = this.c1pvtY;
        if (obj6 instanceof ypmo8tp.H8UuVVi) {
            ((ypmo8tp.H8UuVVi) obj6).addOnPictureInPictureModeChangedListener(this.n84TFkA9);
        }
        Object obj7 = this.c1pvtY;
        if ((obj7 instanceof androidx.core.view.H8UuVVi) && fragment == null) {
            ((androidx.core.view.H8UuVVi) obj7).addMenuProvider(this.bsO5Vo);
        }
    }

    public final void rrOpSI(Fragment fragment) {
        if (fragment == null || !fragment.equals(e13FQ6(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    public UvR31Td rtsRj() {
        return new androidx.fragment.app.MY3jR(this);
    }

    public boolean rxiMtKDl(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    public final void sMxPLer() {
        this.aXYSYCVY = false;
        this.fIz14cTt.clear();
        this.aNB31q.clear();
    }

    public boolean sVizei(MenuItem menuItem) {
        if (this.sMxPLer < 1) {
            return false;
        }
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public Fragment sgCXktTD(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment fragmentE13FQ6 = e13FQ6(string);
        if (fragmentE13FQ6 == null) {
            pYrsb(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return fragmentE13FQ6;
    }

    public void sgXstV(boolean z10) {
        if (z10 && (this.c1pvtY instanceof fc6oya3h.XbU7b)) {
            pYrsb(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z10) {
                    fragment.mChildFragmentManager.sgXstV(true);
                }
            }
        }
    }

    public void t6NhO2(Bv3FS bv3FS) {
        this.mTWLV.mTWLV(bv3FS);
    }

    public void tF6en9aP() {
        baBvqf(new Gyx10a(), false);
    }

    public void tLvuDX9(Fragment fragment) {
        this.m7KrVcu.hk3cm(fragment);
    }

    public boolean tV9jQB5() {
        return this.sgXstV;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.mK94T;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.mK94T)));
            sb2.append("}");
        } else {
            XR9Xco xR9Xco = this.c1pvtY;
            if (xR9Xco != null) {
                sb2.append(xR9Xco.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.c1pvtY)));
                sb2.append("}");
            } else {
                sb2.append(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    public final FragmentManagerViewModel u4hrVG5i(Fragment fragment) {
        return this.m7KrVcu.n40GqHTQ(fragment);
    }

    public void uTIfLNK0(Qq2TyU2J qq2TyU2J) {
        this.rJCQt16.add(qq2TyU2J);
    }

    public void uYRSwDm(SFMiYa sFMiYa) {
        this.yxejkub.add(sFMiYa);
    }

    public final void ueK9oLv(String str, androidx.lifecycle.RkdvoZ rkdvoZ, RNKsLmd rNKsLmd) {
        androidx.lifecycle.VI3TfJlk lifecycle = rkdvoZ.getLifecycle();
        if (lifecycle.aXYSYCVY() == androidx.lifecycle.VI3TfJlk.AAnYcst.DESTROYED) {
            return;
        }
        W7Cnq5 w7Cnq5 = new W7Cnq5(str, rNKsLmd, lifecycle);
        VVpVRy vVpVRy = (VVpVRy) this.uYRSwDm.put(str, new VVpVRy(lifecycle, rNKsLmd, w7Cnq5));
        if (vVpVRy != null) {
            vVpVRy.eLbhX59K();
        }
        if (sxIF4R1(2)) {
            lifecycle.toString();
            Objects.toString(rNKsLmd);
        }
        lifecycle.eszJ2B0a(w7Cnq5);
    }

    public void vBYu1(String str) {
        baBvqf(new O5Z56VT6(str), false);
    }

    public void vY04b(Fragment fragment, androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst) {
        if (fragment.equals(e13FQ6(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = aAnYcst;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void vZ7b2(Fragment fragment) {
        ViewGroup viewGroupPv6OM = pv6OM(fragment);
        if (viewGroupPv6OM == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        int i10 = nzq191.AAnYcst.visible_removing_fragment_view_tag;
        if (viewGroupPv6OM.getTag(i10) == null) {
            viewGroupPv6OM.setTag(i10, fragment);
        }
        ((Fragment) viewGroupPv6OM.getTag(i10)).setPopDirection(fragment.getPopDirection());
    }

    public final void wZvYQ(int i10) {
        try {
            this.aXYSYCVY = true;
            this.eLbhX59K.zDWsfFRp(i10);
            g6RGH0(i10, false);
            Iterator it2 = eTQUrp().iterator();
            while (it2.hasNext()) {
                ((ZTkvew3) it2.next()).rJCQt16();
            }
            this.aXYSYCVY = false;
            oFBLnx7(true);
        } catch (Throwable th2) {
            this.aXYSYCVY = false;
            throw th2;
        }
    }

    public void wsnPLH() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eszJ2B0a.size() == 1) {
                    this.c1pvtY.oZ7qYn().removeCallbacks(this.hOK23P5);
                    this.c1pvtY.oZ7qYn().post(this.hOK23P5);
                    bbHLTg0();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public I1KGSb0S wtGiK9b(Fragment fragment) {
        I1KGSb0S i1KGSb0SUYRSwDm = this.eLbhX59K.uYRSwDm(fragment.mWho);
        if (i1KGSb0SUYRSwDm != null) {
            return i1KGSb0SUYRSwDm;
        }
        I1KGSb0S i1KGSb0S = new I1KGSb0S(this.mTWLV, this.eLbhX59K, fragment);
        i1KGSb0S.yxejkub(this.c1pvtY.osx7Pl0E().getClassLoader());
        i1KGSb0S.oyaOvpOs(this.sMxPLer);
        return i1KGSb0S;
    }

    public void wzitIAJ8(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        if (this.z3luKc == null) {
            this.c1pvtY.yxejkub(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (sxIF4R1(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        IntentSenderRequest intentSenderRequestEszJ2B0a = new IntentSenderRequest.MY3jR(intentSender).aXYSYCVY(intent).eLbhX59K(i12, i11).eszJ2B0a();
        this.ceTXybVl.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        if (sxIF4R1(2)) {
            fragment.toString();
        }
        this.z3luKc.aXYSYCVY(intentSenderRequestEszJ2B0a);
    }

    public void xAepMXB(Fragment fragment) {
        if (fragment.mAdded && hFmLjv(fragment)) {
            this.d3penA = true;
        }
    }

    public void xtDvlagA(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            baBvqf(new VI3TfJlk(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean yRR2N(ArrayList arrayList, ArrayList arrayList2) {
        if (sxIF4R1(2)) {
            Objects.toString(this.eszJ2B0a);
        }
        if (this.zDWsfFRp.isEmpty()) {
            return false;
        }
        ArrayList arrayList3 = this.zDWsfFRp;
        androidx.fragment.app.MY3jR mY3jR = (androidx.fragment.app.MY3jR) arrayList3.get(arrayList3.size() - 1);
        this.oZ7qYn = mY3jR;
        Iterator it2 = mY3jR.eLbhX59K.iterator();
        while (it2.hasNext()) {
            Fragment fragment = ((UvR31Td.MY3jR) it2.next()).aXYSYCVY;
            if (fragment != null) {
                fragment.mTransitioning = true;
            }
        }
        return iqeJCB(arrayList, arrayList2, null, -1, 0);
    }

    public Fragment yRhi0ouT(int i10) {
        return this.eLbhX59K.dUI84(i10);
    }

    public void ydGaB1bU(boolean z10, boolean z11) {
        if (z11 && (this.c1pvtY instanceof ypmo8tp.XR9Xco)) {
            pYrsb(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.ydGaB1bU(z10, true);
                }
            }
        }
    }

    public void yeAakhkZ(Fragment fragment, String[] strArr, int i10) {
        if (this.egsKh == null) {
            this.c1pvtY.q1ORKN(fragment, strArr, i10);
            return;
        }
        this.ceTXybVl.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
        this.egsKh.aXYSYCVY(strArr);
    }

    public void yiLiUsMh(boolean z10, boolean z11) {
        if (z11 && (this.c1pvtY instanceof ypmo8tp.H8UuVVi)) {
            pYrsb(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z10);
                if (z11) {
                    fragment.mChildFragmentManager.yiLiUsMh(z10, true);
                }
            }
        }
    }

    public void yxejkub(Fragment fragment) {
        this.m7KrVcu.hdY4U1I(fragment);
    }

    public void z3luKc(Configuration configuration, boolean z10) {
        if (z10 && (this.c1pvtY instanceof fc6oya3h.N1vNRFSd)) {
            pYrsb(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.eLbhX59K.yxejkub()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z10) {
                    fragment.mChildFragmentManager.z3luKc(configuration, true);
                }
            }
        }
    }

    public final void zlPyDfl(boolean z10) {
        if (this.aXYSYCVY) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.c1pvtY == null) {
            if (!this.sgXstV) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.c1pvtY.oZ7qYn().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            bsO5Vo();
        }
        if (this.aNB31q == null) {
            this.aNB31q = new ArrayList();
            this.fIz14cTt = new ArrayList();
        }
    }

    public Fragment.SavedState q621agW(Fragment fragment) {
        I1KGSb0S i1KGSb0SUYRSwDm = this.eLbhX59K.uYRSwDm(fragment.mWho);
        if (i1KGSb0SUYRSwDm == null || !i1KGSb0SUYRSwDm.qLLw0g().equals(fragment)) {
            pYrsb(new IllegalStateException(aOrlEQzSQza.TKjMiG + fragment + " is not currently in the FragmentManager"));
        }
        return i1KGSb0SUYRSwDm.rJCQt16();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new MY3jR();
        public String njNibPNp;
        public int vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo[] newArray(int i10) {
                return new LaunchedFragmentInfo[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }
        }

        public LaunchedFragmentInfo(String str, int i10) {
            this.njNibPNp = str;
            this.vo5p9AUA = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.njNibPNp);
            parcel.writeInt(this.vo5p9AUA);
        }

        public LaunchedFragmentInfo(Parcel parcel) {
            this.njNibPNp = parcel.readString();
            this.vo5p9AUA = parcel.readInt();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface SFMiYa {
        void onBackStackChanged();

        default void onBackStackChangeCancelled() {
        }

        default void onBackStackChangeProgressed(androidx.activity.AAnYcst aAnYcst) {
        }

        default void onBackStackChangeCommitted(Fragment fragment, boolean z10) {
        }

        default void onBackStackChangeStarted(Fragment fragment, boolean z10) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static abstract class Bv3FS {
        public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentDetached(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
        }

        public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Deprecated
        public void onFragmentActivityCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentPreAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
        }

        public void onFragmentPreCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentSaveInstanceState(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
        }

        public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }
    }
}
