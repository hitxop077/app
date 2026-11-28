package com.paytm.android.chat.ui.screen;

import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.viewmodels.VPCContactsSearchVM;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Ncz6mJ {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ List<com.paytm.android.chat.contact.N1vNRFSd> $contacts;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $headers$delegate;
        final /* synthetic */ String $searchQuery;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(String str, List<? extends com.paytm.android.chat.contact.N1vNRFSd> list, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$searchQuery = str;
            this.$contacts = list;
            this.$headers$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$searchQuery, this.$contacts, this.$headers$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$searchQuery.length() == 0 && Ncz6mJ.bsO5Vo(this.$headers$delegate).isEmpty() && !this.$contacts.isEmpty()) {
                androidx.compose.runtime.FjjWA4N fjjWA4N = this.$headers$delegate;
                List<com.paytm.android.chat.contact.N1vNRFSd> list = this.$contacts;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((com.paytm.android.chat.contact.N1vNRFSd) obj2).aXYSYCVY()) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Character chFirstOrNull = StringsKt.firstOrNull(((com.paytm.android.chat.contact.N1vNRFSd) it2.next()).eszJ2B0a());
                    if (chFirstOrNull != null) {
                        arrayList2.add(chFirstOrNull);
                    }
                }
                Ncz6mJ.sMxPLer(fjjWA4N, arrayList2);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class LNd998w extends FunctionReferenceImpl implements Function1 {
        public LNd998w(Object obj) {
            super(1, obj, VPCContactsSearchVM.class, "findPositionForHeading", "findPositionForHeading(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((VPCContactsSearchVM) this.receiver).bbHLTg0(p10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ androidx.activity.EY5bX njNibPNp;

        public MY3jR(androidx.activity.EY5bX eY5bX) {
            this.njNibPNp = eY5bX;
        }

        public static final Unit ivfTYNl(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        public static final Unit zDWsfFRp(androidx.activity.EY5bX eY5bX) {
            if (eY5bX != null) {
                eY5bX.q1ORKN();
            }
            return Unit.INSTANCE;
        }

        public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1988880910, i10, -1, "com.paytm.android.chat.ui.screen.ChatSearchActionBar.<anonymous>.<anonymous> (ChatSearchScreen.kt:285)");
            }
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYa, 0);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYa, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYa.rJCQt16(5004770);
            boolean zANB31q = sFMiYa.aNB31q(this.njNibPNp);
            final androidx.activity.EY5bX eY5bX = this.njNibPNp;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.TEyEX
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Ncz6mJ.MY3jR.zDWsfFRp(eY5bX);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(mY3jR, false, null, (Function0) objSgXstV, 3, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.IWF8xU2q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Ncz6mJ.MY3jR.ivfTYNl((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV2, 1, null), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYa, 0), 0, 2, null), sFMiYa, 0, 56);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ String njNibPNp;

        public N1vNRFSd(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-300784893, i10, -1, "com.paytm.android.chat.ui.screen.VerticalMenus.<anonymous>.<anonymous> (ChatSearchScreen.kt:380)");
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(androidx.compose.material.AL02fFI.eszJ2B0a.eLbhX59K(sFMiYa, androidx.compose.material.AL02fFI.aXYSYCVY).dUI84(), 0L, Ncz6mJ.m7KrVcu(16, sFMiYa, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null);
            androidx.compose.material.HTDmd.aXYSYCVY(this.njNibPNp, null, AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYa, 0, 0, 65530);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
        public RFQ3AA8(Object obj) {
            super(1, obj, VPCContactsSearchVM.class, "searchContacts", "searchContacts(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((VPCContactsSearchVM) this.receiver).xaBTL6e(p10);
        }
    }

    public static final List bsO5Vo(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (List) fjjWA4N.getValue();
    }

    public static final List c1pvtY(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (List) fjjWA4N.getValue();
    }

    public static final void ceTXybVl(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(535610987);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(535610987, i10, -1, "com.paytm.android.chat.ui.screen.LoadingAnimation (ChatSearchScreen.kt:195)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), "animated-loading");
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            com.paytm.android.chat.ui.components.common.NUIvmoc.zDWsfFRp(com.paytm.android.chat.H8UuVVi.paytm_loader, false, false, 0, false, IntCompanionObject.MAX_VALUE, androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR, fxz8mb.GU39Hcg.qLLw0g(100), fxz8mb.GU39Hcg.qLLw0g(57)), sFMiYaMK94T, 1769472, 30);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.SvaBAkIt
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Ncz6mJ.d3penA(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit d3penA(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ceTXybVl(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void eImdmIyv(androidx.compose.runtime.FjjWA4N fjjWA4N, List list) {
        fjjWA4N.setValue(list);
    }

    public static final Unit eTQUrp(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, List contacts) {
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        ArrayList<Character> arrayList = new ArrayList();
        Iterator it2 = contacts.iterator();
        while (it2.hasNext()) {
            Character chFirstOrNull = StringsKt.firstOrNull(((com.paytm.android.chat.contact.N1vNRFSd) it2.next()).eszJ2B0a());
            Character chValueOf = chFirstOrNull != null ? Character.valueOf(Character.toUpperCase(chFirstOrNull.charValue())) : null;
            if (chValueOf != null) {
                arrayList.add(chValueOf);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Character ch2 : arrayList) {
            if (!Character.isLetter(ch2.charValue())) {
                ch2 = (Character) CollectionsKt.lastOrNull(bsO5Vo(fjjWA4N));
            }
            if (ch2 != null) {
                arrayList2.add(ch2);
            }
        }
        eImdmIyv(fjjWA4N2, CollectionsKt.distinct(arrayList2));
        return Unit.INSTANCE;
    }

    public static final Unit egsKh(VPCContactsSearchVM vPCContactsSearchVM, Function2 function2, Function0 function0, Function0 function1, boolean z10, boolean z11, Function0 function3, Function0 function4, Function0 function5, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        gA0EO(vPCContactsSearchVM, function2, function0, function1, z10, z11, function3, function4, function5, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void f4bPf(final androidx.compose.ui.JQAVH jqavh, final boolean z10, final boolean z11, final Function0 function0, final Function0 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Function0 function2;
        int i12;
        int i13;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-736089442);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            function2 = function1;
            i11 |= sFMiYaMK94T.aNB31q(function2) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            function2 = function1;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-736089442, i11, -1, "com.paytm.android.chat.ui.screen.VerticalMenus (ChatSearchScreen.kt:334)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1272666084);
            if (z10) {
                final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_create_new_group, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(5004770);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.PxxW8Q1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Ncz6mJ.myMyVU(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                float f10 = 12;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(mY3jR2, true, (Function1) objSgXstV), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 4, null);
                Kb9URZ kb9URZ = Kb9URZ.eszJ2B0a;
                i12 = 0;
                com.paytm.android.chat.ui.components.chat.N1vNRFSd.eLbhX59K(jqavhUYRSwDm, kb9URZ.eLbhX59K(), kb9URZ.eszJ2B0a(), function0, sFMiYaMK94T, (i11 & 7168) | 432, 0);
                i13 = 5004770;
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g((float) 0.2d), fxz8mb.GU39Hcg.qLLw0g(64), sFMiYaMK94T, 3462, 0);
                sFMiYaMK94T = sFMiYaMK94T;
            } else {
                i12 = 0;
                i13 = 5004770;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1272711755);
            if (z11) {
                final String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_create_split_bill, sFMiYaMK94T, i12);
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(i13);
                boolean zMTWLV2 = sFMiYaMK94T.mTWLV(strAXYSYCVY2);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.KPH7ZX6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Ncz6mJ.sgXstV(strAXYSYCVY2, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(mY3jR3, true, (Function1) objSgXstV2), 0.0f, 1, null);
                float f11 = 12;
                com.paytm.android.chat.ui.components.chat.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhOZ7qYn2, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 4, null), Kb9URZ.eszJ2B0a.aXYSYCVY(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-300784893, true, new N1vNRFSd(strAXYSYCVY2), sFMiYaMK94T, 54), function2, sFMiYaMK94T, ((i11 >> 3) & 7168) | 432, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.S9Hj6Bxi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Ncz6mJ.ydGaB1bU(jqavh, z10, z11, function0, function1, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Y2.HicDZW fk0tr(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return (Y2.HicDZW) qwG7ExJ.getValue();
    }

    public static final void gA0EO(final VPCContactsSearchVM viewModel, final Function2 onContactClicked, final Function0 onCreateNewGroupClick, final Function0 onSplitBillClick, final boolean z10, final boolean z11, final Function0 allowContactAccess, final Function0 navigateToPrivacyPolicy, final Function0 onSearchClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        boolean z12;
        boolean z13;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onContactClicked, "onContactClicked");
        Intrinsics.checkNotNullParameter(onCreateNewGroupClick, "onCreateNewGroupClick");
        Intrinsics.checkNotNullParameter(onSplitBillClick, "onSplitBillClick");
        Intrinsics.checkNotNullParameter(allowContactAccess, "allowContactAccess");
        Intrinsics.checkNotNullParameter(navigateToPrivacyPolicy, "navigateToPrivacyPolicy");
        Intrinsics.checkNotNullParameter(onSearchClick, "onSearchClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(908356590);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(viewModel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onContactClicked) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onCreateNewGroupClick) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onSplitBillClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            z12 = z10;
            i11 |= sFMiYaMK94T.rtsRj(z12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            z12 = z10;
        }
        if ((196608 & i10) == 0) {
            z13 = z11;
            i11 |= sFMiYaMK94T.rtsRj(z13) ? 131072 : 65536;
        } else {
            z13 = z11;
        }
        if ((1572864 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(allowContactAccess) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(navigateToPrivacyPolicy) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onSearchClick) ? 67108864 : 33554432;
        }
        if ((38347923 & i11) == 38347922 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(908356590, i11, -1, "com.paytm.android.chat.ui.screen.ChatSearchScreen (ChatSearchScreen.kt:73)");
            }
            androidx.compose.runtime.QwG7ExJ qwG7ExJAXYSYCVY = androidx.compose.runtime.SvaBAkIt.aXYSYCVY(viewModel.getState(), null, sFMiYaMK94T, 0, 1);
            boolean zDUI84 = fk0tr(qwG7ExJAXYSYCVY).dUI84();
            List listELbhX59K = fk0tr(qwG7ExJAXYSYCVY).eLbhX59K();
            String strZDWsfFRp = fk0tr(qwG7ExJAXYSYCVY).zDWsfFRp();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q = sFMiYaMK94T.aNB31q(viewModel);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new RFQ3AA8(viewModel);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            Function1 function1 = (Function1) ((KFunction) objSgXstV);
            int iIvfTYNl = fk0tr(qwG7ExJAXYSYCVY).ivfTYNl();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(viewModel);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new LNd998w(viewModel);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            int i12 = i11 << 15;
            int i13 = ((i11 << 9) & 57344) | (i12 & 29360128) | (i12 & 234881024) | (i12 & 1879048192);
            int i14 = (i11 >> 15) & 14;
            int i15 = i11 >> 12;
            rtsRj(zDUI84, listELbhX59K, strZDWsfFRp, function1, onContactClicked, iIvfTYNl, (Function1) ((KFunction) objSgXstV2), onCreateNewGroupClick, onSplitBillClick, z12, z13, fk0tr(qwG7ExJAXYSYCVY).osx7Pl0E(), allowContactAccess, navigateToPrivacyPolicy, onSearchClick, sFMiYaMK94T, i13, i14 | (i15 & 896) | (i15 & 7168) | (i15 & 57344));
            sFMiYa2 = sFMiYaMK94T;
            boolean z14 = fk0tr(qwG7ExJAXYSYCVY).zDWsfFRp().length() > 0;
            sFMiYa2.rJCQt16(5004770);
            boolean zANB31q3 = sFMiYa2.aNB31q(viewModel);
            Object objSgXstV3 = sFMiYa2.sgXstV();
            if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.LV4CzgpJ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Ncz6mJ.z3luKc(viewModel);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV3);
            }
            sFMiYa2.uYRSwDm();
            androidx.activity.compose.MY3jR.eszJ2B0a(z14, (Function0) objSgXstV3, sFMiYa2, 0, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.KeEzd6Yp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Ncz6mJ.egsKh(viewModel, onContactClicked, onCreateNewGroupClick, onSplitBillClick, z10, z11, allowContactAccess, navigateToPrivacyPolicy, onSearchClick, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit jAM6dcNA(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        rJCQt16(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit jdF33N(List list, Function2 function2, String str, int i10, Function1 function1, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        n84TFkA9(list, function2, str, i10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final long m7KrVcu(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-1680190522);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1680190522, i11, -1, "com.paytm.android.chat.ui.screen.scaledSp (ChatSearchScreen.kt:415)");
        }
        long jOZ7qYn = fxz8mb.XR9Xco.oZ7qYn(i10 / ((fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).hdY4U1I());
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jOZ7qYn;
    }

    public static final Unit mK94T(Function2 function2, String str, com.paytm.android.chat.contact.N1vNRFSd.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function2.invoke(it2, str);
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(androidx.compose.ui.JQAVH jqavh, Function0 function0, Function0 function1, boolean z10, boolean z11, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        yxejkub(jqavh, function0, function1, z10, z11, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit myMyVU(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.eImdmIyv(semantics, str, null);
        return Unit.INSTANCE;
    }

    public static final void n84TFkA9(final List list, final Function2 function2, final String str, final int i10, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        String str2;
        boolean z10;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(806346263);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(i10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str2 = str;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(806346263, i12, -1, "com.paytm.android.chat.ui.screen.ChatSearchListContent (ChatSearchScreen.kt:218)");
            }
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(CollectionsKt.emptyList(), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(CollectionsKt.emptyList(), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR2.osx7Pl0E();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 11, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            float f11 = 8;
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(24), fxz8mb.GU39Hcg.qLLw0g(4));
            sFMiYaMK94T.rJCQt16(-1633490746);
            int i13 = i12 & 896;
            boolean z11 = ((i12 & 112) == 32) | (i13 == 256);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.DfHk7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Ncz6mJ.mK94T(function2, str, (com.paytm.android.chat.contact.N1vNRFSd.AAnYcst) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function1 function3 = (Function1) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1633490746);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.O4Wup9pT
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Ncz6mJ.eTQUrp(fjjWA4N, fjjWA4N2, (List) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            Function1 function4 = (Function1) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean z12 = (i12 & 7168) == 2048;
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function0() { // from class: com.paytm.android.chat.ui.screen.A1EmNsWL
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(Ncz6mJ.nyeBEo(i10));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            int i14 = i12 & 14;
            int i15 = i12;
            com.paytm.android.chat.ui.components.chat.Jg4Z0Io9.zDWsfFRp(list, function3, jqavhUTIfLNK0, str, function4, (Function0) objSgXstV5, sFMiYaMK94T, ((i12 << 3) & 7168) | i14 | 24960, 0);
            str2 = str;
            sFMiYaMK94T.rJCQt16(-230528280);
            if (str2.length() == 0 && !bsO5Vo(fjjWA4N).isEmpty()) {
                List listBsO5Vo = bsO5Vo(fjjWA4N);
                List listC1pvtY = c1pvtY(fjjWA4N2);
                sFMiYaMK94T.rJCQt16(5004770);
                boolean z13 = (i15 & 57344) == 16384;
                Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (z13 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AWBQ0Hz
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Ncz6mJ.wtGiK9b(function1, ((Character) obj).charValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                com.paytm.android.chat.ui.components.common.W7Cnq5.eLbhX59K(listBsO5Vo, listC1pvtY, (Function1) objSgXstV6, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(mY3jR3, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 7, null), sFMiYaMK94T, 3072, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-230514879);
            if (str2.length() <= 0 || !list.isEmpty()) {
                z10 = false;
            } else {
                androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null), null, false, 3, null), mY3jR2.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 6);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI84);
                Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(46)), sFMiYaMK94T, 6);
                z10 = false;
                com.paytm.android.chat.ui.components.common.AXWzg4r.aXYSYCVY(null, 0, sFMiYaMK94T, 0, 3);
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(-1746271574);
            boolean zANB31q = sFMiYaMK94T.aNB31q(list) | (i13 == 256 ? true : z10);
            Object objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new AAnYcst(str2, list, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(list, (Function2) objSgXstV7, sFMiYaMK94T, i14);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str3 = str2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.XVd5q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Ncz6mJ.jdF33N(list, function2, str3, i10, function1, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oyaOvpOs(boolean z10, List list, String str, Function1 function1, Function2 function2, int i10, Function1 function3, Function0 function0, Function0 function4, boolean z11, boolean z12, boolean z13, Function0 function5, Function0 function6, Function0 function7, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        rtsRj(z10, list, str, function1, function2, i10, function3, function0, function4, z11, z12, z13, function5, function6, function7, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i12));
        return Unit.INSTANCE;
    }

    public static final void rJCQt16(final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1672948339);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1672948339, i12, -1, "com.paytm.android.chat.ui.screen.ChatSearchActionBar (ChatSearchScreen.kt:280)");
            }
            androidx.activity.RNKsLmd rNKsLmdEszJ2B0a = androidx.activity.compose.N1vNRFSd.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, androidx.activity.compose.N1vNRFSd.eLbhX59K);
            androidx.activity.EY5bX onBackPressedDispatcher = rNKsLmdEszJ2B0a != null ? rNKsLmdEszJ2B0a.getOnBackPressedDispatcher() : null;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh, fxz8mb.GU39Hcg.qLLw0g(16));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            com.paytm.android.chat.ui.components.common.AAnYcst.aXYSYCVY(null, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_new_chat, sFMiYaMK94T, 0), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1988880910, true, new MY3jR(onBackPressedDispatcher), sFMiYaMK94T, 54), sFMiYaMK94T, 3072, 5);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.GAJbYy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Ncz6mJ.jAM6dcNA(jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void rtsRj(final boolean z10, final List contacts, final String searchQuery, final Function1 onSearch, final Function2 onContactClick, final int i10, final Function1 scrollToItem, final Function0 onCreateNewGroupClick, final Function0 onSplitBillClick, final boolean z11, final boolean z12, final boolean z13, final Function0 allowContactAccess, final Function0 navigateToPrivacyPolicy, final Function0 onSearchClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        String strAXYSYCVY;
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(onSearch, "onSearch");
        Intrinsics.checkNotNullParameter(onContactClick, "onContactClick");
        Intrinsics.checkNotNullParameter(scrollToItem, "scrollToItem");
        Intrinsics.checkNotNullParameter(onCreateNewGroupClick, "onCreateNewGroupClick");
        Intrinsics.checkNotNullParameter(onSplitBillClick, "onSplitBillClick");
        Intrinsics.checkNotNullParameter(allowContactAccess, "allowContactAccess");
        Intrinsics.checkNotNullParameter(navigateToPrivacyPolicy, "navigateToPrivacyPolicy");
        Intrinsics.checkNotNullParameter(onSearchClick, "onSearchClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1338383908);
        if ((i11 & 6) == 0) {
            i13 = i11 | (sFMiYaMK94T.rtsRj(z10) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(contacts) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(searchQuery) ? 256 : 128;
        }
        int i15 = i11 & 3072;
        int i16 = RedirectTrail.MAX_SERIALIZED_LEN;
        if (i15 == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onSearch) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onContactClick) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i10) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(scrollToItem) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onCreateNewGroupClick) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(onSplitBillClick) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= sFMiYaMK94T.rtsRj(z11) ? 536870912 : 268435456;
        }
        int i17 = i13;
        if ((i12 & 6) == 0) {
            i14 = i12 | (sFMiYaMK94T.rtsRj(z12) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.rtsRj(z13) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(allowContactAccess) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(navigateToPrivacyPolicy)) {
                i16 = 2048;
            }
            i14 |= i16;
        }
        if ((i12 & 24576) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(onSearchClick) ? 16384 : 8192;
        }
        int i18 = i14;
        if ((i17 & 306783379) == 306783378 && (i18 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1338383908, i17, i18, "com.paytm.android.chat.ui.screen.ChatSearchContent (ChatSearchScreen.kt:117)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.PI2oT3rO.ivfTYNl(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null)), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            rJCQt16(null, sFMiYaMK94T, 0, 1);
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i19 = i17 >> 3;
            com.paytm.android.chat.ui.components.common.QChIE25g.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), searchQuery, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_find_by_name_or_number, sFMiYaMK94T, 0), null, false, 0.0f, 0.0f, 0.0f, null, onSearch, onSearchClick, sFMiYaMK94T, (i19 & 112) | 6 | ((i17 << 18) & 1879048192), (i18 >> 12) & 14, 504);
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null);
            int i20 = Kc.AAnYcst.surface1;
            long jRtsRj = AppUtilKt.rtsRj(i20, sFMiYaMK94T, 0);
            float f11 = 24;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhQ1ORKN2, jRtsRj, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            yxejkub(null, onCreateNewGroupClick, onSplitBillClick, z11, z12, sFMiYaMK94T, ((i17 >> 18) & 8176) | ((i18 << 12) & 57344), 1);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), AppUtilKt.rtsRj(i20, sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYa2, 0);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhELbhX59K2);
            Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            sFMiYa2.rJCQt16(1878000083);
            if (z12 || z11) {
                if (searchQuery.length() == 0) {
                    sFMiYa2.rJCQt16(1878004898);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_all_contacts, sFMiYa2, 0);
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(1878007863);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_search_results_from_contacts, sFMiYa2, 0);
                    sFMiYa2.uYRSwDm();
                }
                com.paytm.android.chat.ui.components.common.Lx1jI.eLbhX59K(strAXYSYCVY, null, sFMiYa2, 0, 2);
            }
            sFMiYa2.uYRSwDm();
            if (z10) {
                sFMiYa2.rJCQt16(-1911175784);
                ceTXybVl(sFMiYa2, 0);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-1911097168);
                if (z13) {
                    sFMiYa2.rJCQt16(-1911063409);
                    JjvEnYw.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), (z12 && z11) ? false : true, allowContactAccess, navigateToPrivacyPolicy, sFMiYa2, (i18 & 896) | 6 | (i18 & 7168), 0);
                    sFMiYa2.uYRSwDm();
                } else {
                    sFMiYa2.rJCQt16(-1910682450);
                    int i21 = i17 >> 6;
                    n84TFkA9(contacts, onContactClick, searchQuery, i10, scrollToItem, sFMiYa2, (i19 & 14) | ((i17 >> 9) & 112) | (i17 & 896) | (i21 & 7168) | (i21 & 57344));
                    sFMiYa2.uYRSwDm();
                }
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.JnxaAci
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Ncz6mJ.oyaOvpOs(z10, contacts, searchQuery, onSearch, onContactClick, i10, scrollToItem, onCreateNewGroupClick, onSplitBillClick, z11, z12, z13, allowContactAccess, navigateToPrivacyPolicy, onSearchClick, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void sMxPLer(androidx.compose.runtime.FjjWA4N fjjWA4N, List list) {
        fjjWA4N.setValue(list);
    }

    public static final Unit sgXstV(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.eImdmIyv(semantics, str, null);
        return Unit.INSTANCE;
    }

    public static final Unit wtGiK9b(Function1 function1, char c10) {
        function1.invoke(String.valueOf(c10));
        return Unit.INSTANCE;
    }

    public static final Unit ydGaB1bU(androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, Function0 function0, Function0 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        f4bPf(jqavh, z10, z11, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void yxejkub(androidx.compose.ui.JQAVH jqavh, final Function0 function0, final Function0 function1, final boolean z10, final boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function0 function2;
        boolean z12;
        boolean z13;
        final androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1058583931);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
            function2 = function1;
        } else {
            function2 = function1;
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 3072) == 0) {
                i12 |= sFMiYaMK94T.rtsRj(z12) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
            z13 = z11;
        } else {
            z13 = z11;
            if ((i10 & 24576) == 0) {
                i12 |= sFMiYaMK94T.rtsRj(z13) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh2 = jqavh;
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.ui.JQAVH jqavh3 = jqavh;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1058583931, i12, -1, "com.paytm.android.chat.ui.screen.ChatActions (ChatSearchScreen.kt:304)");
            }
            int i14 = i12 >> 6;
            int i15 = (i12 & 14) | (i14 & 112) | (i14 & 896);
            int i16 = i12 << 6;
            f4bPf(jqavh3, z12, z13, function0, function2, sFMiYaMK94T, i15 | (i16 & 7168) | (i16 & 57344));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.FgkUs1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Ncz6mJ.mTWLV(jqavh2, function0, function1, z10, z11, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit z3luKc(VPCContactsSearchVM vPCContactsSearchVM) {
        vPCContactsSearchVM.xaBTL6e(HKdYpEQOaC.ayEWIVgsCMUIUb);
        return Unit.INSTANCE;
    }

    public static final int nyeBEo(int i10) {
        return i10;
    }
}
