package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.Qq2TyU2J;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.XR9Xco;
import androidx.navigation.fragment.FragmentNavigator;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import i1h2bg.VI3TfJlk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Set;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.SequencesKt;
import p497q7.SFMiYa;
import u7rjw8k1.ANa7XE;
import u7rjw8k1.B7egvu;
import u7rjw8k1.FtRxP0tp;
import u7rjw8k1.HUwff;
import u7rjw8k1.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003TUVB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J1\u0010%\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0#2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010)J\u0011\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b2\u00103J!\u00105\u001a\u0002042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b5\u00106J+\u0010;\u001a\u00020\u00112\u0006\u00108\u001a\u0002072\b\b\u0002\u00109\u001a\u00020\u001d2\b\b\u0002\u0010:\u001a\u00020\u001dH\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u0002070C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010DR,\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u001d0G0F8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010NR \u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020M0P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010Q¨\u0006W"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator;", "Lu7rjw8k1/HUwff;", "Landroidx/navigation/fragment/FragmentNavigator$AAnYcst;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "containerId", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;I)V", "Lu7rjw8k1/LksRT6;", "entry", "Lu7rjw8k1/FtRxP0tp;", "navOptions", "Lu7rjw8k1/HUwff$MY3jR;", "navigatorExtras", "", "aNB31q", "(Lu7rjw8k1/LksRT6;Lu7rjw8k1/FtRxP0tp;Lu7rjw8k1/HUwff$MY3jR;)V", "Lu7rjw8k1/ANa7XE;", "state", "rjljd6i", "(Lu7rjw8k1/ANa7XE;)V", "Landroidx/fragment/app/Fragment;", "fragment", "gA0EO", "(Landroidx/fragment/app/Fragment;Lu7rjw8k1/LksRT6;Lu7rjw8k1/ANa7XE;)V", "popUpTo", "", "savedState", "uYRSwDm", "(Lu7rjw8k1/LksRT6;Z)V", "egsKh", "()Landroidx/navigation/fragment/FragmentNavigator$AAnYcst;", "", "entries", "dUI84", "(Ljava/util/List;Lu7rjw8k1/FtRxP0tp;Lu7rjw8k1/HUwff$MY3jR;)V", "backStackEntry", "zPJpxWz", "(Lu7rjw8k1/LksRT6;)V", "Landroid/os/Bundle;", "uTIfLNK0", "()Landroid/os/Bundle;", "q1ORKN", "(Landroid/os/Bundle;)V", "level", "ydGaB1bU", "(I)Z", "fk0tr", "(Lu7rjw8k1/LksRT6;Landroidx/fragment/app/Fragment;)V", "Landroidx/fragment/app/UvR31Td;", "ceTXybVl", "(Lu7rjw8k1/LksRT6;Lu7rjw8k1/FtRxP0tp;)Landroidx/fragment/app/UvR31Td;", "", "id", "isPop", "deduplicate", "mK94T", "(Ljava/lang/String;ZZ)V", "zDWsfFRp", "Landroid/content/Context;", "ivfTYNl", "Landroidx/fragment/app/FragmentManager;", "osx7Pl0E", "I", "", "Ljava/util/Set;", "savedIds", "", "Lkotlin/Pair;", "oZ7qYn", "Ljava/util/List;", "sgXstV", "()Ljava/util/List;", "pendingOps", "Landroidx/lifecycle/XR9Xco;", "Landroidx/lifecycle/XR9Xco;", "fragmentObserver", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "fragmentViewObserver", "qLLw0g", "AAnYcst", "MY3jR", "ClearEntryStateViewModel", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@HUwff.AAnYcst("fragment")
public class FragmentNavigator extends HUwff {

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final Set savedIds;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final List pendingOps;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final int containerId;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final XR9Xco fragmentObserver;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public final Function1 fragmentViewObserver;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends B7egvu {
        public String pz7TsV;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(HUwff fragmentNavigator) {
            super(fragmentNavigator);
            Intrinsics.checkNotNullParameter(fragmentNavigator, "fragmentNavigator");
        }

        public final String bzHsCEa() {
            String str = this.pz7TsV;
            if (str == null) {
                throw new IllegalStateException("Fragment class was not set");
            }
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
            return str;
        }

        @Override // u7rjw8k1.B7egvu
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && (obj instanceof AAnYcst) && super.equals(obj) && Intrinsics.areEqual(this.pz7TsV, ((AAnYcst) obj).pz7TsV);
        }

