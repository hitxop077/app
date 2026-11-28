package by9d0b1;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.XR9Xco;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.random.Random;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {
    public static final AAnYcst oZ7qYn = new AAnYcst(null);
    public final Map eszJ2B0a = new LinkedHashMap();
    public final Map aXYSYCVY = new LinkedHashMap();
    public final Map eLbhX59K = new LinkedHashMap();
    public final List zDWsfFRp = new ArrayList();
    public final transient Map ivfTYNl = new LinkedHashMap();
    public final Map osx7Pl0E = new LinkedHashMap();
    public final Bundle dUI84 = new Bundle();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: by9d0b1.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0775LNd998w extends Lambda implements Function0 {
        public static final C0775LNd998w INSTANCE = new C0775LNd998w();

        public C0775LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(Random.INSTANCE.nextInt(2147418112) + 65536);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final bvyou.MY3jR aXYSYCVY;
        public final by9d0b1.MY3jR eszJ2B0a;

        public MY3jR(by9d0b1.MY3jR callback, bvyou.MY3jR contract) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.eszJ2B0a = callback;
            this.aXYSYCVY = contract;
        }

        public final bvyou.MY3jR aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final by9d0b1.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends by9d0b1.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ bvyou.MY3jR eLbhX59K;

        public N1vNRFSd(String str, bvyou.MY3jR mY3jR) {
            this.aXYSYCVY = str;
            this.eLbhX59K = mY3jR;
        }

        @Override // by9d0b1.AAnYcst
        public void eLbhX59K(Object obj, ypmo8tp.N1vNRFSd n1vNRFSd) throws Exception {
            Object obj2 = LNd998w.this.aXYSYCVY.get(this.aXYSYCVY);
            bvyou.MY3jR mY3jR = this.eLbhX59K;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                LNd998w.this.zDWsfFRp.add(this.aXYSYCVY);
                try {
                    LNd998w.this.rjljd6i(iIntValue, this.eLbhX59K, obj, n1vNRFSd);
                    return;
                } catch (Exception e10) {
                    LNd998w.this.zDWsfFRp.remove(this.aXYSYCVY);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + mY3jR + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // by9d0b1.AAnYcst
        public bvyou.MY3jR eszJ2B0a() {
            return this.eLbhX59K;
        }

        @Override // by9d0b1.AAnYcst
        public void zDWsfFRp() {
            LNd998w.this.mTWLV(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final List aXYSYCVY;
        public final VI3TfJlk eszJ2B0a;

        public RFQ3AA8(VI3TfJlk lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            this.eszJ2B0a = lifecycle;
            this.aXYSYCVY = new ArrayList();
        }

        public final void aXYSYCVY() {
            Iterator it2 = this.aXYSYCVY.iterator();
            while (it2.hasNext()) {
                this.eszJ2B0a.zDWsfFRp((XR9Xco) it2.next());
            }
            this.aXYSYCVY.clear();
        }

        public final void eszJ2B0a(XR9Xco observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.eszJ2B0a.eszJ2B0a(observer);
            this.aXYSYCVY.add(observer);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends by9d0b1.AAnYcst {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ bvyou.MY3jR eLbhX59K;

        public XbU7b(String str, bvyou.MY3jR mY3jR) {
            this.aXYSYCVY = str;
            this.eLbhX59K = mY3jR;
        }

        @Override // by9d0b1.AAnYcst
        public void eLbhX59K(Object obj, ypmo8tp.N1vNRFSd n1vNRFSd) throws Exception {
            Object obj2 = LNd998w.this.aXYSYCVY.get(this.aXYSYCVY);
            bvyou.MY3jR mY3jR = this.eLbhX59K;
            if (obj2 != null) {
                int iIntValue = ((Number) obj2).intValue();
                LNd998w.this.zDWsfFRp.add(this.aXYSYCVY);
                try {
                    LNd998w.this.rjljd6i(iIntValue, this.eLbhX59K, obj, n1vNRFSd);
                    return;
                } catch (Exception e10) {
                    LNd998w.this.zDWsfFRp.remove(this.aXYSYCVY);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + mY3jR + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // by9d0b1.AAnYcst
        public bvyou.MY3jR eszJ2B0a() {
            return this.eLbhX59K;
        }

        @Override // by9d0b1.AAnYcst
        public void zDWsfFRp() {
            LNd998w.this.mTWLV(this.aXYSYCVY);
        }
    }

    public static final void uYRSwDm(LNd998w lNd998w, String str, by9d0b1.MY3jR mY3jR, bvyou.MY3jR mY3jR2, RkdvoZ rkdvoZ, VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(rkdvoZ, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (VI3TfJlk.MY3jR.ON_START != event) {
            if (VI3TfJlk.MY3jR.ON_STOP == event) {
                lNd998w.ivfTYNl.remove(str);
                return;
            } else {
                if (VI3TfJlk.MY3jR.ON_DESTROY == event) {
                    lNd998w.mTWLV(str);
                    return;
                }
                return;
            }
        }
        lNd998w.ivfTYNl.put(str, new MY3jR(mY3jR, mY3jR2));
        if (lNd998w.osx7Pl0E.containsKey(str)) {
            Object obj = lNd998w.osx7Pl0E.get(str);
            lNd998w.osx7Pl0E.remove(str);
            mY3jR.eszJ2B0a(obj);
        }
        ActivityResult activityResult = (ActivityResult) p4g65ppv.RFQ3AA8.eszJ2B0a(lNd998w.dUI84, str, ActivityResult.class);
        if (activityResult != null) {
            lNd998w.dUI84.remove(str);
            mY3jR.eszJ2B0a(mY3jR2.eLbhX59K(activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), activityResult.getData()));
        }
    }

    public final void dUI84(String str, int i10, Intent intent, MY3jR mY3jR) {
        if ((mY3jR != null ? mY3jR.eszJ2B0a() : null) == null || !this.zDWsfFRp.contains(str)) {
            this.osx7Pl0E.remove(str);
            this.dUI84.putParcelable(str, new ActivityResult(i10, intent));
        } else {
            mY3jR.eszJ2B0a().eszJ2B0a(mY3jR.aXYSYCVY().eLbhX59K(i10, intent));
            this.zDWsfFRp.remove(str);
        }
    }

    public final boolean ivfTYNl(int i10, int i11, Intent intent) {
        String str = (String) this.eszJ2B0a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        dUI84(str, i11, intent, (MY3jR) this.ivfTYNl.get(str));
        return true;
    }

    public final void mTWLV(String key) {
        Integer num;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.zDWsfFRp.contains(key) && (num = (Integer) this.aXYSYCVY.remove(key)) != null) {
            this.eszJ2B0a.remove(num);
        }
        this.ivfTYNl.remove(key);
        if (this.osx7Pl0E.containsKey(key)) {
            Objects.toString(this.osx7Pl0E.get(key));
            this.osx7Pl0E.remove(key);
        }
        if (this.dUI84.containsKey(key)) {
            Objects.toString((ActivityResult) p4g65ppv.RFQ3AA8.eszJ2B0a(this.dUI84, key, ActivityResult.class));
            this.dUI84.remove(key);
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.eLbhX59K.get(key);
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY();
            this.eLbhX59K.remove(key);
        }
    }

    public final int oZ7qYn() {
        for (Number number : SequencesKt.generateSequence(C0775LNd998w.INSTANCE)) {
            if (!this.eszJ2B0a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final boolean osx7Pl0E(int i10, Object obj) {
        String str = (String) this.eszJ2B0a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) this.ivfTYNl.get(str);
        if ((mY3jR != null ? mY3jR.eszJ2B0a() : null) == null) {
            this.dUI84.remove(str);
            this.osx7Pl0E.put(str, obj);
            return true;
        }
        by9d0b1.MY3jR mY3jREszJ2B0a = mY3jR.eszJ2B0a();
        Intrinsics.checkNotNull(mY3jREszJ2B0a, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.zDWsfFRp.remove(str)) {
            return true;
        }
        mY3jREszJ2B0a.eszJ2B0a(obj);
        return true;
    }

    public final by9d0b1.AAnYcst q1ORKN(final String key, RkdvoZ lifecycleOwner, final bvyou.MY3jR contract, final by9d0b1.MY3jR callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        VI3TfJlk lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.aXYSYCVY() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        yxejkub(key);
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.eLbhX59K.get(key);
        if (rfq3aa8 == null) {
            rfq3aa8 = new RFQ3AA8(lifecycle);
        }
        rfq3aa8.eszJ2B0a(new XR9Xco() { // from class: by9d0b1.RFQ3AA8
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR mY3jR) {
                LNd998w.uYRSwDm(this.njNibPNp, key, callback, contract, rkdvoZ, mY3jR);
            }
        });
        this.eLbhX59K.put(key, rfq3aa8);
        return new N1vNRFSd(key, contract);
    }

    public final void qLLw0g(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.aXYSYCVY.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.aXYSYCVY.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.zDWsfFRp));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.dUI84));
    }

    public abstract void rjljd6i(int i10, bvyou.MY3jR mY3jR, Object obj, ypmo8tp.N1vNRFSd n1vNRFSd);

    public final by9d0b1.AAnYcst uTIfLNK0(String key, bvyou.MY3jR contract, by9d0b1.MY3jR callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(callback, "callback");
        yxejkub(key);
        this.ivfTYNl.put(key, new MY3jR(callback, contract));
        if (this.osx7Pl0E.containsKey(key)) {
            Object obj = this.osx7Pl0E.get(key);
            this.osx7Pl0E.remove(key);
            callback.eszJ2B0a(obj);
        }
        ActivityResult activityResult = (ActivityResult) p4g65ppv.RFQ3AA8.eszJ2B0a(this.dUI84, key, ActivityResult.class);
        if (activityResult != null) {
            this.dUI84.remove(key);
            callback.eszJ2B0a(contract.eLbhX59K(activityResult.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String(), activityResult.getData()));
        }
        return new XbU7b(key, contract);
    }

    public final void yxejkub(String str) {
        if (((Integer) this.aXYSYCVY.get(str)) != null) {
            return;
        }
        zDWsfFRp(oZ7qYn(), str);
    }

    public final void zDWsfFRp(int i10, String str) {
        this.eszJ2B0a.put(Integer.valueOf(i10), str);
        this.aXYSYCVY.put(str, Integer.valueOf(i10));
    }

    public final void zPJpxWz(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.zDWsfFRp.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.dUI84.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.aXYSYCVY.containsKey(str)) {
                Integer num = (Integer) this.aXYSYCVY.remove(str);
                if (!this.dUI84.containsKey(str)) {
                    TypeIntrinsics.asMutableMap(this.eszJ2B0a).remove(num);
                }
            }
            Integer num2 = integerArrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(num2, "rcs[i]");
            int iIntValue = num2.intValue();
            String str2 = stringArrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(str2, "keys[i]");
            zDWsfFRp(iIntValue, str2);
        }
    }
}
