package com.paytmbank.bankmt;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class SUkpKn2 extends androidx.lifecycle.AfGFIA {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static final String eLbhX59K = "SingleLiveEvent";
    public final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public AAnYcst(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public static final Unit ivfTYNl(SUkpKn2 sUkpKn2, androidx.lifecycle.RNKsLmd rNKsLmd, Object obj) {
        if (sUkpKn2.eszJ2B0a.compareAndSet(true, false)) {
            rNKsLmd.onChanged(obj);
        }
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(SUkpKn2 sUkpKn2, androidx.lifecycle.RNKsLmd rNKsLmd, Object obj) {
        if (sUkpKn2.eszJ2B0a.compareAndSet(true, false)) {
            rNKsLmd.onChanged(obj);
        }
    }

    public final void eLbhX59K() {
        postValue(null);
    }

    @Override // androidx.lifecycle.ZKBAd
    public void observe(androidx.lifecycle.RkdvoZ owner, final androidx.lifecycle.RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        hasActiveObservers();
        super.observe(owner, new androidx.lifecycle.RNKsLmd() { // from class: com.paytmbank.bankmt.LoLNhIF
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                SUkpKn2.zDWsfFRp(this.njNibPNp, observer, obj);
            }
        });
    }

    @Override // androidx.lifecycle.ZKBAd
    public void observeForever(final androidx.lifecycle.RNKsLmd observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        hasActiveObservers();
        super.observeForever(new AAnYcst(new Function1() { // from class: com.paytmbank.bankmt.EmRtIy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SUkpKn2.ivfTYNl(this.njNibPNp, observer, obj);
            }
        }));
    }

    @Override // androidx.lifecycle.AfGFIA, androidx.lifecycle.ZKBAd
    public void postValue(Object obj) {
        this.eszJ2B0a.set(true);
        super.postValue(obj);
    }
}