        @Override // u7rjw8k1.B7egvu
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            String str = this.pz7TsV;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final AAnYcst kOOHmYh(String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.pz7TsV = className;
            return this;
        }

        @Override // u7rjw8k1.B7egvu
        public void sgXstV(Context context, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.sgXstV(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, VI3TfJlk.FragmentNavigator);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "obtainAttributes(...)");
            String string = typedArrayObtainAttributes.getString(VI3TfJlk.FragmentNavigator_android_name);
            if (string != null) {
                kOOHmYh(string);
            }
            Unit unit = Unit.INSTANCE;
            typedArrayObtainAttributes.recycle();
        }

        @Override // u7rjw8k1.B7egvu
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            sb2.append(" class=");
            String str = this.pz7TsV;
            if (str == null) {
                sb2.append(SFMiYa.ORDER_SUMMARY_STATUS_NULL);
            } else {
                sb2.append(str);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/navigation/fragment/FragmentNavigator$ClearEntryStateViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "onCleared", "Ljava/lang/ref/WeakReference;", "Lkotlin/Function0;", "njNibPNp", "Ljava/lang/ref/WeakReference;", "hdY4U1I", "()Ljava/lang/ref/WeakReference;", "q621agW", "(Ljava/lang/ref/WeakReference;)V", "completeTransition", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ClearEntryStateViewModel extends Q5YIo {

        /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
        public WeakReference completeTransition;

        public final WeakReference hdY4U1I() {
            WeakReference weakReference = this.completeTransition;
            if (weakReference != null) {
                return weakReference;
            }
            Intrinsics.throwUninitializedPropertyAccessException("completeTransition");
            return null;
        }

        @Override // androidx.lifecycle.Q5YIo
        public void onCleared() {
            super.onCleared();
            Function0 function0 = (Function0) hdY4U1I().get();
            if (function0 != null) {
                function0.invoke();
            }
        }

        public final void q621agW(WeakReference weakReference) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.completeTransition = weakReference;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public LNd998w(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public FragmentNavigator(Context context, FragmentManager fragmentManager, int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.context = context;
        this.fragmentManager = fragmentManager;
        this.containerId = i10;
        this.savedIds = new LinkedHashSet();
        this.pendingOps = new ArrayList();
        this.fragmentObserver = new XR9Xco() { // from class: i1h2bg.RFQ3AA8
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                FragmentNavigator.d3penA(this.njNibPNp, rkdvoZ, mY3jR);
            }
        };
        this.fragmentViewObserver = new Function1() { // from class: i1h2bg.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FragmentNavigator.f4bPf(this.njNibPNp, (LksRT6) obj);
            }
        };
    }

    private final void aNB31q(LksRT6 entry, FtRxP0tp navOptions, HUwff.MY3jR navigatorExtras) {
        boolean zIsEmpty = ((List) zDWsfFRp().eLbhX59K().getValue()).isEmpty();
        if (navOptions != null && !zIsEmpty && navOptions.q1ORKN() && this.savedIds.remove(entry.osx7Pl0E())) {
            this.fragmentManager.owktvLvb(entry.osx7Pl0E());
            zDWsfFRp().uTIfLNK0(entry);
            return;
        }
        UvR31Td uvR31TdCeTXybVl = ceTXybVl(entry, navOptions);
        if (!zIsEmpty) {
            LksRT6 lksRT6 = (LksRT6) CollectionsKt.lastOrNull((List) zDWsfFRp().eLbhX59K().getValue());
            if (lksRT6 != null) {
                eTQUrp(this, lksRT6.osx7Pl0E(), false, false, 6, null);
            }
            eTQUrp(this, entry.osx7Pl0E(), false, false, 6, null);
            uvR31TdCeTXybVl.oZ7qYn(entry.osx7Pl0E());
        }
        uvR31TdCeTXybVl.zPJpxWz();
        if (ydGaB1bU(2)) {
            Objects.toString(entry);
        }
        zDWsfFRp().uTIfLNK0(entry);
    }

    public static final void d3penA(FragmentNavigator fragmentNavigator, RkdvoZ source, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            Fragment fragment = (Fragment) source;
            Object obj = null;
            for (Object obj2 : (Iterable) fragmentNavigator.zDWsfFRp().zDWsfFRp().getValue()) {
                if (Intrinsics.areEqual(((LksRT6) obj2).osx7Pl0E(), fragment.getTag())) {
                    obj = obj2;
                }
            }
            LksRT6 lksRT6 = (LksRT6) obj;
            if (lksRT6 != null) {
                if (fragmentNavigator.ydGaB1bU(2)) {
                    lksRT6.toString();
                    Objects.toString(source);
                }
                fragmentNavigator.zDWsfFRp().osx7Pl0E(lksRT6);
            }
        }
    }

    public static /* synthetic */ void eTQUrp(FragmentNavigator fragmentNavigator, String str, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPendingOps");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        fragmentNavigator.mK94T(str, z10, z11);
    }

    public static final XR9Xco f4bPf(final FragmentNavigator fragmentNavigator, final LksRT6 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return new XR9Xco() { // from class: i1h2bg.N1vNRFSd
            @Override // androidx.lifecycle.XR9Xco
            public final void onStateChanged(RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
                FragmentNavigator.myMyVU(this.njNibPNp, entry, rkdvoZ, mY3jR);
            }
        };
    }

    public static final void fIz14cTt(ANa7XE aNa7XE, FragmentNavigator fragmentNavigator, FragmentManager fragmentManager, Fragment fragment) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        List list = (List) aNa7XE.eLbhX59K().getValue();
        ListIterator listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!Intrinsics.areEqual(((LksRT6) objPrevious).osx7Pl0E(), fragment.getTag()));
        LksRT6 lksRT6 = (LksRT6) objPrevious;
        if (fragmentNavigator.ydGaB1bU(2)) {
            Objects.toString(fragment);
            Objects.toString(lksRT6);
            Objects.toString(fragmentNavigator.fragmentManager);
        }
        if (lksRT6 != null) {
            fragmentNavigator.fk0tr(lksRT6, fragment);
            fragmentNavigator.gA0EO(fragment, lksRT6, aNa7XE);
        }
    }

    public static final ClearEntryStateViewModel jdF33N(giothpj5.MY3jR initializer) {
        Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
        return new ClearEntryStateViewModel();
    }

    public static final void myMyVU(FragmentNavigator fragmentNavigator, LksRT6 lksRT6, RkdvoZ owner, androidx.lifecycle.VI3TfJlk.MY3jR event) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME && ((List) fragmentNavigator.zDWsfFRp().eLbhX59K().getValue()).contains(lksRT6)) {
            if (fragmentNavigator.ydGaB1bU(2)) {
                Objects.toString(lksRT6);
                Objects.toString(owner);
            }
            fragmentNavigator.zDWsfFRp().osx7Pl0E(lksRT6);
        }
        if (event == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY) {
            if (fragmentNavigator.ydGaB1bU(2)) {
                Objects.toString(lksRT6);
                Objects.toString(owner);
            }
            fragmentNavigator.zDWsfFRp().osx7Pl0E(lksRT6);
        }
    }

    public static final boolean nyeBEo(String str, Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.getFirst(), str);
    }

    public static final String sVizei(Pair it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return (String) it2.getFirst();
    }

    public static final Unit wtGiK9b(LksRT6 lksRT6, ANa7XE aNa7XE, FragmentNavigator fragmentNavigator, Fragment fragment) {
        for (LksRT6 lksRT7 : (Iterable) aNa7XE.zDWsfFRp().getValue()) {
            if (fragmentNavigator.ydGaB1bU(2)) {
                Objects.toString(lksRT7);
                Objects.toString(fragment);
            }
            aNa7XE.osx7Pl0E(lksRT7);
        }
        return Unit.INSTANCE;
    }

    public static final Unit z3luKc(FragmentNavigator fragmentNavigator, Fragment fragment, LksRT6 lksRT6, RkdvoZ rkdvoZ) {
        List list = fragmentNavigator.pendingOps;
        boolean z10 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((Pair) it2.next()).getFirst(), fragment.getTag())) {
                    z10 = true;
                    break;
                }
            }
        }
        if (rkdvoZ != null && !z10) {
            androidx.lifecycle.VI3TfJlk lifecycle = fragment.getViewLifecycleOwner().getLifecycle();
            if (lifecycle.aXYSYCVY().isAtLeast(androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED)) {
                lifecycle.eszJ2B0a((androidx.lifecycle.LksRT6) fragmentNavigator.fragmentViewObserver.invoke(lksRT6));
            }
        }
        return Unit.INSTANCE;
    }

    public final UvR31Td ceTXybVl(LksRT6 entry, FtRxP0tp navOptions) {
        B7egvu b7egvuZDWsfFRp = entry.zDWsfFRp();
        Intrinsics.checkNotNull(b7egvuZDWsfFRp, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle bundleAXYSYCVY = entry.aXYSYCVY();
        String strBzHsCEa = ((AAnYcst) b7egvuZDWsfFRp).bzHsCEa();
        if (strBzHsCEa.charAt(0) == '.') {
            strBzHsCEa = this.context.getPackageName() + strBzHsCEa;
        }
        Fragment fragmentEszJ2B0a = this.fragmentManager.nZaGFW().eszJ2B0a(this.context.getClassLoader(), strBzHsCEa);
        Intrinsics.checkNotNullExpressionValue(fragmentEszJ2B0a, "instantiate(...)");
        fragmentEszJ2B0a.setArguments(bundleAXYSYCVY);
        UvR31Td uvR31TdRtsRj = this.fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        int iEszJ2B0a = navOptions != null ? navOptions.eszJ2B0a() : -1;
        int iAXYSYCVY = navOptions != null ? navOptions.aXYSYCVY() : -1;
        int iELbhX59K = navOptions != null ? navOptions.eLbhX59K() : -1;
        int iZDWsfFRp = navOptions != null ? navOptions.zDWsfFRp() : -1;
        if (iEszJ2B0a != -1 || iAXYSYCVY != -1 || iELbhX59K != -1 || iZDWsfFRp != -1) {
            if (iEszJ2B0a == -1) {
                iEszJ2B0a = 0;
            }
            if (iAXYSYCVY == -1) {
                iAXYSYCVY = 0;
            }
            if (iELbhX59K == -1) {
                iELbhX59K = 0;
            }
            uvR31TdRtsRj.c1pvtY(iEszJ2B0a, iAXYSYCVY, iELbhX59K, iZDWsfFRp != -1 ? iZDWsfFRp : 0);
        }
        uvR31TdRtsRj.n84TFkA9(this.containerId, fragmentEszJ2B0a, entry.osx7Pl0E());
        uvR31TdRtsRj.mK94T(fragmentEszJ2B0a);
        uvR31TdRtsRj.eTQUrp(true);
        return uvR31TdRtsRj;
    }

    @Override // u7rjw8k1.HUwff
    public void dUI84(List entries, FtRxP0tp navOptions, HUwff.MY3jR navigatorExtras) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (this.fragmentManager.ixFdeR()) {
            return;
        }
        Iterator it2 = entries.iterator();
        while (it2.hasNext()) {
            aNB31q((LksRT6) it2.next(), navOptions, navigatorExtras);
        }
    }

    @Override // u7rjw8k1.HUwff
    /* JADX INFO: renamed from: egsKh, reason: merged with bridge method [inline-methods] */
    public AAnYcst eLbhX59K() {
        return new AAnYcst(this);
    }

    public final void fk0tr(final LksRT6 entry, final Fragment fragment) {
        fragment.getViewLifecycleOwnerLiveData().observe(fragment, new LNd998w(new Function1() { // from class: i1h2bg.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FragmentNavigator.z3luKc(this.njNibPNp, fragment, entry, (RkdvoZ) obj);
            }
        }));
        fragment.getLifecycle().eszJ2B0a(this.fragmentObserver);
    }

    public final void gA0EO(final Fragment fragment, final LksRT6 entry, final ANa7XE state) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(state, "state");
        PNhZ1c viewModelStore = fragment.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        giothpj5.RFQ3AA8 rfq3aa8 = new giothpj5.RFQ3AA8();
        rfq3aa8.eszJ2B0a(Reflection.getOrCreateKotlinClass(ClearEntryStateViewModel.class), new Function1() { // from class: i1h2bg.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FragmentNavigator.jdF33N((giothpj5.MY3jR) obj);
            }
        });
        ((ClearEntryStateViewModel) new KpPYc30(viewModelStore, rfq3aa8.aXYSYCVY(), giothpj5.MY3jR.AAnYcst.eLbhX59K).eszJ2B0a(ClearEntryStateViewModel.class)).q621agW(new WeakReference(new Function0() { // from class: i1h2bg.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FragmentNavigator.wtGiK9b(entry, state, this, fragment);
            }
        }));
    }

    public final void mK94T(final String id2, boolean isPop, boolean deduplicate) {
        if (deduplicate) {
            CollectionsKt.removeAll(this.pendingOps, new Function1() { // from class: i1h2bg.HicDZW
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(FragmentNavigator.nyeBEo(id2, (Pair) obj));
                }
            });
        }
        this.pendingOps.add(TuplesKt.to(id2, Boolean.valueOf(isPop)));
    }

    @Override // u7rjw8k1.HUwff
    public void q1ORKN(Bundle savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        ArrayList<String> stringArrayList = savedState.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            this.savedIds.clear();
            CollectionsKt.addAll(this.savedIds, stringArrayList);
        }
    }

    @Override // u7rjw8k1.HUwff
    public void rjljd6i(final ANa7XE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.rjljd6i(state);
        ydGaB1bU(2);
        this.fragmentManager.uTIfLNK0(new Qq2TyU2J() { // from class: i1h2bg.XbU7b
            @Override // androidx.fragment.app.Qq2TyU2J
            public final void eszJ2B0a(FragmentManager fragmentManager, Fragment fragment) {
                FragmentNavigator.fIz14cTt(state, this, fragmentManager, fragment);
            }
        });
        this.fragmentManager.uYRSwDm(new RFQ3AA8(state, this));
    }

    /* JADX INFO: renamed from: sgXstV, reason: from getter */
    public final List getPendingOps() {
        return this.pendingOps;
    }

    @Override // u7rjw8k1.HUwff
    public Bundle uTIfLNK0() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return p4g65ppv.LNd998w.aXYSYCVY(TuplesKt.to("androidx-nav-fragment:navigator:savedIds", new ArrayList(this.savedIds)));
    }

    @Override // u7rjw8k1.HUwff
    public void uYRSwDm(LksRT6 popUpTo, boolean savedState) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        if (this.fragmentManager.ixFdeR()) {
            return;
        }
        List list = (List) zDWsfFRp().eLbhX59K().getValue();
        int iIndexOf = list.indexOf(popUpTo);
        List listSubList = list.subList(iIndexOf, list.size());
        LksRT6 lksRT6 = (LksRT6) CollectionsKt.first(list);
        LksRT6 lksRT7 = (LksRT6) CollectionsKt.getOrNull(list, iIndexOf - 1);
        if (lksRT7 != null) {
            eTQUrp(this, lksRT7.osx7Pl0E(), false, false, 6, null);
        }
        List list2 = listSubList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            LksRT6 lksRT8 = (LksRT6) obj;
            if (SequencesKt.contains(SequencesKt.map(CollectionsKt.asSequence(this.pendingOps), new Function1() { // from class: i1h2bg.GU39Hcg
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FragmentNavigator.sVizei((Pair) obj2);
                }
            }), lksRT8.osx7Pl0E()) || !Intrinsics.areEqual(lksRT8.osx7Pl0E(), lksRT6.osx7Pl0E())) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            eTQUrp(this, ((LksRT6) it2.next()).osx7Pl0E(), true, false, 4, null);
        }
        if (savedState) {
            for (LksRT6 lksRT9 : CollectionsKt.reversed(list2)) {
                if (Intrinsics.areEqual(lksRT9, lksRT6)) {
                    Objects.toString(lksRT9);
                } else {
                    this.fragmentManager.vBYu1(lksRT9.osx7Pl0E());
                    this.savedIds.add(lksRT9.osx7Pl0E());
                }
            }
        } else {
            this.fragmentManager.kuaYnerb(popUpTo.osx7Pl0E(), 1);
        }
        if (ydGaB1bU(2)) {
            Objects.toString(popUpTo);
        }
        zDWsfFRp().zPJpxWz(popUpTo, savedState);
    }

    @Override // u7rjw8k1.HUwff
    public void zPJpxWz(LksRT6 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        if (this.fragmentManager.ixFdeR()) {
            return;
        }
        UvR31Td uvR31TdCeTXybVl = ceTXybVl(backStackEntry, null);
        List list = (List) zDWsfFRp().eLbhX59K().getValue();
        if (list.size() > 1) {
            LksRT6 lksRT6 = (LksRT6) CollectionsKt.getOrNull(list, CollectionsKt.getLastIndex(list) - 1);
            if (lksRT6 != null) {
                eTQUrp(this, lksRT6.osx7Pl0E(), false, false, 6, null);
            }
            eTQUrp(this, backStackEntry.osx7Pl0E(), true, false, 4, null);
            this.fragmentManager.kuaYnerb(backStackEntry.osx7Pl0E(), 1);
            eTQUrp(this, backStackEntry.osx7Pl0E(), false, false, 2, null);
            uvR31TdCeTXybVl.oZ7qYn(backStackEntry.osx7Pl0E());
        }
        uvR31TdCeTXybVl.zPJpxWz();
        zDWsfFRp().dUI84(backStackEntry);
    }

    public final boolean ydGaB1bU(int level) {
        return Log.isLoggable(fsCaRAQgJwKsm.ZFaRuUBbrJ, level) || Log.isLoggable("FragmentNavigator", level);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements FragmentManager.SFMiYa {
        public final /* synthetic */ ANa7XE njNibPNp;
        public final /* synthetic */ FragmentNavigator vo5p9AUA;

        public RFQ3AA8(ANa7XE aNa7XE, FragmentNavigator fragmentNavigator) {
            this.njNibPNp = aNa7XE;
            this.vo5p9AUA = fragmentNavigator;
        }

        @Override // androidx.fragment.app.FragmentManager.SFMiYa
        public void onBackStackChangeCommitted(Fragment fragment, boolean z10) {
            Object obj;
            Object objPrevious;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            List listPlus = CollectionsKt.plus((Collection) this.njNibPNp.eLbhX59K().getValue(), (Iterable) this.njNibPNp.zDWsfFRp().getValue());
            ListIterator listIterator = listPlus.listIterator(listPlus.size());
            do {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!Intrinsics.areEqual(((LksRT6) objPrevious).osx7Pl0E(), fragment.getTag()));
            LksRT6 lksRT6 = (LksRT6) objPrevious;
            boolean z11 = z10 && this.vo5p9AUA.getPendingOps().isEmpty() && fragment.isRemoving();
            for (Object obj2 : this.vo5p9AUA.getPendingOps()) {
                if (Intrinsics.areEqual(((Pair) obj2).getFirst(), fragment.getTag())) {
                    obj = obj2;
                    break;
                }
            }
            Pair pair = (Pair) obj;
            if (pair != null) {
                this.vo5p9AUA.getPendingOps().remove(pair);
            }
            if (!z11 && this.vo5p9AUA.ydGaB1bU(2)) {
                Objects.toString(fragment);
                Objects.toString(lksRT6);
            }
            boolean z12 = pair != null && ((Boolean) pair.getSecond()).booleanValue();
            if (!z10 && !z12 && lksRT6 == null) {
                throw new IllegalArgumentException(("The fragment " + fragment + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
            }
            if (lksRT6 != null) {
                this.vo5p9AUA.gA0EO(fragment, lksRT6, this.njNibPNp);
                if (z11) {
                    if (this.vo5p9AUA.ydGaB1bU(2)) {
                        Objects.toString(fragment);
                        lksRT6.toString();
                    }
                    this.njNibPNp.zPJpxWz(lksRT6, false);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.SFMiYa
        public void onBackStackChangeStarted(Fragment fragment, boolean z10) {
            Object objPrevious;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (z10) {
                List list = (List) this.njNibPNp.eLbhX59K().getValue();
                ListIterator listIterator = list.listIterator(list.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!Intrinsics.areEqual(((LksRT6) objPrevious).osx7Pl0E(), fragment.getTag()));
                LksRT6 lksRT6 = (LksRT6) objPrevious;
                if (this.vo5p9AUA.ydGaB1bU(2)) {
                    Objects.toString(fragment);
                    Objects.toString(lksRT6);
                }
                if (lksRT6 != null) {
                    this.njNibPNp.qLLw0g(lksRT6);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.SFMiYa
        public void onBackStackChanged() {
        }
    }
}
