package net.one97.paytm.passbook.v2.home.ui.card;

import android.content.Context;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p537ri.Instrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class U080F {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Instrument $instrument;
        final /* synthetic */ boolean $isPulseSent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, Context context, Instrument instrument, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$isPulseSent = z10;
            this.$context = context;
            this.$instrument = instrument;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$isPulseSent, this.$context, this.$instrument, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$isPulseSent) {
                net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(this.$context, "passbook_viewed", CollectionsKt.arrayListOf(this.$instrument.getCardType(), null, null, null, "carousel view"));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84() {
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(androidx.compose.ui.JQAVH jqavh, Instrument instrument, boolean z10, boolean z11, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        osx7Pl0E(jqavh, instrument, z10, z11, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x016e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0177  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:109:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:123:0x0203  */
    /* JADX WARN: Code duplicated, block: B:126:0x021b  */
    /* JADX WARN: Code duplicated, block: B:127:0x021d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0224  */
    /* JADX WARN: Code duplicated, block: B:132:0x022a  */
    /* JADX WARN: Code duplicated, block: B:135:0x025b  */
    /* JADX WARN: Code duplicated, block: B:137:0x0261  */
    /* JADX WARN: Code duplicated, block: B:140:0x027d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0287  */
    /* JADX WARN: Code duplicated, block: B:145:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:157:0x0342  */
    /* JADX WARN: Code duplicated, block: B:159:0x0347  */
    /* JADX WARN: Code duplicated, block: B:163:0x0356  */
    /* JADX WARN: Code duplicated, block: B:166:0x0360  */
    /* JADX WARN: Code duplicated, block: B:168:0x0366  */
    /* JADX WARN: Code duplicated, block: B:171:0x037e  */
    /* JADX WARN: Code duplicated, block: B:175:0x038b  */
    /* JADX WARN: Code duplicated, block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00da  */
    /* JADX WARN: Code duplicated, block: B:76:0x0109  */
    /* JADX WARN: Code duplicated, block: B:78:0x010c  */
    /* JADX WARN: Code duplicated, block: B:80:0x010f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0112  */
    /* JADX WARN: Code duplicated, block: B:84:0x0115  */
    /* JADX WARN: Code duplicated, block: B:86:0x0127  */
    /* JADX WARN: Code duplicated, block: B:89:0x013c  */
    /* JADX WARN: Code duplicated, block: B:92:0x014b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0153  */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    /* JADX WARN: Code duplicated, block: B:99:0x0162  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [net.one97.paytm.passbook.v2.util.VVpVRy] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r13v0, types: [androidx.compose.runtime.SFMiYa] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void osx7Pl0E(androidx.compose.ui.JQAVH jqavh, Instrument instrument, boolean z10, boolean z11, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        final androidx.compose.ui.JQAVH jqavhOyaOvpOs;
        int i12;
        final Instrument instrument2;
        int i13;
        final boolean z12;
        int i14;
        int i15;
        boolean z13;
        int i16;
        int i17;
        final Function0 function1;
        int i18;
        int i19;
        int i20;
        Object objSgXstV;
        final boolean z14;
        String logoUrl;
        String strAXYSYCVY;
        Context context;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        boolean zDUI84;
        String strELbhX59K;
        String title;
        final String str;
        ?? r11;
        Object objSgXstV3;
        boolean zMTWLV;
        Object objSgXstV4;
        float f10;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        boolean z15;
        boolean zANB31q;
        Object objSgXstV5;
        final Function0 function2;
        final androidx.compose.ui.JQAVH jqavh2;
        OTtpwH oTtpwHNyeBEo;
        OTtpwH oTtpwHNyeBEo2;
        int i21;
        ?? r10 = 1;
        ?? MK94T = sFMiYa.mK94T(-44602301);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                jqavhOyaOvpOs = jqavh;
                if (MK94T.mTWLV(jqavhOyaOvpOs)) {
                    i21 = 4;
                }
                i12 = i21 | i10;
            } else {
                jqavhOyaOvpOs = jqavh;
            }
            i21 = 2;
            i12 = i21 | i10;
        } else {
            jqavhOyaOvpOs = jqavh;
            i12 = i10;
        }
        int i22 = i11 & 2;
        if (i22 == 0) {
            if ((i10 & 48) == 0) {
                instrument2 = instrument;
                i12 |= MK94T.mTWLV(instrument2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    z12 = z10;
                    if (MK94T.rtsRj(z12)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        z13 = z11;
                        if (MK94T.rtsRj(z13)) {
                            i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 16;
                    if (i17 != 0) {
                        if ((i10 & 24576) == 0) {
                            function1 = function0;
                            if (MK94T.aNB31q(function1)) {
                                i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            } else {
                                i18 = 8192;
                            }
                            i12 |= i18;
                        }
                        if ((i12 & 9363) == 9362 || !MK94T.aXYSYCVY()) {
                            MK94T.fIz14cTt();
                            i19 = i12;
                            if ((i10 & 1) != 0 || MK94T.q1ORKN()) {
                                if ((i11 & 1) != 0) {
                                    jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                    i19 &= -15;
                                } else {
                                    jqavhOyaOvpOs = jqavhOyaOvpOs;
                                }
                                if (i22 != 0) {
                                    instrument2 = null;
                                }
                                if (i13 != 0) {
                                    z12 = false;
                                }
                                if (i15 != 0) {
                                    z13 = false;
                                }
                                if (i17 != 0) {
                                    MK94T.rJCQt16(-164789725);
                                    objSgXstV = MK94T.sgXstV();
                                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return U080F.dUI84();
                                            }
                                        };
                                        MK94T.z3luKc(objSgXstV);
                                    }
                                    MK94T.uYRSwDm();
                                    function1 = (Function0) objSgXstV;
                                } else {
                                    function1 = function1;
                                }
                                i20 = i19;
                            } else {
                                MK94T.qLLw0g();
                                i20 = (i11 & 1) != 0 ? i19 & (-15) : i19;
                                r10 = 1;
                                z12 = z12;
                            }
                            MK94T.egsKh();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                            }
                            if (instrument2 == null) {
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                oTtpwHNyeBEo = MK94T.nyeBEo();
                                if (oTtpwHNyeBEo != null) {
                                    final boolean z16 = z13;
                                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z16, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            z14 = z13;
                            logoUrl = instrument2.getLogoUrl();
                            strAXYSYCVY = "";
                            if (logoUrl == null) {
                                logoUrl = "";
                            }
                            context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                            MK94T.rJCQt16(-164784536);
                            objSgXstV2 = MK94T.sgXstV();
                            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                                MK94T.z3luKc(objSgXstV2);
                            }
                            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                            MK94T.uYRSwDm();
                            ?? r12 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                            zDUI84 = r12.dUI84(instrument2.getCardType());
                            strELbhX59K = r12.eLbhX59K(context, instrument2.getCardType(), r10);
                            if (zDUI84) {
                                MK94T.rJCQt16(-812944771);
                                MK94T.uYRSwDm();
                            } else {
                                title = instrument2.getTitle();
                                if (title == null && ((StringsKt.isBlank(title) ? 1 : 0) ^ r10) == r10) {
                                    MK94T.rJCQt16(-812889186);
                                    int i23 = net.one97.paytm.passbook.Gyx10a.a11y_bank_logo;
                                    String title2 = instrument2.getTitle();
                                    strAXYSYCVY = yse280u.JQAVH.eLbhX59K(i23, new Object[]{title2 != null ? title2 : ""}, MK94T, 0);
                                    MK94T.uYRSwDm();
                                } else {
                                    MK94T.rJCQt16(-164765904);
                                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                    MK94T.uYRSwDm();
                                }
                            }
                            MK94T.rJCQt16(-164763364);
                            if (!zDUI84) {
                                strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                            }
                            str = strELbhX59K;
                            MK94T.uYRSwDm();
                            MK94T.rJCQt16(-164753586);
                            if ((57344 & i20) == 16384) {
                                r11 = r10;
                            } else {
                                r11 = 0;
                            }
                            objSgXstV3 = MK94T.sgXstV();
                            if (r11 == 0 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.zPJpxWz(function1);
                                    }
                                };
                                MK94T.z3luKc(objSgXstV3);
                            }
                            MK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavh3 = jqavhOyaOvpOs;
                            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh3, vVpVRy, null, false, str, null, (Function0) objSgXstV3, 20, null);
                            MK94T.rJCQt16(-164752455);
                            zMTWLV = MK94T.mTWLV(str);
                            objSgXstV4 = MK94T.sgXstV();
                            if (zMTWLV || objSgXstV4 == mY3jR.eszJ2B0a()) {
                                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                MK94T.z3luKc(objSgXstV4);
                            }
                            MK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            if (z14) {
                                f10 = 30;
                            } else {
                                f10 = 0;
                            }
                            androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                            UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = MK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a = mY3jR3.eszJ2B0a();
                            if (MK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            MK94T.rjljd6i();
                            if (MK94T.eImdmIyv()) {
                                MK94T.rrOpSI(function0EszJ2B0a);
                            } else {
                                MK94T.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                            function2AXYSYCVY = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            Function0 function3 = function1;
                            HicDZW.mTWLV(jqavhEszJ2B0a, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                            MK94T.dUI84();
                            Unit unit = Unit.INSTANCE;
                            MK94T.rJCQt16(-164732555);
                            if ((i20 & 896) == 256) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                            objSgXstV5 = MK94T.sgXstV();
                            if (zANB31q || objSgXstV5 == mY3jR.eszJ2B0a()) {
                                objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                                MK94T.z3luKc(objSgXstV5);
                            }
                            MK94T.uYRSwDm();
                            CWlPQz9u.dUI84(unit, (Function2) objSgXstV5, MK94T, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            function2 = function3;
                            jqavh2 = jqavh3;
                        } else {
                            MK94T.qLLw0g();
                            jqavh2 = jqavhOyaOvpOs;
                            function2 = function1;
                            instrument2 = instrument2;
                            z12 = z12;
                            z14 = z13;
                        }
                        oTtpwHNyeBEo2 = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo2 != null) {
                            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 24576;
                    function1 = function0;
                    if ((i12 & 9363) == 9362) {
                        MK94T.fIz14cTt();
                        i19 = i12;
                        if ((i10 & 1) != 0) {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        } else {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        }
                        MK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                        }
                        if (instrument2 == null) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = MK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final boolean z17 = z13;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z17, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z14 = z13;
                        logoUrl = instrument2.getLogoUrl();
                        strAXYSYCVY = "";
                        if (logoUrl == null) {
                            logoUrl = "";
                        }
                        context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        MK94T.rJCQt16(-164784536);
                        objSgXstV2 = MK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            MK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        MK94T.uYRSwDm();
                        ?? r13 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                        zDUI84 = r13.dUI84(instrument2.getCardType());
                        strELbhX59K = r13.eLbhX59K(context, instrument2.getCardType(), r10);
                        if (zDUI84) {
                            MK94T.rJCQt16(-812944771);
                            MK94T.uYRSwDm();
                        } else {
                            title = instrument2.getTitle();
                            if (title == null) {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            } else {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            }
                        }
                        MK94T.rJCQt16(-164763364);
                        if (!zDUI84) {
                            strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                        }
                        str = strELbhX59K;
                        MK94T.uYRSwDm();
                        MK94T.rJCQt16(-164753586);
                        if ((57344 & i20) == 16384) {
                            r11 = r10;
                        } else {
                            r11 = 0;
                        }
                        objSgXstV3 = MK94T.sgXstV();
                        if (r11 == 0) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh4 = jqavhOyaOvpOs;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh4, vVpVRy2, null, false, str, null, (Function0) objSgXstV3, 20, null);
                        MK94T.rJCQt16(-164752455);
                        zMTWLV = MK94T.mTWLV(str);
                        objSgXstV4 = MK94T.sgXstV();
                        if (zMTWLV) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY2, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                        androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z14) {
                            f10 = 30;
                        } else {
                            f10 = 0;
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                        UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = MK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm2);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR5.eszJ2B0a();
                        if (MK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        MK94T.rjljd6i();
                        if (MK94T.eImdmIyv()) {
                            MK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            MK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                        function2AXYSYCVY = mY3jR5.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        Function0 function4 = function1;
                        HicDZW.mTWLV(jqavhEszJ2B0a2, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                        MK94T.dUI84();
                        Unit unit2 = Unit.INSTANCE;
                        MK94T.rJCQt16(-164732555);
                        if ((i20 & 896) == 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                        objSgXstV5 = MK94T.sgXstV();
                        if (zANB31q) {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        } else {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        }
                        MK94T.uYRSwDm();
                        CWlPQz9u.dUI84(unit2, (Function2) objSgXstV5, MK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function2 = function4;
                        jqavh2 = jqavh4;
                    } else {
                        MK94T.fIz14cTt();
                        i19 = i12;
                        if ((i10 & 1) != 0) {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        } else {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        }
                        MK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                        }
                        if (instrument2 == null) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = MK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final boolean z18 = z13;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z18, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z14 = z13;
                        logoUrl = instrument2.getLogoUrl();
                        strAXYSYCVY = "";
                        if (logoUrl == null) {
                            logoUrl = "";
                        }
                        context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        MK94T.rJCQt16(-164784536);
                        objSgXstV2 = MK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            MK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        MK94T.uYRSwDm();
                        ?? r14 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                        zDUI84 = r14.dUI84(instrument2.getCardType());
                        strELbhX59K = r14.eLbhX59K(context, instrument2.getCardType(), r10);
                        if (zDUI84) {
                            MK94T.rJCQt16(-812944771);
                            MK94T.uYRSwDm();
                        } else {
                            title = instrument2.getTitle();
                            if (title == null) {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            } else {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            }
                        }
                        MK94T.rJCQt16(-164763364);
                        if (!zDUI84) {
                            strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                        }
                        str = strELbhX59K;
                        MK94T.uYRSwDm();
                        MK94T.rJCQt16(-164753586);
                        if ((57344 & i20) == 16384) {
                            r11 = r10;
                        } else {
                            r11 = 0;
                        }
                        objSgXstV3 = MK94T.sgXstV();
                        if (r11 == 0) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh5 = jqavhOyaOvpOs;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY3 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh5, vVpVRy3, null, false, str, null, (Function0) objSgXstV3, 20, null);
                        MK94T.rJCQt16(-164752455);
                        zMTWLV = MK94T.mTWLV(str);
                        objSgXstV4 = MK94T.sgXstV();
                        if (zMTWLV) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY3, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                        androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z14) {
                            f10 = 30;
                        } else {
                            f10 = 0;
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm3 = Db8eU7XV.uYRSwDm(mY3jR6, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                        UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = MK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm3);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR7.eszJ2B0a();
                        if (MK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        MK94T.rjljd6i();
                        if (MK94T.eImdmIyv()) {
                            MK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            MK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR7.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
                        function2AXYSYCVY = mY3jR7.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        Function0 function5 = function1;
                        HicDZW.mTWLV(jqavhEszJ2B0a3, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                        MK94T.dUI84();
                        Unit unit3 = Unit.INSTANCE;
                        MK94T.rJCQt16(-164732555);
                        if ((i20 & 896) == 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                        objSgXstV5 = MK94T.sgXstV();
                        if (zANB31q) {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        } else {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        }
                        MK94T.uYRSwDm();
                        CWlPQz9u.dUI84(unit3, (Function2) objSgXstV5, MK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function2 = function5;
                        jqavh2 = jqavh5;
                    }
                    oTtpwHNyeBEo2 = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 3072;
                z13 = z11;
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        function1 = function0;
                        if (MK94T.aNB31q(function1)) {
                            i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i18 = 8192;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 9363) == 9362) {
                        MK94T.fIz14cTt();
                        i19 = i12;
                        if ((i10 & 1) != 0) {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        } else {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        }
                        MK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                        }
                        if (instrument2 == null) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = MK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final boolean z19 = z13;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z19, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z14 = z13;
                        logoUrl = instrument2.getLogoUrl();
                        strAXYSYCVY = "";
                        if (logoUrl == null) {
                            logoUrl = "";
                        }
                        context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        MK94T.rJCQt16(-164784536);
                        objSgXstV2 = MK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            MK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy4 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        MK94T.uYRSwDm();
                        ?? r15 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                        zDUI84 = r15.dUI84(instrument2.getCardType());
                        strELbhX59K = r15.eLbhX59K(context, instrument2.getCardType(), r10);
                        if (zDUI84) {
                            MK94T.rJCQt16(-812944771);
                            MK94T.uYRSwDm();
                        } else {
                            title = instrument2.getTitle();
                            if (title == null) {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            } else {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            }
                        }
                        MK94T.rJCQt16(-164763364);
                        if (!zDUI84) {
                            strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                        }
                        str = strELbhX59K;
                        MK94T.uYRSwDm();
                        MK94T.rJCQt16(-164753586);
                        if ((57344 & i20) == 16384) {
                            r11 = r10;
                        } else {
                            r11 = 0;
                        }
                        objSgXstV3 = MK94T.sgXstV();
                        if (r11 == 0) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh6 = jqavhOyaOvpOs;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY4 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh6, vVpVRy4, null, false, str, null, (Function0) objSgXstV3, 20, null);
                        MK94T.rJCQt16(-164752455);
                        zMTWLV = MK94T.mTWLV(str);
                        objSgXstV4 = MK94T.sgXstV();
                        if (zMTWLV) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY4, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                        androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z14) {
                            f10 = 30;
                        } else {
                            f10 = 0;
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm4 = Db8eU7XV.uYRSwDm(mY3jR8, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                        UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = MK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm4);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR9.eszJ2B0a();
                        if (MK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        MK94T.rjljd6i();
                        if (MK94T.eImdmIyv()) {
                            MK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            MK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR9.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR9.dUI84());
                        function2AXYSYCVY = mY3jR9.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR9.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        Function0 function6 = function1;
                        HicDZW.mTWLV(jqavhEszJ2B0a4, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                        MK94T.dUI84();
                        Unit unit4 = Unit.INSTANCE;
                        MK94T.rJCQt16(-164732555);
                        if ((i20 & 896) == 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                        objSgXstV5 = MK94T.sgXstV();
                        if (zANB31q) {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        } else {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        }
                        MK94T.uYRSwDm();
                        CWlPQz9u.dUI84(unit4, (Function2) objSgXstV5, MK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function2 = function6;
                        jqavh2 = jqavh6;
                    } else {
                        MK94T.fIz14cTt();
                        i19 = i12;
                        if ((i10 & 1) != 0) {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        } else {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        }
                        MK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                        }
                        if (instrument2 == null) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = MK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final boolean z110 = z13;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z110, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z14 = z13;
                        logoUrl = instrument2.getLogoUrl();
                        strAXYSYCVY = "";
                        if (logoUrl == null) {
                            logoUrl = "";
                        }
                        context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        MK94T.rJCQt16(-164784536);
                        objSgXstV2 = MK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            MK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy5 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        MK94T.uYRSwDm();
                        ?? r16 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                        zDUI84 = r16.dUI84(instrument2.getCardType());
                        strELbhX59K = r16.eLbhX59K(context, instrument2.getCardType(), r10);
                        if (zDUI84) {
                            MK94T.rJCQt16(-812944771);
                            MK94T.uYRSwDm();
                        } else {
                            title = instrument2.getTitle();
                            if (title == null) {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            } else {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            }
                        }
                        MK94T.rJCQt16(-164763364);
                        if (!zDUI84) {
                            strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                        }
                        str = strELbhX59K;
                        MK94T.uYRSwDm();
                        MK94T.rJCQt16(-164753586);
                        if ((57344 & i20) == 16384) {
                            r11 = r10;
                        } else {
                            r11 = 0;
                        }
                        objSgXstV3 = MK94T.sgXstV();
                        if (r11 == 0) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh7 = jqavhOyaOvpOs;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY5 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh7, vVpVRy5, null, false, str, null, (Function0) objSgXstV3, 20, null);
                        MK94T.rJCQt16(-164752455);
                        zMTWLV = MK94T.mTWLV(str);
                        objSgXstV4 = MK94T.sgXstV();
                        if (zMTWLV) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY5, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                        androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z14) {
                            f10 = 30;
                        } else {
                            f10 = 0;
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm5 = Db8eU7XV.uYRSwDm(mY3jR10, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                        UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = MK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm5);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR11.eszJ2B0a();
                        if (MK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        MK94T.rjljd6i();
                        if (MK94T.eImdmIyv()) {
                            MK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            MK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR11.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR11.dUI84());
                        function2AXYSYCVY = mY3jR11.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR11.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        Function0 function7 = function1;
                        HicDZW.mTWLV(jqavhEszJ2B0a5, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                        MK94T.dUI84();
                        Unit unit5 = Unit.INSTANCE;
                        MK94T.rJCQt16(-164732555);
                        if ((i20 & 896) == 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                        objSgXstV5 = MK94T.sgXstV();
                        if (zANB31q) {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        } else {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        }
                        MK94T.uYRSwDm();
                        CWlPQz9u.dUI84(unit5, (Function2) objSgXstV5, MK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function2 = function7;
                        jqavh2 = jqavh7;
                    }
                    oTtpwHNyeBEo2 = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function1 = function0;
                if ((i12 & 9363) == 9362) {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z111 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z111, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy6 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r17 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r17.dUI84(instrument2.getCardType());
                    strELbhX59K = r17.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh8 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY6 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh8, vVpVRy6, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY6, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR12 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm6 = Db8eU7XV.uYRSwDm(mY3jR12, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm6);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR13.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR13.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR13.dUI84());
                    function2AXYSYCVY = mY3jR13.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR13.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function8 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a6, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit6 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit6, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function8;
                    jqavh2 = jqavh8;
                } else {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z112 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z112, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy7 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r18 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r18.dUI84(instrument2.getCardType());
                    strELbhX59K = r18.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh9 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY7 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh9, vVpVRy7, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY7, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR14 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm7 = Db8eU7XV.uYRSwDm(mY3jR14, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm7);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR15.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR15.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR15.dUI84());
                    function2AXYSYCVY = mY3jR15.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR15.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function9 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a7, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit7 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit7, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function9;
                    jqavh2 = jqavh9;
                }
                oTtpwHNyeBEo2 = MK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            z12 = z10;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    if (MK94T.rtsRj(z13)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        function1 = function0;
                        if (MK94T.aNB31q(function1)) {
                            i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i18 = 8192;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 9363) == 9362) {
                        MK94T.fIz14cTt();
                        i19 = i12;
                        if ((i10 & 1) != 0) {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        } else {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        }
                        MK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                        }
                        if (instrument2 == null) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = MK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final boolean z113 = z13;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z113, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z14 = z13;
                        logoUrl = instrument2.getLogoUrl();
                        strAXYSYCVY = "";
                        if (logoUrl == null) {
                            logoUrl = "";
                        }
                        context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        MK94T.rJCQt16(-164784536);
                        objSgXstV2 = MK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            MK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy8 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        MK94T.uYRSwDm();
                        ?? r19 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                        zDUI84 = r19.dUI84(instrument2.getCardType());
                        strELbhX59K = r19.eLbhX59K(context, instrument2.getCardType(), r10);
                        if (zDUI84) {
                            MK94T.rJCQt16(-812944771);
                            MK94T.uYRSwDm();
                        } else {
                            title = instrument2.getTitle();
                            if (title == null) {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            } else {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            }
                        }
                        MK94T.rJCQt16(-164763364);
                        if (!zDUI84) {
                            strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                        }
                        str = strELbhX59K;
                        MK94T.uYRSwDm();
                        MK94T.rJCQt16(-164753586);
                        if ((57344 & i20) == 16384) {
                            r11 = r10;
                        } else {
                            r11 = 0;
                        }
                        objSgXstV3 = MK94T.sgXstV();
                        if (r11 == 0) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh10 = jqavhOyaOvpOs;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY8 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh10, vVpVRy8, null, false, str, null, (Function0) objSgXstV3, 20, null);
                        MK94T.rJCQt16(-164752455);
                        zMTWLV = MK94T.mTWLV(str);
                        objSgXstV4 = MK94T.sgXstV();
                        if (zMTWLV) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY8, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                        androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z14) {
                            f10 = 30;
                        } else {
                            f10 = 0;
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm8 = Db8eU7XV.uYRSwDm(mY3jR16, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                        UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = MK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm8);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR17.eszJ2B0a();
                        if (MK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        MK94T.rjljd6i();
                        if (MK94T.eImdmIyv()) {
                            MK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            MK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn8, mY3jR17.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR17.dUI84());
                        function2AXYSYCVY = mY3jR17.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR17.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        Function0 function10 = function1;
                        HicDZW.mTWLV(jqavhEszJ2B0a8, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                        MK94T.dUI84();
                        Unit unit8 = Unit.INSTANCE;
                        MK94T.rJCQt16(-164732555);
                        if ((i20 & 896) == 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                        objSgXstV5 = MK94T.sgXstV();
                        if (zANB31q) {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        } else {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        }
                        MK94T.uYRSwDm();
                        CWlPQz9u.dUI84(unit8, (Function2) objSgXstV5, MK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function2 = function10;
                        jqavh2 = jqavh10;
                    } else {
                        MK94T.fIz14cTt();
                        i19 = i12;
                        if ((i10 & 1) != 0) {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        } else {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        }
                        MK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                        }
                        if (instrument2 == null) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = MK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final boolean z114 = z13;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z114, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z14 = z13;
                        logoUrl = instrument2.getLogoUrl();
                        strAXYSYCVY = "";
                        if (logoUrl == null) {
                            logoUrl = "";
                        }
                        context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        MK94T.rJCQt16(-164784536);
                        objSgXstV2 = MK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            MK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy9 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        MK94T.uYRSwDm();
                        ?? r110 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                        zDUI84 = r110.dUI84(instrument2.getCardType());
                        strELbhX59K = r110.eLbhX59K(context, instrument2.getCardType(), r10);
                        if (zDUI84) {
                            MK94T.rJCQt16(-812944771);
                            MK94T.uYRSwDm();
                        } else {
                            title = instrument2.getTitle();
                            if (title == null) {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            } else {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            }
                        }
                        MK94T.rJCQt16(-164763364);
                        if (!zDUI84) {
                            strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                        }
                        str = strELbhX59K;
                        MK94T.uYRSwDm();
                        MK94T.rJCQt16(-164753586);
                        if ((57344 & i20) == 16384) {
                            r11 = r10;
                        } else {
                            r11 = 0;
                        }
                        objSgXstV3 = MK94T.sgXstV();
                        if (r11 == 0) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh11 = jqavhOyaOvpOs;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY9 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh11, vVpVRy9, null, false, str, null, (Function0) objSgXstV3, 20, null);
                        MK94T.rJCQt16(-164752455);
                        zMTWLV = MK94T.mTWLV(str);
                        objSgXstV4 = MK94T.sgXstV();
                        if (zMTWLV) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY9, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                        androidx.compose.ui.JQAVH.MY3jR mY3jR18 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z14) {
                            f10 = 30;
                        } else {
                            f10 = 0;
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm9 = Db8eU7XV.uYRSwDm(mY3jR18, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                        UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = MK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm9);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR19 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR19.eszJ2B0a();
                        if (MK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        MK94T.rjljd6i();
                        if (MK94T.eImdmIyv()) {
                            MK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            MK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn9, mY3jR19.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR19.dUI84());
                        function2AXYSYCVY = mY3jR19.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR19.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        Function0 function11 = function1;
                        HicDZW.mTWLV(jqavhEszJ2B0a9, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                        MK94T.dUI84();
                        Unit unit9 = Unit.INSTANCE;
                        MK94T.rJCQt16(-164732555);
                        if ((i20 & 896) == 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                        objSgXstV5 = MK94T.sgXstV();
                        if (zANB31q) {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        } else {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        }
                        MK94T.uYRSwDm();
                        CWlPQz9u.dUI84(unit9, (Function2) objSgXstV5, MK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function2 = function11;
                        jqavh2 = jqavh11;
                    }
                    oTtpwHNyeBEo2 = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function1 = function0;
                if ((i12 & 9363) == 9362) {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z115 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z115, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy10 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r111 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r111.dUI84(instrument2.getCardType());
                    strELbhX59K = r111.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh12 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY10 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh12, vVpVRy10, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a10 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY10, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm10 = Db8eU7XV.uYRSwDm(mY3jR110, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm10);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn10, mY3jR111.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR111.dUI84());
                    function2AXYSYCVY = mY3jR111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR111.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function12 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a10, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit10 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit10, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function12;
                    jqavh2 = jqavh12;
                } else {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z116 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z116, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy11 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r112 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r112.dUI84(instrument2.getCardType());
                    strELbhX59K = r112.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh13 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY11 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh13, vVpVRy11, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a11 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY11, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm11 = Db8eU7XV.uYRSwDm(mY3jR112, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm11);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR113.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11, mY3jR113.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR113.dUI84());
                    function2AXYSYCVY = mY3jR113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR113.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS11 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function13 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a11, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit11 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit11, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function13;
                    jqavh2 = jqavh13;
                }
                oTtpwHNyeBEo2 = MK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            z13 = z11;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    function1 = function0;
                    if (MK94T.aNB31q(function1)) {
                        i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i18 = 8192;
                    }
                    i12 |= i18;
                }
                if ((i12 & 9363) == 9362) {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z117 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z117, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy12 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r113 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r113.dUI84(instrument2.getCardType());
                    strELbhX59K = r113.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh14 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY12 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh14, vVpVRy12, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a12 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY12, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm12 = Db8eU7XV.uYRSwDm(mY3jR114, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm12);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR115.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn12, mY3jR115.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR115.dUI84());
                    function2AXYSYCVY = mY3jR115.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR115.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS12 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function14 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a12, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit12 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit12, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function14;
                    jqavh2 = jqavh14;
                } else {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z118 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z118, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy13 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r114 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r114.dUI84(instrument2.getCardType());
                    strELbhX59K = r114.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh15 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY13 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh15, vVpVRy13, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a13 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY13, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm13 = Db8eU7XV.uYRSwDm(mY3jR116, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm13);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR117.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn13, mY3jR117.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR117.dUI84());
                    function2AXYSYCVY = mY3jR117.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR117.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS13 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function15 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a13, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit13 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit13, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function15;
                    jqavh2 = jqavh15;
                }
                oTtpwHNyeBEo2 = MK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function1 = function0;
            if ((i12 & 9363) == 9362) {
                MK94T.fIz14cTt();
                i19 = i12;
                if ((i10 & 1) != 0) {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                } else {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                }
                MK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                }
                if (instrument2 == null) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z119 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z119, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z14 = z13;
                logoUrl = instrument2.getLogoUrl();
                strAXYSYCVY = "";
                if (logoUrl == null) {
                    logoUrl = "";
                }
                context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                MK94T.rJCQt16(-164784536);
                objSgXstV2 = MK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    MK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy14 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                MK94T.uYRSwDm();
                ?? r115 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                zDUI84 = r115.dUI84(instrument2.getCardType());
                strELbhX59K = r115.eLbhX59K(context, instrument2.getCardType(), r10);
                if (zDUI84) {
                    MK94T.rJCQt16(-812944771);
                    MK94T.uYRSwDm();
                } else {
                    title = instrument2.getTitle();
                    if (title == null) {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    } else {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    }
                }
                MK94T.rJCQt16(-164763364);
                if (!zDUI84) {
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                }
                str = strELbhX59K;
                MK94T.uYRSwDm();
                MK94T.rJCQt16(-164753586);
                if ((57344 & i20) == 16384) {
                    r11 = r10;
                } else {
                    r11 = 0;
                }
                objSgXstV3 = MK94T.sgXstV();
                if (r11 == 0) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh16 = jqavhOyaOvpOs;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY14 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh16, vVpVRy14, null, false, str, null, (Function0) objSgXstV3, 20, null);
                MK94T.rJCQt16(-164752455);
                zMTWLV = MK94T.mTWLV(str);
                objSgXstV4 = MK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a14 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY14, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                androidx.compose.ui.JQAVH.MY3jR mY3jR118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z14) {
                    f10 = 30;
                } else {
                    f10 = 0;
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm14 = Db8eU7XV.uYRSwDm(mY3jR118, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = MK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm14);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR119.eszJ2B0a();
                if (MK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                MK94T.rjljd6i();
                if (MK94T.eImdmIyv()) {
                    MK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    MK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn14, mY3jR119.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp14, mY3jR119.dUI84());
                function2AXYSYCVY = mY3jR119.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E14, mY3jR119.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS14 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Function0 function16 = function1;
                HicDZW.mTWLV(jqavhEszJ2B0a14, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                MK94T.dUI84();
                Unit unit14 = Unit.INSTANCE;
                MK94T.rJCQt16(-164732555);
                if ((i20 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                objSgXstV5 = MK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                }
                MK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit14, (Function2) objSgXstV5, MK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function2 = function16;
                jqavh2 = jqavh16;
            } else {
                MK94T.fIz14cTt();
                i19 = i12;
                if ((i10 & 1) != 0) {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                } else {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                }
                MK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                }
                if (instrument2 == null) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z1110 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1110, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z14 = z13;
                logoUrl = instrument2.getLogoUrl();
                strAXYSYCVY = "";
                if (logoUrl == null) {
                    logoUrl = "";
                }
                context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                MK94T.rJCQt16(-164784536);
                objSgXstV2 = MK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    MK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy15 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                MK94T.uYRSwDm();
                ?? r116 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                zDUI84 = r116.dUI84(instrument2.getCardType());
                strELbhX59K = r116.eLbhX59K(context, instrument2.getCardType(), r10);
                if (zDUI84) {
                    MK94T.rJCQt16(-812944771);
                    MK94T.uYRSwDm();
                } else {
                    title = instrument2.getTitle();
                    if (title == null) {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    } else {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    }
                }
                MK94T.rJCQt16(-164763364);
                if (!zDUI84) {
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                }
                str = strELbhX59K;
                MK94T.uYRSwDm();
                MK94T.rJCQt16(-164753586);
                if ((57344 & i20) == 16384) {
                    r11 = r10;
                } else {
                    r11 = 0;
                }
                objSgXstV3 = MK94T.sgXstV();
                if (r11 == 0) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh17 = jqavhOyaOvpOs;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY15 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh17, vVpVRy15, null, false, str, null, (Function0) objSgXstV3, 20, null);
                MK94T.rJCQt16(-164752455);
                zMTWLV = MK94T.mTWLV(str);
                objSgXstV4 = MK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a15 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY15, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                androidx.compose.ui.JQAVH.MY3jR mY3jR1110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z14) {
                    f10 = 30;
                } else {
                    f10 = 0;
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm15 = Db8eU7XV.uYRSwDm(mY3jR1110, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = MK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm15);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1111.eszJ2B0a();
                if (MK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                MK94T.rjljd6i();
                if (MK94T.eImdmIyv()) {
                    MK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    MK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn15, mY3jR1111.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR1111.dUI84());
                function2AXYSYCVY = mY3jR1111.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR1111.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS15 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Function0 function17 = function1;
                HicDZW.mTWLV(jqavhEszJ2B0a15, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                MK94T.dUI84();
                Unit unit15 = Unit.INSTANCE;
                MK94T.rJCQt16(-164732555);
                if ((i20 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                objSgXstV5 = MK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                }
                MK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit15, (Function2) objSgXstV5, MK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function2 = function17;
                jqavh2 = jqavh17;
            }
            oTtpwHNyeBEo2 = MK94T.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        instrument2 = instrument;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                z12 = z10;
                if (MK94T.rtsRj(z12)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    if (MK94T.rtsRj(z13)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        function1 = function0;
                        if (MK94T.aNB31q(function1)) {
                            i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i18 = 8192;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 9363) == 9362) {
                        MK94T.fIz14cTt();
                        i19 = i12;
                        if ((i10 & 1) != 0) {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        } else {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        }
                        MK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                        }
                        if (instrument2 == null) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = MK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final boolean z1111 = z13;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1111, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z14 = z13;
                        logoUrl = instrument2.getLogoUrl();
                        strAXYSYCVY = "";
                        if (logoUrl == null) {
                            logoUrl = "";
                        }
                        context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        MK94T.rJCQt16(-164784536);
                        objSgXstV2 = MK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            MK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy16 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        MK94T.uYRSwDm();
                        ?? r117 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                        zDUI84 = r117.dUI84(instrument2.getCardType());
                        strELbhX59K = r117.eLbhX59K(context, instrument2.getCardType(), r10);
                        if (zDUI84) {
                            MK94T.rJCQt16(-812944771);
                            MK94T.uYRSwDm();
                        } else {
                            title = instrument2.getTitle();
                            if (title == null) {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            } else {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            }
                        }
                        MK94T.rJCQt16(-164763364);
                        if (!zDUI84) {
                            strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                        }
                        str = strELbhX59K;
                        MK94T.uYRSwDm();
                        MK94T.rJCQt16(-164753586);
                        if ((57344 & i20) == 16384) {
                            r11 = r10;
                        } else {
                            r11 = 0;
                        }
                        objSgXstV3 = MK94T.sgXstV();
                        if (r11 == 0) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh18 = jqavhOyaOvpOs;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY16 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh18, vVpVRy16, null, false, str, null, (Function0) objSgXstV3, 20, null);
                        MK94T.rJCQt16(-164752455);
                        zMTWLV = MK94T.mTWLV(str);
                        objSgXstV4 = MK94T.sgXstV();
                        if (zMTWLV) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a16 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY16, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                        androidx.compose.ui.JQAVH.MY3jR mY3jR1112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z14) {
                            f10 = 30;
                        } else {
                            f10 = 0;
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm16 = Db8eU7XV.uYRSwDm(mY3jR1112, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                        UvR31Td uvR31TdOZ7qYn16 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp16 = MK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm16);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR1113.eszJ2B0a();
                        if (MK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        MK94T.rjljd6i();
                        if (MK94T.eImdmIyv()) {
                            MK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            MK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn16, mY3jR1113.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp16, mY3jR1113.dUI84());
                        function2AXYSYCVY = mY3jR1113.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E16, mY3jR1113.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS16 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        Function0 function18 = function1;
                        HicDZW.mTWLV(jqavhEszJ2B0a16, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                        MK94T.dUI84();
                        Unit unit16 = Unit.INSTANCE;
                        MK94T.rJCQt16(-164732555);
                        if ((i20 & 896) == 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                        objSgXstV5 = MK94T.sgXstV();
                        if (zANB31q) {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        } else {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        }
                        MK94T.uYRSwDm();
                        CWlPQz9u.dUI84(unit16, (Function2) objSgXstV5, MK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function2 = function18;
                        jqavh2 = jqavh18;
                    } else {
                        MK94T.fIz14cTt();
                        i19 = i12;
                        if ((i10 & 1) != 0) {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        } else {
                            if ((i11 & 1) != 0) {
                                jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                                i19 &= -15;
                            } else {
                                jqavhOyaOvpOs = jqavhOyaOvpOs;
                            }
                            if (i22 != 0) {
                                instrument2 = null;
                            }
                            if (i13 != 0) {
                                z12 = false;
                            }
                            if (i15 != 0) {
                                z13 = false;
                            }
                            if (i17 != 0) {
                                MK94T.rJCQt16(-164789725);
                                objSgXstV = MK94T.sgXstV();
                                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return U080F.dUI84();
                                        }
                                    };
                                    MK94T.z3luKc(objSgXstV);
                                }
                                MK94T.uYRSwDm();
                                function1 = (Function0) objSgXstV;
                            } else {
                                function1 = function1;
                            }
                            i20 = i19;
                        }
                        MK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                        }
                        if (instrument2 == null) {
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            oTtpwHNyeBEo = MK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                final boolean z1112 = z13;
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1112, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        z14 = z13;
                        logoUrl = instrument2.getLogoUrl();
                        strAXYSYCVY = "";
                        if (logoUrl == null) {
                            logoUrl = "";
                        }
                        context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        MK94T.rJCQt16(-164784536);
                        objSgXstV2 = MK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            MK94T.z3luKc(objSgXstV2);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy17 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                        MK94T.uYRSwDm();
                        ?? r118 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                        zDUI84 = r118.dUI84(instrument2.getCardType());
                        strELbhX59K = r118.eLbhX59K(context, instrument2.getCardType(), r10);
                        if (zDUI84) {
                            MK94T.rJCQt16(-812944771);
                            MK94T.uYRSwDm();
                        } else {
                            title = instrument2.getTitle();
                            if (title == null) {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            } else {
                                MK94T.rJCQt16(-164765904);
                                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                                MK94T.uYRSwDm();
                            }
                        }
                        MK94T.rJCQt16(-164763364);
                        if (!zDUI84) {
                            strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                        }
                        str = strELbhX59K;
                        MK94T.uYRSwDm();
                        MK94T.rJCQt16(-164753586);
                        if ((57344 & i20) == 16384) {
                            r11 = r10;
                        } else {
                            r11 = 0;
                        }
                        objSgXstV3 = MK94T.sgXstV();
                        if (r11 == 0) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        } else {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.zPJpxWz(function1);
                                }
                            };
                            MK94T.z3luKc(objSgXstV3);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavh19 = jqavhOyaOvpOs;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY17 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh19, vVpVRy17, null, false, str, null, (Function0) objSgXstV3, 20, null);
                        MK94T.rJCQt16(-164752455);
                        zMTWLV = MK94T.mTWLV(str);
                        objSgXstV4 = MK94T.sgXstV();
                        if (zMTWLV) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        } else {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            MK94T.z3luKc(objSgXstV4);
                        }
                        MK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a17 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY17, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                        androidx.compose.ui.JQAVH.MY3jR mY3jR1114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        if (z14) {
                            f10 = 30;
                        } else {
                            f10 = 0;
                        }
                        androidx.compose.ui.JQAVH jqavhUYRSwDm17 = Db8eU7XV.uYRSwDm(mY3jR1114, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                        UvR31Td uvR31TdOZ7qYn17 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp17 = MK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm17);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR1115.eszJ2B0a();
                        if (MK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        MK94T.rjljd6i();
                        if (MK94T.eImdmIyv()) {
                            MK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            MK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn17, mY3jR1115.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR1115.dUI84());
                        function2AXYSYCVY = mY3jR1115.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv()) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        } else {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR1115.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS17 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        Function0 function19 = function1;
                        HicDZW.mTWLV(jqavhEszJ2B0a17, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                        MK94T.dUI84();
                        Unit unit17 = Unit.INSTANCE;
                        MK94T.rJCQt16(-164732555);
                        if ((i20 & 896) == 256) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                        objSgXstV5 = MK94T.sgXstV();
                        if (zANB31q) {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        } else {
                            objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                            MK94T.z3luKc(objSgXstV5);
                        }
                        MK94T.uYRSwDm();
                        CWlPQz9u.dUI84(unit17, (Function2) objSgXstV5, MK94T, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        function2 = function19;
                        jqavh2 = jqavh19;
                    }
                    oTtpwHNyeBEo2 = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo2 != null) {
                        oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function1 = function0;
                if ((i12 & 9363) == 9362) {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z1113 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1113, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy18 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r119 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r119.dUI84(instrument2.getCardType());
                    strELbhX59K = r119.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh110 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY18 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh110, vVpVRy18, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a18 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY18, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm18 = Db8eU7XV.uYRSwDm(mY3jR1116, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn18 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp18 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm18);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1117.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn18, mY3jR1117.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp18, mY3jR1117.dUI84());
                    function2AXYSYCVY = mY3jR1117.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E18, mY3jR1117.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS18 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function110 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a18, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit18 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit18, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function110;
                    jqavh2 = jqavh110;
                } else {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z1114 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1114, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy19 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r1110 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r1110.dUI84(instrument2.getCardType());
                    strELbhX59K = r1110.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh111 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY19 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh111, vVpVRy19, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a19 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY19, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR1118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm19 = Db8eU7XV.uYRSwDm(mY3jR1118, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn19 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp19 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm19);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR1119.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn19, mY3jR1119.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR1119.dUI84());
                    function2AXYSYCVY = mY3jR1119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR1119.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS19 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function111 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a19, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit19 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit19, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function111;
                    jqavh2 = jqavh111;
                }
                oTtpwHNyeBEo2 = MK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            z13 = z11;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    function1 = function0;
                    if (MK94T.aNB31q(function1)) {
                        i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i18 = 8192;
                    }
                    i12 |= i18;
                }
                if ((i12 & 9363) == 9362) {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z1115 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1115, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy110 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r1111 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r1111.dUI84(instrument2.getCardType());
                    strELbhX59K = r1111.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh112 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY110 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh112, vVpVRy110, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a110 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY110, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm110 = Db8eU7XV.uYRSwDm(mY3jR11110, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp110 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm110);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11111.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn110, mY3jR11111.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp110, mY3jR11111.dUI84());
                    function2AXYSYCVY = mY3jR11111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E110, mY3jR11111.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS110 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function112 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a110, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit110 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit110, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function112;
                    jqavh2 = jqavh112;
                } else {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z1116 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1116, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy111 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r1112 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r1112.dUI84(instrument2.getCardType());
                    strELbhX59K = r1112.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh113 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY111 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh113, vVpVRy111, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a111 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY111, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm111 = Db8eU7XV.uYRSwDm(mY3jR11112, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp111 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm111);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11113.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn111, mY3jR11113.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR11113.dUI84());
                    function2AXYSYCVY = mY3jR11113.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR11113.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS111 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function113 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a111, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit111 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit111, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function113;
                    jqavh2 = jqavh113;
                }
                oTtpwHNyeBEo2 = MK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function1 = function0;
            if ((i12 & 9363) == 9362) {
                MK94T.fIz14cTt();
                i19 = i12;
                if ((i10 & 1) != 0) {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                } else {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                }
                MK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                }
                if (instrument2 == null) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z1117 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1117, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z14 = z13;
                logoUrl = instrument2.getLogoUrl();
                strAXYSYCVY = "";
                if (logoUrl == null) {
                    logoUrl = "";
                }
                context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                MK94T.rJCQt16(-164784536);
                objSgXstV2 = MK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    MK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy112 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                MK94T.uYRSwDm();
                ?? r1113 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                zDUI84 = r1113.dUI84(instrument2.getCardType());
                strELbhX59K = r1113.eLbhX59K(context, instrument2.getCardType(), r10);
                if (zDUI84) {
                    MK94T.rJCQt16(-812944771);
                    MK94T.uYRSwDm();
                } else {
                    title = instrument2.getTitle();
                    if (title == null) {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    } else {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    }
                }
                MK94T.rJCQt16(-164763364);
                if (!zDUI84) {
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                }
                str = strELbhX59K;
                MK94T.uYRSwDm();
                MK94T.rJCQt16(-164753586);
                if ((57344 & i20) == 16384) {
                    r11 = r10;
                } else {
                    r11 = 0;
                }
                objSgXstV3 = MK94T.sgXstV();
                if (r11 == 0) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh114 = jqavhOyaOvpOs;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY112 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh114, vVpVRy112, null, false, str, null, (Function0) objSgXstV3, 20, null);
                MK94T.rJCQt16(-164752455);
                zMTWLV = MK94T.mTWLV(str);
                objSgXstV4 = MK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a112 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY112, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                androidx.compose.ui.JQAVH.MY3jR mY3jR11114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z14) {
                    f10 = 30;
                } else {
                    f10 = 0;
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm112 = Db8eU7XV.uYRSwDm(mY3jR11114, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                UvR31Td uvR31TdOZ7qYn112 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp112 = MK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm112);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11115.eszJ2B0a();
                if (MK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                MK94T.rjljd6i();
                if (MK94T.eImdmIyv()) {
                    MK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    MK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn112, mY3jR11115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp112, mY3jR11115.dUI84());
                function2AXYSYCVY = mY3jR11115.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E112, mY3jR11115.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS112 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Function0 function114 = function1;
                HicDZW.mTWLV(jqavhEszJ2B0a112, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                MK94T.dUI84();
                Unit unit112 = Unit.INSTANCE;
                MK94T.rJCQt16(-164732555);
                if ((i20 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                objSgXstV5 = MK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                }
                MK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit112, (Function2) objSgXstV5, MK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function2 = function114;
                jqavh2 = jqavh114;
            } else {
                MK94T.fIz14cTt();
                i19 = i12;
                if ((i10 & 1) != 0) {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                } else {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                }
                MK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                }
                if (instrument2 == null) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z1118 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1118, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z14 = z13;
                logoUrl = instrument2.getLogoUrl();
                strAXYSYCVY = "";
                if (logoUrl == null) {
                    logoUrl = "";
                }
                context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                MK94T.rJCQt16(-164784536);
                objSgXstV2 = MK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    MK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy113 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                MK94T.uYRSwDm();
                ?? r1114 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                zDUI84 = r1114.dUI84(instrument2.getCardType());
                strELbhX59K = r1114.eLbhX59K(context, instrument2.getCardType(), r10);
                if (zDUI84) {
                    MK94T.rJCQt16(-812944771);
                    MK94T.uYRSwDm();
                } else {
                    title = instrument2.getTitle();
                    if (title == null) {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    } else {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    }
                }
                MK94T.rJCQt16(-164763364);
                if (!zDUI84) {
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                }
                str = strELbhX59K;
                MK94T.uYRSwDm();
                MK94T.rJCQt16(-164753586);
                if ((57344 & i20) == 16384) {
                    r11 = r10;
                } else {
                    r11 = 0;
                }
                objSgXstV3 = MK94T.sgXstV();
                if (r11 == 0) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh115 = jqavhOyaOvpOs;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY113 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh115, vVpVRy113, null, false, str, null, (Function0) objSgXstV3, 20, null);
                MK94T.rJCQt16(-164752455);
                zMTWLV = MK94T.mTWLV(str);
                objSgXstV4 = MK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a113 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY113, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                androidx.compose.ui.JQAVH.MY3jR mY3jR11116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z14) {
                    f10 = 30;
                } else {
                    f10 = 0;
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm113 = Db8eU7XV.uYRSwDm(mY3jR11116, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                UvR31Td uvR31TdOZ7qYn113 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp113 = MK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm113);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11117.eszJ2B0a();
                if (MK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                MK94T.rjljd6i();
                if (MK94T.eImdmIyv()) {
                    MK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    MK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn113, mY3jR11117.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp113, mY3jR11117.dUI84());
                function2AXYSYCVY = mY3jR11117.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E113, mY3jR11117.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS113 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Function0 function115 = function1;
                HicDZW.mTWLV(jqavhEszJ2B0a113, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                MK94T.dUI84();
                Unit unit113 = Unit.INSTANCE;
                MK94T.rJCQt16(-164732555);
                if ((i20 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                objSgXstV5 = MK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                }
                MK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit113, (Function2) objSgXstV5, MK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function2 = function115;
                jqavh2 = jqavh115;
            }
            oTtpwHNyeBEo2 = MK94T.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z12 = z10;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                z13 = z11;
                if (MK94T.rtsRj(z13)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i16;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    function1 = function0;
                    if (MK94T.aNB31q(function1)) {
                        i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i18 = 8192;
                    }
                    i12 |= i18;
                }
                if ((i12 & 9363) == 9362) {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z1119 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z1119, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy114 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r1115 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r1115.dUI84(instrument2.getCardType());
                    strELbhX59K = r1115.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh116 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY114 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh116, vVpVRy114, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a114 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY114, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR11118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm114 = Db8eU7XV.uYRSwDm(mY3jR11118, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn114 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp114 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm114);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11119.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn114, mY3jR11119.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp114, mY3jR11119.dUI84());
                    function2AXYSYCVY = mY3jR11119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E114, mY3jR11119.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS114 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function116 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a114, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit114 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit114, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function116;
                    jqavh2 = jqavh116;
                } else {
                    MK94T.fIz14cTt();
                    i19 = i12;
                    if ((i10 & 1) != 0) {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    } else {
                        if ((i11 & 1) != 0) {
                            jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                            i19 &= -15;
                        } else {
                            jqavhOyaOvpOs = jqavhOyaOvpOs;
                        }
                        if (i22 != 0) {
                            instrument2 = null;
                        }
                        if (i13 != 0) {
                            z12 = false;
                        }
                        if (i15 != 0) {
                            z13 = false;
                        }
                        if (i17 != 0) {
                            MK94T.rJCQt16(-164789725);
                            objSgXstV = MK94T.sgXstV();
                            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return U080F.dUI84();
                                    }
                                };
                                MK94T.z3luKc(objSgXstV);
                            }
                            MK94T.uYRSwDm();
                            function1 = (Function0) objSgXstV;
                        } else {
                            function1 = function1;
                        }
                        i20 = i19;
                    }
                    MK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                    }
                    if (instrument2 == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        oTtpwHNyeBEo = MK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            final boolean z11110 = z13;
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z11110, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    z14 = z13;
                    logoUrl = instrument2.getLogoUrl();
                    strAXYSYCVY = "";
                    if (logoUrl == null) {
                        logoUrl = "";
                    }
                    context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    MK94T.rJCQt16(-164784536);
                    objSgXstV2 = MK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        MK94T.z3luKc(objSgXstV2);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy115 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                    MK94T.uYRSwDm();
                    ?? r1116 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                    zDUI84 = r1116.dUI84(instrument2.getCardType());
                    strELbhX59K = r1116.eLbhX59K(context, instrument2.getCardType(), r10);
                    if (zDUI84) {
                        MK94T.rJCQt16(-812944771);
                        MK94T.uYRSwDm();
                    } else {
                        title = instrument2.getTitle();
                        if (title == null) {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        } else {
                            MK94T.rJCQt16(-164765904);
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                            MK94T.uYRSwDm();
                        }
                    }
                    MK94T.rJCQt16(-164763364);
                    if (!zDUI84) {
                        strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                    }
                    str = strELbhX59K;
                    MK94T.uYRSwDm();
                    MK94T.rJCQt16(-164753586);
                    if ((57344 & i20) == 16384) {
                        r11 = r10;
                    } else {
                        r11 = 0;
                    }
                    objSgXstV3 = MK94T.sgXstV();
                    if (r11 == 0) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.zPJpxWz(function1);
                            }
                        };
                        MK94T.z3luKc(objSgXstV3);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavh117 = jqavhOyaOvpOs;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY115 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh117, vVpVRy115, null, false, str, null, (Function0) objSgXstV3, 20, null);
                    MK94T.rJCQt16(-164752455);
                    zMTWLV = MK94T.mTWLV(str);
                    objSgXstV4 = MK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        MK94T.z3luKc(objSgXstV4);
                    }
                    MK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a115 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY115, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                    androidx.compose.ui.JQAVH.MY3jR mY3jR111110 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    if (z14) {
                        f10 = 30;
                    } else {
                        f10 = 0;
                    }
                    androidx.compose.ui.JQAVH jqavhUYRSwDm115 = Db8eU7XV.uYRSwDm(mY3jR111110, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                    UvR31Td uvR31TdOZ7qYn115 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp115 = MK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm115);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR111111.eszJ2B0a();
                    if (MK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    MK94T.rjljd6i();
                    if (MK94T.eImdmIyv()) {
                        MK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        MK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn115, mY3jR111111.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR111111.dUI84());
                    function2AXYSYCVY = mY3jR111111.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E115, mY3jR111111.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS115 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    Function0 function117 = function1;
                    HicDZW.mTWLV(jqavhEszJ2B0a115, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                    MK94T.dUI84();
                    Unit unit115 = Unit.INSTANCE;
                    MK94T.rJCQt16(-164732555);
                    if ((i20 & 896) == 256) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                    objSgXstV5 = MK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                        MK94T.z3luKc(objSgXstV5);
                    }
                    MK94T.uYRSwDm();
                    CWlPQz9u.dUI84(unit115, (Function2) objSgXstV5, MK94T, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function2 = function117;
                    jqavh2 = jqavh117;
                }
                oTtpwHNyeBEo2 = MK94T.nyeBEo();
                if (oTtpwHNyeBEo2 != null) {
                    oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function1 = function0;
            if ((i12 & 9363) == 9362) {
                MK94T.fIz14cTt();
                i19 = i12;
                if ((i10 & 1) != 0) {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                } else {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                }
                MK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                }
                if (instrument2 == null) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z11111 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z11111, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z14 = z13;
                logoUrl = instrument2.getLogoUrl();
                strAXYSYCVY = "";
                if (logoUrl == null) {
                    logoUrl = "";
                }
                context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                MK94T.rJCQt16(-164784536);
                objSgXstV2 = MK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    MK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy116 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                MK94T.uYRSwDm();
                ?? r1117 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                zDUI84 = r1117.dUI84(instrument2.getCardType());
                strELbhX59K = r1117.eLbhX59K(context, instrument2.getCardType(), r10);
                if (zDUI84) {
                    MK94T.rJCQt16(-812944771);
                    MK94T.uYRSwDm();
                } else {
                    title = instrument2.getTitle();
                    if (title == null) {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    } else {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    }
                }
                MK94T.rJCQt16(-164763364);
                if (!zDUI84) {
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                }
                str = strELbhX59K;
                MK94T.uYRSwDm();
                MK94T.rJCQt16(-164753586);
                if ((57344 & i20) == 16384) {
                    r11 = r10;
                } else {
                    r11 = 0;
                }
                objSgXstV3 = MK94T.sgXstV();
                if (r11 == 0) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh118 = jqavhOyaOvpOs;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY116 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh118, vVpVRy116, null, false, str, null, (Function0) objSgXstV3, 20, null);
                MK94T.rJCQt16(-164752455);
                zMTWLV = MK94T.mTWLV(str);
                objSgXstV4 = MK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a116 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY116, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                androidx.compose.ui.JQAVH.MY3jR mY3jR111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z14) {
                    f10 = 30;
                } else {
                    f10 = 0;
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm116 = Db8eU7XV.uYRSwDm(mY3jR111112, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                UvR31Td uvR31TdOZ7qYn116 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp116 = MK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm116);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111113.eszJ2B0a();
                if (MK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                MK94T.rjljd6i();
                if (MK94T.eImdmIyv()) {
                    MK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    MK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn116, mY3jR111113.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp116, mY3jR111113.dUI84());
                function2AXYSYCVY = mY3jR111113.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E116, mY3jR111113.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS116 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Function0 function118 = function1;
                HicDZW.mTWLV(jqavhEszJ2B0a116, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                MK94T.dUI84();
                Unit unit116 = Unit.INSTANCE;
                MK94T.rJCQt16(-164732555);
                if ((i20 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                objSgXstV5 = MK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                }
                MK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit116, (Function2) objSgXstV5, MK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function2 = function118;
                jqavh2 = jqavh118;
            } else {
                MK94T.fIz14cTt();
                i19 = i12;
                if ((i10 & 1) != 0) {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                } else {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                }
                MK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                }
                if (instrument2 == null) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z11112 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z11112, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z14 = z13;
                logoUrl = instrument2.getLogoUrl();
                strAXYSYCVY = "";
                if (logoUrl == null) {
                    logoUrl = "";
                }
                context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                MK94T.rJCQt16(-164784536);
                objSgXstV2 = MK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    MK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy117 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                MK94T.uYRSwDm();
                ?? r1118 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                zDUI84 = r1118.dUI84(instrument2.getCardType());
                strELbhX59K = r1118.eLbhX59K(context, instrument2.getCardType(), r10);
                if (zDUI84) {
                    MK94T.rJCQt16(-812944771);
                    MK94T.uYRSwDm();
                } else {
                    title = instrument2.getTitle();
                    if (title == null) {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    } else {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    }
                }
                MK94T.rJCQt16(-164763364);
                if (!zDUI84) {
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                }
                str = strELbhX59K;
                MK94T.uYRSwDm();
                MK94T.rJCQt16(-164753586);
                if ((57344 & i20) == 16384) {
                    r11 = r10;
                } else {
                    r11 = 0;
                }
                objSgXstV3 = MK94T.sgXstV();
                if (r11 == 0) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh119 = jqavhOyaOvpOs;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY117 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh119, vVpVRy117, null, false, str, null, (Function0) objSgXstV3, 20, null);
                MK94T.rJCQt16(-164752455);
                zMTWLV = MK94T.mTWLV(str);
                objSgXstV4 = MK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a117 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY117, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                androidx.compose.ui.JQAVH.MY3jR mY3jR111114 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z14) {
                    f10 = 30;
                } else {
                    f10 = 0;
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm117 = Db8eU7XV.uYRSwDm(mY3jR111114, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                UvR31Td uvR31TdOZ7qYn117 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp117 = MK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm117);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111115.eszJ2B0a();
                if (MK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                MK94T.rjljd6i();
                if (MK94T.eImdmIyv()) {
                    MK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    MK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn117, mY3jR111115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp117, mY3jR111115.dUI84());
                function2AXYSYCVY = mY3jR111115.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E117, mY3jR111115.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS117 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Function0 function119 = function1;
                HicDZW.mTWLV(jqavhEszJ2B0a117, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                MK94T.dUI84();
                Unit unit117 = Unit.INSTANCE;
                MK94T.rJCQt16(-164732555);
                if ((i20 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                objSgXstV5 = MK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                }
                MK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit117, (Function2) objSgXstV5, MK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function2 = function119;
                jqavh2 = jqavh119;
            }
            oTtpwHNyeBEo2 = MK94T.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        z13 = z11;
        i17 = i11 & 16;
        if (i17 != 0) {
            if ((i10 & 24576) == 0) {
                function1 = function0;
                if (MK94T.aNB31q(function1)) {
                    i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i18 = 8192;
                }
                i12 |= i18;
            }
            if ((i12 & 9363) == 9362) {
                MK94T.fIz14cTt();
                i19 = i12;
                if ((i10 & 1) != 0) {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                } else {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                }
                MK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                }
                if (instrument2 == null) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z11113 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z11113, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z14 = z13;
                logoUrl = instrument2.getLogoUrl();
                strAXYSYCVY = "";
                if (logoUrl == null) {
                    logoUrl = "";
                }
                context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                MK94T.rJCQt16(-164784536);
                objSgXstV2 = MK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    MK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy118 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                MK94T.uYRSwDm();
                ?? r1119 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                zDUI84 = r1119.dUI84(instrument2.getCardType());
                strELbhX59K = r1119.eLbhX59K(context, instrument2.getCardType(), r10);
                if (zDUI84) {
                    MK94T.rJCQt16(-812944771);
                    MK94T.uYRSwDm();
                } else {
                    title = instrument2.getTitle();
                    if (title == null) {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    } else {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    }
                }
                MK94T.rJCQt16(-164763364);
                if (!zDUI84) {
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                }
                str = strELbhX59K;
                MK94T.uYRSwDm();
                MK94T.rJCQt16(-164753586);
                if ((57344 & i20) == 16384) {
                    r11 = r10;
                } else {
                    r11 = 0;
                }
                objSgXstV3 = MK94T.sgXstV();
                if (r11 == 0) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh1110 = jqavhOyaOvpOs;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY118 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh1110, vVpVRy118, null, false, str, null, (Function0) objSgXstV3, 20, null);
                MK94T.rJCQt16(-164752455);
                zMTWLV = MK94T.mTWLV(str);
                objSgXstV4 = MK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a118 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY118, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                androidx.compose.ui.JQAVH.MY3jR mY3jR111116 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z14) {
                    f10 = 30;
                } else {
                    f10 = 0;
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm118 = Db8eU7XV.uYRSwDm(mY3jR111116, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                UvR31Td uvR31TdOZ7qYn118 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp118 = MK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm118);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111117.eszJ2B0a();
                if (MK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                MK94T.rjljd6i();
                if (MK94T.eImdmIyv()) {
                    MK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    MK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn118, mY3jR111117.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp118, mY3jR111117.dUI84());
                function2AXYSYCVY = mY3jR111117.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E118, mY3jR111117.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS118 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Function0 function1110 = function1;
                HicDZW.mTWLV(jqavhEszJ2B0a118, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                MK94T.dUI84();
                Unit unit118 = Unit.INSTANCE;
                MK94T.rJCQt16(-164732555);
                if ((i20 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                objSgXstV5 = MK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                }
                MK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit118, (Function2) objSgXstV5, MK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function2 = function1110;
                jqavh2 = jqavh1110;
            } else {
                MK94T.fIz14cTt();
                i19 = i12;
                if ((i10 & 1) != 0) {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                } else {
                    if ((i11 & 1) != 0) {
                        jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                        i19 &= -15;
                    } else {
                        jqavhOyaOvpOs = jqavhOyaOvpOs;
                    }
                    if (i22 != 0) {
                        instrument2 = null;
                    }
                    if (i13 != 0) {
                        z12 = false;
                    }
                    if (i15 != 0) {
                        z13 = false;
                    }
                    if (i17 != 0) {
                        MK94T.rJCQt16(-164789725);
                        objSgXstV = MK94T.sgXstV();
                        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return U080F.dUI84();
                                }
                            };
                            MK94T.z3luKc(objSgXstV);
                        }
                        MK94T.uYRSwDm();
                        function1 = (Function0) objSgXstV;
                    } else {
                        function1 = function1;
                    }
                    i20 = i19;
                }
                MK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
                }
                if (instrument2 == null) {
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    oTtpwHNyeBEo = MK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final boolean z11114 = z13;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z11114, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                z14 = z13;
                logoUrl = instrument2.getLogoUrl();
                strAXYSYCVY = "";
                if (logoUrl == null) {
                    logoUrl = "";
                }
                context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                MK94T.rJCQt16(-164784536);
                objSgXstV2 = MK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    MK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy119 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
                MK94T.uYRSwDm();
                ?? r11110 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
                zDUI84 = r11110.dUI84(instrument2.getCardType());
                strELbhX59K = r11110.eLbhX59K(context, instrument2.getCardType(), r10);
                if (zDUI84) {
                    MK94T.rJCQt16(-812944771);
                    MK94T.uYRSwDm();
                } else {
                    title = instrument2.getTitle();
                    if (title == null) {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    } else {
                        MK94T.rJCQt16(-164765904);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                        MK94T.uYRSwDm();
                    }
                }
                MK94T.rJCQt16(-164763364);
                if (!zDUI84) {
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
                }
                str = strELbhX59K;
                MK94T.uYRSwDm();
                MK94T.rJCQt16(-164753586);
                if ((57344 & i20) == 16384) {
                    r11 = r10;
                } else {
                    r11 = 0;
                }
                objSgXstV3 = MK94T.sgXstV();
                if (r11 == 0) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return U080F.zPJpxWz(function1);
                        }
                    };
                    MK94T.z3luKc(objSgXstV3);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavh1111 = jqavhOyaOvpOs;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY119 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh1111, vVpVRy119, null, false, str, null, (Function0) objSgXstV3, 20, null);
                MK94T.rJCQt16(-164752455);
                zMTWLV = MK94T.mTWLV(str);
                objSgXstV4 = MK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    MK94T.z3luKc(objSgXstV4);
                }
                MK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a119 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY119, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
                androidx.compose.ui.JQAVH.MY3jR mY3jR111118 = androidx.compose.ui.JQAVH.eszJ2B0a;
                if (z14) {
                    f10 = 30;
                } else {
                    f10 = 0;
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm119 = Db8eU7XV.uYRSwDm(mY3jR111118, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                UvR31Td uvR31TdOZ7qYn119 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp119 = MK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm119);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111119.eszJ2B0a();
                if (MK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                MK94T.rjljd6i();
                if (MK94T.eImdmIyv()) {
                    MK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    MK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn119, mY3jR111119.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR111119.dUI84());
                function2AXYSYCVY = mY3jR111119.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E119, mY3jR111119.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS119 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                Function0 function1111 = function1;
                HicDZW.mTWLV(jqavhEszJ2B0a119, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
                MK94T.dUI84();
                Unit unit119 = Unit.INSTANCE;
                MK94T.rJCQt16(-164732555);
                if ((i20 & 896) == 256) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
                objSgXstV5 = MK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                    MK94T.z3luKc(objSgXstV5);
                }
                MK94T.uYRSwDm();
                CWlPQz9u.dUI84(unit119, (Function2) objSgXstV5, MK94T, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function2 = function1111;
                jqavh2 = jqavh1111;
            }
            oTtpwHNyeBEo2 = MK94T.nyeBEo();
            if (oTtpwHNyeBEo2 != null) {
                oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        function1 = function0;
        if ((i12 & 9363) == 9362) {
            MK94T.fIz14cTt();
            i19 = i12;
            if ((i10 & 1) != 0) {
                if ((i11 & 1) != 0) {
                    jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                    i19 &= -15;
                } else {
                    jqavhOyaOvpOs = jqavhOyaOvpOs;
                }
                if (i22 != 0) {
                    instrument2 = null;
                }
                if (i13 != 0) {
                    z12 = false;
                }
                if (i15 != 0) {
                    z13 = false;
                }
                if (i17 != 0) {
                    MK94T.rJCQt16(-164789725);
                    objSgXstV = MK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.dUI84();
                            }
                        };
                        MK94T.z3luKc(objSgXstV);
                    }
                    MK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV;
                } else {
                    function1 = function1;
                }
                i20 = i19;
            } else {
                if ((i11 & 1) != 0) {
                    jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                    i19 &= -15;
                } else {
                    jqavhOyaOvpOs = jqavhOyaOvpOs;
                }
                if (i22 != 0) {
                    instrument2 = null;
                }
                if (i13 != 0) {
                    z12 = false;
                }
                if (i15 != 0) {
                    z13 = false;
                }
                if (i17 != 0) {
                    MK94T.rJCQt16(-164789725);
                    objSgXstV = MK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.dUI84();
                            }
                        };
                        MK94T.z3luKc(objSgXstV);
                    }
                    MK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV;
                } else {
                    function1 = function1;
                }
                i20 = i19;
            }
            MK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
            }
            if (instrument2 == null) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = MK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final boolean z11115 = z13;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z11115, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            z14 = z13;
            logoUrl = instrument2.getLogoUrl();
            strAXYSYCVY = "";
            if (logoUrl == null) {
                logoUrl = "";
            }
            context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            MK94T.rJCQt16(-164784536);
            objSgXstV2 = MK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                MK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy1110 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
            MK94T.uYRSwDm();
            ?? r11111 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
            zDUI84 = r11111.dUI84(instrument2.getCardType());
            strELbhX59K = r11111.eLbhX59K(context, instrument2.getCardType(), r10);
            if (zDUI84) {
                MK94T.rJCQt16(-812944771);
                MK94T.uYRSwDm();
            } else {
                title = instrument2.getTitle();
                if (title == null) {
                    MK94T.rJCQt16(-164765904);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                    MK94T.uYRSwDm();
                } else {
                    MK94T.rJCQt16(-164765904);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                    MK94T.uYRSwDm();
                }
            }
            MK94T.rJCQt16(-164763364);
            if (!zDUI84) {
                strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
            }
            str = strELbhX59K;
            MK94T.uYRSwDm();
            MK94T.rJCQt16(-164753586);
            if ((57344 & i20) == 16384) {
                r11 = r10;
            } else {
                r11 = 0;
            }
            objSgXstV3 = MK94T.sgXstV();
            if (r11 == 0) {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return U080F.zPJpxWz(function1);
                    }
                };
                MK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return U080F.zPJpxWz(function1);
                    }
                };
                MK94T.z3luKc(objSgXstV3);
            }
            MK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh1112 = jqavhOyaOvpOs;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY1110 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh1112, vVpVRy1110, null, false, str, null, (Function0) objSgXstV3, 20, null);
            MK94T.rJCQt16(-164752455);
            zMTWLV = MK94T.mTWLV(str);
            objSgXstV4 = MK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                MK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                MK94T.z3luKc(objSgXstV4);
            }
            MK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a1110 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY1110, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
            androidx.compose.ui.JQAVH.MY3jR mY3jR1111110 = androidx.compose.ui.JQAVH.eszJ2B0a;
            if (z14) {
                f10 = 30;
            } else {
                f10 = 0;
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm1110 = Db8eU7XV.uYRSwDm(mY3jR1111110, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
            UvR31Td uvR31TdOZ7qYn1110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1110 = MK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm1110);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111111 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111111.eszJ2B0a();
            if (MK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            MK94T.rjljd6i();
            if (MK94T.eImdmIyv()) {
                MK94T.rrOpSI(function0EszJ2B0a);
            } else {
                MK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1110, mY3jR1111111.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1110, mY3jR1111111.dUI84());
            function2AXYSYCVY = mY3jR1111111.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1110, mY3jR1111111.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS1110 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            Function0 function1112 = function1;
            HicDZW.mTWLV(jqavhEszJ2B0a1110, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
            MK94T.dUI84();
            Unit unit1110 = Unit.INSTANCE;
            MK94T.rJCQt16(-164732555);
            if ((i20 & 896) == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
            objSgXstV5 = MK94T.sgXstV();
            if (zANB31q) {
                objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                MK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                MK94T.z3luKc(objSgXstV5);
            }
            MK94T.uYRSwDm();
            CWlPQz9u.dUI84(unit1110, (Function2) objSgXstV5, MK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function2 = function1112;
            jqavh2 = jqavh1112;
        } else {
            MK94T.fIz14cTt();
            i19 = i12;
            if ((i10 & 1) != 0) {
                if ((i11 & 1) != 0) {
                    jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                    i19 &= -15;
                } else {
                    jqavhOyaOvpOs = jqavhOyaOvpOs;
                }
                if (i22 != 0) {
                    instrument2 = null;
                }
                if (i13 != 0) {
                    z12 = false;
                }
                if (i15 != 0) {
                    z13 = false;
                }
                if (i17 != 0) {
                    MK94T.rJCQt16(-164789725);
                    objSgXstV = MK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.dUI84();
                            }
                        };
                        MK94T.z3luKc(objSgXstV);
                    }
                    MK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV;
                } else {
                    function1 = function1;
                }
                i20 = i19;
            } else {
                if ((i11 & 1) != 0) {
                    jqavhOyaOvpOs = Wg91SLQ.oyaOvpOs(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_12, MK94T, 0), yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_3dp, MK94T, 0), 0.0f, 0.0f, 12, null), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_138dp, MK94T, 0), yse280u.XbU7b.eszJ2B0a(net.one97.paytm.passbook.VVpVRy.dimen_108dp, MK94T, 0));
                    i19 &= -15;
                } else {
                    jqavhOyaOvpOs = jqavhOyaOvpOs;
                }
                if (i22 != 0) {
                    instrument2 = null;
                }
                if (i13 != 0) {
                    z12 = false;
                }
                if (i15 != 0) {
                    z13 = false;
                }
                if (i17 != 0) {
                    MK94T.rJCQt16(-164789725);
                    objSgXstV = MK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.JQAVH
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return U080F.dUI84();
                            }
                        };
                        MK94T.z3luKc(objSgXstV);
                    }
                    MK94T.uYRSwDm();
                    function1 = (Function0) objSgXstV;
                } else {
                    function1 = function1;
                }
                i20 = i19;
            }
            MK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-44602301, i20, -1, "net.one97.paytm.passbook.v2.home.ui.card.PBAccountAddCardV4 (PBAccountAddCardV4.kt:52)");
            }
            if (instrument2 == null) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                oTtpwHNyeBEo = MK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final boolean z11116 = z13;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Lx1jI
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return U080F.rjljd6i(jqavhOyaOvpOs, instrument2, z12, z11116, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            z14 = z13;
            logoUrl = instrument2.getLogoUrl();
            strAXYSYCVY = "";
            if (logoUrl == null) {
                logoUrl = "";
            }
            context = (Context) MK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            MK94T.rJCQt16(-164784536);
            objSgXstV2 = MK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                MK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy1111 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
            MK94T.uYRSwDm();
            ?? r11112 = net.one97.paytm.passbook.v2.util.VVpVRy.eszJ2B0a;
            zDUI84 = r11112.dUI84(instrument2.getCardType());
            strELbhX59K = r11112.eLbhX59K(context, instrument2.getCardType(), r10);
            if (zDUI84) {
                MK94T.rJCQt16(-812944771);
                MK94T.uYRSwDm();
            } else {
                title = instrument2.getTitle();
                if (title == null) {
                    MK94T.rJCQt16(-164765904);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                    MK94T.uYRSwDm();
                } else {
                    MK94T.rJCQt16(-164765904);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_bank_icon, MK94T, 0);
                    MK94T.uYRSwDm();
                }
            }
            MK94T.rJCQt16(-164763364);
            if (!zDUI84) {
                strELbhX59K = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_add_account, MK94T, 0);
            }
            str = strELbhX59K;
            MK94T.uYRSwDm();
            MK94T.rJCQt16(-164753586);
            if ((57344 & i20) == 16384) {
                r11 = r10;
            } else {
                r11 = 0;
            }
            objSgXstV3 = MK94T.sgXstV();
            if (r11 == 0) {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return U080F.zPJpxWz(function1);
                    }
                };
                MK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.card.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return U080F.zPJpxWz(function1);
                    }
                };
                MK94T.z3luKc(objSgXstV3);
            }
            MK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh1113 = jqavhOyaOvpOs;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY1111 = androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavh1113, vVpVRy1111, null, false, str, null, (Function0) objSgXstV3, 20, null);
            MK94T.rJCQt16(-164752455);
            zMTWLV = MK94T.mTWLV(str);
            objSgXstV4 = MK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                MK94T.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.card.VVpVRy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return U080F.qLLw0g(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                MK94T.z3luKc(objSgXstV4);
            }
            MK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a1111 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY1111, false, (Function1) objSgXstV4, r10, null), "net.one97.paytm:id/account-section-add-account-item");
            androidx.compose.ui.JQAVH.MY3jR mY3jR1111112 = androidx.compose.ui.JQAVH.eszJ2B0a;
            if (z14) {
                f10 = 30;
            } else {
                f10 = 0;
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm1111 = Db8eU7XV.uYRSwDm(mY3jR1111112, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
            UvR31Td uvR31TdOZ7qYn1111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(MK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp1111 = MK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(MK94T, jqavhUYRSwDm1111);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111113 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111113.eszJ2B0a();
            if (MK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            MK94T.rjljd6i();
            if (MK94T.eImdmIyv()) {
                MK94T.rrOpSI(function0EszJ2B0a);
            } else {
                MK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(MK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1111, mY3jR1111113.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1111, mY3jR1111113.dUI84());
            function2AXYSYCVY = mY3jR1111113.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111, mY3jR1111113.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS1111 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            Function0 function1113 = function1;
            HicDZW.mTWLV(jqavhEszJ2B0a1111, logoUrl, instrument2.getCardType(), true, true, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.aXYSYCVY(), strAXYSYCVY, null, MK94T, 224256, 128);
            MK94T.dUI84();
            Unit unit1111 = Unit.INSTANCE;
            MK94T.rJCQt16(-164732555);
            if ((i20 & 896) == 256) {
                z15 = true;
            } else {
                z15 = false;
            }
            zANB31q = MK94T.aNB31q(context) | z15 | ((i20 & 112) == 32);
            objSgXstV5 = MK94T.sgXstV();
            if (zANB31q) {
                objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                MK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new MY3jR(z12, context, instrument2, null);
                MK94T.z3luKc(objSgXstV5);
            }
            MK94T.uYRSwDm();
            CWlPQz9u.dUI84(unit1111, (Function2) objSgXstV5, MK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function2 = function1113;
            jqavh2 = jqavh1113;
        }
        oTtpwHNyeBEo2 = MK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.card.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return U080F.oZ7qYn(jqavh2, instrument2, z12, z14, function2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit qLLw0g(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(androidx.compose.ui.JQAVH jqavh, Instrument instrument, boolean z10, boolean z11, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        osx7Pl0E(jqavh, instrument, z10, z11, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
