package androidx.compose.runtime.saveable;

import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.snapshots.JmXmcSi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final int eszJ2B0a = 36;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ String $finalKey;
        final /* synthetic */ RFQ3AA8 $holder;
        final /* synthetic */ Object[] $inputs;
        final /* synthetic */ W7Cnq5 $registry;
        final /* synthetic */ JQAVH $saver;
        final /* synthetic */ Object $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(RFQ3AA8 rfq3aa8, JQAVH jqavh, W7Cnq5 w7Cnq5, String str, Object obj, Object[] objArr) {
            super(0);
            this.$holder = rfq3aa8;
            this.$saver = jqavh;
            this.$registry = w7Cnq5;
            this.$finalKey = str;
            this.$value = obj;
            this.$inputs = objArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m183invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m183invoke() {
            this.$holder.osx7Pl0E(this.$saver, this.$registry, this.$finalKey, this.$value, this.$inputs);
        }
    }

    public static final String aXYSYCVY(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static final Object eLbhX59K(Object[] objArr, JQAVH jqavh, String str, Function0 function0, SFMiYa sFMiYa, int i10, int i11) {
        Object[] objArr2;
        Object obj;
        Object objOsx7Pl0E;
        if ((i11 & 2) != 0) {
            jqavh = Lx1jI.aXYSYCVY();
        }
        JQAVH jqavh2 = jqavh;
        int i12 = i11 & 4;
        Object objInvoke = null;
        if (i12 != 0) {
            str = null;
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(441892779, i10, -1, "androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:70)");
        }
        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        if (str == null || str.length() == 0) {
            str = Integer.toString(iEszJ2B0a, CharsKt.checkRadix(eszJ2B0a));
            Intrinsics.checkNotNullExpressionValue(str, "toString(this, checkRadix(radix))");
        }
        String str2 = str;
        Intrinsics.checkNotNull(jqavh2, "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>");
        W7Cnq5 w7Cnq5 = (W7Cnq5) sFMiYa.gA0EO(HicDZW.zDWsfFRp());
        Object objSgXstV = sFMiYa.sgXstV();
        SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            if (w7Cnq5 != null && (objOsx7Pl0E = w7Cnq5.osx7Pl0E(str2)) != null) {
                objInvoke = jqavh2.aXYSYCVY(objOsx7Pl0E);
            }
            if (objInvoke == null) {
                objInvoke = function0.invoke();
            }
            objArr2 = objArr;
            Object rfq3aa8 = new RFQ3AA8(jqavh2, w7Cnq5, str2, objInvoke, objArr2);
            sFMiYa.z3luKc(rfq3aa8);
            objSgXstV = rfq3aa8;
        } else {
            objArr2 = objArr;
        }
        RFQ3AA8 rfq3aa9 = (RFQ3AA8) objSgXstV;
        Object objZDWsfFRp = rfq3aa9.zDWsfFRp(objArr2);
        if (objZDWsfFRp == null) {
            objZDWsfFRp = function0.invoke();
        }
        boolean zANB31q = sFMiYa.aNB31q(rfq3aa9) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.aNB31q(jqavh2)) || (i10 & 48) == 32) | sFMiYa.aNB31q(w7Cnq5) | sFMiYa.mTWLV(str2) | sFMiYa.aNB31q(objZDWsfFRp) | sFMiYa.aNB31q(objArr2);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            Object[] objArr3 = objArr2;
            obj = objZDWsfFRp;
            Object mY3jR2 = new MY3jR(rfq3aa9, jqavh2, w7Cnq5, str2, obj, objArr3);
            sFMiYa.z3luKc(mY3jR2);
            objSgXstV2 = mY3jR2;
        } else {
            obj = objZDWsfFRp;
        }
        CWlPQz9u.rjljd6i((Function0) objSgXstV2, sFMiYa, 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return obj;
    }

    public static final void zDWsfFRp(W7Cnq5 w7Cnq5, Object obj) {
        String strAXYSYCVY;
        if (obj == null || w7Cnq5.eszJ2B0a(obj)) {
            return;
        }
        if (obj instanceof JmXmcSi) {
            JmXmcSi jmXmcSi = (JmXmcSi) obj;
            if (jmXmcSi.eLbhX59K() == SvaBAkIt.qLLw0g() || jmXmcSi.eLbhX59K() == SvaBAkIt.oyaOvpOs() || jmXmcSi.eLbhX59K() == SvaBAkIt.rJCQt16()) {
                strAXYSYCVY = "MutableState containing " + jmXmcSi.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
            } else {
                strAXYSYCVY = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
            }
        } else {
            strAXYSYCVY = aXYSYCVY(obj);
        }
        throw new IllegalArgumentException(strAXYSYCVY);
    }
}
