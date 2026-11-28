package com.paytmbank.walletnew;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.caching.db.PassbookCacheDB;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DI9ngyW1 {
    public static Dialog aXYSYCVY;
    public static final DI9ngyW1 eszJ2B0a = new DI9ngyW1();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PassbookCacheDB f2282b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(PassbookCacheDB passbookCacheDB, Continuation continuation) {
            super(2, continuation);
            this.f2282b = passbookCacheDB;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AAnYcst(this.f2282b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f2281a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PassbookCacheDB passbookCacheDB = this.f2282b;
            if (passbookCacheDB != null) {
                passbookCacheDB.clearAllTables();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public MY3jR(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Ac.HicDZW.zDWsfFRp(th2);
        }
    }

    public final void aXYSYCVY(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "<set-?>");
        aXYSYCVY = dialog;
    }

    public final void dUI84() {
        try {
            if (aXYSYCVY == null || !osx7Pl0E().isShowing()) {
                return;
            }
            osx7Pl0E().dismiss();
        } catch (Exception unused) {
        }
    }

    public final void eLbhX59K(Context context) {
        Dialog dialogOsx7Pl0E;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Dialog dialogYTRok27e = XrElQq.rtsRj.yTRok27e((Activity) context);
            Intrinsics.checkNotNull(dialogYTRok27e);
            aXYSYCVY(dialogYTRok27e);
            if (aXYSYCVY == null || osx7Pl0E().isShowing() || (dialogOsx7Pl0E = osx7Pl0E()) == null) {
                return;
            }
            dialogOsx7Pl0E.show();
        } catch (Exception unused) {
        }
    }

    public final void eszJ2B0a() {
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        if (applicationContext != null) {
            AZpXlk8 aZpXlk8 = AZpXlk8.eszJ2B0a;
            String strZDWsfFRp = aZpXlk8.zDWsfFRp(applicationContext, "userId", "", true);
            if (!Intrinsics.areEqual(strZDWsfFRp, aZpXlk8.zDWsfFRp(applicationContext, CJRConstants.KEY_PB_CACHE_USER_ID, "", false))) {
                eszJ2B0a.ivfTYNl();
            }
            aZpXlk8.zPJpxWz(applicationContext, CJRConstants.KEY_PB_CACHE_USER_ID, strZDWsfFRp, false);
        }
    }

    public final void ivfTYNl() {
        if (PassbookHelper.getImplListener().getApplicationContext() == null) {
            return;
        }
        PassbookCacheDB.Companion companion = PassbookCacheDB.INSTANCE;
        Context applicationContext = PassbookHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        PassbookCacheDB passbookCacheDBELbhX59K = companion.eLbhX59K(applicationContext);
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), new MY3jR(kotlinx.coroutines.QChIE25g.mK94T), null, new AAnYcst(passbookCacheDBELbhX59K, null), 2, null);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public final Dialog osx7Pl0E() {
        Dialog dialog = aXYSYCVY;
        if (dialog != null) {
            return dialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mProgressDialog");
        return null;
    }

    public final boolean zDWsfFRp(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode == 55) {
            return !type.equals("7");
        }
        if (iHashCode == 56) {
            return !type.equals("8");
        }
        if (iHashCode == 1568) {
            return !type.equals("11");
        }
        if (iHashCode == 1598) {
            return !type.equals(p497q7.SFMiYa.ORDER_ITEM_STATUS_SUCCESSFUL);
        }
        if (iHashCode == 1600) {
            return !type.equals("22");
        }
        if (iHashCode == 1635) {
            return !type.equals("36");
        }
        if (iHashCode == 1669) {
            return !type.equals("49");
        }
        if (iHashCode == 1691) {
            return !type.equals("50");
        }
        if (iHashCode == 1694) {
            return !type.equals("53");
        }
        if (iHashCode == 1761) {
            return !type.equals("78");
        }
        if (iHashCode == 1606) {
            return !type.equals("28");
        }
        if (iHashCode == 1607) {
            return !type.equals("29");
        }
        if (iHashCode == 1730) {
            return !type.equals("68");
        }
        if (iHashCode == 1731) {
            return !type.equals(gVZkz.ZIEFrRJW);
        }
        if (iHashCode == 1755) {
            return !type.equals(p497q7.SFMiYa.TRAINS_VIRTICAL_ID);
        }
        if (iHashCode == 1756) {
            return !type.equals(p497q7.SFMiYa.EVENTS_VERTICAL_ID);
        }
        switch (iHashCode) {
            case 49:
                return !type.equals("1");
            case 50:
                return !type.equals("2");
            case 51:
                return !type.equals("3");
            case 52:
                return !type.equals("4");
            case 53:
                return !type.equals("5");
            default:
                switch (iHashCode) {
                    case 1570:
                        return !type.equals("13");
                    case 1571:
                        return !type.equals("14");
                    case 1572:
                        return !type.equals("15");
                    case 1573:
                        return !type.equals(AddMoneyConstants.ADD_MONEY_CASHBACK_VERTICAL_ID);
                    default:
                        switch (iHashCode) {
                            case 1664:
                                return !type.equals("44");
                            case 1665:
                                return !type.equals("45");
                            case 1666:
                                return !type.equals("46");
                            case 1667:
                                return !type.equals("47");
                            default:
                                switch (iHashCode) {
                                    case 1696:
                                        return !type.equals("55");
                                    case 1697:
                                        return !type.equals("56");
                                    case 1698:
                                        return !type.equals("57");
                                    default:
                                        return true;
                                }
                        }
                }
        }
    }
}
