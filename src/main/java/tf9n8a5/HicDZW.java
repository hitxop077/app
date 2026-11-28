package tf9n8a5;

import Z9.BUkEd;
import Z9.BlcPEwBI;
import Z9.EKUrxa;
import Z9.FkAZ9SA;
import Z9.HX5kI;
import Z9.LQxb1W8;
import Z9.MOQYNQe;
import Z9.MwFCYRl;
import Z9.PURLX;
import Z9.SvuYQNU;
import Z9.VsPVe;
import Z9.WNxFDvX;
import Z9.ZSCv5;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import klo.yui.bnm.NativeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p012a8.QSF.unxpZGuGQEiNMG;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.common.helper.Logger;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.main.YEvqLi;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
    public static final AtomicBoolean eLbhX59K = new AtomicBoolean(false);
    public static final AtomicBoolean zDWsfFRp = new AtomicBoolean(false);

    public static final void aXYSYCVY() {
        Z9.ANa7XE.yiLiUsMh();
    }

    public static final void dUI84(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
        Z9.Ncz6mJ.h50zL1N(rule);
    }

    public static final void eLbhX59K(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
        Z9.Ncz6mJ.sMxPLer(rule);
    }

    public static void ivfTYNl(Context context, BroadcastReceiver broadcastReceiver, AtomicBoolean atomicBoolean) {
        if (atomicBoolean.get()) {
            try {
                context.getApplicationContext().unregisterReceiver(broadcastReceiver);
                atomicBoolean.set(false);
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "ExCuter", e10.toString(), null, 4, null);
            }
        }
    }

    public static final void osx7Pl0E(Rule rule) {
        Intrinsics.checkNotNullParameter(rule, "$rule");
        Z9.Ncz6mJ.sgCXktTD(rule);
    }

    public static void zDWsfFRp(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, AtomicBoolean atomicBoolean) {
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                context.getApplicationContext().registerReceiver(broadcastReceiver, intentFilter);
            } catch (Exception e10) {
                atomicBoolean.set(false);
                LogUtil.error$default(LogUtil.INSTANCE, "ExCuter", e10.toString(), null, 4, null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Multi-variable type inference failed */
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
    public final Object eszJ2B0a(Context context, Activity activity, Rule rule, ContinuationImpl continuationImpl) throws Throwable {
        ROakya rOakya;
        Rule rule2;
        Rule rule3;
        String str;
        final Rule rule4 = rule;
        if (continuationImpl instanceof ROakya) {
            rOakya = (ROakya) continuationImpl;
            int i10 = rOakya.jy5Wq;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rOakya.jy5Wq = i10 - Integer.MIN_VALUE;
            } else {
                rOakya = new ROakya(this, continuationImpl);
            }
        } else {
            rOakya = new ROakya(this, continuationImpl);
        }
        Object objEszJ2B0a = rOakya.zhrt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (rOakya.jy5Wq) {
                case 0:
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    LogUtil logUtil = LogUtil.INSTANCE;
                    rule4.getRuleid();
                    logUtil.getClass();
                    try {
                        int ruleid = rule4.getRuleid();
                        String str2 = unxpZGuGQEiNMG.nFUGFQ;
                        String str3 = jGfEYZZVjlBl.UybBYwpEZSFTy;
                        switch (ruleid) {
                            case 1:
                                int i11 = Bu.RFQ3AA8.eszJ2B0a;
                                Z9.Ncz6mJ.jwHWK(rule4);
                                Unit unit = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 5:
                                Z9.Ncz6mJ.hFmLjv(context, rule4);
                                Unit unit2 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 10:
                                Z9.Ncz6mJ ncz6mJ = Z9.Ncz6mJ.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new Z9.C0PPI(rule4, context, null), 3, null);
                                Unit unit3 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 12:
                                Gq.MY3jR mY3jREszJ2B0a = Gq.MY3jR.zDWsfFRp.eszJ2B0a();
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 3;
                                objEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a(context, rule4, rOakya);
                                if (objEszJ2B0a != coroutine_suspended) {
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 17:
                                Z9.ANa7XE.ivfTYNl(rule4);
                                Unit unit4 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 19:
                                Z9.Ncz6mJ.gOqrBax(context, rule4);
                                Unit unit5 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 23:
                                activity.runOnUiThread(new Runnable() { // from class: tf9n8a5.GU39Hcg
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HicDZW.eLbhX59K(rule4);
                                    }
                                });
                                Unit unit6 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 27:
                                activity.runOnUiThread(new Runnable() { // from class: tf9n8a5.W7Cnq5
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HicDZW.aXYSYCVY();
                                    }
                                });
                                Unit unit7 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 29:
                                NVYHbAY nVYHbAY = N5ObrQe.zhrt;
                                if (NVYHbAY.xqdx76rP()) {
                                    Z9.Ncz6mJ.pv6OM(activity);
                                } else {
                                    Z9.Ncz6mJ.eTQUrp(activity);
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new SvuYQNU(activity, null), 2, null);
                                }
                                Unit unit8 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 31:
                                Z9.Ncz6mJ.pIeOLUO0(context, rule4);
                                Unit unit9 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 34:
                                if (Z9.Ncz6mJ.sgXstV() && Z9.Ncz6mJ.ivfTYNl(context)) {
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new ANa7XE(rule4, activity, context, null), 2, null);
                                } else {
                                    Z9.Ncz6mJ.oyaOvpOs(rule4.getRuleid(), rule4);
                                }
                                Unit unit10 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 35:
                                Z9.ANa7XE aNa7XE = Z9.ANa7XE.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 5;
                                if (Z9.ANa7XE.yxejkub(context, rule4, rOakya) != coroutine_suspended) {
                                    Unit unit11 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 41:
                                Z9.ANa7XE.ydGaB1bU(context, rule4);
                                Unit unit12 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 43:
                                zDWsfFRp(context, Z9.Ncz6mJ.gGesuy64(), new IntentFilter("android.net.wifi.STATE_CHANGE"), eLbhX59K);
                                Z9.Ncz6mJ.nZaGFW(context);
                                Unit unit13 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 44:
                                Z9.ANa7XE aNa7XE2 = Z9.ANa7XE.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 1;
                                if (Z9.ANa7XE.hykDcAq(context, rule4, rOakya) != coroutine_suspended) {
                                    Unit unit14 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 45:
                                IntentFilter intentFilter = new IntentFilter();
                                intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
                                intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
                                intentFilter.addAction("android.hardware.usb.action.USB_STATE");
                                zDWsfFRp(context, p043ba.XbU7b.eszJ2B0a(), intentFilter, aXYSYCVY);
                                Unit unit15 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 46:
                                p043ba.XbU7b.aXYSYCVY(rule4);
                                Unit unit16 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 47:
                                Z9.ANa7XE.hdY4U1I(rule4);
                                Unit unit17 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 48:
                                Z9.ANa7XE.tLvuDX9(rule4);
                                Unit unit18 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 49:
                                Z9.ANa7XE.oZuW0(rule4);
                                Unit unit19 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 204:
                                Z9.Ncz6mJ.baBvqf(rule4);
                                Unit unit20 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 207:
                                Z9.ANa7XE.pe41HzYS(rule4);
                                Unit unit21 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case p497q7.SFMiYa.REQUEST_CODE_PIC_UPLOAD /* 213 */:
                                Z9.Ncz6mJ ncz6mJ2 = Z9.Ncz6mJ.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 9;
                                objEszJ2B0a = Z9.Ncz6mJ.qLLw0g(rOakya);
                                if (objEszJ2B0a != coroutine_suspended) {
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case p497q7.SFMiYa.REQUEST_CODE_IMAGE_CROP /* 214 */:
                                Z9.ANa7XE.wsnPLH(context, rule4);
                                Unit unit22 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case p497q7.SFMiYa.REQUEST_CODE_PROMO_ADD_MONEY /* 215 */:
                                NVYHbAY nVYHbAY2 = N5ObrQe.zhrt;
                                YEvqLi yEvqLiZhrt = NVYHbAY.zhrt();
                                if (yEvqLiZhrt != null) {
                                    ((zu.D4KLUvX) yEvqLiZhrt).aXYSYCVY();
                                    Unit unit23 = Unit.INSTANCE;
                                }
                                p104db.ItX6BnZf itX6BnZf = p104db.ItX6BnZf.zDWsfFRp;
                                p104db.ItX6BnZf itX6BnZfEszJ2B0a = p104db.PGzD6265.eszJ2B0a(context);
                                if (itX6BnZfEszJ2B0a != null) {
                                    itX6BnZfEszJ2B0a.zDWsfFRp(rule4);
                                    Unit unit24 = Unit.INSTANCE;
                                }
                                return Unit.INSTANCE;
                            case 216:
                                Z9.Ncz6mJ.jNLC3lHE(rule4);
                                Unit unit25 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 217:
                                Z9.Ncz6mJ.dhljW(context, rule4);
                                Unit unit26 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 219:
                                Z9.ANa7XE.fDw2PHn(rule4);
                                Unit unit27 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case p497q7.SFMiYa.REQUEST_CHECK_SETTINGS /* 220 */:
                                Z9.Ncz6mJ ncz6mJ3 = Z9.Ncz6mJ.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 6;
                                if (ncz6mJ3.oZ7qYn(rule4, rOakya) != coroutine_suspended) {
                                    Unit unit28 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case Constants.EASY_PAY_MINIMIZE_ASSIST /* 221 */:
                                Z9.Ncz6mJ.fIz14cTt(rule4);
                                Unit unit29 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 223:
                                Z9.Ncz6mJ.gbFHS2(rule4);
                                Unit unit30 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case Constants.EASY_PAY_GENERIC_CALLBACK /* 225 */:
                                Z9.Ncz6mJ.c1pvtY(rule4, activity, context);
                                Unit unit31 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 226:
                                Z9.ANa7XE aNa7XE3 = Z9.ANa7XE.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new EKUrxa(rule4, null), 2, null);
                                Unit unit32 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 228:
                                Z9.ANa7XE.rjljd6i(context, rule4);
                                Unit unit33 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 229:
                                Z9.ANa7XE.pCNha(context, rule4);
                                Unit unit34 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case SDKConstants.REQUEST_CODE_UPI_SET_PIN /* 234 */:
                                Z9.ANa7XE.cSo0B(context, rule4);
                                Unit unit35 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case CJRWalletConstants.BALANCE_INSUFFICIENT /* 235 */:
                                Z9.ANa7XE.k85yoboL(rule4);
                                Unit unit36 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 239:
                                Z9.ANa7XE.gGesuy64(rule4);
                                Unit unit37 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 246:
                                Z9.ANa7XE.ajI4U(rule4);
                                Unit unit38 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 248:
                                Z9.ANa7XE.iQPti(rule4);
                                Unit unit39 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 249:
                                Z9.ANa7XE aNa7XE4 = Z9.ANa7XE.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                Z9.ANa7XE.eLbhX59K = kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Z9.O0DWnU(rule4, null), 2, null);
                                Unit unit40 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 250:
                                HashMap map = MwFCYRl.aXYSYCVY;
                                Z9.WK4bFH.aXYSYCVY(rule4.getRuleid());
                                Z9.Ncz6mJ ncz6mJ4 = Z9.Ncz6mJ.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "fridaRuleObject");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new WNxFDvX(rule4, null), 2, null);
                                if (Build.VERSION.SDK_INT >= 26) {
                                    Z9.ANa7XE.wzitIAJ8(rule4);
                                }
                                Unit unit41 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1002:
                                Z9.Ncz6mJ.ajI4U(rule4);
                                Unit unit42 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1004:
                                String strQ1ORKN = vu.U080F.q1ORKN();
                                if (strQ1ORKN == null || strQ1ORKN.length() == 0) {
                                    LogUtil.error$default(logUtil, "ExCuter", "localInfo info empty", null, 4, null);
                                } else {
                                    Z9.ANa7XE.ceTXybVl(strQ1ORKN, null);
                                }
                                Unit unit43 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1012:
                                Z9.ANa7XE.pfHToxF(rule4);
                                Unit unit44 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1013:
                                Z9.ANa7XE.rCZ0V(rule4);
                                Unit unit45 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1014:
                                yu.MY3jR.zDWsfFRp(context, rule4);
                                Unit unit46 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1017:
                                Z9.ANa7XE.c1pvtY(rule4);
                                Unit unit47 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1018:
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new O0DWnU(rule4, null), 2, null);
                                Unit unit48 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case p497q7.SFMiYa.ADD_PEOPLE_REQUEST /* 1021 */:
                                Z9.ANa7XE.pIeOLUO0(rule4);
                                Unit unit49 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1022:
                                zDWsfFRp(context, Z9.Ncz6mJ.eszJ2B0a(), new IntentFilter("android.net.wifi.STATE_CHANGE"), zDWsfFRp);
                                Z9.Ncz6mJ.sxIF4R1(context);
                                Unit unit50 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1023:
                                activity.runOnUiThread(new Runnable() { // from class: tf9n8a5.XbU7b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HicDZW.dUI84(rule4);
                                    }
                                });
                                Unit unit51 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case RedirectTrail.MAX_SERIALIZED_LEN /* 1024 */:
                                Z9.Ncz6mJ.pXVfQS();
                                Unit unit52 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case CJRConstants.KEY_ENTER_PASSCODE_FOR_SAVING_ACCOUNT /* 1025 */:
                                SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 8;
                                objEszJ2B0a = sFMiYa.eszJ2B0a(rule4, context, rOakya);
                                if (objEszJ2B0a != coroutine_suspended) {
                                    rule3 = rule4;
                                    str = (String) objEszJ2B0a;
                                    LogUtil.INSTANCE.getClass();
                                    if (str.length() > 0 && !Intrinsics.areEqual(str, "FAILURE")) {
                                        Z9.Ncz6mJ.eImdmIyv(rule3, str);
                                    }
                                    Unit unit53 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case p497q7.SFMiYa.REQUEST_CODE_CONVERSATION_SETTING /* 1026 */:
                                Z9.ANa7XE aNa7XE5 = Z9.ANa7XE.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new EKUrxa(rule4, null), 2, null);
                                Unit unit54 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1027:
                                Z9.Ncz6mJ ncz6mJ5 = Z9.Ncz6mJ.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 10;
                                objEszJ2B0a = Z9.Ncz6mJ.rjljd6i(rule4, rOakya);
                                if (objEszJ2B0a != coroutine_suspended) {
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1028:
                                Z9.B7jyquGm.eLbhX59K(rule4);
                                Unit unit55 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1031:
                                Z9.Ncz6mJ ncz6mJ6 = Z9.Ncz6mJ.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new BlcPEwBI(rule4, null), 2, null);
                                Unit unit56 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1032:
                                Z9.Ncz6mJ ncz6mJ7 = Z9.Ncz6mJ.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Z9.UvR31Td(rule4, null), 2, null);
                                Unit unit57 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1033:
                                Z9.Ncz6mJ ncz6mJ8 = Z9.Ncz6mJ.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new VsPVe(rule4, null), 2, null);
                                Unit unit58 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1034:
                                Z9.Ncz6mJ.nyeBEo(context, rule4);
                                Unit unit59 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1036:
                                Z9.ANa7XE.rxiMtKDl(rule4);
                                Unit unit60 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1038:
                                Z9.ANa7XE.cNOKsX(context, rule4);
                                Unit unit61 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1042:
                                Z9.ANa7XE aNa7XE6 = Z9.ANa7XE.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                Intrinsics.checkNotNullParameter("Dex", str3);
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new MOQYNQe(rule4, "Dex", null), 2, null);
                                Unit unit62 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1044:
                                Logger.INSTANCE.openAllActivity(context, rule4);
                                Unit unit63 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1045:
                                Z9.ANa7XE.pXVfQS(rule4);
                                Unit unit64 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1046:
                                Z9.ANa7XE.eTQUrp(activity, rule);
                                Unit unit65 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1049:
                                Z9.B7jyquGm.dUI84(rule4);
                                Unit unit66 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1050:
                                Z9.ANa7XE.oZ7qYn(rule4);
                                Unit unit67 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1051:
                                Z9.Ncz6mJ.r5PETn(context, rule4);
                                Unit unit68 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1053:
                                Z9.ANa7XE.qCP0O(rule4);
                                Unit unit69 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1054:
                                Z9.ANa7XE.elpzZmY(rule4);
                                Unit unit70 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1059:
                                PURLX purlx = PURLX.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 11;
                                if (purlx.zDWsfFRp(rule4, rOakya) != coroutine_suspended) {
                                    Unit unit71 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1060:
                                Z9.ANa7XE.q621agW(activity, rule);
                                Unit unit72 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1061:
                                Z9.ANa7XE.e0iijGfH(context, rule4);
                                Unit unit73 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1062:
                                Z9.ANa7XE.tV9jQB5(rule4);
                                Unit unit74 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1063:
                                Z9.Ncz6mJ.rE2D9ww(context, rule4);
                                Unit unit75 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1064:
                                Z9.ANa7XE.ax4dV(rule4);
                                Unit unit76 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1065:
                                Z9.Ncz6mJ ncz6mJ9 = Z9.Ncz6mJ.eszJ2B0a;
                                NVYHbAY nVYHbAY3 = N5ObrQe.zhrt;
                                if (Z9.Ncz6mJ.f4bPf(NVYHbAY.yDLVZ()) != null) {
                                    Z9.ANa7XE.eszJ2B0a(rule4);
                                }
                                Unit unit77 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1066:
                                Logger.INSTANCE.openAllActivity(context, rule4);
                                Unit unit78 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1067:
                                Z9.ANa7XE.m7KrVcu(rule4);
                                Unit unit79 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1068:
                                Z9.ANa7XE.oG3PNj(rule4);
                                Unit unit80 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1070:
                                if (StringsKt.equals(AppProtecttInteractor.INSTANCE.getBaseAppFlavors(), "nonprod", true)) {
                                    Z9.ANa7XE aNa7XE7 = Z9.ANa7XE.eszJ2B0a;
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Z9.GAJbYy(null), 2, null);
                                }
                                Unit unit81 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1071:
                                Intrinsics.checkNotNullParameter(context, str2);
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new yu.W7Cnq5(rule4, context, null), 2, null);
                                Unit unit82 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1073:
                                if (Build.VERSION.SDK_INT >= 26) {
                                    Intrinsics.checkNotNullParameter(activity, str2);
                                    Intrinsics.checkNotNullParameter(rule4, "rule");
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new yu.JQAVH(activity, rule4, null), 2, null);
                                }
                                Unit unit83 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1074:
                                Z9.Ncz6mJ ncz6mJ10 = Z9.Ncz6mJ.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new BlcPEwBI(rule4, null), 2, null);
                                Unit unit84 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1075:
                                Z9.Ncz6mJ ncz6mJ11 = Z9.Ncz6mJ.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Z9.UvR31Td(rule4, null), 2, null);
                                Unit unit85 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1076:
                                Z9.Ncz6mJ ncz6mJ12 = Z9.Ncz6mJ.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new VsPVe(rule4, null), 2, null);
                                Unit unit86 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1080:
                                Z9.ANa7XE.wZvYQ(context, rule4);
                                Unit unit87 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1083:
                                Z9.Ncz6mJ.zDWsfFRp(context, rule4);
                                Unit unit88 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1084:
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new GJpNs6(rule4, null), 2, null);
                                Unit unit89 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1085:
                                Z9.ANa7XE.jdF33N(context, rule4);
                                Unit unit90 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1086:
                                p104db.GMtmhHQ.eszJ2B0a(context, rule4);
                                Unit unit91 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case p497q7.SFMiYa.REQUEST_CODE_ADDRESS_SELECT /* 1087 */:
                                Z9.ANa7XE.rrOpSI(rule4);
                                Unit unit92 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1088:
                                Z9.B7jyquGm.zDWsfFRp(context, rule4);
                                Unit unit93 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1089:
                                Context context2 = Gq.XbU7b.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 4;
                                if (Gq.XbU7b.aXYSYCVY(context, rule4, rOakya) != coroutine_suspended) {
                                    Unit unit94 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1090:
                                Z9.ANa7XE.aXYSYCVY(rule4);
                                Unit unit95 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1091:
                                Z9.Ncz6mJ ncz6mJ13 = Z9.Ncz6mJ.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 2;
                                if (Z9.Ncz6mJ.zPJpxWz(context, rule4, rOakya) != coroutine_suspended) {
                                    Unit unit96 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1092:
                                Z9.ANa7XE aNa7XE8 = Z9.ANa7XE.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 12;
                                if (aNa7XE8.q1ORKN(rule4, context, rOakya) != coroutine_suspended) {
                                    Unit unit97 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1093:
                                Z9.ANa7XE aNa7XE9 = Z9.ANa7XE.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 13;
                                if (Z9.ANa7XE.kOOHmYh(rule4) != coroutine_suspended) {
                                    Unit unit98 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1094:
                                Z9.ANa7XE aNa7XE10 = Z9.ANa7XE.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 14;
                                if (aNa7XE10.iH2Sq1o7(rule4, context, rOakya) != coroutine_suspended) {
                                    Unit unit99 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1096:
                                Z9.Ncz6mJ.rCZ0V(rule4);
                                Unit unit100 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1098:
                                Z9.ANa7XE aNa7XE11 = Z9.ANa7XE.eszJ2B0a;
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                Intrinsics.checkNotNullParameter("exc", str3);
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new FkAZ9SA(rule4, "exc", null), 2, null);
                                Unit unit101 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1100:
                                Z9.Ncz6mJ.myMyVU(rule4);
                                Unit unit102 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1103:
                                Z9.ANa7XE.ixFdeR(rule4);
                                Unit unit103 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1105:
                                Z9.HUx1xD.eszJ2B0a(activity, rule);
                                Unit unit104 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1106:
                                Z9.ANa7XE.h50zL1N(rule4);
                                Unit unit105 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1107:
                                Z9.ANa7XE.baBvqf(rule4);
                                Unit unit106 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1108:
                                Z9.ANa7XE aNa7XE12 = Z9.ANa7XE.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 15;
                                if (aNa7XE12.k3b39g5(rule4, context, rOakya) != coroutine_suspended) {
                                    Unit unit107 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1109:
                                Z9.ANa7XE.sgCXktTD(rule4);
                                Unit unit108 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1111:
                                if (NativeInteractor.INSTANCE.gVrQlx()) {
                                    Intrinsics.checkNotNullParameter(rule4, "rule");
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new yu.N1vNRFSd(rule4, null), 2, null);
                                }
                                Unit unit109 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1112:
                                if (NativeInteractor.INSTANCE.gVrQlx()) {
                                    Intrinsics.checkNotNullParameter(rule4, "rule");
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new yu.HicDZW(rule4, null), 2, null);
                                }
                                Unit unit110 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1113:
                                if (NativeInteractor.INSTANCE.gVrQlx()) {
                                    Intrinsics.checkNotNullParameter(rule4, "rule");
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new yu.Lx1jI(rule4, null), 2, null);
                                }
                                Unit unit111 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1114:
                                Z9.ANa7XE.kuaYnerb(rule4);
                                Unit unit112 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1115:
                                Z9.ANa7XE.gbFHS2(rule4);
                                Unit unit113 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1116:
                                Z9.ANa7XE.zPJpxWz(rule4);
                                Unit unit114 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1117:
                                Z9.ANa7XE.iqeJCB(context, rule4);
                                Unit unit115 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1118:
                                Z9.Ncz6mJ ncz6mJ14 = Z9.Ncz6mJ.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 16;
                                if (ncz6mJ14.oZ7qYn(rule4, rOakya) != coroutine_suspended) {
                                    Unit unit116 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1119:
                                Z9.Ncz6mJ ncz6mJ15 = Z9.Ncz6mJ.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 17;
                                if (ncz6mJ15.cSo0B(rule4, rOakya) != coroutine_suspended) {
                                    Unit unit117 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1120:
                                activity.runOnUiThread(new Runnable() { // from class: tf9n8a5.N1vNRFSd
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HicDZW.osx7Pl0E(rule4);
                                    }
                                });
                                Unit unit118 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1121:
                                Z9.Ncz6mJ.hOK23P5(rule4);
                                Unit unit119 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1122:
                                Z9.Ncz6mJ ncz6mJ16 = Z9.Ncz6mJ.eszJ2B0a;
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 7;
                                if (ncz6mJ16.u4hrVG5i(rule4, rOakya) != coroutine_suspended) {
                                    Unit unit120 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1123:
                                Z9.Ncz6mJ.k1RnCK1W(rule4);
                                Unit unit121 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1124:
                                Z9.HicDZW.aXYSYCVY(rule4);
                                Unit unit122 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1125:
                                if (Build.VERSION.SDK_INT >= 30) {
                                    Intrinsics.checkNotNullParameter(rule4, "rule");
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, null, null, new p103da.N1vNRFSd(rule4, null), 3, null);
                                }
                                Unit unit123 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1126:
                                rOakya.ihueSqAL = rule4;
                                rOakya.jy5Wq = 18;
                                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new Z9.KpPYc30(rule4, context, null), rOakya);
                                if (objDUI84 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                    objDUI84 = Unit.INSTANCE;
                                }
                                if (objDUI84 != coroutine_suspended) {
                                    Unit unit124 = Unit.INSTANCE;
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            case 1138:
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new EcP69(rule4, null), 2, null);
                                Unit unit125 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1139:
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new EzDLb(rule4, null), 2, null);
                                Unit unit126 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1140:
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new ZSCv5(rule4, context, null), 2, null);
                                Unit unit127 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1141:
                                LQxb1W8.aXYSYCVY(rule4);
                                Unit unit128 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1143:
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(rule4, "rule");
                                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new DuA2vx(rule4, context, null), 2, null);
                                Unit unit129 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1144:
                                HX5kI.aXYSYCVY(context, rule4);
                                Unit unit130 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1149:
                                BUkEd.eLbhX59K(rule4);
                                Unit unit131 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            case 1150:
                                Z9.OTtpwH.eLbhX59K(context, rule4);
                                Unit unit132 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            default:
                                if (CollectionsKt.listOf((Object[]) new Integer[]{Boxing.boxInt(1037), Boxing.boxInt(1077), Boxing.boxInt(1039), Boxing.boxInt(1040), Boxing.boxInt(1041)}).contains(Boxing.boxInt(rule4.getRuleid()))) {
                                    xu.JmXmcSi jmXmcSi = xu.JmXmcSi.eszJ2B0a;
                                    if (xu.JmXmcSi.aXYSYCVY == null) {
                                        xu.JmXmcSi.dUI84(jmXmcSi.ivfTYNl(context));
                                    }
                                    int ruleid2 = rule4.getRuleid();
                                    if (ruleid2 == 1037) {
                                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new KpPYc30(rule4, null), 2, null);
                                    } else if (ruleid2 != 1077) {
                                        switch (ruleid2) {
                                            case 1039:
                                                HashMap map2 = xu.JmXmcSi.aXYSYCVY;
                                                if (map2 != null) {
                                                    xu.JmXmcSi.oZ7qYn(map2, rule4);
                                                    Unit unit133 = Unit.INSTANCE;
                                                }
                                                break;
                                            case 1040:
                                                HashMap map3 = xu.JmXmcSi.aXYSYCVY;
                                                if (map3 != null) {
                                                    xu.JmXmcSi.qLLw0g(map3, rule4);
                                                    Unit unit134 = Unit.INSTANCE;
                                                }
                                                break;
                                            case 1041:
                                                HashMap map4 = xu.JmXmcSi.aXYSYCVY;
                                                if (map4 != null) {
                                                    xu.JmXmcSi.sMxPLer(map4, rule4);
                                                    Unit unit135 = Unit.INSTANCE;
                                                }
                                                break;
                                        }
                                    } else {
                                        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.OhhnIqrf.njNibPNp, kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new Uax1Qkb(rule4, null), 2, null);
                                    }
                                } else {
                                    rule4.getRuleid();
                                    SFMiYa.ivfTYNl(context, rule4);
                                }
                                Unit unit136 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        rule2 = rule4;
                        LogUtil.INSTANCE.error("ExCuter", "Rule id " + rule2.getRuleid(), e);
                    }
                    break;
                case 1:
                    Rule rule5 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit137 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 2:
                    Rule rule6 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit910 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 3:
                    Rule rule7 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    return Unit.INSTANCE;
                case 4:
                    Rule rule8 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit911 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 5:
                    Rule rule9 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit138 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 6:
                    Rule rule10 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit210 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 7:
                    Rule rule11 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit1210 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 8:
                    Rule rule12 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    rule3 = rule12;
                    str = (String) objEszJ2B0a;
                    LogUtil.INSTANCE.getClass();
                    if (str.length() > 0) {
                        Z9.Ncz6mJ.eImdmIyv(rule3, str);
                    }
                    Unit unit510 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 9:
                    Rule rule13 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    return Unit.INSTANCE;
                case 10:
                    Rule rule14 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    return Unit.INSTANCE;
                case 11:
                    Rule rule15 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit710 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 12:
                    Rule rule16 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit912 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 13:
                    Rule rule17 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit913 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 14:
                    Rule rule18 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit914 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 15:
                    Rule rule19 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit1010 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 16:
                    Rule rule20 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit1110 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 17:
                    Rule rule21 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit1111 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                case 18:
                    Rule rule22 = rOakya.ihueSqAL;
                    ResultKt.throwOnFailure(objEszJ2B0a);
                    Unit unit1211 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e11) {
            e = e11;
            rule2 = activity;
        }
    }
}
