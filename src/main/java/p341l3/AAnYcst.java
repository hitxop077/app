package p341l3;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.N1vNRFSd;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements ReadOnlyProperty {
    public final Function1 aXYSYCVY;
    public qxqs40.MY3jR eLbhX59K;
    public final Fragment eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd {
        public final RNKsLmd njNibPNp;

        /* JADX INFO: renamed from: l3.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1535MY3jR implements N1vNRFSd {
            public final /* synthetic */ AAnYcst njNibPNp;

            public C1535MY3jR(AAnYcst aAnYcst) {
                this.njNibPNp = aAnYcst;
            }

            @Override // androidx.lifecycle.N1vNRFSd
            public void onDestroy(RkdvoZ owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.njNibPNp.eLbhX59K = null;
            }
        }

        public MY3jR() {
            this.njNibPNp = new RNKsLmd() { // from class: l3.MY3jR
                @Override // androidx.lifecycle.RNKsLmd
                public final void onChanged(Object obj) {
                    AAnYcst.MY3jR.aXYSYCVY(aAnYcst, (RkdvoZ) obj);
                }
            };
        }

        public static final void aXYSYCVY(AAnYcst aAnYcst, RkdvoZ rkdvoZ) {
            if (rkdvoZ == null) {
                return;
            }
            rkdvoZ.getLifecycle().eszJ2B0a(new C1535MY3jR(aAnYcst));
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onCreate(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            AAnYcst.this.aXYSYCVY().getViewLifecycleOwnerLiveData().observeForever(this.njNibPNp);
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onDestroy(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            AAnYcst.this.aXYSYCVY().getViewLifecycleOwnerLiveData().removeObserver(this.njNibPNp);
        }
    }

    public AAnYcst(Fragment fragment, Function1 viewBindingFactory) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewBindingFactory, "viewBindingFactory");
        this.eszJ2B0a = fragment;
        this.aXYSYCVY = viewBindingFactory;
        fragment.getLifecycle().eszJ2B0a(new MY3jR());
    }

    public final Fragment aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public qxqs40.MY3jR getValue(Fragment thisRef, KProperty property) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        qxqs40.MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR != null) {
            return mY3jR;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Function1 function1 = this.aXYSYCVY;
            View viewRequireView = thisRef.requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
            Object objInvoke = function1.invoke(viewRequireView);
            this.eLbhX59K = (qxqs40.MY3jR) objInvoke;
            objM429constructorimpl = Result.m429constructorimpl((qxqs40.MY3jR) objInvoke);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        return (qxqs40.MY3jR) objM429constructorimpl;
    }
}
