package com.paytm.android.chat.ui.screen;

import X7.bmQ.LXsi;
import android.telephony.PhoneNumberUtils;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.MenuItem;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.android.chat.viewmodels.VPCProfile;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class NZ3tK {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ Function0 njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public AAnYcst(Function0 function0, Function0 function1) {
            this.njNibPNp = function0;
            this.vo5p9AUA = function1;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1964589086, i10, -1, "com.paytm.android.chat.ui.screen.CreateContactCard.<anonymous> (ProfileScreen.kt:1179)");
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(Z2.RFQ3AA8.osx7Pl0E(sFMiYa, 0), AppUtilKt.rtsRj(Kc.AAnYcst.brandPrimary, sFMiYa, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g();
            Function0 function0 = this.njNibPNp;
            Function0 function1 = this.vo5p9AUA;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, aAnYcstQLLw0g, sFMiYa, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            Z2.RFQ3AA8.eLbhX59K(null, null, zTkvew3IvfTYNl, new com.paytm.android.chat.GMtmhHQ.MY3jR(com.paytm.android.chat.LksRT6.chat_create_new_contact, null, 2, null), function0, sFMiYa, 0, 3);
            androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 0.0f, 0.0f, 14, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralWeak, sFMiYa, 0), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa, 390, 8);
            Z2.RFQ3AA8.eLbhX59K(null, null, zTkvew3IvfTYNl, new com.paytm.android.chat.GMtmhHQ.MY3jR(com.paytm.android.chat.LksRT6.chat_add_to_existing_contact, null, 2, null), function1, sFMiYa, 0, 3);
            sFMiYa.dUI84();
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
    public static final class AXWzg4r implements Function3 {
        public final /* synthetic */ Function0 njNibPNp;

        public AXWzg4r(Function0 function0) {
            this.njNibPNp = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit eLbhX59K(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(966720154, i10, -1, "com.paytm.android.chat.ui.screen.Toolbar.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:391)");
            }
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.ic_chat_icon, sFMiYa, 0);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_chat, sFMiYa, 0);
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, this.njNibPNp, 3, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.X6H9XP
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.AXWzg4r.eLbhX59K((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV, 1, null), null, null, 0.0f, null, sFMiYa, 0, 120);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements Function3 {
        public final /* synthetic */ Function1 gmzPK;
        public final /* synthetic */ androidx.compose.foundation.layout.Lx1jI njNibPNp;
        public final /* synthetic */ Y2.NUIvmoc vo5p9AUA;

        public Bv3FS(androidx.compose.foundation.layout.Lx1jI lx1jI, Y2.NUIvmoc nUIvmoc, Function1 function1) {
            this.njNibPNp = lx1jI;
            this.vo5p9AUA = nUIvmoc;
            this.gmzPK = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit ivfTYNl(Function1 function1) {
            function1.invoke(Boolean.TRUE);
            return Unit.INSTANCE;
        }

        public static final Unit zDWsfFRp(Y2.NUIvmoc nUIvmoc, androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, nUIvmoc.osx7Pl0E());
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        public final void eLbhX59K(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1286311073, i10, -1, "com.paytm.android.chat.ui.screen.ProfileImageCard.<anonymous>.<anonymous> (ProfileScreen.kt:655)");
            }
            androidx.compose.ui.JQAVH jqavhDUI84 = this.njNibPNp.dUI84(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(96)), r11p5ikb.GU39Hcg.oZ7qYn()), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYa, 0), null, 2, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.uTIfLNK0());
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV = sFMiYa.mTWLV(this.vo5p9AUA);
            final Y2.NUIvmoc nUIvmoc = this.vo5p9AUA;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.D04vrp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.Bv3FS.zDWsfFRp(nUIvmoc, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhDUI84, false, (Function1) objSgXstV, 1, null);
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV2 = sFMiYa.mTWLV(this.gmzPK);
            final Function1 function1 = this.gmzPK;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.SbVH8J
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.Bv3FS.ivfTYNl(function1);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.GU39Hcg.ivfTYNl(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp, false, null, null, (Function0) objSgXstV2, 7, null), NZ3tK.vZ7b2(sFMiYa, 0), r11p5ikb.GU39Hcg.oZ7qYn()), "avatar"), this.vo5p9AUA.osx7Pl0E(), this.vo5p9AUA.zDWsfFRp(), this.vo5p9AUA.eLbhX59K(), 0.0f, null, false, sFMiYa, 0, 112);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eLbhX59K((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function3 {
        public final /* synthetic */ Y2.NUIvmoc njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;

        public GU39Hcg(Y2.NUIvmoc nUIvmoc, Function1 function1) {
            this.njNibPNp = nUIvmoc;
            this.vo5p9AUA = function1;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1888086363, i10, -1, "com.paytm.android.chat.ui.screen.ProfileHeaderCTA.<anonymous> (ProfileScreen.kt:693)");
            }
            PayButtonView.Type typeOZ7qYn = this.njNibPNp.oZ7qYn();
            com.paytm.android.chat.ui.components.chat.bottombar.JmXmcSi.osx7Pl0E(this.njNibPNp.rtsRj(), typeOZ7qYn, this.njNibPNp.dUI84(), this.njNibPNp.rJCQt16(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "pay_button_cta"), true, false, null, this.vo5p9AUA, sFMiYa, 221184, 192);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.QwG7ExJ dNE3s;
        public final /* synthetic */ Function1 fdmP9GD;
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ VPCProfile njNibPNp;
        public final /* synthetic */ androidx.compose.runtime.QwG7ExJ pz7TsV;
        public final /* synthetic */ Function0 vo5p9AUA;
        public final /* synthetic */ Function2 vskcqLTQ;
        public final /* synthetic */ Function0 xINpNt2d;
        public final /* synthetic */ Function1 zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function0 {
            public AAnYcst(Object obj) {
                super(0, obj, VPCProfile.class, "onAccountDetailsClicked", "onAccountDetailsClicked()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m333invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m333invoke() {
                ((VPCProfile) this.receiver).ziEMq();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class Bv3FS extends FunctionReferenceImpl implements Function0 {
            public Bv3FS(Object obj) {
                super(0, obj, VPCProfile.class, "onLeaveGroupClicked", "onLeaveGroupClicked()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m334invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m334invoke() {
                ((VPCProfile) this.receiver).bJqVw();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class GU39Hcg extends FunctionReferenceImpl implements Function0 {
            public GU39Hcg(Object obj) {
                super(0, obj, VPCProfile.class, "onPinToggleClicked", "onPinToggleClicked()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m335invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m335invoke() {
                ((VPCProfile) this.receiver).dalcauvV();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class HicDZW extends FunctionReferenceImpl implements Function1 {
            public HicDZW(Object obj) {
                super(1, obj, VPCProfile.class, "onProfileImageClicked", "onProfileImageClicked(Z)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z10) {
                ((VPCProfile) this.receiver).jU0WYe(z10);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class JQAVH extends FunctionReferenceImpl implements Function0 {
            public JQAVH(Object obj) {
                super(0, obj, VPCProfile.class, "showMoreGroupMembers", "showMoreGroupMembers()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m336invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m336invoke() {
                ((VPCProfile) this.receiver).fgJ48();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class LNd998w extends FunctionReferenceImpl implements Function0 {
            public LNd998w(Object obj) {
                super(0, obj, VPCProfile.class, "onSelfAccountDetailsSectionClick", "onSelfAccountDetailsSectionClick()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m337invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m337invoke() {
                ((VPCProfile) this.receiver).bx8pGa();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class Lx1jI extends FunctionReferenceImpl implements Function2 {
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Y2.SFMiYa) obj, (com.paytm.android.chat.viewmodels.RFQ3AA8) obj2);
                return Unit.INSTANCE;
            }

            public Lx1jI(Object obj) {
                super(2, obj, VPCProfile.class, LXsi.ksL, "onGroupMemberClicked(Lcom/paytm/android/chat/state/GroupMemberUIData;Lcom/paytm/android/chat/viewmodels/MemberType;)V", 0);
            }

            public final void invoke(Y2.SFMiYa p10, com.paytm.android.chat.viewmodels.RFQ3AA8 p11) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                Intrinsics.checkNotNullParameter(p11, "p1");
                ((VPCProfile) this.receiver).iu8f9oI(p10, p11);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR extends FunctionReferenceImpl implements Function0 {
            public MY3jR(Object obj) {
                super(0, obj, VPCProfile.class, "onGetHelpForContactClicked", "onGetHelpForContactClicked()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m338invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m338invoke() {
                ((VPCProfile) this.receiver).mHsPVeZ1();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class N1vNRFSd extends FunctionReferenceImpl implements Function0 {
            public N1vNRFSd(Object obj) {
                super(0, obj, VPCProfile.class, "onInviteViaLinkClicked", "onInviteViaLinkClicked()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m339invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m339invoke() {
                ((VPCProfile) this.receiver).gSaZIdj();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function1 {
            public RFQ3AA8(Object obj) {
                super(1, obj, VPCProfile.class, "onSelfAccountClick", "onSelfAccountClick(Lcom/paytm/android/chat/state/SelfLinkedBanksUIData;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Y2.JmXmcSi) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Y2.JmXmcSi p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                ((VPCProfile) this.receiver).jeZdGEk(p10);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class VVpVRy extends FunctionReferenceImpl implements Function0 {
            public VVpVRy(Object obj) {
                super(0, obj, VPCProfile.class, "onEditGroupName", "onEditGroupName()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m340invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m340invoke() {
                ((VPCProfile) this.receiver).uahdTd();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class W7Cnq5 extends FunctionReferenceImpl implements Function0 {
            public W7Cnq5(Object obj) {
                super(0, obj, VPCProfile.class, "onAddToExistingContact", "onAddToExistingContact()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m341invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m341invoke() {
                ((VPCProfile) this.receiver).jHZuq();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function0 {
            public XbU7b(Object obj) {
                super(0, obj, VPCProfile.class, "onCreateNewContact", "onCreateNewContact()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m342invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m342invoke() {
                ((VPCProfile) this.receiver).aVvcBYIN();
            }
        }

        public Gyx10a(VPCProfile vPCProfile, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function1 function4, Function2 function5, androidx.compose.runtime.QwG7ExJ qwG7ExJ, androidx.compose.runtime.QwG7ExJ qwG7ExJ2) {
            this.njNibPNp = vPCProfile;
            this.vo5p9AUA = function0;
            this.gmzPK = function1;
            this.zYD7SXW6 = function2;
            this.xINpNt2d = function3;
            this.fdmP9GD = function4;
            this.vskcqLTQ = function5;
            this.pz7TsV = qwG7ExJ;
            this.dNE3s = qwG7ExJ2;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Q5YIo it2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            Intrinsics.checkNotNullParameter(it2, "it");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.mTWLV(it2) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2002794655, i11, -1, "com.paytm.android.chat.ui.screen.ProfileScreen.<anonymous> (ProfileScreen.kt:200)");
            }
            if (NZ3tK.xAepMXB(this.pz7TsV)) {
                sFMiYa.rJCQt16(-428661287);
                Ncz6mJ.ceTXybVl(sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-430038927);
                Y2.O5Z56VT6 o5z56vt6H50zL1N = NZ3tK.h50zL1N(this.dNE3s);
                VPCProfile vPCProfile = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q = sFMiYa.aNB31q(vPCProfile);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(vPCProfile);
                    sFMiYa.z3luKc(objSgXstV);
                }
                KFunction kFunction = (KFunction) objSgXstV;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile2 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q2 = sFMiYa.aNB31q(vPCProfile2);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new XbU7b(vPCProfile2);
                    sFMiYa.z3luKc(objSgXstV2);
                }
                KFunction kFunction2 = (KFunction) objSgXstV2;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile3 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q3 = sFMiYa.aNB31q(vPCProfile3);
                Object objSgXstV3 = sFMiYa.sgXstV();
                if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new W7Cnq5(vPCProfile3);
                    sFMiYa.z3luKc(objSgXstV3);
                }
                KFunction kFunction3 = (KFunction) objSgXstV3;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile4 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q4 = sFMiYa.aNB31q(vPCProfile4);
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new GU39Hcg(vPCProfile4);
                    sFMiYa.z3luKc(objSgXstV4);
                }
                KFunction kFunction4 = (KFunction) objSgXstV4;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile5 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q5 = sFMiYa.aNB31q(vPCProfile5);
                Object objSgXstV5 = sFMiYa.sgXstV();
                if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV5 = new HicDZW(vPCProfile5);
                    sFMiYa.z3luKc(objSgXstV5);
                }
                KFunction kFunction5 = (KFunction) objSgXstV5;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile6 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q6 = sFMiYa.aNB31q(vPCProfile6);
                Object objSgXstV6 = sFMiYa.sgXstV();
                if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new JQAVH(vPCProfile6);
                    sFMiYa.z3luKc(objSgXstV6);
                }
                KFunction kFunction6 = (KFunction) objSgXstV6;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile7 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q7 = sFMiYa.aNB31q(vPCProfile7);
                Object objSgXstV7 = sFMiYa.sgXstV();
                if (zANB31q7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Lx1jI(vPCProfile7);
                    sFMiYa.z3luKc(objSgXstV7);
                }
                KFunction kFunction7 = (KFunction) objSgXstV7;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile8 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q8 = sFMiYa.aNB31q(vPCProfile8);
                Object objSgXstV8 = sFMiYa.sgXstV();
                if (zANB31q8 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV8 = new Bv3FS(vPCProfile8);
                    sFMiYa.z3luKc(objSgXstV8);
                }
                KFunction kFunction8 = (KFunction) objSgXstV8;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile9 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q9 = sFMiYa.aNB31q(vPCProfile9);
                Object objSgXstV9 = sFMiYa.sgXstV();
                if (zANB31q9 || objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV9 = new VVpVRy(vPCProfile9);
                    sFMiYa.z3luKc(objSgXstV9);
                }
                KFunction kFunction9 = (KFunction) objSgXstV9;
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Db8eU7XV.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, it2);
                VPCProfile vPCProfile10 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q10 = sFMiYa.aNB31q(vPCProfile10);
                Object objSgXstV10 = sFMiYa.sgXstV();
                if (zANB31q10 || objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV10 = new AAnYcst(vPCProfile10);
                    sFMiYa.z3luKc(objSgXstV10);
                }
                KFunction kFunction10 = (KFunction) objSgXstV10;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile11 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q11 = sFMiYa.aNB31q(vPCProfile11);
                Object objSgXstV11 = sFMiYa.sgXstV();
                if (zANB31q11 || objSgXstV11 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV11 = new RFQ3AA8(vPCProfile11);
                    sFMiYa.z3luKc(objSgXstV11);
                }
                KFunction kFunction11 = (KFunction) objSgXstV11;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile12 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q12 = sFMiYa.aNB31q(vPCProfile12);
                Object objSgXstV12 = sFMiYa.sgXstV();
                if (zANB31q12 || objSgXstV12 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV12 = new LNd998w(vPCProfile12);
                    sFMiYa.z3luKc(objSgXstV12);
                }
                KFunction kFunction12 = (KFunction) objSgXstV12;
                sFMiYa.uYRSwDm();
                VPCProfile vPCProfile13 = this.njNibPNp;
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q13 = sFMiYa.aNB31q(vPCProfile13);
                Object objSgXstV13 = sFMiYa.sgXstV();
                if (zANB31q13 || objSgXstV13 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV13 = new N1vNRFSd(vPCProfile13);
                    sFMiYa.z3luKc(objSgXstV13);
                }
                sFMiYa.uYRSwDm();
                NZ3tK.r5PETn(o5z56vt6H50zL1N, jqavhRjljd6i, this.vo5p9AUA, this.gmzPK, (Function0) kFunction, (Function0) kFunction2, (Function0) kFunction3, (Function0) kFunction4, (Function1) kFunction5, this.zYD7SXW6, (Function0) kFunction6, this.xINpNt2d, (Function2) kFunction7, (Function0) kFunction8, (Function0) kFunction9, this.fdmP9GD, (Function0) kFunction10, (Function1) kFunction11, this.vskcqLTQ, (Function0) kFunction12, (Function0) ((KFunction) objSgXstV13), sFMiYa, 0, 0, 0, 0);
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Q5YIo) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Function3 {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ Function1 njNibPNp;
        public final /* synthetic */ MenuItem vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ String njNibPNp;

            public MY3jR(String str) {
                this.njNibPNp = str;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1537935467, i10, -1, "com.paytm.android.chat.ui.screen.ProfileHeaderCTA.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:722)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(8));
                String str = this.njNibPNp;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYa, 0);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQLLw0g);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "channel_cta_text"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textUniversalLight, sFMiYa, 0), Ncz6mJ.m7KrVcu(14, sFMiYa, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa, 48, 0, 65532);
                sFMiYa.dUI84();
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

        public HicDZW(Function1 function1, MenuItem menuItem, String str) {
            this.njNibPNp = function1;
            this.vo5p9AUA = menuItem;
            this.gmzPK = str;
        }

        public static final Unit eLbhX59K(Function1 function1, MenuItem menuItem) {
            function1.invoke(menuItem.getDeeplink());
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(313151086, i10, -1, "com.paytm.android.chat.ui.screen.ProfileHeaderCTA.<anonymous>.<anonymous> (ProfileScreen.kt:711)");
            }
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(36));
            sFMiYa.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYa.mTWLV(this.njNibPNp) | sFMiYa.mTWLV(this.vo5p9AUA);
            final Function1 function1 = this.njNibPNp;
            final MenuItem menuItem = this.vo5p9AUA;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.GSI43m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.HicDZW.eLbhX59K(function1, menuItem);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhRjljd6i, false, null, (Function0) objSgXstV, 3, null), "channel_cta"), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(18)), AppUtilKt.rtsRj(Kc.AAnYcst.brandPrimary, sFMiYa, 0), 0L, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1537935467, true, new MY3jR(this.gmzPK), sFMiYa, 54), sFMiYa, 1572864, 56);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isScaled$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$isScaled$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new JQAVH(this.$isScaled$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NZ3tK.cNOKsX(this.$isScaled$delegate, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 implements Function2 {
        public final /* synthetic */ Y2.ZKBAd njNibPNp;

        public Jg4Z0Io9(Y2.ZKBAd zKBAd) {
            this.njNibPNp = zKBAd;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            double d10;
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1970268903, i10, -1, "com.paytm.android.chat.ui.screen.VerifiedDetailsCard.<anonymous> (ProfileScreen.kt:990)");
            }
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g();
            Y2.ZKBAd zKBAd = this.njNibPNp;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, aAnYcstQLLw0g, sFMiYa, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            if (zKBAd.dUI84()) {
                sFMiYa.rJCQt16(-1395666233);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa, 6);
                NZ3tK.kuaYnerb(com.paytm.android.chat.LksRT6.chat_business_name, zKBAd.ivfTYNl(), sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else if (zKBAd.osx7Pl0E()) {
                sFMiYa.rJCQt16(-1395371144);
                NZ3tK.elpzZmY(zKBAd.ivfTYNl(), sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-1395275447);
                NZ3tK.r1Qlf(zKBAd.ivfTYNl(), sFMiYa, 0);
                sFMiYa.uYRSwDm();
            }
            String strAXYSYCVY = zKBAd.aXYSYCVY();
            sFMiYa.rJCQt16(-1707569847);
            if (strAXYSYCVY.length() > 0) {
                d10 = 0.5d;
                i11 = 1;
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(12), 6, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralWeak, sFMiYa, 0), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa, 390, 8);
                NZ3tK.kuaYnerb(com.paytm.android.chat.LksRT6.chat_address, strAXYSYCVY, sFMiYa, 0);
            } else {
                i11 = 1;
                d10 = 0.5d;
            }
            sFMiYa.uYRSwDm();
            String strELbhX59K = zKBAd.eLbhX59K();
            sFMiYa.rJCQt16(-1707549958);
            if (strELbhX59K.length() > 0) {
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, i11, null), fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(12), 6, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralWeak, sFMiYa, 0), fxz8mb.GU39Hcg.qLLw0g((float) d10), 0.0f, sFMiYa, 390, 8);
                NZ3tK.kuaYnerb(com.paytm.android.chat.LksRT6.chat_linked_bank, strELbhX59K, sFMiYa, 0);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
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
    public static final class JmXmcSi implements Function3 {
        public final /* synthetic */ Y2.NUIvmoc njNibPNp;

        public JmXmcSi(Y2.NUIvmoc nUIvmoc) {
            this.njNibPNp = nUIvmoc;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit eLbhX59K() {
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1433942436, i10, -1, "com.paytm.android.chat.ui.screen.ToolbarAnimateVisibilityRow.<anonymous> (ProfileScreen.kt:427)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR, null, false, 3, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.PwmNtje
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.JmXmcSi.eLbhX59K();
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhETQUrp, false, null, null, (Function0) objSgXstV, 6, null);
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
            Y2.NUIvmoc nUIvmoc = this.njNibPNp;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            com.paytm.android.chat.ui.components.chat.Bv3FS.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(48)), r11p5ikb.GU39Hcg.oZ7qYn()), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYa, 0), null, 2, null), nUIvmoc.osx7Pl0E(), nUIvmoc.zDWsfFRp(), nUIvmoc.eLbhX59K(), 0.0f, sFMiYa, 0, 16);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYa, 6);
            androidx.compose.material.HTDmd.aXYSYCVY(nUIvmoc.osx7Pl0E(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(NZ3tK.p5ixf7A(sFMiYa, 0), 0L, Ncz6mJ.m7KrVcu(18, sFMiYa, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null), sFMiYa, 0, 3120, 55294);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function2 {
        public final /* synthetic */ Function2 fdmP9GD;
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ Y2.VVpVRy njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;
        public final /* synthetic */ Function0 xINpNt2d;
        public final /* synthetic */ List zYD7SXW6;

        public LNd998w(Y2.VVpVRy vVpVRy, Function0 function0, Function0 function1, List list, Function0 function2, Function2 function3) {
            this.njNibPNp = vVpVRy;
            this.vo5p9AUA = function0;
            this.gmzPK = function1;
            this.zYD7SXW6 = list;
            this.xINpNt2d = function2;
            this.fdmP9GD = function3;
        }

        public static final Unit dUI84(Function2 function2, Y2.SFMiYa sFMiYa, Y2.VVpVRy vVpVRy, Y2.SFMiYa it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            function2.invoke(sFMiYa, vVpVRy.zDWsfFRp());
            return Unit.INSTANCE;
        }

        public static final String ivfTYNl(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return (String) qwG7ExJ.getValue();
        }

        public static final Unit oZ7qYn(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        public static final String osx7Pl0E(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return (String) qwG7ExJ.getValue();
        }

        public static final Unit rjljd6i(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* JADX WARN: Type inference failed for: r12v6, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r12v8 */
        /* JADX WARN: Type inference failed for: r18v5 */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v11, types: [int] */
        /* JADX WARN: Type inference failed for: r7v17 */
        public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            ?? r12;
            float f10;
            Object obj;
            int i11;
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(932093204, i10, -1, "com.paytm.android.chat.ui.screen.GroupMembersList.<anonymous>.<anonymous> (ProfileScreen.kt:1540)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f11 = 10;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 7, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = mY3jR2.qLLw0g();
            Y2.VVpVRy vVpVRy = this.njNibPNp;
            Function0 function0 = this.vo5p9AUA;
            Function0 function1 = this.gmzPK;
            List list = this.zYD7SXW6;
            final Function0 function2 = this.xINpNt2d;
            Function2 function3 = this.fdmP9GD;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, aAnYcstQLLw0g, sFMiYa, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            int iOsx7Pl0E = vVpVRy.osx7Pl0E();
            float f12 = 16;
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f11));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQLLw0g);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            int i12 = com.paytm.android.chat.LksRT6.chat_number_of_members;
            Y2.VVpVRy vVpVRy2 = vVpVRy;
            Function2 function4 = function3;
            androidx.compose.material.HTDmd.aXYSYCVY(ivfTYNl(com.paytm.android.chat.ItX6BnZf.dUI84(i12, new Object[]{String.valueOf(iOsx7Pl0E)}, sFMiYa, 0)), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), iOsx7Pl0E + "_" + i12), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, NZ3tK.i8UtiT(sFMiYa, 0), sFMiYa, 0, 1572864, 65532);
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            sFMiYa2.dUI84();
            sFMiYa2.rJCQt16(193918213);
            if (vVpVRy2.ivfTYNl()) {
                NZ3tK.cn2fu(com.paytm.android.chat.AXWzg4r.ic_add, com.paytm.android.chat.LksRT6.chat_add_new_members, function0, null, sFMiYa, 0, 8);
                sFMiYa2 = sFMiYa;
                r12 = 0;
                f10 = 0.0f;
                obj = null;
                i11 = 1;
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYa2, 0), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa2, 390, 8);
            } else {
                r12 = 0;
                f10 = 0.0f;
                obj = null;
                i11 = 1;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(193936012);
            if (vVpVRy2.oZ7qYn()) {
                NZ3tK.cn2fu(com.paytm.android.chat.AXWzg4r.chat_ic_invite_via_link, com.paytm.android.chat.LksRT6.chat_invite_via_link, function1, null, sFMiYa, 0, 8);
                sFMiYa2 = sFMiYa;
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, f10, i11, obj), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralWeak, sFMiYa2, r12), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa2, 390, 8);
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(193954665);
            ?? r10 = r12;
            for (Object obj2 : list) {
                int i13 = r10 + 1;
                if (r10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final Y2.SFMiYa sFMiYa3 = (Y2.SFMiYa) obj2;
                sFMiYa2.rJCQt16(-1746271574);
                final Function2 function5 = function4;
                final Y2.VVpVRy vVpVRy3 = vVpVRy2;
                boolean zMTWLV = sFMiYa2.mTWLV(function5) | sFMiYa2.mTWLV(sFMiYa3) | sFMiYa2.mTWLV(vVpVRy3);
                Object objSgXstV = sFMiYa2.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.FUFQHvXg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return NZ3tK.LNd998w.dUI84(function5, sFMiYa3, vVpVRy3, (Y2.SFMiYa) obj3);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV);
                }
                sFMiYa2.uYRSwDm();
                vVpVRy2 = vVpVRy3;
                NZ3tK.dhljW(sFMiYa3, null, (Function1) objSgXstV, sFMiYa, 0, 2);
                sFMiYa2 = sFMiYa;
                sFMiYa2.rJCQt16(193962552);
                if (r10 < list.size() - i11 || list.size() != vVpVRy2.osx7Pl0E()) {
                    androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, f10, i11, obj), fxz8mb.GU39Hcg.qLLw0g(72), 0.0f, 0.0f, 0.0f, 14, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralWeak, sFMiYa2, r12), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa2, 390, 8);
                }
                sFMiYa2.uYRSwDm();
                r10 = i13;
                function4 = function5;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(193979411);
            if (!vVpVRy2.dUI84() && vVpVRy2.rjljd6i()) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, f10, i11, obj), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f11));
                sFMiYa2.rJCQt16(5004770);
                boolean zMTWLV2 = sFMiYa2.mTWLV(function2);
                Object objSgXstV2 = sFMiYa2.sgXstV();
                if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AZpXlk8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.LNd998w.oZ7qYn(function2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhQLLw0g2, false, null, (Function0) objSgXstV2, 3, null);
                sFMiYa2.rJCQt16(1849434622);
                Object objSgXstV3 = sFMiYa2.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.DztMZac
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return NZ3tK.LNd998w.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj3);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV3);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, r12, (Function1) objSgXstV3, i11, obj);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa2, 48);
                int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, r12);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
                Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
                androidx.compose.material.HTDmd.aXYSYCVY(osx7Pl0E(com.paytm.android.chat.ItX6BnZf.dUI84(com.paytm.android.chat.LksRT6.chat_more_members, new Object[]{Integer.valueOf(vVpVRy2.osx7Pl0E() - 5)}, sFMiYa2, r12)), androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR4, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(NZ3tK.i8UtiT(sFMiYa2, r12), 0L, Ncz6mJ.m7KrVcu(14, sFMiYa2, 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777213, null), sFMiYa, 0, 0, 65532);
                androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chevron_down, sFMiYa, r12 == true ? 1 : 0), null, null, 0L, sFMiYa, 48, 12);
                sFMiYa.dUI84();
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Function2 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N fdmP9GD;
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ Y2.NUIvmoc njNibPNp;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ Function1 xINpNt2d;
        public final /* synthetic */ Function1 zYD7SXW6;

        public Lx1jI(Y2.NUIvmoc nUIvmoc, boolean z10, Function0 function0, Function1 function1, Function1 function2, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = nUIvmoc;
            this.vo5p9AUA = z10;
            this.gmzPK = function0;
            this.zYD7SXW6 = function1;
            this.xINpNt2d = function2;
            this.fdmP9GD = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1183084238, i10, -1, "com.paytm.android.chat.ui.screen.ProfileImageCard.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:626)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
            Y2.NUIvmoc nUIvmoc = this.njNibPNp;
            boolean z10 = this.vo5p9AUA;
            Function0 function0 = this.gmzPK;
            Function1 function1 = this.zYD7SXW6;
            Function1 function2 = this.xINpNt2d;
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.fdmP9GD;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), aAnYcstDUI84, sFMiYa, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOZ7qYn);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(64)), sFMiYa, 6);
            NZ3tK.aB0u11(nUIvmoc, z10, function0, sFMiYa, 0);
            NZ3tK.ax4dV(nUIvmoc, NZ3tK.pIeOLUO0(fjjWA4N), function1, function2, sFMiYa, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(20)), sFMiYa, 6);
            sFMiYa.rJCQt16(-2083506927);
            if (nUIvmoc.q1ORKN()) {
                NZ3tK.yiLiUsMh(sFMiYa, 0);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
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
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ Function2 gmzPK;
        public final /* synthetic */ Y2.N1vNRFSd njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        /* JADX INFO: renamed from: com.paytm.android.chat.ui.screen.NZ3tK$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1010MY3jR implements Function3 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
            public final /* synthetic */ Y2.N1vNRFSd njNibPNp;
            public final /* synthetic */ Function2 vo5p9AUA;

            public C1010MY3jR(Y2.N1vNRFSd n1vNRFSd, Function2 function2, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = n1vNRFSd;
                this.vo5p9AUA = function2;
                this.gmzPK = fjjWA4N;
            }

            public static final Unit dUI84(Function2 function2, Y2.N1vNRFSd n1vNRFSd, String str) {
                function2.invoke(n1vNRFSd.osx7Pl0E(), str);
                return Unit.INSTANCE;
            }

            public static final Unit ivfTYNl(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, MY3jR.ivfTYNl(fjjWA4N));
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(Function2 function2, Y2.N1vNRFSd n1vNRFSd, String str) {
                function2.invoke(n1vNRFSd.zDWsfFRp(), str);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                zDWsfFRp((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void zDWsfFRp(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR;
                final Function2 function2;
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-304278017, i10, -1, "com.paytm.android.chat.ui.screen.AccountDetailsCard.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:1276)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR2, AppUtilKt.rtsRj(Kc.AAnYcst.backgroundOffset2Weak, sFMiYa, 0), null, 2, null);
                Y2.N1vNRFSd n1vNRFSd = this.njNibPNp;
                Function2 function3 = this.vo5p9AUA;
                final androidx.compose.runtime.FjjWA4N fjjWA4N = this.gmzPK;
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd2.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYa, 0);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                final String str = (String) com.paytm.android.chat.ItX6BnZf.eLbhX59K(new com.paytm.android.chat.GMtmhHQ.MY3jR(com.paytm.android.chat.LksRT6.chat_account_number, null, 2, null), sFMiYa, 0).getValue();
                final String str2 = (String) com.paytm.android.chat.ItX6BnZf.eLbhX59K(new com.paytm.android.chat.GMtmhHQ.MY3jR(com.paytm.android.chat.LksRT6.chat_ifsc, null, 2, null), sFMiYa, 0).getValue();
                float f10 = 16;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null);
                int i11 = Kc.AAnYcst.textNeutralModerate;
                final Y2.N1vNRFSd n1vNRFSd3 = n1vNRFSd;
                androidx.compose.material.HTDmd.aXYSYCVY(str, jqavhUYRSwDm, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(i11, sFMiYa, 0), com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(14, sFMiYa, 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYa, 0, 0, 65532);
                androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null), null, false, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR3.rjljd6i(), sFMiYa, 48);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhETQUrp);
                Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null);
                sFMiYa.rJCQt16(5004770);
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR5.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.QFe8e
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.MY3jR.C1010MY3jR.ivfTYNl(fjjWA4N, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl, false, (Function1) objSgXstV, 1, null);
                String strZDWsfFRp = n1vNRFSd3.zDWsfFRp();
                androidx.compose.ui.text.style.AXWzg4r.MY3jR mY3jR6 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a;
                androidx.compose.material.HTDmd.aXYSYCVY(strZDWsfFRp, jqavhZDWsfFRp2, 0L, 0L, null, null, null, 0L, null, null, 0L, mY3jR6.aXYSYCVY(), false, 1, 0, null, Z2.RFQ3AA8.osx7Pl0E(sFMiYa, 0), sFMiYa, 0, 1575984, 55292);
                sFMiYa.rJCQt16(-1358112251);
                if (n1vNRFSd3.ivfTYNl()) {
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.copy, sFMiYa, 0);
                    String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_copy, sFMiYa, 0);
                    mY3jR = mY3jR2;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10));
                    String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_copy_account_number, sFMiYa, 0);
                    sFMiYa.rJCQt16(-1746271574);
                    function2 = function3;
                    boolean zMTWLV = sFMiYa.mTWLV(function2) | sFMiYa.mTWLV(n1vNRFSd3) | sFMiYa.mTWLV(str);
                    Object objSgXstV2 = sFMiYa.sgXstV();
                    if (zMTWLV || objSgXstV2 == mY3jR5.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.Z0E0Z
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.MY3jR.C1010MY3jR.osx7Pl0E(function2, n1vNRFSd3, str);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    sFMiYa.uYRSwDm();
                    n1vNRFSd3 = n1vNRFSd3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhJAM6dcNA, false, strAXYSYCVY2, (Function0) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYa, 0), sFMiYa, 0, 0);
                } else {
                    mY3jR = mY3jR2;
                    function2 = function3;
                }
                sFMiYa.uYRSwDm();
                sFMiYa.dUI84();
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralWeak, sFMiYa, 0), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa, 390, 8);
                androidx.compose.ui.JQAVH.MY3jR mY3jR7 = mY3jR;
                final Function2 function4 = function2;
                androidx.compose.material.HTDmd.aXYSYCVY(str2, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(i11, sFMiYa, 0), com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(14, sFMiYa, 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYa, 0, 0, 65532);
                androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null), null, false, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR3.rjljd6i(), sFMiYa, 48);
                int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhETQUrp2);
                Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                androidx.compose.material.HTDmd.aXYSYCVY(n1vNRFSd3.osx7Pl0E(), androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR7, 1.0f, false, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, mY3jR6.aXYSYCVY(), false, 1, 0, null, Z2.RFQ3AA8.osx7Pl0E(sFMiYa, 0), sFMiYa, 0, 1575984, 55292);
                sFMiYa.rJCQt16(-929018035);
                if (n1vNRFSd3.ivfTYNl()) {
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.copy, sFMiYa, 0);
                    String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_copy, sFMiYa, 0);
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f10));
                    String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_copy_ifsc_code, sFMiYa, 0);
                    sFMiYa.rJCQt16(-1746271574);
                    final Y2.N1vNRFSd n1vNRFSd4 = n1vNRFSd3;
                    boolean zMTWLV2 = sFMiYa.mTWLV(function4) | sFMiYa.mTWLV(n1vNRFSd4) | sFMiYa.mTWLV(str2);
                    Object objSgXstV3 = sFMiYa.sgXstV();
                    if (zMTWLV2 || objSgXstV3 == mY3jR5.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.HhNhs
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.MY3jR.C1010MY3jR.dUI84(function4, n1vNRFSd4, str2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    sFMiYa.uYRSwDm();
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K2, strAXYSYCVY3, com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhJAM6dcNA2, false, strAXYSYCVY4, (Function0) objSgXstV3, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYa, 0), sFMiYa, 0, 0);
                }
                sFMiYa.uYRSwDm();
                sFMiYa.dUI84();
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public MY3jR(Y2.N1vNRFSd n1vNRFSd, Function0 function0, Function2 function2) {
            this.njNibPNp = n1vNRFSd;
            this.vo5p9AUA = function0;
            this.gmzPK = function2;
        }

        public static final Unit dUI84(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.INSTANCE;
        }

        public static final String ivfTYNl(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return (String) fjjWA4N.getValue();
        }

        public static final Unit osx7Pl0E(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            String strAXYSYCVY;
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(226825009, i10, -1, "com.paytm.android.chat.ui.screen.AccountDetailsCard.<anonymous> (ProfileScreen.kt:1223)");
            }
            String str = (String) com.paytm.android.chat.ItX6BnZf.eLbhX59K(new com.paytm.android.chat.GMtmhHQ.MY3jR(com.paytm.android.chat.LksRT6.chat_account_details, null, 2, null), sFMiYa, 0).getValue();
            final String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_account_details_section, sFMiYa, 0);
            sFMiYa.rJCQt16(1849434622);
            Y2.N1vNRFSd n1vNRFSd = this.njNibPNp;
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                StringBuilder sb2 = new StringBuilder();
                String strZDWsfFRp = n1vNRFSd.zDWsfFRp();
                for (int i11 = 0; i11 < strZDWsfFRp.length(); i11++) {
                    sb2.append(strZDWsfFRp.charAt(i11));
                    sb2.append(" ");
                }
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(sb2.toString(), null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = mY3jR.qLLw0g();
            Y2.N1vNRFSd n1vNRFSd3 = this.njNibPNp;
            Function0 function0 = this.vo5p9AUA;
            Function2 function2 = this.gmzPK;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, aAnYcstQLLw0g, sFMiYa, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV = sFMiYa.mTWLV(strAXYSYCVY2);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QLQNwrw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.MY3jR.osx7Pl0E(strAXYSYCVY2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn, false, (Function1) objSgXstV2, 1, null);
            if (n1vNRFSd3.dUI84()) {
                sFMiYa.rJCQt16(-1265712711);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_hide_account_details, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-1265709245);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_expand_and_see_account_details, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            }
            float f10 = 12;
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhZDWsfFRp, false, strAXYSYCVY, function0, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10)), null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR.rjljd6i(), sFMiYa, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhETQUrp);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.CzMj7lJ
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.MY3jR.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhIvfTYNl, (Function1) objSgXstV3), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, Z2.RFQ3AA8.osx7Pl0E(sFMiYa, 0), sFMiYa, 0, 1575984, 55292);
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_down, sFMiYa, 0), null, androidx.compose.ui.draw.Gyx10a.eszJ2B0a(mY3jR2, n1vNRFSd3.dUI84() ? 180.0f : 0.0f), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralMedium, sFMiYa, 0), sFMiYa, 48, 0);
            sFMiYa.dUI84();
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, n1vNRFSd3.dUI84(), null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-304278017, true, new C1010MY3jR(n1vNRFSd3, function2, fjjWA4N), sFMiYa, 54), sFMiYa, 1572870, 30);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ Function0 njNibPNp;

        public N1vNRFSd(Function0 function0) {
            this.njNibPNp = function0;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1750716648, i10, -1, "com.paytm.android.chat.ui.screen.LeaveGroupCard.<anonymous> (ProfileScreen.kt:1134)");
            }
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g();
            Function0 function0 = this.njNibPNp;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, aAnYcstQLLw0g, sFMiYa, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            Z2.RFQ3AA8.eLbhX59K(null, null, null, new com.paytm.android.chat.GMtmhHQ.MY3jR(com.paytm.android.chat.LksRT6.chat_leave_group, null, 2, null), function0, sFMiYa, 0, 7);
            sFMiYa.dUI84();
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
    public static final class NUIvmoc implements Function2 {
        public final /* synthetic */ List gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;
        public final /* synthetic */ Function1 zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function3 {
            public final /* synthetic */ List njNibPNp;
            public final /* synthetic */ Function1 vo5p9AUA;

            public MY3jR(List list, Function1 function1) {
                this.njNibPNp = list;
                this.vo5p9AUA = function1;
            }

            public static final Unit dUI84(androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
                return Unit.INSTANCE;
            }

            public static final Unit oZ7qYn(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(Function1 function1, Y2.JmXmcSi jmXmcSi) {
                function1.invoke(jmXmcSi);
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(Y2.JmXmcSi jmXmcSi, androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, jmXmcSi.aXYSYCVY());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                ivfTYNl((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Type inference failed for: r3v1 */
            /* JADX WARN: Type inference failed for: r3v13 */
            /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
            public final void ivfTYNl(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                boolean z10;
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
                int i11 = 1;
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-901759592, i10, -1, "com.paytm.android.chat.ui.screen.SelfLinkedAccountsCard.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:1444)");
                }
                ?? r10 = 0;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, AppUtilKt.rtsRj(Kc.AAnYcst.backgroundOffset2Weak, sFMiYa2, 0), null, 2, null);
                androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g();
                List list = this.njNibPNp;
                final Function1 function1 = this.vo5p9AUA;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(xbU7bAXYSYCVY, aAnYcstQLLw0g, sFMiYa2, 54);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYa2.rJCQt16(-1248198351);
                int i12 = 0;
                for (Object obj : list) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final Y2.JmXmcSi jmXmcSi = (Y2.JmXmcSi) obj;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    float f10 = 16;
                    androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, i11, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10)), null, r10, 3, null);
                    sFMiYa2.rJCQt16(-1633490746);
                    boolean zMTWLV = sFMiYa2.mTWLV(function1) | sFMiYa2.mTWLV(jmXmcSi);
                    Object objSgXstV = sFMiYa2.sgXstV();
                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.ER8B1J
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.NUIvmoc.MY3jR.osx7Pl0E(function1, jmXmcSi);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhETQUrp, false, null, (Function0) objSgXstV, 3, null);
                    sFMiYa2.rJCQt16(1849434622);
                    Object objSgXstV2 = sFMiYa2.sgXstV();
                    androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.PYjlD
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return NZ3tK.NUIvmoc.MY3jR.dUI84((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, r10, (Function1) objSgXstV2, i11, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR4.rjljd6i(), sFMiYa2, 48);
                    int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                    Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(bcXKTU.eLbhX59K(mY3jR2, mY3jR4.q1ORKN()), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f10));
                    sFMiYa2.rJCQt16(1849434622);
                    Object objSgXstV3 = sFMiYa2.sgXstV();
                    if (objSgXstV3 == mY3jR3.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.MYv3LMK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return NZ3tK.NUIvmoc.MY3jR.oZ7qYn((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV3);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV3);
                    int i14 = i12;
                    String strELbhX59K = jmXmcSi.eLbhX59K();
                    Acgsei acgsei = Acgsei.eszJ2B0a;
                    List list2 = list;
                    Function1 function2 = function1;
                    hicDZW.oZ7qYn(strELbhX59K, null, null, "", jqavhEszJ2B0a, acgsei.osx7Pl0E(), acgsei.ivfTYNl(), null, null, 0.0f, null, null, sFMiYa, 1772544, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3974);
                    androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null);
                    sFMiYa.rJCQt16(5004770);
                    boolean zMTWLV2 = sFMiYa.mTWLV(jmXmcSi);
                    Object objSgXstV4 = sFMiYa.sgXstV();
                    if (zMTWLV2 || objSgXstV4 == mY3jR3.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.SQB1Upd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return NZ3tK.NUIvmoc.MY3jR.rjljd6i(jmXmcSi, (androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV4);
                    }
                    sFMiYa.uYRSwDm();
                    androidx.compose.material.HTDmd.aXYSYCVY(jmXmcSi.aXYSYCVY(), androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl, false, (Function1) objSgXstV4, 1, null), fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, Z2.RFQ3AA8.osx7Pl0E(sFMiYa, 0), sFMiYa, 0, 1572864, 65532);
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_right, sFMiYa, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), fxz8mb.GU39Hcg.qLLw0g(f10)), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYa, 0), sFMiYa, 432, 0);
                    sFMiYa.dUI84();
                    sFMiYa.rJCQt16(-1248104133);
                    if (i14 < list2.size() - 1) {
                        z10 = false;
                        androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralWeak, sFMiYa, 0), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), 0.0f, sFMiYa, 390, 8);
                    } else {
                        z10 = false;
                    }
                    sFMiYa.uYRSwDm();
                    sFMiYa2 = sFMiYa;
                    i11 = 1;
                    r10 = z10;
                    i12 = i13;
                    list = list2;
                    function1 = function2;
                }
                sFMiYa.uYRSwDm();
                sFMiYa.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public NUIvmoc(boolean z10, Function0 function0, List list, Function1 function1) {
            this.njNibPNp = z10;
            this.vo5p9AUA = function0;
            this.gmzPK = list;
            this.zYD7SXW6 = function1;
        }

        public static final Unit dUI84(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            return Unit.INSTANCE;
        }

        public static final Unit ivfTYNl(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
            return Unit.INSTANCE;
        }

        public static final Unit osx7Pl0E(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            String strAXYSYCVY;
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1609224742, i10, -1, "com.paytm.android.chat.ui.screen.SelfLinkedAccountsCard.<anonymous> (ProfileScreen.kt:1397)");
            }
            String str = (String) com.paytm.android.chat.ItX6BnZf.eLbhX59K(new com.paytm.android.chat.GMtmhHQ.MY3jR(com.paytm.android.chat.LksRT6.chat_account_details, null, 2, null), sFMiYa, 0).getValue();
            final String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_account_details_section, sFMiYa, 0);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = mY3jR.qLLw0g();
            boolean z10 = this.njNibPNp;
            final Function0 function0 = this.vo5p9AUA;
            List list = this.gmzPK;
            Function1 function1 = this.zYD7SXW6;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, aAnYcstQLLw0g, sFMiYa, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV = sFMiYa.mTWLV(strAXYSYCVY2);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.VsPVe
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.NUIvmoc.ivfTYNl(strAXYSYCVY2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOZ7qYn, false, (Function1) objSgXstV, 1, null);
            if (z10) {
                sFMiYa.rJCQt16(1101557154);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_hide_account_details, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(1101560620);
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_expand_and_see_account_details, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            }
            String str2 = strAXYSYCVY;
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV2 = sFMiYa.mTWLV(function0);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.TtSjNo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.NUIvmoc.osx7Pl0E(function0);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhZDWsfFRp, false, str2, (Function0) objSgXstV2, 1, null);
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhQ1ORKN, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10)), null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.rjljd6i(), sFMiYa, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhETQUrp);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.Htm2j0A
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.NUIvmoc.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhIvfTYNl, (Function1) objSgXstV3), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, Z2.RFQ3AA8.osx7Pl0E(sFMiYa, 0), sFMiYa, 0, 1575984, 55292);
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.chevron_down, sFMiYa, 0), null, androidx.compose.ui.draw.Gyx10a.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(24)), z10 ? 180.0f : 0.0f), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralMedium, sFMiYa, 0), sFMiYa, 48, 0);
            sFMiYa.dUI84();
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, z10, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-901759592, true, new MY3jR(list, function1), sFMiYa, 54), sFMiYa, 1572870, 30);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 implements Function3 {
        public final /* synthetic */ Function0 njNibPNp;

        public O5Z56VT6(Function0 function0) {
            this.njNibPNp = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit ivfTYNl(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit zDWsfFRp(Function0 function0) {
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void eLbhX59K(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(822347720, i10, -1, "com.paytm.android.chat.ui.screen.Toolbar.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:367)");
            }
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYa, 0);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYa, 0);
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(16));
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV = sFMiYa.mTWLV(this.njNibPNp);
            final Function0 function0 = this.njNibPNp;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.WhHljYR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.O5Z56VT6.zDWsfFRp(function0);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhZPJpxWz, false, null, (Function0) objSgXstV, 3, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.PURLX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.O5Z56VT6.ivfTYNl((androidx.compose.ui.semantics.XR9Xco) obj);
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

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eLbhX59K((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function2 {
        public final /* synthetic */ Function0 njNibPNp;

        public RFQ3AA8(Function0 function0) {
            this.njNibPNp = function0;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(900066984, i10, -1, "com.paytm.android.chat.ui.screen.GetHelpForContactCard.<anonymous> (ProfileScreen.kt:1158)");
            }
            Z2.RFQ3AA8.eLbhX59K(null, null, null, new com.paytm.android.chat.GMtmhHQ.MY3jR(com.paytm.android.chat.LksRT6.chat_get_help, null, 2, null), this.njNibPNp, sFMiYa, 0, 7);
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
    public static final class SFMiYa implements Function3 {
        public final /* synthetic */ Y2.O5Z56VT6 njNibPNp;
        public final /* synthetic */ Function1 vo5p9AUA;

        public SFMiYa(Y2.O5Z56VT6 o5z56vt6, Function1 function1) {
            this.njNibPNp = o5z56vt6;
            this.vo5p9AUA = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit eLbhX59K(Function1 function1) {
            function1.invoke(Boolean.FALSE);
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-753579169, i10, -1, "com.paytm.android.chat.ui.screen.ProfileScreeContent.<anonymous>.<anonymous> (ProfileScreen.kt:310)");
            }
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            String strOsx7Pl0E = this.njNibPNp.ivfTYNl().osx7Pl0E();
            String strZDWsfFRp = this.njNibPNp.ivfTYNl().zDWsfFRp();
            String strELbhX59K = this.njNibPNp.ivfTYNl().eLbhX59K();
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV = sFMiYa.mTWLV(this.vo5p9AUA);
            final Function1 function1 = this.vo5p9AUA;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.U7YhE89I
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.SFMiYa.eLbhX59K(function1);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            NZ3tK.nZaGFW(strOsx7Pl0E, strELbhX59K, strZDWsfFRp, jqavhOsx7Pl0E, (Function0) objSgXstV, sFMiYa, 3072, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.material.VaiTyLF $scaffoldState;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $snackBarDelegate$delegate;
        final /* synthetic */ androidx.compose.runtime.QwG7ExJ $snackBarEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(androidx.compose.runtime.QwG7ExJ qwG7ExJ, androidx.compose.material.VaiTyLF vaiTyLF, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$snackBarEvent = qwG7ExJ;
            this.$scaffoldState = vaiTyLF;
            this.$snackBarDelegate$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new U080F(this.$snackBarEvent, this.$scaffoldState, this.$snackBarDelegate$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String strEszJ2B0a = ((com.paytm.android.chat.viewmodels.W7Cnq5) this.$snackBarEvent.getValue()).eszJ2B0a();
                if (strEszJ2B0a.length() > 0) {
                    androidx.compose.material.FjjWA4N fjjWA4NAXYSYCVY = this.$scaffoldState.aXYSYCVY().aXYSYCVY();
                    if (fjjWA4NAXYSYCVY != null) {
                        fjjWA4NAXYSYCVY.dismiss();
                    }
                    com.paytm.android.chat.ui.utils.JQAVH jqavhTV9jQB5 = NZ3tK.tV9jQB5(this.$snackBarDelegate$delegate);
                    com.paytm.android.chat.utils.UjGBKKw ujGBKKwAXYSYCVY = ((com.paytm.android.chat.viewmodels.W7Cnq5) this.$snackBarEvent.getValue()).aXYSYCVY();
                    this.label = 1;
                    if (com.paytm.android.chat.ui.utils.JQAVH.zDWsfFRp(jqavhTV9jQB5, ujGBKKwAXYSYCVY, strEszJ2B0a, null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function3 {
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N njNibPNp;

            public MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = fjjWA4N;
            }

            private static final com.paytm.android.chat.utils.UjGBKKw eLbhX59K(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                return (com.paytm.android.chat.utils.UjGBKKw) fjjWA4N.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit zDWsfFRp(androidx.compose.material.FjjWA4N fjjWA4N) {
                fjjWA4N.zDWsfFRp();
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(final androidx.compose.material.FjjWA4N data, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(data, "data");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(891604625, i10, -1, "com.paytm.android.chat.ui.screen.ProfileScreen.<anonymous>.<anonymous> (ProfileScreen.kt:183)");
                }
                sFMiYa.rJCQt16(1849434622);
                androidx.compose.runtime.FjjWA4N fjjWA4N = this.njNibPNp;
                Object objSgXstV = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(NZ3tK.tV9jQB5(fjjWA4N).eszJ2B0a(), null, 2, null);
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
                com.paytm.android.chat.utils.UjGBKKw ujGBKKwELbhX59K = eLbhX59K((androidx.compose.runtime.FjjWA4N) objSgXstV);
                String strELbhX59K = data.eLbhX59K();
                String strIvfTYNl = data.ivfTYNl();
                sFMiYa.rJCQt16(5004770);
                boolean zANB31q = sFMiYa.aNB31q(data);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.OeX8efFe
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.VI3TfJlk.MY3jR.zDWsfFRp(data);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                com.paytm.android.chat.ui.components.common.Kuh1mAB7.zDWsfFRp(jqavhOZ7qYn, ujGBKKwELbhX59K, strELbhX59K, strIvfTYNl, (Function0) objSgXstV2, sFMiYa, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                aXYSYCVY((androidx.compose.material.FjjWA4N) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public VI3TfJlk(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.material.HUwff snackBarHostState, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
            if ((i10 & 6) == 0) {
                i10 |= sFMiYa.mTWLV(snackBarHostState) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(148160836, i10, -1, "com.paytm.android.chat.ui.screen.ProfileScreen.<anonymous> (ProfileScreen.kt:182)");
            }
            androidx.compose.material.MCUSO.aXYSYCVY(snackBarHostState, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(891604625, true, new MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, (i10 & 14) | 384, 2);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.material.HUwff) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isAnimated$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$isAnimated$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new VVpVRy(this.$isAnimated$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NZ3tK.pfHToxF(this.$isAnimated$delegate, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function2 {
        public final /* synthetic */ androidx.compose.ui.text.ZTkvew3 fdmP9GD;
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ androidx.compose.ui.JQAVH vo5p9AUA;
        public final /* synthetic */ float xINpNt2d;
        public final /* synthetic */ Function0 zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function2 {
            public final /* synthetic */ int njNibPNp;
            public final /* synthetic */ androidx.compose.ui.text.ZTkvew3 vo5p9AUA;

            public AAnYcst(int i10, androidx.compose.ui.text.ZTkvew3 zTkvew3) {
                this.njNibPNp = i10;
                this.vo5p9AUA = zTkvew3;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(834195128, i10, -1, "com.paytm.android.chat.ui.screen.PinToggle.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:960)");
                }
                androidx.compose.material.HTDmd.aXYSYCVY((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(this.njNibPNp, sFMiYa, 0).getValue(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "pin_toggle_text_" + this.njNibPNp), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.vo5p9AUA, sFMiYa, 0, 0, 65532);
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
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ int njNibPNp;
            public final /* synthetic */ float vo5p9AUA;

            public MY3jR(int i10, float f10) {
                this.njNibPNp = i10;
                this.vo5p9AUA = f10;
            }

            public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(388657817, i10, -1, "com.paytm.android.chat.ui.screen.PinToggle.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:950)");
                }
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(this.njNibPNp, sFMiYa, 0), null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, this.vo5p9AUA), "pin_toggle_icon_" + this.njNibPNp), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYa, 0), 0, 2, null), sFMiYa, 48, 56);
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

        public XbU7b(boolean z10, androidx.compose.ui.JQAVH jqavh, boolean z11, Function0 function0, float f10, androidx.compose.ui.text.ZTkvew3 zTkvew3) {
            this.njNibPNp = z10;
            this.vo5p9AUA = jqavh;
            this.gmzPK = z11;
            this.zYD7SXW6 = function0;
            this.xINpNt2d = f10;
            this.fdmP9GD = zTkvew3;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1342954731, i10, -1, "com.paytm.android.chat.ui.screen.PinToggle.<anonymous> (ProfileScreen.kt:920)");
            }
            boolean z10 = this.njNibPNp;
            int i11 = z10 ? com.paytm.android.chat.LksRT6.chat_module_unfav : com.paytm.android.chat.LksRT6.chat_module_fav;
            int i12 = z10 ? com.paytm.android.chat.AXWzg4r.ic_star_slash : com.paytm.android.chat.AXWzg4r.star_off;
            int i13 = z10 ? com.paytm.android.chat.LksRT6.chat_talkback_unfav_button : com.paytm.android.chat.LksRT6.chat_talkback_fav_button;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(this.vo5p9AUA, 0.0f, 1, null);
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI84 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84();
            boolean z11 = this.gmzPK;
            boolean z12 = this.njNibPNp;
            Function0 function0 = this.zYD7SXW6;
            float f10 = this.xINpNt2d;
            androidx.compose.ui.text.ZTkvew3 zTkvew3 = this.fdmP9GD;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, interfaceC0503RFQ3AA8Rjljd6i, sFMiYa, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOZ7qYn);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYa.rJCQt16(-421382940);
            if (z11) {
                com.paytm.android.chat.ui.components.chat.PGzD6265.eLbhX59K((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(i13, sFMiYa, 0).getValue(), androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(14)), 1.0f, false, 2, null), androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.osx7Pl0E()), (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(z12 ? com.paytm.android.chat.LksRT6.chat_a11y_favourited : com.paytm.android.chat.LksRT6.chat_a11y_not_favourited, sFMiYa, 0).getValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(388657817, true, new MY3jR(i12, f10), sFMiYa, 54), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(834195128, true, new AAnYcst(i11, zTkvew3), sFMiYa, 54), function0, sFMiYa, 221184, 0);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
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

    public static final void aB0u11(final Y2.NUIvmoc nUIvmoc, final boolean z10, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        Object obj;
        int i13;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2060707338);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(nUIvmoc) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2060707338, i11, -1, "com.paytm.android.chat.ui.screen.ProfileImageCardTexts (ProfileScreen.kt:766)");
            }
            sFMiYaMK94T.rJCQt16(-359822146);
            if (nUIvmoc.rjljd6i()) {
                String str = (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_business_profile, sFMiYaMK94T, 0).getValue();
                androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(10, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null);
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                float f10 = 4;
                float f11 = 8;
                i12 = i11;
                androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundOffset2Weak, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10)), "business_pill"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3, sFMiYaMK94T, 0, 0, 65532);
                sFMiYaMK94T = sFMiYaMK94T;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            } else {
                i12 = i11;
            }
            sFMiYaMK94T.uYRSwDm();
            boolean zJAM6dcNA = nUIvmoc.jAM6dcNA();
            if (!z10 || zJAM6dcNA) {
                obj = null;
                if (zJAM6dcNA) {
                    sFMiYaMK94T.rJCQt16(1731753169);
                    kOOHmYh(nUIvmoc.osx7Pl0E(), function0, sFMiYaMK94T, (i12 >> 3) & 112);
                    sFMiYaMK94T.uYRSwDm();
                    i13 = 1;
                } else {
                    sFMiYaMK94T.rJCQt16(1731921654);
                    androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
                    i13 = 1;
                    androidx.compose.material.HTDmd.aXYSYCVY(nUIvmoc.osx7Pl0E(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null), "profile_title"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(p5ixf7A(sFMiYaMK94T, 0), 0L, Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744441, null), sFMiYa2, 48, 0, 65532);
                    sFMiYaMK94T = sFMiYa2;
                    sFMiYaMK94T.uYRSwDm();
                }
            } else {
                sFMiYaMK94T.rJCQt16(1731244056);
                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                obj = null;
                androidx.compose.material.HTDmd.aXYSYCVY(nUIvmoc.osx7Pl0E(), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(p5ixf7A(sFMiYaMK94T, 0), 0L, Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744441, null), sFMiYa3, 48, 3120, 55292);
                sFMiYaMK94T = sFMiYa3;
                sFMiYaMK94T.uYRSwDm();
                i13 = 1;
            }
            sFMiYaMK94T.rJCQt16(-359759220);
            if (nUIvmoc.yxejkub() != null) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(5004770);
                int i14 = (i12 & 14) == 4 ? i13 : 0;
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (i14 != 0 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.IN53Wicu
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return NZ3tK.sgCXktTD(nUIvmoc, (androidx.compose.ui.semantics.XR9Xco) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
                androidx.compose.material.HTDmd.eLbhX59K(p249i3.XbU7b.aXYSYCVY(nUIvmoc.yxejkub(), sFMiYaMK94T, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(mY3jR2, false, (Function1) objSgXstV, i13, obj), "profile_subtitle"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(p5ixf7A(sFMiYaMK94T, 0), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744447, null), sFMiYa4, 0, 0, 131068);
                sFMiYaMK94T = sFMiYa4;
            }
            sFMiYaMK94T.uYRSwDm();
            if (nUIvmoc.mTWLV()) {
                sFMiYaMK94T.rJCQt16(1732991526);
                androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYaMK94T;
                androidx.compose.material.HTDmd.aXYSYCVY((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_saved_beneficiary, sFMiYaMK94T, 0).getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(p5ixf7A(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa5, 0, 0, 65534);
                sFMiYaMK94T = sFMiYa5;
                sFMiYaMK94T.uYRSwDm();
            } else if (nUIvmoc.uYRSwDm() != null) {
                sFMiYaMK94T.rJCQt16(1733329457);
                androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYaMK94T;
                androidx.compose.material.HTDmd.aXYSYCVY(nUIvmoc.uYRSwDm(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "since"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(p5ixf7A(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa6, 48, 0, 65532);
                sFMiYaMK94T = sFMiYa6;
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1733632172);
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.WU4rYI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return NZ3tK.pv6OM(nUIvmoc, z10, function0, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void ajI4U(androidx.compose.ui.JQAVH jqavh, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1200561099);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1200561099, i12, -1, "com.paytm.android.chat.ui.screen.LeaveGroupCard (ProfileScreen.kt:1126)");
            }
            jqavh3 = jqavh4;
            androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1750716648, true, new N1vNRFSd(function0), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.HjFhl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.yRhi0ouT(jqavh3, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit akPTh9t(String str, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        kOOHmYh(str, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit asrpyB(Y2.NUIvmoc nUIvmoc, boolean z10, Function1 function1, Function1 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ax4dV(nUIvmoc, z10, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void ax4dV(final Y2.NUIvmoc nUIvmoc, final boolean z10, final Function1 function1, final Function1 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        boolean z11;
        int i12;
        int i13;
        int i14;
        String title;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(998752626);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(nUIvmoc) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z11 = z10;
            i11 |= sFMiYaMK94T.rtsRj(z11) ? 32 : 16;
        } else {
            z11 = z10;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(998752626, i11, -1, "com.paytm.android.chat.ui.screen.ProfileHeaderCTA (ProfileScreen.kt:686)");
            }
            sFMiYaMK94T.rJCQt16(2023574830);
            if (!nUIvmoc.uTIfLNK0() || nUIvmoc.zPJpxWz()) {
                i12 = 300;
                i13 = 20;
                i14 = 6;
            } else {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(20)), sFMiYaMK94T, 6);
                i14 = 6;
                i12 = 300;
                i13 = 20;
                androidx.compose.animation.HicDZW.osx7Pl0E(z11, null, androidx.compose.animation.Jg4Z0Io9.rtsRj(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 300, null, 5, null), 0.0f, 0L, 6, null), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1888086363, true, new GU39Hcg(nUIvmoc, function1), sFMiYaMK94T, 54), sFMiYaMK94T, ((i11 >> 3) & 14) | 196992, 26);
            }
            sFMiYaMK94T.uYRSwDm();
            MenuItem menuItemIvfTYNl = nUIvmoc.ivfTYNl();
            if (nUIvmoc.zPJpxWz() && menuItemIvfTYNl != null && (title = menuItemIvfTYNl.getTitle()) != null) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(i13)), sFMiYaMK94T, i14);
                androidx.compose.animation.HicDZW.osx7Pl0E(z10, null, androidx.compose.animation.Jg4Z0Io9.rtsRj(androidx.compose.animation.core.JQAVH.uYRSwDm(0, i12, null, 5, null), 0.0f, 0L, 6, null), androidx.compose.animation.Jg4Z0Io9.n84TFkA9(null, 0.0f, 0L, 7, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(313151086, true, new HicDZW(function2, menuItemIvfTYNl, title), sFMiYaMK94T, 54), sFMiYaMK94T, ((i11 >> 3) & 14) | 200064, 18);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.H6jfjr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.asrpyB(nUIvmoc, z10, function1, function2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void bYzRfh(final androidx.compose.foundation.layout.CPitRVD cPitRVD, final boolean z10, final Y2.NUIvmoc nUIvmoc, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(139018444);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(cPitRVD) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(nUIvmoc) ? 256 : 128;
        }
        int i12 = i11;
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(139018444, i12, -1, "com.paytm.android.chat.ui.screen.ToolbarAnimateVisibilityRow (ProfileScreen.kt:416)");
            }
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.BlcPEwBI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.fDw2PHn(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.HicDZW.ivfTYNl(cPitRVD, z10, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(cPitRVD, androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, false, 2, null), "avatar_and_title"), androidx.compose.animation.Jg4Z0Io9.fk0tr(null, (Function1) objSgXstV, 1, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1433942436, true, new JmXmcSi(nUIvmoc), sFMiYaMK94T, 54), sFMiYaMK94T, (i12 & 14) | 1600512 | (i12 & 112), 16);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.QxefRTf2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.e0iijGfH(cPitRVD, z10, nUIvmoc, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit baBvqf(Function1 function1, Y2.SFMiYa sFMiYa) {
        function1.invoke(sFMiYa);
        return Unit.INSTANCE;
    }

    public static final void bzHsCEa(androidx.compose.ui.JQAVH jqavh, final Function0 function0, final Function0 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-767786463);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-767786463, i12, -1, "com.paytm.android.chat.ui.screen.CreateContactCard (ProfileScreen.kt:1170)");
            }
            androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1964589086, true, new AAnYcst(function0, function1), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.JH85XRg6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.jNLC3lHE(jqavh3, function0, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void cNOKsX(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:50:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:61:0x0123  */
    /* JADX WARN: Code duplicated, block: B:64:0x012f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0133  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
    /* JADX WARN: Code duplicated, block: B:70:0x0160  */
    /* JADX WARN: Code duplicated, block: B:73:0x01da  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void cn2fu(final int i10, final int i11, final Function0 function0, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        int i14;
        Function0 function1;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1219149213);
        if ((i13 & 1) != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.n84TFkA9(i11) ? 32 : 16;
        }
        if ((i13 & 4) != 0) {
            i14 |= 384;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i12 & 384) == 0) {
                i14 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
            }
        }
        int i15 = i13 & 8;
        if (i15 == 0) {
            if ((i12 & 3072) == 0) {
                jqavh2 = jqavh;
                i14 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i14 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1219149213, i14, -1, "com.paytm.android.chat.ui.screen.GroupOperationCTA (ProfileScreen.kt:1724)");
                }
                String str = (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(i11, sFMiYaMK94T, (i14 >> 3) & 14).getValue();
                float f10 = 16;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(7)), false, 1000L, null, function1, 5, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.UpCEL
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.qCP0O((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm, false, (Function1) objSgXstV, 1, null), str);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(i10, sFMiYaMK94T, i14 & 14);
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(40)), null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, i8UtiT(sFMiYaMK94T, 0), sFMiYa2, 0, 1572864, 65534);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.BdD6v
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.e13FQ6(i10, i11, function0, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 3072;
        jqavh2 = jqavh;
        if ((i14 & 1171) == 1170) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1219149213, i14, -1, "com.paytm.android.chat.ui.screen.GroupOperationCTA (ProfileScreen.kt:1724)");
            }
            String str2 = (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(i11, sFMiYaMK94T, (i14 >> 3) & 14).getValue();
            float f11 = 16;
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(7)), false, 1000L, null, function1, 5, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.UpCEL
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.qCP0O((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm2, false, (Function1) objSgXstV, 1, null), str2);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(i10, sFMiYaMK94T, i14 & 14);
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K2, null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(40)), null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, i8UtiT(sFMiYaMK94T, 0), sFMiYa2, 0, 1572864, 65534);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1219149213, i14, -1, "com.paytm.android.chat.ui.screen.GroupOperationCTA (ProfileScreen.kt:1724)");
            }
            String str3 = (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(i11, sFMiYaMK94T, (i14 >> 3) & 14).getValue();
            float f12 = 16;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(7)), false, 1000L, null, function1, 5, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.UpCEL
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.qCP0O((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm3, false, (Function1) objSgXstV, 1, null), str3);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(i10, sFMiYaMK94T, i14 & 14);
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K3, null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(40)), null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, i8UtiT(sFMiYaMK94T, 0), sFMiYa2, 0, 1572864, 65534);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.BdD6v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.e13FQ6(i10, i11, function0, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:104:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:107:0x031b  */
    /* JADX WARN: Code duplicated, block: B:110:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:113:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:116:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:119:0x041a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x041c  */
    /* JADX WARN: Code duplicated, block: B:122:0x042c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0469  */
    /* JADX WARN: Code duplicated, block: B:127:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:131:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:71:0x012a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0136  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0159  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0204  */
    /* JADX WARN: Code duplicated, block: B:87:0x0208  */
    /* JADX WARN: Code duplicated, block: B:90:0x0227  */
    /* JADX WARN: Code duplicated, block: B:92:0x0235  */
    /* JADX WARN: Code duplicated, block: B:95:0x0278  */
    /* JADX WARN: Code duplicated, block: B:98:0x0284  */
    /* JADX WARN: Code duplicated, block: B:99:0x0288  */
    public static final void dhljW(final Y2.SFMiYa sFMiYa, androidx.compose.ui.JQAVH jqavh, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa2, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        boolean zQLLw0g;
        float f10;
        float f11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objSgXstV;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        androidx.compose.runtime.SFMiYa sFMiYa4;
        final androidx.compose.ui.JQAVH jqavh4;
        String strOsx7Pl0E;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa2.mK94T(1946945542);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(sFMiYa) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1946945542, i12, -1, "com.paytm.android.chat.ui.screen.GroupMember (ProfileScreen.kt:1643)");
                }
                zQLLw0g = sFMiYa.qLLw0g();
                f10 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(6));
                if (zQLLw0g) {
                    f11 = 0.5f;
                } else {
                    f11 = 1.0f;
                }
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.MY3jR.eszJ2B0a(jqavhQLLw0g, f11);
                if (!zQLLw0g || sFMiYa.zPJpxWz()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                sFMiYaMK94T.rJCQt16(-1633490746);
                if ((i12 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i12 & 14) == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = z12 | z11;
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z13 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.IoNC2g6m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.pXVfQS(function1, sFMiYa, (androidx.compose.ui.JQAVH) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(vY04b(jqavhEszJ2B0a, z10, (Function1) objSgXstV), "group_list_member_" + sFMiYa.ivfTYNl());
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(40));
                String strIvfTYNl = sFMiYa.ivfTYNl();
                String strYeAakhkZ = p497q7.Lx1jI.yeAakhkZ(sFMiYa.ivfTYNl());
                Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
                com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(jqavhJAM6dcNA, strIvfTYNl, strYeAakhkZ, sFMiYa.dUI84(), 0.0f, null, false, sFMiYaMK94T, 6, 112);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                androidx.compose.material.HTDmd.aXYSYCVY(sFMiYa.ivfTYNl(), bcXKTU.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 1.0f, false), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, i8UtiT(sFMiYaMK94T, 0), sFMiYaMK94T, 0, 1575984, 55292);
                sFMiYa3 = sFMiYaMK94T;
                sFMiYa3.rJCQt16(-322067224);
                if (sFMiYa.rjljd6i()) {
                    androidx.compose.material.HTDmd.aXYSYCVY((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_txt_admin, sFMiYa3, 0).getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralModerate, sFMiYa3, 0), Ncz6mJ.m7KrVcu(12, sFMiYa3, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa3, 0, 0, 65534);
                    sFMiYa3 = sFMiYa3;
                }
                sFMiYa3.uYRSwDm();
                sFMiYa3.rJCQt16(-322052445);
                if (sFMiYa.zDWsfFRp() == com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin) {
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_crown, sFMiYa3, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_super_admin, sFMiYa3, 0), androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), null, null, 0.0f, null, sFMiYa3, 384, 120);
                }
                sFMiYa3.uYRSwDm();
                sFMiYa3.dUI84();
                if (sFMiYa.zPJpxWz()) {
                    sFMiYa3.rJCQt16(-544893862);
                    strOsx7Pl0E = sFMiYa.osx7Pl0E();
                    if (strOsx7Pl0E != null) {
                        androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa3;
                        androidx.compose.material.HTDmd.aXYSYCVY(strOsx7Pl0E, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t6NhO2(sFMiYa3, 0), sFMiYa5, 0, 1572864, 65534);
                        sFMiYa3 = sFMiYa5;
                        Unit unit = Unit.INSTANCE;
                    }
                    sFMiYa3.uYRSwDm();
                } else {
                    if (zQLLw0g) {
                        sFMiYa3.rJCQt16(-544283317);
                        sFMiYa4 = sFMiYa3;
                        androidx.compose.material.HTDmd.aXYSYCVY((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_account_deactivated, sFMiYa3, 0).getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t6NhO2(sFMiYa3, 0), sFMiYa4, 0, 1572864, 65534);
                        sFMiYa4.uYRSwDm();
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        sFMiYa3.rJCQt16(-544639600);
                        if (sFMiYa.eszJ2B0a().length() > 0) {
                            androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa3;
                            androidx.compose.material.HTDmd.eLbhX59K(p249i3.XbU7b.aXYSYCVY(sFMiYa.eszJ2B0a(), sFMiYa3, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, t6NhO2(sFMiYa3, 0), sFMiYa6, 0, 12582912, 131070);
                            sFMiYa3 = sFMiYa6;
                        }
                        sFMiYa3.uYRSwDm();
                        Unit unit3 = Unit.INSTANCE;
                    }
                    sFMiYa4.dUI84();
                    sFMiYa4.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                }
                sFMiYa4 = sFMiYa3;
                sFMiYa4.dUI84();
                sFMiYa4.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa4 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa4.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.KOcix7AQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.oFBLnx7(sFMiYa, jqavh4, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(function1)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i12 & 147) == 146) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1946945542, i12, -1, "com.paytm.android.chat.ui.screen.GroupMember (ProfileScreen.kt:1643)");
            }
            zQLLw0g = sFMiYa.qLLw0g();
            f10 = 16;
            androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(6));
            if (zQLLw0g) {
                f11 = 0.5f;
            } else {
                f11 = 1.0f;
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(jqavhQLLw0g2, f11);
            if (zQLLw0g) {
                z10 = false;
            } else {
                z10 = false;
            }
            sFMiYaMK94T.rJCQt16(-1633490746);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.IoNC2g6m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.pXVfQS(function1, sFMiYa, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.IoNC2g6m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.pXVfQS(function1, sFMiYa, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(vY04b(jqavhEszJ2B0a3, z10, (Function1) objSgXstV), "group_list_member_" + sFMiYa.ivfTYNl());
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR4.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), interfaceC0503RFQ3AA8Rjljd6i2, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(40));
            String strIvfTYNl2 = sFMiYa.ivfTYNl();
            String strYeAakhkZ2 = p497q7.Lx1jI.yeAakhkZ(sFMiYa.ivfTYNl());
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ2, "getNameInitials(...)");
            com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(jqavhJAM6dcNA2, strIvfTYNl2, strYeAakhkZ2, sFMiYa.dUI84(), 0.0f, null, false, sFMiYaMK94T, 6, 112);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhIvfTYNl2 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, mY3jR, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl2);
            function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR4.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY4, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp6, mY3jR5.dUI84());
            function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E6, mY3jR5.osx7Pl0E());
            androidx.compose.material.HTDmd.aXYSYCVY(sFMiYa.ivfTYNl(), bcXKTU2.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 1.0f, false), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, i8UtiT(sFMiYaMK94T, 0), sFMiYaMK94T, 0, 1575984, 55292);
            sFMiYa3 = sFMiYaMK94T;
            sFMiYa3.rJCQt16(-322067224);
            if (sFMiYa.rjljd6i()) {
                androidx.compose.material.HTDmd.aXYSYCVY((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_txt_admin, sFMiYa3, 0).getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralModerate, sFMiYa3, 0), Ncz6mJ.m7KrVcu(12, sFMiYa3, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa3, 0, 0, 65534);
                sFMiYa3 = sFMiYa3;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.rJCQt16(-322052445);
            if (sFMiYa.zDWsfFRp() == com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin) {
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_crown, sFMiYa3, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_super_admin, sFMiYa3, 0), androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), null, null, 0.0f, null, sFMiYa3, 384, 120);
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.dUI84();
            if (sFMiYa.zPJpxWz()) {
                sFMiYa3.rJCQt16(-544893862);
                strOsx7Pl0E = sFMiYa.osx7Pl0E();
                if (strOsx7Pl0E != null) {
                    androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYa3;
                    androidx.compose.material.HTDmd.aXYSYCVY(strOsx7Pl0E, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t6NhO2(sFMiYa3, 0), sFMiYa7, 0, 1572864, 65534);
                    sFMiYa3 = sFMiYa7;
                    Unit unit4 = Unit.INSTANCE;
                }
                sFMiYa3.uYRSwDm();
            } else {
                if (zQLLw0g) {
                    sFMiYa3.rJCQt16(-544639600);
                    if (sFMiYa.eszJ2B0a().length() > 0) {
                        androidx.compose.runtime.SFMiYa sFMiYa8 = sFMiYa3;
                        androidx.compose.material.HTDmd.eLbhX59K(p249i3.XbU7b.aXYSYCVY(sFMiYa.eszJ2B0a(), sFMiYa3, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, t6NhO2(sFMiYa3, 0), sFMiYa8, 0, 12582912, 131070);
                        sFMiYa3 = sFMiYa8;
                    }
                    sFMiYa3.uYRSwDm();
                    Unit unit5 = Unit.INSTANCE;
                } else {
                    sFMiYa3.rJCQt16(-544283317);
                    sFMiYa4 = sFMiYa3;
                    androidx.compose.material.HTDmd.aXYSYCVY((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_account_deactivated, sFMiYa3, 0).getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t6NhO2(sFMiYa3, 0), sFMiYa4, 0, 1572864, 65534);
                    sFMiYa4.uYRSwDm();
                    Unit unit6 = Unit.INSTANCE;
                }
                sFMiYa4.dUI84();
                sFMiYa4.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            }
            sFMiYa4 = sFMiYa3;
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1946945542, i12, -1, "com.paytm.android.chat.ui.screen.GroupMember (ProfileScreen.kt:1643)");
            }
            zQLLw0g = sFMiYa.qLLw0g();
            f10 = 16;
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(6));
            if (zQLLw0g) {
                f11 = 0.5f;
            } else {
                f11 = 1.0f;
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(jqavhQLLw0g3, f11);
            if (zQLLw0g) {
                z10 = false;
            } else {
                z10 = false;
            }
            sFMiYaMK94T.rJCQt16(-1633490746);
            if ((i12 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i12 & 14) == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            z13 = z12 | z11;
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z13) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.IoNC2g6m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.pXVfQS(function1, sFMiYa, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.IoNC2g6m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.pXVfQS(function1, sFMiYa, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(vY04b(jqavhEszJ2B0a5, z10, (Function1) objSgXstV), "group_list_member_" + sFMiYa.ivfTYNl());
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i3 = mY3jR6.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), interfaceC0503RFQ3AA8Rjljd6i3, sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(40));
            String strIvfTYNl3 = sFMiYa.ivfTYNl();
            String strYeAakhkZ3 = p497q7.Lx1jI.yeAakhkZ(sFMiYa.ivfTYNl());
            Intrinsics.checkNotNullExpressionValue(strYeAakhkZ3, "getNameInitials(...)");
            com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(jqavhJAM6dcNA3, strIvfTYNl3, strYeAakhkZ3, sFMiYa.dUI84(), 0.0f, null, false, sFMiYaMK94T, 6, 112);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhIvfTYNl3 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU3, mY3jR, 1.0f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl3);
            function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a3, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR7.dUI84());
            function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR6.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
            function0EszJ2B0a3 = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY6, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR7.dUI84());
            function2AXYSYCVY3 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR7.osx7Pl0E());
            androidx.compose.material.HTDmd.aXYSYCVY(sFMiYa.ivfTYNl(), bcXKTU3.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 1.0f, false), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, i8UtiT(sFMiYaMK94T, 0), sFMiYaMK94T, 0, 1575984, 55292);
            sFMiYa3 = sFMiYaMK94T;
            sFMiYa3.rJCQt16(-322067224);
            if (sFMiYa.rjljd6i()) {
                androidx.compose.material.HTDmd.aXYSYCVY((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_txt_admin, sFMiYa3, 0).getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralModerate, sFMiYa3, 0), Ncz6mJ.m7KrVcu(12, sFMiYa3, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa3, 0, 0, 65534);
                sFMiYa3 = sFMiYa3;
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.rJCQt16(-322052445);
            if (sFMiYa.zDWsfFRp() == com.paytm.android.chat.viewmodels.RFQ3AA8.SuperAdmin) {
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_crown, sFMiYa3, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_super_admin, sFMiYa3, 0), androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), null, null, 0.0f, null, sFMiYa3, 384, 120);
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.dUI84();
            if (sFMiYa.zPJpxWz()) {
                sFMiYa3.rJCQt16(-544893862);
                strOsx7Pl0E = sFMiYa.osx7Pl0E();
                if (strOsx7Pl0E != null) {
                    androidx.compose.runtime.SFMiYa sFMiYa9 = sFMiYa3;
                    androidx.compose.material.HTDmd.aXYSYCVY(strOsx7Pl0E, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t6NhO2(sFMiYa3, 0), sFMiYa9, 0, 1572864, 65534);
                    sFMiYa3 = sFMiYa9;
                    Unit unit7 = Unit.INSTANCE;
                }
                sFMiYa3.uYRSwDm();
            } else {
                if (zQLLw0g) {
                    sFMiYa3.rJCQt16(-544639600);
                    if (sFMiYa.eszJ2B0a().length() > 0) {
                        androidx.compose.runtime.SFMiYa sFMiYa10 = sFMiYa3;
                        androidx.compose.material.HTDmd.eLbhX59K(p249i3.XbU7b.aXYSYCVY(sFMiYa.eszJ2B0a(), sFMiYa3, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, t6NhO2(sFMiYa3, 0), sFMiYa10, 0, 12582912, 131070);
                        sFMiYa3 = sFMiYa10;
                    }
                    sFMiYa3.uYRSwDm();
                    Unit unit8 = Unit.INSTANCE;
                } else {
                    sFMiYa3.rJCQt16(-544283317);
                    sFMiYa4 = sFMiYa3;
                    androidx.compose.material.HTDmd.aXYSYCVY((String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_account_deactivated, sFMiYa3, 0).getValue(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t6NhO2(sFMiYa3, 0), sFMiYa4, 0, 1572864, 65534);
                    sFMiYa4.uYRSwDm();
                    Unit unit9 = Unit.INSTANCE;
                }
                sFMiYa4.dUI84();
                sFMiYa4.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            }
            sFMiYa4 = sFMiYa3;
            sFMiYa4.dUI84();
            sFMiYa4.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa4.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.KOcix7AQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.oFBLnx7(sFMiYa, jqavh4, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit e0iijGfH(androidx.compose.foundation.layout.CPitRVD cPitRVD, boolean z10, Y2.NUIvmoc nUIvmoc, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        bYzRfh(cPitRVD, z10, nUIvmoc, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit e13FQ6(int i10, int i11, Function0 function0, androidx.compose.ui.JQAVH jqavh, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        cn2fu(i10, i11, function0, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }

    public static final void elpzZmY(String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str2 = str;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1750000895);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str2) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1750000895, i11, -1, "com.paytm.android.chat.ui.screen.ReceiverName (ProfileScreen.kt:1105)");
            }
            String str3 = (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_receivers_name, sFMiYaMK94T, 0).getValue();
            androidx.compose.ui.text.ZTkvew3 zTkvew3T6NhO2 = t6NhO2(sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 12;
            float f11 = 16;
            androidx.compose.material.HTDmd.aXYSYCVY(str3, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 4, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3T6NhO2, sFMiYaMK94T, 0, 1572864, 65532);
            sFMiYa2 = sFMiYaMK94T;
            str2 = str;
            androidx.compose.material.HTDmd.aXYSYCVY(str2, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, pYrsb(sFMiYaMK94T, 0), sFMiYa2, (i11 & 14) | 48, 1572864, 65532);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.BlLMP4ep
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.rxiMtKDl(str2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int fDw2PHn(int i10) {
        return 50;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    public static final void fJF5ikJ(final Y2.ZKBAd zKBAd, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1479727323);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(zKBAd) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i12 & 19) == 18 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1479727323, i12, -1, "com.paytm.android.chat.ui.screen.VerifiedDetailsCard (ProfileScreen.kt:979)");
                }
                if (zKBAd.zDWsfFRp()) {
                    jqavh4 = jqavh3;
                    androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "verified_details_card"), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1970268903, true, new Jg4Z0Io9(zKBAd), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
                } else {
                    jqavh4 = jqavh3;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.HdNpBP
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.xtDvlagA(zKBAd, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i12 & 19) == 18) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1479727323, i12, -1, "com.paytm.android.chat.ui.screen.VerifiedDetailsCard (ProfileScreen.kt:979)");
            }
            if (zKBAd.zDWsfFRp()) {
                jqavh4 = jqavh3;
                androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "verified_details_card"), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1970268903, true, new Jg4Z0Io9(zKBAd), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
            } else {
                jqavh4 = jqavh3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1479727323, i12, -1, "com.paytm.android.chat.ui.screen.VerifiedDetailsCard (ProfileScreen.kt:979)");
            }
            if (zKBAd.zDWsfFRp()) {
                jqavh4 = jqavh3;
                androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "verified_details_card"), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1970268903, true, new Jg4Z0Io9(zKBAd), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
            } else {
                jqavh4 = jqavh3;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.HdNpBP
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.xtDvlagA(zKBAd, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit g6RGH0(androidx.compose.ui.JQAVH jqavh, Y2.NUIvmoc nUIvmoc, boolean z10, Function0 function0, Function0 function1, Function0 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        pjLCAo(jqavh, nUIvmoc, z10, function0, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit gGesuy64() {
        return Unit.INSTANCE;
    }

    public static final Unit gOqrBax(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        yiLiUsMh(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0122  */
    /* JADX WARN: Code duplicated, block: B:86:0x012c  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void gbFHS2(final Y2.VVpVRy vVpVRy, androidx.compose.ui.JQAVH jqavh, final Function0 function0, final Function0 function1, final Function0 function2, final Function2 function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        Y2.VVpVRy vVpVRy2;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        Function0 function4;
        int i13;
        Function0 function5;
        int i14;
        Function0 function6;
        int i15;
        Function2 function7;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        List listELbhX59K;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-269757792);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            vVpVRy2 = vVpVRy;
        } else {
            vVpVRy2 = vVpVRy;
            if ((i10 & 6) == 0) {
                i12 = (sFMiYaMK94T.mTWLV(vVpVRy2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
                function4 = function0;
            } else {
                function4 = function0;
                if ((i10 & 384) == 0) {
                    if (sFMiYaMK94T.aNB31q(function4)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i12 |= i13;
                }
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
                function5 = function1;
            } else {
                function5 = function1;
                if ((i10 & 3072) == 0) {
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
                function6 = function2;
            } else {
                function6 = function2;
                if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(function6)) {
                        i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
                function7 = function3;
            } else {
                function7 = function3;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(function7)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
            }
            if ((74899 & i12) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-269757792, i12, -1, "com.paytm.android.chat.ui.screen.GroupMembersList (ProfileScreen.kt:1530)");
                }
                listELbhX59K = vVpVRy2.eLbhX59K();
                if (listELbhX59K == null) {
                    sFMiYa2 = sFMiYaMK94T;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(932093204, true, new LNd998w(vVpVRy2, function5, function6, listELbhX59K, function4, function7), sFMiYaMK94T, 54), sFMiYa2, 1794096, 8);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.W4ATocO
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.supclA(vVpVRy, jqavh4, function0, function1, function2, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
            function4 = function0;
        } else {
            function4 = function0;
            if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            function5 = function1;
        } else {
            function5 = function1;
            if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(function5)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
            function6 = function2;
        } else {
            function6 = function2;
            if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(function6)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
        }
        if ((i11 & 32) != 0) {
            i12 |= 196608;
            function7 = function3;
        } else {
            function7 = function3;
            if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function7)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
        }
        if ((74899 & i12) == 74898) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-269757792, i12, -1, "com.paytm.android.chat.ui.screen.GroupMembersList (ProfileScreen.kt:1530)");
            }
            listELbhX59K = vVpVRy2.eLbhX59K();
            if (listELbhX59K == null) {
                sFMiYa2 = sFMiYaMK94T;
            } else {
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(932093204, true, new LNd998w(vVpVRy2, function5, function6, listELbhX59K, function4, function7), sFMiYaMK94T, 54), sFMiYa2, 1794096, 8);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-269757792, i12, -1, "com.paytm.android.chat.ui.screen.GroupMembersList (ProfileScreen.kt:1530)");
            }
            listELbhX59K = vVpVRy2.eLbhX59K();
            if (listELbhX59K == null) {
                sFMiYa2 = sFMiYaMK94T;
            } else {
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(932093204, true, new LNd998w(vVpVRy2, function5, function6, listELbhX59K, function4, function7), sFMiYaMK94T, 54), sFMiYa2, 1794096, 8);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.W4ATocO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.supclA(vVpVRy, jqavh4, function0, function1, function2, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Y2.O5Z56VT6 h50zL1N(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return (Y2.O5Z56VT6) qwG7ExJ.getValue();
    }

    public static final Unit hFmLjv(VPCProfile vPCProfile, Function0 function0, Function0 function1, Function1 function2, Function0 function3, Function1 function4, Function2 function5, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        pwNLHN6(vPCProfile, function0, function1, function2, function3, function4, function5, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit hOK23P5(androidx.compose.ui.JQAVH jqavh, String str, String str2, String str3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        rrOpSI(jqavh, str, str2, str3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final r11p5ikb.W7Cnq5 hk3cm(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(8130416);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(8130416, i10, -1, "com.paytm.android.chat.ui.screen.<get-profileCardShape> (ProfileScreen.kt:1916)");
        }
        r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(24));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return w7Cnq5IvfTYNl;
    }

    public static final Unit htsFy(androidx.compose.ui.JQAVH jqavh, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oqgjooY(jqavh, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.text.ZTkvew3 i8UtiT(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(707036713);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(707036713, i10, -1, "com.paytm.android.chat.ui.screen.<get-groupTitleTextStyle> (ProfileScreen.kt:1948)");
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), Ncz6mJ.m7KrVcu(16, sFMiYa, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zTkvew3;
    }

    public static final Unit iQJlO(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        r1Qlf(str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void iQPti(androidx.compose.ui.JQAVH jqavh, final boolean z10, final boolean z11, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        boolean z12;
        boolean z13;
        Function0 function1;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2047473192);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.rtsRj(z12) ? 32 : 16;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
            z13 = z11;
        } else {
            z13 = z11;
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.rtsRj(z13) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            function1 = function0;
        } else {
            function1 = function0;
            if ((i10 & 3072) == 0) {
                i12 |= sFMiYaMK94T.aNB31q(function1) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2047473192, i12, -1, "com.paytm.android.chat.ui.screen.PinToggle (ProfileScreen.kt:905)");
            }
            jqavh3 = jqavh4;
            androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1342954731, true, new XbU7b(z13, jqavh4, z12, function1, fxz8mb.GU39Hcg.qLLw0g(18), new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(14, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null)), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.PiBgHC
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.rCZ0V(jqavh3, z10, z11, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean ixFdeR(Function0 function0, float f10) {
        return ((float) ((Number) function0.invoke()).intValue()) > f10;
    }

    public static final Unit jNLC3lHE(androidx.compose.ui.JQAVH jqavh, Function0 function0, Function0 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        bzHsCEa(jqavh, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void jQ1un5PA(androidx.compose.ui.JQAVH jqavh, final boolean z10, final Function0 function0, final List list, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(813742441);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(list) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(813742441, i12, -1, "com.paytm.android.chat.ui.screen.SelfLinkedAccountsCard (ProfileScreen.kt:1387)");
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), "self_account_details_card"), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1609224742, true, new NUIvmoc(z10, function0, list, function1), sFMiYaMK94T, 54), sFMiYa2, 1794096, 8);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.VvllXs
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.k85yoboL(jqavh3, z10, function0, list, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit jwHWK(String str, String str2, String str3, androidx.compose.ui.JQAVH jqavh, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        nZaGFW(str, str2, str3, jqavh, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void k1RnCK1W(final Y2.NUIvmoc profileHeaderDetails, final boolean z10, final Function1 onProfileImageClicked, final Function1 onPayCtaClicked, final Function0 onEditGroupNameClicked, final Function1 onChannelCTAClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        boolean z11;
        Intrinsics.checkNotNullParameter(profileHeaderDetails, "profileHeaderDetails");
        Intrinsics.checkNotNullParameter(onProfileImageClicked, "onProfileImageClicked");
        Intrinsics.checkNotNullParameter(onPayCtaClicked, "onPayCtaClicked");
        Intrinsics.checkNotNullParameter(onEditGroupNameClicked, "onEditGroupNameClicked");
        Intrinsics.checkNotNullParameter(onChannelCTAClick, "onChannelCTAClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-177808189);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(profileHeaderDetails) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            z11 = z10;
            i11 |= sFMiYaMK94T.rtsRj(z11) ? 32 : 16;
        } else {
            z11 = z10;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onProfileImageClicked) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onPayCtaClicked) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onEditGroupNameClicked) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onChannelCTAClick) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-177808189, i11, -1, "com.paytm.android.chat.ui.screen.ProfileImageCard (ProfileScreen.kt:595)");
            }
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(5004770);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new JQAVH(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(20), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, false, 3, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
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
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(48), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp2);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), null, false, 3, null), androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null), null, 2, null), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1183084238, true, new Lx1jI(profileHeaderDetails, z11, onEditGroupNameClicked, onPayCtaClicked, onChannelCTAClick, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            androidx.compose.animation.HicDZW.osx7Pl0E(pIeOLUO0(fjjWA4N), bv3FS.dUI84(mY3jR2, mY3jR3.uTIfLNK0()), androidx.compose.animation.Jg4Z0Io9.rtsRj(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 300, null, 5, null), 0.0f, 0L, 6, null), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1286311073, true, new Bv3FS(bv3FS, profileHeaderDetails, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 196992, 24);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.WKileomV
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.u4hrVG5i(profileHeaderDetails, z10, onProfileImageClicked, onPayCtaClicked, onEditGroupNameClicked, onChannelCTAClick, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit k3b39g5(int i10, String str, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        kuaYnerb(i10, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit k85yoboL(androidx.compose.ui.JQAVH jqavh, boolean z10, Function0 function0, List list, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        jQ1un5PA(jqavh, z10, function0, list, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void kOOHmYh(final String str, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(951742166);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(951742166, i12, -1, "com.paytm.android.chat.ui.screen.EditGroupNameText (ProfileScreen.kt:862)");
            }
            final String str2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_edit_group_name, sFMiYaMK94T, 0) + ", " + str;
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            float f11 = 4;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), 2, null), false, null, function0, 3, null), "rename_group");
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(str2);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.G3aFYR0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.wZvYQ(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a, true, (Function1) objSgXstV);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.foundation.layout.BcXKTU.eszJ2B0a.eszJ2B0a(mY3jR, 1.0f, false), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(p5ixf7A(sFMiYaMK94T, 0), 0L, Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null), sFMiYa2, i12 & 14, 3120, 55292);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa2, 6);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.edit, sFMiYa2, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 432, 56);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.MsY3Fb1M
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.akPTh9t(str, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void kuaYnerb(final int i10, final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1328552045);
        if ((i11 & 6) == 0) {
            i12 = i11 | (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1328552045, i12, -1, "com.paytm.android.chat.ui.screen.VerifiedDetailsText (ProfileScreen.kt:1044)");
            }
            String str2 = (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(i10, sFMiYaMK94T, i12 & 14).getValue();
            androidx.compose.ui.text.ZTkvew3 zTkvew3T6NhO2 = t6NhO2(sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.material.HTDmd.aXYSYCVY(str2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 6, null), "verified_details_title_" + i10), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3T6NhO2, sFMiYaMK94T, 0, 1572864, 65532);
            androidx.compose.ui.text.ZTkvew3 zTkvew3PYrsb = pYrsb(sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g((float) 12), 2, null);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(jqavhUYRSwDm, "verified_details_value_" + str), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3PYrsb, sFMiYa2, (i12 >> 3) & 14, 1572864, 65532);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.QtOdFx9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.k3b39g5(i10, str, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit m7KrVcu(androidx.compose.ui.JQAVH jqavh, Y2.N1vNRFSd n1vNRFSd, Function0 function0, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        sVizei(jqavh, n1vNRFSd, function0, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0308  */
    /* JADX WARN: Code duplicated, block: B:104:0x0342  */
    /* JADX WARN: Code duplicated, block: B:108:0x034c  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0128  */
    /* JADX WARN: Code duplicated, block: B:77:0x0134  */
    /* JADX WARN: Code duplicated, block: B:78:0x0138  */
    /* JADX WARN: Code duplicated, block: B:81:0x0157  */
    /* JADX WARN: Code duplicated, block: B:83:0x0165  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:98:0x023d  */
    public static final void nZaGFW(final String str, final String str2, final String str3, androidx.compose.ui.JQAVH jqavh, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        String str4;
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh2;
        int i15;
        Function0 function1;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Object objSgXstV2;
        Object objSgXstV3;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(344449166);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) == 0) {
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                if ((i10 & 384) == 0) {
                    str4 = str3;
                    if (sFMiYaMK94T.mTWLV(str4)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i12 |= i13;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    if ((i10 & 3072) == 0) {
                        jqavh2 = jqavh;
                        if (sFMiYaMK94T.mTWLV(jqavh2)) {
                            i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i15;
                    }
                    if ((i11 & 16) != 0) {
                        if ((i10 & 24576) == 0) {
                            function1 = function0;
                            if (sFMiYaMK94T.aNB31q(function1)) {
                                i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            } else {
                                i16 = 8192;
                            }
                            i12 |= i16;
                        }
                        if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                            if (i14 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                            }
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                            if (objSgXstV == mY3jR.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NZ3tK.rE2D9ww();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp, false, null, null, (Function0) objSgXstV, 6, null);
                            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a = mY3jR3.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                            function2AXYSYCVY = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), mY3jR2.yxejkub());
                            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI84);
                            function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                            function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            int i17 = i12;
                            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                            androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K, strAXYSYCVY, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp3, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                            androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i17 & 14, 3120, 55294);
                            sFMiYaMK94T = sFMiYaMK94T;
                            sFMiYaMK94T.dUI84();
                            androidx.compose.ui.JQAVH jqavhDUI85 = bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), 0.5f), mY3jR2.ivfTYNl());
                            sFMiYaMK94T.rJCQt16(1849434622);
                            objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NZ3tK.gGesuy64();
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI85, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i17 & 112) | ((i17 << 6) & 896) | ((i17 << 3) & 7168), 0);
                            sFMiYaMK94T.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh5;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            jqavh4 = jqavh2;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 24576;
                    function1 = function0;
                    if ((i12 & 9363) == 9362) {
                        if (i14 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                        }
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.rE2D9ww();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp4, false, null, null, (Function0) objSgXstV, 6, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR5.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR6.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR6.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
                        function2AXYSYCVY = mY3jR6.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI86 = bv3FS2.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null), mY3jR5.yxejkub());
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR5.rjljd6i(), sFMiYaMK94T, 48);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI86);
                        function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR6.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
                        function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K2 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                        String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i18 = i12;
                        androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K2, strAXYSYCVY2, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp6, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i18 & 14, 3120, 55294);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhDUI87 = bv3FS2.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null), 0.5f), mY3jR5.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.gGesuy64();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI87, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i18 & 112) | ((i18 << 6) & 896) | ((i18 << 3) & 7168), 0);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh6;
                    } else {
                        if (i14 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                        }
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.rE2D9ww();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp7, false, null, null, (Function0) objSgXstV, 6, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR8.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp8);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR9.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR9.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR9.dUI84());
                        function2AXYSYCVY = mY3jR9.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR9.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI88 = bv3FS3.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR10, 0.0f, 1, null), mY3jR8.yxejkub());
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR8.rjljd6i(), sFMiYaMK94T, 48);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI88);
                        function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR9.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR9.dUI84());
                        function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR9.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K3 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                        String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i19 = i12;
                        androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K3, strAXYSYCVY3, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp9, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i19 & 14, 3120, 55294);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhDUI89 = bv3FS3.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR10, 0.0f, 1, null), 0.5f), mY3jR8.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.gGesuy64();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI89, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i19 & 112) | ((i19 << 6) & 896) | ((i19 << 3) & 7168), 0);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh7;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 3072;
                jqavh2 = jqavh;
                if ((i11 & 16) != 0) {
                    if ((i10 & 24576) == 0) {
                        function1 = function0;
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i16 = 8192;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 9363) == 9362) {
                        if (i14 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                        }
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp10 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.rE2D9ww();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp11 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp10, false, null, null, (Function0) objSgXstV, 6, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR12.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR12.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR12.dUI84());
                        function2AXYSYCVY = mY3jR12.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR12.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR13 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI810 = bv3FS4.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR13, 0.0f, 1, null), mY3jR11.yxejkub());
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR11.rjljd6i(), sFMiYaMK94T, 48);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI810);
                        function0EszJ2B0a2 = mY3jR12.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY4, mY3jR12.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR12.dUI84());
                        function2AXYSYCVY2 = mY3jR12.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR12.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU4 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K4 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                        String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp12 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR13, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i110 = i12;
                        androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K4, strAXYSYCVY4, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp12, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i110 & 14, 3120, 55294);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhDUI811 = bv3FS4.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR13, 0.0f, 1, null), 0.5f), mY3jR11.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.gGesuy64();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI811, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i110 & 112) | ((i110 << 6) & 896) | ((i110 << 3) & 7168), 0);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh8;
                    } else {
                        if (i14 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                        }
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp13 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.rE2D9ww();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp14 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp13, false, null, null, (Function0) objSgXstV, 6, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR14 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR14.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp14);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR15.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR15.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR15.dUI84());
                        function2AXYSYCVY = mY3jR15.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR15.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI812 = bv3FS5.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR16, 0.0f, 1, null), mY3jR14.yxejkub());
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR14.rjljd6i(), sFMiYaMK94T, 48);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI812);
                        function0EszJ2B0a2 = mY3jR15.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR15.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR15.dUI84());
                        function2AXYSYCVY2 = mY3jR15.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR15.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU5 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K5 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                        String strAXYSYCVY5 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp15 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR16, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i111 = i12;
                        androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K5, strAXYSYCVY5, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp15, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i111 & 14, 3120, 55294);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhDUI813 = bv3FS5.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR16, 0.0f, 1, null), 0.5f), mY3jR14.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.gGesuy64();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI813, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i111 & 112) | ((i111 << 6) & 896) | ((i111 << 3) & 7168), 0);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh9;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function1 = function0;
                if ((i12 & 9363) == 9362) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp16 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp17 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp16, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR17 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR17.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp17);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR18.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR18.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR18.dUI84());
                    function2AXYSYCVY = mY3jR18.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR18.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR19 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI814 = bv3FS6.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR19, 0.0f, 1, null), mY3jR17.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR17.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI814);
                    function0EszJ2B0a2 = mY3jR18.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY6, mY3jR18.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR18.dUI84());
                    function2AXYSYCVY2 = mY3jR18.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR18.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU6 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K6 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY6 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp18 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR19, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i112 = i12;
                    androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K6, strAXYSYCVY6, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp18, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i112 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI815 = bv3FS6.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR19, 0.0f, 1, null), 0.5f), mY3jR17.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI815, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i112 & 112) | ((i112 << 6) & 896) | ((i112 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh10;
                } else {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp19 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp110 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp19, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR110.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp110);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR111.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR111.dUI84());
                    function2AXYSYCVY = mY3jR111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR111.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI816 = bv3FS7.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR112, 0.0f, 1, null), mY3jR110.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR110.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI816);
                    function0EszJ2B0a2 = mY3jR111.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY7, mY3jR111.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR111.dUI84());
                    function2AXYSYCVY2 = mY3jR111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR111.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU7 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K7 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY7 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR112, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i113 = i12;
                    androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K7, strAXYSYCVY7, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp111, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i113 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI817 = bv3FS7.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR112, 0.0f, 1, null), 0.5f), mY3jR110.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI817, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i113 & 112) | ((i113 << 6) & 896) | ((i113 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh11;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            str4 = str3;
            i14 = i11 & 8;
            if (i14 != 0) {
                if ((i10 & 3072) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i15;
                }
                if ((i11 & 16) != 0) {
                    if ((i10 & 24576) == 0) {
                        function1 = function0;
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i16 = 8192;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 9363) == 9362) {
                        if (i14 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                        }
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp112 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.rE2D9ww();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp113 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp112, false, null, null, (Function0) objSgXstV, 6, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR113.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp113);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR114.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn8, mY3jR114.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR114.dUI84());
                        function2AXYSYCVY = mY3jR114.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR114.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR115 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI818 = bv3FS8.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR115, 0.0f, 1, null), mY3jR113.yxejkub());
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY8 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR113.rjljd6i(), sFMiYaMK94T, 48);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI818);
                        function0EszJ2B0a2 = mY3jR114.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY8, mY3jR114.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp16, mY3jR114.dUI84());
                        function2AXYSYCVY2 = mY3jR114.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E16, mY3jR114.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU8 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K8 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                        String strAXYSYCVY8 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp114 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR115, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i114 = i12;
                        androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K8, strAXYSYCVY8, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp114, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i114 & 14, 3120, 55294);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhDUI819 = bv3FS8.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR115, 0.0f, 1, null), 0.5f), mY3jR113.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.gGesuy64();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI819, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i114 & 112) | ((i114 << 6) & 896) | ((i114 << 3) & 7168), 0);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh12;
                    } else {
                        if (i14 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                        }
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp115 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.rE2D9ww();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp116 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp115, false, null, null, (Function0) objSgXstV, 6, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR116.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp116);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR117.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn9, mY3jR117.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR117.dUI84());
                        function2AXYSYCVY = mY3jR117.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR117.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI8110 = bv3FS9.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR118, 0.0f, 1, null), mY3jR116.yxejkub());
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY9 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR116.rjljd6i(), sFMiYaMK94T, 48);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8110);
                        function0EszJ2B0a2 = mY3jR117.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY9, mY3jR117.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp18, mY3jR117.dUI84());
                        function2AXYSYCVY2 = mY3jR117.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E18, mY3jR117.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU9 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K9 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                        String strAXYSYCVY9 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp117 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR118, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i115 = i12;
                        androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K9, strAXYSYCVY9, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp117, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i115 & 14, 3120, 55294);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhDUI8111 = bv3FS9.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR118, 0.0f, 1, null), 0.5f), mY3jR116.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.gGesuy64();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8111, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i115 & 112) | ((i115 << 6) & 896) | ((i115 << 3) & 7168), 0);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh13;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function1 = function0;
                if ((i12 & 9363) == 9362) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp118 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp119 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp118, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR119.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp119);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1110.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn10, mY3jR1110.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR1110.dUI84());
                    function2AXYSYCVY = mY3jR1110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR1110.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1111 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI8112 = bv3FS10.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111, 0.0f, 1, null), mY3jR119.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY10 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR119.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8112);
                    function0EszJ2B0a2 = mY3jR1110.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY10, mY3jR1110.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp110, mY3jR1110.dUI84());
                    function2AXYSYCVY2 = mY3jR1110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E110, mY3jR1110.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU10 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K10 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY10 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1110 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR1111, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i116 = i12;
                    androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K10, strAXYSYCVY10, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1110, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i116 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI8113 = bv3FS10.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111, 0.0f, 1, null), 0.5f), mY3jR119.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8113, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i116 & 112) | ((i116 << 6) & 896) | ((i116 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh14;
                } else {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1111 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1112 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp1111, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1112.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp1112);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1113.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11, mY3jR1113.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR1113.dUI84());
                    function2AXYSYCVY = mY3jR1113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR1113.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS11 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI8114 = bv3FS11.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1114, 0.0f, 1, null), mY3jR1112.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY11 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR1112.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8114);
                    function0EszJ2B0a2 = mY3jR1113.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY11, mY3jR1113.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp112, mY3jR1113.dUI84());
                    function2AXYSYCVY2 = mY3jR1113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E112, mY3jR1113.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU11 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K11 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY11 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1113 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR1114, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i117 = i12;
                    androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K11, strAXYSYCVY11, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1113, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i117 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI8115 = bv3FS11.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1114, 0.0f, 1, null), 0.5f), mY3jR1112.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8115, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i117 & 112) | ((i117 << 6) & 896) | ((i117 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh15;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            jqavh2 = jqavh;
            if ((i11 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    function1 = function0;
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                if ((i12 & 9363) == 9362) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1114 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1115 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp1114, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1115.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp113 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp1115);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1116.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn12, mY3jR1116.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp113, mY3jR1116.dUI84());
                    function2AXYSYCVY = mY3jR1116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E113, mY3jR1116.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS12 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1117 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI8116 = bv3FS12.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1117, 0.0f, 1, null), mY3jR1115.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY12 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR1115.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp114 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8116);
                    function0EszJ2B0a2 = mY3jR1116.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY12, mY3jR1116.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp114, mY3jR1116.dUI84());
                    function2AXYSYCVY2 = mY3jR1116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E114, mY3jR1116.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU12 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K12 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY12 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1116 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR1117, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i118 = i12;
                    androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K12, strAXYSYCVY12, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1116, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i118 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI8117 = bv3FS12.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1117, 0.0f, 1, null), 0.5f), mY3jR1115.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8117, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i118 & 112) | ((i118 << 6) & 896) | ((i118 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh16;
                } else {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1117 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1118 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp1117, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1118 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1118.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp1118);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1119.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn13, mY3jR1119.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR1119.dUI84());
                    function2AXYSYCVY = mY3jR1119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E115, mY3jR1119.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS13 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI8118 = bv3FS13.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11110, 0.0f, 1, null), mY3jR1118.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY13 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR1118.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8118);
                    function0EszJ2B0a2 = mY3jR1119.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY13, mY3jR1119.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp116, mY3jR1119.dUI84());
                    function2AXYSYCVY2 = mY3jR1119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E116, mY3jR1119.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU13 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K13 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY13 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1119 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR11110, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i119 = i12;
                    androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K13, strAXYSYCVY13, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1119, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i119 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI8119 = bv3FS13.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11110, 0.0f, 1, null), 0.5f), mY3jR1118.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8119, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i119 & 112) | ((i119 << 6) & 896) | ((i119 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh17;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function1 = function0;
            if ((i12 & 9363) == 9362) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11110 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.rE2D9ww();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11111 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp11110, false, null, null, (Function0) objSgXstV, 6, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11111);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn14, mY3jR11112.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp117, mY3jR11112.dUI84());
                function2AXYSYCVY = mY3jR11112.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E117, mY3jR11112.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS14 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR11113 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI81110 = bv3FS14.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11113, 0.0f, 1, null), mY3jR11111.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY14 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR11111.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI81110);
                function0EszJ2B0a2 = mY3jR11112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY14, mY3jR11112.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp118, mY3jR11112.dUI84());
                function2AXYSYCVY2 = mY3jR11112.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E118, mY3jR11112.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU14 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K14 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                String strAXYSYCVY14 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11112 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR11113, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i1110 = i12;
                androidx.compose.ui.JQAVH jqavh18 = jqavh3;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K14, strAXYSYCVY14, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp11112, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1110 & 14, 3120, 55294);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhDUI81111 = bv3FS14.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11113, 0.0f, 1, null), 0.5f), mY3jR11111.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.gGesuy64();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI81111, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1110 & 112) | ((i1110 << 6) & 896) | ((i1110 << 3) & 7168), 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh18;
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11113 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.rE2D9ww();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11114 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp11113, false, null, null, (Function0) objSgXstV, 6, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11114 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11114.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp119 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11114);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn15, mY3jR11115.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR11115.dUI84());
                function2AXYSYCVY = mY3jR11115.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E119, mY3jR11115.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS15 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR11116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI81112 = bv3FS15.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11116, 0.0f, 1, null), mY3jR11114.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY15 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR11114.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1110 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI81112);
                function0EszJ2B0a2 = mY3jR11115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY15, mY3jR11115.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1110, mY3jR11115.dUI84());
                function2AXYSYCVY2 = mY3jR11115.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1110, mY3jR11115.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU15 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K15 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                String strAXYSYCVY15 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11115 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR11116, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i1111 = i12;
                androidx.compose.ui.JQAVH jqavh19 = jqavh3;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K15, strAXYSYCVY15, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp11115, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1111 & 14, 3120, 55294);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhDUI81113 = bv3FS15.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11116, 0.0f, 1, null), 0.5f), mY3jR11114.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.gGesuy64();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI81113, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1111 & 112) | ((i1111 << 6) & 896) | ((i1111 << 3) & 7168), 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh19;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        if ((i11 & 4) != 0) {
            if ((i10 & 384) == 0) {
                str4 = str3;
                if (sFMiYaMK94T.mTWLV(str4)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            i14 = i11 & 8;
            if (i14 != 0) {
                if ((i10 & 3072) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i15;
                }
                if ((i11 & 16) != 0) {
                    if ((i10 & 24576) == 0) {
                        function1 = function0;
                        if (sFMiYaMK94T.aNB31q(function1)) {
                            i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i16 = 8192;
                        }
                        i12 |= i16;
                    }
                    if ((i12 & 9363) == 9362) {
                        if (i14 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                        }
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp11116 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.rE2D9ww();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp11117 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp11116, false, null, null, (Function0) objSgXstV, 6, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn16 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11117.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11117);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR11118.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn16, mY3jR11118.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1111, mY3jR11118.dUI84());
                        function2AXYSYCVY = mY3jR11118.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111, mY3jR11118.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS16 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR11119 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI81114 = bv3FS16.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11119, 0.0f, 1, null), mY3jR11117.yxejkub());
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY16 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR11117.rjljd6i(), sFMiYaMK94T, 48);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1112 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI81114);
                        function0EszJ2B0a2 = mY3jR11118.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY16, mY3jR11118.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1112, mY3jR11118.dUI84());
                        function2AXYSYCVY2 = mY3jR11118.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1112, mY3jR11118.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU16 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K16 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                        String strAXYSYCVY16 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp11118 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR11119, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i1112 = i12;
                        androidx.compose.ui.JQAVH jqavh110 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K16, strAXYSYCVY16, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp11118, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1112 & 14, 3120, 55294);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhDUI81115 = bv3FS16.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11119, 0.0f, 1, null), 0.5f), mY3jR11117.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.gGesuy64();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI81115, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1112 & 112) | ((i1112 << 6) & 896) | ((i1112 << 3) & 7168), 0);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh110;
                    } else {
                        if (i14 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                        }
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp11119 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.rE2D9ww();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp111110 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp11119, false, null, null, (Function0) objSgXstV, 6, null);
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn17 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111110.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1113 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp111110);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR111111.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn17, mY3jR111111.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1113, mY3jR111111.dUI84());
                        function2AXYSYCVY = mY3jR111111.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1113, mY3jR111111.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS17 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH.MY3jR mY3jR111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI81116 = bv3FS17.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111112, 0.0f, 1, null), mY3jR111110.yxejkub());
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY17 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR111110.rjljd6i(), sFMiYaMK94T, 48);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1114 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI81116);
                        function0EszJ2B0a2 = mY3jR111111.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY17, mY3jR111111.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1114, mY3jR111111.dUI84());
                        function2AXYSYCVY2 = mY3jR111111.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1114, mY3jR111111.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU17 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K17 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                        String strAXYSYCVY17 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp111111 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR111112, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        int i1113 = i12;
                        androidx.compose.ui.JQAVH jqavh111 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K17, strAXYSYCVY17, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp111111, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                        androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1113 & 14, 3120, 55294);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhDUI81117 = bv3FS17.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111112, 0.0f, 1, null), 0.5f), mY3jR111110.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NZ3tK.gGesuy64();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI81117, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1113 & 112) | ((i1113 << 6) & 896) | ((i1113 << 3) & 7168), 0);
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh111;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function1 = function0;
                if ((i12 & 9363) == 9362) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111112 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111113 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp111112, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn18 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111113.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1115 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp111113);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111114.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn18, mY3jR111114.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1115, mY3jR111114.dUI84());
                    function2AXYSYCVY = mY3jR111114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1115, mY3jR111114.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS18 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111115 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI81118 = bv3FS18.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111115, 0.0f, 1, null), mY3jR111113.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY18 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR111113.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1116 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI81118);
                    function0EszJ2B0a2 = mY3jR111114.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY18, mY3jR111114.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1116, mY3jR111114.dUI84());
                    function2AXYSYCVY2 = mY3jR111114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1116, mY3jR111114.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU18 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K18 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY18 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111114 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR111115, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i1114 = i12;
                    androidx.compose.ui.JQAVH jqavh112 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K18, strAXYSYCVY18, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp111114, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1114 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI81119 = bv3FS18.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111115, 0.0f, 1, null), 0.5f), mY3jR111113.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI81119, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1114 & 112) | ((i1114 << 6) & 896) | ((i1114 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh112;
                } else {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111115 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111116 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp111115, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn19 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111116.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1117 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp111116);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111117.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn19, mY3jR111117.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1117, mY3jR111117.dUI84());
                    function2AXYSYCVY = mY3jR111117.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1117, mY3jR111117.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS19 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI811110 = bv3FS19.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111118, 0.0f, 1, null), mY3jR111116.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY19 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR111116.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1118 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI811110);
                    function0EszJ2B0a2 = mY3jR111117.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY19, mY3jR111117.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1118, mY3jR111117.dUI84());
                    function2AXYSYCVY2 = mY3jR111117.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1118, mY3jR111117.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU19 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K19 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY19 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111117 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR111118, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i1115 = i12;
                    androidx.compose.ui.JQAVH jqavh113 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K19, strAXYSYCVY19, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp111117, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1115 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI811111 = bv3FS19.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111118, 0.0f, 1, null), 0.5f), mY3jR111116.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI811111, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1115 & 112) | ((i1115 << 6) & 896) | ((i1115 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh113;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            jqavh2 = jqavh;
            if ((i11 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    function1 = function0;
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                if ((i12 & 9363) == 9362) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111118 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp111119 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp111118, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111119.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1119 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp111119);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1111110.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn110, mY3jR1111110.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1119, mY3jR1111110.dUI84());
                    function2AXYSYCVY = mY3jR1111110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1119, mY3jR1111110.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS110 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1111111 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI811112 = bv3FS110.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111111, 0.0f, 1, null), mY3jR111119.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY110 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR111119.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI811112);
                    function0EszJ2B0a2 = mY3jR1111110.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY110, mY3jR1111110.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11110, mY3jR1111110.dUI84());
                    function2AXYSYCVY2 = mY3jR1111110.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11110, mY3jR1111110.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU110 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K110 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY110 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1111110 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR1111111, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i1116 = i12;
                    androidx.compose.ui.JQAVH jqavh114 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K110, strAXYSYCVY110, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1111110, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1116 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI811113 = bv3FS110.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111111, 0.0f, 1, null), 0.5f), mY3jR111119.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI811113, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1116 & 112) | ((i1116 << 6) & 896) | ((i1116 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh114;
                } else {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1111111 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1111112 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp1111111, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111112.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11111 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp1111112);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1111113.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn111, mY3jR1111113.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11111, mY3jR1111113.dUI84());
                    function2AXYSYCVY = mY3jR1111113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111, mY3jR1111113.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS111 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1111114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI811114 = bv3FS111.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111114, 0.0f, 1, null), mY3jR1111112.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY111 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR1111112.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11112 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI811114);
                    function0EszJ2B0a2 = mY3jR1111113.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY111, mY3jR1111113.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11112, mY3jR1111113.dUI84());
                    function2AXYSYCVY2 = mY3jR1111113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11112, mY3jR1111113.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU111 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K111 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY111 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp1111113 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR1111114, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i1117 = i12;
                    androidx.compose.ui.JQAVH jqavh115 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K111, strAXYSYCVY111, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1111113, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1117 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI811115 = bv3FS111.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111114, 0.0f, 1, null), 0.5f), mY3jR1111112.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI811115, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1117 & 112) | ((i1117 << 6) & 896) | ((i1117 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh115;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function1 = function0;
            if ((i12 & 9363) == 9362) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp1111114 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.rE2D9ww();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp1111115 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp1111114, false, null, null, (Function0) objSgXstV, 6, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn112 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111115.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11113 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp1111115);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1111116.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn112, mY3jR1111116.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11113, mY3jR1111116.dUI84());
                function2AXYSYCVY = mY3jR1111116.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11113, mY3jR1111116.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS112 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR1111117 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI811116 = bv3FS112.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111117, 0.0f, 1, null), mY3jR1111115.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY112 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR1111115.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11114 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI811116);
                function0EszJ2B0a2 = mY3jR1111116.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY112, mY3jR1111116.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11114, mY3jR1111116.dUI84());
                function2AXYSYCVY2 = mY3jR1111116.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11114, mY3jR1111116.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU112 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K112 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                String strAXYSYCVY112 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp1111116 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR1111117, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i1118 = i12;
                androidx.compose.ui.JQAVH jqavh116 = jqavh3;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K112, strAXYSYCVY112, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1111116, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1118 & 14, 3120, 55294);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhDUI811117 = bv3FS112.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111117, 0.0f, 1, null), 0.5f), mY3jR1111115.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.gGesuy64();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI811117, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1118 & 112) | ((i1118 << 6) & 896) | ((i1118 << 3) & 7168), 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh116;
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp1111117 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.rE2D9ww();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp1111118 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp1111117, false, null, null, (Function0) objSgXstV, 6, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111118 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn113 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111118.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp1111118);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1111119.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn113, mY3jR1111119.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11115, mY3jR1111119.dUI84());
                function2AXYSYCVY = mY3jR1111119.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11115, mY3jR1111119.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS113 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR11111110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI811118 = bv3FS113.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11111110, 0.0f, 1, null), mY3jR1111118.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY113 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR1111118.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11116 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI811118);
                function0EszJ2B0a2 = mY3jR1111119.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY113, mY3jR1111119.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11116, mY3jR1111119.dUI84());
                function2AXYSYCVY2 = mY3jR1111119.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11116, mY3jR1111119.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU113 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K113 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                String strAXYSYCVY113 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp1111119 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR11111110, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i1119 = i12;
                androidx.compose.ui.JQAVH jqavh117 = jqavh3;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K113, strAXYSYCVY113, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1111119, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i1119 & 14, 3120, 55294);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhDUI811119 = bv3FS113.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11111110, 0.0f, 1, null), 0.5f), mY3jR1111118.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.gGesuy64();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI811119, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i1119 & 112) | ((i1119 << 6) & 896) | ((i1119 << 3) & 7168), 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh117;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        str4 = str3;
        i14 = i11 & 8;
        if (i14 != 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i15;
            }
            if ((i11 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    function1 = function0;
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                if ((i12 & 9363) == 9362) {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp11111110 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp11111111 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp11111110, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn114 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111111.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11117 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11111111);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11111112.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn114, mY3jR11111112.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11117, mY3jR11111112.dUI84());
                    function2AXYSYCVY = mY3jR11111112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11117, mY3jR11111112.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS114 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11111113 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI8111110 = bv3FS114.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11111113, 0.0f, 1, null), mY3jR11111111.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY114 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR11111111.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11118 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8111110);
                    function0EszJ2B0a2 = mY3jR11111112.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY114, mY3jR11111112.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11118, mY3jR11111112.dUI84());
                    function2AXYSYCVY2 = mY3jR11111112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11118, mY3jR11111112.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU114 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K114 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY114 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp11111112 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR11111113, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i11110 = i12;
                    androidx.compose.ui.JQAVH jqavh118 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K114, strAXYSYCVY114, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp11111112, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i11110 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI8111111 = bv3FS114.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11111113, 0.0f, 1, null), 0.5f), mY3jR11111111.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8111111, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i11110 & 112) | ((i11110 << 6) & 896) | ((i11110 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh118;
                } else {
                    if (i14 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                    }
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp11111113 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.rE2D9ww();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp11111114 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp11111113, false, null, null, (Function0) objSgXstV, 6, null);
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111114 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn115 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111114.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11119 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11111114);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11111115.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn115, mY3jR11111115.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11119, mY3jR11111115.dUI84());
                    function2AXYSYCVY = mY3jR11111115.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11119, mY3jR11111115.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS115 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11111116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI8111112 = bv3FS115.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11111116, 0.0f, 1, null), mY3jR11111114.yxejkub());
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY115 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR11111114.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8111112);
                    function0EszJ2B0a2 = mY3jR11111115.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY115, mY3jR11111115.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111110, mY3jR11111115.dUI84());
                    function2AXYSYCVY2 = mY3jR11111115.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111110, mY3jR11111115.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU115 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K115 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                    String strAXYSYCVY115 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp11111115 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR11111116, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    int i11111 = i12;
                    androidx.compose.ui.JQAVH jqavh119 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K115, strAXYSYCVY115, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp11111115, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i11111 & 14, 3120, 55294);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    androidx.compose.ui.JQAVH jqavhDUI8111113 = bv3FS115.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11111116, 0.0f, 1, null), 0.5f), mY3jR11111114.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NZ3tK.gGesuy64();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8111113, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i11111 & 112) | ((i11111 << 6) & 896) | ((i11111 << 3) & 7168), 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh119;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function1 = function0;
            if ((i12 & 9363) == 9362) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11111116 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.rE2D9ww();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11111117 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp11111116, false, null, null, (Function0) objSgXstV, 6, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11111117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn116 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11111117.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111111 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11111117);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11111118.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn116, mY3jR11111118.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111111, mY3jR11111118.dUI84());
                function2AXYSYCVY = mY3jR11111118.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111111, mY3jR11111118.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS116 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR11111119 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI8111114 = bv3FS116.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11111119, 0.0f, 1, null), mY3jR11111117.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY116 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR11111117.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111112 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8111114);
                function0EszJ2B0a2 = mY3jR11111118.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY116, mY3jR11111118.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111112, mY3jR11111118.dUI84());
                function2AXYSYCVY2 = mY3jR11111118.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111112, mY3jR11111118.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU116 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K116 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                String strAXYSYCVY116 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11111118 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR11111119, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i11112 = i12;
                androidx.compose.ui.JQAVH jqavh1110 = jqavh3;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K116, strAXYSYCVY116, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp11111118, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i11112 & 14, 3120, 55294);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhDUI8111115 = bv3FS116.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR11111119, 0.0f, 1, null), 0.5f), mY3jR11111117.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.gGesuy64();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8111115, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i11112 & 112) | ((i11112 << 6) & 896) | ((i11112 << 3) & 7168), 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1110;
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11111119 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.rE2D9ww();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp111111110 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp11111119, false, null, null, (Function0) objSgXstV, 6, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn117 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111110.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111113 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp111111110);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111111.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn117, mY3jR111111111.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111113, mY3jR111111111.dUI84());
                function2AXYSYCVY = mY3jR111111111.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111113, mY3jR111111111.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS117 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR111111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI8111116 = bv3FS117.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111111112, 0.0f, 1, null), mY3jR111111110.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY117 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR111111110.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111114 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8111116);
                function0EszJ2B0a2 = mY3jR111111111.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY117, mY3jR111111111.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111114, mY3jR111111111.dUI84());
                function2AXYSYCVY2 = mY3jR111111111.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111114, mY3jR111111111.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU117 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K117 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                String strAXYSYCVY117 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp111111111 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR111111112, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i11113 = i12;
                androidx.compose.ui.JQAVH jqavh1111 = jqavh3;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K117, strAXYSYCVY117, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp111111111, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i11113 & 14, 3120, 55294);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhDUI8111117 = bv3FS117.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111111112, 0.0f, 1, null), 0.5f), mY3jR111111110.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.gGesuy64();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8111117, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i11113 & 112) | ((i11113 << 6) & 896) | ((i11113 << 3) & 7168), 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1111;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        if ((i11 & 16) != 0) {
            if ((i10 & 24576) == 0) {
                function1 = function0;
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i12 |= i16;
            }
            if ((i12 & 9363) == 9362) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp111111112 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.rE2D9ww();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp111111113 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp111111112, false, null, null, (Function0) objSgXstV, 6, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn118 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111113.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp111111113);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111114.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn118, mY3jR111111114.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111115, mY3jR111111114.dUI84());
                function2AXYSYCVY = mY3jR111111114.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111115, mY3jR111111114.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS118 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR111111115 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI8111118 = bv3FS118.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111111115, 0.0f, 1, null), mY3jR111111113.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY118 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR111111113.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111116 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI8111118);
                function0EszJ2B0a2 = mY3jR111111114.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY118, mY3jR111111114.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111116, mY3jR111111114.dUI84());
                function2AXYSYCVY2 = mY3jR111111114.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111116, mY3jR111111114.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU118 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K118 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                String strAXYSYCVY118 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp111111114 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR111111115, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i11114 = i12;
                androidx.compose.ui.JQAVH jqavh1112 = jqavh3;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K118, strAXYSYCVY118, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp111111114, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i11114 & 14, 3120, 55294);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhDUI8111119 = bv3FS118.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111111115, 0.0f, 1, null), 0.5f), mY3jR111111113.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.gGesuy64();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI8111119, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i11114 & 112) | ((i11114 << 6) & 896) | ((i11114 << 3) & 7168), 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1112;
            } else {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
                }
                androidx.compose.ui.JQAVH jqavhZDWsfFRp111111115 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.rE2D9ww();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp111111116 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp111111115, false, null, null, (Function0) objSgXstV, 6, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn119 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111116.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp111111116);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111111117.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn119, mY3jR111111117.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111117, mY3jR111111117.dUI84());
                function2AXYSYCVY = mY3jR111111117.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111117, mY3jR111111117.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS119 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR111111118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI81111110 = bv3FS119.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111111118, 0.0f, 1, null), mY3jR111111116.yxejkub());
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY119 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR111111116.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI81111110);
                function0EszJ2B0a2 = mY3jR111111117.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY119, mY3jR111111117.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111118, mY3jR111111117.dUI84());
                function2AXYSYCVY2 = mY3jR111111117.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111118, mY3jR111111117.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU119 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K119 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
                String strAXYSYCVY119 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp111111117 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR111111118, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                int i11115 = i12;
                androidx.compose.ui.JQAVH jqavh1113 = jqavh3;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K119, strAXYSYCVY119, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp111111117, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i11115 & 14, 3120, 55294);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                androidx.compose.ui.JQAVH jqavhDUI81111111 = bv3FS119.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR111111118, 0.0f, 1, null), 0.5f), mY3jR111111116.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NZ3tK.gGesuy64();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI81111111, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i11115 & 112) | ((i11115 << 6) & 896) | ((i11115 << 3) & 7168), 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1113;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        function1 = function0;
        if ((i12 & 9363) == 9362) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp111111118 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.rE2D9ww();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp111111119 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp111111118, false, null, null, (Function0) objSgXstV, 6, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111111119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn1110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111111119.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111119 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E111119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp111111119);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111110 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111111110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1110, mY3jR1111111110.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111119, mY3jR1111111110.dUI84());
            function2AXYSYCVY = mY3jR1111111110.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111119, mY3jR1111111110.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS1110 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR1111111111 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhDUI81111112 = bv3FS1110.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111111111, 0.0f, 1, null), mY3jR111111119.yxejkub());
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY1110 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR111111119.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111110 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI81111112);
            function0EszJ2B0a2 = mY3jR1111111110.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY1110, mY3jR1111111110.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1111110, mY3jR1111111110.dUI84());
            function2AXYSYCVY2 = mY3jR1111111110.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1111110, mY3jR1111111110.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU1110 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K1110 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
            String strAXYSYCVY1110 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp1111111110 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR1111111111, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            int i11116 = i12;
            androidx.compose.ui.JQAVH jqavh1114 = jqavh3;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K1110, strAXYSYCVY1110, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1111111110, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
            androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i11116 & 14, 3120, 55294);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhDUI81111113 = bv3FS1110.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111111111, 0.0f, 1, null), 0.5f), mY3jR111111119.ivfTYNl());
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.gGesuy64();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI81111113, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i11116 & 112) | ((i11116 << 6) & 896) | ((i11116 << 3) & 7168), 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh1114;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(344449166, i12, -1, "com.paytm.android.chat.ui.screen.ProfileImagePreview (ProfileScreen.kt:1751)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp1111111111 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.IulfvIP
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.rE2D9ww();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp1111111112 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhZDWsfFRp1111111111, false, null, null, (Function0) objSgXstV, 6, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111111112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn1111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111111112.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111111 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp1111111112);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111113 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111111113.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1111, mY3jR1111111113.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1111111, mY3jR1111111113.dUI84());
            function2AXYSYCVY = mY3jR1111111113.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111111, mY3jR1111111113.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS1111 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR1111111114 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhDUI81111114 = bv3FS1111.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111111114, 0.0f, 1, null), mY3jR1111111112.yxejkub());
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY1111 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR1111111112.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111112 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhDUI81111114);
            function0EszJ2B0a2 = mY3jR1111111113.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY1111, mY3jR1111111113.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1111112, mY3jR1111111113.dUI84());
            function2AXYSYCVY2 = mY3jR1111111113.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1111112, mY3jR1111111113.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU1111 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K1111 = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.arrow_with_tail_left, sFMiYaMK94T, 0);
            String strAXYSYCVY1111 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_back, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp1111111113 = androidx.compose.foundation.SFMiYa.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR1111111114, fxz8mb.GU39Hcg.qLLw0g(16)), false, null, null, function1, 7, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.AJaMBK
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.oG3PNj((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            int i11117 = i12;
            androidx.compose.ui.JQAVH jqavh1115 = jqavh3;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998wELbhX59K1111, strAXYSYCVY1111, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp1111111113, false, (Function1) objSgXstV2, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
            androidx.compose.material.HTDmd.aXYSYCVY(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), Ncz6mJ.m7KrVcu(18, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, i11117 & 14, 3120, 55294);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhDUI81111115 = bv3FS1111.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR1111111114, 0.0f, 1, null), 0.5f), mY3jR1111111112.ivfTYNl());
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.IstGFG
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NZ3tK.gGesuy64();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            rrOpSI(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhDUI81111115, false, null, null, (Function0) objSgXstV3, 6, null), str2, str, str4, sFMiYaMK94T, (i11117 & 112) | ((i11117 << 6) & 896) | ((i11117 << 3) & 7168), 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh1115;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UUkLID
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.jwHWK(str, str2, str3, jqavh4, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int o2Yc6s8(androidx.compose.foundation.CPitRVD cPitRVD) {
        return cPitRVD.yxejkub();
    }

    public static final Unit oFBLnx7(Y2.SFMiYa sFMiYa, androidx.compose.ui.JQAVH jqavh, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa2, int i12) {
        dhljW(sFMiYa, jqavh, function1, sFMiYa2, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit oG3PNj(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit oZuW0(Y2.O5Z56VT6 o5z56vt6, androidx.compose.ui.JQAVH jqavh, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, Function1 function7, Function0 function8, Function0 function9, Function2 function10, Function0 function11, Function0 function12, Function1 function13, Function0 function14, Function1 function15, Function2 function16, Function0 function17, Function0 function18, int i10, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        r5PETn(o5z56vt6, jqavh, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), androidx.compose.runtime.FOuNY.eszJ2B0a(i12), i13);
        return Unit.INSTANCE;
    }

    public static final void oqgjooY(androidx.compose.ui.JQAVH jqavh, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1993846507);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1993846507, i12, -1, "com.paytm.android.chat.ui.screen.GetHelpForContactCard (ProfileScreen.kt:1150)");
            }
            jqavh3 = jqavh4;
            androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(900066984, true, new RFQ3AA8(function0), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.XLs0bX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.htsFy(jqavh3, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final androidx.compose.ui.text.ZTkvew3 p5ixf7A(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-478569733);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-478569733, i10, -1, "com.paytm.android.chat.ui.screen.<get-profileImageCardTextStyle> (ProfileScreen.kt:1906)");
        }
        androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp();
        androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), Ncz6mJ.m7KrVcu(14, sFMiYa, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, rNKsLmdZDWsfFRp, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zTkvew3;
    }

    public static final void pGHyP(final Y2.O5Z56VT6 o5z56vt6, final androidx.compose.foundation.CPitRVD cPitRVD, final boolean z10, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function1 function4, final Function1 function5, final Function0 function6, final Function0 function7, final Function2 function8, final Function0 function9, final Function0 function10, final Function0 function11, final Function1 function12, final Function0 function13, final Function1 function14, final Function2 function15, final Function0 function16, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        boolean z11;
        Function0 function17;
        Function0 function18;
        int i13;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(345537418);
        if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(o5z56vt6) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(cPitRVD) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            z11 = z10;
            i12 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
        } else {
            z11 = z10;
        }
        if ((i10 & 3072) == 0) {
            function17 = function0;
            i12 |= sFMiYaMK94T.aNB31q(function17) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        } else {
            function17 = function0;
        }
        if ((i10 & 24576) == 0) {
            function18 = function1;
            i12 |= sFMiYaMK94T.aNB31q(function18) ? 16384 : 8192;
        } else {
            function18 = function1;
        }
        if ((i10 & 196608) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function3) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function4) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function5) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function6) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (sFMiYaMK94T.aNB31q(function7) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function8) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function9) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function10) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function11) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function12) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function13) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function14) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function15) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function16) ? 536870912 : 268435456;
        }
        int i14 = i13;
        if ((i12 & 306783379) == 306783378 && (306783379 & i14) == 306783378 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(345537418, i12, i14, "com.paytm.android.chat.ui.screen.ProfileContent (ProfileScreen.kt:479)");
            }
            androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.foundation.Db8eU7XV.eszJ2B0a().zDWsfFRp(null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-281931702, true, new W7Cnq5(cPitRVD, z11, o5z56vt6, function4, function5, function11, function12, function3, function18, function2, function13, function15, function16, function14, function6, function7, function9, function8, function10, function17), sFMiYaMK94T, 54), sFMiYaMK94T, androidx.compose.runtime.HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.RwTuuqnz
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.zgyCN88q(o5z56vt6, cPitRVD, z10, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean pIeOLUO0(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final androidx.compose.ui.JQAVH pXVfQS(final Function1 function1, final Y2.SFMiYa sFMiYa, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(conditional, false, null, new Function0() { // from class: com.paytm.android.chat.ui.screen.U8IuGi0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NZ3tK.baBvqf(function1, sFMiYa);
            }
        }, 3, null), false, new Function1() { // from class: com.paytm.android.chat.ui.screen.MoZI6DVe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NZ3tK.zlPyDfl((androidx.compose.ui.semantics.XR9Xco) obj);
            }
        }, 1, null);
    }

    public static final androidx.compose.ui.text.ZTkvew3 pYrsb(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-258135819);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-258135819, i10, -1, "com.paytm.android.chat.ui.screen.<get-verifiedDetailsTextStyle> (ProfileScreen.kt:1939)");
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), Ncz6mJ.m7KrVcu(16, sFMiYa, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zTkvew3;
    }

    public static final void pfHToxF(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0213  */
    /* JADX WARN: Code duplicated, block: B:103:0x0217  */
    /* JADX WARN: Code duplicated, block: B:106:0x0236  */
    /* JADX WARN: Code duplicated, block: B:108:0x0244  */
    /* JADX WARN: Code duplicated, block: B:111:0x0272  */
    /* JADX WARN: Code duplicated, block: B:114:0x02df  */
    /* JADX WARN: Code duplicated, block: B:115:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:118:0x0304  */
    /* JADX WARN: Code duplicated, block: B:120:0x0319  */
    /* JADX WARN: Code duplicated, block: B:124:0x036a  */
    /* JADX WARN: Code duplicated, block: B:127:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:130:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x008d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0111  */
    /* JADX WARN: Code duplicated, block: B:82:0x0152  */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0162  */
    /* JADX WARN: Code duplicated, block: B:89:0x0181  */
    /* JADX WARN: Code duplicated, block: B:91:0x018f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x0207  */
    public static final void pjLCAo(androidx.compose.ui.JQAVH jqavh, final Y2.NUIvmoc nUIvmoc, final boolean z10, final Function0 function0, final Function0 function1, final Function0 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        boolean z11;
        int i13;
        int i14;
        int i15;
        final androidx.compose.ui.JQAVH jqavh3;
        final float fWsnPLH;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.QwG7ExJ qwG7ExJ;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        long jIvfTYNl;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.foundation.layout.BcXKTU bcXKTU;
        Object objSgXstV2;
        int i16;
        androidx.compose.foundation.layout.BcXKTU bcXKTU2;
        Object objSgXstV3;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-44469610);
        int i17 = i11 & 1;
        if (i17 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(nUIvmoc) ? 32 : 16;
        }
        int i18 = i12;
        if ((i11 & 4) == 0) {
            if ((i10 & 384) == 0) {
                z11 = z10;
                i18 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i18 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i18 |= i13;
            }
            if ((i11 & 16) != 0) {
                i18 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i18 |= i14;
            }
            if ((i11 & 32) != 0) {
                i18 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(function2)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i18 |= i15;
            }
            if ((74899 & i18) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44469610, i18, -1, "com.paytm.android.chat.ui.screen.Toolbar (ProfileScreen.kt:331)");
                }
                fWsnPLH = ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fxz8mb.GU39Hcg.qLLw0g(100));
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.chat.ui.screen.GYgUjW6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(NZ3tK.ixFdeR(function0, fWsnPLH));
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                qwG7ExJ = (androidx.compose.runtime.QwG7ExJ) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(56));
                sFMiYaMK94T.rJCQt16(868346589);
                if (yeAakhkZ(qwG7ExJ)) {
                    jIvfTYNl = AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0);
                } else {
                    jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
                }
                long j10 = jIvfTYNl;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhRjljd6i, j10, null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.UyXz6Ev
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.nCkWf(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                i16 = 1575942 | ((i18 >> 3) & 112);
                androidx.compose.animation.HicDZW.ivfTYNl(bcXKTU, z11, null, androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm, (Function1) objSgXstV2).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null), 0.0f, 2, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(822347720, true, new O5Z56VT6(function1), sFMiYaMK94T, 54), sFMiYaMK94T, i16, 26);
                sFMiYaMK94T = sFMiYaMK94T;
                bYzRfh(bcXKTU, yeAakhkZ(qwG7ExJ), nUIvmoc, sFMiYaMK94T, 6 | ((i18 << 3) & 896));
                sFMiYaMK94T.rJCQt16(246885864);
                if (yeAakhkZ(qwG7ExJ)) {
                    bcXKTU2 = bcXKTU;
                } else {
                    bcXKTU2 = bcXKTU;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, false, 2, null), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(246889875);
                if (nUIvmoc.qLLw0g()) {
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm2 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.EIrKRl7y
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.wzitIAJ8(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.HicDZW.ivfTYNl(bcXKTU2, z10, null, androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm2, (Function1) objSgXstV3).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null), 0.0f, 2, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(966720154, true, new AXWzg4r(function2), sFMiYaMK94T, 54), sFMiYaMK94T, i16, 26);
                    sFMiYaMK94T = sFMiYaMK94T;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(868414167);
                if (yeAakhkZ(qwG7ExJ)) {
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(1)), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh3 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.TjMcvU
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.g6RGH0(jqavh3, nUIvmoc, z10, function0, function1, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i18 |= 384;
        z11 = z10;
        if ((i11 & 8) != 0) {
            i18 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(function0)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i18 |= i13;
        }
        if ((i11 & 16) != 0) {
            i18 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(function1)) {
                i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i14 = 8192;
            }
            i18 |= i14;
        }
        if ((i11 & 32) != 0) {
            i18 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(function2)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i18 |= i15;
        }
        if ((74899 & i18) == 74898) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-44469610, i18, -1, "com.paytm.android.chat.ui.screen.Toolbar (ProfileScreen.kt:331)");
            }
            fWsnPLH = ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fxz8mb.GU39Hcg.qLLw0g(100));
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.chat.ui.screen.GYgUjW6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(NZ3tK.ixFdeR(function0, fWsnPLH));
                    }
                });
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            qwG7ExJ = (androidx.compose.runtime.QwG7ExJ) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhRjljd6i2 = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(56));
            sFMiYaMK94T.rJCQt16(868346589);
            if (yeAakhkZ(qwG7ExJ)) {
                jIvfTYNl = AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0);
            } else {
                jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
            }
            long j11 = jIvfTYNl;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhRjljd6i2, j11, null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR4.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
            function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm3 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.UyXz6Ev
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.nCkWf(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            i16 = 1575942 | ((i18 >> 3) & 112);
            androidx.compose.animation.HicDZW.ivfTYNl(bcXKTU, z11, null, androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm3, (Function1) objSgXstV2).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null), 0.0f, 2, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(822347720, true, new O5Z56VT6(function1), sFMiYaMK94T, 54), sFMiYaMK94T, i16, 26);
            sFMiYaMK94T = sFMiYaMK94T;
            bYzRfh(bcXKTU, yeAakhkZ(qwG7ExJ), nUIvmoc, sFMiYaMK94T, 6 | ((i18 << 3) & 896));
            sFMiYaMK94T.rJCQt16(246885864);
            if (yeAakhkZ(qwG7ExJ)) {
                bcXKTU2 = bcXKTU;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            } else {
                bcXKTU2 = bcXKTU;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(246889875);
            if (nUIvmoc.qLLw0g()) {
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm4 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.EIrKRl7y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.wzitIAJ8(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.ivfTYNl(bcXKTU2, z10, null, androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm4, (Function1) objSgXstV3).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null), 0.0f, 2, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(966720154, true, new AXWzg4r(function2), sFMiYaMK94T, 54), sFMiYaMK94T, i16, 26);
                sFMiYaMK94T = sFMiYaMK94T;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(868414167);
            if (yeAakhkZ(qwG7ExJ)) {
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(1)), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-44469610, i18, -1, "com.paytm.android.chat.ui.screen.Toolbar (ProfileScreen.kt:331)");
            }
            fWsnPLH = ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fxz8mb.GU39Hcg.qLLw0g(100));
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.chat.ui.screen.GYgUjW6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(NZ3tK.ixFdeR(function0, fWsnPLH));
                    }
                });
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            qwG7ExJ = (androidx.compose.runtime.QwG7ExJ) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhRjljd6i3 = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(56));
            sFMiYaMK94T.rJCQt16(868346589);
            if (yeAakhkZ(qwG7ExJ)) {
                jIvfTYNl = AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0);
            } else {
                jIvfTYNl = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl();
            }
            long j12 = jIvfTYNl;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhRjljd6i3, j12, null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR6.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
            function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
            function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
            bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm5 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.UyXz6Ev
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.nCkWf(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            i16 = 1575942 | ((i18 >> 3) & 112);
            androidx.compose.animation.HicDZW.ivfTYNl(bcXKTU, z11, null, androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm5, (Function1) objSgXstV2).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null), 0.0f, 2, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(822347720, true, new O5Z56VT6(function1), sFMiYaMK94T, 54), sFMiYaMK94T, i16, 26);
            sFMiYaMK94T = sFMiYaMK94T;
            bYzRfh(bcXKTU, yeAakhkZ(qwG7ExJ), nUIvmoc, sFMiYaMK94T, 6 | ((i18 << 3) & 896));
            sFMiYaMK94T.rJCQt16(246885864);
            if (yeAakhkZ(qwG7ExJ)) {
                bcXKTU2 = bcXKTU;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, androidx.compose.ui.JQAVH.eszJ2B0a, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            } else {
                bcXKTU2 = bcXKTU;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(246889875);
            if (nUIvmoc.qLLw0g()) {
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm6 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.EIrKRl7y
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.wzitIAJ8(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.ivfTYNl(bcXKTU2, z10, null, androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm6, (Function1) objSgXstV3).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null), 0.0f, 2, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(966720154, true, new AXWzg4r(function2), sFMiYaMK94T, 54), sFMiYaMK94T, i16, 26);
                sFMiYaMK94T = sFMiYaMK94T;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(868414167);
            if (yeAakhkZ(qwG7ExJ)) {
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(1)), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.TjMcvU
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.g6RGH0(jqavh3, nUIvmoc, z10, function0, function1, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit pv6OM(Y2.NUIvmoc nUIvmoc, boolean z10, Function0 function0, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aB0u11(nUIvmoc, z10, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void pwNLHN6(final VPCProfile viewModel, final Function0 onBackClick, final Function0 onChatClicked, final Function1 onPayCtaClicked, final Function0 onAddMemberClicked, final Function1 onChannelCTAClick, final Function2 onCopyClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onChatClicked, "onChatClicked");
        Intrinsics.checkNotNullParameter(onPayCtaClicked, "onPayCtaClicked");
        Intrinsics.checkNotNullParameter(onAddMemberClicked, "onAddMemberClicked");
        Intrinsics.checkNotNullParameter(onChannelCTAClick, "onChannelCTAClick");
        Intrinsics.checkNotNullParameter(onCopyClicked, "onCopyClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1506689821);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(viewModel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onBackClick) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onChatClicked) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onPayCtaClicked) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onAddMemberClicked) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onChannelCTAClick) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onCopyClicked) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1506689821, i11, -1, "com.paytm.android.chat.ui.screen.ProfileScreen (ProfileScreen.kt:149)");
            }
            androidx.compose.runtime.QwG7ExJ qwG7ExJAXYSYCVY = androidx.compose.runtime.SvaBAkIt.aXYSYCVY(viewModel.getState(), null, sFMiYaMK94T, 0, 1);
            androidx.compose.runtime.QwG7ExJ qwG7ExJAXYSYCVY2 = androidx.compose.runtime.SvaBAkIt.aXYSYCVY(viewModel.getIsLoading(), null, sFMiYaMK94T, 0, 1);
            androidx.compose.runtime.QwG7ExJ qwG7ExJEszJ2B0a = androidx.compose.runtime.SvaBAkIt.eszJ2B0a(viewModel.getSnackBarEvent(), new com.paytm.android.chat.viewmodels.W7Cnq5(null, null, 3, null), null, sFMiYaMK94T, 0, 2);
            androidx.compose.material.VaiTyLF vaiTyLFDUI84 = androidx.compose.material.FtRxP0tp.dUI84(null, null, sFMiYaMK94T, 0, 3);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I);
                objSgXstV = aliKj1I;
            }
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(new com.paytm.android.chat.ui.utils.JQAVH(vaiTyLFDUI84.aXYSYCVY(), qLaNltKDEszJ2B0a), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            Object value = qwG7ExJEszJ2B0a.getValue();
            sFMiYaMK94T.rJCQt16(-1746271574);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJEszJ2B0a) | sFMiYaMK94T.mTWLV(vaiTyLFDUI84);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new U080F(qwG7ExJEszJ2B0a, vaiTyLFDUI84, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(value, (Function2) objSgXstV3, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.PI2oT3rO.ivfTYNl(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null));
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.W8ZYB
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NZ3tK.sxIF4R1((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material.FtRxP0tp.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl, false, (Function1) objSgXstV4, 1, null), vaiTyLFDUI84, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(148160836, true, new VI3TfJlk(fjjWA4N), sFMiYaMK94T, 54), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(2002794655, true, new Gyx10a(viewModel, onBackClick, onChatClicked, onPayCtaClicked, onAddMemberClicked, onChannelCTAClick, onCopyClicked, qwG7ExJAXYSYCVY2, qwG7ExJAXYSYCVY), sFMiYaMK94T, 54), sFMiYaMK94T, 24576, 12582912, 131052);
            sFMiYaMK94T = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.HX5kI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.hFmLjv(viewModel, onBackClick, onChatClicked, onPayCtaClicked, onAddMemberClicked, onChannelCTAClick, onCopyClicked, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit qCP0O(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final void r1Qlf(final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-591799160);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-591799160, i11, -1, "com.paytm.android.chat.ui.screen.VerifiedName (ProfileScreen.kt:1064)");
            }
            String str2 = (String) com.paytm.android.chat.ItX6BnZf.osx7Pl0E(com.paytm.android.chat.LksRT6.chat_verified_name_text, sFMiYaMK94T, 0).getValue();
            androidx.compose.ui.text.ZTkvew3 zTkvew3T6NhO2 = t6NhO2(sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 12;
            float f11 = 16;
            androidx.compose.material.HTDmd.aXYSYCVY(str2, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 4, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3T6NhO2, sFMiYaMK94T, 0, 1572864, 65532);
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("previewIcon", new androidx.compose.foundation.text.Gyx10a(new androidx.compose.ui.text.IMpOqqn(fxz8mb.XR9Xco.osx7Pl0E(1), fxz8mb.XR9Xco.osx7Pl0E(1), androidx.compose.ui.text.PGzD6265.eszJ2B0a.ivfTYNl(), null), Acgsei.eszJ2B0a.zDWsfFRp())));
            androidx.compose.ui.text.LNd998w.MY3jR mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            mY3jR2.zPJpxWz(str);
            mY3jR2.zPJpxWz(" ");
            androidx.compose.foundation.text.NUIvmoc.aXYSYCVY(mY3jR2, "previewIcon", null, 2, null);
            androidx.compose.material.HTDmd.eLbhX59K(mY3jR2.rJCQt16(), androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, mapMapOf, null, pYrsb(sFMiYaMK94T, 0), sFMiYaMK94T, 48, 12582912, 98300);
            sFMiYaMK94T = sFMiYaMK94T;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.VxC6IxVA
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.iQJlO(str, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01be  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:127:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:129:0x0200  */
    /* JADX WARN: Code duplicated, block: B:131:0x0204  */
    /* JADX WARN: Code duplicated, block: B:134:0x020b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0214  */
    /* JADX WARN: Code duplicated, block: B:140:0x0219  */
    /* JADX WARN: Code duplicated, block: B:142:0x021d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0223  */
    /* JADX WARN: Code duplicated, block: B:145:0x0226  */
    /* JADX WARN: Code duplicated, block: B:149:0x022f  */
    /* JADX WARN: Code duplicated, block: B:150:0x0232  */
    /* JADX WARN: Code duplicated, block: B:152:0x0236  */
    /* JADX WARN: Code duplicated, block: B:154:0x023c  */
    /* JADX WARN: Code duplicated, block: B:155:0x023f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0247  */
    /* JADX WARN: Code duplicated, block: B:161:0x024c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0250  */
    /* JADX WARN: Code duplicated, block: B:165:0x0258  */
    /* JADX WARN: Code duplicated, block: B:169:0x0261  */
    /* JADX WARN: Code duplicated, block: B:171:0x0266  */
    /* JADX WARN: Code duplicated, block: B:173:0x026a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0272  */
    /* JADX WARN: Code duplicated, block: B:176:0x0275  */
    /* JADX WARN: Code duplicated, block: B:180:0x027d  */
    /* JADX WARN: Code duplicated, block: B:181:0x0282  */
    /* JADX WARN: Code duplicated, block: B:183:0x0288  */
    /* JADX WARN: Code duplicated, block: B:185:0x028e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0291  */
    /* JADX WARN: Code duplicated, block: B:190:0x0299  */
    /* JADX WARN: Code duplicated, block: B:191:0x029e  */
    /* JADX WARN: Code duplicated, block: B:193:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:195:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:196:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:200:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:201:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:203:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:205:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:206:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:210:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:211:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:213:0x02de  */
    /* JADX WARN: Code duplicated, block: B:215:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:216:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:220:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:221:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:223:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:226:0x0301  */
    /* JADX WARN: Code duplicated, block: B:228:0x0306  */
    /* JADX WARN: Code duplicated, block: B:231:0x0312  */
    /* JADX WARN: Code duplicated, block: B:239:0x0332 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x0334  */
    /* JADX WARN: Code duplicated, block: B:241:0x0337  */
    /* JADX WARN: Code duplicated, block: B:244:0x033f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0363  */
    /* JADX WARN: Code duplicated, block: B:250:0x0385  */
    /* JADX WARN: Code duplicated, block: B:251:0x038f  */
    /* JADX WARN: Code duplicated, block: B:254:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:257:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:258:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:261:0x0407  */
    /* JADX WARN: Code duplicated, block: B:263:0x0415  */
    /* JADX WARN: Code duplicated, block: B:266:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:268:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:271:0x0501  */
    /* JADX WARN: Code duplicated, block: B:274:0x051f  */
    /* JADX WARN: Code duplicated, block: B:277:0x0556  */
    /* JADX WARN: Code duplicated, block: B:281:0x0561  */
    /* JADX WARN: Code duplicated, block: B:283:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b1  */
    public static final void r5PETn(Y2.O5Z56VT6 profileUiState, androidx.compose.ui.JQAVH jqavh, final Function0 onBackClick, final Function0 onChatClicked, final Function0 onGetHelpForContactClicked, final Function0 onCreateNewContactClicked, final Function0 onAddToExistingContactClicked, final Function0 onPinToggleClicked, final Function1 onProfileImageClicked, final Function1 onPayCtaClicked, final Function0 showMoreClicked, final Function0 onAddMemberClicked, final Function2 onGroupMemberClicked, final Function0 onLeaveGroupClicked, final Function0 onEditGroupNameClicked, final Function1 onChannelCTAClick, final Function0 onAccountDetailsClicked, final Function1 onSelfAccountClick, final Function2 onCopyClicked, final Function0 onSelfAccountDetailsSectionClick, final Function0 onInviteViaLinkClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        androidx.compose.ui.JQAVH jqavh2;
        final androidx.compose.foundation.CPitRVD cPitRVDELbhX59K;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Y2.O5Z56VT6 o5z56vt6;
        boolean zMTWLV;
        Object objSgXstV3;
        Object objSgXstV4;
        Object objSgXstV5;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(profileUiState, "profileUiState");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onChatClicked, "onChatClicked");
        Intrinsics.checkNotNullParameter(onGetHelpForContactClicked, "onGetHelpForContactClicked");
        Intrinsics.checkNotNullParameter(onCreateNewContactClicked, "onCreateNewContactClicked");
        Intrinsics.checkNotNullParameter(onAddToExistingContactClicked, "onAddToExistingContactClicked");
        Intrinsics.checkNotNullParameter(onPinToggleClicked, "onPinToggleClicked");
        Intrinsics.checkNotNullParameter(onProfileImageClicked, "onProfileImageClicked");
        Intrinsics.checkNotNullParameter(onPayCtaClicked, "onPayCtaClicked");
        Intrinsics.checkNotNullParameter(showMoreClicked, "showMoreClicked");
        Intrinsics.checkNotNullParameter(onAddMemberClicked, "onAddMemberClicked");
        Intrinsics.checkNotNullParameter(onGroupMemberClicked, "onGroupMemberClicked");
        Intrinsics.checkNotNullParameter(onLeaveGroupClicked, "onLeaveGroupClicked");
        Intrinsics.checkNotNullParameter(onEditGroupNameClicked, "onEditGroupNameClicked");
        Intrinsics.checkNotNullParameter(onChannelCTAClick, "onChannelCTAClick");
        Intrinsics.checkNotNullParameter(onAccountDetailsClicked, "onAccountDetailsClicked");
        Intrinsics.checkNotNullParameter(onSelfAccountClick, "onSelfAccountClick");
        Intrinsics.checkNotNullParameter(onCopyClicked, "onCopyClicked");
        Intrinsics.checkNotNullParameter(onSelfAccountDetailsSectionClick, "onSelfAccountDetailsSectionClick");
        Intrinsics.checkNotNullParameter(onInviteViaLinkClicked, "onInviteViaLinkClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(23164673);
        if ((i13 & 1) != 0) {
            i14 = 2;
            i15 = i10 | 6;
        } else {
            i14 = 2;
            if ((i10 & 6) == 0) {
                i15 = i10 | (sFMiYaMK94T.mTWLV(profileUiState) ? 4 : 2);
            } else {
                i15 = i10;
            }
        }
        int i37 = i13 & 2;
        if (i37 != 0) {
            i15 |= 48;
        } else if ((i10 & 48) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        int i38 = i15;
        if ((i13 & 4) != 0) {
            i16 = i38 | 384;
        } else if ((i10 & 384) == 0) {
            i16 = i38 | (sFMiYaMK94T.aNB31q(onBackClick) ? 256 : 128);
        } else {
            i16 = i38;
        }
        if ((i13 & 8) != 0) {
            i17 = i16 | 3072;
        } else {
            int i39 = i16;
            if ((i10 & 3072) == 0) {
                i17 = i39 | (sFMiYaMK94T.aNB31q(onChatClicked) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN);
            } else {
                i17 = i39;
            }
        }
        if ((i13 & 16) != 0) {
            i18 = i17 | 24576;
        } else {
            int i40 = i17;
            if ((i10 & 24576) == 0) {
                i18 = i40 | (sFMiYaMK94T.aNB31q(onGetHelpForContactClicked) ? 16384 : 8192);
            } else {
                i18 = i40;
            }
        }
        if ((i13 & 32) != 0) {
            i18 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onCreateNewContactClicked) ? 131072 : 65536;
        }
        if ((i13 & 64) != 0) {
            i18 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onAddToExistingContactClicked) ? 1048576 : 524288;
        }
        int i41 = i18;
        if ((i13 & 128) == 0) {
            if ((i10 & 12582912) == 0) {
                i20 = i41 | (sFMiYaMK94T.aNB31q(onPinToggleClicked) ? 8388608 : 4194304);
            } else {
                i19 = i41;
            }
            if ((i13 & 256) != 0) {
                i21 = i19 | 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onProfileImageClicked)) {
                    i22 = 67108864;
                } else {
                    i22 = 33554432;
                }
                i21 = i19 | i22;
            } else {
                i21 = i19;
            }
            if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i21 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onPayCtaClicked)) {
                    i23 = 536870912;
                } else {
                    i23 = 268435456;
                }
                i21 |= i23;
            }
            i24 = i21;
            if ((i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                i25 = i11;
                i26 = i25 | 6;
            } else {
                i25 = i11;
                if ((i25 & 6) == 0) {
                    if (sFMiYaMK94T.aNB31q(showMoreClicked)) {
                        i27 = 4;
                    } else {
                        i27 = i14;
                    }
                    i26 = i25 | i27;
                } else {
                    i26 = i25;
                }
            }
            if ((i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                i26 |= 48;
            } else if ((i25 & 48) == 0) {
                i26 |= sFMiYaMK94T.aNB31q(onAddMemberClicked) ? 32 : 16;
            }
            i28 = i26;
            if ((i13 & 4096) != 0) {
                i28 |= 384;
            } else if ((i25 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(onGroupMemberClicked)) {
                    i29 = 256;
                } else {
                    i29 = 128;
                }
                i28 |= i29;
            }
            if ((i13 & 8192) != 0) {
                i28 |= 3072;
            } else if ((i25 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onLeaveGroupClicked)) {
                    i30 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i30 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i28 |= i30;
            }
            if ((i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0) {
                if ((i25 & 24576) == 0) {
                    i28 |= sFMiYaMK94T.aNB31q(onEditGroupNameClicked) ? 16384 : 8192;
                }
                if ((32768 & i13) != 0) {
                    if ((i25 & 196608) == 0) {
                        if (sFMiYaMK94T.aNB31q(onChannelCTAClick)) {
                            i31 = 131072;
                        } else {
                            i31 = 65536;
                        }
                        i28 |= i31;
                    }
                    if ((i13 & 65536) != 0) {
                        i28 |= 1572864;
                    } else if ((i25 & 1572864) == 0) {
                        if (sFMiYaMK94T.aNB31q(onAccountDetailsClicked)) {
                            i32 = 1048576;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    if ((i13 & 131072) != 0) {
                        i28 |= 12582912;
                    } else if ((i25 & 12582912) == 0) {
                        if (sFMiYaMK94T.aNB31q(onSelfAccountClick)) {
                            i33 = 8388608;
                        } else {
                            i33 = 4194304;
                        }
                        i28 |= i33;
                    }
                    if ((i13 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i25 & 100663296) == 0) {
                        if (sFMiYaMK94T.aNB31q(onCopyClicked)) {
                            i34 = 67108864;
                        } else {
                            i34 = 33554432;
                        }
                        i28 |= i34;
                    }
                    if ((i13 & 524288) != 0) {
                        i28 |= 805306368;
                    } else if ((i25 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(onSelfAccountDetailsSectionClick)) {
                            i35 = 536870912;
                        } else {
                            i35 = 268435456;
                        }
                        i28 |= i35;
                    }
                    if ((i13 & 1048576) != 0) {
                        i36 = i12 | 6;
                    } else if ((i12 & 6) == 0) {
                        i36 = i12 | (sFMiYaMK94T.aNB31q(onInviteViaLinkClicked) ? 4 : i14);
                    } else {
                        i36 = i12;
                    }
                    if ((i24 & 306783379) != 306783378 && (306783379 & i28) == 306783378 && (i36 & 3) == i14 && sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.qLLw0g();
                        o5z56vt6 = profileUiState;
                        jqavh3 = jqavh;
                        sFMiYa2 = sFMiYaMK94T;
                    } else {
                        if (i37 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh2 = jqavh;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                        }
                        cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Unit unit = Unit.INSTANCE;
                        sFMiYaMK94T.rJCQt16(5004770);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new VVpVRy(fjjWA4N, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                        function0EszJ2B0a = mY3jR2.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                        function2AXYSYCVY = mY3jR2.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        int i42 = i24 >> 3;
                        pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i42 & 7168) | (57344 & i42) | (458752 & i42) | (3670016 & i42) | (29360128 & i42) | (i42 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                        o5z56vt6 = profileUiState;
                        Y2.NUIvmoc nUIvmocIvfTYNl = o5z56vt6.ivfTYNl();
                        boolean zRD35B = rD35B(fjjWA4N);
                        sFMiYaMK94T.rJCQt16(5004770);
                        zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        pjLCAo(null, nUIvmocIvfTYNl, zRD35B, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                        boolean zQLLw0g = o5z56vt6.qLLw0g();
                        androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.animation.H8UuVVi h8UuVViGA0EO = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm, (Function1) objSgXstV4);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g, null, h8UuVViGA0EO, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh3 = jqavh4;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Y2.O5Z56VT6 o5z56vt7 = o5z56vt6;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.L6ItbIS
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return NZ3tK.oZuW0(o5z56vt7, jqavh3, onBackClick, onChatClicked, onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, onInviteViaLinkClicked, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i28 |= 196608;
                if ((i13 & 65536) != 0) {
                    i28 |= 1572864;
                } else if ((i25 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(onAccountDetailsClicked)) {
                        i32 = 1048576;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                if ((i13 & 131072) != 0) {
                    i28 |= 12582912;
                } else if ((i25 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(onSelfAccountClick)) {
                        i33 = 8388608;
                    } else {
                        i33 = 4194304;
                    }
                    i28 |= i33;
                }
                if ((i13 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i25 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(onCopyClicked)) {
                        i34 = 67108864;
                    } else {
                        i34 = 33554432;
                    }
                    i28 |= i34;
                }
                if ((i13 & 524288) != 0) {
                    i28 |= 805306368;
                } else if ((i25 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onSelfAccountDetailsSectionClick)) {
                        i35 = 536870912;
                    } else {
                        i35 = 268435456;
                    }
                    i28 |= i35;
                }
                if ((i13 & 1048576) != 0) {
                    i36 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    i36 = i12 | (sFMiYaMK94T.aNB31q(onInviteViaLinkClicked) ? 4 : i14);
                } else {
                    i36 = i12;
                }
                if ((i24 & 306783379) != 306783378) {
                    if (i37 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                    }
                    cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit2 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(5004770);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new VVpVRy(fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit2, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    int i43 = i24 >> 3;
                    pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i43 & 7168) | (57344 & i43) | (458752 & i43) | (3670016 & i43) | (29360128 & i43) | (i43 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                    o5z56vt6 = profileUiState;
                    Y2.NUIvmoc nUIvmocIvfTYNl2 = o5z56vt6.ivfTYNl();
                    boolean zRD35B2 = rD35B(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(5004770);
                    zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    pjLCAo(null, nUIvmocIvfTYNl2, zRD35B2, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                    boolean zQLLw0g2 = o5z56vt6.qLLw0g();
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm2 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.H8UuVVi h8UuVViGA0EO2 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm2, (Function1) objSgXstV4);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g2, null, h8UuVViGA0EO2, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh5;
                } else {
                    if (i37 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                    }
                    cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit3 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(5004770);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new VVpVRy(fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit3, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                    function0EszJ2B0a = mY3jR4.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR4.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                    function2AXYSYCVY = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    int i44 = i24 >> 3;
                    pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i44 & 7168) | (57344 & i44) | (458752 & i44) | (3670016 & i44) | (29360128 & i44) | (i44 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                    o5z56vt6 = profileUiState;
                    Y2.NUIvmoc nUIvmocIvfTYNl3 = o5z56vt6.ivfTYNl();
                    boolean zRD35B3 = rD35B(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(5004770);
                    zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    pjLCAo(null, nUIvmocIvfTYNl3, zRD35B3, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                    boolean zQLLw0g3 = o5z56vt6.qLLw0g();
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm3 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.H8UuVVi h8UuVViGA0EO3 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm3, (Function1) objSgXstV4);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g3, null, h8UuVViGA0EO3, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh6;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final Y2.O5Z56VT6 o5z56vt8 = o5z56vt6;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.L6ItbIS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.oZuW0(o5z56vt8, jqavh3, onBackClick, onChatClicked, onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, onInviteViaLinkClicked, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i28 |= 24576;
            if ((32768 & i13) != 0) {
                if ((i25 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(onChannelCTAClick)) {
                        i31 = 131072;
                    } else {
                        i31 = 65536;
                    }
                    i28 |= i31;
                }
                if ((i13 & 65536) != 0) {
                    i28 |= 1572864;
                } else if ((i25 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(onAccountDetailsClicked)) {
                        i32 = 1048576;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                if ((i13 & 131072) != 0) {
                    i28 |= 12582912;
                } else if ((i25 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(onSelfAccountClick)) {
                        i33 = 8388608;
                    } else {
                        i33 = 4194304;
                    }
                    i28 |= i33;
                }
                if ((i13 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i25 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(onCopyClicked)) {
                        i34 = 67108864;
                    } else {
                        i34 = 33554432;
                    }
                    i28 |= i34;
                }
                if ((i13 & 524288) != 0) {
                    i28 |= 805306368;
                } else if ((i25 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onSelfAccountDetailsSectionClick)) {
                        i35 = 536870912;
                    } else {
                        i35 = 268435456;
                    }
                    i28 |= i35;
                }
                if ((i13 & 1048576) != 0) {
                    i36 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    i36 = i12 | (sFMiYaMK94T.aNB31q(onInviteViaLinkClicked) ? 4 : i14);
                } else {
                    i36 = i12;
                }
                if ((i24 & 306783379) != 306783378) {
                    if (i37 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                    }
                    cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit4 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(5004770);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new VVpVRy(fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit4, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                    function0EszJ2B0a = mY3jR5.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR5.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                    function2AXYSYCVY = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    int i45 = i24 >> 3;
                    pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i45 & 7168) | (57344 & i45) | (458752 & i45) | (3670016 & i45) | (29360128 & i45) | (i45 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                    o5z56vt6 = profileUiState;
                    Y2.NUIvmoc nUIvmocIvfTYNl4 = o5z56vt6.ivfTYNl();
                    boolean zRD35B4 = rD35B(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(5004770);
                    zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    pjLCAo(null, nUIvmocIvfTYNl4, zRD35B4, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                    boolean zQLLw0g4 = o5z56vt6.qLLw0g();
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm4 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.H8UuVVi h8UuVViGA0EO4 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm4, (Function1) objSgXstV4);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g4, null, h8UuVViGA0EO4, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh7;
                } else {
                    if (i37 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                    }
                    cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit5 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(5004770);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new VVpVRy(fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit5, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                    function0EszJ2B0a = mY3jR6.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR6.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR6.dUI84());
                    function2AXYSYCVY = mY3jR6.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    int i46 = i24 >> 3;
                    pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i46 & 7168) | (57344 & i46) | (458752 & i46) | (3670016 & i46) | (29360128 & i46) | (i46 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                    o5z56vt6 = profileUiState;
                    Y2.NUIvmoc nUIvmocIvfTYNl5 = o5z56vt6.ivfTYNl();
                    boolean zRD35B5 = rD35B(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(5004770);
                    zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    pjLCAo(null, nUIvmocIvfTYNl5, zRD35B5, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                    boolean zQLLw0g5 = o5z56vt6.qLLw0g();
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm5 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.H8UuVVi h8UuVViGA0EO5 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm5, (Function1) objSgXstV4);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g5, null, h8UuVViGA0EO5, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh8;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final Y2.O5Z56VT6 o5z56vt9 = o5z56vt6;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.L6ItbIS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.oZuW0(o5z56vt9, jqavh3, onBackClick, onChatClicked, onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, onInviteViaLinkClicked, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i28 |= 196608;
            if ((i13 & 65536) != 0) {
                i28 |= 1572864;
            } else if ((i25 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(onAccountDetailsClicked)) {
                    i32 = 1048576;
                } else {
                    i32 = 524288;
                }
                i28 |= i32;
            }
            if ((i13 & 131072) != 0) {
                i28 |= 12582912;
            } else if ((i25 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(onSelfAccountClick)) {
                    i33 = 8388608;
                } else {
                    i33 = 4194304;
                }
                i28 |= i33;
            }
            if ((i13 & 262144) != 0) {
                i28 |= 100663296;
            } else if ((i25 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onCopyClicked)) {
                    i34 = 67108864;
                } else {
                    i34 = 33554432;
                }
                i28 |= i34;
            }
            if ((i13 & 524288) != 0) {
                i28 |= 805306368;
            } else if ((i25 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onSelfAccountDetailsSectionClick)) {
                    i35 = 536870912;
                } else {
                    i35 = 268435456;
                }
                i28 |= i35;
            }
            if ((i13 & 1048576) != 0) {
                i36 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                i36 = i12 | (sFMiYaMK94T.aNB31q(onInviteViaLinkClicked) ? 4 : i14);
            } else {
                i36 = i12;
            }
            if ((i24 & 306783379) != 306783378) {
                if (i37 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                }
                cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Unit unit6 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(5004770);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new VVpVRy(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit6, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh9 = jqavh2;
                function0EszJ2B0a = mY3jR7.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR7.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
                function2AXYSYCVY = mY3jR7.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i47 = i24 >> 3;
                pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i47 & 7168) | (57344 & i47) | (458752 & i47) | (3670016 & i47) | (29360128 & i47) | (i47 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                o5z56vt6 = profileUiState;
                Y2.NUIvmoc nUIvmocIvfTYNl6 = o5z56vt6.ivfTYNl();
                boolean zRD35B6 = rD35B(fjjWA4N);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                pjLCAo(null, nUIvmocIvfTYNl6, zRD35B6, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                boolean zQLLw0g6 = o5z56vt6.qLLw0g();
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm6 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViGA0EO6 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm6, (Function1) objSgXstV4);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g6, null, h8UuVViGA0EO6, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh9;
            } else {
                if (i37 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                }
                cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Unit unit7 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(5004770);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new VVpVRy(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit7, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh10 = jqavh2;
                function0EszJ2B0a = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR8.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR8.dUI84());
                function2AXYSYCVY = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR8.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i48 = i24 >> 3;
                pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i48 & 7168) | (57344 & i48) | (458752 & i48) | (3670016 & i48) | (29360128 & i48) | (i48 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                o5z56vt6 = profileUiState;
                Y2.NUIvmoc nUIvmocIvfTYNl7 = o5z56vt6.ivfTYNl();
                boolean zRD35B7 = rD35B(fjjWA4N);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                pjLCAo(null, nUIvmocIvfTYNl7, zRD35B7, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                boolean zQLLw0g7 = o5z56vt6.qLLw0g();
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm7 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViGA0EO7 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm7, (Function1) objSgXstV4);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g7, null, h8UuVViGA0EO7, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh10;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final Y2.O5Z56VT6 o5z56vt10 = o5z56vt6;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.L6ItbIS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.oZuW0(o5z56vt10, jqavh3, onBackClick, onChatClicked, onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, onInviteViaLinkClicked, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i20 = i41 | 12582912;
        i19 = i20;
        if ((i13 & 256) != 0) {
            i21 = i19 | 100663296;
        } else if ((i10 & 100663296) == 0) {
            if (sFMiYaMK94T.aNB31q(onProfileImageClicked)) {
                i22 = 67108864;
            } else {
                i22 = 33554432;
            }
            i21 = i19 | i22;
        } else {
            i21 = i19;
        }
        if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i21 |= 805306368;
        } else if ((i10 & 805306368) == 0) {
            if (sFMiYaMK94T.aNB31q(onPayCtaClicked)) {
                i23 = 536870912;
            } else {
                i23 = 268435456;
            }
            i21 |= i23;
        }
        i24 = i21;
        if ((i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            i25 = i11;
            i26 = i25 | 6;
        } else {
            i25 = i11;
            if ((i25 & 6) == 0) {
                if (sFMiYaMK94T.aNB31q(showMoreClicked)) {
                    i27 = 4;
                } else {
                    i27 = i14;
                }
                i26 = i25 | i27;
            } else {
                i26 = i25;
            }
        }
        if ((i13 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            i26 |= 48;
        } else if ((i25 & 48) == 0) {
            i26 |= sFMiYaMK94T.aNB31q(onAddMemberClicked) ? 32 : 16;
        }
        i28 = i26;
        if ((i13 & 4096) != 0) {
            i28 |= 384;
        } else if ((i25 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(onGroupMemberClicked)) {
                i29 = 256;
            } else {
                i29 = 128;
            }
            i28 |= i29;
        }
        if ((i13 & 8192) != 0) {
            i28 |= 3072;
        } else if ((i25 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onLeaveGroupClicked)) {
                i30 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i30 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i28 |= i30;
        }
        if ((i13 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0) {
            if ((i25 & 24576) == 0) {
                i28 |= sFMiYaMK94T.aNB31q(onEditGroupNameClicked) ? 16384 : 8192;
            }
            if ((32768 & i13) != 0) {
                if ((i25 & 196608) == 0) {
                    if (sFMiYaMK94T.aNB31q(onChannelCTAClick)) {
                        i31 = 131072;
                    } else {
                        i31 = 65536;
                    }
                    i28 |= i31;
                }
                if ((i13 & 65536) != 0) {
                    i28 |= 1572864;
                } else if ((i25 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(onAccountDetailsClicked)) {
                        i32 = 1048576;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                if ((i13 & 131072) != 0) {
                    i28 |= 12582912;
                } else if ((i25 & 12582912) == 0) {
                    if (sFMiYaMK94T.aNB31q(onSelfAccountClick)) {
                        i33 = 8388608;
                    } else {
                        i33 = 4194304;
                    }
                    i28 |= i33;
                }
                if ((i13 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i25 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(onCopyClicked)) {
                        i34 = 67108864;
                    } else {
                        i34 = 33554432;
                    }
                    i28 |= i34;
                }
                if ((i13 & 524288) != 0) {
                    i28 |= 805306368;
                } else if ((i25 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onSelfAccountDetailsSectionClick)) {
                        i35 = 536870912;
                    } else {
                        i35 = 268435456;
                    }
                    i28 |= i35;
                }
                if ((i13 & 1048576) != 0) {
                    i36 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    i36 = i12 | (sFMiYaMK94T.aNB31q(onInviteViaLinkClicked) ? 4 : i14);
                } else {
                    i36 = i12;
                }
                if ((i24 & 306783379) != 306783378) {
                    if (i37 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                    }
                    cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit8 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(5004770);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new VVpVRy(fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit8, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp8);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh11 = jqavh2;
                    function0EszJ2B0a = mY3jR9.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn8, mY3jR9.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR9.dUI84());
                    function2AXYSYCVY = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR9.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    int i49 = i24 >> 3;
                    pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i49 & 7168) | (57344 & i49) | (458752 & i49) | (3670016 & i49) | (29360128 & i49) | (i49 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                    o5z56vt6 = profileUiState;
                    Y2.NUIvmoc nUIvmocIvfTYNl8 = o5z56vt6.ivfTYNl();
                    boolean zRD35B8 = rD35B(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(5004770);
                    zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    pjLCAo(null, nUIvmocIvfTYNl8, zRD35B8, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                    boolean zQLLw0g8 = o5z56vt6.qLLw0g();
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm8 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.H8UuVVi h8UuVViGA0EO8 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm8, (Function1) objSgXstV4);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g8, null, h8UuVViGA0EO8, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh11;
                } else {
                    if (i37 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                    }
                    cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit9 = Unit.INSTANCE;
                    sFMiYaMK94T.rJCQt16(5004770);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new VVpVRy(fjjWA4N, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit9, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp9);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    androidx.compose.ui.JQAVH jqavh12 = jqavh2;
                    function0EszJ2B0a = mY3jR10.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn9, mY3jR10.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR10.dUI84());
                    function2AXYSYCVY = mY3jR10.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR10.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    int i410 = i24 >> 3;
                    pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i410 & 7168) | (57344 & i410) | (458752 & i410) | (3670016 & i410) | (29360128 & i410) | (i410 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                    o5z56vt6 = profileUiState;
                    Y2.NUIvmoc nUIvmocIvfTYNl9 = o5z56vt6.ivfTYNl();
                    boolean zRD35B9 = rD35B(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(5004770);
                    zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    pjLCAo(null, nUIvmocIvfTYNl9, zRD35B9, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                    boolean zQLLw0g9 = o5z56vt6.qLLw0g();
                    androidx.compose.animation.core.AjKBk ajKBkUYRSwDm9 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.H8UuVVi h8UuVViGA0EO9 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm9, (Function1) objSgXstV4);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g9, null, h8UuVViGA0EO9, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh12;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final Y2.O5Z56VT6 o5z56vt11 = o5z56vt6;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.L6ItbIS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return NZ3tK.oZuW0(o5z56vt11, jqavh3, onBackClick, onChatClicked, onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, onInviteViaLinkClicked, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i28 |= 196608;
            if ((i13 & 65536) != 0) {
                i28 |= 1572864;
            } else if ((i25 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(onAccountDetailsClicked)) {
                    i32 = 1048576;
                } else {
                    i32 = 524288;
                }
                i28 |= i32;
            }
            if ((i13 & 131072) != 0) {
                i28 |= 12582912;
            } else if ((i25 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(onSelfAccountClick)) {
                    i33 = 8388608;
                } else {
                    i33 = 4194304;
                }
                i28 |= i33;
            }
            if ((i13 & 262144) != 0) {
                i28 |= 100663296;
            } else if ((i25 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onCopyClicked)) {
                    i34 = 67108864;
                } else {
                    i34 = 33554432;
                }
                i28 |= i34;
            }
            if ((i13 & 524288) != 0) {
                i28 |= 805306368;
            } else if ((i25 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onSelfAccountDetailsSectionClick)) {
                    i35 = 536870912;
                } else {
                    i35 = 268435456;
                }
                i28 |= i35;
            }
            if ((i13 & 1048576) != 0) {
                i36 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                i36 = i12 | (sFMiYaMK94T.aNB31q(onInviteViaLinkClicked) ? 4 : i14);
            } else {
                i36 = i12;
            }
            if ((i24 & 306783379) != 306783378) {
                if (i37 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                }
                cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Unit unit10 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(5004770);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new VVpVRy(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit10, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp10 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp10);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh13 = jqavh2;
                function0EszJ2B0a = mY3jR11.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn10, mY3jR11.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR11.dUI84());
                function2AXYSYCVY = mY3jR11.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR11.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i411 = i24 >> 3;
                pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i411 & 7168) | (57344 & i411) | (458752 & i411) | (3670016 & i411) | (29360128 & i411) | (i411 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                o5z56vt6 = profileUiState;
                Y2.NUIvmoc nUIvmocIvfTYNl10 = o5z56vt6.ivfTYNl();
                boolean zRD35B10 = rD35B(fjjWA4N);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                pjLCAo(null, nUIvmocIvfTYNl10, zRD35B10, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                boolean zQLLw0g10 = o5z56vt6.qLLw0g();
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm10 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViGA0EO10 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm10, (Function1) objSgXstV4);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g10, null, h8UuVViGA0EO10, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh13;
            } else {
                if (i37 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                }
                cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Unit unit11 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(5004770);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new VVpVRy(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit11, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh14 = jqavh2;
                function0EszJ2B0a = mY3jR12.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11, mY3jR12.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR12.dUI84());
                function2AXYSYCVY = mY3jR12.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR12.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS11 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i412 = i24 >> 3;
                pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i412 & 7168) | (57344 & i412) | (458752 & i412) | (3670016 & i412) | (29360128 & i412) | (i412 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                o5z56vt6 = profileUiState;
                Y2.NUIvmoc nUIvmocIvfTYNl11 = o5z56vt6.ivfTYNl();
                boolean zRD35B11 = rD35B(fjjWA4N);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                pjLCAo(null, nUIvmocIvfTYNl11, zRD35B11, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                boolean zQLLw0g11 = o5z56vt6.qLLw0g();
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm11 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViGA0EO11 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm11, (Function1) objSgXstV4);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g11, null, h8UuVViGA0EO11, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh14;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final Y2.O5Z56VT6 o5z56vt12 = o5z56vt6;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.L6ItbIS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.oZuW0(o5z56vt12, jqavh3, onBackClick, onChatClicked, onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, onInviteViaLinkClicked, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i28 |= 24576;
        if ((32768 & i13) != 0) {
            if ((i25 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(onChannelCTAClick)) {
                    i31 = 131072;
                } else {
                    i31 = 65536;
                }
                i28 |= i31;
            }
            if ((i13 & 65536) != 0) {
                i28 |= 1572864;
            } else if ((i25 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(onAccountDetailsClicked)) {
                    i32 = 1048576;
                } else {
                    i32 = 524288;
                }
                i28 |= i32;
            }
            if ((i13 & 131072) != 0) {
                i28 |= 12582912;
            } else if ((i25 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(onSelfAccountClick)) {
                    i33 = 8388608;
                } else {
                    i33 = 4194304;
                }
                i28 |= i33;
            }
            if ((i13 & 262144) != 0) {
                i28 |= 100663296;
            } else if ((i25 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onCopyClicked)) {
                    i34 = 67108864;
                } else {
                    i34 = 33554432;
                }
                i28 |= i34;
            }
            if ((i13 & 524288) != 0) {
                i28 |= 805306368;
            } else if ((i25 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onSelfAccountDetailsSectionClick)) {
                    i35 = 536870912;
                } else {
                    i35 = 268435456;
                }
                i28 |= i35;
            }
            if ((i13 & 1048576) != 0) {
                i36 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                i36 = i12 | (sFMiYaMK94T.aNB31q(onInviteViaLinkClicked) ? 4 : i14);
            } else {
                i36 = i12;
            }
            if ((i24 & 306783379) != 306783378) {
                if (i37 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                }
                cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Unit unit12 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(5004770);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new VVpVRy(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit12, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp12 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp12);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh15 = jqavh2;
                function0EszJ2B0a = mY3jR13.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn12, mY3jR13.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR13.dUI84());
                function2AXYSYCVY = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR13.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS12 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i413 = i24 >> 3;
                pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i413 & 7168) | (57344 & i413) | (458752 & i413) | (3670016 & i413) | (29360128 & i413) | (i413 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                o5z56vt6 = profileUiState;
                Y2.NUIvmoc nUIvmocIvfTYNl12 = o5z56vt6.ivfTYNl();
                boolean zRD35B12 = rD35B(fjjWA4N);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                pjLCAo(null, nUIvmocIvfTYNl12, zRD35B12, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                boolean zQLLw0g12 = o5z56vt6.qLLw0g();
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm12 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViGA0EO12 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm12, (Function1) objSgXstV4);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g12, null, h8UuVViGA0EO12, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh15;
            } else {
                if (i37 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
                }
                cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Unit unit13 = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(5004770);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new VVpVRy(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit13, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp13 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp13);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                androidx.compose.ui.JQAVH jqavh16 = jqavh2;
                function0EszJ2B0a = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn13, mY3jR14.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR14.dUI84());
                function2AXYSYCVY = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR14.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS13 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                int i414 = i24 >> 3;
                pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i414 & 7168) | (57344 & i414) | (458752 & i414) | (3670016 & i414) | (29360128 & i414) | (i414 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
                o5z56vt6 = profileUiState;
                Y2.NUIvmoc nUIvmocIvfTYNl13 = o5z56vt6.ivfTYNl();
                boolean zRD35B13 = rD35B(fjjWA4N);
                sFMiYaMK94T.rJCQt16(5004770);
                zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                pjLCAo(null, nUIvmocIvfTYNl13, zRD35B13, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
                boolean zQLLw0g13 = o5z56vt6.qLLw0g();
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm13 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViGA0EO13 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm13, (Function1) objSgXstV4);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g13, null, h8UuVViGA0EO13, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh16;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final Y2.O5Z56VT6 o5z56vt13 = o5z56vt6;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.L6ItbIS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.oZuW0(o5z56vt13, jqavh3, onBackClick, onChatClicked, onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, onInviteViaLinkClicked, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i28 |= 196608;
        if ((i13 & 65536) != 0) {
            i28 |= 1572864;
        } else if ((i25 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(onAccountDetailsClicked)) {
                i32 = 1048576;
            } else {
                i32 = 524288;
            }
            i28 |= i32;
        }
        if ((i13 & 131072) != 0) {
            i28 |= 12582912;
        } else if ((i25 & 12582912) == 0) {
            if (sFMiYaMK94T.aNB31q(onSelfAccountClick)) {
                i33 = 8388608;
            } else {
                i33 = 4194304;
            }
            i28 |= i33;
        }
        if ((i13 & 262144) != 0) {
            i28 |= 100663296;
        } else if ((i25 & 100663296) == 0) {
            if (sFMiYaMK94T.aNB31q(onCopyClicked)) {
                i34 = 67108864;
            } else {
                i34 = 33554432;
            }
            i28 |= i34;
        }
        if ((i13 & 524288) != 0) {
            i28 |= 805306368;
        } else if ((i25 & 805306368) == 0) {
            if (sFMiYaMK94T.aNB31q(onSelfAccountDetailsSectionClick)) {
                i35 = 536870912;
            } else {
                i35 = 268435456;
            }
            i28 |= i35;
        }
        if ((i13 & 1048576) != 0) {
            i36 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i36 = i12 | (sFMiYaMK94T.aNB31q(onInviteViaLinkClicked) ? 4 : i14);
        } else {
            i36 = i12;
        }
        if ((i24 & 306783379) != 306783378) {
            if (i37 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
            }
            cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit14 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(5004770);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new VVpVRy(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit14, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp14 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp14);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
            androidx.compose.ui.JQAVH jqavh17 = jqavh2;
            function0EszJ2B0a = mY3jR15.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn14, mY3jR15.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp14, mY3jR15.dUI84());
            function2AXYSYCVY = mY3jR15.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E14, mY3jR15.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS14 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i415 = i24 >> 3;
            pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i415 & 7168) | (57344 & i415) | (458752 & i415) | (3670016 & i415) | (29360128 & i415) | (i415 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
            o5z56vt6 = profileUiState;
            Y2.NUIvmoc nUIvmocIvfTYNl14 = o5z56vt6.ivfTYNl();
            boolean zRD35B14 = rD35B(fjjWA4N);
            sFMiYaMK94T.rJCQt16(5004770);
            zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            pjLCAo(null, nUIvmocIvfTYNl14, zRD35B14, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
            boolean zQLLw0g14 = o5z56vt6.qLLw0g();
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm14 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.H8UuVVi h8UuVViGA0EO14 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm14, (Function1) objSgXstV4);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g14, null, h8UuVViGA0EO14, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh17;
        } else {
            if (i37 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(23164673, i24, i28, "com.paytm.android.chat.ui.screen.ProfileScreeContent (ProfileScreen.kt:253)");
            }
            cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit15 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(5004770);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new VVpVRy(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit15, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp15 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(jqavh2, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp15);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR16 = androidx.compose.ui.node.W7Cnq5.dUI84;
            androidx.compose.ui.JQAVH jqavh18 = jqavh2;
            function0EszJ2B0a = mY3jR16.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn15, mY3jR16.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR16.dUI84());
            function2AXYSYCVY = mY3jR16.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR16.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS15 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            int i416 = i24 >> 3;
            pGHyP(profileUiState, cPitRVDELbhX59K, rD35B(fjjWA4N), onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onInviteViaLinkClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, sFMiYaMK94T, (i24 & 14) | (i416 & 7168) | (57344 & i416) | (458752 & i416) | (3670016 & i416) | (29360128 & i416) | (i416 & 234881024) | ((i28 << 27) & 1879048192), ((i28 >> 3) & 126) | ((i36 << 6) & 896) | (i28 & 7168) | (57344 & i28) | (458752 & i28) | (3670016 & i28) | (29360128 & i28) | (234881024 & i28) | (1879048192 & i28));
            o5z56vt6 = profileUiState;
            Y2.NUIvmoc nUIvmocIvfTYNl15 = o5z56vt6.ivfTYNl();
            boolean zRD35B15 = rD35B(fjjWA4N);
            sFMiYaMK94T.rJCQt16(5004770);
            zMTWLV = sFMiYaMK94T.mTWLV(cPitRVDELbhX59K);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.GOEop
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(NZ3tK.o2Yc6s8(cPitRVDELbhX59K));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            pjLCAo(null, nUIvmocIvfTYNl15, zRD35B15, (Function0) objSgXstV3, onBackClick, onChatClicked, sFMiYaMK94T, (i24 << 6) & 516096, 1);
            boolean zQLLw0g15 = o5z56vt6.qLLw0g();
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm15 = androidx.compose.animation.core.JQAVH.uYRSwDm(0, 0, null, 7, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.QZbqw9bE
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.cSo0B(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.H8UuVVi h8UuVViGA0EO15 = androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm15, (Function1) objSgXstV4);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YPuLKyXn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.bJd1xA(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.HicDZW.osx7Pl0E(zQLLw0g15, null, h8UuVViGA0EO15, androidx.compose.animation.Jg4Z0Io9.f4bPf(null, (Function1) objSgXstV5, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-753579169, true, new SFMiYa(o5z56vt6, onProfileImageClicked), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh18;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final Y2.O5Z56VT6 o5z56vt14 = o5z56vt6;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.L6ItbIS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.oZuW0(o5z56vt14, jqavh3, onBackClick, onChatClicked, onGetHelpForContactClicked, onCreateNewContactClicked, onAddToExistingContactClicked, onPinToggleClicked, onProfileImageClicked, onPayCtaClicked, showMoreClicked, onAddMemberClicked, onGroupMemberClicked, onLeaveGroupClicked, onEditGroupNameClicked, onChannelCTAClick, onAccountDetailsClicked, onSelfAccountClick, onCopyClicked, onSelfAccountDetailsSectionClick, onInviteViaLinkClicked, i10, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rCZ0V(androidx.compose.ui.JQAVH jqavh, boolean z10, boolean z11, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        iQPti(jqavh, z10, z11, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final boolean rD35B(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit rE2D9ww() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:64:0x0105  */
    /* JADX WARN: Code duplicated, block: B:65:0x012f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0135  */
    /* JADX WARN: Code duplicated, block: B:69:0x013b  */
    /* JADX WARN: Code duplicated, block: B:87:0x028b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0295  */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    public static final void rrOpSI(androidx.compose.ui.JQAVH jqavh, final String str, final String str2, final String str3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K;
        androidx.compose.ui.JQAVH jqavh4;
        final androidx.compose.ui.JQAVH jqavh5;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-906265611);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i11 & 4) == 0) {
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.mTWLV(str3)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-906265611, i12, -1, "com.paytm.android.chat.ui.screen.Avatar (ProfileScreen.kt:1803)");
                }
                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_icon_default_avatar, sFMiYaMK94T, 0);
                if (str != null || StringsKt.isBlank(str)) {
                    sFMiYaMK94T.rJCQt16(-393801799);
                    if (!AppUtilKt.oFBLnx7(str2)) {
                        sFMiYaMK94T.rJCQt16(-393792561);
                        int i15 = ((i12 << 6) & 896) | 3072;
                        androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_avatar_icon, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh6, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, i15, 0);
                        jqavh4 = jqavh6;
                        sFMiYaMK94T.uYRSwDm();
                    } else if (!com.paytm.android.chat.utils.HicDZW.eszJ2B0a(str3) || AppUtilKt.fIz14cTt(str3)) {
                        androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                        sFMiYaMK94T.rJCQt16(-393435689);
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh7, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                        jqavh4 = jqavh7;
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-393204243);
                        sFMiYaMK94T.sVizei(957147741, str3);
                        Pair pairRJCQt16 = com.paytm.android.chat.ui.components.chat.Bv3FS.rJCQt16(str2);
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavh3, ((androidx.compose.ui.graphics.ANa7XE) pairRJCQt16.getFirst()).sMxPLer(), null, 2, null);
                        androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                        Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.material.HTDmd.aXYSYCVY(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(((androidx.compose.ui.graphics.ANa7XE) pairRJCQt16.getSecond()).sMxPLer(), Ncz6mJ.m7KrVcu(40, sFMiYaMK94T, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYaMK94T, (i12 >> 9) & 14, 0, 65534);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.gOqrBax();
                        sFMiYaMK94T.uYRSwDm();
                        jqavh4 = jqavh8;
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-394134398);
                    sFMiYaMK94T.sVizei(957117616, str);
                    androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                    com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(str, null, null, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh9, null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYaMK94T, ((i12 >> 3) & 14) | 100663296 | ((i12 << 12) & 57344), com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                    sFMiYaMK94T = sFMiYaMK94T;
                    jqavh4 = jqavh9;
                    sFMiYaMK94T.gOqrBax();
                    sFMiYaMK94T.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh5 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh5 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.EKUrxa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return NZ3tK.hOK23P5(jqavh5, str, str2, str3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.mTWLV(str3)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) == 1170) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-906265611, i12, -1, "com.paytm.android.chat.ui.screen.Avatar (ProfileScreen.kt:1803)");
            }
            lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_icon_default_avatar, sFMiYaMK94T, 0);
            if (str != null) {
                sFMiYaMK94T.rJCQt16(-393801799);
                if (!AppUtilKt.oFBLnx7(str2)) {
                    sFMiYaMK94T.rJCQt16(-393792561);
                    int i16 = ((i12 << 6) & 896) | 3072;
                    androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_avatar_icon, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh10, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, i16, 0);
                    jqavh4 = jqavh10;
                    sFMiYaMK94T.uYRSwDm();
                } else if (com.paytm.android.chat.utils.HicDZW.eszJ2B0a(str3)) {
                    androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                    sFMiYaMK94T.rJCQt16(-393435689);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh11, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                    jqavh4 = jqavh11;
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                    sFMiYaMK94T.rJCQt16(-393435689);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh12, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                    jqavh4 = jqavh12;
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-393801799);
                if (!AppUtilKt.oFBLnx7(str2)) {
                    sFMiYaMK94T.rJCQt16(-393792561);
                    int i17 = ((i12 << 6) & 896) | 3072;
                    androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_avatar_icon, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh13, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, i17, 0);
                    jqavh4 = jqavh13;
                    sFMiYaMK94T.uYRSwDm();
                } else if (com.paytm.android.chat.utils.HicDZW.eszJ2B0a(str3)) {
                    androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                    sFMiYaMK94T.rJCQt16(-393435689);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh14, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                    jqavh4 = jqavh14;
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                    sFMiYaMK94T.rJCQt16(-393435689);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh15, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                    jqavh4 = jqavh15;
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh5 = jqavh4;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-906265611, i12, -1, "com.paytm.android.chat.ui.screen.Avatar (ProfileScreen.kt:1803)");
            }
            lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_icon_default_avatar, sFMiYaMK94T, 0);
            if (str != null) {
                sFMiYaMK94T.rJCQt16(-393801799);
                if (!AppUtilKt.oFBLnx7(str2)) {
                    sFMiYaMK94T.rJCQt16(-393792561);
                    int i18 = ((i12 << 6) & 896) | 3072;
                    androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_avatar_icon, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh16, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, i18, 0);
                    jqavh4 = jqavh16;
                    sFMiYaMK94T.uYRSwDm();
                } else if (com.paytm.android.chat.utils.HicDZW.eszJ2B0a(str3)) {
                    androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                    sFMiYaMK94T.rJCQt16(-393435689);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh17, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                    jqavh4 = jqavh17;
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    androidx.compose.ui.JQAVH jqavh18 = jqavh3;
                    sFMiYaMK94T.rJCQt16(-393435689);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh18, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                    jqavh4 = jqavh18;
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-393801799);
                if (!AppUtilKt.oFBLnx7(str2)) {
                    sFMiYaMK94T.rJCQt16(-393792561);
                    int i19 = ((i12 << 6) & 896) | 3072;
                    androidx.compose.ui.JQAVH jqavh19 = jqavh3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_avatar_icon, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh19, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.osx7Pl0E(), sFMiYaMK94T, i19, 0);
                    jqavh4 = jqavh19;
                    sFMiYaMK94T.uYRSwDm();
                } else if (com.paytm.android.chat.utils.HicDZW.eszJ2B0a(str3)) {
                    androidx.compose.ui.JQAVH jqavh110 = jqavh3;
                    sFMiYaMK94T.rJCQt16(-393435689);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh110, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                    jqavh4 = jqavh110;
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    androidx.compose.ui.JQAVH jqavh111 = jqavh3;
                    sFMiYaMK94T.rJCQt16(-393435689);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_contact_avatar, sFMiYaMK94T, 0), jqavh111, null, null, 0.0f, null, sFMiYaMK94T, (i12 << 6) & 896, 120);
                    jqavh4 = jqavh111;
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh5 = jqavh4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.EKUrxa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.hOK23P5(jqavh5, str, str2, str3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rxiMtKDl(String str, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        elpzZmY(str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void sVizei(androidx.compose.ui.JQAVH jqavh, final Y2.N1vNRFSd n1vNRFSd, final Function0 function0, final Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1336677454);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(n1vNRFSd) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1336677454, i12, -1, "com.paytm.android.chat.ui.screen.AccountDetailsCard (ProfileScreen.kt:1213)");
            }
            androidx.compose.material.HicDZW.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "account_details_card"), hk3cm(sFMiYaMK94T, 0), AppUtilKt.rtsRj(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0L, vZ7b2(sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(0), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(226825009, true, new MY3jR(n1vNRFSd, function0, function2), sFMiYaMK94T, 54), sFMiYaMK94T, 1794096, 8);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.M5kWDf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.m7KrVcu(jqavh3, n1vNRFSd, function0, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit sgCXktTD(Y2.NUIvmoc nUIvmoc, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, String.valueOf(PhoneNumberUtils.createTtsSpannable(nUIvmoc.yxejkub())));
        return Unit.INSTANCE;
    }

    public static final Unit supclA(Y2.VVpVRy vVpVRy, androidx.compose.ui.JQAVH jqavh, Function0 function0, Function0 function1, Function0 function2, Function2 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        gbFHS2(vVpVRy, jqavh, function0, function1, function2, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit sxIF4R1(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.text.ZTkvew3 t6NhO2(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-785310989);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-785310989, i10, -1, "com.paytm.android.chat.ui.screen.<get-verifiedDetailsTitleTextStyle> (ProfileScreen.kt:1930)");
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralModerate, sFMiYa, 0), Ncz6mJ.m7KrVcu(14, sFMiYa, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.dUI84(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return zTkvew3;
    }

    public static final com.paytm.android.chat.ui.utils.JQAVH tV9jQB5(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (com.paytm.android.chat.ui.utils.JQAVH) fjjWA4N.getValue();
    }

    public static final Unit u4hrVG5i(Y2.NUIvmoc nUIvmoc, boolean z10, Function1 function1, Function1 function2, Function0 function0, Function1 function3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        k1RnCK1W(nUIvmoc, z10, function1, function2, function0, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH vY04b(androidx.compose.ui.JQAVH jqavh, boolean z10, Function1 modifier) {
        Intrinsics.checkNotNullParameter(jqavh, "<this>");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        return z10 ? jqavh.ivfTYNl((androidx.compose.ui.JQAVH) modifier.invoke(androidx.compose.ui.JQAVH.eszJ2B0a)) : jqavh;
    }

    public static final androidx.compose.foundation.JQAVH vZ7b2(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(254908859);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(254908859, i10, -1, "com.paytm.android.chat.ui.screen.<get-profileCardBorderStroke> (ProfileScreen.kt:1921)");
        }
        androidx.compose.foundation.JQAVH jqavhEszJ2B0a = androidx.compose.foundation.Lx1jI.eszJ2B0a(fxz8mb.GU39Hcg.qLLw0g((float) 0.5d), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYa, 0), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jqavhEszJ2B0a;
    }

    public static final Unit wZvYQ(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final boolean xAepMXB(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final Unit xtDvlagA(Y2.ZKBAd zKBAd, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        fJF5ikJ(zKBAd, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit yRhi0ouT(androidx.compose.ui.JQAVH jqavh, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ajI4U(jqavh, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final boolean yeAakhkZ(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return ((Boolean) qwG7ExJ.getValue()).booleanValue();
    }

    public static final void yiLiUsMh(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1625378669);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1625378669, i10, -1, "com.paytm.android.chat.ui.screen.ColoredLines (ProfileScreen.kt:746)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 4;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10)), AppUtilKt.rtsRj(Kc.AAnYcst.brandPrimary, sFMiYaMK94T, 0), null, 2, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10)), AppUtilKt.rtsRj(Kc.AAnYcst.brandSecondary, sFMiYaMK94T, 0), null, 2, null), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.OSWQdga
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NZ3tK.gOqrBax(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit zgyCN88q(Y2.O5Z56VT6 o5z56vt6, androidx.compose.foundation.CPitRVD cPitRVD, boolean z10, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function0 function6, Function0 function7, Function2 function8, Function0 function9, Function0 function10, Function0 function11, Function1 function12, Function0 function13, Function1 function14, Function2 function15, Function0 function16, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        pGHyP(o5z56vt6, cPitRVD, z10, function0, function1, function2, function3, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11));
        return Unit.INSTANCE;
    }

    public static final Unit zlPyDfl(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function2 {
        public final /* synthetic */ Function0 bBHqyf;
        public final /* synthetic */ Function0 cOkM2;
        public final /* synthetic */ Function2 ca3iT;
        public final /* synthetic */ Function0 dNE3s;
        public final /* synthetic */ Function0 fdmP9GD;
        public final /* synthetic */ Y2.O5Z56VT6 gmzPK;
        public final /* synthetic */ Function0 i2VlO;
        public final /* synthetic */ Function0 kEFka3;
        public final /* synthetic */ Function2 lw3QOa;
        public final /* synthetic */ androidx.compose.foundation.CPitRVD njNibPNp;
        public final /* synthetic */ Function0 pz7TsV;
        public final /* synthetic */ Function0 qLTwSRg;
        public final /* synthetic */ Function0 sRtu3PUY;
        public final /* synthetic */ boolean vo5p9AUA;
        public final /* synthetic */ Function1 vskcqLTQ;
        public final /* synthetic */ Function1 xINpNt2d;
        public final /* synthetic */ Function1 xnFvJEz;
        public final /* synthetic */ Function0 ytgMq;
        public final /* synthetic */ Function1 zYD7SXW6;
        public final /* synthetic */ Function0 zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function3 {
            public final /* synthetic */ Function0 bBHqyf;
            public final /* synthetic */ Function2 ca3iT;
            public final /* synthetic */ Function0 dNE3s;
            public final /* synthetic */ Function2 fdmP9GD;
            public final /* synthetic */ Function0 gmzPK;
            public final /* synthetic */ Function0 i2VlO;
            public final /* synthetic */ Y2.O5Z56VT6 njNibPNp;
            public final /* synthetic */ Function1 pz7TsV;
            public final /* synthetic */ Function0 vo5p9AUA;
            public final /* synthetic */ Function0 vskcqLTQ;
            public final /* synthetic */ Function0 xINpNt2d;
            public final /* synthetic */ Function0 xnFvJEz;
            public final /* synthetic */ Function0 zYD7SXW6;
            public final /* synthetic */ Function0 zigsCJW;

            public AAnYcst(Y2.O5Z56VT6 o5z56vt6, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function2 function4, Function0 function5, Function1 function6, Function0 function7, Function0 function8, Function0 function9, Function2 function10, Function0 function11, Function0 function12) {
                this.njNibPNp = o5z56vt6;
                this.vo5p9AUA = function0;
                this.gmzPK = function1;
                this.zYD7SXW6 = function2;
                this.xINpNt2d = function3;
                this.fdmP9GD = function4;
                this.vskcqLTQ = function5;
                this.pz7TsV = function6;
                this.dNE3s = function7;
                this.i2VlO = function8;
                this.zigsCJW = function9;
                this.ca3iT = function10;
                this.bBHqyf = function11;
                this.xnFvJEz = function12;
            }

            public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                int i11;
                int i12;
                Function0 function0;
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-154905329, i10, -1, "com.paytm.android.chat.ui.screen.ProfileContent.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:522)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                Y2.O5Z56VT6 o5z56vt6 = this.njNibPNp;
                Function0 function1 = this.vo5p9AUA;
                Function0 function2 = this.gmzPK;
                Function0 function3 = this.zYD7SXW6;
                Function0 function4 = this.xINpNt2d;
                Function2 function5 = this.fdmP9GD;
                Function0 function6 = this.vskcqLTQ;
                Function1 function7 = this.pz7TsV;
                Function0 function8 = this.dNE3s;
                Function0 function9 = this.i2VlO;
                Function0 function10 = this.zigsCJW;
                Function2 function11 = this.ca3iT;
                Function0 function12 = this.bBHqyf;
                Function0 function13 = this.xnFvJEz;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa2, 0);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                NZ3tK.iQPti(null, o5z56vt6.zPJpxWz(), o5z56vt6.yxejkub(), function1, sFMiYa2, 0, 1);
                float f10 = 16;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
                sFMiYa2.rJCQt16(-845915007);
                if (!o5z56vt6.q1ORKN().zDWsfFRp() || o5z56vt6.uYRSwDm()) {
                    i11 = 0;
                } else {
                    i11 = 0;
                    NZ3tK.fJF5ikJ(o5z56vt6.q1ORKN(), null, sFMiYa2, 0, 2);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-845906119);
                if (o5z56vt6.oZ7qYn()) {
                    NZ3tK.bzHsCEa(null, function2, function3, sFMiYa, 0, 1);
                    sFMiYa2 = sFMiYa;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-845893503);
                if (o5z56vt6.eLbhX59K() != null) {
                    i12 = 6;
                    NZ3tK.sVizei(null, o5z56vt6.eLbhX59K(), function4, function5, sFMiYa2, 0, 1);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, 6);
                } else {
                    i12 = 6;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-845879486);
                ComposeList composeListDUI84 = o5z56vt6.dUI84();
                if (composeListDUI84 == null || composeListDUI84.isEmpty()) {
                    function0 = function13;
                } else {
                    function0 = function13;
                    androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYa2;
                    NZ3tK.jQ1un5PA(null, o5z56vt6.mTWLV(), function6, o5z56vt6.dUI84(), function7, sFMiYa3, 0, 1);
                    sFMiYa2 = sFMiYa3;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, i12);
                }
                sFMiYa2.uYRSwDm();
                if (o5z56vt6.uYRSwDm()) {
                    sFMiYa2.rJCQt16(-451833065);
                    androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
                    NZ3tK.gbFHS2(o5z56vt6.zDWsfFRp(), null, function8, function9, function10, function11, sFMiYa4, 0, 2);
                    sFMiYa2 = sFMiYa4;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa2, i12);
                    NZ3tK.ajI4U(null, function12, sFMiYa2, i11, 1);
                    sFMiYa2.uYRSwDm();
                } else {
                    int i13 = i11;
                    sFMiYa2.rJCQt16(-451197441);
                    if (o5z56vt6.rjljd6i()) {
                        NZ3tK.oqgjooY(null, function0, sFMiYa2, i13, 1);
                    }
                    sFMiYa2.uYRSwDm();
                }
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function3 {
            public final /* synthetic */ Function1 gmzPK;
            public final /* synthetic */ Y2.O5Z56VT6 njNibPNp;
            public final /* synthetic */ Function1 vo5p9AUA;
            public final /* synthetic */ Function1 xINpNt2d;
            public final /* synthetic */ Function0 zYD7SXW6;

            public MY3jR(Y2.O5Z56VT6 o5z56vt6, Function1 function1, Function1 function2, Function0 function0, Function1 function3) {
                this.njNibPNp = o5z56vt6;
                this.vo5p9AUA = function1;
                this.gmzPK = function2;
                this.zYD7SXW6 = function0;
                this.xINpNt2d = function3;
            }

            public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1086371352, i10, -1, "com.paytm.android.chat.ui.screen.ProfileContent.<anonymous>.<anonymous>.<anonymous> (ProfileScreen.kt:500)");
                }
                NZ3tK.k1RnCK1W(this.njNibPNp.ivfTYNl(), this.njNibPNp.uYRSwDm(), this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public W7Cnq5(androidx.compose.foundation.CPitRVD cPitRVD, boolean z10, Y2.O5Z56VT6 o5z56vt6, Function1 function1, Function1 function2, Function0 function0, Function1 function3, Function0 function4, Function0 function5, Function0 function6, Function0 function7, Function2 function8, Function0 function9, Function1 function10, Function0 function11, Function0 function12, Function0 function13, Function2 function14, Function0 function15, Function0 function16) {
            this.njNibPNp = cPitRVD;
            this.vo5p9AUA = z10;
            this.gmzPK = o5z56vt6;
            this.zYD7SXW6 = function1;
            this.xINpNt2d = function2;
            this.fdmP9GD = function0;
            this.vskcqLTQ = function3;
            this.pz7TsV = function4;
            this.dNE3s = function5;
            this.i2VlO = function6;
            this.zigsCJW = function7;
            this.ca3iT = function8;
            this.bBHqyf = function9;
            this.xnFvJEz = function10;
            this.cOkM2 = function11;
            this.sRtu3PUY = function12;
            this.ytgMq = function13;
            this.lw3QOa = function14;
            this.qLTwSRg = function15;
            this.kEFka3 = function16;
        }

        public static final int zDWsfFRp(int i10) {
            return i10 / 2;
        }

        public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-281931702, i10, -1, "com.paytm.android.chat.ui.screen.ProfileContent.<anonymous> (ProfileScreen.kt:483)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.VaiTyLF.osx7Pl0E(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), 0.0f, 1, null), this.njNibPNp, false, null, false, 14, null);
            boolean z10 = this.vo5p9AUA;
            Y2.O5Z56VT6 o5z56vt6 = this.gmzPK;
            Function1 function1 = this.zYD7SXW6;
            Function1 function2 = this.xINpNt2d;
            Function0 function0 = this.fdmP9GD;
            Function1 function3 = this.vskcqLTQ;
            Function0 function4 = this.pz7TsV;
            Function0 function5 = this.dNE3s;
            Function0 function6 = this.i2VlO;
            Function0 function7 = this.zigsCJW;
            Function2 function8 = this.ca3iT;
            Function0 function9 = this.bBHqyf;
            Function1 function10 = this.xnFvJEz;
            Function0 function11 = this.cOkM2;
            Function0 function12 = this.sRtu3PUY;
            Function0 function13 = this.ytgMq;
            Function2 function14 = this.lw3QOa;
            Function0 function15 = this.qLTwSRg;
            Function0 function16 = this.kEFka3;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(400, 0, null, 6, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.Vaeqw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.W7Cnq5.zDWsfFRp(((Integer) obj).intValue()));
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, z10, null, androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm, (Function1) objSgXstV).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null), 0.0f, 2, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1086371352, true, new MY3jR(o5z56vt6, function1, function2, function0, function3), sFMiYa, 54), sFMiYa, 1575942, 26);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm2 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN, null, 4, null);
            sFMiYa.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.WywG0aI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(NZ3tK.W7Cnq5.ivfTYNl(((Integer) obj).intValue()));
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, z10, null, androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBkUYRSwDm2, (Function1) objSgXstV2).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, null, 6, null), 0.0f, 2, null)), null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-154905329, true, new AAnYcst(o5z56vt6, function4, function5, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16), sFMiYa, 54), sFMiYa, 1575942, 26);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public static final int ivfTYNl(int i10) {
            return i10;
        }
    }

    public static final int bJd1xA(int i10) {
        return i10;
    }

    public static final int cSo0B(int i10) {
        return i10;
    }

    public static final int nCkWf(int i10) {
        return i10;
    }

    public static final int wzitIAJ8(int i10) {
        return i10;
    }
}
