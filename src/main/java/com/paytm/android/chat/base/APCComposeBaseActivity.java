package com.paytm.android.chat.base;

import androidx.compose.material.IDClkQ0;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.ANa7XE;
import com.paytm.android.chat.activity.APCShareSplit;
import com.paytm.android.chat.base.JQAVH;
import com.paytm.android.chat.base.VPCBaseViewModelV2;
import com.paytm.android.chat.utils.AppUtilKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.XaeRKn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH%¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH$¢\u0006\u0004\b\u000b\u0010\u0007J\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0007J\u000f\u0010\u0014\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\u0007J\u000f\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/paytm/android/chat/base/APCComposeBaseActivity;", "Lcom/paytm/android/chat/base/VPCBaseViewModelV2;", "ViewModel", "Lcom/paytm/android/chat/base/JQAVH;", "State", "Lcom/paytm/android/chat/base/ChatBaseActivity;", "<init>", "()V", "", "tEbMphw", "(Landroidx/compose/runtime/SFMiYa;I)V", "init", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "", "jjhZYMmG", "()Z", "rNBr2J6", "c7YX1WU9", "z4RQA", "Landroidx/compose/ui/graphics/ANa7XE;", "tsE7SX", "(Landroidx/compose/runtime/SFMiYa;I)J", "gWHlGdCk", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class APCComposeBaseActivity<ViewModel extends VPCBaseViewModelV2<State>, State extends JQAVH> extends ChatBaseActivity<ViewModel> {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function2 {
            public final /* synthetic */ APCComposeBaseActivity njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.base.APCComposeBaseActivity$MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0916MY3jR implements Function2 {
                public final /* synthetic */ APCComposeBaseActivity njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.chat.base.APCComposeBaseActivity$MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0917MY3jR implements Function2 {
                    public final /* synthetic */ APCComposeBaseActivity njNibPNp;

                    public C0917MY3jR(APCComposeBaseActivity aPCComposeBaseActivity) {
                        this.njNibPNp = aPCComposeBaseActivity;
                    }

                    public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
                        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                            sFMiYa.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(187512238, i10, -1, "com.paytm.android.chat.base.APCComposeBaseActivity.setContentView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (APCComposeBaseActivity.kt:86)");
                        }
                        this.njNibPNp.tEbMphw(sFMiYa, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }
                }

                public C0916MY3jR(APCComposeBaseActivity aPCComposeBaseActivity) {
                    this.njNibPNp = aPCComposeBaseActivity;
                }

                public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(65999722, i10, -1, "com.paytm.android.chat.base.APCComposeBaseActivity.setContentView.<anonymous>.<anonymous>.<anonymous> (APCComposeBaseActivity.kt:85)");
                    }
                    IDClkQ0.eszJ2B0a(null, null, this.njNibPNp.tsE7SX(sFMiYa, 0), 0L, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(187512238, true, new C0917MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, 1572864, 59);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            public AAnYcst(APCComposeBaseActivity aPCComposeBaseActivity) {
                this.njNibPNp = aPCComposeBaseActivity;
            }

            public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(13529863, i10, -1, "com.paytm.android.chat.base.APCComposeBaseActivity.setContentView.<anonymous>.<anonymous> (APCComposeBaseActivity.kt:84)");
                }
                p007a3.LNd998w.zDWsfFRp(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(65999722, true, new C0916MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, 6);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.chat.base.APCComposeBaseActivity$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0918MY3jR implements Function2 {
            public final /* synthetic */ APCComposeBaseActivity njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.base.APCComposeBaseActivity$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0919MY3jR implements Function2 {
                public final /* synthetic */ APCComposeBaseActivity njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.chat.base.APCComposeBaseActivity$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0920MY3jR implements Function2 {
                    public final /* synthetic */ APCComposeBaseActivity njNibPNp;

                    public C0920MY3jR(APCComposeBaseActivity aPCComposeBaseActivity) {
                        this.njNibPNp = aPCComposeBaseActivity;
                    }

                    public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
                        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                            sFMiYa.qLLw0g();
                            return;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1955867305, i10, -1, "com.paytm.android.chat.base.APCComposeBaseActivity.setContentView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (APCComposeBaseActivity.kt:78)");
                        }
                        this.njNibPNp.tEbMphw(sFMiYa, 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }
                }

                public C0919MY3jR(APCComposeBaseActivity aPCComposeBaseActivity) {
                    this.njNibPNp = aPCComposeBaseActivity;
                }

                public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(1529689107, i10, -1, "com.paytm.android.chat.base.APCComposeBaseActivity.setContentView.<anonymous>.<anonymous>.<anonymous> (APCComposeBaseActivity.kt:77)");
                    }
                    IDClkQ0.eszJ2B0a(null, null, this.njNibPNp.tsE7SX(sFMiYa, 0), 0L, null, 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1955867305, true, new C0920MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, 1572864, 59);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            public C0918MY3jR(APCComposeBaseActivity aPCComposeBaseActivity) {
                this.njNibPNp = aPCComposeBaseActivity;
            }

            public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1649205136, i10, -1, "com.paytm.android.chat.base.APCComposeBaseActivity.setContentView.<anonymous>.<anonymous> (APCComposeBaseActivity.kt:76)");
                }
                p007a3.LNd998w.zDWsfFRp(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1529689107, true, new C0919MY3jR(this.njNibPNp), sFMiYa, 54), sFMiYa, 6);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        public MY3jR() {
        }

        public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
            Uc.MY3jR mY3jR;
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1636851423, i10, -1, "com.paytm.android.chat.base.APCComposeBaseActivity.setContentView.<anonymous> (APCComposeBaseActivity.kt:67)");
            }
            if (APCComposeBaseActivity.this.jjhZYMmG()) {
                sFMiYa.rJCQt16(1617992706);
                if (p497q7.LNd998w.e13FQ6().booleanValue()) {
                    mY3jR = Uc.MY3jR.PAYTM_ULTRA;
                } else {
                    mY3jR = APCComposeBaseActivity.this.rNBr2J6() ? Uc.MY3jR.PAYTM_DARK_V3 : Uc.MY3jR.PAYTM_LIGHT_V3;
                }
                Xc.XbU7b.rjljd6i(mY3jR, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1649205136, true, new C0918MY3jR(APCComposeBaseActivity.this), sFMiYa, 54), sFMiYa, 48);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(1618591254);
                Boolean boolE13FQ6 = p497q7.LNd998w.e13FQ6();
                Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
                Xc.XbU7b.zPJpxWz(boolE13FQ6.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(13529863, true, new AAnYcst(APCComposeBaseActivity.this), sFMiYa, 54), sFMiYa, 48);
                sFMiYa.uYRSwDm();
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public final void c7YX1WU9() {
        init();
        androidx.activity.compose.AAnYcst.aXYSYCVY(this, null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1636851423, true, new MY3jR()), 1, null);
    }

    public final boolean gWHlGdCk() {
        return this instanceof APCShareSplit;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NONE;
    }

    public abstract void init();

    public boolean jjhZYMmG() {
        return false;
    }

    public boolean rNBr2J6() {
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        return boolAkPTh9t.booleanValue();
    }

    public abstract void tEbMphw(SFMiYa sFMiYa, int i10);

    public final long tsE7SX(SFMiYa sFMiYa, int i10) {
        long jEszJ2B0a;
        sFMiYa.rJCQt16(-36251918);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-36251918, i10, -1, "com.paytm.android.chat.base.APCComposeBaseActivity.backgroundColor (APCComposeBaseActivity.kt:44)");
        }
        if (this instanceof APCShareSplit) {
            jEszJ2B0a = ANa7XE.aXYSYCVY.ivfTYNl();
        } else if (jjhZYMmG()) {
            sFMiYa.rJCQt16(-1943899006);
            jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNeutralInverse, sFMiYa, 0), sFMiYa, 0);
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(-1943752686);
            jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface1, sFMiYa, 0), sFMiYa, 0);
            sFMiYa.uYRSwDm();
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jEszJ2B0a;
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void z4RQA() {
        if (jjhZYMmG()) {
            Uc.AAnYcst.q1ORKN(this, rNBr2J6(), gWHlGdCk());
            return;
        }
        Boolean boolE13FQ6 = p497q7.LNd998w.e13FQ6();
        Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
        Uc.AAnYcst.zPJpxWz(this, boolE13FQ6.booleanValue(), gWHlGdCk());
    }
}
